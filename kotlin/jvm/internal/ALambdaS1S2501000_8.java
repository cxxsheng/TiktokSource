package kotlin.jvm.internal;

import X.C1832960xgp;
import X.C397450FbQ;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes54.dex */
public class ALambdaS1S2501000_8 extends Lambda implements Function0 {
    public final int $t;
    public int i7;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2501000_8 aLambdaS1S2501000_8) {
        Function3 function3 = (Function3) aLambdaS1S2501000_8.l5;
        C1832960xgp c1832960xgp = (C1832960xgp) aLambdaS1S2501000_8.l2;
        String str = aLambdaS1S2501000_8.s1;
        function3.invoke(c1832960xgp, str, new ALambdaS1S2501000_8((GroupSettingDialog) aLambdaS1S2501000_8.l6, (GroupSettingDialog) aLambdaS1S2501000_8.i7, (int) c1832960xgp, (C1832960xgp) function3, (Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit>) aLambdaS1S2501000_8.l3, (Function1<? super String, String>) aLambdaS1S2501000_8.l4, (Function0<String>) str, aLambdaS1S2501000_8.s0, (String) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2501000_8 aLambdaS1S2501000_8) {
        C397450FbQ c397450FbQ;
        GroupSettingDialog groupSettingDialog = (GroupSettingDialog) aLambdaS1S2501000_8.l6;
        groupSettingDialog.f = aLambdaS1S2501000_8.i7;
        C1832960xgp c1832960xgp = (C1832960xgp) aLambdaS1S2501000_8.l2;
        List<C397450FbQ> listLJIIIIZZ = c1832960xgp.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            c397450FbQ = listLJIIIIZZ.get(((GroupSettingDialog) aLambdaS1S2501000_8.l6).f);
        } else {
            c397450FbQ = null;
        }
        groupSettingDialog.H1(c1832960xgp, c397450FbQ);
        ((GroupSettingDialog) aLambdaS1S2501000_8.l6).E1((C1832960xgp) aLambdaS1S2501000_8.l2, (Function3) aLambdaS1S2501000_8.l5, (Function1) aLambdaS1S2501000_8.l3, (Function0) aLambdaS1S2501000_8.l4, aLambdaS1S2501000_8.s1, aLambdaS1S2501000_8.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S2501000_8(GroupSettingDialog groupSettingDialog, GroupSettingDialog groupSettingDialog2, int i, C1832960xgp c1832960xgp, Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> function3, Function1<? super String, String> function1, Function0<String> function0, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l6 = groupSettingDialog;
        this.i7 = groupSettingDialog2;
        this.l2 = i;
        this.l5 = c1832960xgp;
        this.l3 = function3;
        this.l4 = function1;
        this.s1 = function0;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S2501000_8(Function3 function3, Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> function32, C1832960xgp c1832960xgp, String str, GroupSettingDialog groupSettingDialog, int i, Function1<? super String, String> function1, Function0<String> function0, String str2) {
        super(0);
        this.$t = str2;
        this.l5 = function3;
        this.l2 = function32;
        this.s1 = c1832960xgp;
        this.l6 = str;
        this.i7 = groupSettingDialog;
        this.l3 = i;
        this.l4 = function1;
        this.s0 = function0;
    }
}
