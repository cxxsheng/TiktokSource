package com.ss.android.ugc.aweme.discover.utils;

import X.AbstractC1023460cdB;
import X.AbstractC888220Ym9;
import X.C0Y1F;
import X.C0YOB;
import X.InterfaceC867750XuE;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.CloseInnerRerankInDeconstruct;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;

/* loaded from: classes15.dex */
public final class SearchReRankModelBuildUtils {
    @JvmStatic
    public static final AbstractC1023460cdB<?, ?> LIZ(Aweme aweme, Integer num, MultiColumnViewModel multiColumnViewModel, AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        String str;
        HashSet<String> hashSet;
        HashMap<String, Integer> map;
        String aid;
        if (CloseInnerRerankInDeconstruct.LIZ() && (AppMonitor.INSTANCE.getCurrentActivity() instanceof InterfaceC867750XuE)) {
            return abstractC1023460cdB;
        }
        boolean zLIZ = MixSearchReRankExperiment.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable:");
        sb.append(zLIZ);
        new StringBuilder(StringBuilderCache.release(sb));
        if (zLIZ) {
            boolean zLJFF = C0Y1F.LJFF(aweme);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" cardCheck:");
            if (zLJFF) {
                str = "OK";
            } else {
                str = "NO";
            }
            sb2.append(str);
            StringBuilderCache.release(sb2);
            if (zLJFF) {
                SearchInnerReRankModel searchInnerReRankModel = new SearchInnerReRankModel();
                String strJoinToString$default = null;
                if (multiColumnViewModel != null) {
                    hashSet = multiColumnViewModel.d;
                    map = multiColumnViewModel.e;
                } else {
                    hashSet = null;
                    map = null;
                }
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (abstractC1023460cdB instanceof C0YOB) {
                    searchInnerReRankModel.LJLIIL((C0YOB) abstractC1023460cdB, hashSet, map, aid, num, "0");
                } else if (abstractC1023460cdB instanceof AbstractC888220Ym9) {
                    searchInnerReRankModel.LJLIIIL((AbstractC888220Ym9) abstractC1023460cdB, hashSet, map, aid, aweme, num, "0");
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" rankInList:");
                sb3.append(num);
                sb3.append(" aid:");
                sb3.append(aid);
                sb3.append(" set:");
                if (hashSet != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(hashSet, null, null, null, 0, null, AFLambdaS379S0000000_21.get$arr$(47), 31, null);
                }
                sb3.append(strJoinToString$default);
                StringBuilderCache.release(sb3);
                return searchInnerReRankModel;
            }
        }
        return abstractC1023460cdB;
    }
}
