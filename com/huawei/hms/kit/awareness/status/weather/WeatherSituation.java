package com.huawei.hms.kit.awareness.status.weather;

/* loaded from: classes30.dex */
public class WeatherSituation {
    public final City city;
    public final Situation situation;

    public WeatherSituation(City city, Situation situation) {
        this.city = city;
        this.situation = situation;
    }

    public City getCity() {
        return this.city;
    }

    public Situation getSituation() {
        return this.situation;
    }
}
