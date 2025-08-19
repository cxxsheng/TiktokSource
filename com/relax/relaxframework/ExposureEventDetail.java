package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ExposureEventDetail {
    public String exposureID;
    public String exposureScene;
    public int sign;

    public final String getExposureID() {
        return this.exposureID;
    }

    public final String getExposureScene() {
        return this.exposureScene;
    }

    public final int getSign() {
        return this.sign;
    }

    public final void setSign(int i) {
        this.sign = i;
    }

    public final void setExposureID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.exposureID = str;
    }

    public final void setExposureScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.exposureScene = str;
    }

    public ExposureEventDetail(int i, String exposureID, String exposureScene) {
        Intrinsics.checkNotNullParameter(exposureID, "exposureID");
        Intrinsics.checkNotNullParameter(exposureScene, "exposureScene");
        this.sign = i;
        this.exposureID = exposureID;
        this.exposureScene = exposureScene;
    }
}
