package com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes22.dex */
public final class TeenageModeSettingNew {
    public int innerType;
    public boolean minorMode;
    public int minorModeType;
    public int screenTime;

    private final int component3() {
        return this.minorModeType;
    }

    private final int component4() {
        return this.screenTime;
    }

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.minorMode), Integer.valueOf(this.innerType), Integer.valueOf(this.minorModeType), Integer.valueOf(this.screenTime)};
    }

    public final TeenageModeSettingNew copy(boolean z, int i, int i2, int i3) {
        return new TeenageModeSettingNew(z, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TeenageModeSettingNew) {
            return CheckNpe.checkEqual(((TeenageModeSettingNew) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TeenageModeSettingNew:%s,%s,%s,%s", getObjects());
    }

    public final int getInnerType() {
        return this.innerType;
    }

    public final boolean getMinorMode() {
        return this.minorMode;
    }

    public final int screenTime() {
        if (this.innerType != 3) {
            return this.screenTime;
        }
        return 0;
    }

    public final int minorModeType() {
        int i = this.innerType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return 0;
                }
                return -3;
            }
            return -2;
        }
        return this.minorModeType;
    }

    public final void setInnerType(int i) {
        this.innerType = i;
    }

    public final void setMinorMode(boolean z) {
        this.minorMode = z;
    }

    public TeenageModeSettingNew(boolean z, int i, int i2, int i3) {
        this.minorMode = z;
        this.innerType = i;
        this.minorModeType = i2;
        this.screenTime = i3;
    }
}
