package com.ss.android.ugc.gamora.recorder.inspire;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent$preloadTemplateStruct$1$onSuccess$1", f = "InspireLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireLogicComponent$preloadTemplateStruct$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $response;
    public int label;
    public final /* synthetic */ InspireLogicComponent.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireLogicComponent$preloadTemplateStruct$1$onSuccess$1(InspireLogicComponent.AnonymousClass1 anonymousClass1, Object obj, Continuation<? super InspireLogicComponent$preloadTemplateStruct$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = anonymousClass1;
        this.$response = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireLogicComponent$preloadTemplateStruct$1$onSuccess$1(this.this$0, this.$response, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CKGenericTemplateList cKGenericTemplateList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InspireLogicComponent.AnonymousClass1 anonymousClass1 = this.this$0;
            Object obj2 = this.$response;
            anonymousClass1.getClass();
            if ((obj2 instanceof CKGenericTemplateList) && (cKGenericTemplateList = (CKGenericTemplateList) obj2) != null) {
                InspireLogicComponent inspireLogicComponent = InspireLogicComponent.this;
                List<CKGenericTemplateModel> template_list = cKGenericTemplateList.getTemplate_list();
                if (template_list != null) {
                    for (CKGenericTemplateModel cKGenericTemplateModel : template_list) {
                        String template_id = cKGenericTemplateModel.getTemplate_id();
                        if (template_id != null) {
                            inspireLogicComponent.f13999m.put(template_id, cKGenericTemplateModel);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
