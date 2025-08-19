package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.C0KYC;
import X.C0R93;
import X.C0T42;
import X.C1339120kqJ;
import X.C698080RJr;
import X.C698100RJt;
import X.C698110RJu;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.photo.jump.events.TakePhotoHDMonitor;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHDResolution;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdUseGLCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.vesdk.VESize;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS59S0200100_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.photo.jump.tasks.HDRenderFrameTask$run$1", f = "HDRenderFrameTask.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class HDRenderFrameTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0T42 $args;
    public final /* synthetic */ C698110RJu $hdPhotoVEFrame;
    public final /* synthetic */ long $netStartTime;
    public final /* synthetic */ C0R93 $nodeCallback;
    public int label;
    public final /* synthetic */ HDRenderFrameTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HDRenderFrameTask$run$1(C0T42 c0t42, C698110RJu c698110RJu, HDRenderFrameTask hDRenderFrameTask, long j, C0R93 c0r93, Continuation<? super HDRenderFrameTask$run$1> continuation) {
        super(2, continuation);
        this.$args = c0t42;
        this.$hdPhotoVEFrame = c698110RJu;
        this.this$0 = hDRenderFrameTask;
        this.$netStartTime = j;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HDRenderFrameTask$run$1(this.$args, this.$hdPhotoVEFrame, this.this$0, this.$netStartTime, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object next;
        boolean z;
        float ratio;
        VESize vESize;
        boolean z2;
        Object objWithTimeoutOrNull = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            } else {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PhotoShoot", "HDRenderFrameTask start renderFrame form coroutine");
                Iterator<T> it = this.$args.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof ShortVideoContext) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next != null) {
                    ShortVideoContext shortVideoContext = (ShortVideoContext) next;
                    String strLIZIZ = new C0KYC(shortVideoContext.F).LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                    VEFrame vEFrame = this.$hdPhotoVEFrame.LIZIZ;
                    if (((Boolean) ToolsRecordTakePhotoHdUseGLCache.LIZ.getValue()).booleanValue() && C698080RJr.LIZ(shortVideoContext)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    HDRenderFrameTask hDRenderFrameTask = this.this$0;
                    int i2 = shortVideoContext.N6;
                    hDRenderFrameTask.getClass();
                    Pair<Integer, Integer> pairLIZ = ToolsRecordTakePhotoHDResolution.LIZ();
                    RecordRatioApiComponent recordRatioApiComponentInvoke = hDRenderFrameTask.c.invoke();
                    if (recordRatioApiComponentInvoke != null) {
                        ratio = recordRatioApiComponentInvoke.Au();
                    } else {
                        ratio = PreviewRatio.RATIO_9_TO_16.getRatio();
                    }
                    int iIntValue = pairLIZ.getFirst().intValue();
                    if (vEFrame.getHeight() <= iIntValue) {
                        iIntValue = vEFrame.getHeight();
                    }
                    int i3 = (int) (iIntValue / ratio);
                    if (i2 != -1) {
                        vEFrame.setRotation(vEFrame.getRotation() + i2);
                    }
                    if (i2 != 90 && i2 != 270) {
                        vESize = new VESize(iIntValue, i3);
                    } else {
                        vESize = new VESize(i3, iIntValue);
                    }
                    HDRenderFrameTask hDRenderFrameTask2 = this.this$0;
                    C698110RJu c698110RJu = this.$hdPhotoVEFrame;
                    if (z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    HDRenderFrameTask$run$1$hdPhotoResult$1$1 hDRenderFrameTask$run$1$hdPhotoResult$1$1 = new HDRenderFrameTask$run$1$hdPhotoResult$1$1(hDRenderFrameTask2, vEFrame, strLIZIZ, vESize, z2, shortVideoContext, c698110RJu, null);
                    this.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(2000L, hDRenderFrameTask$run$1$hdPhotoResult$1$1, this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
                }
            }
            objCreateFailure = (C698100RJt) objWithTimeoutOrNull;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pho.ju.tas.HDRenderFrameTask$run$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        HDRenderFrameTask hDRenderFrameTask3 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HDRenderFrameTask renderEffect failed ");
            sb.append(thM1869exceptionOrNullimpl);
            ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
            InterfaceC687550QrG interfaceC687550QrGInvoke = hDRenderFrameTask3.b.invoke();
            if (interfaceC687550QrGInvoke != null) {
                interfaceC687550QrGInvoke.cX0();
            }
            InterfaceC688630Qt0 interfaceC688630Qt0Invoke = hDRenderFrameTask3.d.invoke();
            if (interfaceC688630Qt0Invoke != null) {
                interfaceC688630Qt0Invoke.C3();
            }
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        C698100RJt c698100RJt = (C698100RJt) obj2;
        if (c698100RJt == null || (c698100RJt.LIZLLL == null && c698100RJt.LJ == null)) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PhotoShoot", "HDRenderFrameTask renderEffect failed");
            InterfaceC687550QrG interfaceC687550QrGInvoke2 = this.this$0.b.invoke();
            if (interfaceC687550QrGInvoke2 != null) {
                interfaceC687550QrGInvoke2.cX0();
            }
            InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = this.this$0.d.invoke();
            if (interfaceC688630Qt0Invoke2 != null) {
                interfaceC688630Qt0Invoke2.C3();
            }
            if (c698100RJt == null) {
                TakePhotoHDMonitor.LIZ(-3, this.$netStartTime, false, true);
            } else {
                TakePhotoHDMonitor.LIZ(-4, this.$netStartTime, false, false);
            }
            this.$nodeCallback.LIZIZ("HDRenderFrame error", false);
            return Unit.INSTANCE;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PhotoShoot", "width:" + c698100RJt.LIZ + " height:" + c698100RJt.LIZIZ + " time cost: pictureTake: " + this.$hdPhotoVEFrame.LJ + ", renderEffect: " + c698100RJt.LJIIIIZZ + ", createBitmap: " + (jCurrentTimeMillis - c698100RJt.LJII) + ", total:" + (jCurrentTimeMillis - this.$netStartTime));
        InterfaceC687550QrG interfaceC687550QrGInvoke3 = this.this$0.b.invoke();
        if (interfaceC687550QrGInvoke3 != null) {
            interfaceC687550QrGInvoke3.cX0();
        }
        InterfaceC688630Qt0 interfaceC688630Qt0Invoke3 = this.this$0.d.invoke();
        if (interfaceC688630Qt0Invoke3 != null) {
            interfaceC688630Qt0Invoke3.C3();
        }
        TakePhotoHDMonitor.LIZ(0, this.$netStartTime, true, false);
        TakePhotoHDMonitor.LIZIZ(this.$netStartTime, c698100RJt.LJII, this.$hdPhotoVEFrame.LJ, c698100RJt.LJIIIIZZ);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS59S0200100_16(this.this$0, this.$netStartTime, c698100RJt, 0));
        this.$nodeCallback.LIZIZ("HDRenderFrame ok", false);
        return Unit.INSTANCE;
    }
}
