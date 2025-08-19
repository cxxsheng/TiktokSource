package com.huawei.hms.kit.awareness.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.status.WeatherStatus;
import com.huawei.hms.kit.awareness.status.weather.Aqi;
import com.huawei.hms.kit.awareness.status.weather.DailyWeather;
import com.huawei.hms.kit.awareness.status.weather.HourlyWeather;
import com.huawei.hms.kit.awareness.status.weather.LiveInfo;
import com.huawei.hms.kit.awareness.status.weather.WeatherSituation;
import java.util.List;

/* loaded from: classes30.dex */
public class h implements Parcelable, WeatherStatus {
    public static final Parcelable.Creator<h> CREATOR = new Parcelable.Creator<h>() { // from class: com.huawei.hms.kit.awareness.b.h.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i) {
            return new h[i];
        }
    };
    public final com.huawei.hms.kit.awareness.barrier.internal.b.i a;

    public h(Parcel parcel) {
        this.a = (com.huawei.hms.kit.awareness.barrier.internal.b.i) parcel.readParcelable(com.huawei.hms.kit.awareness.barrier.internal.b.i.class.getClassLoader());
    }

    public h(com.huawei.hms.kit.awareness.barrier.internal.b.i iVar) {
        this.a = iVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.status.WeatherStatus
    public Aqi getAqi() {
        return this.a.b();
    }

    @Override // com.huawei.hms.kit.awareness.status.WeatherStatus
    public List<DailyWeather> getDailyWeather() {
        return this.a.f();
    }

    @Override // com.huawei.hms.kit.awareness.status.WeatherStatus
    public List<HourlyWeather> getHourlyWeather() {
        return this.a.g();
    }

    @Override // com.huawei.hms.kit.awareness.status.WeatherStatus
    public List<LiveInfo> getLiveInfo() {
        return this.a.h();
    }

    @Override // com.huawei.hms.kit.awareness.status.WeatherStatus
    public WeatherSituation getWeatherSituation() {
        return new WeatherSituation(this.a.a(), this.a.e());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
    }
}
