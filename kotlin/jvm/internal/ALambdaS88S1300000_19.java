package kotlin.jvm.internal;

import X.C798140VCn;
import X.C806950VeM;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.experiment.ThirdPartyLoginMessageSetting;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class ALambdaS88S1300000_19 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S1300000_19 aLambdaS88S1300000_19) {
        ThirdPartyUtil thirdPartyUtil = ThirdPartyUtil.LIZ;
        ThirdPartyLoginMessageSetting.DialogType dialogType = (ThirdPartyLoginMessageSetting.DialogType) aLambdaS88S1300000_19.l3;
        thirdPartyUtil.getClass();
        ThirdPartyUtil.LIZ(dialogType, "close");
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS88S1300000_19.l1;
        String strLJ = ((C806950VeM) aLambdaS88S1300000_19.l2).LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        AccountMobHelper.LJIILL(baseAccountFlowFragment, new C798140VCn("window", "submit", strLJ), false, "exit", aLambdaS88S1300000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS88S1300000_19 aLambdaS88S1300000_19) {
        ThirdPartyUtil thirdPartyUtil = ThirdPartyUtil.LIZ;
        ThirdPartyLoginMessageSetting.DialogType dialogType = (ThirdPartyLoginMessageSetting.DialogType) aLambdaS88S1300000_19.l3;
        thirdPartyUtil.getClass();
        ThirdPartyUtil.LIZ(dialogType, "close");
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS88S1300000_19.l1;
        String strLJ = ((C806950VeM) aLambdaS88S1300000_19.l2).LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        AccountMobHelper.LJIILL(baseAccountFlowFragment, new C798140VCn("window", "submit", strLJ), false, "exit", aLambdaS88S1300000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS88S1300000_19 aLambdaS88S1300000_19) {
        ThirdPartyUtil thirdPartyUtil = ThirdPartyUtil.LIZ;
        ThirdPartyLoginMessageSetting.DialogType dialogType = (ThirdPartyLoginMessageSetting.DialogType) aLambdaS88S1300000_19.l3;
        thirdPartyUtil.getClass();
        ThirdPartyUtil.LIZ(dialogType, "know");
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS88S1300000_19.l1;
        String strLJ = ((C806950VeM) aLambdaS88S1300000_19.l2).LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        AccountMobHelper.LJIILL(baseAccountFlowFragment, new C798140VCn("window", "submit", strLJ), false, "cancel", aLambdaS88S1300000_19.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S1300000_19(ThirdPartyLoginMessageSetting.DialogType dialogType, BaseAccountFlowFragment baseAccountFlowFragment, C806950VeM c806950VeM, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = dialogType;
        this.l1 = baseAccountFlowFragment;
        this.l2 = c806950VeM;
        this.s0 = str;
    }
}
