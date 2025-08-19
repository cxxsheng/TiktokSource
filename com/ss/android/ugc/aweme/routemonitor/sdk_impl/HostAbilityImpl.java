package com.ss.android.ugc.aweme.routemonitor.sdk_impl;

import O.O;
import X.AbstractC1252760ib1;
import X.AbstractC1253030ibS;
import X.AbstractC1253150ibe;
import X.AbstractC1254510idq;
import X.C01QY;
import X.C0H9F;
import X.C1148920ftX;
import X.C1250990iYA;
import X.C1251100iYL;
import X.C1251120iYN;
import X.C1252820ib7;
import X.C1252870ibC;
import X.C1253110iba;
import X.C1253340ibx;
import X.C1253680icV;
import X.C1254180idJ;
import X.C1254210idM;
import X.C1254640ie3;
import X.C1254670ie6;
import X.C1254900ieT;
import X.C1254970iea;
import X.C1255030ieg;
import X.C1255350ifC;
import X.C1270020j2r;
import X.C2208701BPt;
import X.C353201Ip;
import X.C374701Qw;
import X.C385001Uv;
import X.C464600I3r;
import X.C709802j7;
import X.InterfaceC1251330iYi;
import X.InterfaceC1253360ibz;
import X.InterfaceC1253430ic6;
import X.InterfaceC1254700ie9;
import X.InterfaceC1255000ied;
import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.UndertakeMonitorConfigSettings;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutCompatBPEAExp;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutStartActivitiesBPEASettings;
import com.ss.android.ugc.aweme.xtab.XTabService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class HostAbilityImpl extends AbstractC1252760ib1 {
    public boolean LIZIZ = true;

    @Override // X.AbstractC1252760ib1
    public final boolean LJIJJ(String routeSession, C1251120iYN launchInfo, Activity deeplinkActivity) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        Intrinsics.checkNotNullParameter(deeplinkActivity, "deeplinkActivity");
        return false;
    }

    @Override // X.AbstractC1252760ib1
    public final boolean LJJ(C1252820ib7 routeStack) {
        Intrinsics.checkNotNullParameter(routeStack, "routeStack");
        return true;
    }

    @Override // X.AbstractC1252760ib1
    public final void LJJI(AbstractC1253030ibS routeStack) {
        Intrinsics.checkNotNullParameter(routeStack, "routeStack");
    }

    @Override // X.AbstractC1252760ib1
    public final C1250990iYA LJ() {
        return new C1250990iYA() { // from class: X.0iY9
            @Override // X.C1250990iYA
            public final String LIZIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                String stringExtra = activity.getIntent().getStringExtra("origin_activity_referrer");
                if (stringExtra == null || stringExtra.length() == 0) {
                    return super.LIZIZ(activity);
                }
                return stringExtra;
            }

            @Override // X.C1250990iYA
            public final C1251120iYN LIZ(Activity activity, String referrer) {
                Intent intent;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(referrer, "referrer");
                Parcelable parcelableExtra = activity.getIntent().getParcelableExtra("origin_activity_intent");
                if (parcelableExtra instanceof Intent) {
                    intent = (Intent) parcelableExtra;
                } else {
                    intent = null;
                }
                String stringExtra = activity.getIntent().getStringExtra("origin_launched_activity");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                if (intent != null && stringExtra.length() > 0) {
                    C1251120iYN.LJIIL.getClass();
                    C1251120iYN c1251120iYNLIZ = C1251090iYK.LIZ(null, intent, stringExtra, referrer);
                    c1251120iYNLIZ.LJIIJ.put("origin_launched_activity", stringExtra);
                    c1251120iYNLIZ.LJIIJ.put("origin_activity_intent", intent);
                    return c1251120iYNLIZ;
                }
                return super.LIZ(activity, referrer);
            }
        };
    }

    @Override // X.AbstractC1252760ib1
    public final InterfaceC1253430ic6 LJIIIZ() {
        return C1254210idM.LIZ;
    }

    @Override // X.AbstractC1252760ib1
    public final InterfaceC1253360ibz LJIIJJI() {
        return new InterfaceC1253360ibz() { // from class: X.0ib3
            @Override // X.InterfaceC1253360ibz
            public final boolean LIZ(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                CrashlyticsWrapper.logException(e);
                return true;
            }

            @Override // X.InterfaceC1253360ibz
            public final boolean e(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(6, tag, msg);
                return true;
            }

            @Override // X.InterfaceC1253360ibz
            public final boolean i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(4, tag, msg);
                return true;
            }

            @Override // X.InterfaceC1253360ibz
            public final boolean w(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(5, tag, msg);
                return true;
            }

            @Override // X.InterfaceC1253360ibz
            public final boolean e(String tag, String msg, Throwable e) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(e, "e");
                CrashlyticsWrapper.log(6, tag, msg);
                CrashlyticsWrapper.logException(e);
                return true;
            }

            @Override // X.InterfaceC1253360ibz
            public final boolean w(String tag, String msg, Throwable e) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(e, "e");
                CrashlyticsWrapper.log(5, tag, msg);
                CrashlyticsWrapper.logException(e);
                return true;
            }
        };
    }

    @Override // X.AbstractC1252760ib1
    public final AbstractC1254510idq LJIILIIL() {
        return C1255030ieg.LIZ;
    }

    @Override // X.AbstractC1252760ib1
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // X.AbstractC1252760ib1
    public final int LIZLLL() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // X.AbstractC1252760ib1
    public final List<String> LJIIL() {
        return CollectionsKt__CollectionsJVMKt.listOf("com.bytedance.push.notification.PushActivity");
    }

    @Override // X.AbstractC1252760ib1
    public final long LJIILLIIL() {
        return AppContextManager.INSTANCE.getVersionCode();
    }

    @Override // X.AbstractC1252760ib1
    public final String LJIIIIZZ() {
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            return "empty";
        }
        return strTryGetDeviceId;
    }

    @Override // X.AbstractC1252760ib1
    public final boolean LJIL() {
        return ABManager.getInstance().getBooleanValue(true, "route_out_monitor_compat_background_component_exp", 31744, true);
    }

    @Override // X.AbstractC1252760ib1
    public final List<String> LJFF() {
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("com.ss.android.ugc.aweme.app.AppLinkHandler", "com.ss.android.ugc.awemepushlib.PushWrapperActivity");
        List<String> listAllDeeplinkActivityName = DeepLinkServiceImpl.LIZ().allDeeplinkActivityName();
        Intrinsics.checkNotNullExpressionValue(listAllDeeplinkActivityName, "allDeeplinkActivityName(...)");
        listMutableListOf.addAll(listAllDeeplinkActivityName);
        return listMutableListOf;
    }

    @Override // X.AbstractC1252760ib1
    public final C1253340ibx LJIILL() {
        boolean z;
        boolean z2;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("ug_route_out_control_switch", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/routeout/RouteOutControlSwitch", "ExpGroup1", true) && C1254210idM.LIZIZ.getBoolean("KEVA_KEY_ROUTE_OUT_CONTROL_SWITCH", true)) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("pull_full_config_on_structural_change_switch", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/routeout/AllowPullFullConfigOnStructuralChange", "ExpGroup1", true);
        if (C353201Ip.LIZ != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zLIZ2 = C385001Uv.LJ("ab_repo_cold_boot").LIZ("user_back_route_out_monitor_exp", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/MonitUserBackgroundExp", "ExpGroup1", false);
        C1254670ie6 c1254670ie6 = C374701Qw.LIZ;
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        C1254670ie6 c1254670ie62 = C374701Qw.LIZ;
        C1254670ie6 c1254670ie63 = (C1254670ie6) c385001UvLJ.LJII("route_out_report_page_config", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/RouteOutReportPageConfig", C1254670ie6.class, c1254670ie62, "ExpGroup1");
        if (c1254670ie63 != null) {
            c1254670ie62 = c1254670ie63;
        }
        return new C1253340ibx(z2, zLIZ2, z, c1254670ie62.LIZ(), ((Boolean) RouteOutCompatBPEAExp.LIZ.getValue()).booleanValue(), ((Boolean) RouteOutStartActivitiesBPEASettings.LIZ.getValue()).booleanValue(), C385001Uv.LJ("ab_repo_cold_boot").LIZLLL(0L, "user_back_route_out_monitor_delay_time", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/MonitUserBackRegisterDelayTime", "ExpGroup1"), zLIZ, C01QY.LIZ().LIZIZ(), C01QY.LIZ().LIZJ(), C01QY.LIZ().LIZLLL(), C01QY.LIZ().LIZ(), 2048);
    }

    @Override // X.AbstractC1252760ib1
    public final boolean LJIJ(String activityClassName) {
        Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
        return C1254180idJ.LIZIZ(activityClassName);
    }

    @Override // X.AbstractC1252760ib1
    public final long LIZJ(C1252820ib7 routeStack) {
        Intrinsics.checkNotNullParameter(routeStack, "routeStack");
        if (C1254640ie3.LIZLLL(routeStack.LJJIFFI)) {
            return C1254180idJ.LIZJ;
        }
        return 0L;
    }

    @Override // X.AbstractC1252760ib1
    public final long LJIILJJIL(InterfaceC1254700ie9 launchInfo) {
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        if (C1254640ie3.LIZLLL(launchInfo)) {
            return ((C1255350ifC) UndertakeMonitorConfigSettings.LIZIZ.getValue()).LIZJ();
        }
        return 15000L;
    }

    @Override // X.AbstractC1252760ib1
    public final boolean LJIJI(String activityClassName) {
        Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
        if (!Intrinsics.areEqual(activityClassName, "com.android.ttcjpaysdk.base.h5.ui.LynxActivity") && !Intrinsics.areEqual(activityClassName, "com.android.ttcjpaysdk.base.ui.dialog.CJPayLynxStandardKeepActivity")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029 A[PHI: r5
      0x0029: PHI (r5v5 java.lang.String) = (r5v3 java.lang.String), (r5v6 java.lang.String) binds: [B:12:0x001e, B:14:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1252760ib1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJI(android.content.Intent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "deeplinkActivityIntent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r2 = ""
            android.net.Uri r0 = r7.getData()     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L13
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L3b
            if (r5 != 0) goto L14
        L13:
            r5 = r2
        L14:
            int r0 = r5.length()     // Catch: java.lang.Throwable -> L39
            r1 = 1
            if (r0 != 0) goto L1d
            r0 = 1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L29
            java.lang.String r0 = "open_url"
            java.lang.String r5 = r7.getStringExtra(r0)     // Catch: java.lang.Throwable -> L39
            if (r5 != 0) goto L29
            goto L2a
        L29:
            r2 = r5
        L2a:
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L31
            r1 = 0
        L31:
            if (r1 == 0) goto L38
            java.lang.String r2 = X.C449050HcS.LIZ(r7)     // Catch: java.lang.Throwable -> L3b
            return r2
        L38:
            return r2
        L39:
            r4 = move-exception
            goto L3d
        L3b:
            r4 = move-exception
            r5 = r2
        L3d:
            java.lang.String r3 = "c.s.a.u.aw.rou1.sdk.HostAbilityImpl"
            java.lang.String r2 = "getDeeplinkFromDeeplinkIntent"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r1 = 5
            java.lang.String r0 = "RouteMonitorSdkImpl"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl.LJI(android.content.Intent):java.lang.String");
    }

    @Override // X.AbstractC1252760ib1
    public final void LJJII(C1252820ib7 singleRouteStack) {
        Intrinsics.checkNotNullParameter(singleRouteStack, "singleRouteStack");
        C1251120iYN launchInfo = singleRouteStack.LJJIFFI;
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        if (launchInfo.LJFF() || (Intrinsics.areEqual(launchInfo.LIZ, C1251100iYL.LIZLLL) && C1254180idJ.LIZ(launchInfo.LJII))) {
            String strValueOf = String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            NetUtil.addCustomParams("last_deeplink_update_version_code", strValueOf);
            C1254210idM.LIZ.LIZ("last_deeplink_update_version_code", strValueOf);
        }
        List<InterfaceC1255000ied> list = C1254970iea.LIZ;
        if (launchInfo.LJFF() || ((Intrinsics.areEqual(launchInfo.LIZ, C1251100iYL.LIZLLL) || Intrinsics.areEqual(launchInfo.LIZ.LIZ, "desktop_widget11")) && C1254180idJ.LIZ(launchInfo.LJII))) {
            DeepLinkServiceImpl.LIZ().deeplinkCommonPreload();
            String str = launchInfo.LJ;
            if (str.length() > 0) {
                launchInfo.LJIIJ.put("__route_preload_task_tickets__", C1254970iea.LJ(new C1254900ieT(launchInfo, str)));
            } else {
                launchInfo.LJIIJJI.LIZ(new InterfaceC1251330iYi() { // from class: X.0ie5
                    {
                        List<InterfaceC1255000ied> list2 = C1254970iea.LIZ;
                    }

                    @Override // X.InterfaceC1251330iYi
                    public final void LJIILJJIL(C1251120iYN launchInfo2, String deeplink) {
                        Intrinsics.checkNotNullParameter(launchInfo2, "launchInfo");
                        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                        if (deeplink.length() > 0) {
                            List<InterfaceC1255000ied> list2 = C1254970iea.LIZ;
                            launchInfo2.LJIIJ.put("__route_preload_task_tickets__", C1254970iea.LJ(new C1254900ieT(launchInfo2, deeplink)));
                            launchInfo2.LJIIJJI.LIZJ(this);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018c  */
    @Override // X.AbstractC1252760ib1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJLI(final X.AbstractC1253030ibS r17) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl.LJIJJLI(X.0ibS):boolean");
    }

    @Override // X.AbstractC1252760ib1
    public final boolean LIZ(String str, String str2) {
        if (C1254180idJ.LIZIZ(str) && C1254180idJ.LIZIZ(str2)) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }

    @Override // X.AbstractC1252760ib1
    public final void LJJIII(final String eventName, final JSONObject data) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report() called with: eventName = ");
        sb.append(eventName);
        sb.append(", data = ");
        sb.append(data);
        CrashlyticsWrapper.log(4, "RouteMonitorSdkImpl", StringBuilderCache.release(sb));
        if (C1254180idJ.LIZIZ) {
            LJJIIJ(eventName, data);
        } else {
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0ie7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HostAbilityImpl hostAbilityImpl = this.a;
                    String str = eventName;
                    JSONObject jSONObject = data;
                    hostAbilityImpl.getClass();
                    HostAbilityImpl.LJJIIJ(str, jSONObject);
                    C1254180idJ.LIZIZ = true;
                }
            });
        }
    }

    @Override // X.AbstractC1252760ib1
    public final AbstractC1253150ibe LJII(C1251120iYN launchInfo, C1148920ftX c1148920ftX) {
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDefaultRouteMonitorModeData() called with: launchInfo = ");
        sb.append(launchInfo);
        CrashlyticsWrapper.log(4, "RouteMonitorSdkImpl", StringBuilderCache.release(sb));
        String str = launchInfo.LJII;
        C1251100iYL c1251100iYL = launchInfo.LIZ;
        if (C1254180idJ.LIZ.contains(str)) {
            return new C1252870ibC(1);
        }
        if (Intrinsics.areEqual(launchInfo.LIZ.LIZ, "widget")) {
            return C1253110iba.LIZIZ;
        }
        String str2 = c1251100iYL.LIZ;
        if (str2 != null && str2.length() != 0 && !Intrinsics.areEqual(str2, "main") && !Intrinsics.areEqual(str2, "inner") && !Intrinsics.areEqual(str2, "unknown") && C1254180idJ.LIZ(str)) {
            return C1253110iba.LIZIZ;
        }
        return super.LJII(launchInfo, c1148920ftX);
    }

    @Override // X.AbstractC1252760ib1
    public final void LJJIFFI(C1251120iYN launchInfo, C1148920ftX bizLaunchModeInfo) {
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        Intrinsics.checkNotNullParameter(bizLaunchModeInfo, "bizLaunchModeInfo");
        C1270020j2r.LIZ().LIZIZ = false;
        if (!C464600I3r.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBizLaunchModeInfoUpdate() called with: launchInfo = ");
        sb.append(launchInfo);
        sb.append(", bizLaunchModeInfo = ");
        sb.append(bizLaunchModeInfo);
        CrashlyticsWrapper.log(4, "RouteMonitorSdkImpl", StringBuilderCache.release(sb));
        C1254180idJ.LIZLLL = bizLaunchModeInfo;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new HostAbilityImpl$onBizLaunchModeInfoUpdate$1(this, launchInfo, bizLaunchModeInfo, null), 3, null);
    }

    public static void LJJIIJ(String str, JSONObject jSONObject) {
        Iterator<String> itKeys;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        CrashlyticsWrapper.log("reportWithProcessCompat", O.C(" start reportWithProcessCompat package name ", appContextManager.getApplicationContext().getPackageName()));
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("route_out_process_monitor_exp", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/MonitorProcessExp", "ExpGroup1", false) && !C709802j7.LIZIZ()) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("eventName", str);
                if (jSONObject != null) {
                    contentValues.put("eventData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                ContentResolver contentResolver = appContextManager.getApplicationContext().getContentResolver();
                C0H9F c0h9f = DeeplinkEventProvider.Companion;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, DeeplinkEventProvider.CONTENT_URI, contentValues);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.sdk.HostAbilityImpl", "reportWithProcessCompat", "java/lang/Exception", ProfileManager.VERSION);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("event_name", str);
                if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            linkedHashMap.put(next, jSONObject.get(next).toString());
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.rou1.sdk.HostAbilityImpl", "reportWithProcessCompat", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }
                ExceptionMonitor.ensureNotReachHere("deeplink_multi_process_report_exception", linkedHashMap);
                return;
            }
        }
        CrashlyticsWrapper.log("reportWithProcessCompat", "report in main process");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl", "com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl", "reportWithProcessCompat", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // X.AbstractC1252760ib1
    public final void LIZIZ(C1253680icV routeOutInfo, Activity activity, JSONObject currentReportData) throws JSONException {
        String name;
        String strLIZLLL;
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(routeOutInfo, "routeOutInfo");
        Intrinsics.checkNotNullParameter(currentReportData, "currentReportData");
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        String str = "";
        if (C1254180idJ.LIZIZ(name)) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (strCurrentShowTab = topTabAbility.currentShowTab(true)) != null) {
                str = strCurrentShowTab;
            }
            if (Intrinsics.areEqual(str, "homepage_xtab") && (strLIZLLL = C2208701BPt.LIZLLL(XTabService.INSTANCE.getShowingXTabChannel())) != null) {
                str = strLIZLLL;
            }
            currentReportData.put("main_page_top_tab", str);
            return;
        }
        if (activity == null) {
            return;
        }
        if (!Intrinsics.areEqual(name, "com.ss.android.ugc.aweme.crossplatform.activity.CrossPlatformActivity") && !Intrinsics.areEqual(name, "com.bytedance.ies.android.rifle.container.RifleContainerActivity")) {
            return;
        }
        Intent intent = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        String dataString = intent.getDataString();
        if (dataString != null) {
            str = dataString;
        }
        currentReportData.put("current_page_data", str);
    }

    @Override // X.AbstractC1252760ib1
    public final C1251100iYL LJIIJ(C1251100iYL currentLaunchMode, Intent intent, C1251120iYN launchInfo) {
        String className;
        Intrinsics.checkNotNullParameter(currentLaunchMode, "currentLaunchMode");
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        boolean booleanQueryParameter = false;
        try {
            String queryParameter = Uri.parse(launchInfo.LJ).getQueryParameter("launch_mode");
            if (queryParameter != null && queryParameter.length() != 0 && C1254180idJ.LIZ(launchInfo.LJII)) {
                return new C1251100iYL(queryParameter);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.HostAbilityImpl", "getLaunchModeForActivityLaunch", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
        Uri data = intent.getData();
        if (data != null) {
            ComponentName component = intent.getComponent();
            if (component != null) {
                className = component.getClassName();
            } else {
                className = null;
            }
            if (C1254180idJ.LIZ(className) && data.isHierarchical()) {
                booleanQueryParameter = data.getBooleanQueryParameter("is_from_widget", false);
            }
        }
        String str = launchInfo.LJII;
        List<String> list = C1254180idJ.LIZ;
        boolean zLJIL = OpenPlatformServiceImpl.LJJIII().LJIL(str);
        boolean zLJIJJLI = AccountProxyService.loginService().LJIJJLI(launchInfo.LJII);
        boolean zContains = C1254180idJ.LIZ.contains(launchInfo.LJII);
        if (booleanQueryParameter) {
            return new C1251100iYL("widget");
        }
        if (!zLJIL && !zLJIJJLI) {
            if (!zContains) {
                return null;
            }
            return new C1251100iYL("ttcjpay");
        }
        return new C1251100iYL("open_platform");
    }
}
