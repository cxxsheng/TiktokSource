package kotlin.jvm.internal;

import X.C0KV6;
import X.C0KV7;
import X.C693502gU;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class ALambdaS27S1110000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S1110000_12 aLambdaS27S1110000_12) {
        C693502gU.LIZ("IMGuessFacialFragment-showErrorText", new ALambdaS35S1110000_48((IMGuessFacialFragment) aLambdaS27S1110000_12.l1, aLambdaS27S1110000_12.s0, aLambdaS27S1110000_12.z2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S1110000_12 aLambdaS27S1110000_12) {
        if (aLambdaS27S1110000_12.z2) {
            C0KV7 c0kv7 = ((C0KV6) aLambdaS27S1110000_12.l1).LJII.get();
            if (c0kv7 != null) {
                C0KV6 c0kv6 = (C0KV6) aLambdaS27S1110000_12.l1;
                c0kv7.onSuccess(c0kv6.LIZIZ, c0kv6.LJI);
            }
        } else {
            C0KV7 c0kv72 = ((C0KV6) aLambdaS27S1110000_12.l1).LJII.get();
            if (c0kv72 != null) {
                C0KV6 c0kv62 = (C0KV6) aLambdaS27S1110000_12.l1;
                c0kv72.onFail(c0kv62.LIZIZ, c0kv62.LJI);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1110000_12(IMGuessFacialFragment iMGuessFacialFragment, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMGuessFacialFragment;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1110000_12(boolean z, C0KV6 c0kv6, String str, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = c0kv6;
        this.s0 = str;
    }
}
