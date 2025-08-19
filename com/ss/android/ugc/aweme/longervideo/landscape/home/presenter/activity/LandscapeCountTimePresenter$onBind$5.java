package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C23668099b;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeAutoRotateOpenExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeAutoRotateTimeExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeEnterTimeExperiment;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeCountTimePresenter$onBind$5", f = "LandscapeCountTimePresenter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeCountTimePresenter$onBind$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LandscapeCountTimePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeCountTimePresenter$onBind$5(LandscapeCountTimePresenter landscapeCountTimePresenter, Continuation<? super LandscapeCountTimePresenter$onBind$5> continuation) {
        super(2, continuation);
        this.this$0 = landscapeCountTimePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeCountTimePresenter$onBind$5(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeCountTimePresenter$onBind$5$1", f = "LandscapeCountTimePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeCountTimePresenter$onBind$5$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
                C23668099b.LJI = true;
                if (LandscapeAutoRotateOpenExperiment.LIZ() == 1) {
                    long j = ConstantsKt.LIZ().getLong("landscape_enter_time", 0L);
                    if (j != 0 && System.currentTimeMillis() - j <= ((Number) LandscapeAutoRotateTimeExperiment.LIZ.getValue()).longValue() && !ConstantsKt.LIZ().contains("landscape_rotate_open")) {
                        ConstantsKt.LIZ().storeInt("landscape_rotate_open", 1);
                    }
                } else if (LandscapeAutoRotateOpenExperiment.LIZ() == 2 && !ConstantsKt.LIZ().contains("landscape_rotate_open")) {
                    ConstantsKt.LIZ().storeInt("landscape_rotate_open", 1);
                }
                ConstantsKt.LIZ().storeLong("landscape_enter_time", System.currentTimeMillis());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.U().N.setValue(Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = LandscapeEnterTimeExperiment.LIZ;
            long jIntValue = ((Number) LandscapeEnterTimeExperiment.LIZ.getValue()).intValue() * 1000;
            this.label = 1;
            if (DelayKt.delay(jIntValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!this.this$0.getQContext().activity().isFinishing()) {
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.label = 2;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.this$0.U().N.setValue(Boxing.boxBoolean(true));
        }
        return Unit.INSTANCE;
    }
}
