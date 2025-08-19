package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DailyInfo implements Serializable {

    @SerializedName("date")
    public final String date;

    @SerializedName("info_map")
    public final HashMap<String, String> infoMap;

    public final Object[] LIZ() {
        return new Object[]{this.date, this.infoMap};
    }

    public final DailyInfo copy(String date, HashMap<String, String> infoMap) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        return new DailyInfo(date, infoMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DailyInfo) {
            return CheckNpe.checkEqual(((DailyInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DailyInfo:%s,%s", LIZ());
    }

    public final String getDate() {
        return this.date;
    }

    public final HashMap<String, String> getInfoMap() {
        return this.infoMap;
    }

    public DailyInfo(String date, HashMap<String, String> infoMap) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        this.date = date;
        this.infoMap = infoMap;
    }
}
