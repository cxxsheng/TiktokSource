package kotlin.jvm.internal;

import X.C798140VCn;
import X.C806950VeM;
import X.InterfaceC806980VeP;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.experiment.ThirdPartyLoginMessageSetting;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class ALambdaS40S1400000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S1400000_19 aLambdaS40S1400000_19) {
        InterfaceC806980VeP interfaceC806980VeP = (InterfaceC806980VeP) aLambdaS40S1400000_19.l2;
        if (interfaceC806980VeP != null) {
            interfaceC806980VeP.LIZJ();
        }
        ThirdPartyUtil thirdPartyUtil = ThirdPartyUtil.LIZ;
        ThirdPartyLoginMessageSetting.DialogType dialogType = (ThirdPartyLoginMessageSetting.DialogType) aLambdaS40S1400000_19.l4;
        thirdPartyUtil.getClass();
        ThirdPartyUtil.LIZ(dialogType, "phone");
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS40S1400000_19.l1;
        String strLJ = ((C806950VeM) aLambdaS40S1400000_19.l3).LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        AccountMobHelper.LJIILL(baseAccountFlowFragment, new C798140VCn("window", "submit", strLJ), false, "sms_login", aLambdaS40S1400000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S1400000_19 aLambdaS40S1400000_19) {
        InterfaceC806980VeP interfaceC806980VeP = (InterfaceC806980VeP) aLambdaS40S1400000_19.l2;
        if (interfaceC806980VeP != null) {
            interfaceC806980VeP.LIZIZ();
        }
        ThirdPartyUtil thirdPartyUtil = ThirdPartyUtil.LIZ;
        ThirdPartyLoginMessageSetting.DialogType dialogType = (ThirdPartyLoginMessageSetting.DialogType) aLambdaS40S1400000_19.l4;
        thirdPartyUtil.getClass();
        ThirdPartyUtil.LIZ(dialogType, "continue");
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS40S1400000_19.l1;
        String strLJ = ((C806950VeM) aLambdaS40S1400000_19.l3).LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        AccountMobHelper.LJIILL(baseAccountFlowFragment, new C798140VCn("window", "submit", strLJ), false, "continue_login", aLambdaS40S1400000_19.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1400000_19(InterfaceC806980VeP interfaceC806980VeP, ThirdPartyLoginMessageSetting.DialogType dialogType, BaseAccountFlowFragment baseAccountFlowFragment, C806950VeM c806950VeM, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = interfaceC806980VeP;
        this.l4 = dialogType;
        this.l1 = baseAccountFlowFragment;
        this.l3 = c806950VeM;
        this.s0 = str;
    }
}
