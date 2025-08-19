package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public class UserPreferSettings {

    @SerializedName("display_time")
    public Integer displayTime;

    @SerializedName("n")
    public Integer n;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("t")
    public Integer f10317t;

    @SerializedName("v")
    public Integer v;

    public Integer getDisplayTime() throws NullValueException {
        Integer num = this.displayTime;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getN() throws NullValueException {
        Integer num = this.n;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getT() throws NullValueException {
        Integer num = this.f10317t;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getV() throws NullValueException {
        Integer num = this.v;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
