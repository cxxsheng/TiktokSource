package com.bytedance.android.ug.expore.widget.desktopguide;

import X.C20993084e;
import com.bytedance.android.ug.expore.widget.live.LiveWidgetRedDotApi;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconLiveAction$requestRedDot$3$response$1", f = "DesktopIconLiveProvider.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DesktopIconLiveAction$requestRedDot$3$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C20993084e>, Object> {
    public int label;

    public DesktopIconLiveAction$requestRedDot$3$response$1(Continuation<? super DesktopIconLiveAction$requestRedDot$3$response$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DesktopIconLiveAction$requestRedDot$3$response$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C20993084e> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            DesktopIconLiveAction desktopIconLiveAction = DesktopIconLiveAction.g;
            this.label = 1;
            desktopIconLiveAction.getClass();
            LiveWidgetRedDotApi liveWidgetRedDotApi = (LiveWidgetRedDotApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast.amemv.com").build().create(LiveWidgetRedDotApi.class);
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            liveWidgetRedDotApi.getWidgetRedDotResponse("live_widget_icon").subscribe(new Observer<C20993084e>() { // from class: X.02MY
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Continuation<C20993084e> continuation = safeContinuation;
                    Result.m1866constructorimpl(null);
                    continuation.resumeWith(null);
                }

                @Override // io.reactivex.Observer
                public final void onNext(C20993084e response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    Continuation<C20993084e> continuation = safeContinuation;
                    Result.m1866constructorimpl(response);
                    continuation.resumeWith(response);
                }
            });
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
