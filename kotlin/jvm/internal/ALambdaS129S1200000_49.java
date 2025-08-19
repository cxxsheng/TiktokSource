package kotlin.jvm.internal;

import X.C1EQQ;
import X.C1EQW;
import X.C20306614Qz;
import com.bytedance.android.blender.base.core.basic.ECBlender;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes46.dex */
public class ALambdaS129S1200000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS129S1200000_49 aLambdaS129S1200000_49, Object obj) throws JSONException {
        ((C1EQQ) aLambdaS129S1200000_49.l2).LJJJJZI((C1EQW) obj, true);
        ((Function0) aLambdaS129S1200000_49.l1).invoke();
        C1EQQ c1eqq = (C1EQQ) aLambdaS129S1200000_49.l2;
        String[] strArr = {"room_id", String.valueOf(((C1EQQ) aLambdaS129S1200000_49.l2).d), "meta_id", String.valueOf(aLambdaS129S1200000_49.s0)};
        c1eqq.getClass();
        C1EQQ.LJJJLZIJ(0, strArr, "ttlive_live_coupon_apply");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS129S1200000_49 r22, java.lang.Object r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS129S1200000_49.invoke$0(kotlin.jvm.internal.ALambdaS129S1200000_49, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S1200000_49(C1EQQ c1eqq, C1EQQ c1eqq2, Function0<Unit> function0, String str) {
        super(1);
        this.$t = str;
        this.l2 = c1eqq;
        this.l1 = c1eqq2;
        this.s0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1200000_49(C20306614Qz c20306614Qz, ECBlender eCBlender, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20306614Qz;
        this.l2 = eCBlender;
        this.s0 = str;
    }
}
