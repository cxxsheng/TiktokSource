package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C545170LJo;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcess$reallyApply$2", f = "OptimizeApplyGenericTemplateActionWithProcess.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class OptimizeApplyGenericTemplateActionWithProcess$reallyApply$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GenericTemplate $genericTemplate;
    public int label;
    public final /* synthetic */ OptimizeApplyGenericTemplateActionWithProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizeApplyGenericTemplateActionWithProcess$reallyApply$2(OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, GenericTemplate genericTemplate, Continuation<? super OptimizeApplyGenericTemplateActionWithProcess$reallyApply$2> continuation) {
        super(2, continuation);
        this.this$0 = optimizeApplyGenericTemplateActionWithProcess;
        this.$genericTemplate = genericTemplate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OptimizeApplyGenericTemplateActionWithProcess$reallyApply$2(this.this$0, this.$genericTemplate, continuation);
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoLength=");
            sb.append(CreationReviewerExtKt.K0(this.this$0.LIZ.LIZ));
            C545170LJo.LIZ(StringBuilderCache.release(sb));
            long jLongValue = ((Number) ToolsTemplatePrepareTimeOutTime.LIZ.getValue()).longValue();
            this.label = 1;
            if (DelayKt.delay(jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("apply applyGenericTemplate template:timeout: ");
        CKGenericTemplateModel genericTemplateModel = this.$genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb2.append(template_id);
        C545170LJo.LIZ(StringBuilderCache.release(sb2));
        OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = this.this$0;
        GenericTemplate genericTemplate = this.$genericTemplate;
        Job job = optimizeApplyGenericTemplateActionWithProcess.LJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        optimizeApplyGenericTemplateActionWithProcess.LJIIIZ = false;
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(genericTemplate, optimizeApplyGenericTemplateActionWithProcess, 117));
        return Unit.INSTANCE;
    }
}
