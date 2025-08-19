package com.example.ug.explore.api.widget.signal.config;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DesktopSignal implements Serializable {
    public final String consumerScene;
    public final SignalInfo signalInfo;

    public final DesktopSignal copy(String consumerScene, SignalInfo signalInfo) {
        Intrinsics.checkNotNullParameter(consumerScene, "consumerScene");
        Intrinsics.checkNotNullParameter(signalInfo, "signalInfo");
        return new DesktopSignal(consumerScene, signalInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DesktopSignal)) {
            return false;
        }
        DesktopSignal desktopSignal = (DesktopSignal) obj;
        return Intrinsics.areEqual(this.consumerScene, desktopSignal.consumerScene) && Intrinsics.areEqual(this.signalInfo, desktopSignal.signalInfo);
    }

    public int hashCode() {
        return (this.consumerScene.hashCode() * 31) + this.signalInfo.hashCode();
    }

    public final String getConsumerScene() {
        return this.consumerScene;
    }

    public final SignalInfo getSignalInfo() {
        return this.signalInfo;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public DesktopSignal(String consumerScene, SignalInfo signalInfo) {
        Intrinsics.checkNotNullParameter(consumerScene, "consumerScene");
        Intrinsics.checkNotNullParameter(signalInfo, "signalInfo");
        this.consumerScene = consumerScene;
        this.signalInfo = signalInfo;
    }
}
