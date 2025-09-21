package asv.hes.edu.asv3;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("demo")
public class DemoController {

    @ResponseBody
    @GetMapping("")
    // @RequestMapping("demo")
    public String hello() {
        return "hello from controller";
    }

    @GetMapping("/hello")
    public ModelAndView hi() {
        DemoModel model = new DemoModel();
        model.setName("It is name genetated by controller");
        return new ModelAndView("hi", "model", model);
    }

    @GetMapping("/greeting")
    @ResponseBody
    public String greeting(String user) {
        return "Hello, " + user;
    }

}
