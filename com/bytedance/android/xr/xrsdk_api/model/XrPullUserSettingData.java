package com.bytedance.android.xr.xrsdk_api.model;

import X.C960050ayu;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class XrPullUserSettingData {
    public static final C960050ayu Companion = new Object() { // from class: X.0ayu
    };

    @SerializedName("video_invisible")
    public final int hideVideoCallEntrance;

    @SerializedName("is_degrade")
    public final int isDegrade;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.hideVideoCallEntrance), Integer.valueOf(this.isDegrade)};
    }

    public final XrPullUserSettingData copy(int i, int i2) {
        return new XrPullUserSettingData(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrPullUserSettingData) {
            return CheckNpe.checkEqual(((XrPullUserSettingData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrPullUserSettingData:%s,%s", getObjects());
    }

    public final int getHideVideoCallEntrance() {
        return this.hideVideoCallEntrance;
    }

    public final int isDegrade() {
        return this.isDegrade;
    }

    public XrPullUserSettingData() {
        this(1, -1);
    }

    public final boolean hideVideoCallEntrance() {
        if (this.hideVideoCallEntrance == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: isDegrade, reason: collision with other method in class */
    public final boolean m338isDegrade() {
        if (this.isDegrade == 1) {
            return true;
        }
        return false;
    }

    public XrPullUserSettingData(int i, int i2) {
        this.hideVideoCallEntrance = i;
        this.isDegrade = i2;
    }
}
