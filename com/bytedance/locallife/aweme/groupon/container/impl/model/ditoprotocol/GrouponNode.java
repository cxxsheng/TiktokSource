package com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol;

import X.C1910480zhr;
import X.C1912530zlA;
import X.C973760bL1;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes17.dex */
public final class GrouponNode {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("subType")
    public String LIZIZ;

    @SerializedName("updateType")
    public String LIZJ;

    @SerializedName("data")
    public Map<String, Object> LIZLLL;

    @SerializedName("style")
    public C1910480zhr LJ;

    @SerializedName("config")
    public final C1912530zlA LJFF;

    @SerializedName("template")
    public Map<String, String> LJI;

    @SerializedName("events")
    public List<Object> LJII;

    @SerializedName("trackParams")
    public final Map<String, Object> LJIIIIZZ;
    public String LJIIIZ;
    public final transient Lazy LJIIJ;
    public Object rawData;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponNode)) {
            return false;
        }
        GrouponNode grouponNode = (GrouponNode) obj;
        return Intrinsics.areEqual(this.LIZ, grouponNode.LIZ) && Intrinsics.areEqual(this.LIZIZ, grouponNode.LIZIZ) && Intrinsics.areEqual(this.LIZJ, grouponNode.LIZJ) && Intrinsics.areEqual(this.LIZLLL, grouponNode.LIZLLL) && Intrinsics.areEqual(this.LJ, grouponNode.LJ) && Intrinsics.areEqual(this.LJFF, grouponNode.LJFF) && Intrinsics.areEqual(this.LJI, grouponNode.LJI) && Intrinsics.areEqual(this.LJII, grouponNode.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, grouponNode.LJIIIIZZ) && Intrinsics.areEqual(this.rawData, grouponNode.rawData);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        C1910480zhr c1910480zhr = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1910480zhr == null ? 0 : c1910480zhr.hashCode())) * 31;
        C1912530zlA c1912530zlA = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1912530zlA == null ? 0 : c1912530zlA.hashCode())) * 31;
        Map<String, String> map2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<Object> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Object obj = this.rawData;
        return iHashCode9 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponNode(type=");
        sb.append(this.LIZ);
        sb.append(", subType=");
        sb.append(this.LIZIZ);
        sb.append(", updateType=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(", style=");
        sb.append(this.LJ);
        sb.append(", config=");
        sb.append(this.LJFF);
        sb.append(", template=");
        sb.append(this.LJI);
        sb.append(", events=");
        sb.append(this.LJII);
        sb.append(", trackParams=");
        sb.append(this.LJIIIIZZ);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZLLL;
    }

    public final C1910480zhr LIZLLL() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final Map<String, String> LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public GrouponNode() {
        this(null, null, "refresh", null, null, null, null, null, null, null);
    }

    public final List<String> LJ() {
        return ((C973760bL1) this.LJIIJ.getValue()).LIZIZ;
    }

    public final boolean LJIIIIZZ() {
        if (LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    public final JsonObject LIZJ() {
        Object obj;
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            obj = map.get("card_rawdata");
        } else {
            obj = null;
        }
        if (!(obj instanceof JsonObject)) {
            return null;
        }
        return (JsonObject) obj;
    }

    public final int LIZIZ() {
        Object obj;
        Integer numValueOf;
        Map<String, Object> map = this.LIZLLL;
        if (map != null && (obj = map.get("version")) != null) {
            if (obj instanceof String) {
                numValueOf = StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj);
            } else if (obj instanceof Integer) {
                numValueOf = (Integer) obj;
            } else if (obj instanceof Number) {
                numValueOf = Integer.valueOf(((Number) obj).intValue());
            } else {
                return 0;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return 0;
        }
        return 0;
    }

    public final void LJIIIZ(Map<String, Object> map) {
        this.LIZLLL = map;
    }

    public final void LJIIJJI(String str) {
        this.LIZJ = str;
    }

    public final void LJIIJ(List<String> list) {
        ((C973760bL1) this.LJIIJ.getValue()).LIZIZ = list;
    }

    public GrouponNode(String str, String str2, String str3, Map<String, Object> map, C1910480zhr c1910480zhr, C1912530zlA c1912530zlA, Map<String, String> map2, List<Object> list, Map<String, ? extends Object> map3, Object obj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
        this.LJ = c1910480zhr;
        this.LJFF = c1912530zlA;
        this.LJI = map2;
        this.LJII = list;
        this.LJIIIIZZ = map3;
        this.rawData = obj;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(96));
    }
}
