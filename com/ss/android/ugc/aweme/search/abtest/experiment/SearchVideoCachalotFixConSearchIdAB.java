package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_video_cachalot_fix_con_search_id_ab")
/* loaded from: classes15.dex */
public final class SearchVideoCachalotFixConSearchIdAB {
    public static final SearchVideoCachalotFixConSearchIdAB INSTANCE = new SearchVideoCachalotFixConSearchIdAB();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(440));

    public final String getFallbackSearchIdIfNeed(int i, String str, SearchAwemeFeedList searchAwemeFeedList) {
        String imprId;
        Integer numValueOf;
        Integer numValueOf2;
        LogPbBean logPb;
        LogPbBean logPb2;
        LogPbBean logPb3;
        boolean z = true;
        String imprId2 = null;
        if (i <= 0 || ((str != null && str.length() != 0) || ((Number) LIZ.getValue()).intValue() != 1 || searchAwemeFeedList == null || (logPb3 = searchAwemeFeedList.getLogPb()) == null || (imprId = logPb3.getImprId()) == null || imprId.length() == 0)) {
            imprId = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getFallbackSearchIdIfNeed] returned:");
        sb.append(imprId);
        sb.append(" enable:");
        if (((Number) LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        sb.append(z);
        sb.append(" cursor:");
        sb.append(i);
        sb.append(" searchId:");
        sb.append(str);
        sb.append(" list:");
        if (searchAwemeFeedList != null) {
            numValueOf = Integer.valueOf(searchAwemeFeedList.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" logPb:");
        if (searchAwemeFeedList != null && (logPb2 = searchAwemeFeedList.getLogPb()) != null) {
            numValueOf2 = Integer.valueOf(logPb2.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" imprId:");
        if (searchAwemeFeedList != null && (logPb = searchAwemeFeedList.getLogPb()) != null) {
            imprId2 = logPb.getImprId();
        }
        sb.append(imprId2);
        StringBuilderCache.release(sb);
        return imprId;
    }
}
