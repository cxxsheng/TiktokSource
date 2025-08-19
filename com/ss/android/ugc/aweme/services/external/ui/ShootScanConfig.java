package com.ss.android.ugc.aweme.services.external.ui;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ShootScanConfig implements Serializable {
    public final boolean avoidLogin;
    public final boolean disableAutoJump;
    public final boolean enableAlbum;
    public final boolean enableArImage;
    public final boolean enableBackMain;
    public final boolean enableObject;
    public final boolean enablePublish;
    public final String enterFrom;
    public final boolean enterScan;
    public final String enterScanFrom;
    public final String extra;
    public final String landingTab;
    public final String perceptionScanId;

    public final ShootScanConfig copy(boolean z, String enterScanFrom, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2, String str3, String str4, boolean z8) {
        Intrinsics.checkNotNullParameter(enterScanFrom, "enterScanFrom");
        return new ShootScanConfig(z, enterScanFrom, str, z2, z3, z4, z5, z6, z7, str2, str3, str4, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShootScanConfig)) {
            return false;
        }
        ShootScanConfig shootScanConfig = (ShootScanConfig) obj;
        return this.enterScan == shootScanConfig.enterScan && Intrinsics.areEqual(this.enterScanFrom, shootScanConfig.enterScanFrom) && Intrinsics.areEqual(this.enterFrom, shootScanConfig.enterFrom) && this.enableObject == shootScanConfig.enableObject && this.enableArImage == shootScanConfig.enableArImage && this.enablePublish == shootScanConfig.enablePublish && this.enableAlbum == shootScanConfig.enableAlbum && this.enableBackMain == shootScanConfig.enableBackMain && this.disableAutoJump == shootScanConfig.disableAutoJump && Intrinsics.areEqual(this.perceptionScanId, shootScanConfig.perceptionScanId) && Intrinsics.areEqual(this.extra, shootScanConfig.extra) && Intrinsics.areEqual(this.landingTab, shootScanConfig.landingTab) && this.avoidLogin == shootScanConfig.avoidLogin;
    }

    public int hashCode() {
        int iHashCode = (((this.enterScan ? 1231 : 1237) * 31) + this.enterScanFrom.hashCode()) * 31;
        String str = this.enterFrom;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.enableObject ? 1231 : 1237)) * 31) + (this.enableArImage ? 1231 : 1237)) * 31) + (this.enablePublish ? 1231 : 1237)) * 31) + (this.enableAlbum ? 1231 : 1237)) * 31) + (this.enableBackMain ? 1231 : 1237)) * 31) + (this.disableAutoJump ? 1231 : 1237)) * 31;
        String str2 = this.perceptionScanId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.landingTab;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.avoidLogin ? 1231 : 1237);
    }

    public String toString() {
        return "ShootScanConfig(enterScan=" + this.enterScan + ", enterScanFrom=" + this.enterScanFrom + ", enterFrom=" + this.enterFrom + ", enableObject=" + this.enableObject + ", enableArImage=" + this.enableArImage + ", enablePublish=" + this.enablePublish + ", enableAlbum=" + this.enableAlbum + ", enableBackMain=" + this.enableBackMain + ", disableAutoJump=" + this.disableAutoJump + ", perceptionScanId=" + this.perceptionScanId + ", extra=" + this.extra + ", landingTab=" + this.landingTab + ", avoidLogin=" + this.avoidLogin + ')';
    }

    public final boolean getAvoidLogin() {
        return this.avoidLogin;
    }

    public final boolean getDisableAutoJump() {
        return this.disableAutoJump;
    }

    public final boolean getEnableAlbum() {
        return this.enableAlbum;
    }

    public final boolean getEnableArImage() {
        return this.enableArImage;
    }

    public final boolean getEnableBackMain() {
        return this.enableBackMain;
    }

    public final boolean getEnableObject() {
        return this.enableObject;
    }

    public final boolean getEnablePublish() {
        return this.enablePublish;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getEnterScan() {
        return this.enterScan;
    }

    public final String getEnterScanFrom() {
        return this.enterScanFrom;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getLandingTab() {
        return this.landingTab;
    }

    public final String getPerceptionScanId() {
        return this.perceptionScanId;
    }

    public ShootScanConfig() {
        this(false, "", null, true, true, true, true, true, false, null, null, null, false);
    }

    public ShootScanConfig(boolean z, String enterScanFrom, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2, String str3, String str4, boolean z8) {
        Intrinsics.checkNotNullParameter(enterScanFrom, "enterScanFrom");
        this.enterScan = z;
        this.enterScanFrom = enterScanFrom;
        this.enterFrom = str;
        this.enableObject = z2;
        this.enableArImage = z3;
        this.enablePublish = z4;
        this.enableAlbum = z5;
        this.enableBackMain = z6;
        this.disableAutoJump = z7;
        this.perceptionScanId = str2;
        this.extra = str3;
        this.landingTab = str4;
        this.avoidLogin = z8;
    }
}
