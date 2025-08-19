package com.bytedance.android.ug.expore;

import X.C1112150ewE;
import X.C1112170ewG;
import X.C1117860f5R;
import X.C1121690fBc;
import X.C1122210fCS;
import X.C1BNM;
import X.C439870H6o;
import X.C442370HGe;
import X.InterfaceC1110430etS;
import X.InterfaceC1122220fCT;
import X.InterfaceC1254380idd;
import X.InterfaceC452190HhW;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.expore.lowmau.LowMauQuestionAwardManager;
import com.bytedance.android.ug.expore.lowmau.ToastMonitorSettings;
import com.bytedance.android.ug.expore.lowmau.ab.LowActiveWidgetAutoInstallConfig;
import com.bytedance.android.ug.expore.lowmau.ab.LowMauWidgetAutoInstallExp;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.ILowMauUserOptService;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.UserQuitReason;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LowMauUserOptServiceImpl implements ILowMauUserOptService {
    public static volatile LowMauUserOptServiceImpl LIZ;

    public static LowMauUserOptServiceImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (LowMauUserOptServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LowMauUserOptServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.example.ug.explore.api.ILowMauUserOptService
    public final boolean LJ() {
        return ((Boolean) ToastMonitorSettings.LIZ.getValue()).booleanValue();
    }

    @Override // com.example.ug.explore.api.ILowMauUserOptService
    public final void LJFF() {
        PushService.createIPushApibyMonsterPlugin(false).registerUserQuitActionChecker(new InterfaceC452190HhW() { // from class: X.0HhY
            @Override // X.InterfaceC452190HhW
            public final C452200HhX LIZ(UserQuitReason userQuitReason) {
                Intrinsics.checkNotNullParameter(userQuitReason, "userQuitReason");
                if (userQuitReason == UserQuitReason.HOME) {
                    return new C452200HhX(true);
                }
                Activity[] activityStack = ActivityStack.getActivityStack();
                if (activityStack == null) {
                    return new C452200HhX(true);
                }
                if (activityStack.length > 1) {
                    return new C452200HhX(false);
                }
                if (activityStack.length == 1) {
                    if (activityStack[0] instanceof IMainActivity) {
                        if (C1121690fBc.LIZIZ) {
                            return new C452200HhX(true);
                        }
                        return new C452200HhX(false);
                    }
                    return null;
                }
                return new C452200HhX(true);
            }
        });
    }

    public static ILowMauUserOptService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILowMauUserOptService.class, false);
        if (serviceFromMap != null) {
            return (ILowMauUserOptService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.example.ug.explore.api.ILowMauUserOptService
    public final void LJI() {
        boolean z;
        final C1112150ewE c1112150ewE = new C1112150ewE();
        LowActiveWidgetAutoInstallConfig lowActiveWidgetAutoInstallConfigLIZ = LowMauWidgetAutoInstallExp.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleBackgroundInstall() called, config = ");
        sb.append(lowActiveWidgetAutoInstallConfigLIZ);
        CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb));
        if (lowActiveWidgetAutoInstallConfigLIZ.getEnable()) {
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", "handleAutoInstall() called, return by guest mode");
                return;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", "handleAutoInstall() called, return by teen mode");
                return;
            }
            IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
            if (iRouteMonitorApiLJJJJLL != null) {
                iRouteMonitorApiLJJJJLL.LJJJJL(new InterfaceC1254380idd() { // from class: X.0ewH
                    @Override // X.InterfaceC1254380idd
                    public final boolean LIZLLL(String str) {
                        return Intrinsics.areEqual(str, "launch_log");
                    }

                    @Override // X.InterfaceC1254380idd
                    public void onEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
                        String strOptString;
                        if (Intrinsics.areEqual(str, "launch_log")) {
                            if (jSONObject2 != null) {
                                strOptString = jSONObject2.optString("gd_label");
                            } else {
                                strOptString = null;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onEvent() called with: tag = ");
                            sb2.append(str);
                            sb2.append(", gdLabel = ");
                            sb2.append(strOptString);
                            CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb2));
                            Keva keva = C1112150ewE.LIZ;
                            String strLIZ = C1112170ewG.LIZ();
                            if (strOptString != null && StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) strLIZ, false, 2, (Object) null)) {
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1112170ewG.LIZIZ());
                                mutableList.add(Long.valueOf(System.currentTimeMillis()));
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("storeWidgetClickTimestamp() called with: clickTimestampList = ");
                                sb3.append(CollectionsKt___CollectionsKt.joinToString$default(mutableList, null, null, null, 0, null, null, 63, null));
                                CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb3));
                                Keva keva2 = C1112150ewE.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("auto_install_widget_click_timestamp_");
                                sb4.append(C1112170ewG.LIZ());
                                keva2.storeString(StringBuilderCache.release(sb4), CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, "", "", 0, null, null, 56, null));
                                if (C1112170ewG.LIZLLL(C1112170ewG.LIZJ(), mutableList)) {
                                    C1112170ewG.LJ();
                                }
                            }
                        }
                    }
                });
            }
            final long jLIZJ = C1112170ewG.LIZJ();
            if (jLIZJ < 0) {
                CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", "tryInstallWidget() called");
                C439870H6o c439870H6o = C439870H6o.LIZ;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                c439870H6o.getClass();
                if (C439870H6o.LIZ(applicationContext) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (C442370HGe.LJIIIZ() && !z) {
                    CrashlyticsWrapper.log(6, "LowMauWidgetAutoInstall", "handleAutoInstall() called, return by miui no permission");
                    return;
                }
                AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(LowMauWidgetAutoInstallExp.LIZ().getWidgetName());
                if (appWidgetKeyLIZIZ == null) {
                    return;
                }
                AppWidgetUtils.LIZ.getClass();
                AppWidgetUtils.LIZIZ().getClass();
                if (InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZIZ)) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryInstallWidget() called, trig install, widget name = ");
                sb2.append(appWidgetKeyLIZIZ.getValue());
                CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb2));
                DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("low_mau_scene", "no_feeling_add_widget", new InterfaceC1110430etS() { // from class: X.0ewD
                    @Override // X.InterfaceC1110430etS
                    public final void LJIILIIL(C1110350etK sceneInfo) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                        String widgetName = LowMauWidgetAutoInstallExp.LIZ().getWidgetName();
                        if (Intrinsics.areEqual(desktopAppStatusChangeInfo.LIZIZ, widgetName) && Intrinsics.areEqual(desktopAppStatusChangeInfo.LIZJ, "install") && Intrinsics.areEqual(desktopAppStatusChangeInfo.LJII, "low_mau_scene")) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("low mau install success, install name is ");
                            sb3.append(desktopAppStatusChangeInfo.LIZIZ);
                            ALog.i("LowMauWidgetAutoInstall", StringBuilderCache.release(sb3));
                            AppWidgetKey appWidgetKeyLIZIZ2 = C1117860f5R.LIZIZ(widgetName);
                            if (appWidgetKeyLIZIZ2 != null) {
                                AppWidgetUtils.LIZ.getClass();
                                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                                Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                                installStatusUtilLIZIZ.getClass();
                                int[] iArrLJ = InstallStatusUtil.LJ(applicationContext2, appWidgetKeyLIZIZ2);
                                if (iArrLJ.length == 1) {
                                    int i = iArrLJ[0];
                                    Keva keva = C1112150ewE.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("auto_install_widget_install_id_");
                                    sb4.append(C1112170ewG.LIZ());
                                    keva.storeInt(StringBuilderCache.release(sb4), i);
                                }
                            }
                            Keva keva2 = C1112150ewE.LIZ;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Keva keva3 = C1112150ewE.LIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("auto_install_widget_install_timestamp_");
                            sb5.append(C1112170ewG.LIZ());
                            keva3.storeLong(StringBuilderCache.release(sb5), jCurrentTimeMillis);
                        }
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LIZIZ(C1110350etK c1110350etK, String str) {
                        C1105450elQ.LJFF(c1110350etK, str);
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                        C1105450elQ.LJ(c1110350etK, c1110230et8);
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                        C1105450elQ.LIZJ(c1110350etK, c1110230et8);
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                        C1105450elQ.LIZ(c1110350etK, c1110250etA);
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                        C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("low mau install click, install name is ");
                        sb3.append(desktopAppGuideClickInfo.LIZIZ);
                        sb3.append(" click target is ");
                        sb3.append(desktopAppGuideClickInfo.LIZJ);
                        ALog.i("LowMauWidgetAutoInstall", StringBuilderCache.release(sb3));
                        Keva keva = C1112150ewE.LIZ;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Keva keva2 = C1112150ewE.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("auto_install_widget_install_timestamp_");
                        sb4.append(C1112170ewG.LIZ());
                        keva2.storeLong(StringBuilderCache.release(sb4), jCurrentTimeMillis);
                    }
                });
                DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Default_");
                String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                if (strTryGetDeviceId == null) {
                    strTryGetDeviceId = "empty";
                }
                sb3.append(strTryGetDeviceId);
                sb3.append('_');
                sb3.append(System.currentTimeMillis());
                DesktopRequestData desktopRequestData = new DesktopRequestData("low_mau_scene", "no_feeling_add_widget", "none_guide", "passAll", "0", StringBuilderCache.release(sb3), null);
                desktopAppManager.getClass();
                DesktopAppManager.LJIIZILJ(false, desktopRequestData);
                AppWidgetUtils.LIZIZ().getClass();
                InstallStatusUtil.LIZ(appWidgetKeyLIZIZ, true);
                return;
            }
            MainThreadExecutor.INSTANCE.LIZ(15000L, new Runnable() { // from class: X.0ewF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objValueOf;
                    C1112150ewE c1112150ewE2 = c1112150ewE;
                    long j = jLIZJ;
                    c1112150ewE2.getClass();
                    Keva keva = C1112150ewE.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("auto_install_widget_invalid_mask_id_");
                    sb4.append(C1112170ewG.LIZ());
                    boolean z2 = keva.getBoolean(StringBuilderCache.release(sb4), false);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("tryMarkValidWidget() called, result = ");
                    sb5.append(z2);
                    CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb5));
                    if (z2) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("tryCheckWidgetInvalid() called with: installTimestamp = ");
                        sb6.append(j);
                        sb6.append(", is valid widget, return");
                        CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb6));
                        return;
                    }
                    if (LowMauWidgetAutoInstallExp.LIZ().getMinExistsClickCount() <= 0) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("tryCheckWidgetInvalid() called with: installTimestamp = ");
                        sb7.append(j);
                        sb7.append(", minExistsClickCount <= 0, return");
                        CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb7));
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long maxIdleExistsDays = LowMauWidgetAutoInstallExp.LIZ().getMaxIdleExistsDays() * 86400000;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("tryCheckWidgetInvalid() called with: installTimestamp = ");
                    sb8.append(j);
                    sb8.append(", nowTimestamp = ");
                    sb8.append(jCurrentTimeMillis);
                    CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb8));
                    if (jCurrentTimeMillis - j <= maxIdleExistsDays) {
                        return;
                    }
                    if (C1112170ewG.LIZLLL(j, C1112170ewG.LIZIZ())) {
                        C1112170ewG.LJ();
                        return;
                    }
                    String widgetName = LowMauWidgetAutoInstallExp.LIZ().getWidgetName();
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("tryUninstallWidgetWhenClickNotPass() called, widget name = ");
                    sb9.append(widgetName);
                    CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb9));
                    AppWidgetKey appWidgetKeyLIZIZ2 = C1117860f5R.LIZIZ(widgetName);
                    if (appWidgetKeyLIZIZ2 == null) {
                        return;
                    }
                    AppWidgetUtils.LIZ.getClass();
                    InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                    Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                    installStatusUtilLIZIZ.getClass();
                    int[] iArrLJ = InstallStatusUtil.LJ(applicationContext2, appWidgetKeyLIZIZ2);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("auto_install_widget_install_id_");
                    sb10.append(C1112170ewG.LIZ());
                    int i = keva.getInt(StringBuilderCache.release(sb10), -1);
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("tryUninstallWidgetWhenClickNotPass() called, widget name = ");
                    sb11.append(widgetName);
                    sb11.append(", appWidgetIds = ");
                    sb11.append(iArrLJ.length);
                    sb11.append(", widgetInstallId = ");
                    sb11.append(i);
                    sb11.append(", appWidgetIds[0] = ");
                    if (iArrLJ.length == 0) {
                        objValueOf = "null";
                    } else {
                        objValueOf = Integer.valueOf(iArrLJ[0]);
                    }
                    sb11.append(objValueOf);
                    CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", StringBuilderCache.release(sb11));
                    if (iArrLJ.length != 1 || iArrLJ[0] != i) {
                        return;
                    }
                    AppWidgetUtils.LIZIZ().getClass();
                    InstallStatusUtil.LIZ(appWidgetKeyLIZIZ2, false);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0150  */
    /* JADX WARN: Type inference failed for: r13v7, types: [T, java.util.HashMap] */
    @Override // com.example.ug.explore.api.ILowMauUserOptService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.LowMauUserOptServiceImpl.LJII():void");
    }

    @Override // com.example.ug.explore.api.ILowMauUserOptService
    public final boolean LIZJ(C1BNM tabContext, String enterType) {
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Keva keva = C1121690fBc.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needScrollNextVideoWhenBackToFeed() called with: enterType = ");
        sb.append(enterType);
        CrashlyticsWrapper.log(4, "UGLowMauUserBackHandler", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(enterType, "back_press") && !Intrinsics.areEqual(enterType, "click_back_key") && !Intrinsics.areEqual(enterType, "switch_top_tab")) {
            return false;
        }
        boolean z = C1121690fBc.LIZJ;
        C1121690fBc.LIZJ = false;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // com.example.ug.explore.api.ILowMauUserOptService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.app.Activity r9, java.lang.Object r10) {
        /*
            r8 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r1 = "mainHelper"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            X.0fBe r0 = X.C1121650fBY.LIZ()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Lc2
            X.12H4 r10 = (X.C12H4) r10
            com.bytedance.keva.Keva r0 = X.C1121690fBc.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            X.0fBe r7 = X.C1121650fBY.LIZ()
            X.0fBh r0 = r7.LIZLLL()
            boolean r0 = X.C1121690fBc.LIZJ(r9, r0)
            if (r0 != 0) goto Lbf
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.0tcu r0 = r0.getMainFragmentAbility()
            r6 = 0
            r5 = 1
            if (r0 == 0) goto Lb3
            boolean r0 = r0.tb1()
            if (r0 == 0) goto Lb3
            boolean r0 = com.bytedance.android.ug.expore.lowmau.BackTaskPriorityFrequencyManager.LIZ()
            if (r0 == 0) goto Lc0
            java.util.List<X.0fBZ> r0 = X.C1121640fBX.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L47:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r1.next()
            X.0fBZ r0 = (X.InterfaceC1121660fBZ) r0
            boolean r0 = r0.shouldShow()
            if (r0 == 0) goto L47
            r4 = 1
        L5a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "executeTasks task size "
            r1.append(r0)
            java.util.List<X.0fBZ> r3 = X.C1121640fBX.LIZ
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r0 = r3.size()
            r1.append(r0)
            java.lang.String r0 = " BackTaskPriorityFrequencyManager.canShowTaskInOneDay() "
            r1.append(r0)
            boolean r0 = com.bytedance.android.ug.expore.lowmau.BackTaskPriorityFrequencyManager.LIZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "UGLowMauUserBackHandler"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)
            boolean r0 = com.bytedance.android.ug.expore.lowmau.BackTaskPriorityFrequencyManager.LIZ()
            if (r0 == 0) goto L9e
            X.C1121640fBX.LIZIZ = r6
            int r0 = r3.size()
            if (r0 <= r5) goto L9b
            Y.AComparatorS72S0000000_19 r1 = new Y.AComparatorS72S0000000_19
            r0 = 11
            r1.<init>(r0)
            kotlin.collections.CollectionsKt.sortWith(r3, r1)
        L9b:
            X.C1121640fBX.LIZ(r9, r10)
        L9e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleBackSnackBar should show "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)
            if (r4 != 0) goto Lbf
        Lb3:
            X.0fBj r0 = r7.LIZ()
            if (r0 == 0) goto Lbd
            boolean r6 = r0.LIZ()
        Lbd:
            X.C1121690fBc.LIZIZ = r6
        Lbf:
            return
        Lc0:
            r4 = 0
            goto L5a
        Lc2:
            X.12H4 r10 = (X.C12H4) r10
            X.C1121690fBc.LIZ(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.LowMauUserOptServiceImpl.LIZIZ(android.app.Activity, java.lang.Object):void");
    }

    @Override // com.example.ug.explore.api.ILowMauUserOptService
    public final void LIZ(final FragmentActivity activity, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LowMauQuestionAwardManager.LIZ.getClass();
        LowMauQuestionAwardManager.LIZ(str, str2, str3, str4, new InterfaceC1122220fCT<C1122210fCS>() { // from class: X.0fCR
            @Override // X.InterfaceC1122220fCT
            public final void LIZ(C1122210fCS data) {
                Intrinsics.checkNotNullParameter(data, "data");
                LowMauQuestionAwardManager lowMauQuestionAwardManager = LowMauQuestionAwardManager.LIZ;
                Activity activity2 = activity;
                String strLIZIZ = data.LIZIZ();
                String strLIZ = data.LIZ();
                Integer numLIZJ = data.LIZJ();
                lowMauQuestionAwardManager.getClass();
                LowMauQuestionAwardManager.LIZIZ(activity2, strLIZIZ, strLIZ, numLIZJ);
            }

            @Override // X.InterfaceC1122220fCT
            public final void onFailed(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                LowMauQuestionAwardManager lowMauQuestionAwardManager = LowMauQuestionAwardManager.LIZ;
                Activity activity2 = activity;
                lowMauQuestionAwardManager.getClass();
                LowMauQuestionAwardManager.LIZIZ(activity2, "感谢您的反馈！", null, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFailed ");
                sb.append(reason);
                CrashlyticsWrapper.log(4, "LowMauQuestionAwardManager", StringBuilderCache.release(sb));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.ug.explore.api.ILowMauUserOptService
    public final void LIZLLL(int i, int i2, int i3, CharSequence charSequence, String enterFrom) {
        String str;
        Object objCreateFailure;
        int iBooleanValue;
        String strRQ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        new Object() { // from class: X.0fBl
        }.getClass();
        if (((Boolean) ToastMonitorSettings.LIZ.getValue()).booleanValue()) {
            if (i2 != 17) {
                if (i2 != 48) {
                    if (i2 != 80) {
                        str = "";
                    } else {
                        str = "bottom";
                    }
                } else {
                    str = "top";
                }
            } else {
                str = "center";
            }
            if (i3 != 0) {
                if (i3 == 1) {
                    i3 = 3500;
                }
            } else {
                i3 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("text", charSequence);
            eventMapBuilderNewBuilder.appendParam("location", str);
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("duration", i3);
            eventMapBuilderNewBuilder.appendParam("style", i);
            Object obj = null;
            try {
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null && (strRQ = bottomTabAbility.rQ()) != null) {
                    objCreateFailure = Boolean.valueOf(LoaderUtil.INSTANCE.isNotNullOrEmpty(strRQ));
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.low3.ToastMonitor", "mainTabCreateMsg", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                iBooleanValue = bool.booleanValue();
            } else {
                iBooleanValue = 0;
            }
            eventMapBuilderNewBuilder.appendParam("show_too_early", iBooleanValue ^ 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("toast_info_track", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.lowmau.ToastMonitor", "com.bytedance.android.ug.expore.lowmau.ToastMonitor", "mobToastShow", "(Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/String;I)V", "0");
        }
    }
}
