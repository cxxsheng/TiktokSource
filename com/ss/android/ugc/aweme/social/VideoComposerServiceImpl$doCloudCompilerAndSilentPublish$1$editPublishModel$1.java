package com.ss.android.ugc.aweme.social;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1", f = "VideoComposerServiceImpl.kt", i = {0}, l = {243}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1 extends SuspendLambda implements Function2<Intent, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Intent> $intent;
    public final /* synthetic */ Ref.BooleanRef $notInterceptCompiler;
    public final /* synthetic */ Function2<Intent, Continuation<? super Boolean>, Object> $onComposeDone;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1(Ref.BooleanRef booleanRef, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Ref.ObjectRef<Intent> objectRef, Continuation<? super VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1> continuation) {
        super(2, continuation);
        this.$notInterceptCompiler = booleanRef;
        this.$onComposeDone = function2;
        this.$intent = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1 videoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1 = new VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1(this.$notInterceptCompiler, this.$onComposeDone, this.$intent, continuation);
        videoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1.L$0 = obj;
        return videoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Intent intent, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        T t2;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean zBooleanValue = true;
        if (i != 0) {
            if (i == 1) {
                booleanRef = (Ref.BooleanRef) this.L$1;
                Object obj3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Object obj4 = this.L$0;
            booleanRef = this.$notInterceptCompiler;
            Function2<Intent, Continuation<? super Boolean>, Object> function2 = this.$onComposeDone;
            t2 = obj4;
            if (function2 != 0) {
                this.L$0 = obj4;
                this.L$1 = booleanRef;
                this.label = 1;
                obj = function2.invoke(obj4, this);
                obj2 = obj4;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            booleanRef.element = zBooleanValue;
            this.$intent.element = t2;
            return Unit.INSTANCE;
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        t2 = obj2;
        booleanRef.element = zBooleanValue;
        this.$intent.element = t2;
        return Unit.INSTANCE;
    }
}
