package com.ss.android.ugc.aweme.bullet.impl;

import O.O;
import X.AbstractC1559250qZM;
import X.C017C;
import X.C0JYA;
import X.C0KYJ;
import X.C1193010h2e;
import X.C14KR;
import X.C1512070pLG;
import X.C1521720pap;
import X.C1521810pay;
import X.C1532320prv;
import X.C1532330prw;
import X.C1532360prz;
import X.C1534780pvt;
import X.C1536220pyD;
import X.C1536250pyG;
import X.C1542610q8W;
import X.C20645015jh;
import X.C21414618kX;
import X.C404430Fmg;
import X.C896100Yyr;
import X.C965530b7k;
import X.C965560b7n;
import X.InterfaceC1526750piw;
import X.InterfaceC964560b6B;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.IBulletAbility;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IKitService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.schema.BulletSchemaMonitor;
import com.bytedance.ies.bullet.service.schema.ISchemaInterceptor;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.FallbackUrlInterceptor;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.experiments.AppendSchemaConfig;
import com.ss.android.ugc.aweme.bullet.experiments.HybridSeparateVMSdkLoad;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.bullet.views.BulletLoadView;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.pad_api.business.hybrid.IPadBusinessHybridService;
import com.ss.android.ugc.aweme.pad_impl.business.hybrid.PadBusinessHybridServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletService implements IBulletService {
    public static final Companion Companion = new Companion();
    public static volatile BulletService singletonServiceImplInstanceOfSPI;
    public final Lazy bulletAbility$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 301));
    public final Lazy defaultBid$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 302));

    public static final class Companion {
    }

    public static BulletService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (BulletService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new BulletService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public Class<? extends Activity> getBulletContainerActivityClass() {
        return BulletContainerActivity.class;
    }

    private final String ensureCoreProviderInitialized() {
        return getDefaultBid();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean enableOptimizeJsonParsing() {
        return C017C.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void executePreloadTask() {
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.bullet.impl.BulletService.executePreloadTask.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                BulletLogger.INSTANCE.printLog("PreloadV2 PrefetchV2 executePreloadTask", LogLevel.I, "");
                C1521810pay.LIZ(false);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public String getBulletBid() {
        return ensureCoreProviderInitialized();
    }

    private final IBulletAbility getBulletAbility() {
        return (IBulletAbility) this.bulletAbility$delegate.getValue();
    }

    private final String getDefaultBid() {
        return (String) this.defaultBid$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean fixWebcastRedirectScanIssue() {
        return C965560b7n.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean fixWebcastRedirectSmartRouterIssue() {
        return C965560b7n.LIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public String getBulletContianerActivityClassName() {
        String name = BulletContainerActivity.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean fixOpenSSLocalLynxViewIssue() {
        C1536220pyD c1536220pyD = (C1536220pyD) ABManager.getInstance().getValueSafely(true, "bullet_experiments", 31744, C1536220pyD.class, null);
        if (c1536220pyD != null) {
            return c1536220pyD.LJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean fixOpenSSLocalWebViewPopupIssue() {
        C1536220pyD c1536220pyD = (C1536220pyD) ABManager.getInstance().getValueSafely(true, "bullet_experiments", 31744, C1536220pyD.class, null);
        if (c1536220pyD != null) {
            return c1536220pyD.LJFF();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean hitJsbMemoryOptimization() {
        C1536220pyD c1536220pyD = (C1536220pyD) ABManager.getInstance().getValueSafely(true, "bullet_experiments", 31744, C1536220pyD.class, null);
        if (c1536220pyD != null) {
            return c1536220pyD.LJI();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void ensureVmSdkInitialized() {
        ILynxKitService iLynxKitService;
        if (((Boolean) HybridSeparateVMSdkLoad.LIZ.getValue()).booleanValue() && (iLynxKitService = (ILynxKitService) ServiceCenter.Companion.instance().get(ILynxKitService.class)) != null && !iLynxKitService.isVmSdkReady()) {
            iLynxKitService.initVmSdk();
        }
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public C404430Fmg getLynxBridgeHookOpt() {
        String[] strArrLIZ;
        HashSet hashSet;
        C1536250pyG c1536250pyG = (C1536250pyG) ABManager.getInstance().getValueSafely(true, "xbridge_optimize_jsb_thread", 31744, C1536250pyG.class, null);
        if (c1536250pyG != null && (strArrLIZ = c1536250pyG.LIZ()) != null && (hashSet = ArraysKt___ArraysKt.toHashSet(strArrLIZ)) != null) {
            return new C404430Fmg(hashSet);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public GlobalSchemaConfig getDefaultSchemaConfig() {
        IPadBusinessHybridService iPadBusinessHybridServiceLIZ;
        GlobalSchemaConfig globalSchemaConfig = new GlobalSchemaConfig(new BulletSchemaMonitor("default_bid"));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessHybridService.class, false);
        if (serviceFromMap != null) {
            iPadBusinessHybridServiceLIZ = (IPadBusinessHybridService) serviceFromMap;
        } else {
            iPadBusinessHybridServiceLIZ = PadBusinessHybridServiceImpl.LIZ();
        }
        iPadBusinessHybridServiceLIZ.setHybridPadConfig(new ALambdaS915S0100000_31(globalSchemaConfig, NitaOptAB.OPEN_ALL));
        globalSchemaConfig.addInterceptor(new C1512070pLG());
        globalSchemaConfig.addInterceptor(new BulletWebSchemaInterceptor());
        globalSchemaConfig.addInterceptor(new LocationSchemaInterceptor());
        globalSchemaConfig.addInterceptor(new BulletInterceptor("default_bid"));
        globalSchemaConfig.addInterceptor(new FallbackUrlInterceptor());
        return globalSchemaConfig;
    }

    public static IBulletService createIBulletServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBulletService.class, z);
        if (serviceFromMap != null) {
            return (IBulletService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public View getBulletLoadingView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new BulletLoadView(context, null, 6, 0);
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public List<AbstractC1559250qZM> getDefaultBehaviorWrapper(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return C1193010h2e.LIZ(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public Map<String, Object> getDefaultCommonProps(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        C1542610q8W.LIZ.getClass();
        return C1542610q8W.LIZ(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public Activity getActivityById(String reactId) {
        Context context;
        BulletContext bulletContext;
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        IBulletContainer iBulletContainer = getBulletAbility().getIBulletContainer(reactId);
        if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null) {
            context = bulletContext.getContext();
        } else {
            context = null;
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        return (Activity) context;
    }

    public final void reportInitCoreDuration(Long l) {
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_bullet_core_init", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", l);
            reportInfo.setMetrics(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
    }

    private final String getTextColor(Context context) {
        Object objCreateFailure;
        try {
            String hexString = Integer.toHexString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            new StringBuilder();
            Intrinsics.checkNotNull(hexString);
            objCreateFailure = O.C(StringsKt___StringsKt.takeLast(hexString, 6), StringsKt___StringsKt.dropLast(hexString, 6));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.im.bul8", "gtecol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    private final String getThemeColor(Context context) {
        Object objCreateFailure;
        try {
            String hexString = Integer.toHexString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
            new StringBuilder();
            Intrinsics.checkNotNull(hexString);
            objCreateFailure = O.C(StringsKt___StringsKt.takeLast(hexString, 6), StringsKt___StringsKt.dropLast(hexString, 6));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.im.bul8", "gthecol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public final Uri appendScale(Uri uri) {
        ILargeFontModeService iLargeFontModeServiceLIZ;
        Uri uriBuild;
        if (!uri.isHierarchical()) {
            return uri;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "font_scale", false, 2, (Object) null) || (iLargeFontModeServiceLIZ = LargeFontModeService.LIZ()) == null || iLargeFontModeServiceLIZ.isViewZoomEnable() || (uriBuild = uri.buildUpon().appendQueryParameter("font_scale", String.valueOf(iLargeFontModeServiceLIZ.getCurrentFontScale())).build()) == null) {
            return uri;
        }
        return uriBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String checkNeedCutOutParam(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.net.Uri r6 = android.net.Uri.parse(r8)
            if (r6 == 0) goto L2e
            boolean r0 = r6.isOpaque()
            if (r0 != 0) goto L2e
            java.lang.String r0 = "need_is_cutout"
            java.lang.String r0 = r6.getQueryParameter(r0)
            java.lang.String r5 = "1"
            boolean r0 = android.text.TextUtils.equals(r0, r5)
            if (r0 == 0) goto L2e
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = "is_cutout_android"
            java.lang.Class<java.lang.String[]> r0 = java.lang.String[].class
            java.lang.Object r4 = r2.getValue(r1, r0)     // Catch: java.lang.Throwable -> L30
            java.lang.String[] r4 = (java.lang.String[]) r4     // Catch: java.lang.Throwable -> L30
            goto L3e
        L2e:
            r0 = r8
            goto L60
        L30:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.cro1.ut.cut29"
            java.lang.String r0 = "chneecutoupar"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            r4 = 0
        L3e:
            if (r4 == 0) goto L2e
            int r3 = r4.length
            r2 = 0
        L42:
            if (r2 >= r3) goto L2e
            r1 = r4[r2]
            java.lang.String r0 = android.os.Build.MODEL
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L63
            android.net.Uri$Builder r1 = r6.buildUpon()
            java.lang.String r0 = "is_cutout"
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r0, r5)
            android.net.Uri r0 = r0.build()
            java.lang.String r0 = r0.toString()
        L60:
            if (r0 == 0) goto L66
            return r0
        L63:
            int r2 = r2 + 1
            goto L42
        L66:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.impl.BulletService.checkNeedCutOutParam(java.lang.String):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void ensureInitialized(Class<?> kitClass) {
        IKitService iKitService;
        Intrinsics.checkNotNullParameter(kitClass, "kitClass");
        ensureCoreProviderInitialized();
        BulletEnv.Companion companion = BulletEnv.Companion;
        C1521720pap c1521720pap = new C1521720pap(new BaseServiceContext(companion.getInstance().getApplication(), companion.getInstance().LIZ), "default_bid");
        if (kitClass.isAssignableFrom(ILynxKitService.class)) {
            IKitService iKitService2 = (IKitService) ServiceCenter.Companion.instance().get(ILynxKitService.class);
            if (iKitService2 != null) {
                iKitService2.initKit(c1521720pap);
                return;
            }
            return;
        }
        if (!kitClass.isAssignableFrom(IWebKitService.class) || (iKitService = (IKitService) ServiceCenter.Companion.instance().get(IWebKitService.class)) == null) {
            return;
        }
        iKitService.initKit(c1521720pap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean isCloseJsbAuth(String str) {
        List<String> listLIZIZ;
        String str2;
        AuthRecoveryManager.LIZ.getClass();
        AuthRecoveryManager.LIZ();
        C1532360prz c1532360przLIZ = C965530b7k.LIZ();
        Boolean boolValueOf = null;
        if (c1532360przLIZ != null) {
            boolValueOf = Boolean.valueOf(c1532360przLIZ.LJFF());
        }
        if (boolValueOf == null || !boolValueOf.booleanValue()) {
            AuthRecoveryManager.LIZ();
            C1532360prz c1532360przLIZ2 = C965530b7k.LIZ();
            if (c1532360przLIZ2 == null || (listLIZIZ = c1532360przLIZ2.LIZIZ()) == null || listLIZIZ.isEmpty() || str == null || str.length() == 0) {
                return false;
            }
            try {
                String strDecode = URLDecoder.decode(str, Charsets.UTF_8.name());
                Result.m1866constructorimpl(strDecode);
                str2 = strDecode;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.ut.aut22", "verur", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                str2 = objCreateFailure;
            }
            if (Result.m1869exceptionOrNullimpl(str2) == null) {
                str = str2;
            }
            String str3 = str;
            if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
                return false;
            }
            for (String str4 : listLIZIZ) {
                AuthRecoveryManager authRecoveryManager = AuthRecoveryManager.LIZ;
                Intrinsics.checkNotNull(str3);
                authRecoveryManager.getClass();
                try {
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.xb.ut.aut22", "ispat1mat", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str4).matcher(str3).find()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public String getDefaultUA(Context context, WebView webView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        return C1534780pvt.LIZIZ(context, webView);
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean close(Context context, String containerID) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        return BulletSdk.INSTANCE.close(containerID, "default_bid");
    }

    public final Uri replaceAppTheme(Context context, Uri uri) {
        String themeColor;
        if (Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uri, "container_bgcolor"), "app_theme") && (themeColor = getThemeColor(context)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replace app_theme with ");
            sb.append(themeColor);
            ALog.d("BulletService", StringBuilderCache.release(sb));
            return replaceQueryString(uri, "container_bgcolor", themeColor);
        }
        return uri;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void open(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        open(context, schema, null, null);
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public Uri appendOptimizeParams(Uri uri, Bundle bundle) {
        String queryParameterSafely;
        String strRemovePrefix;
        AppendSchemaConfig appendSchemaConfig;
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("__x_session_id");
        DefaultPathUtils defaultPathUtils = DefaultPathUtils.INSTANCE;
        if (defaultPathUtils.isNotNullOrEmpty(string)) {
            queryParameterSafely = "";
        } else {
            queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "surl");
        }
        String string2 = bundle.getString("__x_param_channel");
        String string3 = bundle.getString("__x_param_bundle");
        Unit unit = null;
        if (string3 != null) {
            strRemovePrefix = StringsKt__StringsKt.removePrefix(string3, (CharSequence) "/");
        } else {
            strRemovePrefix = null;
        }
        if (defaultPathUtils.isNotNullOrEmpty(queryParameterSafely) || (defaultPathUtils.isNotNullOrEmpty(string2) && defaultPathUtils.isNotNullOrEmpty(strRemovePrefix))) {
            C1532330prw.LIZ.getClass();
            AppendSchemaConfig[] appendSchemaConfigArr = (AppendSchemaConfig[]) ABManager.getInstance().getValueSafely(true, "ug_f_project_schema_settings", 31744, AppendSchemaConfig[].class, null);
            if (appendSchemaConfigArr != null) {
                int length = appendSchemaConfigArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        appendSchemaConfig = appendSchemaConfigArr[i];
                        if ((Intrinsics.areEqual(appendSchemaConfig.LIZLLL(), queryParameterSafely) || (Intrinsics.areEqual(appendSchemaConfig.LIZJ(), string2) && Intrinsics.areEqual(appendSchemaConfig.LIZIZ(), strRemovePrefix))) && appendSchemaConfig.LIZ() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            break;
                        }
                        i++;
                    } else {
                        appendSchemaConfig = null;
                        break;
                    }
                }
                if (appendSchemaConfig != null) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    try {
                        bundle.putBoolean("enable_xschema_interceptor", true);
                        C1532320prv[] c1532320prvArrLIZ = appendSchemaConfig.LIZ();
                        if (c1532320prvArrLIZ != null) {
                            for (C1532320prv c1532320prv : c1532320prvArrLIZ) {
                                String strLIZ = c1532320prv.LIZ();
                                Intrinsics.checkNotNull(strLIZ, "null cannot be cast to non-null type kotlin.String");
                                String strLIZ2 = C14KR.LIZ(c1532320prv.LIZJ());
                                if (strLIZ2 == null) {
                                    strLIZ2 = c1532320prv.LIZIZ();
                                }
                                DefaultPathUtils defaultPathUtils2 = DefaultPathUtils.INSTANCE;
                                if (defaultPathUtils2.isNotNullOrEmpty(strLIZ) && defaultPathUtils2.isNotNullOrEmpty(strLIZ2)) {
                                    bundle.putString(strLIZ, strLIZ2);
                                    builderBuildUpon.appendQueryParameter(strLIZ, strLIZ2);
                                    ALog.d("BulletService", "converted: " + uri + " with param: [" + strLIZ + ": " + strLIZ2 + ']');
                                }
                            }
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.im.bul8", "apopt3p", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    Uri uriBuild = builderBuildUpon.build();
                    if (uriBuild != null) {
                        return uriBuild;
                    }
                }
            }
            return uri;
        }
        return uri;
    }

    private final void putStringIfAbsent(Bundle bundle, String str, String str2) {
        if (bundle.getString(str) == null) {
            bundle.putString(str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void open(Context context, String schema, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        open(context, schema, null, bundle);
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean close(Context context, String containerID, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        if (str == null) {
            str = "";
        }
        return bulletSdk.close(containerID, "default_bid", str);
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void directOpen(Context context, String bulletSchema, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bulletSchema, "bulletSchema");
        ensureCoreProviderInitialized();
        Uri uri = Uri.parse(bulletSchema);
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        if (bundle == null) {
            bundle = new Bundle();
        }
        routerOpenConfig.setBundle(bundle);
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Intrinsics.checkNotNull(uri);
        bulletSdk.open(context, uri, routerOpenConfig, "default_bid");
    }

    private final Uri replaceQueryString(Uri uri, String str, String str2) {
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str3 : queryParameterNames) {
            if (!Intrinsics.areEqual(str3, str)) {
                builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        builderClearQuery.appendQueryParameter(str, str2);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void open(Context context, String schema, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        open(context, schema, str, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    private final List<ISchemaInterceptor> getConvertHook(final Context context, Uri uri, final String str, final InterfaceC1526750piw interfaceC1526750piw) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SchemaInterceptor() { // from class: com.ss.android.ugc.aweme.bullet.impl.BulletService$getConvertHook$1$1
            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public boolean convert(ISchemaMutableData schemaData) {
                Bundle bundle;
                Intrinsics.checkNotNullParameter(schemaData, "schemaData");
                Uri element = this.this$0.replaceAppTheme(context, schemaData.getOriginUrl());
                if (schemaData.isWeb()) {
                    IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                    String string = element.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String strCheckNeedCutOutParam = iBulletServiceCreateIBulletServicebyMonsterPlugin.checkNeedCutOutParam(string);
                    String str2 = schemaData.getQueryItems().get("append_common_params");
                    if (str2 != null && Intrinsics.areEqual(str2, ProfileManager.VERSION) && (bundle = schemaData.getBundle()) != null) {
                        bundle.putString("add_common", ProfileManager.VERSION);
                    }
                    InterfaceC1526750piw interfaceC1526750piw2 = interfaceC1526750piw;
                    if (interfaceC1526750piw2 == null || (element = interfaceC1526750piw2.LIZ(schemaData.getBundle(), strCheckNeedCutOutParam)) == null) {
                        element = Uri.parse(strCheckNeedCutOutParam);
                    }
                    if (!Intrinsics.areEqual(str, "ad_commerce")) {
                        BulletService bulletService = this.this$0;
                        Intrinsics.checkNotNull(element);
                        element = bulletService.appendScale(element);
                    }
                }
                Bundle bundle2 = schemaData.getBundle();
                if (bundle2 != null) {
                    IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin2 = BulletService.createIBulletServicebyMonsterPlugin(false);
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    element = iBulletServiceCreateIBulletServicebyMonsterPlugin2.appendOptimizeParams(element, bundle2);
                }
                Intrinsics.checkNotNullExpressionValue(element, "element");
                schemaData.LIZIZ(element);
                return true;
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void open(Context context, String schema, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        open(context, schema, str, bundle, null);
    }

    private final boolean jumpToLiveService(Context context, String str, Uri uri, Bundle bundle) throws NumberFormatException {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String queryParameterSafely;
        long jLongValue;
        Long lValueOf;
        Long lValueOf2;
        C20645015jh c20645015jhLLL;
        Long l;
        Integer num;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        String queryParameterSafely2;
        boolean zBooleanValue4 = false;
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && (queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri, "url")) != null) {
            uri = Uri.parse(queryParameterSafely2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        }
        if (!Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uri, "__live_platform__"), "webcast")) {
            return false;
        }
        Bundle bundle2 = new Bundle();
        Object obj = bundle.get("no_hw");
        if (obj != null && (obj instanceof Boolean) && (bool4 = (Boolean) obj) != null) {
            zBooleanValue = bool4.booleanValue();
        } else {
            String queryParameterSafely3 = SchemaUtilsKt.getQueryParameterSafely(uri, "no_hw");
            if (queryParameterSafely3 != null) {
                zBooleanValue = Boolean.parseBoolean(queryParameterSafely3);
            } else {
                zBooleanValue = false;
            }
        }
        bundle2.putBoolean("bundle_no_hw_acceleration", zBooleanValue);
        Object obj2 = bundle.get("hide_nav_bar");
        if (obj2 != null && (obj2 instanceof Boolean) && (bool3 = (Boolean) obj2) != null) {
            zBooleanValue2 = bool3.booleanValue();
        } else {
            String queryParameterSafely4 = SchemaUtilsKt.getQueryParameterSafely(uri, "hide_nav_bar");
            if (queryParameterSafely4 != null) {
                zBooleanValue2 = Boolean.parseBoolean(queryParameterSafely4);
            } else {
                zBooleanValue2 = false;
            }
        }
        bundle2.putBoolean("hide_nav_bar", zBooleanValue2);
        Object obj3 = bundle.get("hide_status_bar");
        if (obj3 != null && (obj3 instanceof Boolean) && (bool2 = (Boolean) obj3) != null) {
            zBooleanValue3 = bool2.booleanValue();
        } else {
            String queryParameterSafely5 = SchemaUtilsKt.getQueryParameterSafely(uri, "hide_status_bar");
            if (queryParameterSafely5 != null) {
                zBooleanValue3 = Boolean.parseBoolean(queryParameterSafely5);
            } else {
                zBooleanValue3 = false;
            }
        }
        bundle2.putBoolean("hide_status_bar", zBooleanValue3);
        Object obj4 = bundle.get("show_more_button");
        if (obj4 != null && (obj4 instanceof Boolean) && (bool = (Boolean) obj4) != null) {
            zBooleanValue4 = bool.booleanValue();
        } else {
            String queryParameterSafely6 = SchemaUtilsKt.getQueryParameterSafely(uri, "show_more_button");
            if (queryParameterSafely6 != null) {
                zBooleanValue4 = Boolean.parseBoolean(queryParameterSafely6);
            }
        }
        bundle2.putBoolean("hide_more", !zBooleanValue4);
        Object obj5 = bundle.get("bundle_webview_background");
        if (obj5 != null && (obj5 instanceof Integer) && (num = (Integer) obj5) != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
        } else {
            String queryParameterSafely7 = SchemaUtilsKt.getQueryParameterSafely(uri, "bundle_webview_background");
            if (queryParameterSafely7 != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = Integer.parseInt(queryParameterSafely7);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary);
            }
        }
        bundle2.putInt("bundle_web_view_background_color", iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        Object obj6 = bundle.get("ad_id");
        if (obj6 != null && (obj6 instanceof Long) && (l = (Long) obj6) != null) {
            jLongValue = l.longValue();
        } else {
            Object obj7 = bundle.get("cid");
            if ((obj7 != null && (obj7 instanceof Long) && (lValueOf2 = (Long) obj7) != null) || ((queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "ad_id")) != null && (lValueOf2 = Long.valueOf(Long.parseLong(queryParameterSafely))) != null)) {
                jLongValue = lValueOf2.longValue();
            } else {
                String queryParameterSafely8 = SchemaUtilsKt.getQueryParameterSafely(uri, "cid");
                if (queryParameterSafely8 != null && (lValueOf = Long.valueOf(Long.parseLong(queryParameterSafely8))) != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
            }
        }
        bundle2.putLong("ad_id", jLongValue);
        String string = bundle.getString(MiPushMessage.KEY_TITLE);
        if (string == null) {
            string = SchemaUtilsKt.getQueryParameterSafely(uri, MiPushMessage.KEY_TITLE);
        }
        bundle2.putString(MiPushMessage.KEY_TITLE, string);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (c20645015jhLLL = iLiveOuterServiceLLLLLLIL.LLL()) != null) {
            c20645015jhLLL.LIZ(uri.toString(), bundle2, context);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void open(Context context, String schema, String str, Bundle bundle, InterfaceC1526750piw interfaceC1526750piw) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        open(context, schema, str, bundle, interfaceC1526750piw, (IBulletUILifecycleListener) null);
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void sendJsRequest(C0KYJ params, XReadableMap xReadableMap, IESJsBridge iESJsBridge, C0JYA invoker, InterfaceC964560b6B callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new C21414618kX(params, xReadableMap, invoker, callback).execute();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void open(Context context, String schema, String str, Bundle bundle, Bundle bundle2, InterfaceC1526750piw interfaceC1526750piw) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ensureCoreProviderInitialized();
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNull(uri);
        String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "bid");
        if (queryParameterSafely == null) {
            queryParameterSafely = "default_bid";
        }
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        Bundle bundleLIZ = C896100Yyr.LIZ(uri);
        if (bundle != null) {
            bundleLIZ.putAll(bundle);
        }
        putStringIfAbsent(bundleLIZ, "nav_bar_color", getThemeColor(context));
        putStringIfAbsent(bundleLIZ, "title_color", getTextColor(context));
        routerOpenConfig.setBundle(bundleLIZ);
        routerOpenConfig.setAnimationBundle(bundle2);
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        routerOpenConfig.setPackageNames(arrayList);
        routerOpenConfig.setInterceptors(getConvertHook(context, uri, str, interfaceC1526750piw));
        if (!jumpToLiveService(context, schema, uri, routerOpenConfig.getBundle())) {
            BulletSdk.INSTANCE.open(context, uri, routerOpenConfig, queryParameterSafely);
        }
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public void open(Context context, String schema, String str, Bundle bundle, InterfaceC1526750piw interfaceC1526750piw, IBulletUILifecycleListener iBulletUILifecycleListener) {
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ensureCoreProviderInitialized();
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNull(uri);
        String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "bid");
        if (queryParameterSafely == null) {
            queryParameterSafely = "default_bid";
        }
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        if (bundle != null && (bundle2 = bundle.getBundle("global_props")) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> setKeySet = bundle2.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str2 : setKeySet) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    Intrinsics.checkNotNull(str2);
                    linkedHashMap.put(str2, obj);
                }
            }
            routerOpenConfig.setGlobalProps(linkedHashMap);
        }
        Bundle bundleLIZ = C896100Yyr.LIZ(uri);
        if (bundle != null) {
            bundleLIZ.putAll(bundle);
        }
        putStringIfAbsent(bundleLIZ, "nav_bar_color", getThemeColor(context));
        putStringIfAbsent(bundleLIZ, "title_color", getTextColor(context));
        routerOpenConfig.setBundle(bundleLIZ);
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        routerOpenConfig.setPackageNames(arrayList);
        routerOpenConfig.setInterceptors(getConvertHook(context, uri, str, interfaceC1526750piw));
        if (iBulletUILifecycleListener != null) {
            routerOpenConfig.setUiLifecycleListener(iBulletUILifecycleListener);
        }
        if (!jumpToLiveService(context, schema, uri, routerOpenConfig.getBundle())) {
            BulletSdk.INSTANCE.open(context, uri, routerOpenConfig, queryParameterSafely);
        }
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletService
    public boolean open(Context context, String schema, String str, Bundle bundle, Bundle bundle2, Map<String, Object> map, IBulletUILifecycleListener iBulletUILifecycleListener, InterfaceC1526750piw interfaceC1526750piw) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ensureCoreProviderInitialized();
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNull(uri);
        String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "bid");
        if (queryParameterSafely == null) {
            queryParameterSafely = "default_bid";
        }
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        Bundle bundleLIZ = C896100Yyr.LIZ(uri);
        if (bundle != null) {
            bundleLIZ.putAll(bundle);
        }
        putStringIfAbsent(bundleLIZ, "nav_bar_color", getThemeColor(context));
        putStringIfAbsent(bundleLIZ, "title_color", getTextColor(context));
        routerOpenConfig.setBundle(bundleLIZ);
        routerOpenConfig.setAnimationBundle(bundle2);
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        routerOpenConfig.setPackageNames(arrayList);
        routerOpenConfig.setInterceptors(getConvertHook(context, uri, str, interfaceC1526750piw));
        if (map != null) {
            LynxInitDataWrapper.Companion.getClass();
            routerOpenConfig.setLynxInitData(LynxInitDataWrapper.Companion.LIZ(map));
        }
        if (iBulletUILifecycleListener != null) {
            routerOpenConfig.setUiLifecycleListener(iBulletUILifecycleListener);
        }
        boolean zJumpToLiveService = jumpToLiveService(context, schema, uri, routerOpenConfig.getBundle());
        if (!zJumpToLiveService) {
            return BulletSdk.INSTANCE.open(context, uri, routerOpenConfig, queryParameterSafely);
        }
        return zJumpToLiveService;
    }
}
