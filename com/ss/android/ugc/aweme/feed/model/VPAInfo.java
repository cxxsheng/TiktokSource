package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes54.dex */
public final class VPAInfo implements Serializable {

    @SerializedName("show_info_bar_type")
    public final int infoBarType;

    @SerializedName("show_opt_out_button")
    public final boolean showOptOut;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.showOptOut), Integer.valueOf(this.infoBarType)};
    }

    public final VPAInfo copy(boolean z, int i) {
        return new VPAInfo(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VPAInfo) {
            return CheckNpe.checkEqual(((VPAInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VPAInfo:%s,%s", LIZ());
    }

    public final int getInfoBarType() {
        return this.infoBarType;
    }

    public final boolean getShowOptOut() {
        return this.showOptOut;
    }

    public VPAInfo() {
        this(false, 0);
    }

    public VPAInfo(boolean z, int i) {
        this.showOptOut = z;
        this.infoBarType = i;
    }
}
