package com.bytedance.android.ug.legacy.bargain;

import X.AbstractC1022380cbR;
import X.C1109010erA;
import X.C1109090erI;
import X.C112J;
import X.C1677560teB;
import X.C2002107m4;
import X.C420701da;
import X.InterfaceC1109000er9;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.bargain.BargainNetworkHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class BargainStartupDialogTask extends AbstractC1022380cbR {
    public static final C1109090erI h = new Object() { // from class: X.0erI
    };
    public static final Lazy<BargainStartupDialogTask> i = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(74));
    public static boolean j;
    public static boolean k;
    public boolean a;
    public final Keva b = Keva.getRepo("BargainStartupDialog");
    public long c;
    public C420701da d;
    public boolean e;
    public boolean f;
    public InterfaceC1109000er9 g;

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public final String LJII() {
        return AccountProxyService.userService().getCurUserId();
    }

    public final void LJI() {
        Keva keva = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJII());
        sb.append("data");
        keva.storeString(StringBuilderCache.release(sb), "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r1 != 3) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJ() {
        /*
            com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService r0 = com.ss.android.ugc.aweme.campaign_impl.CampaignPendantAndDialogManager.LIZIZ()
            r8 = 0
            r3 = 1
            if (r0 == 0) goto L1b
            boolean r0 = r0.LIZ()
            if (r0 != r3) goto L1b
            r0 = 1
        Lf:
            java.lang.String r5 = "bargain_startup_dialog"
            if (r0 != 0) goto L1d
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "CampaignPendantAndDialogManager.canShowCampaignPendantAndDialog(): return false"
            r1.w(r5, r0)
            return r8
        L1b:
            r0 = 0
            goto Lf
        L1d:
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r7 = r0.isTeenModeON()
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r1 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom r0 = com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom.OTHERS
            boolean r6 = r1.shouldShowTeenModeGuideDialog(r0)
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Exception -> L3d
            java.lang.String r0 = "startup_popups_query_scene"
            r2 = 3
            int r1 = r1.getIntValue(r0, r2)     // Catch: java.lang.Exception -> L3d
            if (r1 == 0) goto L6b
            goto L64
        L3d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ug.leg.bar1.ex.sta88"
            java.lang.String r0 = "shos"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Get settings -> error. "
            r1.<init>(r0)
            java.lang.StackTraceElement[] r0 = r4.getStackTrace()
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            r0 = 6
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r5, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L62:
            r0 = 1
            goto L6c
        L64:
            if (r1 == r3) goto L85
            r0 = 2
            if (r1 == r0) goto L7c
            if (r1 == r2) goto L62
        L6b:
            r0 = 0
        L6c:
            if (r7 != 0) goto L7b
            if (r6 != 0) goto L7b
            if (r0 == 0) goto L7b
            boolean r0 = com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask.k
            if (r0 != 0) goto L7b
            boolean r0 = com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask.j
            if (r0 != 0) goto L7b
            r8 = 1
        L7b:
            return r8
        L7c:
            com.ss.android.ugc.aweme.lego.Lego r0 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE     // Catch: java.lang.Exception -> L3d
            boolean r0 = r0.isColdBoot()     // Catch: java.lang.Exception -> L3d
            if (r0 != 0) goto L6b
            goto L62
        L85:
            com.ss.android.ugc.aweme.lego.Lego r0 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE     // Catch: java.lang.Exception -> L3d
            boolean r0 = r0.isColdBoot()     // Catch: java.lang.Exception -> L3d
            if (r0 == 0) goto L6b
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask.LJIIJ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0102 A[Catch: Exception -> 0x0116, TryCatch #4 {Exception -> 0x0116, blocks: (B:28:0x00f3, B:29:0x00f9, B:31:0x00fd, B:34:0x0102, B:36:0x010c, B:37:0x0110), top: B:63:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010c A[Catch: Exception -> 0x0116, TryCatch #4 {Exception -> 0x0116, blocks: (B:28:0x00f3, B:29:0x00f9, B:31:0x00fd, B:34:0x0102, B:36:0x010c, B:37:0x0110), top: B:63:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0110 A[Catch: Exception -> 0x0116, TRY_LEAVE, TryCatch #4 {Exception -> 0x0116, blocks: (B:28:0x00f3, B:29:0x00f9, B:31:0x00fd, B:34:0x0102, B:36:0x010c, B:37:0x0110), top: B:63:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0151 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask.LJIIIIZZ():boolean");
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIJ();
    }

    public static boolean LJFF(List list) {
        if (list == null) {
            ALog.i("bargain_startup_dialog", "res == null");
            return false;
        }
        if (!list.isEmpty() && CollectionsKt___CollectionsKt.firstOrNull(list) != null) {
            C1109010erA c1109010erA = (C1109010erA) CollectionsKt___CollectionsKt.firstOrNull(list);
            if (c1109010erA != null && c1109010erA.LJFF() == 100) {
                return true;
            }
            ALog.i("bargain_startup_dialog", "firstPop.show_type != 100");
            return false;
        }
        ALog.i("bargain_startup_dialog", "res.popups_infos?.size == 0 || res.popups_infos?.firstOrNull() == null");
        return false;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.f) {
            return true;
        }
        try {
            this.e = AccountProxyService.userService().isLogin();
            boolean zLJIIJ = LJIIJ();
            boolean zLJIIIIZZ = LJIIIIZZ();
            AhaUtil.Companion.activity().getClass();
            Activity mainActivity = ActivityStack.getMainActivity();
            if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
                boolean z = !C1677560teB.LIZ(C2002107m4.al1(fragmentActivity));
                if (zLJIIJ && zLJIIIIZZ && z) {
                    Keva keva = this.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(LJII());
                    sb.append("data");
                    String string = keva.getString(StringBuilderCache.release(sb), "");
                    Intrinsics.checkNotNull(string);
                    if (StringsKt__StringsKt.isBlank(string) || Long.parseLong((String) StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"~~~~~"}, false, 0, 6, (Object) null).get(0)) != this.c) {
                        return true;
                    }
                    LJI();
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.bar1.bar4", "shos", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BargainStartupPopupDialog shouldShow happened exception! ");
            sb2.append(e.getStackTrace());
            CrashlyticsWrapper.log(6, "bargain_startup_dialog", StringBuilderCache.release(sb2));
        }
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = BargainNetworkHelper.LIZ;
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask.runAsyncTask.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
        final ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(this, 0);
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
        DiversionKeyStoreManager diversionKeyStoreManager = new DiversionKeyStoreManager();
        String string = diversionKeyStoreManager.LIZ().getString("channel", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = diversionKeyStoreManager.LIZ().getString("type", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = diversionKeyStoreManager.LIZ().getString("cross_token", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = diversionKeyStoreManager.LIZ().getString("task_type", "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = diversionKeyStoreManager.LIZ().getString("gd_label", "");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = diversionKeyStoreManager.LIZ().getString("diversion_channel_type", "");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        BargainNetworkHelper.LIZJ(string, string2, string3, string4, string5, string6);
        diversionKeyStoreManager.LIZ().clear();
        BargainNetworkHelper.BargainTaskApi bargainTaskApi = BargainNetworkHelper.LJIIIZ;
        Intrinsics.checkNotNull(str2);
        bargainTaskApi.getStartupPopupResponse(str2, "", BargainNetworkHelper.LIZJ, CoinStrategyParamsServiceImpl.LIZ().getLaunchMode(), BargainNetworkHelper.LIZLLL, BargainNetworkHelper.LJI, BargainNetworkHelper.LJII, BargainNetworkHelper.LJIIIIZZ, BargainNetworkHelper.LJFF, BargainNetworkHelper.LJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C420701da>() { // from class: X.02Lh
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(C420701da t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                Function2<Boolean, C420701da, Unit> function2 = aLambdaS962S0100000_25;
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, t2);
                }
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                CrashlyticsWrapper.log(6, "bargain_startup_dialog", "BargainNetworkHelper, Bargain getStartupPopupResponse Network failed");
                Function2<Boolean, C420701da, Unit> function2 = aLambdaS962S0100000_25;
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, null);
                }
            }
        });
    }

    public final void LJIIIZ(String str, Map map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", "task_result");
        eventMapBuilderNewBuilder.appendParam("target", str);
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String str4 = (String) entry.getValue();
            if (str4 != null) {
                str3 = str4;
            }
            eventMapBuilderNewBuilder.appendParam(str2, str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_click_activity", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask", "com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask", "mobOnClick", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007f A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:15:0x006a, B:17:0x007f, B:18:0x0084, B:20:0x0118, B:21:0x011c, B:23:0x0120, B:24:0x0123, B:26:0x0127, B:28:0x012b), top: B:36:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084 A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:15:0x006a, B:17:0x007f, B:18:0x0084, B:20:0x0118, B:21:0x011c, B:23:0x0120, B:24:0x0123, B:26:0x0127, B:28:0x012b), top: B:36:0x006a }] */
    @Override // X.InterfaceC19820312Zy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showPopView(X.C112J r10, X.C856600XcF r11) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask.showPopView(X.112J, X.0XcF):void");
    }
}
