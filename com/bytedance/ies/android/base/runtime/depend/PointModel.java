package com.bytedance.ies.android.base.runtime.depend;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.location.IAdLocationDepend", imports = {}))
/* loaded from: classes17.dex */
public final class PointModel {
    public final double px;
    public final double py;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.px), Double.valueOf(this.py)};
    }

    public final PointModel copy(double d, double d2) {
        return new PointModel(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PointModel) {
            return CheckNpe.checkEqual(((PointModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PointModel:%s,%s", getObjects());
    }

    public final double getPx() {
        return this.px;
    }

    public final double getPy() {
        return this.py;
    }

    public PointModel(double d, double d2) {
        this.px = d;
        this.py = d2;
    }
}
