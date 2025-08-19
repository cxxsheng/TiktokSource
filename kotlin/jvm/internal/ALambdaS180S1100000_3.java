package kotlin.jvm.internal;

import X.C1947207dD;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS180S1100000_3 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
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
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS180S1100000_3 aLambdaS180S1100000_3) {
        ALambdaS887S0100000_3.invoke$realSwitch$0(aLambdaS180S1100000_3.s0, (DataCenter) aLambdaS180S1100000_3.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS180S1100000_3 aLambdaS180S1100000_3) {
        ((C1947207dD) aLambdaS180S1100000_3.l1).LLLLJI(aLambdaS180S1100000_3.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS180S1100000_3 aLambdaS180S1100000_3) {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null) {
            iHostLiveByteCastLJIIIIZZ.sendToast((ILiveCastSourceUIDevice) aLambdaS180S1100000_3.l1, aLambdaS180S1100000_3.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS180S1100000_3 aLambdaS180S1100000_3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImgLoad result: ");
        sb.append(((SkinLoadResultType) aLambdaS180S1100000_3.l1).name());
        sb.append(", ");
        sb.append(aLambdaS180S1100000_3.s0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1100000_3(SkinLoadResultType skinLoadResultType, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = skinLoadResultType;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1100000_3(C1947207dD c1947207dD, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1947207dD;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1100000_3(ILiveCastSourceUIDevice iLiveCastSourceUIDevice, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = iLiveCastSourceUIDevice;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1100000_3(String str, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = dataCenter;
    }
}
