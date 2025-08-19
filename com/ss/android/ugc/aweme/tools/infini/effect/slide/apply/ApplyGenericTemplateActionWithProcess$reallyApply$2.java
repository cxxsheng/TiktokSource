package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C731830SgU;
import bytekn.foundation.logger.Log;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.ToolsTemplatePrepareTimeOutTime;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess$reallyApply$2", f = "ApplyGenericTemplateActionWithProcess.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class ApplyGenericTemplateActionWithProcess$reallyApply$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GenericTemplate $genericTemplate;
    public int label;
    public final /* synthetic */ ApplyGenericTemplateActionWithProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplyGenericTemplateActionWithProcess$reallyApply$2(ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, GenericTemplate genericTemplate, Continuation<? super ApplyGenericTemplateActionWithProcess$reallyApply$2> continuation) {
        super(2, continuation);
        this.this$0 = applyGenericTemplateActionWithProcess;
        this.$genericTemplate = genericTemplate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ApplyGenericTemplateActionWithProcess$reallyApply$2(this.this$0, this.$genericTemplate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String template_id;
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
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoLength=");
            sb.append(CreationReviewerExtKt.K0(this.this$0.LIZ.LIZ));
            log.d("ApplyGenericTemplate", StringBuilderCache.release(sb));
            long jLongValue = ((Number) ToolsTemplatePrepareTimeOutTime.LIZ.getValue()).longValue();
            this.label = 1;
            if (DelayKt.delay(jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ApplyGenericTemplate-- apply applyGenericTemplate template:timeout : ");
        CKGenericTemplateModel genericTemplateModel = this.$genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb2.append(template_id);
        c731830SgU.LJIIJ(StringBuilderCache.release(sb2));
        ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess = this.this$0;
        GenericTemplate genericTemplate = this.$genericTemplate;
        Job job = applyGenericTemplateActionWithProcess.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(genericTemplate, applyGenericTemplateActionWithProcess, 110));
        return Unit.INSTANCE;
    }
}
