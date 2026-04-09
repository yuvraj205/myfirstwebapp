
package com.in28minutes.springboot.myfirstwebapp.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
class HelloWorldController
{

    @RequestMapping("hello-html")
    @ResponseBody
     public String sayHelloHtml()
     {
        StringBuffer sb =new StringBuffer();

        sb.append("<html>");
        sb.append("<head>");
        sb.append("<title> My First HTML page - Changed </title>");
        sb.append("</head>");
        sb.append("<body>");
        sb.append("My First HTML page with  body - Changed");
        sb.append("</body>");
        sb.append("</html>");


        
        return sb.toString();
     }

     @RequestMapping("hello-jsp")
     
     public String helloJsp()
     {
      return "sayHello";
     }

     
}