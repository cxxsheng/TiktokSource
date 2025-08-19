package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.C088800Ex;
import X.C1023370cd2;
import X.C1023380cd3;
import X.C1023390cd4;
import X.C1024120ceF;
import X.C986103ma;
import X.InterfaceC1020390cYE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.bean.TolerateScene;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes17.dex */
public final class FTTolerateManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(String str) {
        C986103ma.LIZ("FTTolerateManager", str);
    }

    public static boolean LIZJ(FamiliarFeedList familiarFeedList) {
        C1023370cd2 c1023370cd2LJJLL;
        boolean z = false;
        if (!C1023390cd4.LIZ) {
            LJ("exp off");
            return false;
        }
        if (familiarFeedList != null && (c1023370cd2LJJLL = familiarFeedList.LJJLL()) != null) {
            if (c1023370cd2LJJLL.LIZLLL()) {
                LJ("familiarTolerate.isGrey = true");
                return false;
            }
            String strLIZ = c1023370cd2LJJLL.LIZ();
            if (strLIZ == null || strLIZ.length() == 0) {
                z = true;
            }
            boolean z2 = !z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isTolerate: ");
            sb.append(z2);
            LJ(StringBuilderCache.release(sb));
            return z2;
        }
        LJ("familiarTolerate = null");
        return false;
    }

    public static boolean LIZLLL(FamiliarFeedList familiarFeedList) {
        C1023370cd2 c1023370cd2LJJLL;
        boolean z = false;
        if (!C1023390cd4.LIZ) {
            LJ("exp off");
            return false;
        }
        if (familiarFeedList != null && (c1023370cd2LJJLL = familiarFeedList.LJJLL()) != null) {
            if (c1023370cd2LJJLL.LIZLLL()) {
                LJ("familiarTolerate.isGrey = true");
                return false;
            }
            if (c1023370cd2LJJLL.LIZJ() && c1023370cd2LJJLL.LIZIZ() == TolerateScene.USE_CACHE.getValue()) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isUseTolerateData: ");
            sb.append(z);
            LJ(StringBuilderCache.release(sb));
            return z;
        }
        LJ("familiarTolerate == null");
        return false;
    }

    public static void LJFF(C1023380cd3 mobData) {
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        String str = mobData.LIZ;
        String str2 = mobData.LIZIZ;
        boolean z = mobData.LIZJ;
        boolean z2 = mobData.LIZLLL;
        boolean z3 = mobData.LJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("occur_scene", str);
        eventMapBuilderNewBuilder.appendParam("is_tolerate_work", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("use_tolerate", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_grey", z3 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("tolerate_cache_count", mobData.LJFF);
        if (str2 != null && str2.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("tolerate_scene", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_feed_tolerate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager", "com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager", "mobTolerate", "(Lcom/ss/android/ugc/aweme/feed/preload/refactor/TolerateMobData;)V", "0");
    }

    public static void LIZ(BaseFamiliarModel model, List list, Function1 doWhenDuplicated) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(doWhenDuplicated, "doWhenDuplicated");
        if (list == null) {
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeAll(list, (Function1) new ALambdaS496S0200000_23(model, (BaseFamiliarModel<InterfaceC1020390cYE>) doWhenDuplicated, (Function1<? super FamiliarFeed, Unit>) 48));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("familiar feeds to append after removing duplication: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, "{", "}", 0, null, AFLambdaS380S0000000_22.get$arr$(163), 25, null));
        LJ(StringBuilderCache.release(sb));
    }

    public static FamiliarFeedList LIZIZ(String occurScene, String str, boolean z) {
        int size;
        List<FamiliarFeed> items;
        List<FamiliarFeed> items2;
        Intrinsics.checkNotNullParameter(occurScene, "occurScene");
        boolean z2 = false;
        FamiliarFeedList familiarFeedListLJ = C1024120ceF.h.LJ(false);
        if (familiarFeedListLJ != null && (items2 = familiarFeedListLJ.getItems()) != null) {
            size = items2.size();
        } else {
            size = 0;
        }
        if (C088800Ex.LIZ) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FTTolerateManager$getTolerateData$1(size, null), 3, null);
        }
        if (familiarFeedListLJ == null || (items = familiarFeedListLJ.getItems()) == null || items.isEmpty()) {
            z2 = true;
        }
        LJFF(new C1023380cd3(occurScene, str, !z2, true, z, size));
        return familiarFeedListLJ;
    }
}
