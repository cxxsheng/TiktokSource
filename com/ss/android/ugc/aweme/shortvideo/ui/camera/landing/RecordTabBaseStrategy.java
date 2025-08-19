package com.ss.android.ugc.aweme.shortvideo.ui.camera.landing;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RecordTabBaseStrategy implements Serializable {

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default")
    public final List<String> f70default;

    @SerializedName("shoot_way")
    public final Map<String, List<String>> shootWay;

    public final Object[] LIZ() {
        return new Object[]{this.f70default, this.shootWay};
    }

    public final RecordTabBaseStrategy copy(List<String> list, Map<String, ? extends List<String>> shootWay) {
        Intrinsics.checkNotNullParameter(list, "default");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return new RecordTabBaseStrategy(list, shootWay);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordTabBaseStrategy) {
            return CheckNpe.checkEqual(((RecordTabBaseStrategy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecordTabBaseStrategy:%s,%s", LIZ());
    }

    public final List<String> getDefault() {
        return this.f70default;
    }

    public final Map<String, List<String>> getShootWay() {
        return this.shootWay;
    }

    public RecordTabBaseStrategy() {
        this(CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordTabBaseStrategy(List<String> list, Map<String, ? extends List<String>> shootWay) {
        Intrinsics.checkNotNullParameter(list, "default");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.f70default = list;
        this.shootWay = shootWay;
    }
}
