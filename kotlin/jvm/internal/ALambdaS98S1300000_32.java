package kotlin.jvm.internal;

import X.C1615240s1f;
import X.C1626930sKW;
import X.InterfaceC1614920s19;
import X.InterfaceC1627130sKq;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes27.dex */
public class ALambdaS98S1300000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS98S1300000_32 aLambdaS98S1300000_32) {
        C1615240s1f c1615240s1f = ((C1626930sKW) aLambdaS98S1300000_32.l3).q;
        if (c1615240s1f != null) {
            c1615240s1f.LIZLLL("LOAD_URL_START");
        }
        ((InterfaceC1614920s19) aLambdaS98S1300000_32.l2).loadUrl(aLambdaS98S1300000_32.s0);
        ((InterfaceC1627130sKq) aLambdaS98S1300000_32.l1).LIZIZ((InterfaceC1614920s19) aLambdaS98S1300000_32.l2);
        C1615240s1f c1615240s1f2 = ((C1626930sKW) aLambdaS98S1300000_32.l3).q;
        if (c1615240s1f2 != null) {
            c1615240s1f2.LIZLLL("LOAD_URL_END");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS98S1300000_32 r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS98S1300000_32.invoke$0(kotlin.jvm.internal.ALambdaS98S1300000_32):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1300000_32(ProfitCheckType profitCheckType, ProfitCheckType profitCheckType2, ProfitCheckServiceImpl profitCheckServiceImpl, Map<String, ? extends Object> map, String str) {
        super(0);
        this.$t = str;
        this.l2 = profitCheckType;
        this.l3 = profitCheckType2;
        this.l1 = profitCheckServiceImpl;
        this.s0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1300000_32(C1626930sKW c1626930sKW, InterfaceC1614920s19 interfaceC1614920s19, String str, InterfaceC1627130sKq interfaceC1627130sKq, int i) {
        super(0);
        this.$t = i;
        this.l3 = c1626930sKW;
        this.l2 = interfaceC1614920s19;
        this.s0 = str;
        this.l1 = interfaceC1627130sKq;
    }
}
