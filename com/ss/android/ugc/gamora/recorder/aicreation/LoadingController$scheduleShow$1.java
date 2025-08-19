package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C1883160yzn;
import X.InterfaceC679930Qey;
import Y.ACListenerS42S0100000_4;
import Y.ADListenerS698S0100000_4;
import android.content.Context;
import android.util.Size;
import android.util.TypedValue;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.LoadingController$scheduleShow$1", f = "LoadingController.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoadingController$scheduleShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LoadingController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingController$scheduleShow$1(LoadingController loadingController, Continuation<? super LoadingController$scheduleShow$1> continuation) {
        super(2, continuation);
        this.this$0 = loadingController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadingController$scheduleShow$1(this.this$0, continuation);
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
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        LoadingController loadingController = this.this$0;
        Context context = loadingController.LIZ;
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        LoadingController loadingController2 = this.this$0;
        creativeStyleProgressBuilder.LIZ.LIZIZ = false;
        creativeStyleProgressBuilder.LIZ.LJIIIZ = new Size(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 78, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        ACListenerS42S0100000_4 aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(loadingController2, 591);
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LJII = aCListenerS42S0100000_4;
        c1883160yzn.LJ = new ADListenerS698S0100000_4(loadingController2, 12);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1519, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        loadingController.LIZJ = interfaceC679930QeyLIZ;
        return Unit.INSTANCE;
    }
}
