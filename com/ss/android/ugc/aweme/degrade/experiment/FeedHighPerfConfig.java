package com.ss.android.ugc.aweme.degrade.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class FeedHighPerfConfig {

    @SerializedName("degrade_limit_position")
    public int degradeLimitPosition;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_all_vv")
    public boolean enableAllVV;

    @SerializedName("degrade_mode")
    public int degradeMode = 1;

    @SerializedName("module_white_list")
    public String[] highPerfModuleWhiteList = new String[0];

    @SerializedName("module_black_list")
    public String[] highPerfModuleBlackList = new String[0];

    @SerializedName("just_first_fetch")
    public boolean justFirstFetch = true;

    public final int getDegradeLimitPosition() {
        return this.degradeLimitPosition;
    }

    public final int getDegradeMode() {
        return this.degradeMode;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableAllVV() {
        return this.enableAllVV;
    }

    public final String[] getHighPerfModuleBlackList() {
        return this.highPerfModuleBlackList;
    }

    public final String[] getHighPerfModuleWhiteList() {
        return this.highPerfModuleWhiteList;
    }

    public final boolean getJustFirstFetch() {
        return this.justFirstFetch;
    }

    public final void setDegradeLimitPosition(int i) {
        this.degradeLimitPosition = i;
    }

    public final void setDegradeMode(int i) {
        this.degradeMode = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableAllVV(boolean z) {
        this.enableAllVV = z;
    }

    public final void setJustFirstFetch(boolean z) {
        this.justFirstFetch = z;
    }

    public final void setHighPerfModuleBlackList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.highPerfModuleBlackList = strArr;
    }

    public final void setHighPerfModuleWhiteList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.highPerfModuleWhiteList = strArr;
    }
}
