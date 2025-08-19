package kotlin.jvm.internal;

import X.C0F5S;
import X.C0F5X;
import X.C371090Ea0;
import X.C387080Ezn;
import X.C387180Ezx;
import X.C393320FNn;
import X.InterfaceC370670EYk;
import X.InterfaceC385180Ewj;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.IndicationKt;
import com.bytedance.kmp.live.bean.UrlModel;
import com.bytedance.kmp.live.room.media.MediaTopAreaViewModel;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes54.dex */
public class ALambdaS27S1210000_8 extends Lambda implements Function3 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public static final MediaTopAreaViewModel invoke$lambda$0$0(Lazy<MediaTopAreaViewModel> lazy) {
        return lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S1210000_8 aLambdaS27S1210000_8, Object obj, Object obj2, Object obj3) {
        C0F5S c0f5s = (C0F5S) obj2;
        ((Number) obj3).intValue();
        c0f5s.LJIILJJIL(-756081143);
        C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
        InterfaceC385180Ewj interfaceC385180Ewj = (InterfaceC385180Ewj) c0f5s.LJIILLIIL(IndicationKt.LIZ);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            objLJII = new C371090Ea0();
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        InterfaceC387190Ezy interfaceC387190EzyLIZ = C387080Ezn.LIZ(c387180Ezx, (InterfaceC370670EYk) objLJII, interfaceC385180Ewj, aLambdaS27S1210000_8.z3, aLambdaS27S1210000_8.s0, (C393320FNn) aLambdaS27S1210000_8.l2, (Function0) aLambdaS27S1210000_8.l1);
        c0f5s.LJJIJIIJI();
        return interfaceC387190EzyLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS27S1210000_8 r39, java.lang.Object r40, java.lang.Object r41, java.lang.Object r42) {
        /*
            Method dump skipped, instructions count: 1350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS27S1210000_8.invoke$1(kotlin.jvm.internal.ALambdaS27S1210000_8, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1210000_8(boolean z, UrlModel urlModel, String str, UrlModel urlModel2, int i) {
        super(3);
        this.$t = i;
        this.z3 = z;
        this.l2 = urlModel;
        this.s0 = str;
        this.l1 = urlModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1210000_8(boolean z, boolean z2, String str, C393320FNn c393320FNn, Function0<Unit> function0) {
        super(3);
        this.$t = function0;
        this.z3 = z;
        this.s0 = z2;
        this.l2 = str;
        this.l1 = c393320FNn;
    }
}
