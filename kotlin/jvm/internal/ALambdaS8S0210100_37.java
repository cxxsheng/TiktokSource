package kotlin.jvm.internal;

import X.C1879250ytU;
import X.C545170LJo;
import X.C731830SgU;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcess;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS8S0210100_37 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0210100_37 aLambdaS8S0210100_37) {
        String title;
        TaskStatus taskStatus;
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyGenericTemplate: startTask last genericTemplate.task = ");
        sb.append(((GenericTemplate) aLambdaS8S0210100_37.l0).getTask());
        sb.append(", title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS8S0210100_37.l0).getGenericTemplateModel();
        String template_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        c731830SgU.LJIIJ(StringBuilderCache.release(sb));
        if (((GenericTemplate) aLambdaS8S0210100_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS8S0210100_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, aLambdaS8S0210100_37.j3, false, Status.TASK_START, aLambdaS8S0210100_37.z2, false, null, 0L, false, null, 32706);
        } else {
            long j = aLambdaS8S0210100_37.j3;
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS8S0210100_37.l0).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            taskStatus = new TaskStatus(j, template_id, false, Status.TASK_START, aLambdaS8S0210100_37.z2, false, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS8S0210100_37.l1).LJI((GenericTemplate) aLambdaS8S0210100_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0210100_37 aLambdaS8S0210100_37) {
        String title;
        TaskStatus taskStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【startTask】 genericTemplate.task = ");
        sb.append(((GenericTemplate) aLambdaS8S0210100_37.l0).getTask());
        sb.append(", title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS8S0210100_37.l0).getGenericTemplateModel();
        String template_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        if (((GenericTemplate) aLambdaS8S0210100_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS8S0210100_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, aLambdaS8S0210100_37.j3, false, Status.TASK_START, aLambdaS8S0210100_37.z2, false, null, 0L, false, null, 32706);
        } else {
            long j = aLambdaS8S0210100_37.j3;
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS8S0210100_37.l0).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            Status status = Status.TASK_START;
            boolean z = aLambdaS8S0210100_37.z2;
            OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS8S0210100_37.l1;
            taskStatus = new TaskStatus(j, template_id, false, status, z, false, null, 0L, true, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
        }
        ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS8S0210100_37.l1).LJFF((GenericTemplate) aLambdaS8S0210100_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0210100_37(GenericTemplate genericTemplate, long j, boolean z, OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplate;
        this.j3 = j;
        this.z2 = z;
        this.l1 = optimizeApplyGenericTemplateActionWithProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0210100_37(GenericTemplate genericTemplate, long j, boolean z, ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplate;
        this.j3 = j;
        this.z2 = z;
        this.l1 = applyGenericTemplateActionWithProcess;
    }
}
