package plugin.enemydown.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import plugin.enemydown.app.mapper.data.PlayerScore;
import plugin.enemydown.app.service.ScoreService;

import java.util.List;

@RestController
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    @RequestMapping(value = "/scoreList", method = RequestMethod.GET)
    private List<PlayerScore> scoreList(){
        return scoreService.searchScore();
    }
}
