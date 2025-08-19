package com.ss.android.ugc.aweme.qrcode.presenter;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PerceptionScanStartParam implements Serializable {
    public boolean avoidLogin;
    public final boolean cameraOnly;
    public boolean disableAutoJump;
    public final boolean finishAfterScan;
    public String landingTab;
    public final int pageFrom;
    public String scene = "";
    public String enterFrom = "";

    public final boolean getAvoidLogin() {
        return this.avoidLogin;
    }

    public final boolean getCameraOnly() {
        return this.cameraOnly;
    }

    public final boolean getDisableAutoJump() {
        return this.disableAutoJump;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getFinishAfterScan() {
        return this.finishAfterScan;
    }

    public final String getLandingTab() {
        return this.landingTab;
    }

    public final int getPageFrom() {
        return this.pageFrom;
    }

    public final String getScene() {
        return this.scene;
    }

    public final void setAvoidLogin(boolean z) {
        this.avoidLogin = z;
    }

    public final void setDisableAutoJump(boolean z) {
        this.disableAutoJump = z;
    }

    public final void setLandingTab(String str) {
        this.landingTab = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public PerceptionScanStartParam(boolean z, int i, boolean z2) {
        this.finishAfterScan = z;
        this.pageFrom = i;
        this.cameraOnly = z2;
    }
}
