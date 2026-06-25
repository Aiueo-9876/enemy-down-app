package plugin.enemydown.app.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import plugin.enemydown.app.mapper.data.SpawnEnemy;

import java.util.List;

@Mapper
public interface SpawnEnemyMapper {

    @Select("select * from spawn_enemy")
    public List<SpawnEnemy> selectEnemyList();
}
