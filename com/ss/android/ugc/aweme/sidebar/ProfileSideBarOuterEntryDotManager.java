package com.ss.android.ugc.aweme.sidebar;

import X.AbstractC21633419ej;
import X.C0XOL;
import X.C0XVK;
import X.C512250JwC;
import X.C852410XPg;
import X.C853610XTw;
import X.C853780XUn;
import X.InterfaceC853680XUd;
import X.InterfaceC854850XYq;
import Y.AObserverS250S0100000_20;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes14.dex */
public final class ProfileSideBarOuterEntryDotManager {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final C0XVK LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 708));
    public C853610XTw LJ;
    public final InterfaceC853680XUd LJFF;

    public final boolean LIZIZ() {
        C0XVK c0xvk = this.LIZJ;
        if (c0xvk != null && c0xvk.getDotVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0XTw, X.0XYq] */
    public final void LIZ() {
        MutableLiveData<C852410XPg> mutableLiveDataTM0;
        AbstractC21633419ej abstractC21633419ej;
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if (lifecycleOwner != null && (abstractC21633419ej = (AbstractC21633419ej) this.LIZLLL.getValue()) != null) {
            abstractC21633419ej.ul1(lifecycleOwner, new AObserverS250S0100000_20(this, 39));
        }
        if (!HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
            ?? r2 = new InterfaceC854850XYq() { // from class: X.0XTw
                @Override // X.InterfaceC854850XYq
                public final boolean LJ() {
                    this.LIZ.getClass();
                    return false;
                }

                @Override // X.InterfaceC854850XYq
                public final void LIZJ(C0XTT result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    int i = C853600XTv.LIZ[result.LIZ.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            this.LIZ.getClass();
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    this.LIZ.LIZLLL(result.LIZIZ);
                }
            };
            this.LJ = r2;
            ProfileDotManager.a.LJZL("slideSetting", r2);
            return;
        }
        LifecycleOwner lifecycleOwner2 = this.LIZIZ;
        if (lifecycleOwner2 == null) {
            return;
        }
        LJ();
        InterfaceC853680XUd interfaceC853680XUd = this.LJFF;
        if (interfaceC853680XUd == null || (mutableLiveDataTM0 = interfaceC853680XUd.tM0()) == null) {
            return;
        }
        mutableLiveDataTM0.observe(lifecycleOwner2, new C512250JwC(new ALambdaS904S0100000_20(this, 307)));
    }

    public final void LJ() {
        boolean zNy0;
        int iDI0;
        String strOH0;
        String strKY0;
        String dotContent;
        Integer intOrNull;
        InterfaceC853680XUd interfaceC853680XUd = this.LJFF;
        if (interfaceC853680XUd != null) {
            zNy0 = interfaceC853680XUd.ny0(null);
        } else {
            zNy0 = false;
        }
        InterfaceC853680XUd interfaceC853680XUd2 = this.LJFF;
        if (interfaceC853680XUd2 != null) {
            iDI0 = interfaceC853680XUd2.DI0(null);
        } else {
            iDI0 = 0;
        }
        String str = "";
        if (iDI0 > 0) {
            C0XVK c0xvk = this.LIZJ;
            if (c0xvk == null || (dotContent = c0xvk.getDotContent()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(dotContent)) == null || iDI0 != intOrNull.intValue() || !LIZIZ()) {
                LIZLLL(new C853780XUn("number", iDI0, null, null, null, 60));
                InterfaceC853680XUd interfaceC853680XUd3 = this.LJFF;
                if (interfaceC853680XUd3 != null && (strKY0 = interfaceC853680XUd3.KY0(null)) != null) {
                    str = strKY0;
                }
                LIZJ("badge_number", str);
                return;
            }
            return;
        }
        if (zNy0) {
            C0XVK c0xvk2 = this.LIZJ;
            if (c0xvk2 != null && c0xvk2.getDotMode() == 1 && LIZIZ() && zNy0) {
                return;
            }
            LIZLLL(new C853780XUn("point", 0, null, null, null, 62));
            InterfaceC853680XUd interfaceC853680XUd4 = this.LJFF;
            if (interfaceC853680XUd4 != null && (strOH0 = interfaceC853680XUd4.oH0(null)) != null) {
                str = strOH0;
            }
            LIZJ("badge_dot_default", str);
            return;
        }
        C0XVK c0xvk3 = this.LIZJ;
        if (c0xvk3 == null) {
            return;
        }
        c0xvk3.setDotVisibility(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r6 <= r5.getLong(com.bytedance.memoryx.StringBuilderCache.release(r4), 0)) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C853780XUn r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L3
            return
        L3:
            java.lang.String r1 = r9.LIZ
            java.lang.String r0 = "point"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 0
            if (r0 == 0) goto L6e
            kotlin.Lazy r0 = r8.LIZLLL
            java.lang.Object r0 = r0.getValue()
            X.19ej r0 = (X.AbstractC21633419ej) r0
            if (r0 == 0) goto L6c
            java.lang.String r1 = r0.getCurrentPagerName()
        L1c:
            java.lang.String r0 = "page_setting"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L58
            com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy r0 = com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy.INSTANCE
            boolean r0 = r0.isHomeProfileSideBarExpOpen()
            if (r0 != 0) goto L63
            java.lang.Long r0 = r9.LJ
            r1 = 0
            if (r0 == 0) goto L60
            long r6 = r0.longValue()
        L36:
            com.bytedance.keva.Keva r5 = X.C854920XYx.D
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            r4.append(r0)
            java.lang.String r0 = "_key_notice_last_clear_outer_sidebar_dot_time"
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            long r1 = r5.getLong(r0, r1)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L63
        L58:
            X.0XVK r0 = r8.LIZJ
            if (r0 == 0) goto L5f
            r0.setDotVisibility(r3)
        L5f:
            return
        L60:
            r6 = 0
            goto L36
        L63:
            X.0XVK r1 = r8.LIZJ
            if (r1 == 0) goto L5f
            r0 = 1
            r1.E1(r0)
            return
        L6c:
            r1 = 0
            goto L1c
        L6e:
            java.lang.String r0 = "number"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8a
            X.0XVK r2 = r8.LIZJ
            if (r2 == 0) goto L5f
            int r1 = r9.LIZIZ
            r0 = 99
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r1, r0)
            com.bytedance.dux.badge.DuxBadgeView r0 = r2.e
            if (r0 == 0) goto L5f
            r0.LJJIFFI(r1)
            return
        L8a:
            X.0XVK r0 = r8.LIZJ
            if (r0 == 0) goto L5f
            r0.setDotVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.ProfileSideBarOuterEntryDotManager.LIZLLL(X.0XUn):void");
    }

    public static void LIZJ(String str, String str2) {
        String strRQ;
        C0XOL c0xol = C0XOL.LIZIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
            strRQ = "";
        }
        c0xol.LJIILIIL("homepage_profile", strRQ, str, str2, HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId());
    }

    public ProfileSideBarOuterEntryDotManager(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, C0XVK c0xvk) {
        this.LIZ = fragmentActivity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = c0xvk;
        this.LJFF = HomeSideBarServiceProxy.INSTANCE.getSideBarOuterDotDataManager(fragmentActivity);
    }
}
