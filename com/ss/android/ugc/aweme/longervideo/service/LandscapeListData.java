package com.ss.android.ugc.aweme.longervideo.service;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeListData {
    public static final /* synthetic */ int LJFF = 0;
    public final List<Aweme> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final List<Aweme> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LandscapeListData)) {
            return false;
        }
        LandscapeListData landscapeListData = (LandscapeListData) obj;
        return Intrinsics.areEqual(this.LIZ, landscapeListData.LIZ) && this.LIZIZ == landscapeListData.LIZIZ && this.LIZJ == landscapeListData.LIZJ && this.LIZLLL == landscapeListData.LIZLLL && Intrinsics.areEqual(this.LJ, landscapeListData.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<Aweme> list = this.LJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandscapeListData(awemeList=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", pausePlay=");
        sb.append(this.LIZJ);
        sb.append(", isMute=");
        sb.append(this.LIZLLL);
        sb.append(", lvAwemeList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        int size = this.LIZ.size();
        int i = this.LIZIZ;
        if (i >= 0 && i < size) {
            return this.LIZ.get(i);
        }
        return null;
    }

    public /* synthetic */ LandscapeListData(boolean z, boolean z2, int i, List list, int i2) {
        this(z, (i2 & 8) != 0 ? false : z2, i, list, (List) null);
    }

    public LandscapeListData(boolean z, boolean z2, int i, List awemeList, List list) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.LIZ = awemeList;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = list;
    }
}
