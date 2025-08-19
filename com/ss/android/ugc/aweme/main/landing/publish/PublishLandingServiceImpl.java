package com.ss.android.ugc.aweme.main.landing.publish;

import X.C16EX;
import X.C1BKR;
import X.C1BQP;
import X.C1BSN;
import X.C20293314Lw;
import X.C2209831BUc;
import X.C788130Up6;
import X.InterfaceC1339640kr9;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutNotesLandingStyleAB;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.service.PublishLandingHomeService;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class PublishLandingServiceImpl implements IPublishLandingService {
    public static volatile PublishLandingServiceImpl LIZ;

    public static PublishLandingServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (PublishLandingServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PublishLandingServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.publish.IPublishLandingService
    public final boolean LIZJ() {
        Lazy lazy = PublishProgressMigrateSwitch.LIZ;
        return ((Boolean) PublishProgressMigrateSwitch.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.main.landing.publish.IPublishLandingService
    public final boolean LJ() {
        return ABManager.getInstance().getBooleanValue(true, "studio_publish_landing_simplify", 31744, false);
    }

    public static IPublishLandingService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishLandingService.class, false);
        if (serviceFromMap != null) {
            return (IPublishLandingService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.main.landing.publish.IPublishLandingService
    public final boolean LIZIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "just_insert_familiar_tab_in_story", 31744, true) && ABManager.getInstance().getBooleanValue(true, "studio_publish_landing_simplify", 31744, false)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.publish.IPublishLandingService
    public final boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        Lazy lazy = PublishProgressMigrateAllowTabsSwitch.LIZ;
        String str2 = (String) PublishProgressMigrateAllowTabsSwitch.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str2, "<get-whiteList>(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null);
    }

    public static void LJIIIIZZ(Fragment fragment, C16EX c16ex) {
        if (c16ex != null && c16ex.LJIJJLI) {
            ShareExtServiceImpl.LJJIJL().LJJIFFI();
            LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            PopViewManager.LJIIIIZZ(viewLifecycleOwner, new String[]{"UserMaterialAuthRegistry"}, AFLambdaS344S0000000_46.get$arr$(372));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(X.InterfaceC1339640kr9 r1, boolean r2, X.C16EX r3) {
        /*
            if (r2 == 0) goto L15
            if (r3 == 0) goto L8
            boolean r0 = r3.LJIJJLI
            if (r0 != 0) goto Ld
        L8:
            r1.requestUserMaterialAuthSetting()
        Lb:
            if (r3 == 0) goto L14
        Ld:
            boolean r0 = r3.LJIJJLI
            if (r0 == 0) goto L14
            r0 = 0
            r3.LJIJJLI = r0
        L14:
            return
        L15:
            androidx.fragment.app.Fragment r0 = r1.getFragment()
            LJIIIIZZ(r0, r3)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.landing.publish.PublishLandingServiceImpl.LJIIL(X.0kr9, boolean, X.16EX):void");
    }

    public static void LJFF(FragmentActivity fragmentActivity, TabRouteConfig tabRouteConfig, C16EX c16ex) {
        SchoolService.INSTANCE.LIZLLL().LIZIZ("FAMILIAR");
        C788130Up6.LIZ.getClass();
        C1BSN c1bsn = (C1BSN) C788130Up6.LJFF(C1BSN.class, fragmentActivity);
        if (c1bsn != null) {
            c1bsn.Zx0(c16ex, tabRouteConfig);
        }
        View viewLJII = C2209831BUc.LJII();
        if (viewLJII != null) {
            TimonTransmit.android_view_View_post(viewLJII, new Runnable() { // from class: X.0i3w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C788130Up6.LIZ.getClass();
                    InterfaceC1232240i3v interfaceC1232240i3v = (InterfaceC1232240i3v) C788130Up6.LJI(InterfaceC1232240i3v.class, "PublishStickerViewAbility");
                    if (interfaceC1232240i3v != null) {
                        interfaceC1232240i3v.lu0(false);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0312  */
    @Override // com.ss.android.ugc.aweme.main.landing.publish.IPublishLandingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.InterfaceC1339640kr9 r18, android.content.Intent r19, X.C16EX r20) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.landing.publish.PublishLandingServiceImpl.LIZLLL(X.0kr9, android.content.Intent, X.16EX):void");
    }

    public static boolean LJIIJ(FragmentActivity fragmentActivity, TabRouteConfig tabRouteConfig, InterfaceC1339640kr9 interfaceC1339640kr9, C16EX c16ex) {
        if (c16ex == null) {
            return false;
        }
        PublishLandingHomeService.LIZ.getClass();
        PublishLandingHomeService.Companion.LIZ().LIZIZ();
        return false;
    }

    public static boolean LJIIJJI(TabRouteConfig tabRouteConfig, Intent intent, C16EX c16ex, InterfaceC1339640kr9 interfaceC1339640kr9, FragmentActivity fragmentActivity) {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "publish_bundle");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) {
            LJIIJ(fragmentActivity, tabRouteConfig, interfaceC1339640kr9, c16ex);
            return false;
        }
        bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("shoot_way");
        bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("creation_id");
        bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("publish_private_state", 0);
        bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("publish_is_story", false);
        PublishLandingHomeService.LIZ.getClass();
        PublishLandingHomeService.Companion.LIZ().LIZIZ();
        return false;
    }

    public static boolean LJIIIZ(TabRouteConfig tabRouteConfig, Intent intent, C16EX c16ex, InterfaceC1339640kr9 interfaceC1339640kr9, FragmentActivity fragmentActivity) {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        C1BKR c1bkr = C1BKR.LIZIZ;
        if (!c1bkr.LJIIJJI() || (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "publish_bundle")) == null || !HangoutNotesLandingStyleAB.INSTANCE.getEnable() || !bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("extra_is_note", false) || bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("publish_private_state", 0) > 0 || bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("publish_is_story", false) || AccountProxyService.userService().getCurUser().isSecret()) {
            return false;
        }
        if (c16ex != null) {
            return true;
        }
        C20293314Lw c20293314Lw = new C20293314Lw();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && Intrinsics.areEqual(topTabAbility.currentShowTab(true), "homepage_hangout")) {
            c20293314Lw.LIZ.putBoolean("mob_enter", true);
        }
        c20293314Lw.LIZ.putString("enter_from", interfaceC1339640kr9.getEnterFrom());
        c20293314Lw.LIZ.putString("enter_method", EnterMethod.PUBLISH_LANDING.getMethod());
        Bundle bundle = new Bundle();
        C1BQP.LJI(tabRouteConfig, bundle);
        bundle.putAll(bundle);
        c1bkr.LJJIIJZLJL().LIZ(c20293314Lw, fragmentActivity);
        return true;
    }
}
