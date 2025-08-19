package com.tt.miniapp.business.ui;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class BdpTitleBarState {
    public final boolean canAutoRestore;
    public final boolean isForceWhiteResourceStatusBar;
    public final boolean isRadius;
    public final boolean isShowRightView;
    public final boolean isShowStatusBar;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isShowStatusBar), Boolean.valueOf(this.isShowRightView), Boolean.valueOf(this.isForceWhiteResourceStatusBar), Boolean.valueOf(this.isRadius), Boolean.valueOf(this.canAutoRestore)};
    }

    public final BdpTitleBarState copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new BdpTitleBarState(z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpTitleBarState) {
            return CheckNpe.checkEqual(((BdpTitleBarState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpTitleBarState:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getCanAutoRestore() {
        return this.canAutoRestore;
    }

    public final boolean isForceWhiteResourceStatusBar() {
        return this.isForceWhiteResourceStatusBar;
    }

    public final boolean isRadius() {
        return this.isRadius;
    }

    public final boolean isShowRightView() {
        return this.isShowRightView;
    }

    public final boolean isShowStatusBar() {
        return this.isShowStatusBar;
    }

    public BdpTitleBarState() {
        this(true, true, false, false, true);
    }

    public BdpTitleBarState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.isShowStatusBar = z;
        this.isShowRightView = z2;
        this.isForceWhiteResourceStatusBar = z3;
        this.isRadius = z4;
        this.canAutoRestore = z5;
    }
}
