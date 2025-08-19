package com.ss.android.ugc.pendant_base.enhance_pendant.feed;

import X.C776900USv;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class EnhanceVideoData {
    public final String LIZ;
    public final List<C776900USv> LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;

    public EnhanceVideoData() {
        this(null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnhanceVideoData)) {
            return false;
        }
        EnhanceVideoData enhanceVideoData = (EnhanceVideoData) obj;
        return Intrinsics.areEqual(this.LIZ, enhanceVideoData.LIZ) && Intrinsics.areEqual(this.LIZIZ, enhanceVideoData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, enhanceVideoData.LIZJ) && this.LIZLLL == enhanceVideoData.LIZLLL && this.LJ == enhanceVideoData.LJ && this.LJFF == enhanceVideoData.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C776900USv> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhanceVideoData(itemId=");
        sb.append(this.LIZ);
        sb.append(", goldRateList=");
        sb.append(this.LIZIZ);
        sb.append(", treatment=");
        sb.append(this.LIZJ);
        sb.append(", aumulativePlayTime=");
        sb.append(this.LIZLLL);
        sb.append(", curStartTime=");
        sb.append(this.LJ);
        sb.append(", isConsuming=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        int iBinarySearch$default;
        List<C776900USv> list;
        List<C776900USv> list2;
        C776900USv c776900USv;
        List<C776900USv> list3 = this.LIZIZ;
        if (list3 == null || (iBinarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(list3, 0, 0, new ALambdaS903S0100000_19(this, 667), 3, (Object) null)) < 0 || (list = this.LIZIZ) == null || iBinarySearch$default >= list.size() || (list2 = this.LIZIZ) == null || (c776900USv = list2.get(iBinarySearch$default)) == null) {
            return 0;
        }
        return c776900USv.LIZIZ();
    }

    public EnhanceVideoData(String str, String str2, List list, int i) {
        str = (i & 1) != 0 ? null : str;
        list = (i & 2) != 0 ? null : list;
        str2 = (i & 4) != 0 ? null : str2;
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = false;
    }
}
