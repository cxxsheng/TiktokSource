package com.ss.android.ugc.aweme.feed.cache.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_report_local_cache")
/* loaded from: classes.dex */
public final class FeedReportLocalCache {

    @Group(isDefault = true, value = "默认状态")
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(8);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedReportLocalCache$reportPullType$2) new Function0<ArrayList<Integer>>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.FeedReportLocalCache$reportPullType$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<Integer> invoke() {
            ABManager aBManager = ABManager.getInstance();
            ArrayList<Integer> arrayList = FeedReportLocalCache.LIZ;
            ArrayList<Integer> arrayList2 = (ArrayList) aBManager.getValueSafely(true, "feed_report_local_cache", 31744, ArrayList.class, arrayList);
            if (arrayList2 == null) {
                ArrayList<Integer> arrayList3 = FeedReportLocalCache.LIZ;
                return arrayList;
            }
            return arrayList2;
        }
    });
}
