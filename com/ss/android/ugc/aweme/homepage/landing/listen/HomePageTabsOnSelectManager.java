package com.ss.android.ugc.aweme.homepage.landing.listen;

import X.AbstractC21647719h2;
import X.C0M1D;
import X.C1BQH;
import X.C1BSE;
import X.C1BTA;
import X.C1BTK;
import X.C20199513u2;
import X.C2208691BPs;
import X.C2209211BRs;
import X.C2209321BSd;
import X.C2209331BSe;
import X.C565630M0g;
import X.InterfaceC2209351BSg;
import X.InterfaceC2209471BSs;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectManager;
import com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import dmt.viewpager.DmtViewPager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomePageTabsOnSelectManager {
    public final FragmentActivity LIZ;
    public String LIZIZ;
    public C20199513u2 LIZJ;
    public String LIZLLL;
    public final C1BQH LJ;
    public final AbstractC21647719h2 LJFF;
    public InterfaceC2209351BSg LJI;
    public final AObjectS182S0100000_46 LJII;
    public final C2209321BSd LJIIIIZZ;
    public final AObjectS182S0100000_46 LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;

    public final void LIZ() {
        if (Intrinsics.areEqual(this.LIZIZ, HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId())) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BSf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtViewPager dmtViewPager = (DmtViewPager) this.a.LJIIJ.getValue();
                    if (dmtViewPager != null) {
                        dmtViewPager.LJJIJLIJ((C2209331BSe) this.a.LJIIJJI.getValue());
                    }
                }
            });
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJI = null;
        C2209211BRs.LIZ(this.LIZ).c.LJ(this.LIZLLL, this.LJIIIZ);
        this.LIZLLL = null;
        this.LJFF.Fl1(this.LJII);
        this.LJ.Wh(this.LJIIIIZZ);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1BSd] */
    public HomePageTabsOnSelectManager(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LJ = C0M1D.LIZ(activity);
        AbstractC21647719h2.w.getClass();
        this.LJFF = C565630M0g.LIZ(activity);
        this.LJII = new AObjectS182S0100000_46(this, 138);
        this.LJIIIIZZ = new InterfaceC2209471BSs() { // from class: X.1BSd
            public final void LIZ(String tabTag, String str, boolean z, boolean z2) {
                HomePageTabsOnSelectManager homePageTabsOnSelectManager;
                InterfaceC2209351BSg interfaceC2209351BSg;
                Integer numValueOf;
                Intrinsics.checkNotNull(tabTag);
                Map<String, C20191813sn> map = C2208701BPt.LIZ;
                Intrinsics.checkNotNullParameter(tabTag, "tabTag");
                String strLJJI = C1BTA.LIZIZ.LJJI(tabTag);
                String str2 = this.a.LIZIZ;
                if (str2 != null && str2.length() != 0) {
                    if (Intrinsics.areEqual(this.a.LIZIZ, strLJJI)) {
                        InterfaceC2209351BSg interfaceC2209351BSg2 = this.a.LJI;
                        if (interfaceC2209351BSg2 != null) {
                            interfaceC2209351BSg2.LIZ(strLJJI);
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(strLJJI, "homepage_home")) {
                        return;
                    }
                    IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                    String strLIZJ = null;
                    if (iMFPageAbility != null && (numValueOf = Integer.valueOf(iMFPageAbility.XP0())) != null) {
                        strLIZJ = C2208701BPt.LIZJ(numValueOf.intValue());
                    }
                    HomePageTabsOnSelectManager homePageTabsOnSelectManager2 = this.a;
                    if (!(homePageTabsOnSelectManager2.LIZJ instanceof C1BTK) || !Intrinsics.areEqual(strLIZJ, homePageTabsOnSelectManager2.LIZIZ) || (interfaceC2209351BSg = (homePageTabsOnSelectManager = this.a).LJI) == null) {
                        return;
                    }
                    interfaceC2209351BSg.LIZ(homePageTabsOnSelectManager.LIZIZ);
                    return;
                }
                InterfaceC2209351BSg interfaceC2209351BSg3 = this.a.LJI;
                if (interfaceC2209351BSg3 == null) {
                    return;
                }
                interfaceC2209351BSg3.LIZ(strLJJI);
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                LIZ(str, str2, z, z2);
            }
        };
        this.LJIIIZ = new AObjectS182S0100000_46(this, 137);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 382));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 760));
    }

    public final void LIZIZ(String str, C20199513u2 c20199513u2, InterfaceC2209351BSg listener) {
        DmtViewPager dmtViewPager;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = str;
        this.LIZJ = c20199513u2;
        this.LJI = listener;
        if (str != null && c20199513u2 != null) {
            String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI(str);
            if ((c20199513u2 instanceof C1BTK) && strLJIJJLI.length() > 0 && !Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
                C2208691BPs.LIZ.getClass();
                this.LIZLLL = C2208691BPs.LJ(strLJIJJLI);
                ObserveManager observeManager = C2209211BRs.LIZ(this.LIZ).c;
                String str2 = this.LIZLLL;
                Intrinsics.checkNotNull(str2);
                observeManager.LIZLLL(this.LIZ, this.LJIIIZ, str2, false);
            }
        }
        this.LJFF.Dl1(this.LIZ, this.LJII);
        if (Intrinsics.areEqual(this.LIZIZ, HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId()) && (dmtViewPager = (DmtViewPager) this.LJIIJ.getValue()) != null) {
            dmtViewPager.LIZJ((C2209331BSe) this.LJIIJJI.getValue());
        }
        this.LJ.x7(this.LJIIIIZZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startListenTargetTab, mTargetTabId:");
        sb.append(this.LIZIZ);
        C1BSE.LIZ("HomePageTabsOnSelectManager", StringBuilderCache.release(sb));
    }
}
