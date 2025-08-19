package com.ss.android.ugc.closefriends.recorder;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.services.camera.MotionShootConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.recorder.MomentCamera$takePhoto$_takePhoto$1", f = "MomentCamera.kt", i = {}, l = {795}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class MomentCamera$takePhoto$_takePhoto$1 extends SuspendLambda implements Function1<Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ MotionShootConfig $shootConfig;
    public int label;
    public final /* synthetic */ MomentCamera this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentCamera$takePhoto$_takePhoto$1(MomentCamera momentCamera, MotionShootConfig motionShootConfig, Continuation<? super MomentCamera$takePhoto$_takePhoto$1> continuation) {
        super(1, continuation);
        this.this$0 = momentCamera;
        this.$shootConfig = motionShootConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MomentCamera$takePhoto$_takePhoto$1(this.this$0, this.$shootConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Bitmap> continuation) {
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
            MomentCamera momentCamera = this.this$0;
            MotionShootConfig motionShootConfig = this.$shootConfig;
            this.label = 1;
            obj = momentCamera.LIZ(motionShootConfig, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
