package com.ss.android.ugc.aweme.feed.snapshot;

import X.C1267060iy5;
import X.C1295990jik;
import X.C1296000jil;
import X.InterfaceC1295980jij;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SnapShotFeedDataMonitor {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile String LIZ = "";
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(900));
    public static final ConcurrentHashSet<InterfaceC1295980jij> LJ = new ConcurrentHashSet<>();

    @JvmStatic
    public static final void LIZ(FeedItemList feedItemList, String dataFrom, boolean z) {
        String aid;
        List<Aweme> items;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
        if (!LIZIZ && SurfaceSnapShotAB.LIZIZ()) {
            LIZIZ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchFeedDataReady: ");
            sb.append(dataFrom);
            C1267060iy5.LIZIZ(StringBuilderCache.release(sb));
            if (feedItemList == null || (items = feedItemList.getItems()) == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            if (Intrinsics.areEqual(dataFrom, "network")) {
                DataResult dataResultLIZIZ = C1295990jik.LIZIZ(feedItemList);
                C1296000jil.LIZ(aid, dataFrom, dataResultLIZIZ.getDetail(), dataResultLIZIZ.getSuccess());
                if (SurfaceSnapShotAB.LIZ().getPlayStrategy() != 1 || !C1295990jik.LIZIZ(feedItemList).getSuccess() || !SurfaceSnapShotAB.LIZ().getEnableNetWork()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("network fail: ");
                    sb2.append(dataResultLIZIZ.getDetail());
                    C1267060iy5.LIZIZ(StringBuilderCache.release(sb2));
                    GoldBoosterKtxKt.LIZ(AFLambdaS325S0000000_27.get$arr$(898));
                    return;
                }
            } else if (Intrinsics.areEqual(dataFrom, "cache")) {
                DataResult dataResultLIZ = C1295990jik.LIZ(feedItemList);
                C1296000jil.LIZ(aid, dataFrom, dataResultLIZ.getDetail(), dataResultLIZ.getSuccess());
                if (!C1295990jik.LIZ(feedItemList).getSuccess()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cache fail: ");
                    sb3.append(dataResultLIZ.getDetail());
                    C1267060iy5.LIZIZ(StringBuilderCache.release(sb3));
                    if (SurfaceSnapShotAB.LIZ().getPlayStrategy() == 1 && !SurfaceSnapShotAB.LIZ().getEnableNetWork()) {
                        GoldBoosterKtxKt.LIZ(AFLambdaS325S0000000_27.get$arr$(899));
                        return;
                    }
                    return;
                }
            }
            Iterator<InterfaceC1295980jij> it = LJ.iterator();
            while (it.hasNext()) {
                InterfaceC1295980jij next = it.next();
                if (next != null) {
                    next.LIZ(feedItemList, dataFrom);
                }
            }
        }
    }
}
