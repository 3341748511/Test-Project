package com.tty.testproject.api;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestFirstAPI {

    @Test
    @Description("测试 httpbin.org 公共接口")
    @Step("发送 GET 请求并验证状态码和返回字段")
    public void testHttpBin() {
        given()
                .param("key", "value")
                .when()
                .get("https://httpbin.org/get")
                .then()
                .statusCode(200)
                .body("args.key", equalTo("value")) // ✅ 验证参数是否正确回显
                .body("headers.Host", equalTo("httpbin.org")); // ✅ 验证 Host 头

        System.out.println("✅ 测试通过！接口返回符合预期");
    }
}