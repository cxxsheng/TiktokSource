package com.ss.android.ugc.aweme.playlet.cinema.preload;

import X.C1B0Z;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload$preloadRequest$3", f = "PlayletCinemaTabDataPreload.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class PlayletCinemaTabDataPreload$preloadRequest$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $requestFrom;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaTabDataPreload$preloadRequest$3(String str, Continuation<? super PlayletCinemaTabDataPreload$preloadRequest$3> continuation) {
        super(2, continuation);
        this.$requestFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletCinemaTabDataPreload$preloadRequest$3 playletCinemaTabDataPreload$preloadRequest$3 = new PlayletCinemaTabDataPreload$preloadRequest$3(this.$requestFrom, continuation);
        playletCinemaTabDataPreload$preloadRequest$3.L$0 = obj;
        return playletCinemaTabDataPreload$preloadRequest$3;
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
            boolean z = PlayletCinemaTabDataPreload.LIZ;
            FlowKt.launchIn(PlayletCinemaTabDataPreload.LIZ(this.$requestFrom, PlayletCinemaRequestType.PRELOAD, "", null, new C1B0Z() { // from class: X.1B0Y
                @Override // X.C1B0Z
                public final void onFail(Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                }

                @Override // X.C1B0Z
                public final void onStart() {
                }

                @Override // X.C1B0Z
                public final void LIZ(PlayletCinemaResponse result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    boolean z2 = PlayletCinemaTabDataPreload.LIZ;
                    PlayletCinemaTabDataPreload.LIZJ = System.currentTimeMillis() + (PlayletTabColdStartFetchExp.LIZ().getPlayletTabCacheDuration() * 1000);
                }
            }), coroutineScope);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
