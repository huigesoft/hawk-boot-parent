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

import org.apache.commons.text.CaseUtils;
import org.apache.velocity.context.InternalContextAdapter;
import org.apache.velocity.exception.MethodInvocationException;
import org.apache.velocity.exception.ParseErrorException;
import org.apache.velocity.exception.ResourceNotFoundException;
import org.apache.velocity.runtime.directive.Directive;
import org.apache.velocity.runtime.parser.node.Node;

/**
 * @ClassName: ToCamelCaseDirective
 *
 * @Description: TODO(描述这个类的作用)
 *
 * @author: 王文辉
 *
 * @date: 2026年5月8日 10:54:50
 * 
 */
public class CamelCaseDirective extends Directive {

	@Override
	public String getName() {
		return "camelCase";
	}

	@Override
	public int getType() {
		return LINE;
	}

	@Override
	public boolean render(InternalContextAdapter context, Writer writer, Node node)
			throws IOException, ResourceNotFoundException, ParseErrorException, MethodInvocationException {
		int len = node.jjtGetNumChildren();
		if (len == 0) {
			writer.write("");
			return false;
		}
		boolean capitalizeFirstLetter = false;
		if (len == 2) {
			capitalizeFirstLetter = (boolean) node.jjtGetChild(1).value(context);
		}
		String content = node.jjtGetChild(0).value(context).toString();
		content = CaseUtils.toCamelCase(content, !capitalizeFirstLetter, new char[] { '_', '-' });
//		String capitalized = WordUtils.capitalizeFully(content, ).replaceAll("[_|-]", "");

		writer.write(content);
		return true;
	}

}
