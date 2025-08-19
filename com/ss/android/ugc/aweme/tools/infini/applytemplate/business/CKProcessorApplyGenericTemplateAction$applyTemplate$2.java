package com.ss.android.ugc.aweme.tools.infini.applytemplate.business;

import X.C1879250ytU;
import X.C1879260ytV;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.property.ToolsTemplatePrepareTimeOutTime;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKProcessorApplyGenericTemplateAction$applyTemplate$2", f = "CKProcessorApplyGenericTemplateAction.kt", i = {}, l = {NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class CKProcessorApplyGenericTemplateAction$applyTemplate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GenericTemplate $genericTemplate;
    public int label;
    public final /* synthetic */ CKProcessorApplyGenericTemplateAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKProcessorApplyGenericTemplateAction$applyTemplate$2(CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction, GenericTemplate genericTemplate, Continuation<? super CKProcessorApplyGenericTemplateAction$applyTemplate$2> continuation) {
        super(2, continuation);
        this.this$0 = cKProcessorApplyGenericTemplateAction;
        this.$genericTemplate = genericTemplate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKProcessorApplyGenericTemplateAction$applyTemplate$2(this.this$0, this.$genericTemplate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TaskStatus taskStatus;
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
            long jLongValue = ((Number) ToolsTemplatePrepareTimeOutTime.LIZ.getValue()).longValue();
            this.label = 1;
            if (DelayKt.delay(jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction = this.this$0;
        GenericTemplate genericTemplate = this.$genericTemplate;
        Job job = cKProcessorApplyGenericTemplateAction.LJII;
        String template_id = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        cKProcessorApplyGenericTemplateAction.LJIIIZ = false;
        TaskStatus task = genericTemplate.getTask();
        if (task != null) {
            taskStatus = TaskStatus.LIZ(task, 0L, true, Status.PREPROCESS_TIMEOUT, false, false, null, 0L, !cKProcessorApplyGenericTemplateAction.LJIIIIZZ, null, 32499);
        } else {
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            }
            taskStatus = new TaskStatus(0L, template_id, true, Status.PREPROCESS_TIMEOUT, false, C1879260ytV.LIZ(cKProcessorApplyGenericTemplateAction.LJIIJJI), null, 0L, !cKProcessorApplyGenericTemplateAction.LJIIIIZZ, null, cKProcessorApplyGenericTemplateAction.LJIIL, cKProcessorApplyGenericTemplateAction.LJIILIIL, false, false, 0);
        }
        cKProcessorApplyGenericTemplateAction.LIZLLL(genericTemplate, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }
}
