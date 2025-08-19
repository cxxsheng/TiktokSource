package com.ss.android.ugc.aweme.dislike.demension;

import X.C08E4;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dislike.demension.FeedDislikePanelView$requestData$1", f = "FeedDislikePanelView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FeedDislikePanelView$requestData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedDislikePanelView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDislikePanelView$requestData$1(FeedDislikePanelView feedDislikePanelView, Continuation<? super FeedDislikePanelView$requestData$1> continuation) {
        super(2, continuation);
        this.this$0 = feedDislikePanelView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedDislikePanelView$requestData$1(this.this$0, continuation);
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
            if (this.this$0.getMViewModel() != null) {
                String aid = this.this$0.f9560t.getAid();
                if (aid == null) {
                    aid = "";
                }
                Object arrayList = this.this$0.f9560t.dislikeDimensionListV2;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                final ALambdaS957S0100000_20 aLambdaS957S0100000_20 = new ALambdaS957S0100000_20(this.this$0, 14);
                FeedDislikeApi.LIZ.getClass();
                FeedDislikeApi.Companion.LIZIZ().getDislikePanelInfoWithKeyword(aid, FormatExtensionKtKt.toJSONString(arrayList)).subscribeOn(Schedulers.io()).timeout(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C08E4>() { // from class: X.08E5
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
                        aLambdaS957S0100000_20.invoke(Boolean.FALSE, null);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(C08E4 c08e4) {
                        C08E4 t2 = c08e4;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        aLambdaS957S0100000_20.invoke(Boolean.TRUE, t2.LIZ());
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
