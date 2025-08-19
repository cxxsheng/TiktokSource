package com.ss.android.ugc.aweme.playlet.cinema.middleware;

import X.C0M4N;
import X.C1B0Z;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse;
import com.ss.android.ugc.aweme.playlet.cinema.common.OperatorType;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaCardResourcePrefetcher;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PrefetchSource;
import com.ss.android.ugc.aweme.playlet.cinema.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.playlet.cinema.repository.transformer.DataTransformerManager;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$4", f = "PlayletCinemaLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class PlayletCinemaLoadDataMiddleware$doRefresh$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public final /* synthetic */ PlayletCinemaRequestType $requestType;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PlayletCinemaLoadDataMiddleware this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaLoadDataMiddleware$doRefresh$4(PlayletCinemaLoadDataMiddleware playletCinemaLoadDataMiddleware, PlayletCinemaRequestType playletCinemaRequestType, C0M4N c0m4n, Continuation<? super PlayletCinemaLoadDataMiddleware$doRefresh$4> continuation) {
        super(2, continuation);
        this.this$0 = playletCinemaLoadDataMiddleware;
        this.$requestType = playletCinemaRequestType;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletCinemaLoadDataMiddleware$doRefresh$4 playletCinemaLoadDataMiddleware$doRefresh$4 = new PlayletCinemaLoadDataMiddleware$doRefresh$4(this.this$0, this.$requestType, this.$dispatcher, continuation);
        playletCinemaLoadDataMiddleware$doRefresh$4.L$0 = obj;
        return playletCinemaLoadDataMiddleware$doRefresh$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            final PlayletCinemaLoadDataMiddleware playletCinemaLoadDataMiddleware = this.this$0;
            boolean z = PlayletCinemaTabDataPreload.LIZ;
            String str = playletCinemaLoadDataMiddleware.LIZ;
            final PlayletCinemaRequestType playletCinemaRequestType = this.$requestType;
            String str2 = playletCinemaLoadDataMiddleware.LIZIZ;
            String str3 = playletCinemaLoadDataMiddleware.LIZJ;
            final C0M4N c0m4n = this.$dispatcher;
            playletCinemaLoadDataMiddleware.LIZLLL = FlowKt.launchIn(PlayletCinemaTabDataPreload.LIZ(str, playletCinemaRequestType, str2, str3, new C1B0Z() { // from class: X.1B0n
                @Override // X.C1B0Z
                public final void onStart() {
                    c0m4n.wM(new C2202261B0z());
                }

                @Override // X.C1B0Z
                public final void onFail(Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    if (playletCinemaRequestType == PlayletCinemaRequestType.INIT) {
                        c0m4n.wM(new C2202181B0r());
                    } else {
                        c0m4n.wM(C1B15.LIZ);
                    }
                }

                @Override // X.C1B0Z
                public final void LIZ(PlayletCinemaResponse result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IPlayletCinemaService.LIZ.getClass();
                    PlayletCinemaCardFeedStruct playletCinemaCardFeedStructLJIIL = C1700620uFN.LIZ().LJIIL();
                    PlayletCinemaRequestType playletCinemaRequestType2 = playletCinemaRequestType;
                    PlayletCinemaRequestType playletCinemaRequestType3 = PlayletCinemaRequestType.INIT;
                    if (playletCinemaRequestType2 == playletCinemaRequestType3 && TextUtils.equals(playletCinemaLoadDataMiddleware.LIZ, "homepage_playlet_cinema") && playletCinemaCardFeedStructLJIIL != null) {
                        List<? extends PlayletCinemaCardFeedStruct> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(playletCinemaCardFeedStructLJIIL);
                        List<PlayletCinemaCardFeedStruct> cardList = result.getCardList();
                        if (cardList != null) {
                            listMutableListOf.addAll(cardList);
                        }
                        result.setCardList(listMutableListOf);
                    }
                    Iterator it = ((List) ((DataFilterManager) playletCinemaLoadDataMiddleware.LJI.getValue()).LIZ.getValue()).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC810202zJ) it.next()).refresh();
                    }
                    DataFilterManager dataFilterManager = (DataFilterManager) playletCinemaLoadDataMiddleware.LJI.getValue();
                    List<PlayletCinemaCardFeedStruct> cardList2 = result.getCardList();
                    if (cardList2 == null) {
                        cardList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<C2Model> listLIZ = ((DataTransformerManager) playletCinemaLoadDataMiddleware.LJII.getValue()).LIZ(dataFilterManager.LIZ(cardList2));
                    if (playletCinemaRequestType == playletCinemaRequestType3) {
                        ColdStartManager coldStartManager = ColdStartManager.LIZ;
                        PlayletCinemaLoadDataMiddleware playletCinemaLoadDataMiddleware2 = playletCinemaLoadDataMiddleware;
                        coldStartManager.LJIIIZ(playletCinemaLoadDataMiddleware2.LIZIZ, playletCinemaLoadDataMiddleware2.LIZ, "cinema_page_load_data", true);
                    }
                    if (!((ArrayList) listLIZ).isEmpty()) {
                        c0m4n.wM(new C1B12(listLIZ, OperatorType.REPLACE, result.getHasMore()));
                    } else if (playletCinemaRequestType == playletCinemaRequestType3) {
                        c0m4n.wM(new C2202181B0r());
                    } else {
                        c0m4n.wM(C1B15.LIZ);
                    }
                    ConcurrentLinkedQueue<C1700390uF0> concurrentLinkedQueue = PlayletCinemaCardResourcePrefetcher.LIZ;
                    PlayletCinemaCardResourcePrefetcher.LIZIZ(listLIZ, PrefetchSource.REFRESH);
                }
            }), coroutineScope);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
