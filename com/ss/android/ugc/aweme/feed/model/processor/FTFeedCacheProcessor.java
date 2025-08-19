package com.ss.android.ugc.aweme.feed.model.processor;

import X.C1023310ccw;
import X.C1023330ccy;
import X.C1023340ccz;
import X.C1023350cd0;
import X.C1023360cd1;
import X.C1024040ce7;
import X.C1024130ceG;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedProcessorEnum;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.preload.exp.FamiliarPreloadV2Experiment;
import com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class FTFeedCacheProcessor implements IFTFeedProcessor {
    public static volatile FTFeedCacheProcessor singletonServiceImplInstanceOfSPI;

    public static FTFeedCacheProcessor LJIIIZ() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FTFeedCacheProcessor.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FTFeedCacheProcessor();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Pair<String, FTFeedRequestInsertAidPriority> LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Object LJ(C1023310ccw c1023310ccw, Continuation<? super Pair<? extends List<C1023360cd1>, ? extends Function1<? super Aweme, Boolean>>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final FTFeedProcessorEnum LJII() {
        return FTFeedProcessorEnum.FT_FEED_CACHE_PROCESSOR;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Map<String, String> LJI(C1023350cd0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJIIIIZZ(C1023350cd0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJFF(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!context.LIZIZ) {
            return;
        }
        if (FTTolerateManager.LIZJ(context.LJ)) {
            C1023340ccz.LJI(this, "降级场景，不更新缓存");
        } else {
            C1024130ceG.h.LJJIJIIJIL(context.LIZLLL, context.LIZ, -1);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FTFeedCacheProcessor$finishResponse$1(context, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LIZJ(C1023310ccw context) {
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        FamiliarFeedList familiarFeedList;
        List<FamiliarFeed> items2;
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        if (FamiliarPreloadV2Experiment.LIZ()) {
            C1023340ccz.LJI(this, "start filter");
            FamiliarFeedList familiarFeedList2 = context.LIZLLL;
            if (familiarFeedList2 == null || (items = familiarFeedList2.getItems()) == null || items.size() != 1 || (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) == null) {
                return;
            }
            Set<String> set = C1024040ce7.LIZ;
            Aweme aweme = baseFlowFeed.getAweme();
            if (aweme != null && aweme.isFromFamiliarCache() == 2 && (familiarFeedList = context.LJ) != null && (items2 = familiarFeedList.getItems()) != null) {
                if ((items2 instanceof Collection) && items2.isEmpty()) {
                    return;
                }
                for (BaseFlowFeed baseFlowFeed2 : items2) {
                    if (baseFlowFeed2.getFeedType() == baseFlowFeed.getFeedType()) {
                        FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
                        Aweme aweme2 = baseFlowFeed2.getAweme();
                        Aweme aweme3 = baseFlowFeed.getAweme();
                        familiarFeedModelUtils.getClass();
                        if (FamiliarFeedModelUtils.LJIIIIZZ(aweme2, aweme3, items)) {
                            Aweme aweme4 = baseFlowFeed.getAweme();
                            if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                                aid = "";
                            }
                            C1023330ccy.LIZLLL(aid);
                            return;
                        }
                    }
                }
            }
        }
    }
}
