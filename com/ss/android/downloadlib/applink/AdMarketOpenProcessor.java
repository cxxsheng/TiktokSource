package com.ss.android.downloadlib.applink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager;
import com.ss.android.downloadlib.addownload.market.MiuiMarketServiceImpl;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.event.SlardarEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.EventAppendUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.util.DecryptUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdMarketOpenProcessor {
    public static final String TAG = "AdMarketOpenProcessor";

    public static IDownloadMarketOptCallback getIDownloadMarketOptCallback(final IDownloadMarketOptCallback iDownloadMarketOptCallback, final int i) {
        return new IDownloadMarketOptCallback() { // from class: com.ss.android.downloadlib.applink.AdMarketOpenProcessor.2
            @Override // com.ss.android.downloadlib.applink.IDownloadMarketOptCallback
            public void onFailed(OpenAppResult openAppResult) {
                iDownloadMarketOptCallback.onFailed(openAppResult);
            }

            @Override // com.ss.android.downloadlib.applink.IDownloadMarketOptCallback
            public void onSuccess(OpenAppResult openAppResult) throws JSONException {
                ToolUtils.safePut(openAppResult.getExtJson(), "market_jump_detail_style", Integer.valueOf(i));
                iDownloadMarketOptCallback.onSuccess(openAppResult);
            }
        };
    }

    public void beforeHandleOpenMarket(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        EventAppendUtils.appendDownloadWebUrl(nativeDownloadModel.getWebUrl(), jSONObject);
        AdEventHandler.getInstance().sendEvent("market_click_open", jSONObject, nativeDownloadModel);
        SlardarEventHandler.getInstance().sendSlardarMarketClickOpenEvent(jSONObject, nativeDownloadModel);
    }

    private Uri generateMarketUri(Context context, String str) {
        if (RomUtils.isSamsung() && ToolUtils.isInstalledApp(context, "com.sec.android.app.samsungapps")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("samsungapps://productDetail/");
            sb.append(str);
            return Uri.parse(StringBuilderCache.release(sb));
        }
        return com.ss.android.download.api.utils.MarketUriUtils.getOptSchemeUri(str);
    }

    public void generateMarketIntent(Context context, Uri uri, OpenAppResult openAppResult) {
        generateNormalMarketIntent(context, uri, openAppResult);
    }

    public void generateMarketIntent(Context context, String str, OpenAppResult openAppResult) {
        generateNormalMarketIntent(context, generateMarketUri(context, str), openAppResult);
    }

    public static /* synthetic */ void lambda$realDoOpenOptMarket$0(boolean z, IAdHostUIProvider iAdHostUIProvider, Context context) {
        if (z) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(GlobalInfo.getContext(), "正在前往手机应用商店", 0));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdMarketOpenProcessor", "lambda$realDoOpenOptMarket$0", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderLogger.INSTANCE.innerLogE(TAG, "realDoOpenOptMarket", "跳转商店失败，Toast crash");
                return;
            }
        }
        if (iAdHostUIProvider != null) {
            iAdHostUIProvider.showToast(8, context, null, "正在前往手机应用商店", null, 0);
        }
    }

    public void handleMarketBeforeCheckFailed(JSONObject jSONObject, OpenAppResult openAppResult, NativeDownloadModel nativeDownloadModel) {
        ToolUtils.safePut(jSONObject, "error_code", Integer.valueOf(openAppResult.getMessage()));
        AdEventHandler.getInstance().sendEvent("market_open_failed", jSONObject, nativeDownloadModel);
        SlardarEventHandler.getInstance().sendSlardarMarketOpenFailed(jSONObject, nativeDownloadModel);
        AdEventHandler.getInstance().sendUserEvent("bdal_download_app_link_check_failed", jSONObject, nativeDownloadModel);
    }

    public void sendRealOpenFailedUserEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, AppLinkResult appLinkResult) {
        if (appLinkResult != null) {
            ToolUtils.safePut(jSONObject, "real_applink_result_message", Integer.valueOf(appLinkResult.LIZIZ));
        } else {
            ToolUtils.safePut(jSONObject, "real_applink_meet_exception", 1);
        }
        ToolUtils.safePut(jSONObject, "open_market_sign", 1);
        AdEventHandler.getInstance().sendUserEvent("bdal_download_app_link_result_failed", jSONObject, nativeDownloadModel);
    }

    private void generateMeizuOptIntent(Context context, String str, IDownloadMarketOptCallback iDownloadMarketOptCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("market://details?id=");
        sb.append(str);
        Uri uriJointIgnoreInterceptInMarketScheme = ToolUtils.jointIgnoreInterceptInMarketScheme(Uri.parse(StringBuilderCache.release(sb)));
        Intent intent = new Intent("android.intent.action.VIEW", uriJointIgnoreInterceptInMarketScheme);
        String marketPackageName = RomUtils.getMarketPackageName();
        if (ToolUtils.isInstalledApp(context, marketPackageName)) {
            intent.setPackage(marketPackageName);
        }
        intent.addFlags(335544320);
        intent.putExtra("start_only_for_android", true);
        iDownloadMarketOptCallback.onSuccess(generateOpenAppBeforeResult(0, 0, null, intent, uriJointIgnoreInterceptInMarketScheme, "am_m2"));
    }

    public OpenAppResult checkMarketIntentResult(Context context, OpenAppResult openAppResult, boolean z) throws JSONException {
        int i;
        int i2;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (z) {
            i = 11;
            i2 = 10;
        } else {
            i = 6;
            i2 = 5;
        }
        if (((iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("market_intent_check_bugfix_enable", 1) == 1) || ToolUtils.whetherNeedOptScopedStoragePermission()) && openAppResult.getJumpIntent() != null && !ToolUtils.isIntentAvailable(context, openAppResult.getJumpIntent())) {
            JSONObject jSONObject = new JSONObject();
            ToolUtils.safePut(jSONObject, "market_jump_uri", openAppResult.getJumpOpenUrl());
            AdEventHandler.getInstance().sendUserEvent("bdal_ad_invalid_market_intent", jSONObject, null);
            return new OpenAppResult(i, 16);
        }
        openAppResult.setType(i2);
        return openAppResult;
    }

    public void handleOptMarketBeforeCheckFailed(JSONObject jSONObject, OpenAppResult openAppResult, NativeDownloadModel nativeDownloadModel) {
        if (openAppResult != null) {
            ToolUtils.safePut(jSONObject, "rmu", openAppResult.getJumpOpenUrl());
            ToolUtils.safePut(jSONObject, "opt_before_error_code", Integer.valueOf(openAppResult.getMessage()));
        }
        ToolUtils.safePut(jSONObject, "handle_market_opt", 1);
        ToolUtils.safePut(jSONObject, "ttdownloader_type", "backup");
        ToolUtils.safePut(jSONObject, RomUtils.getMarketPackageName(), Integer.valueOf(ToolUtils.getVersionCode(GlobalInfo.getContext(), RomUtils.getMarketPackageName())));
        AdEventHandler.getInstance().sendEvent("am_result", jSONObject, nativeDownloadModel);
        AdEventHandler.getInstance().sendUserEvent("bdal_download_opt_market_check_failed", jSONObject, nativeDownloadModel);
    }

    private void generateNormalMarketIntent(Context context, Uri uri, OpenAppResult openAppResult) throws JSONException {
        Uri uriJointIgnoreInterceptInMarketScheme;
        String marketPackageName = RomUtils.getMarketPackageName();
        if ((RomUtils.isOppo() || RomUtils.isOnePlus()) && TextUtils.isEmpty(marketPackageName)) {
            marketPackageName = "com.heytap.market";
        }
        if (RomUtils.isHonorDevice() && (TextUtils.isEmpty(marketPackageName) || !ToolUtils.isInstalledApp(context, marketPackageName))) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "generateNormalMarketIntent", "检测到新的荣耀商店未安装,切换到华为应用商店");
            JSONObject jSONObject = new JSONObject();
            ToolUtils.safePut(jSONObject, "expected_market_package_name", marketPackageName);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.scheme("market");
            uriJointIgnoreInterceptInMarketScheme = ToolUtils.jointIgnoreInterceptInMarketScheme(builderBuildUpon.build());
            AdEventHandler.getInstance().sendUserEvent("bdal_honor_market_jump_downgrade", jSONObject, null);
            marketPackageName = "com.huawei.appmarket";
        } else {
            uriJointIgnoreInterceptInMarketScheme = ToolUtils.jointIgnoreInterceptInMarketScheme(uri);
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取到的当前设备上的应用商店包名为:");
        sb.append(marketPackageName);
        tTDownloaderLogger.innerLogD(str, "generateNormalMarketIntent", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("获取到的商店跳转链接为:");
        sb2.append(uriJointIgnoreInterceptInMarketScheme);
        tTDownloaderLogger.innerLogD(str, "generateNormalMarketIntent", StringBuilderCache.release(sb2));
        Intent intent = new Intent("android.intent.action.VIEW", uriJointIgnoreInterceptInMarketScheme);
        if (ToolUtils.isInstalledApp(context, marketPackageName)) {
            intent.setPackage(marketPackageName);
        }
        intent.addFlags(335544320);
        intent.putExtra("start_only_for_android", true);
        openAppResult.setJumpOpenUrl(uriJointIgnoreInterceptInMarketScheme);
        openAppResult.setJumpIntent(intent);
        openAppResult.setMarketPackageName(marketPackageName);
    }

    public void handleMarketBeforeCheckSuccess(JSONObject jSONObject, OpenAppResult openAppResult, NativeDownloadModel nativeDownloadModel) {
        ToolUtils.safePut(jSONObject, "applink_before_check_message", Integer.valueOf(openAppResult.getMessage()));
        ToolUtils.safePut(jSONObject, "jump_market_timestamp", Long.valueOf(System.currentTimeMillis()));
        if (openAppResult.getJumpOpenUrl() != null) {
            ToolUtils.safePut(jSONObject, "market_jump_uri", openAppResult.getJumpOpenUrl());
        }
        AdEventHandler.getInstance().sendEvent("market_open_success", jSONObject, nativeDownloadModel);
        SlardarEventHandler.getInstance().sendSlardarMarketOpenSuccessEvent(jSONObject, nativeDownloadModel);
        NativeDownloadModel nativeModelByPkg = ModelManager.getInstance().getNativeModelByPkg(nativeDownloadModel.getModel().getPackageName());
        if (nativeModelByPkg == null) {
            nativeModelByPkg = new NativeDownloadModel(nativeDownloadModel.getModel(), nativeDownloadModel.getEvent(), nativeDownloadModel.getController());
        }
        nativeModelByPkg.setDownloadStatus(2);
        nativeModelByPkg.setTimeStamp(System.currentTimeMillis());
        nativeModelByPkg.setInstallScene(4);
        nativeModelByPkg.setFunnelType(2);
        nativeModelByPkg.setEnableAppLinkSdk(true);
        nativeModelByPkg.setMarketEventSendCount(nativeModelByPkg.getMarketEventSendCount() + 1);
        ToolUtils.safePut(jSONObject, "market_event_send_count", Integer.valueOf(nativeModelByPkg.getMarketEventSendCount()));
        ModelManager.getInstance().putNativeModel(nativeModelByPkg);
        AdEventHandler.getInstance().sendUserEvent("bdal_download_app_link_check_success", jSONObject, nativeDownloadModel);
    }

    private void generateHuaweiOptIntent(Context context, NativeDownloadModel nativeDownloadModel, String str, IDownloadMarketOptCallback iDownloadMarketOptCallback) throws JSONException {
        byte[] requestBody = AdLpComplianceManager.getInstance().getRequestBody(nativeDownloadModel, false, -1, -1);
        DownloadMarketOptNetworkHelper.getInstance().postHuaweiMarketOptComplianceData(this, context, nativeDownloadModel, str, DownloadMarketOptNetworkHelper.getInstance().getMarketBaseUrl(), requestBody, iDownloadMarketOptCallback);
    }

    private void generateVivoOptIntent(Context context, NativeDownloadModel nativeDownloadModel, String str, IDownloadMarketOptCallback iDownloadMarketOptCallback) {
        String strDecrypt = DecryptUtils.decrypt(DownloadSettingUtils.getSetting(nativeDownloadModel).optString("bv"), DownloadSettingUtils.getSetting(nativeDownloadModel).optString("s"));
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("market").authority("details").appendQueryParameter("id", str);
        if (!TextUtils.isEmpty(strDecrypt)) {
            builder.appendQueryParameter(strDecrypt, "need_comment");
            Intent intent = new Intent("android.intent.action.VIEW");
            Uri uriBuild = builder.build();
            intent.setData(ToolUtils.jointIgnoreInterceptInMarketScheme(uriBuild));
            intent.putExtra("start_only_for_android", true);
            String marketPackageName = RomUtils.getMarketPackageName();
            if (ToolUtils.isInstalledApp(context, marketPackageName)) {
                intent.setPackage(marketPackageName);
            }
            intent.addFlags(335544320);
            iDownloadMarketOptCallback.onSuccess(generateOpenAppBeforeResult(0, 0, null, intent, uriBuild, "am_v2"));
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "generateVivoOptIntent", "未从配置中获取到vivo优化策略需要的关键字段，不走该策略");
        iDownloadMarketOptCallback.onFailed(generateOpenAppBeforeResult(11, 26, null, null, null, "am_v2"));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:6:0x0041, B:8:0x004c, B:10:0x0053, B:11:0x0058, B:13:0x005e, B:21:0x007f, B:14:0x0067, B:16:0x006d, B:17:0x0077), top: B:26:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0077 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:6:0x0041, B:8:0x004c, B:10:0x0053, B:11:0x0058, B:13:0x005e, B:21:0x007f, B:14:0x0067, B:16:0x006d, B:17:0x0077), top: B:26:0x0041 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean realDoOpenNormalMarket(android.content.Context r12, com.ss.android.downloadlib.addownload.model.OpenAppResult r13, com.ss.android.downloadad.api.model.NativeDownloadModel r14, org.json.JSONObject r15) {
        /*
            r11 = this;
            java.lang.Class<com.ss.android.download.api.runtime.IAdSDKSettingsProvider> r0 = com.ss.android.download.api.runtime.IAdSDKSettingsProvider.class
            java.lang.Object r2 = com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider.getInnerService(r0)
            com.ss.android.download.api.runtime.IAdSDKSettingsProvider r2 = (com.ss.android.download.api.runtime.IAdSDKSettingsProvider) r2
            r0 = 1000(0x3e8, double:4.94E-321)
            if (r2 == 0) goto L16
            org.json.JSONObject r3 = r2.getTTDownloaderAdSettings()
            java.lang.String r2 = "market_jump_delay"
            long r0 = r3.optLong(r2, r0)
        L16:
            X.12VK r6 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkModel(r14, r13)
            r2 = r15
            com.ss.android.ad.applinksdk.model.AppLinkEventConfig r7 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateCommonAppLinkEventConfig(r14, r2)
            r2 = 1
            X.11ZY r8 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateCommonAppLinkActionConfig(r2, r2, r0)
            com.ss.android.downloadlib.utils.TTDownloaderLogger r5 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r3 = com.ss.android.downloadlib.applink.AdMarketOpenProcessor.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "普通商店场景,使用调起SDK完成调起操作并发送埋点 "
            r1.append(r0)
            org.json.JSONObject r0 = com.ss.android.downloadlib.utils.ToolUtils.generateAppLinkDataReport(r6, r7)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "realDoOpenNormalMarket"
            r5.innerLogD(r3, r4, r0)
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r0 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE     // Catch: java.lang.Exception -> L89
            java.lang.Object r3 = r0.get()     // Catch: java.lang.Exception -> L89
            com.ss.android.download.api.settings.TTDownloadSettingsModel r3 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r3     // Catch: java.lang.Exception -> L89
            r5 = r12
            if (r3 == 0) goto L77
            int r1 = r3.getMarketIntentJumpProhibitToast()     // Catch: java.lang.Exception -> L89
            r0 = 3
            if (r1 != r0) goto L67
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Exception -> L89
            r9.<init>()     // Catch: java.lang.Exception -> L89
        L58:
            int r0 = r3.getDisableDelayMarketJump()     // Catch: java.lang.Exception -> L89
            if (r0 != r2) goto L7f
            X.12Vj r0 = X.C19808412Vj.LIZ     // Catch: java.lang.Exception -> L89
            r0.getClass()     // Catch: java.lang.Exception -> L89
            X.C19808412Vj.LJ(r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L89
            goto L7e
        L67:
            int r0 = r3.getFixSoftListener()     // Catch: java.lang.Exception -> L89
            if (r0 != r2) goto L77
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference     // Catch: java.lang.Exception -> L89
            r0.<init>(r5)     // Catch: java.lang.Exception -> L89
            java.util.List r9 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkInterceptorForWeak(r0)     // Catch: java.lang.Exception -> L89
            goto L58
        L77:
            java.util.List r9 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkInterceptor(r5)     // Catch: java.lang.Exception -> L89
            if (r3 == 0) goto L7f
            goto L58
        L7e:
            return r2
        L7f:
            X.12Vj r0 = X.C19808412Vj.LIZ     // Catch: java.lang.Exception -> L89
            r10 = 0
            r0.getClass()     // Catch: java.lang.Exception -> L89
            X.C19808412Vj.LIZLLL(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L89
            return r2
        L89:
            r3 = move-exception
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.dow1.applink.AdMarketOpenProcessor"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r4, r0, r2)
            com.ss.android.downloadlib.exception.TTDownloaderMonitor r2 = com.ss.android.downloadlib.exception.TTDownloaderMonitor.inst()
            r1 = 0
            java.lang.String r0 = "普通商店跳转调起过程中抛出了异常"
            r2.monitorException(r1, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.applink.AdMarketOpenProcessor.realDoOpenNormalMarket(android.content.Context, com.ss.android.downloadlib.addownload.model.OpenAppResult, com.ss.android.downloadad.api.model.NativeDownloadModel, org.json.JSONObject):boolean");
    }

    public void generateMiuiOptIntent(Context context, NativeDownloadModel nativeDownloadModel, String str, IDownloadMarketOptCallback iDownloadMarketOptCallback, int i) throws JSONException {
        int mimarketDetailStyle;
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (tTDownloadSettingsModel != null) {
            mimarketDetailStyle = tTDownloadSettingsModel.getMimarketDetailStyle();
        } else {
            mimarketDetailStyle = -1;
        }
        IDownloadMarketOptCallback iDownloadMarketOptCallback2 = getIDownloadMarketOptCallback(iDownloadMarketOptCallback, mimarketDetailStyle);
        byte[] requestBody = AdLpComplianceManager.getInstance().getRequestBody(nativeDownloadModel, true, 4, mimarketDetailStyle);
        String marketBaseUrl = DownloadMarketOptNetworkHelper.getInstance().getMarketBaseUrl();
        MiuiMarketServiceImpl.INSTANCE.registerMiuiBroadcast();
        if (i == 1) {
            DownloadMarketOptNetworkHelper.getInstance().postMiuiMarketOptComplianceData(this, context, nativeDownloadModel, str, marketBaseUrl, requestBody, iDownloadMarketOptCallback2);
        } else {
            if (i != 2) {
                return;
            }
            DownloadMarketOptNetworkHelper.getInstance().postMiuiMarketOptForWebComplianceData(this, context, nativeDownloadModel, marketBaseUrl, requestBody, iDownloadMarketOptCallback2);
        }
    }

    public void generateOptMarketIntent(Context context, NativeDownloadModel nativeDownloadModel, int i, int i2, IDownloadMarketOptCallback iDownloadMarketOptCallback) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        TTDownloaderMonitor.inst().monitorDataError(false, "generateOptMarketIntent:数据错误,没有命中任何优化策略");
                        iDownloadMarketOptCallback.onFailed(generateOpenAppBeforeResult(11, 35, null, null, null, null));
                        return;
                    } else {
                        generateMiuiOptIntent(context, nativeDownloadModel, nativeDownloadModel.getModel().getPackageName(), iDownloadMarketOptCallback, i2);
                        return;
                    }
                }
                generateHuaweiOptIntent(context, nativeDownloadModel, nativeDownloadModel.getModel().getPackageName(), iDownloadMarketOptCallback);
                return;
            }
            generateVivoOptIntent(context, nativeDownloadModel, nativeDownloadModel.getModel().getPackageName(), iDownloadMarketOptCallback);
            return;
        }
        generateMeizuOptIntent(context, nativeDownloadModel.getModel().getPackageName(), iDownloadMarketOptCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void realDoOpenNormalMarket(android.content.Context r11, com.ss.android.downloadlib.addownload.model.OpenAppResult r12, com.ss.android.downloadad.api.model.NativeDownloadModel r13, org.json.JSONObject r14, X.InterfaceC19563611Zf r15) {
        /*
            r10 = this;
            java.lang.Class<com.ss.android.download.api.runtime.IAdSDKSettingsProvider> r0 = com.ss.android.download.api.runtime.IAdSDKSettingsProvider.class
            java.lang.Object r2 = com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider.getInnerService(r0)
            com.ss.android.download.api.runtime.IAdSDKSettingsProvider r2 = (com.ss.android.download.api.runtime.IAdSDKSettingsProvider) r2
            r0 = 1000(0x3e8, double:4.94E-321)
            if (r2 == 0) goto L16
            org.json.JSONObject r3 = r2.getTTDownloaderAdSettings()
            java.lang.String r2 = "market_jump_delay"
            long r0 = r3.optLong(r2, r0)
        L16:
            X.12VK r5 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkModel(r13, r12)
            com.ss.android.ad.applinksdk.model.AppLinkEventConfig r6 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateCommonAppLinkEventConfig(r13, r14)
            r3 = 1
            r2 = 0
            X.11ZY r7 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateCommonAppLinkActionConfig(r3, r2, r0)
            com.ss.android.downloadlib.utils.TTDownloaderLogger r4 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r2 = com.ss.android.downloadlib.applink.AdMarketOpenProcessor.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "普通商店场景,使用调起SDK完成调起操作并发送埋点 "
            r1.append(r0)
            org.json.JSONObject r0 = com.ss.android.downloadlib.utils.ToolUtils.generateAppLinkDataReport(r5, r6)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "realDoOpenNormalMarket"
            r4.innerLogD(r2, r0, r1)
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r0 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE
            java.lang.Object r2 = r0.get()
            com.ss.android.download.api.settings.TTDownloadSettingsModel r2 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r2
            r9 = r15
            r4 = r11
            if (r2 == 0) goto L7e
            int r1 = r2.getMarketIntentJumpProhibitToast()
            r0 = 3
            if (r1 != r0) goto L6e
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L59:
            int r0 = r2.getDisableDelayMarketJump()
            if (r0 != r3) goto L85
            X.12Vj r0 = X.C19808412Vj.LIZ
            r0.getClass()
            com.ss.android.ad.applinksdk.model.AppLinkResult r0 = X.C19808412Vj.LJ(r4, r5, r6, r7, r8)
            if (r9 == 0) goto L6d
            r9.onResponse(r0)
        L6d:
            return
        L6e:
            int r0 = r2.getFixSoftListener()
            if (r0 != r3) goto L7e
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r4)
            java.util.List r8 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkInterceptorForWeak(r0)
            goto L59
        L7e:
            java.util.List r8 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkInterceptor(r4)
            if (r2 == 0) goto L85
            goto L59
        L85:
            X.12Vj r0 = X.C19808412Vj.LIZ
            r0.getClass()
            X.C19808412Vj.LIZLLL(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.applink.AdMarketOpenProcessor.realDoOpenNormalMarket(android.content.Context, com.ss.android.downloadlib.addownload.model.OpenAppResult, com.ss.android.downloadad.api.model.NativeDownloadModel, org.json.JSONObject, X.11Zf):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void realDoOpenOptMarket(final android.content.Context r13, com.ss.android.downloadlib.addownload.model.OpenAppResult r14, com.ss.android.downloadad.api.model.NativeDownloadModel r15, org.json.JSONObject r16, final com.ss.android.downloadlib.applink.IDownloadMarketOptAppLinkCallback r17) {
        /*
            r12 = this;
            r10 = r16
            java.lang.Class<com.ss.android.download.api.runtime.IAdSDKSettingsProvider> r0 = com.ss.android.download.api.runtime.IAdSDKSettingsProvider.class
            java.lang.Object r2 = com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider.getInnerService(r0)
            com.ss.android.download.api.runtime.IAdSDKSettingsProvider r2 = (com.ss.android.download.api.runtime.IAdSDKSettingsProvider) r2
            r0 = 1000(0x3e8, double:4.94E-321)
            if (r2 == 0) goto L18
            org.json.JSONObject r3 = r2.getTTDownloaderAdSettings()
            java.lang.String r2 = "market_jump_delay"
            long r0 = r3.optLong(r2, r0)
        L18:
            org.json.JSONObject r3 = r14.getExtJson()
            r7 = -1
            if (r3 == 0) goto L87
            java.lang.String r2 = "market_jump_detail_style"
            int r3 = r3.optInt(r2, r7)
        L25:
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r2 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE
            java.lang.Object r9 = r2.get()
            com.ss.android.download.api.settings.TTDownloadSettingsModel r9 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r9
            r8 = 1
            if (r9 == 0) goto L85
            int r2 = r9.getMarketIntentJumpProhibitToast()
        L34:
            boolean r4 = com.ss.android.socialbase.appdownloader.util.RomUtils.isMiui()
            r6 = 0
            if (r4 == 0) goto L4c
            r4 = 2
            org.json.JSONObject[] r5 = new org.json.JSONObject[r4]
            r5[r6] = r10
            com.ss.android.downloadlib.addownload.market.MiuiMarketServiceImpl r4 = com.ss.android.downloadlib.addownload.market.MiuiMarketServiceImpl.INSTANCE
            org.json.JSONObject r4 = r4.queryMiuiContentResolver(r15)
            r5[r8] = r4
            org.json.JSONObject r10 = com.ss.android.downloadlib.utils.ToolUtils.mergeJson(r5)
        L4c:
            X.12VK r14 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkModel(r15, r14)
            com.ss.android.ad.applinksdk.model.AppLinkEventConfig r15 = com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateCommonAppLinkEventConfig(r15, r10)
            java.lang.Class<com.ss.android.download.api.runtime.IAdHostUIProvider> r4 = com.ss.android.download.api.runtime.IAdHostUIProvider.class
            java.lang.Object r10 = com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider.getInnerService(r4)
            com.ss.android.download.api.runtime.IAdHostUIProvider r10 = (com.ss.android.download.api.runtime.IAdHostUIProvider) r10
            com.ss.android.downloadlib.utils.TTDownloaderLogger r11 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r5 = com.ss.android.downloadlib.applink.AdMarketOpenProcessor.TAG
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "商店优化场景,使用调起SDK完成调起操作并发送埋点"
            r6.append(r4)
            org.json.JSONObject r4 = com.ss.android.downloadlib.utils.ToolUtils.generateAppLinkDataReport(r14, r15)
            r6.append(r4)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            java.lang.String r6 = "realDoOpenOptMarket"
            r11.innerLogD(r5, r6, r4)
            r4 = 0
            r5 = r17
            if (r2 != r8) goto La2
            if (r3 == r7) goto L82
            if (r3 != r8) goto La2
        L82:
            if (r9 == 0) goto L91
            goto L89
        L85:
            r2 = 1
            goto L34
        L87:
            r3 = -1
            goto L25
        L89:
            int r2 = r9.getToastBackup()     // Catch: java.lang.Exception -> Lc6
            if (r2 != r8) goto L91
            r7 = 1
            goto L92
        L91:
            r7 = 0
        L92:
            com.ss.android.downloadlib.DownloadDispatcher r2 = com.ss.android.downloadlib.DownloadDispatcher.getInstance()     // Catch: java.lang.Exception -> Lc6
            android.os.Handler r3 = r2.getMainHandler()     // Catch: java.lang.Exception -> Lc6
            X.11Zb r2 = new X.11Zb     // Catch: java.lang.Exception -> Lc6
            r2.<init>()     // Catch: java.lang.Exception -> Lc6
            r3.post(r2)     // Catch: java.lang.Exception -> Lc6
        La2:
            if (r9 == 0) goto Lb7
            int r2 = r9.getDisableDelayMarketJump()     // Catch: java.lang.Exception -> Lc6
            if (r2 != r8) goto Lb7
            X.12Vj r0 = X.C19808412Vj.LIZ     // Catch: java.lang.Exception -> Lc6
            r0.getClass()     // Catch: java.lang.Exception -> Lc6
            com.ss.android.ad.applinksdk.model.AppLinkResult r0 = X.C19808412Vj.LIZIZ(r13, r14, r15, r4)     // Catch: java.lang.Exception -> Lc6
            r5.onAppLinKResult(r0)     // Catch: java.lang.Exception -> Lc6
            return
        Lb7:
            com.ss.android.downloadlib.DownloadComponentManager r2 = com.ss.android.downloadlib.DownloadComponentManager.getInstance()     // Catch: java.lang.Exception -> Lc6
            com.ss.android.downloadlib.applink.AdMarketOpenProcessor$1 r11 = new com.ss.android.downloadlib.applink.AdMarketOpenProcessor$1     // Catch: java.lang.Exception -> Lc6
            r16 = r5
            r11.<init>()     // Catch: java.lang.Exception -> Lc6
            r2.submitScheduledTask(r11, r0)     // Catch: java.lang.Exception -> Lc6
            return
        Lc6:
            r3 = move-exception
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.dow1.applink.AdMarketOpenProcessor"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r6, r0, r2)
            com.ss.android.downloadlib.exception.TTDownloaderMonitor r2 = com.ss.android.downloadlib.exception.TTDownloaderMonitor.inst()
            java.lang.String r1 = "商店优化跳转调起过程中抛出了异常"
            r0 = 0
            r2.monitorException(r0, r3, r1)
            r5.onAppLinKResult(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.applink.AdMarketOpenProcessor.realDoOpenOptMarket(android.content.Context, com.ss.android.downloadlib.addownload.model.OpenAppResult, com.ss.android.downloadad.api.model.NativeDownloadModel, org.json.JSONObject, com.ss.android.downloadlib.applink.IDownloadMarketOptAppLinkCallback):void");
    }

    public OpenAppResult generateOpenAppBeforeResult(int i, int i2, JSONObject jSONObject, Intent intent, Uri uri, String str) {
        OpenAppResult openAppResult = new OpenAppResult();
        if (i > 0) {
            openAppResult.setType(i);
        }
        if (i2 > 0) {
            openAppResult.setMessage(i2);
        }
        if (jSONObject != null) {
            openAppResult.setExtJson(jSONObject);
        }
        if (intent != null) {
            openAppResult.setJumpIntent(intent);
        }
        if (uri != null && !TextUtils.isEmpty(uri.toString())) {
            openAppResult.setJumpOpenUrl(uri);
        }
        if (!TextUtils.isEmpty(str)) {
            openAppResult.setSource(str);
        }
        return openAppResult;
    }
}
