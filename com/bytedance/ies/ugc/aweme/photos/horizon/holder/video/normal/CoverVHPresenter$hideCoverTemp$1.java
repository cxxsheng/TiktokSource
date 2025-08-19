package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal;

import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.CoverVHPresenter$hideCoverTemp$1", f = "CoverVHPresenter.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoverVHPresenter$hideCoverTemp$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CoverVHPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverVHPresenter$hideCoverTemp$1(CoverVHPresenter coverVHPresenter, Continuation<? super CoverVHPresenter$hideCoverTemp$1> continuation) {
        super(1, continuation);
        this.this$0 = coverVHPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CoverVHPresenter$hideCoverTemp$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.label = 1;
            if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        SmartImageView smartImageViewLJIIIZ = this.this$0.LJIIIZ();
        if (smartImageViewLJIIIZ != null) {
            smartImageViewLJIIIZ.setAlpha(1.0f);
        }
        return Unit.INSTANCE;
    }
}
