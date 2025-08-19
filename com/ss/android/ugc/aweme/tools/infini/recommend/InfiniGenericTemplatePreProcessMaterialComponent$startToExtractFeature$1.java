package com.ss.android.ugc.aweme.tools.infini.recommend;

import X.C1390270mAo;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1", f = "InfiniGenericTemplatePreProcessMaterialComponent.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1390270mAo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1(C1390270mAo c1390270mAo, Continuation<? super InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1> continuation) {
        super(2, continuation);
        this.this$0 = c1390270mAo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1 infiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1 = new InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1(this.this$0, continuation);
        infiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1.L$0 = obj;
        return infiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveData liveData;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                liveData = (LiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1$async$1(this.this$0, null), 2, null);
            liveData = this.this$0.e;
            this.L$0 = liveData;
            this.label = 1;
            obj = deferredAsync$default.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        liveData.setValue(obj);
        return Unit.INSTANCE;
    }
}
