package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.C0R93;
import X.C1339120kqJ;
import X.C698110RJu;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.photo.jump.tasks.TakeEffectFrameHDTask$run$1", f = "TakeEffectFrameHDTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class TakeEffectFrameHDTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0R93 $nodeCallback;
    public int label;
    public final /* synthetic */ TakeEffectFrameHDTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakeEffectFrameHDTask$run$1(TakeEffectFrameHDTask takeEffectFrameHDTask, C0R93 c0r93, Continuation<? super TakeEffectFrameHDTask$run$1> continuation) {
        super(2, continuation);
        this.this$0 = takeEffectFrameHDTask;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakeEffectFrameHDTask$run$1(this.this$0, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Throwable th;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        VEFrame vEFrame = null;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PhotoShoot", "TakeEffectFrameHDTask start pictureTake form coroutine");
                TakeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1 takeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1 = new TakeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1(this.this$0, null);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(5000L, takeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (C698110RJu) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pho.ju.tas.TakeEffectFrameHDTask$run$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        TakeEffectFrameHDTask takeEffectFrameHDTask = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TakeEffectFrameHDTask pictureTake failed ");
            sb.append(thM1869exceptionOrNullimpl);
            ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
            InterfaceC687550QrG interfaceC687550QrGInvoke = takeEffectFrameHDTask.b.invoke();
            if (interfaceC687550QrGInvoke != null) {
                interfaceC687550QrGInvoke.cX0();
            }
            InterfaceC688630Qt0 interfaceC688630Qt0Invoke = takeEffectFrameHDTask.c.invoke();
            if (interfaceC688630Qt0Invoke != null) {
                interfaceC688630Qt0Invoke.C3();
            }
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C698110RJu c698110RJu = (C698110RJu) objCreateFailure;
        if (c698110RJu != null) {
            vEFrame = c698110RJu.LIZIZ;
        }
        if (vEFrame == null) {
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            ToolsLogUtil.i(c1339120kqJ2, "PhotoShoot", "TakeEffectFrameHDTask pictureTake failed");
            InterfaceC687550QrG interfaceC687550QrGInvoke2 = this.this$0.b.invoke();
            if (interfaceC687550QrGInvoke2 != null) {
                interfaceC687550QrGInvoke2.cX0();
            }
            InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = this.this$0.c.invoke();
            if (interfaceC688630Qt0Invoke2 != null) {
                interfaceC688630Qt0Invoke2.C3();
            }
            if (c698110RJu != null && (th = c698110RJu.LIZ) != null) {
                ToolsLogUtil.e(c1339120kqJ2, "PhotoShoot", th);
            }
            this.$nodeCallback.LIZIZ("takePictureHD error", false);
        }
        this.$nodeCallback.LIZIZ(c698110RJu, false);
        return Unit.INSTANCE;
    }
}
