package com.ss.android.ugc.aweme.playlet.cinema.middleware;

import X.C0M4N;
import X.C1B0Z;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse;
import com.ss.android.ugc.aweme.playlet.cinema.common.OperatorType;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaCardResourcePrefetcher;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PrefetchSource;
import com.ss.android.ugc.aweme.playlet.cinema.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.playlet.cinema.repository.transformer.DataTransformerManager;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doLoadMore$2", f = "PlayletCinemaLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class PlayletCinemaLoadDataMiddleware$doLoadMore$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PlayletCinemaLoadDataMiddleware this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaLoadDataMiddleware$doLoadMore$2(PlayletCinemaLoadDataMiddleware playletCinemaLoadDataMiddleware, C0M4N c0m4n, Continuation<? super PlayletCinemaLoadDataMiddleware$doLoadMore$2> continuation) {
        super(2, continuation);
        this.this$0 = playletCinemaLoadDataMiddleware;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletCinemaLoadDataMiddleware$doLoadMore$2 playletCinemaLoadDataMiddleware$doLoadMore$2 = new PlayletCinemaLoadDataMiddleware$doLoadMore$2(this.this$0, this.$dispatcher, continuation);
        playletCinemaLoadDataMiddleware$doLoadMore$2.L$0 = obj;
        return playletCinemaLoadDataMiddleware$doLoadMore$2;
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
            PlayletCinemaRequestType playletCinemaRequestType = PlayletCinemaRequestType.LOADMORE;
            String str2 = playletCinemaLoadDataMiddleware.LIZIZ;
            String str3 = playletCinemaLoadDataMiddleware.LIZJ;
            final C0M4N c0m4n = this.$dispatcher;
            playletCinemaLoadDataMiddleware.LJ = FlowKt.launchIn(PlayletCinemaTabDataPreload.LIZ(str, playletCinemaRequestType, str2, str3, new C1B0Z() { // from class: X.1B0o
                @Override // X.C1B0Z
                public final void onStart() {
                }

                @Override // X.C1B0Z
                public final void onFail(Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    c0m4n.Ej0(C2202191B0s.LIZ, false);
                }

                @Override // X.C1B0Z
                public final void LIZ(PlayletCinemaResponse result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    DataFilterManager dataFilterManager = (DataFilterManager) playletCinemaLoadDataMiddleware.LJI.getValue();
                    List<PlayletCinemaCardFeedStruct> cardList = result.getCardList();
                    if (cardList == null) {
                        cardList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<C2Model> listLIZ = ((DataTransformerManager) playletCinemaLoadDataMiddleware.LJII.getValue()).LIZ(dataFilterManager.LIZ(cardList));
                    if (!((ArrayList) listLIZ).isEmpty()) {
                        c0m4n.wM(new C1B12(listLIZ, OperatorType.APPEND, result.getHasMore()));
                    } else {
                        c0m4n.Ej0(C2202191B0s.LIZ, false);
                    }
                    ConcurrentLinkedQueue<C1700390uF0> concurrentLinkedQueue = PlayletCinemaCardResourcePrefetcher.LIZ;
                    PlayletCinemaCardResourcePrefetcher.LIZIZ(listLIZ, PrefetchSource.LOAD_MORE);
                }
            }), coroutineScope);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
