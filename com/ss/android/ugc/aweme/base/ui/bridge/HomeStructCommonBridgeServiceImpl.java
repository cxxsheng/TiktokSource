package com.ss.android.ugc.aweme.base.ui.bridge;

import X.AbstractC21647719h2;
import X.AbstractC837770Wmy;
import X.C0XP8;
import X.C19841812dR;
import X.C1BKR;
import X.C1BNM;
import X.C1BQJ;
import X.C1BQP;
import X.C1BQU;
import X.C1BQW;
import X.C1BS8;
import X.C1BSL;
import X.C1BT3;
import X.C1BTA;
import X.C1BTI;
import X.C1BTK;
import X.C1BUK;
import X.C1BUN;
import X.C1BUQ;
import X.C1BUR;
import X.C1BUX;
import X.C1BXO;
import X.C1FFD;
import X.C1FJ2;
import X.C1FJ4;
import X.C1FK6;
import X.C20199513u2;
import X.C2207911BMs;
import X.C2207971BMy;
import X.C2208361BOl;
import X.C2208721BPv;
import X.C2209221BRt;
import X.C2307651FEi;
import X.C2309041FJr;
import X.C2401111IsM;
import X.C565630M0g;
import X.C788130Up6;
import X.C997103oM;
import X.InterfaceC1005260c9p;
import X.InterfaceC1240890iHs;
import X.InterfaceC1339830krS;
import X.InterfaceC19822612aL;
import X.InterfaceC2207221BKb;
import X.InterfaceC2211051BYu;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.api.tab.BaseHomeTabInnerProxy$handler$2;
import com.ss.android.ugc.aweme.api.tab.ability.HomePageTopTabIndicatorType;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.experiment.DifTabsLeftSlidingAreaExpr;
import com.ss.android.ugc.aweme.feed.logger.internal.HunterLoggerManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.homepage.config.ITabColorThemeManagerProxy;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageTabDotSizeV2ExpProxy;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy;
import com.ss.android.ugc.aweme.homepage.tab.top.DyliteHomeTabCenterSettings;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFScreenInBurnComponent;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.main.TabChangeManagerForTetrisProxy;
import com.ss.android.ugc.aweme.main.screenburn.v5.ScreenInBurnStrategyV5;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeStructCommonBridgeServiceImpl implements IHomeStructCommonBridgeService {
    public static volatile HomeStructCommonBridgeServiceImpl LIZIZ;
    public AbstractC837770Wmy LIZ;

    public static HomeStructCommonBridgeServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (HomeStructCommonBridgeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HomeStructCommonBridgeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String R7() {
        return "homepage_xtab";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String a8() {
        return "ab_repo_cold_boot";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean S7() {
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BT3 C7() {
        return MainPageMobHelperNewProxy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1FK6 U7() {
        return HomePageTabDotSizeV2ExpProxy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean A7() {
        return C1BTA.LIZIZ.A7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BS8 E7() {
        return new C1BS8() { // from class: X.0ftW
            @Override // X.C1BS8
            public final C1112070ew6 LIZIZ(C1112070ew6 c1112070ew6) {
                boolean z;
                Map linkedHashMap;
                if (c1112070ew6 != null && c1112070ew6.LJFF()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    return null;
                }
                if (!DifTabsLeftSlidingAreaExpr.LIZIZ(null)) {
                    return c1112070ew6;
                }
                Map<String, C392201Xp> mapLJ = c1112070ew6.LJ();
                if (mapLJ == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLJ)) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                Map mapLIZ = DifTabsLeftSlidingAreaExpr.LIZ();
                if (mapLIZ != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : mapLIZ.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "enable") && !Intrinsics.areEqual(entry.getKey(), "max_width")) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        if (linkedHashMap.containsKey(entry2.getKey())) {
                            linkedHashMap.put(entry2.getKey(), new C392201Xp(Integer.valueOf((int) ((Number) entry2.getValue()).doubleValue())));
                        }
                    }
                }
                return C1112070ew6.LIZ(c1112070ew6, linkedHashMap);
            }

            @Override // X.C1BS8
            public final int LIZ(String tabId, C1112070ew6 config) {
                int tabPosition;
                int tabCount;
                Map<String, C392201Xp> mapLJ;
                C392201Xp c392201Xp;
                Integer numLIZ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(config, "config");
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    tabPosition = topTabAbility.getTabPosition(tabId);
                    tabCount = topTabAbility.getTabCount();
                } else {
                    tabPosition = 0;
                    tabCount = 0;
                }
                if (tabPosition == tabCount - 1) {
                    return 99999;
                }
                if (!config.LJFF() || (mapLJ = config.LJ()) == null || !mapLJ.containsKey(tabId)) {
                    return 0;
                }
                C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                String strLJ = C2208461BOv.LJ("homepage_home", true);
                if (!Intrinsics.areEqual(tabId, strLJ) && !Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI(tabId), strLJ)) {
                    Map<String, C392201Xp> mapLJ2 = config.LJ();
                    if (mapLJ2 != null && (c392201Xp = mapLJ2.get(tabId)) != null && (numLIZ = c392201Xp.LIZ()) != null && numLIZ.intValue() > 0) {
                        return numLIZ.intValue();
                    }
                    return config.LIZLLL();
                }
                return config.LIZJ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final ITabColorThemeManagerProxy G7() {
        return new ITabColorThemeManagerProxy() { // from class: X.19fN
            @Override // com.ss.android.ugc.aweme.homepage.config.ITabColorThemeManagerProxy
            public final void LIZJ() {
                AFLambdaS321S0000000_23 aFLambdaS321S0000000_23 = AFLambdaS321S0000000_23.get$arr$(576);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    if (!C800620VMb.LIZ()) {
                        aFLambdaS321S0000000_23.invoke();
                        return;
                    } else {
                        C1277010jE8.LIZLLL(aFLambdaS321S0000000_23, new ALambdaS209S1100000_33("change_tabcolor_mode", aFLambdaS321S0000000_23, 20));
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aFLambdaS321S0000000_23.invoke();
            }

            public static ITabColorThemeManagerProxy.ColorMode LJ(Fragment fragment) {
                if (fragment instanceof InterfaceC2210001BUt) {
                    boolean zIsTabMallBottomBarTheme = C1027220cjF.LIZIZ().isTabMallBottomBarTheme();
                    if (!zIsTabMallBottomBarTheme) {
                        return ITabColorThemeManagerProxy.ColorMode.White;
                    }
                    if (zIsTabMallBottomBarTheme) {
                        return ITabColorThemeManagerProxy.ColorMode.Dark;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (fragment instanceof InterfaceC773110UEg) {
                    return ITabColorThemeManagerProxy.ColorMode.Dark;
                }
                return LJFF(fragment);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.ITabColorThemeManagerProxy
            public final boolean LIZ(Fragment fragment) {
                int i = C21637519fO.LIZ[LJ(fragment).ordinal()];
                if (i == 1) {
                    return true;
                }
                if (i != 2) {
                    if (i == 3) {
                        return TiktokSkinHelper.isNightMode();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.ITabColorThemeManagerProxy
            public final boolean LIZIZ(Fragment fragment) {
                int i = C21637519fO.LIZ[LJFF(fragment).ordinal()];
                if (i == 1) {
                    return true;
                }
                if (i != 2) {
                    if (i == 3) {
                        return TiktokSkinHelper.isNightMode();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.ITabColorThemeManagerProxy
            public final boolean LIZLLL(FragmentActivity fragmentActivity) {
                IMFPageAbility.LLZ.getClass();
                int i = C21637519fO.LIZ[LJ(IMFPageAbility.Companion.LIZ(fragmentActivity)).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            if (TiktokSkinHelper.isNightMode()) {
                                return false;
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static ITabColorThemeManagerProxy.ColorMode LJFF(Fragment fragment) {
                if (fragment instanceof InterfaceC2210001BUt) {
                    boolean tabMallTheme = C1027220cjF.LIZIZ().getTabMallTheme();
                    if (tabMallTheme) {
                        return ITabColorThemeManagerProxy.ColorMode.Dark;
                    }
                    if (!tabMallTheme) {
                        return ITabColorThemeManagerProxy.ColorMode.White;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (fragment instanceof InterfaceC994470bsQ) {
                    if (((InterfaceC994470bsQ) fragment).isDarkMode()) {
                        return ITabColorThemeManagerProxy.ColorMode.Dark;
                    }
                    return ITabColorThemeManagerProxy.ColorMode.White;
                }
                if (fragment != 0) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && !topTabAbility.isCurrentDarkMode(false)) {
                        return ITabColorThemeManagerProxy.ColorMode.White;
                    }
                    return ITabColorThemeManagerProxy.ColorMode.Dark;
                }
                return ITabColorThemeManagerProxy.ColorMode.Dark;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1FFD H7() {
        return new C1FFD() { // from class: X.0pAd
            public boolean LIZ;

            @Override // X.C1FFD
            public final void LIZ() {
                this.LIZ = false;
            }

            @Override // X.C1FFD
            public final long getServerTime() {
                boolean zAreEqual = Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inMainThread ");
                sb.append(zAreEqual);
                ALog.d("ActivityTopic", StringBuilderCache.release(sb));
                long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
                int i = 1;
                if (currentTimeStamp <= 0 && !this.LIZ && !zAreEqual) {
                    LuckyDogSettingsManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
                    this.LIZ = true;
                }
                long j = currentTimeStamp / 1000;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inMainThread ");
                sb2.append(j);
                ALog.d("ActivityTopic", StringBuilderCache.release(sb2));
                if (j > 0) {
                    i = 0;
                }
                C2309221FKj.LJ(i);
                return j;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final long LIZIZ() {
        return C997103oM.LIZ.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final Object X7() {
        return new MPFScreenInBurnComponent();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String Y7() {
        return C1BKR.LIZIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean isFoldDevice() {
        return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean z7() {
        return C2401111IsM.LIZIZ.z7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String LIZJ() {
        String strLIZJ = MainPageExperimentServiceImpl.LJ().LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getMainPageSecondTabString(...)");
        return strLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String W7() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.rQ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String getCurUserId() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String getServerDeviceId() {
        String serverDeviceId = AppLog.getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
        return serverDeviceId;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean F7() {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final int Q7() {
        View containerView;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (containerView = topTabAbility.getContainerView()) != null) {
            return containerView.getMeasuredHeight();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean T7() {
        new CallScope();
        return ABManager.getInstance().getBooleanValue(true, "landing_ignore_launch_mode", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean d8() {
        if (((Boolean) DyliteHomeTabCenterSettings.LIZ.getValue()).booleanValue()) {
            if (C2309041FJr.LJIIJJI() || C1FJ4.LIZ.W3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC837770Wmy e8() {
        /*
            r4 = this;
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r0 = "BRAND"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r3 = r1.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnRemoveManufacturerExp.LIZIZ()
            r1 = 0
            if (r0 != 0) goto L34
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getAntiBurnManager: null, brand: "
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = " not in enableBrandList"
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "AntiBurn"
            com.ss.android.agilelogger.ALog.i(r0, r2)
            return r1
        L34:
            X.0Wmy r0 = r4.LIZ
            if (r0 != 0) goto L41
            int r0 = r3.hashCode()
            switch(r0) {
                case -1320380160: goto L86;
                case -934971466: goto L7d;
                case -759499589: goto L6e;
                case 3240200: goto L5f;
                case 3418016: goto L56;
                case 3620012: goto L4d;
                case 108389869: goto L44;
                default: goto L3f;
            }
        L3f:
            r4.LIZ = r1
        L41:
            X.0Wmy r0 = r4.LIZ
            return r0
        L44:
            java.lang.String r0 = "redmi"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L77
            goto L3f
        L4d:
            java.lang.String r0 = "vivo"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L68
            goto L3f
        L56:
            java.lang.String r0 = "oppo"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L8f
            goto L3f
        L5f:
            java.lang.String r0 = "iqoo"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L68
            goto L3f
        L68:
            X.0Wmv r1 = new X.0Wmv
            r1.<init>()
            goto L3f
        L6e:
            java.lang.String r0 = "xiaomi"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L77
            goto L3f
        L77:
            X.0Wmt r1 = new X.0Wmt
            r1.<init>()
            goto L3f
        L7d:
            java.lang.String r0 = "realme"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L8f
            goto L3f
        L86:
            java.lang.String r0 = "oneplus"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L8f
            goto L3f
        L8f:
            X.0Wmu r1 = new X.0Wmu
            r1.<init>()
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.bridge.HomeStructCommonBridgeServiceImpl.e8():X.0Wmy");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean isMainActivity(Activity activity) {
        return activity instanceof IMainActivity;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String B7(boolean z) {
        return C1BUK.LIZIZ.B7(z);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String K7(int i) {
        String strLIZJ = C2208721BPv.LIZJ(i);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getPreviousPage(...)");
        return strLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String LIZ(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        return C1BUK.LIZIZ.LIZ(parentTabId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C2307651FEi LIZLLL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return C1BTA.LIZIZ.LIZLLL(tabId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final Bundle O7(TabRouteConfig tabRouteConfig) {
        Intrinsics.checkNotNullParameter(tabRouteConfig, "tabRouteConfig");
        return C1BQP.LJIIIZ(tabRouteConfig);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BQJ V7(C2209221BRt tetrisPage) {
        Intrinsics.checkNotNullParameter(tetrisPage, "tetrisPage");
        return new TabChangeManagerForTetrisProxy(tetrisPage);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final InterfaceC2207221BKb b8(C2207911BMs rootNode) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        return new C2207971BMy(rootNode);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean L7(String tabId) {
        C20199513u2 c20199513u2Zi0;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null) {
            c20199513u2Zi0 = iMPFPageAbility.zi0(tabId);
        } else {
            c20199513u2Zi0 = null;
        }
        return c20199513u2Zi0 instanceof C1BTI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String M7(Fragment fragment) {
        C1BXO c1bxo;
        String enterFrom;
        if (!(fragment instanceof C1BXO) || (c1bxo = (C1BXO) fragment) == null || (enterFrom = c1bxo.getEnterFrom()) == null) {
            return "homepage_familiar";
        }
        return enterFrom;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String N7(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AbstractC21647719h2.w.getClass();
        return C565630M0g.LIZ(activity).getCurrentPagerName();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C0XP8 P7(String str) {
        final InterfaceC1240890iHs interfaceC1240890iHsLIZ = HunterLoggerManager.LIZIZ().LIZ("ProfileSideBar", str, null);
        return new C0XP8(interfaceC1240890iHsLIZ) { // from class: X.1BUM
            public final InterfaceC1240890iHs LIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC1240890iHsLIZ, "logger");
                this.LIZ = interfaceC1240890iHsLIZ;
            }

            @Override // X.C0XP8
            public final void i(String str2, String str3) {
                this.LIZ.i(str2, str3);
            }

            @Override // X.C0XP8
            public final void e(String str2, String str3, Throwable th) {
                this.LIZ.e(str2, str3, th);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean f8(String tabId) {
        C20199513u2 c20199513u2Zi0;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null) {
            c20199513u2Zi0 = iMPFPageAbility.zi0(tabId);
        } else {
            c20199513u2Zi0 = null;
        }
        return c20199513u2Zi0 instanceof C1BTK;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean y7(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C788130Up6.LIZ.getClass();
        InterfaceC1339830krS interfaceC1339830krS = (InterfaceC1339830krS) C788130Up6.LJI(InterfaceC1339830krS.class, "HomeShotDynamicIconAbility");
        if (interfaceC1339830krS != null && interfaceC1339830krS.y7(C1BUX.LIZIZ.LJII(tabId))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final void Z7(View layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.f6p);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(ScreenInBurnStrategyV5.LIZ());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.comment_layout);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(ScreenInBurnStrategyV5.LIZ());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.d6d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(ScreenInBurnStrategyV5.LIZ());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.w6m);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setAlpha(ScreenInBurnStrategyV5.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BUQ I7(final C1BNM tabContext, final C1BUR bridge) {
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        return new C1BUQ(tabContext, bridge) { // from class: X.1BUS
            public final C1BNM LIZ;
            public final C1BUT LIZIZ;
            public boolean LIZJ;
            public boolean LIZLLL;
            public final ViewOnTouchListenerC835150Wik LJ;

            @Override // X.C1BUQ
            public final void LIZIZ() {
            }

            @Override // X.C1BUQ
            public final void LIZJ() {
            }

            @Override // X.C1BUQ
            public final void LJII() {
            }

            @Override // X.C1BUQ
            public final void LJIIIIZZ() {
            }

            @Override // X.C1BUQ
            public final void LJIIL() {
            }

            @Override // X.C1BUQ
            public final void isDarkMode() {
            }

            @Override // X.C1BUQ
            public final boolean LIZLLL() {
                return this.LIZJ;
            }

            @Override // X.C1BUQ
            public final boolean LJ() {
                return !this.LIZIZ.e();
            }

            @Override // X.C1BUQ
            public final void LJIIIZ() {
                C1BUX c1bux = C1BUX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLeaveAnim：");
                sb.append(this.LIZIZ.tabId());
                c1bux.LIZ(StringBuilderCache.release(sb));
            }

            @Override // X.C1BUQ
            public final Class<?> LJIIJ() {
                HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
                String str = this.LIZ.LJ;
                if (str == null) {
                    str = "";
                }
                return homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.getItemForMainPageFragment(str);
            }

            @Override // X.C1BUQ
            public final void LJIILL() {
                InterfaceC2209031BRa interfaceC2209031BRa;
                ViewParent tab = getTab();
                if ((tab instanceof InterfaceC2209031BRa) && (interfaceC2209031BRa = (InterfaceC2209031BRa) tab) != null) {
                    interfaceC2209031BRa.LJJIJIIJI(this.LIZ, this.LIZIZ.LIZJ());
                }
            }

            @Override // X.C1BUQ
            public final void LJJLIIIJL() {
                C1BUX c1bux = C1BUX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLeave：");
                sb.append(this.LIZIZ.tabId());
                c1bux.LIZ(StringBuilderCache.release(sb));
                this.LIZJ = false;
            }

            @Override // X.C1BUQ
            public final MainTab getTab() {
                View tabView;
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    tabView = bottomTabAbility.getTabView(this.LIZIZ.tabId());
                } else {
                    tabView = null;
                }
                if (!(tabView instanceof MainTab)) {
                    return null;
                }
                return (MainTab) tabView;
            }

            @Override // X.C1BUQ
            public final void onEnter() {
                C1BUX c1bux = C1BUX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEnter：");
                sb.append(this.LIZIZ.tabId());
                c1bux.LIZ(StringBuilderCache.release(sb));
                this.LIZJ = true;
            }

            @Override // X.C1BUQ
            public final void LJIILIIL() {
                C1BUX c1bux = C1BUX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tabId: ");
                sb.append(this.LIZIZ.tabId());
                sb.append(" onTabTouch");
                c1bux.LIZ(StringBuilderCache.release(sb));
                this.LJ.getClass();
            }

            @Override // X.C1BUQ
            public final void LJIILLIIL() {
                C1BUX c1bux = C1BUX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEnterAnim：");
                sb.append(this.LIZIZ.tabId());
                c1bux.LIZ(StringBuilderCache.release(sb));
                C1BUW.LIZIZ.LIZLLL(this.LIZIZ.tabId());
            }

            @Override // X.C1BUQ
            public final void LLLIZZ() {
                C1BUX c1bux = C1BUX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTabCreated：");
                sb.append(this.LIZIZ.tabId());
                c1bux.LIZ(StringBuilderCache.release(sb));
                this.LIZIZ.init();
            }

            @Override // X.C1BUQ
            public final void LJIIJJI() {
                boolean z;
                String strCurrentShowTab;
                C1BUX c1bux = C1BUX.LIZIZ;
                c1bux.LJI(System.currentTimeMillis());
                Context context = this.LIZ.LIZIZ;
                if (context != null) {
                    if (!Intrinsics.areEqual(this.LIZIZ.tabId(), "homepage_publish") && AccountProxyService.userService().isLogin()) {
                        z = true;
                        if (c1bux.LJIIIIZZ()) {
                            C1BUW c1buw = C1BUW.LIZIZ;
                            String strTabId = this.LIZIZ.tabId();
                            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility != null) {
                                strCurrentShowTab = bottomTabAbility.currentShowTab();
                            } else {
                                strCurrentShowTab = null;
                            }
                            c1buw.LIZ(strTabId, "main_bottom_tab_click", strCurrentShowTab);
                        }
                    } else {
                        z = false;
                    }
                    c1bux.LJ(context, c1bux.LJII(this.LIZIZ.tabId()), getTab());
                    if (z && c1bux.LIZJ()) {
                        C1BUW.LIZIZ.LIZJ(this.LIZIZ.tabId());
                    }
                }
            }

            @Override // X.C1BUQ
            public final void LJIILJJIL(C2210251BVs tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // X.C1BUQ
            public final void LJI(Bundle bundle) {
                this.LIZLLL = false;
                this.LIZIZ.LIZIZ(bundle);
            }

            @Override // X.C1BUQ
            public final Aweme T(FragmentActivity fragmentActivity) {
                C21626919dg c21626919dgLIZ;
                if (fragmentActivity != null && (c21626919dgLIZ = C0M4G.LIZ(fragmentActivity)) != null) {
                    return c21626919dgLIZ.i;
                }
                return null;
            }

            @Override // X.C1BUQ
            public final void LJFF(Bundle bundle) {
                if (this.LIZLLL) {
                    C1BUX c1bux = C1BUX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dispatchTabCreated:");
                    sb.append(this.LIZIZ.tabId());
                    sb.append(" return by hasCreate, params:");
                    sb.append(bundle);
                    sb.append(". this:");
                    sb.append(this);
                    c1bux.logE(StringBuilderCache.release(sb));
                    return;
                }
                this.LIZLLL = true;
                this.LIZIZ.LIZ(bundle);
            }

            @Override // X.C1BUQ
            public final void LJIIZILJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                Activity activity = ViewUtils.getActivity(context);
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) activity);
                abstractC21647719h2LIZ.getClass();
                abstractC21647719h2LIZ.f.setValue("PUBLISH");
            }

            {
                Intrinsics.checkNotNullParameter(tabContext, "tabContext");
                Intrinsics.checkNotNullParameter(bridge, "bridge");
                this.LIZ = tabContext;
                this.LIZIZ = bridge;
                this.LJ = new ViewOnTouchListenerC835150Wik();
            }

            @Override // X.C1BUQ
            public final void LIZ(String toTab, boolean z, boolean z2) {
                C1BUU c1buu;
                Intrinsics.checkNotNullParameter(toTab, "toTab");
                ViewParent tab = getTab();
                if (tab instanceof C1BW5) {
                    ((C1BW5) tab).LJIILJJIL(this.LIZJ, z);
                }
                if ((tab instanceof C1BUU) && (c1buu = (C1BUU) tab) != null) {
                    c1buu.LJJIIZI(z, this.LIZJ);
                    c1buu.LJ(C1BUX.LIZIZ.LIZIZ(Boolean.valueOf(z2), z, this.LIZJ), z, this.LIZJ);
                }
                if (tab instanceof C1BUV) {
                    ((C1BUV) tab).LJJIJL(toTab, z);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BQW J7(final C1BNM tabContext, final C1BQU bridge) {
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        return new C1BQW(tabContext, bridge) { // from class: X.1BQR
            public final C1BNM LIZ;
            public final C1BQS LIZIZ;
            public boolean LIZJ;
            public final Lazy LIZLLL;

            @Override // X.C1BQW
            public final void LIZ() {
            }

            @Override // X.C1BQW
            public final void LIZIZ() {
            }

            @Override // X.C1BQW
            public final void LJII() {
            }

            @Override // X.C1BQW
            public final void LJIIIZ() {
            }

            @Override // X.C1BQW
            public final void LJIIJ() {
            }

            @Override // X.C1BQW
            public final void LJIILJJIL() {
            }

            @Override // X.C1BQW
            public final void LJIILL() {
            }

            @Override // X.C1BQW
            public final void LJIILLIIL() {
            }

            @Override // X.C1BQW
            public final void LJIIZILJ() {
            }

            @Override // X.C1BQW
            public final void LJIJI() {
            }

            @Override // X.C1BQW
            public final void LJIJJLI() {
            }

            @Override // X.C1BQW
            public final void LJIL() {
            }

            @Override // X.C1BQW
            public final void LJJ() {
            }

            @Override // X.C1BQW
            public final HomePageTopTabIndicatorType LJIJJ() {
                return HomePageTopTabIndicatorType.NORMAL;
            }

            @Override // X.C1BQW
            public final Handler LJIIL() {
                return (Handler) this.LIZLLL.getValue();
            }

            @Override // X.C1BQW
            public final String tabId() {
                String str = this.LIZ.LJ;
                if (str == null) {
                    return "";
                }
                return str;
            }

            @Override // X.C1BQW
            public final String title() {
                String str = this.LIZ.LJFF;
                if (str == null) {
                    return "";
                }
                return str;
            }

            @Override // X.C1BQW
            public final boolean LJIIIIZZ() {
                MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
                if (mainActivityTabServiceLJI != null) {
                    return mainActivityTabServiceLJI.isUnderMainTab(getCurActivity());
                }
                return false;
            }

            @Override // X.C1BQW
            public final boolean LJIIJJI() {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility == null) {
                    return false;
                }
                String str = this.LIZ.LJ;
                Intrinsics.checkNotNull(str);
                if (topTabAbility.getTabPosition(str) < 0) {
                    return false;
                }
                return true;
            }

            @Override // X.C1BQW
            public final FragmentActivity LJIILIIL() {
                Context baseContext = this.LIZ.LIZIZ;
                while (baseContext instanceof ContextWrapper) {
                    if (baseContext instanceof Activity) {
                        return (FragmentActivity) baseContext;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
                return (FragmentActivity) baseContext;
            }

            @Override // X.C1BQW
            public final Fragment fragment() {
                HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
                C1BNM c1bnm = this.LIZ;
                int i = c1bnm.LIZ;
                String str = c1bnm.LJI;
                if (str == null && (str = c1bnm.LJ) == null) {
                    str = "";
                }
                return homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.getItemForPagerInMainFragment(i, str);
            }

            @Override // X.C1BQW
            public final FragmentActivity getCurActivity() {
                Context context = this.LIZ.LIZIZ;
                if (context instanceof FragmentActivity) {
                    return (FragmentActivity) context;
                }
                AhaUtil.Companion companion = AhaUtil.Companion;
                companion.activity().getClass();
                if (ActivityStack.getMainActivity() instanceof FragmentActivity) {
                    companion.activity().getClass();
                    return (FragmentActivity) ActivityStack.getMainActivity();
                }
                return LJIILIIL();
            }

            @Override // X.C1BQW
            public final void LJFF(Bundle bundle) {
                if (this.LIZJ) {
                    return;
                }
                this.LIZJ = true;
                this.LIZIZ.LIZ(bundle);
            }

            @Override // X.C1BQW
            public final void LJI(Bundle bundle) {
                this.LIZJ = false;
                this.LIZIZ.LIZIZ(bundle);
            }

            @Override // X.C1BQW
            public final boolean LJIJ(boolean z) {
                String strCurrentShowTab = null;
                if (z) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        strCurrentShowTab = topTabAbility.currentSelectTab(false);
                    }
                    return Intrinsics.areEqual(strCurrentShowTab, this.LIZ.LJ);
                }
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 != null) {
                    strCurrentShowTab = topTabAbility2.currentShowTab();
                }
                return Intrinsics.areEqual(strCurrentShowTab, this.LIZ.LJ);
            }

            {
                Intrinsics.checkNotNullParameter(tabContext, "tabContext");
                Intrinsics.checkNotNullParameter(bridge, "bridge");
                this.LIZ = tabContext;
                this.LIZIZ = bridge;
                this.LIZLLL = LazyKt__LazyJVMKt.lazy((BaseHomeTabInnerProxy$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.api.tab.BaseHomeTabInnerProxy$handler$2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Handler invoke() {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "BaseHomeTabInnerProxy$handler$2_invoke");
                        return transmitHandler;
                    }
                });
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final InterfaceC2211051BYu c8(Context context, ViewGroup container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        return new C1FJ2(context, container);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final InterfaceC19822612aL LJ(String componentId, CommonForceTrigger trigger) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return C19841812dR.LIZIZ.LJ(componentId, trigger);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean D7(C1BUN config, String str, boolean z, String tag) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(str, "homepage_groupon") && !z && config.LIZIZ() && MsgReachGrouponConfig.LIZIZ()) {
            InterfaceC1005260c9p msgReachFrameworkAbility = EzHomePage.getMsgReachFrameworkAbility();
            if (msgReachFrameworkAbility != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MessageReach framework intercept ");
                sb.append(tag);
                msgReachFrameworkAbility.cf(str, StringBuilderCache.release(sb));
            }
            if (config.LIZ()) {
                EnsureManager.ensureNotReachHere(new Throwable("Intercept hideRedPointOrBadge"));
                return true;
            }
            return true;
        }
        return false;
    }
}
