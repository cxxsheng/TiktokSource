package kotlin.jvm.internal;

import X.C0UCT;
import X.C545170LJo;
import X.C694510R5y;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS16S0220000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0220000_37 aLambdaS16S0220000_37) {
        String template_id;
        InterfaceC740260Su5 interfaceC740260Su5I0;
        C694510R5y<TaskStatus> c694510R5yEO;
        C694510R5y<TaskStatus> c694510R5yEO2;
        TaskStatus taskStatusLIZLLL;
        CKGenericTemplateModel cKGenericTemplateModel;
        ((GenericTemplateEditComponent) aLambdaS16S0220000_37.l1).setState(AFLambdaS371S0000000_16.get$arr$(446));
        C0UCT c0uct = ((GenericTemplateEditComponent) aLambdaS16S0220000_37.l1).z;
        Status status = null;
        if (c0uct != null && (cKGenericTemplateModel = c0uct.LIZ) != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        TaskStatus taskStatus = new TaskStatus(0L, template_id, false, Status.PREPROCESS_FAIL, false, false, null, 0L, true, null, aLambdaS16S0220000_37.z3, aLambdaS16S0220000_37.z2, true, false, 0);
        ((InterfaceC741680SwN) aLambdaS16S0220000_37.l0).getEditor().LIZ.LIZJ();
        ((InterfaceC741680SwN) aLambdaS16S0220000_37.l0).getEditor().LJIJI();
        InterfaceC740260Su5 interfaceC740260Su5I02 = ((GenericTemplateEditComponent) aLambdaS16S0220000_37.l1).I0();
        if (interfaceC740260Su5I02 != null && (c694510R5yEO2 = interfaceC740260Su5I02.eO()) != null && (taskStatusLIZLLL = c694510R5yEO2.LIZLLL()) != null) {
            status = taskStatusLIZLLL.getStatus();
        }
        if (status == Status.PREPROCESS_START && (interfaceC740260Su5I0 = ((GenericTemplateEditComponent) aLambdaS16S0220000_37.l1).I0()) != null && (c694510R5yEO = interfaceC740260Su5I0.eO()) != null) {
            c694510R5yEO.LJI(taskStatus);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0220000_37 aLambdaS16S0220000_37) {
        String template_id;
        InterfaceC740260Su5 interfaceC740260Su5I0;
        C694510R5y<TaskStatus> c694510R5yEO;
        C694510R5y<TaskStatus> c694510R5yEO2;
        TaskStatus taskStatusLIZLLL;
        CKGenericTemplateModel cKGenericTemplateModel;
        ((GenericTemplateEditComponent) aLambdaS16S0220000_37.l1).setState(AFLambdaS371S0000000_16.get$arr$(447));
        C0UCT c0uct = ((GenericTemplateEditComponent) aLambdaS16S0220000_37.l1).z;
        Status status = null;
        if (c0uct != null && (cKGenericTemplateModel = c0uct.LIZ) != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        TaskStatus taskStatus = new TaskStatus(0L, template_id, false, Status.PREPROCESS_SUCCESS, false, false, null, 0L, true, null, aLambdaS16S0220000_37.z3, aLambdaS16S0220000_37.z2, true, false, 0);
        ((InterfaceC741680SwN) aLambdaS16S0220000_37.l0).getEditor().LIZ.LIZJ();
        ((InterfaceC741680SwN) aLambdaS16S0220000_37.l0).getEditor().LJIJI();
        C545170LJo.LIZ("getPreprocessParams, onSuccess commit ");
        InterfaceC740260Su5 interfaceC740260Su5I02 = ((GenericTemplateEditComponent) aLambdaS16S0220000_37.l1).I0();
        if (interfaceC740260Su5I02 != null && (c694510R5yEO2 = interfaceC740260Su5I02.eO()) != null && (taskStatusLIZLLL = c694510R5yEO2.LIZLLL()) != null) {
            status = taskStatusLIZLLL.getStatus();
        }
        if (status == Status.PREPROCESS_START && (interfaceC740260Su5I0 = ((GenericTemplateEditComponent) aLambdaS16S0220000_37.l1).I0()) != null && (c694510R5yEO = interfaceC740260Su5I0.eO()) != null) {
            c694510R5yEO.LJI(taskStatus);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0220000_37(GenericTemplateEditComponent genericTemplateEditComponent, boolean z, boolean z2, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = genericTemplateEditComponent;
        this.z3 = z;
        this.z2 = z2;
        this.l0 = interfaceC741680SwN;
    }
}
