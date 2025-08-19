package com.huawei.hms.kit.awareness.status;

import com.huawei.hms.kit.awareness.status.weather.Aqi;
import com.huawei.hms.kit.awareness.status.weather.DailyWeather;
import com.huawei.hms.kit.awareness.status.weather.HourlyWeather;
import com.huawei.hms.kit.awareness.status.weather.LiveInfo;
import com.huawei.hms.kit.awareness.status.weather.WeatherSituation;
import java.util.List;

/* loaded from: classes30.dex */
public interface WeatherStatus {
    Aqi getAqi();

    List<DailyWeather> getDailyWeather();

    List<HourlyWeather> getHourlyWeather();

    List<LiveInfo> getLiveInfo();

    WeatherSituation getWeatherSituation();
}
