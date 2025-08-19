package com.ss.android.ugc.aweme.shortvideo.ui.camera.landing;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RecordTabLandingStrategy implements Serializable {

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default")
    public final String f71default;

    @SerializedName("shoot_way")
    public final Map<String, String> shootWay;

    public final Object[] LIZ() {
        return new Object[]{this.f71default, this.shootWay};
    }

    public final RecordTabLandingStrategy copy(String str, Map<String, String> shootWay) {
        Intrinsics.checkNotNullParameter(str, "default");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return new RecordTabLandingStrategy(str, shootWay);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordTabLandingStrategy) {
            return CheckNpe.checkEqual(((RecordTabLandingStrategy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecordTabLandingStrategy:%s,%s", LIZ());
    }

    public final String getDefault() {
        return this.f71default;
    }

    public final Map<String, String> getShootWay() {
        return this.shootWay;
    }

    public RecordTabLandingStrategy() {
        this("", MapsKt__MapsKt.emptyMap());
    }

    public RecordTabLandingStrategy(String str, Map<String, String> shootWay) {
        Intrinsics.checkNotNullParameter(str, "default");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.f71default = str;
        this.shootWay = shootWay;
    }
}
