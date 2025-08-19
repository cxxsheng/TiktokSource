package com.example.ug.explore.api.widget.signal.config;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SignalInfo implements Serializable {
    public final String info;
    public String signalSource;

    public final String getInfo() {
        return this.info;
    }

    public final String getSignalSource() {
        return this.signalSource;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void setSignalSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.signalSource = str;
    }

    public SignalInfo(String signalSource, String info) {
        Intrinsics.checkNotNullParameter(signalSource, "signalSource");
        Intrinsics.checkNotNullParameter(info, "info");
        this.signalSource = signalSource;
        this.info = info;
    }
}
