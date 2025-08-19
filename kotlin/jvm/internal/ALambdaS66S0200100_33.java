package kotlin.jvm.internal;

import X.C1672170tVU;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class ALambdaS66S0200100_33 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S0200100_33 aLambdaS66S0200100_33) {
        C1672170tVU.LIZ(0L, ((QUIManager) aLambdaS66S0200100_33.l1).getUiManagerKey(), ((QUIModule) aLambdaS66S0200100_33.l0).getModuleKey(), AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "buildModule.end");
        C1672170tVU.LIZ(System.currentTimeMillis() - aLambdaS66S0200100_33.j2, ((QUIManager) aLambdaS66S0200100_33.l1).getUiManagerKey(), ((QUIModule) aLambdaS66S0200100_33.l0).getModuleKey(), "perf_module_build", "buildModule.cost");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S0200100_33 aLambdaS66S0200100_33) {
        C1672170tVU.LIZ(0L, ((QUIManager) aLambdaS66S0200100_33.l1).getUiManagerKey(), ((QUIModule) aLambdaS66S0200100_33.l0).getModuleKey(), AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "createView.end");
        C1672170tVU.LIZ(System.currentTimeMillis() - aLambdaS66S0200100_33.j2, ((QUIManager) aLambdaS66S0200100_33.l1).getUiManagerKey(), ((QUIModule) aLambdaS66S0200100_33.l0).getModuleKey(), "perf_module_view_create", "createView.cost");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS66S0200100_33 aLambdaS66S0200100_33) {
        C1672170tVU.LIZ(0L, ((QUIManager) aLambdaS66S0200100_33.l1).getUiManagerKey(), ((QUIModule) aLambdaS66S0200100_33.l0).getModuleKey(), AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "initModule.end");
        C1672170tVU.LIZ(System.currentTimeMillis() - aLambdaS66S0200100_33.j2, ((QUIManager) aLambdaS66S0200100_33.l1).getUiManagerKey(), ((QUIModule) aLambdaS66S0200100_33.l0).getModuleKey(), "perf_module_init", "initModule");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0200100_33(QUIManager qUIManager, QUIModule qUIModule, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = qUIManager;
        this.l0 = qUIModule;
        this.j2 = j;
    }
}
