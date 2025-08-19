package com.ss.android.ugc.aweme.globalgray;

import X.C20281714Hk;
import X.C2208601BPj;
import X.InterfaceC1314980kDN;
import X.InterfaceC21678519m0;
import X.InterfaceC997803oT;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes36.dex */
public final class GlobalGrayDependImpl implements GlobalGrayDepend {
    public static volatile GlobalGrayDependImpl LIZIZ;
    public final Map<ConfigMode, InterfaceC21678519m0> LIZ = new LinkedHashMap();

    public static GlobalGrayDependImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (GlobalGrayDependImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GlobalGrayDependImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final Context getApplicationContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean LJIIJ() {
        return ComplianceServiceProvider.businessService().isGuestMode();
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final String getCurrentTabId() {
        String strRQ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
            return "";
        }
        return strRQ;
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean isTeenMode() {
        return ComplianceServiceProvider.teenModeService().isTeenModeON();
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean LIZ() {
        return ((ITeenHomepageService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class))).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final long LIZLLL() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            return System.currentTimeMillis();
        }
        return serverTime * 1000;
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean LJ() {
        return ((ITeenHomepageService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class))).LJ();
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean LJI() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        return Intrinsics.areEqual(strCurrentShowTab, "homepage_home");
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean LJIIIZ() {
        String strCurrentSelectTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        } else {
            strCurrentSelectTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot") && !Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot_container")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean LJFF(Activity activity) {
        return activity instanceof InterfaceC1314980kDN;
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean LJII(Activity activity) {
        return activity instanceof InterfaceC997803oT;
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final boolean isMainActivity(Activity activity) {
        return activity instanceof IMainActivity;
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final InterfaceC21678519m0 LIZIZ(ConfigMode configMode) {
        Intrinsics.checkNotNullParameter(configMode, "configMode");
        InterfaceC21678519m0 interfaceC21678519m0 = (InterfaceC21678519m0) ((LinkedHashMap) this.LIZ).get(configMode);
        if (interfaceC21678519m0 == null) {
            InterfaceC21678519m0 interfaceC21678519m0LIZIZ = C20281714Hk.LIZIZ.LIZIZ(configMode);
            this.LIZ.put(configMode, interfaceC21678519m0LIZIZ);
            return interfaceC21678519m0LIZIZ;
        }
        return interfaceC21678519m0;
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final void LJIIIIZZ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_gray_mode_change", (Map<String, String>) params, "com.ss.android.ugc.aweme.globalgray.GlobalGrayDependImpl", "com.ss.android.ugc.aweme.globalgray.GlobalGrayDependImpl", "monitor", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
        C2208601BPj.LIZIZ.LIZLLL("Gray", "monitor: homepage_gray_mode_change " + params);
    }

    @Override // com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend
    public final void log(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            C2208601BPj.LIZIZ.LIZIZ("Gray", msg, th);
        } else {
            C2208601BPj.LIZIZ.LIZLLL("Gray", msg);
        }
    }
}
