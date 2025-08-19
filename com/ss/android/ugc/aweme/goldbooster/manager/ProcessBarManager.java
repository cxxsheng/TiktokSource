package com.ss.android.ugc.aweme.goldbooster.manager;

import X.C1104540ejx;
import X.C1126810fJs;
import X.C1131750fRq;
import X.C1133650fUu;
import X.C1133820fVB;
import X.C1134430fWA;
import X.C1139710feg;
import X.C1160410gC4;
import X.C439980H6z;
import X.InterfaceC518780KGb;
import Y.AConsumerS112S0100000_25;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.goldbooster.api.ProcessBarRequest;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchManualExcitation;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.playlet_incentive.RequestStatus;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S1100100_25;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class ProcessBarManager {
    public static long LIZIZ;
    public static C1133650fUu LIZLLL;
    public static final PublishSubject<C1139710feg<C1133650fUu>> LJFF;
    public static int LJI;
    public static boolean LJII;
    public static String LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final ProcessBarManager LIZ = new ProcessBarManager();
    public static String LIZJ = "";
    public static String LJ = "";

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ce  */
    static {
        /*
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager r0 = new com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager
            r0.<init>()
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.LIZ = r0
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.LIZJ = r0
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.LJ = r0
            io.reactivex.subjects.PublishSubject r0 = io.reactivex.subjects.PublishSubject.create()
            java.lang.String r1 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.LJFF = r0
            io.reactivex.subjects.PublishSubject r0 = io.reactivex.subjects.PublishSubject.create()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r0 = "cold_launch"
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.LJIIIIZZ = r0
            java.lang.String r0 = com.ss.android.common.applog.AppLog.getServerDeviceId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L4e
            com.bytedance.ies.ugc.statisticlogger.DeviceidManager r0 = com.bytedance.ies.ugc.statisticlogger.DeviceidManager.INSTANCE
            io.reactivex.Observable r4 = r0.getDiviceIdChangedOb()
            r0 = 380(0x17c, float:5.32E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r1 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r1 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r1
            Y.AConsumerS112S0100000_25 r3 = new Y.AConsumerS112S0100000_25
            r0 = 62
            r3.<init>(r1, r0)
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$2 r2 = com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.AnonymousClass2.INSTANCE
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25
            r0 = 62
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
        L4e:
            java.lang.String r0 = "every_day_times_rep"
            com.bytedance.keva.Keva r9 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.String r10 = "last_time"
            r0 = 0
            long r14 = r9.getLong(r10, r0)
            java.lang.String r8 = "every_enter_times"
            r6 = 0
            int r13 = r9.getInt(r8, r6)
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = "yyyy-MM-dd  HH:mm:ss"
            r7 = 1
            java.util.Calendar r3 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> Lbf
            java.util.Calendar r2 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> Lbf
            java.text.SimpleDateFormat r12 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> Lbf
            r12.<init>(r0)     // Catch: java.lang.Exception -> Lbf
            java.text.SimpleDateFormat r11 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> Lbf
            r11.<init>(r0)     // Catch: java.lang.Exception -> Lbf
            java.lang.Long r0 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r1 = r12.format(r0)     // Catch: java.lang.Exception -> Lbf
            java.lang.Long r0 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = r11.format(r0)     // Catch: java.lang.Exception -> Lbf
            java.util.Date r1 = r12.parse(r1)     // Catch: java.lang.Exception -> Lbf
            java.util.Date r0 = r11.parse(r0)     // Catch: java.lang.Exception -> Lbf
            r3.setTime(r1)     // Catch: java.lang.Exception -> Lbf
            r2.setTime(r0)     // Catch: java.lang.Exception -> Lbf
            int r1 = r3.get(r6)     // Catch: java.lang.Exception -> Lbf
            int r0 = r2.get(r6)     // Catch: java.lang.Exception -> Lbf
            if (r1 != r0) goto Lce
            int r1 = r3.get(r7)     // Catch: java.lang.Exception -> Lbf
            int r0 = r2.get(r7)     // Catch: java.lang.Exception -> Lbf
            if (r1 != r0) goto Lce
            r0 = 6
            int r1 = r3.get(r0)     // Catch: java.lang.Exception -> Lbf
            int r0 = r2.get(r0)     // Catch: java.lang.Exception -> Lbf
            if (r1 != r0) goto Lce
            int r0 = r13 + 1
            r9.storeInt(r8, r0)
            goto Ld5
        Lbf:
            r6 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ut.eve24"
            java.lang.String r0 = "issamd"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)
        Lce:
            r9.storeInt(r8, r7)
            r9.storeLong(r10, r4)
            r0 = 1
        Ld5:
            X.C1131750fRq.LIZ = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "every time launch times : "
            r1.append(r0)
            int r0 = X.C1131750fRq.LIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "fortune"
            com.ss.android.agilelogger.ALog.e(r0, r1)
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager r0 = com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1 r0 = new java.lang.Runnable() { // from class: com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1
                public com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable _d_p;

                static {
                    /*
                        com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1 r0 = new com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1) com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1.a com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1.<init>():void");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    /*
                        r3 = this;
                        X.03iC r2 = X.C533500KpN.LIZIZ
                        r0 = 381(0x17d, float:5.34E-43)
                        kotlin.jvm.internal.AFLambdaS383S0000000_25 r1 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
                        kotlin.jvm.internal.AFLambdaS383S0000000_25 r1 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r1
                        X.0Jrf r0 = new X.0Jrf
                        r0.<init>(r1)
                        r2.observeForever(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$addNetworkResumeRetry$1.run():void");
                }
            }
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
            com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.LJIIIZ = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.<clinit>():void");
    }

    /* renamed from: com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(String str) {
        String strLIZ;
        boolean z;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "/luckycat/aweme/v1/widget/process_bar";
        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager$sendRequest$buildBDNetworkTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        });
        boolean z2 = true;
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            LJII = true;
            LJIIIIZZ = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendRequest: need to retry: ");
            sb.append(LJIIIIZZ);
            C1160410gC4.LIZIZ("processBar", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enterFrom=");
        sb2.append(str);
        C1160410gC4.LIZJ("1processBar", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIIJ.postValue(RequestStatus.IN_PROGRESS);
        ProcessBarRequest processBarRequest = C1133820fVB.LIZ;
        Uri.Builder builderBuildUpon = Uri.parse((String) objectRef.element).buildUpon();
        builderBuildUpon.appendQueryParameter("hidden_status", String.valueOf(PendantConfigImpl.LIZ().getPendantHideStatus()));
        builderBuildUpon.appendQueryParameter("is_user_active", String.valueOf(PendantConfigImpl.LIZ().isUserActive()));
        builderBuildUpon.appendQueryParameter("cold_start_times", String.valueOf(C1131750fRq.LIZ));
        builderBuildUpon.appendQueryParameter("enter_from", str);
        builderBuildUpon.appendQueryParameter("widget_style", "default");
        builderBuildUpon.appendQueryParameter("is_auto", ProfileManager.VERSION);
        if (SearchManualExcitation.enable()) {
            builderBuildUpon.appendQueryParameter("manual_search_excitation", ProfileManager.VERSION);
        }
        if (C1104540ejx.LIZ()) {
            builderBuildUpon.appendQueryParameter("search_gold_refactor", String.valueOf(C1104540ejx.LIZ));
        }
        if (LJIIIZ && Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
            builderBuildUpon.appendQueryParameter("is_first_coldstart", "true");
            LJIIIZ = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = AppWidgetKey.DESKTOP_ICON_SHOPPING;
        installStatusUtilLIZIZ.getClass();
        boolean zLJIIIIZZ = InstallStatusUtil.LJIIIIZZ(appWidgetKey);
        AppWidgetKey appWidgetKey2 = AppWidgetKey.SHOPPING_APP_WIDGET;
        String value = appWidgetKey2.getValue();
        AppWidgetUtils.LIZIZ().getClass();
        linkedHashMap.put(value, Boolean.valueOf(InstallStatusUtil.LJIIIIZZ(appWidgetKey2)));
        linkedHashMap.put(appWidgetKey.getValue(), Boolean.valueOf(zLJIIIIZZ));
        try {
            boolean z3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("shopping_app_widget_sp", 1).getBoolean("is_install_from_1x1_coin", false);
            if (zLJIIIIZZ && !z3) {
                z = false;
            } else {
                z = true;
            }
            Result.m1866constructorimpl((Boolean) linkedHashMap.put("is_in_ecom_shopping_icon_coin_task", Boolean.valueOf(z)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.man.pro153", "appra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey3 = AppWidgetKey.TASK_PAGE_APP_WIDGET;
        installStatusUtilLIZIZ2.getClass();
        if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey3)) {
            InstallStatusUtil installStatusUtilLIZIZ3 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey4 = AppWidgetKey.TASK_PAGE_MIUI_WIDGET;
            installStatusUtilLIZIZ3.getClass();
            if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey4)) {
                InstallStatusUtil installStatusUtilLIZIZ4 = AppWidgetUtils.LIZIZ();
                AppWidgetKey appWidgetKey5 = AppWidgetKey.TASK_PAGE_APP_WIDGET_11;
                installStatusUtilLIZIZ4.getClass();
                if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey5)) {
                    InstallStatusUtil installStatusUtilLIZIZ5 = AppWidgetUtils.LIZIZ();
                    AppWidgetKey appWidgetKey6 = AppWidgetKey.TASK_PAGE_APP_WIDGET_41;
                    installStatusUtilLIZIZ5.getClass();
                    if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey6)) {
                        z2 = false;
                    }
                }
            }
        }
        linkedHashMap.put("has_lite_coin_widget", Boolean.valueOf(z2));
        builderBuildUpon.appendQueryParameter("widget_info", FormatExtensionKtKt.toJSONString(linkedHashMap));
        InterfaceC518780KGb.LIZ.getClass();
        InterfaceC518780KGb interfaceC518780KGbLIZ = C1126810fJs.LIZ();
        if (interfaceC518780KGbLIZ == null || (strLIZ = ((UgLocalCacheService) interfaceC518780KGbLIZ).LIZ("client_local_cache")) == null) {
            strLIZ = "";
        }
        builderBuildUpon.appendQueryParameter("client_local_cache", strLIZ);
        builderBuildUpon.appendQueryParameter("inactive_red_packet_user_last_active_time", String.valueOf(C439980H6z.LIZIZ() / 1000));
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object second = pairBuildBDNetworkTag.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        String requestTag = (String) second;
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        C1133820fVB.LIZ.processBar(string, requestTag).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS19S1100100_25(objectRef, (Ref.ObjectRef<String>) jCurrentTimeMillis, (long) str, (String) 1), 62), new AConsumerS112S0100000_25((Function1) new ALambdaS19S1100100_25(str, (String) objectRef, (Ref.ObjectRef<String>) jCurrentTimeMillis, 2L), 62));
    }

    public static void LIZ(boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String serverDeviceId = AppLog.getServerDeviceId();
        LJ = serverDeviceId;
        if (TextUtils.isEmpty(serverDeviceId)) {
            C1160410gC4.LIZJ("processBar", "deviceId is null, should not request");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            LIZIZ = jCurrentTimeMillis;
            C1160410gC4.LIZJ("processBar", "checkFloatPendantStatus refresh");
            LIZIZ(enterFrom);
        } else {
            if (jCurrentTimeMillis - LIZIZ < 500) {
                return;
            }
            LIZIZ = jCurrentTimeMillis;
            LIZIZ(enterFrom);
        }
    }
}
