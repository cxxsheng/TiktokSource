package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CleanModelByDBABConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("update_db_data")
    public boolean updateDBData = true;

    @SerializedName("strict_mode_day")
    public int strictModeDay = 3;

    @SerializedName("strict_mode_model_array")
    public String[] strictModeModelArray = new String[0];

    @SerializedName("lenient_mode_day")
    public int lenientModeDay = 21;

    @SerializedName("lenient_mode_model_array")
    public String[] lenientModeModelArray = new String[0];

    @SerializedName("default_mode_day")
    public int defaultModeDay = 14;

    public final int getDefaultModeDay() {
        return this.defaultModeDay;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getLenientModeDay() {
        return this.lenientModeDay;
    }

    public final String[] getLenientModeModelArray() {
        return this.lenientModeModelArray;
    }

    public final int getStrictModeDay() {
        return this.strictModeDay;
    }

    public final String[] getStrictModeModelArray() {
        return this.strictModeModelArray;
    }

    public final boolean getUpdateDBData() {
        return this.updateDBData;
    }

    public final void setDefaultModeDay(int i) {
        this.defaultModeDay = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setLenientModeDay(int i) {
        this.lenientModeDay = i;
    }

    public final void setStrictModeDay(int i) {
        this.strictModeDay = i;
    }

    public final void setUpdateDBData(boolean z) {
        this.updateDBData = z;
    }

    public final void setLenientModeModelArray(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.lenientModeModelArray = strArr;
    }

    public final void setStrictModeModelArray(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.strictModeModelArray = strArr;
    }
}
