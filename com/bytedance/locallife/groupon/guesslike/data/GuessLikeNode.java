package com.bytedance.locallife.groupon.guesslike.data;

import X.C1910500zht;
import X.C319560CXv;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.camera.sdk.BuildConfig;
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
    public C1910500zht LJ;

    @SerializedName("config")
    public final C319560CXv LJFF;

    @SerializedName("template")
    public Map<String, String> LJI;

    @SerializedName("trackParams")
    public final Map<String, Object> LJII;
    public final transient Lazy LJIIIIZZ;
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
        C1910500zht c1910500zht = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1910500zht == null ? 0 : c1910500zht.hashCode())) * 31;
        C319560CXv c319560CXv = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c319560CXv == null ? 0 : c319560CXv.hashCode())) * 31;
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

    public GuessLikeNode() {
        this(null, null, "refresh", null, null, null, null, null, null);
    }

    public GuessLikeNode(String str, String str2, String str3, Map<String, Object> map, C1910500zht c1910500zht, C319560CXv c319560CXv, Map<String, String> map2, Map<String, ? extends Object> map3, Object obj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
        this.LJ = c1910500zht;
        this.LJFF = c319560CXv;
        this.LJI = map2;
        this.LJII = map3;
        this.rawData = obj;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(BuildConfig.VERSION_CODE));
    }
}
