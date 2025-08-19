package com.bytedane.aweme.map.api.service;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class MapBaseConfig {
    public final Context context;
    public final boolean isAgree;
    public final boolean isContains;
    public final boolean isMapUseHttp;
    public final boolean isServiceUseHttp;
    public final boolean isShow;

    private Object[] getObjects() {
        return new Object[]{this.context, Boolean.valueOf(this.isContains), Boolean.valueOf(this.isShow), Boolean.valueOf(this.isAgree), Boolean.valueOf(this.isMapUseHttp), Boolean.valueOf(this.isServiceUseHttp)};
    }

    public final MapBaseConfig copy(Context context, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MapBaseConfig(context, z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MapBaseConfig) {
            return CheckNpe.checkEqual(((MapBaseConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MapBaseConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean isAgree() {
        return this.isAgree;
    }

    public final boolean isContains() {
        return this.isContains;
    }

    public final boolean isMapUseHttp() {
        return this.isMapUseHttp;
    }

    public final boolean isServiceUseHttp() {
        return this.isServiceUseHttp;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public MapBaseConfig(Context context, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isContains = z;
        this.isShow = z2;
        this.isAgree = z3;
        this.isMapUseHttp = z4;
        this.isServiceUseHttp = z5;
    }
}
