package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CKResourceHookRequirementsABConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("unused_model_names")
    public String[] modelNames = new String[0];

    public final boolean getEnable() {
        return this.enable;
    }

    public final String[] getModelNames() {
        return this.modelNames;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setModelNames(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.modelNames = strArr;
    }
}
