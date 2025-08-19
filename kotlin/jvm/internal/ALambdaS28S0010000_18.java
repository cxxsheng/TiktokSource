package kotlin.jvm.internal;

import X.C0U2P;
import X.C0U3P;
import X.C0UC9;
import X.C0UCJ;
import X.C1373530ljo;
import X.C1381050lvw;
import X.C693630R2o;
import X.C761630TnS;
import X.C762140ToH;
import X.C763850Tr2;
import X.C763990TrG;
import X.C771820U9h;
import android.graphics.drawable.Drawable;
import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.HideMusicBeatFrom;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS28S0010000_18 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0010000_18(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C0U3P setState = (C0U3P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U3P.LIZ(setState, false, null, null, null, new UIEvent(Boolean.valueOf(aLambdaS28S0010000_18.z0)), 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C763990TrG setState = (C763990TrG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763990TrG.LIZ(setState, null, null, null, null, new UIEvent(Boolean.valueOf(aLambdaS28S0010000_18.z0)), 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C0UCJ setState = (C0UCJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UCJ.LIZ(setState, false, false, null, false, false, new UIEvent(Boolean.valueOf(aLambdaS28S0010000_18.z0)), 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C0UC9 it = (C0UC9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS28S0010000_18.z0) {
            it.BR();
        } else {
            it.Tm(HideMusicBeatFrom.MusicLoadFailed);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, aLambdaS28S0010000_18.z0, false, false, 0, false, false, null, 0.0f, false, null, null, 524283);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, aLambdaS28S0010000_18.z0, false, 0, false, false, null, 0.0f, false, null, null, 524279);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C763990TrG setState = (C763990TrG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763990TrG.LIZ(setState, null, null, null, null, new UIEvent(Boolean.valueOf(aLambdaS28S0010000_18.z0)), 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C763850Tr2 setState = (C763850Tr2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763850Tr2.LIZ(setState, aLambdaS28S0010000_18.z0, null, 125);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C761630TnS setState = (C761630TnS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS28S0010000_18.z0;
        String name = setState.LIZ;
        Drawable drawable = setState.LIZJ;
        int i = setState.LIZLLL;
        setState.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new C761630TnS(i, drawable, name, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C0U2P setState = (C0U2P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U2P.LIZ(setState, false, false, false, aLambdaS28S0010000_18.z0, false, 959);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C0U2P setState = (C0U2P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U2P.LIZ(setState, false, aLambdaS28S0010000_18.z0, false, false, false, 1015);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C762140ToH setState = (C762140ToH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C762140ToH.LIZ(setState, false, false, aLambdaS28S0010000_18.z0, null, null, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C0UCJ setState = (C0UCJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UCJ.LIZ(setState, false, false, null, false, aLambdaS28S0010000_18.z0, null, 47);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C0UCJ setState = (C0UCJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UCJ.LIZ(setState, false, aLambdaS28S0010000_18.z0, null, false, false, null, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, new UIEvent(Boolean.valueOf(!aLambdaS28S0010000_18.z0)), null, null, false, false, 0, 0, null, false, 0, 0, 2096639);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Boolean.valueOf(!aLambdaS28S0010000_18.z0)), null, null, 28671);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS28S0010000_18 aLambdaS28S0010000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, false, 0, false, false, new UIEvent(Boolean.valueOf(aLambdaS28S0010000_18.z0)), 0.0f, false, null, null, 507903);
    }
}
