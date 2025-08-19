package kotlin.jvm.internal;

import X.C0F45;
import X.C0FCX;
import X.C0W0L;
import X.C0W15;
import X.C19424210sH;
import X.InterfaceC389360F8h;
import androidx.compose.ui.layout.PlaceableKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ALambdaS113S0101000_8 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS113S0101000_8 aLambdaS113S0101000_8, Object obj) {
        ((C0FCX[]) aLambdaS113S0101000_8.l0)[aLambdaS113S0101000_8.i1 + 1] = (C0FCX) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS113S0101000_8 aLambdaS113S0101000_8, Object obj) {
        C0FCX c0fcx = (C0FCX) aLambdaS113S0101000_8.l0;
        int i = aLambdaS113S0101000_8.i1 / 2;
        ((C0F45) obj).getClass();
        C0F45.LIZJ(c0fcx, i, i, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS113S0101000_8 aLambdaS113S0101000_8, Object obj) {
        C0FCX c0fcx = (C0FCX) aLambdaS113S0101000_8.l0;
        int iLJJJJL = ((-aLambdaS113S0101000_8.i1) / 2) - ((c0fcx.a - c0fcx.LJJJJL()) / 2);
        int i = (-aLambdaS113S0101000_8.i1) / 2;
        C0FCX c0fcx2 = (C0FCX) aLambdaS113S0101000_8.l0;
        int iLJJJJJL = i - ((c0fcx2.b - c0fcx2.LJJJJJL()) / 2);
        Function1<InterfaceC389360F8h, Unit> function1 = PlaceableKt.LIZ;
        ((C0F45) obj).getClass();
        C0F45.LJIIIZ(c0fcx, iLJJJJL, iLJJJJJL, 0.0f, function1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS113S0101000_8 aLambdaS113S0101000_8, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C19424210sH.LIZIZ.LIZ(aLambdaS113S0101000_8.i1);
            PrivacySettingViewModel privacySettingViewModel = ((C0W15) aLambdaS113S0101000_8.l0).b;
            int i = aLambdaS113S0101000_8.i1;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.nl1(i);
        } else {
            DmtToast.makeNeutralToast(((C0W15) aLambdaS113S0101000_8.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS113S0101000_8 aLambdaS113S0101000_8, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PrivacySettingViewModel privacySettingViewModel = ((C0W0L) aLambdaS113S0101000_8.l0).b;
            int i = aLambdaS113S0101000_8.i1;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.f12322m.getValue().setValue(Integer.valueOf(i));
            C0W0L c0w0l = (C0W0L) aLambdaS113S0101000_8.l0;
            int i2 = c0w0l.d;
            int i3 = aLambdaS113S0101000_8.i1;
            if (i2 != i3) {
                c0w0l.LIZIZ(i3);
            }
        } else {
            DmtToast.makeNeutralToast(((C0W0L) aLambdaS113S0101000_8.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS113S0101000_8 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS113S0101000_8.invoke$3(kotlin.jvm.internal.ALambdaS113S0101000_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS113S0101000_8 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS113S0101000_8.invoke$6(kotlin.jvm.internal.ALambdaS113S0101000_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0101000_8(C0FCX c0fcx, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0fcx;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0101000_8(RecentDeleteViewModel recentDeleteViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = recentDeleteViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0101000_8(C0FCX[] c0fcxArr, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0fcxArr;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0101000_8(C0W0L c0w0l, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0w0l;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0101000_8(int i, C0W15 c0w15, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c0w15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0101000_8(int i, Ref.IntRef intRef, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = intRef;
    }
}
