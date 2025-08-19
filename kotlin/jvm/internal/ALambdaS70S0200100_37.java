package kotlin.jvm.internal;

import X.C1879250ytU;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalAigc;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS70S0200100_37 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S0200100_37 aLambdaS70S0200100_37) {
        TaskStatus taskStatus;
        String template_id;
        if (((GenericTemplate) aLambdaS70S0200100_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS70S0200100_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, aLambdaS70S0200100_37.j2, true, Status.TASK_AIGC_FAIL, false, false, null, 0L, false, null, 32754);
        } else {
            long j = aLambdaS70S0200100_37.j2;
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS70S0200100_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(j, template_id, true, Status.TASK_AIGC_FAIL, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS70S0200100_37.l1).LJI((GenericTemplate) aLambdaS70S0200100_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S0200100_37 aLambdaS70S0200100_37) {
        TaskStatus taskStatus;
        String template_id;
        if (((GenericTemplate) aLambdaS70S0200100_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS70S0200100_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, aLambdaS70S0200100_37.j2, false, Status.TASK_AIGC_START, false, false, Float.valueOf(0.02f), ToolsTemplateLoadingIntervalAigc.LIZ(), false, null, 32566);
        } else {
            long j = aLambdaS70S0200100_37.j2;
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS70S0200100_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(j, template_id, false, Status.TASK_AIGC_START, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS70S0200100_37.l1).LJI((GenericTemplate) aLambdaS70S0200100_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS70S0200100_37 aLambdaS70S0200100_37) {
        TaskStatus taskStatus;
        String template_id;
        if (((GenericTemplate) aLambdaS70S0200100_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS70S0200100_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, aLambdaS70S0200100_37.j2, false, Status.TASK_AIGC_SUCCESS, false, false, null, 0L, false, null, 32758);
        } else {
            long j = aLambdaS70S0200100_37.j2;
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS70S0200100_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(j, template_id, false, Status.TASK_AIGC_SUCCESS, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS70S0200100_37.l1).LJI((GenericTemplate) aLambdaS70S0200100_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0200100_37(GenericTemplate genericTemplate, long j, ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplate;
        this.j2 = j;
        this.l1 = applyGenericTemplateActionWithProcess;
    }
}
