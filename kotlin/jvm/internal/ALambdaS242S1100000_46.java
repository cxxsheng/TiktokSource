package kotlin.jvm.internal;

import X.C1440650nU4;
import X.C1726060uuP;
import X.C1AXP;
import X.C23435090c;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferReceiveNotifyPanel;
import com.ss.android.ugc.aweme.fund.transfer.service.TransferService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes42.dex */
public class ALambdaS242S1100000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S1100000_46(TransferService transferService, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = transferService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S1100000_46(TransferReceiveNotifyPanel transferReceiveNotifyPanel, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = transferReceiveNotifyPanel;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS242S1100000_46 aLambdaS242S1100000_46, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((TransferReceiveNotifyPanel) aLambdaS242S1100000_46.l1).LJIILL(aLambdaS242S1100000_46.s0, C23435090c.LIZJ(R.string.__res_0x7f114284));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS242S1100000_46 aLambdaS242S1100000_46, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        TransferService transferService = (TransferService) aLambdaS242S1100000_46.l1;
        String str = aLambdaS242S1100000_46.s0;
        transferService.getClass();
        C1440650nU4 c1440650nU4 = new C1440650nU4(IMRedPacketCoverConfig.LIZ().getSplitBillSendSchema());
        c1440650nU4.LIZLLL("conversation_id", str);
        c1440650nU4.LIZLLL("tea_source", "chat_group");
        c1440650nU4.LIZLLL("caijing_sdk_version", TTCJPayUtils.Companion.getInstance().getSDKVersion());
        C1726060uuP.LIZIZ(c1440650nU4.LJ(), "transfer_h5");
        dialog.dismiss();
        C1AXP.LJ(aLambdaS242S1100000_46.s0, false);
        return Unit.INSTANCE;
    }
}
