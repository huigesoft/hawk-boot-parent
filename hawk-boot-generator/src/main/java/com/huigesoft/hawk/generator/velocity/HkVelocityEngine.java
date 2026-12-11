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
package com.huigesoft.hawk.generator.velocity;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Map;
import java.util.Properties;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.context.Context;

import com.huigesoft.hawk.generator.directive.CamelCaseDirective;
import com.huigesoft.hawk.generator.directive.CapitalizeDirective;
import com.huigesoft.hawk.generator.directive.DateDirective;
import com.huigesoft.hawk.generator.directive.SnakeCaseDirective;

/**
 * @ClassName: VelocityEngine
 *
 * @Description: Velocity引擎
 *
 * @author: 王文辉
 *
 * @date: 2026年5月7日 16:02:32
 * 
 */
public class HkVelocityEngine {

	public synchronized static String create(String vtlPath, String targetPath, Map<String, Object> datas)
			throws IOException {
		Properties prop = new Properties();
		prop.put("file.resource.loader.class", "org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
//		Velocity.init(prop);
		VelocityEngine engine = new VelocityEngine(prop);
		engine.loadDirective(CapitalizeDirective.class.getName());
		engine.loadDirective(CamelCaseDirective.class.getName());
		engine.loadDirective(SnakeCaseDirective.class.getName());
		engine.loadDirective(DateDirective.class.getName());
		Context context = new VelocityContext(datas);
		Template tpl = engine.getTemplate(vtlPath, "UTF-8");
		StringWriter sw = new StringWriter();
		tpl.merge(context, sw);
		System.out.println(sw.toString());
		return targetPath;
	}
}
