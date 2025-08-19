package com.bytedance.android.xr.xrsdkapi.base.setting;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class XrEffectGameEntranceModel {
    public final int entrance_in_call;
    public final int entrance_in_im;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.entrance_in_call), Integer.valueOf(this.entrance_in_im)};
    }

    public final XrEffectGameEntranceModel copy(int i, int i2) {
        return new XrEffectGameEntranceModel(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrEffectGameEntranceModel) {
            return CheckNpe.checkEqual(((XrEffectGameEntranceModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrEffectGameEntranceModel:%s,%s", getObjects());
    }

    public final int getEntrance_in_call() {
        return this.entrance_in_call;
    }

    public final int getEntrance_in_im() {
        return this.entrance_in_im;
    }

    public XrEffectGameEntranceModel() {
        this(1, 1);
    }

    public XrEffectGameEntranceModel(int i, int i2) {
        this.entrance_in_call = i;
        this.entrance_in_im = i2;
    }
}
