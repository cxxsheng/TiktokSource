package com.ss.android.ugc.aweme.setting.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class PrivacyListSettingInfoModel implements Serializable {

    @SerializedName("total")
    public int total;

    @SerializedName("visible")
    public boolean visible;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.total), Boolean.valueOf(this.visible)};
    }

    public final PrivacyListSettingInfoModel copy(int i, boolean z) {
        return new PrivacyListSettingInfoModel(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrivacyListSettingInfoModel) {
            return CheckNpe.checkEqual(((PrivacyListSettingInfoModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrivacyListSettingInfoModel:%s,%s", getObjects());
    }

    public final int getTotal() {
        return this.total;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public PrivacyListSettingInfoModel() {
        this(0, false);
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    public PrivacyListSettingInfoModel(int i, boolean z) {
        this.total = i;
        this.visible = z;
    }
}
