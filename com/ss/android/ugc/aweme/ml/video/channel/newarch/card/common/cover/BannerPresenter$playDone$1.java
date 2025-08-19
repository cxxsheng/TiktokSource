package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover;

import androidx.lifecycle.Lifecycle;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.Logger;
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
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.BannerPresenter$playDone$1", f = "BannerPresenter.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BannerPresenter$playDone$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BannerPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerPresenter$playDone$1(BannerPresenter bannerPresenter, Continuation<? super BannerPresenter$playDone$1> continuation) {
        super(2, continuation);
        this.this$0 = bannerPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BannerPresenter$playDone$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        DuxBanner duxBanner = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playDone start ");
            sb.append(this.this$0.e);
            sb.append(' ');
            DuxBanner duxBanner2 = this.this$0.b;
            if (duxBanner2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner2 = null;
            }
            sb.append(duxBanner2.getDelayAfterUserTouch());
            Logger.d("BannerPresenter", StringBuilderCache.release(sb));
            DuxBanner duxBanner3 = this.this$0.b;
            if (duxBanner3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner3 = null;
            }
            long delayAfterUserTouch = duxBanner3.getDelayAfterUserTouch();
            this.label = 1;
            if (DelayKt.delay(delayAfterUserTouch, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.this$0.getPageContext().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            DuxBanner duxBanner4 = this.this$0.b;
            if (duxBanner4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            } else {
                duxBanner = duxBanner4;
            }
            duxBanner.LIZ();
        }
        return Unit.INSTANCE;
    }
}
