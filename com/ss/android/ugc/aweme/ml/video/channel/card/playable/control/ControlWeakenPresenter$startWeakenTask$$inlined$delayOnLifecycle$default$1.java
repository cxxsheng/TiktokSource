package com.ss.android.ugc.aweme.ml.video.channel.card.playable.control;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.ControlWeakenPresenter$startWeakenTask$$inlined$delayOnLifecycle$default$1", f = "ControlWeakenPresenter.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ControlWeakenPresenter$startWeakenTask$$inlined$delayOnLifecycle$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $durationInMills;
    public int label;
    public final /* synthetic */ ControlWeakenPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlWeakenPresenter$startWeakenTask$$inlined$delayOnLifecycle$default$1(long j, Continuation continuation, ControlWeakenPresenter controlWeakenPresenter) {
        super(2, continuation);
        this.$durationInMills = j;
        this.this$0 = controlWeakenPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ControlWeakenPresenter$startWeakenTask$$inlined$delayOnLifecycle$default$1(this.$durationInMills, continuation, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            long j = this.$durationInMills;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ControlWeakenPresenter controlWeakenPresenter = this.this$0;
        controlWeakenPresenter.getQuery().find(R.id.n91).gone();
        View viewViewNullable = controlWeakenPresenter.getQuery().find(R.id.j9a).viewNullable();
        if (viewViewNullable != null) {
            viewViewNullable.setAlpha(0.5f);
        }
        View viewViewNullable2 = controlWeakenPresenter.getQuery().find(R.id.m76).viewNullable();
        if (viewViewNullable2 != null) {
            viewViewNullable2.setAlpha(0.5f);
        }
        View viewViewNullable3 = controlWeakenPresenter.getQuery().find(R.id.m_5).viewNullable();
        if (viewViewNullable3 != null) {
            viewViewNullable3.setAlpha(0.5f);
        }
        View viewViewNullable4 = controlWeakenPresenter.getQuery().find(R.id.rgj).viewNullable();
        if (viewViewNullable4 != null) {
            viewViewNullable4.setAlpha(0.5f);
        }
        return Unit.INSTANCE;
    }
}
