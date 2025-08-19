package com.bytedance.android.ug.legacy.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class DesktopAppAuthorizeSetting {
    public final boolean douyinEnable;
    public final boolean huoshanEnable;
    public final boolean liteEnable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.douyinEnable), Boolean.valueOf(this.liteEnable), Boolean.valueOf(this.huoshanEnable)};
    }

    public final DesktopAppAuthorizeSetting copy(boolean z, boolean z2, boolean z3) {
        return new DesktopAppAuthorizeSetting(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DesktopAppAuthorizeSetting) {
            return CheckNpe.checkEqual(((DesktopAppAuthorizeSetting) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DesktopAppAuthorizeSetting:%s,%s,%s", getObjects());
    }

    public final boolean getDouyinEnable() {
        return this.douyinEnable;
    }

    public final boolean getHuoshanEnable() {
        return this.huoshanEnable;
    }

    public final boolean getLiteEnable() {
        return this.liteEnable;
    }

    public DesktopAppAuthorizeSetting() {
        this(true, true, false);
    }

    public DesktopAppAuthorizeSetting(boolean z, boolean z2, boolean z3) {
        this.douyinEnable = z;
        this.liteEnable = z2;
        this.huoshanEnable = z3;
    }
}
