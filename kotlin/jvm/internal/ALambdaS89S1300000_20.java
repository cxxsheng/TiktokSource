package kotlin.jvm.internal;

import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS89S1300000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S1300000_20 aLambdaS89S1300000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestSingleUpdate((LocationManager) aLambdaS89S1300000_20.l3, aLambdaS89S1300000_20.s0, (LocationListener) aLambdaS89S1300000_20.l1, (Looper) aLambdaS89S1300000_20.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS89S1300000_20 r7) {
        /*
            java.lang.Object r0 = r7.l3
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r0
            java.util.List r1 = r0.LJJJLZIJ()
            java.lang.Object r0 = r7.l2
            java.util.List r0 = (java.util.List) r0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r5 = "CombineCellComponent"
            if (r0 == 0) goto Ld4
            java.lang.Object r1 = r7.l3
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r1 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r1
            boolean r0 = r1.T
            if (r0 == 0) goto Ld4
            X.0XFX r2 = r1.u
            X.0WPw r1 = new X.0WPw
            java.lang.Object r0 = r7.l1
            java.util.List r0 = (java.util.List) r0
            r6 = 0
            r1.<init>(r0, r6)
            java.util.Set r0 = r2.LJFF(r1)
            if (r0 == 0) goto L9b
            java.lang.String r2 = r7.s0
            java.util.Iterator r1 = r0.iterator()
        L34:
            boolean r0 = r1.hasNext()
            r4 = 0
            if (r0 == 0) goto Ld1
            java.lang.Object r3 = r1.next()
            r0 = r3
            com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent) r0
            X.0XFl r0 = r0.a
            java.lang.String r0 = r0.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L34
        L4c:
            com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent r3 = (com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent) r3
            if (r3 == 0) goto L9b
            java.lang.Object r2 = r7.l3
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r2 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r2
            java.lang.Object r1 = r7.l1
            java.util.List r1 = (java.util.List) r1
            boolean r0 = r2.f12676J
            if (r0 == 0) goto L64
            X.0WPw r0 = new X.0WPw
            r0.<init>(r1, r6)
            r2.LJJJJL(r0)
        L64:
            android.view.View r3 = com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent.LJJ(r3)
            if (r3 == 0) goto Lb1
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto Lb1
            int r0 = r3.getVisibility()
            if (r0 != 0) goto Lb1
            android.view.ViewGroup r0 = r2.K
            if (r0 != 0) goto L8e
            com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy r1 = com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy.INSTANCE
            boolean r0 = r1.isHomeProfileSideBarExpOpen()
            if (r0 == 0) goto L9e
            X.0XPU r0 = r1.getSideBarLogic(r5)
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView r4 = r0.A2()
        L8c:
            r2.K = r4
        L8e:
            android.view.ViewGroup r1 = r2.K
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView r1 = (com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView) r1
            if (r1 == 0) goto L9b
            r1.LJFF(r3)
        L9b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9e:
            X.0XFl r0 = r2.a
            androidx.fragment.app.Fragment r1 = r0.LIZ
            boolean r0 = r1 instanceof X.InterfaceC853080XRv
            if (r0 == 0) goto Lae
            X.0XRv r1 = (X.InterfaceC853080XRv) r1
            if (r1 == 0) goto Lae
            com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView r4 = r1.A2()
        Lae:
            r2.K = r4
            goto L8e
        Lb1:
            X.1BQX r2 = X.C1BQX.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "scrollToBizView, but view not ready. visibility = "
            r1.append(r0)
            if (r3 == 0) goto Lc6
            int r0 = r3.getVisibility()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        Lc6:
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LJIIIIZZ(r5, r0)
            goto L9b
        Ld1:
            r3 = r4
            goto L4c
        Ld4:
            X.1BQX r1 = X.C1BQX.LIZIZ
            java.lang.String r0 = "scrollToBizView, but tab change or sidebar close"
            r1.LJIIIIZZ(r5, r0)
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS89S1300000_20.invoke$1(kotlin.jvm.internal.ALambdaS89S1300000_20):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S1300000_20(CombineCellComponent combineCellComponent, CombineCellComponent combineCellComponent2, List<String> list, List<String> list2, String str) {
        super(0);
        this.$t = str;
        this.l3 = combineCellComponent;
        this.l2 = combineCellComponent2;
        this.l1 = list;
        this.s0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1300000_20(LocationManager locationManager, String str, LocationListener locationListener, Looper looper, int i) {
        super(0);
        this.$t = i;
        this.l3 = locationManager;
        this.s0 = str;
        this.l1 = locationListener;
        this.l2 = looper;
    }
}
