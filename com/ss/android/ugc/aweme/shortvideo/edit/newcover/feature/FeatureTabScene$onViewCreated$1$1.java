package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature;

import X.C765720Tu3;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene$onViewCreated$1$1", f = "FeatureTabScene.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class FeatureTabScene$onViewCreated$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeatureTabScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureTabScene$onViewCreated$1$1(FeatureTabScene featureTabScene, Continuation<? super FeatureTabScene$onViewCreated$1$1> continuation) {
        super(2, continuation);
        this.this$0 = featureTabScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeatureTabScene$onViewCreated$1$1(this.this$0, continuation);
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
            FeatureTabScene featureTabScene = this.this$0;
            MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) featureTabScene.r.getValue(featureTabScene, FeatureTabScene.s[6]);
            if (mutableSharedFlow != null) {
                C765720Tu3 c765720Tu3 = C765720Tu3.LIZ;
                this.label = 1;
                if (mutableSharedFlow.emit(c765720Tu3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
