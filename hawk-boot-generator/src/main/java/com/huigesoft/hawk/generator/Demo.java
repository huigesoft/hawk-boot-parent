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
package com.huigesoft.hawk.generator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.huigesoft.hawk.generator.domain.Column;
import com.huigesoft.hawk.generator.domain.Entity;
import com.huigesoft.hawk.generator.velocity.HkVelocityEngine;

/**
 * @ClassName: Demo
 *
 * @Description: TODO(描述这个类的作用)
 *
 * @author: 王文辉
 *
 * @date: 2026年5月7日 15:52:21
 * 
 */
public class Demo {

	/**
	 * @Title: main
	 *
	 * @Description: TODO(描述这个方法的作用)
	 * 
	 * @param: @param args
	 *
	 * @return: void
	 * 
	 * @date: 2026年5月7日 15:52:22
	 *
	 * @throws
	 */
	public static void main(String[] args) {
		Entity entity = new Entity();
		entity.setName("Post");
		entity.setTitle("岗位");
		entity.setPrimaryKey("postId");
		entity.setPackageName("com.huigesoft.hawk.ext");

		List<Column> columns = new ArrayList<>();
		Column c1 = new Column();
		c1.setName("postCode");
		c1.setTitle("岗位编码");
		c1.setType("String");
		columns.add(c1);

		Column c2 = new Column();
		c2.setName("postName");
		c2.setTitle("岗位名称");
		c2.setType("String");
		columns.add(c2);

		Column c3 = new Column();
		c3.setName("postDesc");
		c3.setTitle("岗位描述");
		c3.setType("String");
		columns.add(c3);

		Column c4 = new Column();
		c4.setName("postOrder");
		c4.setTitle("排序号");
		c4.setType("Integer");
		columns.add(c4);

		entity.setColumns(columns);

		Map<String, Object> datas = new HashMap<>();
		datas.put("entity", entity);

		String vtlPath = "templates/Entity.java.vtl";
		String targetPath = "D:/generator/aa.java";
		try {
			HkVelocityEngine.create(vtlPath, targetPath, datas);
			System.out.println("生成完成");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
