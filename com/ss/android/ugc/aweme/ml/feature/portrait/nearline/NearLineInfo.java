package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NearLineInfo implements Serializable {

    @SerializedName("info_map")
    public final HashMap<String, String> infoMap;

    @SerializedName("interval")
    public final long interval;

    @SerializedName("timestamp")
    public final long timestamp;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.timestamp), Long.valueOf(this.interval), this.infoMap};
    }

    public final NearLineInfo copy(long j, long j2, HashMap<String, String> infoMap) {
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        return new NearLineInfo(j, j2, infoMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearLineInfo) {
            return CheckNpe.checkEqual(((NearLineInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearLineInfo:%s,%s,%s", LIZ());
    }

    public final HashMap<String, String> getInfoMap() {
        return this.infoMap;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public NearLineInfo(long j, long j2, HashMap<String, String> infoMap) {
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        this.timestamp = j;
        this.interval = j2;
        this.infoMap = infoMap;
    }
}
