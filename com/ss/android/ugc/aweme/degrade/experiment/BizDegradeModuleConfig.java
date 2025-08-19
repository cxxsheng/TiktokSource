package com.ss.android.ugc.aweme.degrade.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class BizDegradeModuleConfig {

    @SerializedName("degrade_anchor_modules")
    public String[] anchorDegradeModules = new String[0];

    @SerializedName("degrade_bottom_bar_modules")
    public String[] bottomBarDegradeModules = new String[0];

    @SerializedName("degrade_bottom_action_modules")
    public String[] bottomActionDegradeModules = new String[0];

    public final String[] getAnchorDegradeModules() {
        return this.anchorDegradeModules;
    }

    public final String[] getBottomActionDegradeModules() {
        return this.bottomActionDegradeModules;
    }

    public final String[] getBottomBarDegradeModules() {
        return this.bottomBarDegradeModules;
    }

    public final void setAnchorDegradeModules(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.anchorDegradeModules = strArr;
    }

    public final void setBottomActionDegradeModules(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.bottomActionDegradeModules = strArr;
    }

    public final void setBottomBarDegradeModules(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.bottomBarDegradeModules = strArr;
    }
}
