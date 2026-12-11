/*
 * Copyright 2026-present the HuiGeSoft or Wangwenhui.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * 
 * Email: wangwha@126.com
 * 
 */
package com.huigesoft.hawk.generator.directive;

import java.io.IOException;
import java.io.Writer;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.velocity.context.InternalContextAdapter;
import org.apache.velocity.exception.MethodInvocationException;
import org.apache.velocity.exception.ParseErrorException;
import org.apache.velocity.exception.ResourceNotFoundException;
import org.apache.velocity.runtime.directive.Directive;
import org.apache.velocity.runtime.parser.node.Node;

/**
 * @ClassName: DateDirective
 *
 * @Description: TODO(描述这个类的作用)
 *
 * @author: 王文辉
 *
 * @date: 2026年5月8日 11:48:25
 * 
 */
public class DateDirective extends Directive {

	private Map<String, DateTimeFormatter> formatters = new ConcurrentHashMap<>(
			Map.of("yyyy-MM-dd", DateTimeFormatter.ofPattern("yyyy-MM-dd"), "yyyy-MM-dd HH:mm:ss",
					DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
	private String defaultFormatter = "yyyy-MM-dd HH:mm:ss";

	@Override
	public String getName() {
		return "date";
	}

	@Override
	public int getType() {
		return LINE;
	}

	@Override
	public boolean render(InternalContextAdapter context, Writer writer, Node node)
			throws IOException, ResourceNotFoundException, ParseErrorException, MethodInvocationException {
		int len = node.jjtGetNumChildren();
		DateTimeFormatter formatter = null;
		if (len == 0) {
			formatter = formatters.get(defaultFormatter);
		} else {
			String formatterStr = node.jjtGetChild(0).value(context).toString();
			formatter = formatters.get(formatterStr);
			if (null == formatter) {
				formatter = DateTimeFormatter.ofPattern(formatterStr);
				formatters.put(formatterStr, formatter);
			}
		}
		String content = LocalDateTime.now(ZoneOffset.systemDefault()).format(formatter);
		writer.write(content);
		return true;
	}

}
