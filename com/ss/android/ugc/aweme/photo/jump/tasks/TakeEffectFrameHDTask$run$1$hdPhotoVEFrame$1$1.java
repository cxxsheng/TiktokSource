package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.C698110RJu;
import X.InterfaceC1764150vtq;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHdPhotoPreviewISO;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VECameraSettings$PictureCallback$CC;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.photo.jump.tasks.TakeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1", f = "TakeEffectFrameHDTask.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {"iso"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class TakeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C698110RJu>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ TakeEffectFrameHDTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1(TakeEffectFrameHDTask takeEffectFrameHDTask, Continuation<? super TakeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1> continuation) {
        super(2, continuation);
        this.this$0 = takeEffectFrameHDTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakeEffectFrameHDTask$run$1$hdPhotoVEFrame$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C698110RJu> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        VECameraCapture vECameraCaptureLLJJI;
        T tBoxInt;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = new Ref.ObjectRef();
            if (((Boolean) ToolsRecordHdPhotoPreviewISO.LIZ.getValue()).booleanValue()) {
                ICameraController iCameraController = this.this$0.a;
                if (iCameraController != null) {
                    tBoxInt = Boxing.boxInt(iCameraController.LLJJJJLIIL());
                } else {
                    tBoxInt = 0;
                }
                objectRef.element = tBoxInt;
            }
            TakeEffectFrameHDTask takeEffectFrameHDTask = this.this$0;
            this.L$0 = objectRef;
            this.label = 1;
            takeEffectFrameHDTask.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ICameraController iCameraController2 = takeEffectFrameHDTask.a;
            if (iCameraController2 != null && (vECameraCaptureLLJJI = iCameraController2.LLJJI()) != null) {
                Boxing.boxInt(vECameraCaptureLLJJI.LJFF(new InterfaceC1764150vtq() { // from class: X.0RJv
                    @Override // X.InterfaceC1764150vtq
                    public final /* synthetic */ void LIZIZ(Exception exc, VECameraSettings.CAMERA_FACING_ID camera_facing_id) {
                        VECameraSettings$PictureCallback$CC.$default$onTakenFail(this, exc, camera_facing_id);
                    }

                    @Override // X.InterfaceC1764150vtq
                    public final void LIZ(Exception exc) {
                        ToolsLogUtil.e(C1339120kqJ.LIZIZ, "PhotoShoot", exc);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (JobKt.isActive(safeContinuation.getContext())) {
                            Continuation<C698110RJu> continuation = safeContinuation;
                            long j = jCurrentTimeMillis;
                            C698110RJu c698110RJu = new C698110RJu(exc, null, j, jCurrentTimeMillis2, jCurrentTimeMillis2 - j);
                            Result.m1866constructorimpl(c698110RJu);
                            continuation.resumeWith(c698110RJu);
                        }
                    }

                    @Override // X.InterfaceC1764150vtq
                    public final void LIZJ(VEFrame vEFrame) {
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TakeEffectFrameHDTask onPictureTaken frame:");
                        sb.append(vEFrame);
                        ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (JobKt.isActive(safeContinuation.getContext())) {
                            Continuation<C698110RJu> continuation = safeContinuation;
                            long j = jCurrentTimeMillis;
                            C698110RJu c698110RJu = new C698110RJu(null, vEFrame, j, jCurrentTimeMillis2, jCurrentTimeMillis2 - j);
                            Result.m1866constructorimpl(c698110RJu);
                            continuation.resumeWith(c698110RJu);
                        }
                    }
                }));
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C698110RJu c698110RJu = (C698110RJu) obj;
        if (c698110RJu == null) {
            return null;
        }
        c698110RJu.LJFF = (Integer) objectRef.element;
        return c698110RJu;
    }
}
