package com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel;

import X.C10CJ;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api.PadCinemaHistoryApi;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.response.PadCinemaSDHistoryResponse;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$loadHistoryData$1$sdHistoryData$1", f = "CinemaMainDataViewModel.kt", i = {}, l = {257, 259}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CinemaMainDataViewModel$loadHistoryData$1$sdHistoryData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PadCinemaSDHistoryResponse>, Object> {
    public int label;
    public final /* synthetic */ CinemaMainDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaMainDataViewModel$loadHistoryData$1$sdHistoryData$1(CinemaMainDataViewModel cinemaMainDataViewModel, Continuation<? super CinemaMainDataViewModel$loadHistoryData$1$sdHistoryData$1> continuation) {
        super(2, continuation);
        this.this$0 = cinemaMainDataViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CinemaMainDataViewModel$loadHistoryData$1$sdHistoryData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PadCinemaSDHistoryResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            String str = this.this$0.a;
            C10CJ c10cj = C10CJ.LIZIZ;
            if (Intrinsics.areEqual(str, C10CJ.LIZIZ.LIZ)) {
                PadCinemaHistoryApi padCinemaHistoryApi = this.this$0.s;
                this.label = 1;
                obj = padCinemaHistoryApi.getPadShortDramaHistoryList(20, 1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                PadCinemaHistoryApi padCinemaHistoryApi2 = this.this$0.s;
                this.label = 2;
                obj = padCinemaHistoryApi2.getPadNoneHistoryList(20, 1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return obj;
    }
}
