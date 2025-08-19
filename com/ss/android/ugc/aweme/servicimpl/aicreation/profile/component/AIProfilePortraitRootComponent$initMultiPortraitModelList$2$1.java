package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C417540GIr;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$initMultiPortraitModelList$2$1", f = "AIProfilePortraitRootComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$initMultiPortraitModelList$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AIProfilePortraitRootComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$initMultiPortraitModelList$2$1(AIProfilePortraitRootComponent aIProfilePortraitRootComponent, Continuation<? super AIProfilePortraitRootComponent$initMultiPortraitModelList$2$1> continuation) {
        super(2, continuation);
        this.this$0 = aIProfilePortraitRootComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIProfilePortraitRootComponent$initMultiPortraitModelList$2$1 aIProfilePortraitRootComponent$initMultiPortraitModelList$2$1 = new AIProfilePortraitRootComponent$initMultiPortraitModelList$2$1(this.this$0, continuation);
        aIProfilePortraitRootComponent$initMultiPortraitModelList$2$1.L$0 = obj;
        return aIProfilePortraitRootComponent$initMultiPortraitModelList$2$1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            AIProfilePortraitRootComponent aIProfilePortraitRootComponent = this.this$0;
            aIProfilePortraitRootComponent.getClass();
            LoraPortraitFetcherKt.LIZIZ(FetchPortraitScene.AIProfilePortraitHomepage, new C417540GIr(aIProfilePortraitRootComponent, coroutineScope));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
