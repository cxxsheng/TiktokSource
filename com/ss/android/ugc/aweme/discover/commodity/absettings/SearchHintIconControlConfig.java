package com.ss.android.ugc.aweme.discover.commodity.absettings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class SearchHintIconControlConfig {

    @SerializedName("search_ecom_advantage_point_enable")
    public final boolean enable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable)};
    }

    public final SearchHintIconControlConfig copy(boolean z) {
        return new SearchHintIconControlConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchHintIconControlConfig) {
            return CheckNpe.checkEqual(((SearchHintIconControlConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchHintIconControlConfig:%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public SearchHintIconControlConfig() {
        this(true);
    }

    public SearchHintIconControlConfig(boolean z) {
        this.enable = z;
    }
}
