package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class PartSeeConfig {

    @SerializedName("private_share_alert_number")
    public final int alertNum;

    @SerializedName("private_post_tab_tip_number")
    public final int tabTipNum;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.tabTipNum), Integer.valueOf(this.alertNum)};
    }

    public final PartSeeConfig copy(int i, int i2) {
        return new PartSeeConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PartSeeConfig) {
            return CheckNpe.checkEqual(((PartSeeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PartSeeConfig:%s,%s", getObjects());
    }

    public final int getAlertNum() {
        return this.alertNum;
    }

    public final int getTabTipNum() {
        return this.tabTipNum;
    }

    public PartSeeConfig() {
        this(7, 1);
    }

    public PartSeeConfig(int i, int i2) {
        this.tabTipNum = i;
        this.alertNum = i2;
    }
}
