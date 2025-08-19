package com.ss.android.ugc.aweme.sidebar.component;

import X.C0XJ6;
import X.C829490WZc;
import X.C849860XFl;
import X.InterfaceC828980WXd;
import X.RunnableC829220WYb;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SettingCellComponent extends DefaultDiffViewCellComponent {
    public Function1<? super Boolean, Unit> u;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        Function1<? super Boolean, Unit> function1 = this.u;
        if (function1 != null) {
            C0XJ6 c0xj6 = C0XJ6.LIZ;
            ((ArrayList) C0XJ6.LJ).remove(function1);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        C0XJ6 c0xj6 = C0XJ6.LIZ;
        C0XJ6.LJI(LJJJJZ());
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        C0XJ6 c0xj6 = C0XJ6.LIZ;
        C0XJ6.LJII(LJJJJZ());
    }

    public final String LJJJJZ() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            return "";
        }
        return strCurrentShowTab;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.DefaultDiffViewCellComponent, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        if (this.u == null) {
            this.u = new ALambdaS904S0100000_20(this, 313);
        }
        Function1<? super Boolean, Unit> function1 = this.u;
        if (function1 != null) {
            C0XJ6 c0xj6 = C0XJ6.LIZ;
            ((ArrayList) C0XJ6.LJ).add(function1);
            ThreadUtils.runOnUiThread(new RunnableC829220WYb(function1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    @Override // com.ss.android.ugc.aweme.sidebar.component.DefaultDiffViewCellComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJJJJL() {
        /*
            r4 = this;
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r3 = r4.LJJJJZ()
            int r1 = r3.hashCode()
            r0 = -376425896(0xffffffffe9903258, float:-2.1790382E25)
            if (r1 == r0) goto L6e
            r0 = 910467728(0x3644a290, float:2.93009E-6)
            if (r1 == r0) goto L63
            r0 = 1491203484(0x58e1f59c, float:1.98756E15)
            if (r1 != r0) goto L79
            java.lang.String r0 = "homepage_notification"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L79
            java.lang.String r1 = "navigation_notification"
        L24:
            java.lang.String r0 = "previous_page"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r2[r0] = r1
            X.0Wa9 r0 = r4.LJJIII()
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.getEnterMethod()
            if (r1 != 0) goto L3b
        L39:
            java.lang.String r1 = "click"
        L3b:
            java.lang.String r0 = "enter_sidebar_method"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 1
            r2[r0] = r1
            X.0Wa9 r0 = r4.LJJIII()
            if (r0 == 0) goto L60
            long r0 = r0.LJJJJIZL()
        L4e:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "enter_sidebar_time"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r2)
            return r0
        L60:
            r0 = -1
            goto L4e
        L63:
            java.lang.String r0 = "homepage_home"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L79
            java.lang.String r1 = "navigation_home"
            goto L24
        L6e:
            java.lang.String r0 = "homepage_profile"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L79
            java.lang.String r1 = "navigation_personal"
            goto L24
        L79:
            java.lang.String r1 = ""
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.SettingCellComponent.LJJJJL():java.util.Map");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingCellComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.DefaultDiffViewCellComponent
    public final void LJJJJLI(InterfaceC828980WXd<C829490WZc> interfaceC828980WXd, C829490WZc c829490WZc) {
        super.LJJJJLI(interfaceC828980WXd, c829490WZc);
        C0XJ6 c0xj6 = C0XJ6.LIZ;
        C0XJ6.LJ(LJJJJZ());
    }
}
