package com.bytedance.helios.api.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes21.dex */
public final class RuleInfo {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("register_type")
    public final String LIZIZ;

    @SerializedName("api_ids")
    public final List<Integer> LIZJ;

    @SerializedName("resource_ids")
    public final List<String> LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RuleInfo) {
            return CheckNpe.checkEqual(((RuleInfo) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RuleInfo:%s,%s,%s,%s", LIZJ());
    }

    public final List<Integer> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LIZLLL;
    }

    public RuleInfo() {
        this("", "manual", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public RuleInfo(String str, String str2, List<Integer> list, List<String> list2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
