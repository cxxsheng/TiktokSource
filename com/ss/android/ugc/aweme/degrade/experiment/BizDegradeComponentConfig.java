package com.ss.android.ugc.aweme.degrade.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BizDegradeComponentConfig {

    @SerializedName("disabled_component_group")
    public String[] disabledComponentGroups = new String[0];

    @SerializedName("disabled_component")
    public String[] disabledComponents = new String[0];

    public final String[] getDisabledComponentGroups() {
        return this.disabledComponentGroups;
    }

    public final String[] getDisabledComponents() {
        return this.disabledComponents;
    }

    public final void setDisabledComponentGroups(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.disabledComponentGroups = strArr;
    }

    public final void setDisabledComponents(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.disabledComponents = strArr;
    }
}
