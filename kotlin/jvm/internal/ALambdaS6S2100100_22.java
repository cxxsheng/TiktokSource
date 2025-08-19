package kotlin.jvm.internal;

import X.C1408020mdR;
import X.C1621630sBy;
import X.C941030aUE;
import X.C944220aZN;
import X.InterfaceC944200aZL;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS6S2100100_22 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2100100_22 aLambdaS6S2100100_22, Object obj) {
        if (((C944220aZN) ((C941030aUE) obj).data).LIZ() == 0) {
            if (aLambdaS6S2100100_22.j3 == 1) {
                ToastUtil.systemToast(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f11a7e4));
                C1408020mdR.LIZLLL("on", aLambdaS6S2100100_22.s1, aLambdaS6S2100100_22.s0);
            } else {
                C1408020mdR.LIZLLL("off", aLambdaS6S2100100_22.s1, aLambdaS6S2100100_22.s0);
            }
            InterfaceC944200aZL interfaceC944200aZL = (InterfaceC944200aZL) aLambdaS6S2100100_22.l2;
            if (interfaceC944200aZL != null) {
                interfaceC944200aZL.onSuccess(aLambdaS6S2100100_22.s1, aLambdaS6S2100100_22.j3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS6S2100100_22 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS6S2100100_22.invoke$1(kotlin.jvm.internal.ALambdaS6S2100100_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2100100_22(long j, String str, String str2, InterfaceC944200aZL interfaceC944200aZL, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = interfaceC944200aZL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2100100_22(LivePreviewCheckAliveWidget livePreviewCheckAliveWidget, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = livePreviewCheckAliveWidget;
        this.s1 = str;
        this.j3 = j;
        this.s0 = str2;
    }
}
