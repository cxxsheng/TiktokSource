package com.ss.android.ugc.aweme.tools.infini.aienhance.apply;

import X.C767570Tx2;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$getSceneCurrentFrame$currDisplayImageSecond$1", f = "AiEnhanceApplyComponent.kt", i = {}, l = {1142}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class AiEnhanceApplyComponent$getSceneCurrentFrame$currDisplayImageSecond$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ Rect $surfaceRect;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AiEnhanceApplyComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiEnhanceApplyComponent$getSceneCurrentFrame$currDisplayImageSecond$1(AiEnhanceApplyComponent aiEnhanceApplyComponent, Rect rect, Continuation<? super AiEnhanceApplyComponent$getSceneCurrentFrame$currDisplayImageSecond$1> continuation) {
        super(2, continuation);
        this.this$0 = aiEnhanceApplyComponent;
        this.$surfaceRect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiEnhanceApplyComponent$getSceneCurrentFrame$currDisplayImageSecond$1(this.this$0, this.$surfaceRect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NLEPlayerPublic nLEPlayerPublicLIZ;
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
            final AiEnhanceApplyComponent aiEnhanceApplyComponent = this.this$0;
            final Rect rect = this.$surfaceRect;
            this.L$0 = aiEnhanceApplyComponent;
            this.L$1 = rect;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            C767570Tx2 c767570Tx2 = aiEnhanceApplyComponent.l;
            if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
                Boxing.boxInt(nLEPlayerPublicLIZ.R0(0L, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, new INLEListenerSeek() { // from class: X.0Txr
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                    public final void LIZ(int i2) {
                        Bitmap bitmapLJJIFFI;
                        NLEPlayerPublic nLEPlayerPublicLIZ2;
                        C1114520f03 c1114520f03;
                        C767570Tx2 c767570Tx22 = aiEnhanceApplyComponent.l;
                        if (c767570Tx22 != null && (c1114520f03 = (C1114520f03) c767570Tx22.LIZ.LJI()) != null) {
                            bitmapLJJIFFI = c1114520f03.LJJIFFI(rect.width());
                        } else {
                            bitmapLJJIFFI = null;
                        }
                        C767570Tx2 c767570Tx23 = aiEnhanceApplyComponent.l;
                        if (c767570Tx23 != null && (nLEPlayerPublicLIZ2 = c767570Tx23.LIZ()) != null) {
                            nLEPlayerPublicLIZ2.play();
                        }
                        CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(bitmapLJJIFFI);
                        cancellableContinuation.resumeWith(bitmapLJJIFFI);
                    }
                }));
            }
            obj = cancellableContinuationImpl.getResult();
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
