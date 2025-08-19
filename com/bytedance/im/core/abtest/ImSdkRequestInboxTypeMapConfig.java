package com.bytedance.im.core.abtest;

import com.bytedance.im.core.proto.IMCMD;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImSdkRequestInboxTypeMapConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("inbox_type_map")
    public final Map<Integer, Map<Integer, Integer>> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImSdkRequestInboxTypeMapConfig) {
            return CheckNpe.checkEqual(((ImSdkRequestInboxTypeMapConfig) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImSdkRequestInboxTypeMapConfig:%s,%s", LIZIZ());
    }

    public final Map<Integer, Map<Integer, Integer>> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public ImSdkRequestInboxTypeMapConfig() {
        this(true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(IMCMD.MARK_CONVERSATION_READ_V3.getValue()), MapsKt__MapsJVMKt.mapOf(TuplesKt.to(0, 1)))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImSdkRequestInboxTypeMapConfig(boolean z, Map<Integer, ? extends Map<Integer, Integer>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
