package com.bytedance.ies.ugc.aweme.learning.model;

import X.C0G5Z;
import X.C1167510gNW;
import X.C1167560gNb;
import X.C414000G5b;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1331780keT;
import X.InterfaceC422200GaF;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.young.SortInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FeedLearningResponse extends CommonResponse implements InterfaceC422200GaF, InterfaceC1331780keT, InterfaceC1167540gNZ {

    @SerializedName("data")
    public List<C414000G5b> a;
    public boolean b;
    public String c;
    public BaseHttpRequestInfo<?> d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedLearningResponse)) {
            return false;
        }
        FeedLearningResponse feedLearningResponse = (FeedLearningResponse) obj;
        return Intrinsics.areEqual(this.a, feedLearningResponse.a) && this.b == feedLearningResponse.b;
    }

    @Override // X.InterfaceC1167540gNZ
    public final /* synthetic */ C1167510gNW getRequestLog() {
        return C1167560gNb.LIZ(this);
    }

    public final int hashCode() {
        List<C414000G5b> list = this.a;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.b ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedLearningResponse(feedLearningDataList=");
        sb.append(this.a);
        sb.append(", fromCache=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C414000G5b> LJJLJ() {
        return this.a;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.d;
    }

    @Override // X.InterfaceC422200GaF
    public final LogPbBean getLogPb() {
        return getLogPB();
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        String str = this.c;
        if (str == null) {
            return "";
        }
        return str;
    }

    public FeedLearningResponse() {
        this(new ArrayList(), false);
    }

    public final void LJJLIIJ() {
        ArrayList arrayList = new ArrayList();
        List<C414000G5b> list = this.a;
        if (list != null) {
            boolean z = false;
            for (C414000G5b c414000G5b : list) {
                Aweme awemeLIZIZ = c414000G5b.LIZIZ();
                if (awemeLIZIZ != null && awemeLIZIZ.learningCardType == 2) {
                    if (!z) {
                        arrayList.add(c414000G5b);
                        z = true;
                    }
                } else {
                    arrayList.add(c414000G5b);
                }
            }
        }
        this.a = arrayList;
    }

    public final List<Aweme> LJJLIIIJLJLI() {
        String strLIZ;
        String strLIZIZ;
        String strLIZJ;
        List<C414000G5b> list = this.a;
        if (list != null && !list.isEmpty()) {
            List<C414000G5b> list2 = this.a;
            Intrinsics.checkNotNull(list2);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                C414000G5b c414000G5b = (C414000G5b) obj;
                if (c414000G5b.LIZIZ() != null && c414000G5b.LIZJ() == CardType.NORMAL.getType()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C414000G5b c414000G5b2 = (C414000G5b) it.next();
                Aweme awemeLIZIZ = c414000G5b2.LIZIZ();
                Intrinsics.checkNotNull(awemeLIZIZ);
                awemeLIZIZ.setAwemePosition(c414000G5b2.LJIIJ);
                Aweme awemeLIZIZ2 = c414000G5b2.LIZIZ();
                Intrinsics.checkNotNull(awemeLIZIZ2);
                awemeLIZIZ2.isRelatedVideo = c414000G5b2.LJI();
                Aweme awemeLIZIZ3 = c414000G5b2.LIZIZ();
                Intrinsics.checkNotNull(awemeLIZIZ3);
                awemeLIZIZ3.isUserInterestedTag = c414000G5b2.LJII();
                Aweme awemeLIZIZ4 = c414000G5b2.LIZIZ();
                Intrinsics.checkNotNull(awemeLIZIZ4);
                C0G5Z c0g5zLJ = c414000G5b2.LJ();
                String strLIZLLL = null;
                if (c0g5zLJ != null) {
                    strLIZ = c0g5zLJ.LIZ();
                } else {
                    strLIZ = null;
                }
                C0G5Z c0g5zLJ2 = c414000G5b2.LJ();
                if (c0g5zLJ2 != null) {
                    strLIZIZ = c0g5zLJ2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                C0G5Z c0g5zLJ3 = c414000G5b2.LJ();
                if (c0g5zLJ3 != null) {
                    strLIZJ = c0g5zLJ3.LIZJ();
                } else {
                    strLIZJ = null;
                }
                C0G5Z c0g5zLJ4 = c414000G5b2.LJ();
                if (c0g5zLJ4 != null) {
                    strLIZLLL = c0g5zLJ4.LIZLLL();
                }
                awemeLIZIZ4.setSortInfo(new SortInfo(strLIZ, strLIZIZ, strLIZJ, strLIZLLL));
                Aweme awemeLIZIZ5 = c414000G5b2.LIZIZ();
                Intrinsics.checkNotNull(awemeLIZIZ5);
                arrayList2.add(awemeLIZIZ5);
            }
            return arrayList2;
        }
        return new ArrayList();
    }

    public final void LJJLJLI(List<C414000G5b> list) {
        this.a = list;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.c = str;
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.d = baseHttpRequestInfo;
    }

    public final boolean LJJLIIIJLLLLLLLZ(String aid) {
        String aid2;
        Object next;
        Intrinsics.checkNotNullParameter(aid, "aid");
        List<C414000G5b> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                aid2 = null;
                if (it.hasNext()) {
                    next = it.next();
                    Aweme awemeLIZIZ = ((C414000G5b) next).LIZIZ();
                    if (awemeLIZIZ != null) {
                        aid2 = awemeLIZIZ.getAid();
                    }
                } else {
                    return false;
                }
            } while (!Intrinsics.areEqual(aid2, aid));
            if (next != null) {
                List<C414000G5b> list2 = this.a;
                Intrinsics.checkNotNull(list2);
                return list2.remove(next);
            }
            return false;
        }
        return false;
    }

    public FeedLearningResponse(List<C414000G5b> list, boolean z) {
        this.a = list;
        this.b = z;
    }
}
