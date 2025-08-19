package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C1729930v0e;
import X.C1748690vUu;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class StraExitConfig implements Serializable, Parcelable {

    @SerializedName("dimension")
    public String dimension;

    @SerializedName("exitDays")
    public double exitDays;

    @SerializedName("exitScope")
    public String exitScope;

    @SerializedName("identifier")
    public String exitTrigger;

    @SerializedName("prefix")
    public String key;

    @SerializedName("threshold")
    public int threshold;
    public static final Parcelable.Creator<StraExitConfig> CREATOR = new C445510HSg(StraExitConfig.class);
    public static final C1729930v0e Companion = new Object() { // from class: X.0v0e
    };
    public static final String EXIT_TRIGGER_CLICK = "click_btn";
    public static final String EXIT_TRIGGER_EXIT_CONVERSATION = "exit_conversation";
    public static final String EXIT_TRIGGER_SHOW_NOT_CLICK = "show_not_click";
    public static final String EXIT_TRIGGER_FOREVER_AFTER_EXIT_COUNT = "forever_after_exit_count";
    public static final String EXIT_TRIGGER_SHOW_COUNT_NOT_CLICK = "show_count_not_click";
    public static final String EXIT_TRIGGER_TASK_FINISH = "complete_feature";
    public static final String DIMENSION_CONVERSATION = "conversation";
    public static final String DIMENSION_DEVICE = "device";
    public static final String DIMENSION_USER = "user";
    public static final String EXIT_SOCPE_BTN = "btnExit";
    public static final String EXIT_SOCPE_CONFIG = "configExit";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeString(this.exitTrigger);
        parcel.writeDouble(this.exitDays);
        parcel.writeInt(this.threshold);
        parcel.writeString(this.dimension);
        parcel.writeString(this.exitScope);
    }

    public final String getDimension() {
        return this.dimension;
    }

    public final double getExitDays() {
        return this.exitDays;
    }

    public final String getExitScope() {
        return this.exitScope;
    }

    public final String getExitTrigger() {
        return this.exitTrigger;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getThreshold() {
        return this.threshold;
    }

    public StraExitConfig() {
        this.key = "";
        this.exitTrigger = "";
        this.dimension = "";
        this.exitScope = "";
    }

    public final boolean isValidData() {
        if (C1748690vUu.LIZ(this.key) && C1748690vUu.LIZ(this.exitTrigger) && this.exitDays > 0.0d && this.threshold > 0 && C1748690vUu.LIZ(this.dimension) && C1748690vUu.LIZ(this.exitScope)) {
            return true;
        }
        return false;
    }

    public final void setDimension(String str) {
        this.dimension = str;
    }

    public final void setExitDays(double d) {
        this.exitDays = d;
    }

    public final void setExitScope(String str) {
        this.exitScope = str;
    }

    public final void setExitTrigger(String str) {
        this.exitTrigger = str;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setThreshold(int i) {
        this.threshold = i;
    }

    public StraExitConfig(Parcel parcel) {
        this.key = "";
        this.exitTrigger = "";
        this.dimension = "";
        this.exitScope = "";
        this.key = parcel.readString();
        this.exitTrigger = parcel.readString();
        this.exitDays = parcel.readDouble();
        this.threshold = parcel.readInt();
        this.dimension = parcel.readString();
        this.exitScope = parcel.readString();
    }
}
