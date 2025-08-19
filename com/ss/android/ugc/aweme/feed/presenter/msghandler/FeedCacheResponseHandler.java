package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020720cYl;
import X.C1020740cYn;
import X.C1020750cYo;
import X.C1022820cc9;
import X.C1259950imc;
import X.C997103oM;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.experiment.BootInflateExperiment;
import com.ss.android.ugc.aweme.experiment.LowDeviceBootOptPlayConfigV1;
import com.ss.android.ugc.aweme.experiment.PlayMessageScheduleExp;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.experiment.FirstFeedCancelDrawAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.PlayMessageScheduler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes21.dex */
public final class FeedCacheResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final void setRequestHandled(C1020630cYc c1020630cYc) {
        c1020630cYc.l = true;
        FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
        feedCacheLoader.getClass();
        if (FeedCacheLoader.LJIIIIZZ) {
            feedCacheLoader.getClass();
            FeedCacheLoader.LJIIIIZZ = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    private final void setUseCacheFlag(C1020750cYo<FeedItemList> c1020750cYo, C1020630cYc c1020630cYc) {
        List<Aweme> items;
        Aweme aweme;
        int awemeType;
        if (C1020720cYl.LIZ(C1020740cYn.LIZ(c1020750cYo))) {
            if ((((Number) LowDeviceBootOptPlayConfigV1.LIZ.getValue()).intValue() & 1) == 1) {
                BootMessageScheduler.LIZLLL(BootMessageScheduler.WatchState.WATCH_TRY_PLAY);
            }
            FeedItemList feedItemList = c1020750cYo.LIZ;
            if (feedItemList != null && (items = feedItemList.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (((awemeType = aweme.getAwemeType()) == 0 || awemeType == 68) && ((Number) PlayMessageScheduleExp.LIZ.getValue()).intValue() > 0)) {
                ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
                FeedCacheLoader.LIZ.getClass();
                if (utils.isNotNullOrEmpty(FeedCacheLoader.LJFF())) {
                    PlayMessageScheduler.LIZ.getClass();
                    PlayMessageScheduler.Companion.LIZ().LIZJ();
                }
            }
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJFF = true;
            if (!FirstFeedCancelDrawAB.LIZIZ) {
                FirstFeedCancelDrawAB.LIZIZ = true;
            }
            c1259950imc.LJJ = TTNetInit.getEffectiveConnectionType();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            c1020630cYc.f2816m = true;
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FeedItemList feedItemList;
        List<Aweme> items;
        Aweme aweme;
        FeedItemList feedItemList2;
        FeedItemList feedItemList3;
        List<Aweme> items2;
        Aweme aweme2;
        List<Aweme> items3;
        Aweme aweme3;
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIIIZ();
        BootHomeStyleService.Companion.LIZ().LJIIL(4);
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        if (BootHomeStyleService.Companion.LIZ().LIZLLL("interactive") && C1020720cYl.LIZ(C1020740cYn.LIZ(c1020750cYoRequest)) && (((feedItemList2 = c1020750cYoRequest.LIZ) == null || (items3 = feedItemList2.getItems()) == null || (aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items3)) == null || aweme3.getAwemeType() != 0) && ((feedItemList3 = c1020750cYoRequest.LIZ) == null || (items2 = feedItemList3.getItems()) == null || (aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items2)) == null || aweme2.getAwemeType() != 68))) {
            BootHomeStyleService.Companion.LIZ().LJII("interactive", "data_incompatible");
        }
        if (BootInflateExperiment.LIZ(8) && C1020720cYl.LIZ(C1020740cYn.LIZ(c1020750cYoRequest)) && (feedItemList = c1020750cYoRequest.LIZ) != null && (items = feedItemList.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && aweme.getAwemeType() == 68) {
            BootHomeStyleService.Companion.LIZ().LIZ("top_left", "top_right", "top_tab", "bottom_tab");
        }
        if (!skipFeedCache(c1020630cYcLIZIZ.l, c1020750cYoRequest, c1020630cYcLIZIZ.getListCount())) {
            setUseCacheFlag(c1020750cYoRequest, c1020630cYcLIZIZ);
            setRequestHandled(c1020630cYcLIZIZ);
            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
        if (C1020720cYl.LIZ(C1020740cYn.LIZ(c1020750cYoRequest))) {
            C1022820cc9.LIZ("feed_cache_miss_code", Boxing.boxInt(4));
        }
        return Unit.INSTANCE;
    }

    private final boolean skipFeedCache(boolean z, C1020750cYo<FeedItemList> c1020750cYo, int i) {
        if ((z || i > 0) && C1020720cYl.LIZ(C1020740cYn.LIZ(c1020750cYo))) {
            return true;
        }
        return false;
    }
}
