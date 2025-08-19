package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MiniCardExtra implements Serializable {
    public final String app_id;
    public final String app_name;

    public final Object[] LIZ() {
        return new Object[]{this.app_id, this.app_name};
    }

    public final MiniCardExtra copy(String app_id, String app_name) {
        Intrinsics.checkNotNullParameter(app_id, "app_id");
        Intrinsics.checkNotNullParameter(app_name, "app_name");
        return new MiniCardExtra(app_id, app_name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MiniCardExtra) {
            return CheckNpe.checkEqual(((MiniCardExtra) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MiniCardExtra:%s,%s", LIZ());
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final String getApp_name() {
        return this.app_name;
    }

    public MiniCardExtra() {
        this("", "");
    }

    public MiniCardExtra(String app_id, String app_name) {
        Intrinsics.checkNotNullParameter(app_id, "app_id");
        Intrinsics.checkNotNullParameter(app_name, "app_name");
        this.app_id = app_id;
        this.app_name = app_name;
    }
}
