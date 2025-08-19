package com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol;

import X.C1910490zhs;
import X.C319570CXw;
import X.C975380bNd;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeNode {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("subType")
    public String LIZIZ;

    @SerializedName("updateType")
    public String LIZJ;

    @SerializedName("data")
    public Map<String, Object> LIZLLL;

    @SerializedName("style")
    public C1910490zhs LJ;

    @SerializedName("config")
    public final C319570CXw LJFF;

    @SerializedName("template")
    public Map<String, String> LJI;

    @SerializedName("trackParams")
    public final Map<String, Object> LJII;
    public String LJIIIIZZ;
    public final transient Lazy LJIIIZ;
    public Object rawData;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuessLikeNode)) {
            return false;
        }
        GuessLikeNode guessLikeNode = (GuessLikeNode) obj;
        return Intrinsics.areEqual(this.LIZ, guessLikeNode.LIZ) && Intrinsics.areEqual(this.LIZIZ, guessLikeNode.LIZIZ) && Intrinsics.areEqual(this.LIZJ, guessLikeNode.LIZJ) && Intrinsics.areEqual(this.LIZLLL, guessLikeNode.LIZLLL) && Intrinsics.areEqual(this.LJ, guessLikeNode.LJ) && Intrinsics.areEqual(this.LJFF, guessLikeNode.LJFF) && Intrinsics.areEqual(this.LJI, guessLikeNode.LJI) && Intrinsics.areEqual(this.LJII, guessLikeNode.LJII) && Intrinsics.areEqual(this.rawData, guessLikeNode.rawData);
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
        C1910490zhs c1910490zhs = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1910490zhs == null ? 0 : c1910490zhs.hashCode())) * 31;
        C319570CXw c319570CXw = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c319570CXw == null ? 0 : c319570CXw.hashCode())) * 31;
        Map<String, String> map2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Object obj = this.rawData;
        return iHashCode8 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikeNode(type=");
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
        sb.append(", trackParams=");
        sb.append(this.LJII);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C319570CXw LIZ() {
        return this.LJFF;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZLLL;
    }

    public final C1910490zhs LIZJ() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LJI() {
        return this.LJI;
    }

    public final Map<String, Object> LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public final void LJIILLIIL() {
        this.LIZ = "component";
    }

    public GuessLikeNode() {
        this(null, null, "refresh", null, null, null, null, null, null);
    }

    public final List<String> LIZLLL() {
        return ((C975380bNd) this.LJIIIZ.getValue()).LIZIZ;
    }

    public final String LJFF() {
        return ((C975380bNd) this.LJIIIZ.getValue()).LIZ;
    }

    public final boolean LJIIIZ() {
        return Intrinsics.areEqual(this.LIZ, "component");
    }

    public final boolean LJIIJ() {
        return Intrinsics.areEqual(this.LIZ, "container");
    }

    public final boolean LJIIJJI() {
        return Intrinsics.areEqual(this.LIZ, "group");
    }

    public final void LJIIL(Map<String, Object> map) {
        this.LIZLLL = map;
    }

    public final void LJIILIIL(C1910490zhs c1910490zhs) {
        this.LJ = c1910490zhs;
    }

    public final void LJIILL(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIZILJ(String str) {
        this.LIZJ = str;
    }

    public final void LJIILJJIL(List<String> list) {
        ((C975380bNd) this.LJIIIZ.getValue()).LIZIZ = list;
    }

    public GuessLikeNode(String str, String str2, String str3, Map<String, Object> map, C1910490zhs c1910490zhs, C319570CXw c319570CXw, Map<String, String> map2, Map<String, ? extends Object> map3, Object obj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
        this.LJ = c1910490zhs;
        this.LJFF = c319570CXw;
        this.LJI = map2;
        this.LJII = map3;
        this.rawData = obj;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(108));
    }
}
