package com.ss.android.excitingvideo.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BaseRequestModel {
    public final ExcitingAdParamsModel LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final ExcitingAdParamsModel getAdParamsModel() {
        return this.LIZ;
    }

    public BaseRequestModel(ExcitingAdParamsModel adParamsModel) {
        Intrinsics.checkNotNullParameter(adParamsModel, "adParamsModel");
        this.LIZ = adParamsModel;
        this.LIZIZ = 1;
        this.LIZJ = 1;
    }
}
