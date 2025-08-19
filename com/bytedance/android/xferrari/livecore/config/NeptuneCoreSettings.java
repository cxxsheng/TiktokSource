package com.bytedance.android.xferrari.livecore.config;

import X.C1818920xKB;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NeptuneCoreSettings {
    public static final C1818920xKB Companion = new Object() { // from class: X.0xKB
    };

    @SerializedName("RtcBase")
    public final CommonParams rtcBase;

    @SerializedName("videoEffectHeight")
    public int videoEffectHeight;

    @SerializedName("videoEffectWidth")
    public int videoEffectWidth;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.videoEffectWidth), Integer.valueOf(this.videoEffectHeight), this.rtcBase};
    }

    public final NeptuneCoreSettings copy(int i, int i2, CommonParams rtcBase) {
        Intrinsics.checkNotNullParameter(rtcBase, "rtcBase");
        return new NeptuneCoreSettings(i, i2, rtcBase);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NeptuneCoreSettings) {
            return CheckNpe.checkEqual(((NeptuneCoreSettings) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NeptuneCoreSettings:%s,%s,%s", getObjects());
    }

    public final CommonParams getRtcBase() {
        return this.rtcBase;
    }

    public final int getVideoEffectHeight() {
        return this.videoEffectHeight;
    }

    public final int getVideoEffectWidth() {
        return this.videoEffectWidth;
    }

    public NeptuneCoreSettings() {
        this(544, 960, new CommonParams(1000000, 540, 960, 2, "AAC", "AAC-LC", "h264", "high", 15, ""));
    }

    public final void setVideoEffectHeight(int i) {
        this.videoEffectHeight = i;
    }

    public final void setVideoEffectWidth(int i) {
        this.videoEffectWidth = i;
    }

    public NeptuneCoreSettings(int i, int i2, CommonParams rtcBase) {
        Intrinsics.checkNotNullParameter(rtcBase, "rtcBase");
        this.videoEffectWidth = i;
        this.videoEffectHeight = i2;
        this.rtcBase = rtcBase;
    }
}
