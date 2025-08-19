package kotlin.jvm.internal;

import X.C23435090c;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.SpecialCoverOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS0S1130000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;
    public boolean z3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1130000_46 aLambdaS0S1130000_46) {
        String strLIZ;
        String str = aLambdaS0S1130000_46.s0;
        if (str != null && str.length() != 0) {
            strLIZ = aLambdaS0S1130000_46.s0;
        } else if (aLambdaS0S1130000_46.z4) {
            strLIZ = C23435090c.LIZ(R.string.__res_0x7f1147ba);
        } else {
            strLIZ = "";
        }
        if (aLambdaS0S1130000_46.z2) {
            ((BaseOpenPanel) aLambdaS0S1130000_46.l1).LJIIIZ().performClick();
        } else {
            BaseOpenPanel baseOpenPanel = (BaseOpenPanel) aLambdaS0S1130000_46.l1;
            boolean z = baseOpenPanel.u;
            if (z) {
                baseOpenPanel.LJJJJ(z);
                ((BaseOpenPanel) aLambdaS0S1130000_46.l1).u = false;
            } else if (aLambdaS0S1130000_46.z3) {
                baseOpenPanel.LJJJJ(true);
            } else {
                baseOpenPanel.LJJJJIZL();
                if (strLIZ.length() > 0) {
                    RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                    FragmentActivity fragmentActivity = ((BaseOpenPanel) aLambdaS0S1130000_46.l1).a;
                    redPacketUtils.getClass();
                    RedPacketUtils.LJIILJJIL(fragmentActivity, strLIZ, 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1130000_46 aLambdaS0S1130000_46) {
        String strLIZ;
        String str = aLambdaS0S1130000_46.s0;
        if (str != null && str.length() != 0) {
            strLIZ = aLambdaS0S1130000_46.s0;
        } else if (aLambdaS0S1130000_46.z4) {
            strLIZ = C23435090c.LIZ(R.string.__res_0x7f1147ba);
        } else {
            strLIZ = "";
        }
        if (aLambdaS0S1130000_46.z2) {
            ((SpecialCoverOpenPanel) aLambdaS0S1130000_46.l1).l.performClick();
        } else {
            SpecialCoverOpenPanel specialCoverOpenPanel = (SpecialCoverOpenPanel) aLambdaS0S1130000_46.l1;
            if (specialCoverOpenPanel.v) {
                specialCoverOpenPanel.LJJIII(true);
                ((SpecialCoverOpenPanel) aLambdaS0S1130000_46.l1).v = false;
            } else if (aLambdaS0S1130000_46.z3) {
                specialCoverOpenPanel.LJJIII(true);
            } else {
                specialCoverOpenPanel.r.setVisibility(8);
                if (strLIZ.length() > 0) {
                    RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                    FragmentActivity fragmentActivity = ((SpecialCoverOpenPanel) aLambdaS0S1130000_46.l1).a;
                    redPacketUtils.getClass();
                    RedPacketUtils.LJIILJJIL(fragmentActivity, strLIZ, 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1130000_46(String str, boolean z, boolean z2, BaseOpenPanel baseOpenPanel, boolean z3, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z4 = z;
        this.z2 = z2;
        this.l1 = baseOpenPanel;
        this.z3 = z3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1130000_46(String str, boolean z, boolean z2, SpecialCoverOpenPanel specialCoverOpenPanel, boolean z3, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z4 = z;
        this.z2 = z2;
        this.l1 = specialCoverOpenPanel;
        this.z3 = z3;
    }
}
