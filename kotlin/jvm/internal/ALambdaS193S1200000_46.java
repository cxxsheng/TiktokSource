package kotlin.jvm.internal;

import X.C1791600wc7;
import X.C1AXP;
import X.C2210231BVq;
import X.C972920bJf;
import X.InterfaceC1790950wb4;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferOpenPanel;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public class ALambdaS193S1200000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS193S1200000_46 aLambdaS193S1200000_46, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        Function0 function0 = (Function0) aLambdaS193S1200000_46.l1;
        if (function0 != null) {
            function0.invoke();
        }
        String msg = aLambdaS193S1200000_46.s0;
        TransferReceiveParams params = ((TransferOpenPanel) aLambdaS193S1200000_46.l2).LJIIL().a;
        Intrinsics.checkNotNull(params);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = C1AXP.LIZJ(params.getTeaSource(), params.isGroupChat());
        C1AXP.LIZIZ(params.getConversationId(), eventMapBuilderLIZJ);
        eventMapBuilderLIZJ.appendParam("msg", msg);
        eventMapBuilderLIZJ.appendParam("button_name", "我知道了");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_detail_pop_click", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferReceiveRiskPopClick", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferReceiveParams;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS193S1200000_46 aLambdaS193S1200000_46, Object obj, Object obj2) {
        boolean z;
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) obj2;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        if (verifyResult.LJ()) {
            MPFBottomTabComponent mPFBottomTabComponent = (MPFBottomTabComponent) aLambdaS193S1200000_46.l2;
            String str = aLambdaS193S1200000_46.s0;
            mPFBottomTabComponent.getClass();
            int i = 0;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            int i2 = 3;
            if (z || StringsKt__StringsKt.isBlank(str) || verifyResult.LIZ()) {
                if (!verifyResult.LIZ()) {
                    i = 5;
                    i2 = i;
                }
                C2210231BVq.LIZIZ((Function1) aLambdaS193S1200000_46.l1, i2, interfaceC1790950wb4, null, 4);
            } else {
                i2 = i;
                C2210231BVq.LIZIZ((Function1) aLambdaS193S1200000_46.l1, i2, interfaceC1790950wb4, null, 4);
            }
        } else {
            C2210231BVq.LIZ((Function1) aLambdaS193S1200000_46.l1, C2210231BVq.LIZJ(verifyResult, interfaceC1790950wb4), interfaceC1790950wb4, null, null, null, 28);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS193S1200000_46(MPFBottomTabComponent mPFBottomTabComponent, MPFBottomTabComponent mPFBottomTabComponent2, String str, Function1<? super C972920bJf, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = mPFBottomTabComponent;
        this.s0 = mPFBottomTabComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS193S1200000_46(Function0 function0, Function0<Unit> function02, String str, TransferOpenPanel transferOpenPanel) {
        super(2);
        this.$t = transferOpenPanel;
        this.l1 = function0;
        this.s0 = function02;
        this.l2 = str;
    }
}
