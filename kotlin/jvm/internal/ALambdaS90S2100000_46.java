package kotlin.jvm.internal;

import X.C1AXP;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.fund.transfer.TransferSendActivity;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes42.dex */
public class ALambdaS90S2100000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS90S2100000_46 aLambdaS90S2100000_46, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String str = aLambdaS90S2100000_46.s1;
        String str2 = aLambdaS90S2100000_46.s0;
        TransferSendParams transferSendParams = ((TransferSendPanel) aLambdaS90S2100000_46.l2).LJIIL().c;
        Intrinsics.checkNotNull(transferSendParams);
        C1AXP.LJIILIIL(str, str2, transferSendParams);
        dialog.dismiss();
        TransferSendActivity.X3(((TransferSendPanel) aLambdaS90S2100000_46.l2).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS90S2100000_46 aLambdaS90S2100000_46, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String str = aLambdaS90S2100000_46.s1;
        String str2 = aLambdaS90S2100000_46.s0;
        TransferSendParams transferSendParams = ((TransferSendPanel) aLambdaS90S2100000_46.l2).LJIIL().c;
        Intrinsics.checkNotNull(transferSendParams);
        C1AXP.LJIILIIL(str, str2, transferSendParams);
        dialog.dismiss();
        ((TransferSendPanel) aLambdaS90S2100000_46.l2).LJIILLIIL(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S2100000_46(String str, String str2, TransferSendPanel transferSendPanel, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = transferSendPanel;
    }
}
