package com.ss.android.downloadlib.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdNetworkProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.IMiuiMarketDownloadCallback;
import com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager;
import com.ss.android.downloadlib.addownload.compliance.AppStoreComplianceManager;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResult;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResultCache;
import com.ss.android.downloadlib.addownload.compliance.EventSender;
import com.ss.android.downloadlib.applink.AdMarketOpenProcessor;
import com.ss.android.downloadlib.applink.IDownloadMarketOptCallback;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.socialbase.appdownloader.util.DecryptUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadMarketOptNetworkHelper {
    public static final String TAG = "DownloadMarketOptNetworkHelper";
    public final AtomicInteger deepLinkApiRetryPostCount;

    public static class SingleTonHolder {
        public static DownloadMarketOptNetworkHelper INSTANCE = new DownloadMarketOptNetworkHelper();
    }

    public static DownloadMarketOptNetworkHelper getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public DownloadMarketOptNetworkHelper() {
        this.deepLinkApiRetryPostCount = new AtomicInteger(0);
    }

    public String getMarketBaseUrl() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (this.deepLinkApiRetryPostCount.get() < 3) {
            str = "https://apps.bytesfield.com";
        } else {
            str = "https://apps.bytesfield-b.com";
        }
        sb.append(str);
        sb.append("/customer/api/app/deep_link");
        return StringBuilderCache.release(sb);
    }

    private void toastMessageWhenAdpDialogUnShown(final String str) {
        final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                if (iAdHostUIProvider2 != null) {
                    iAdHostUIProvider2.showToast(6, GlobalInfo.getContext(), null, str, null, 0);
                }
            }
        });
    }

    public void sendMiuiNewMarketErrorEvent(int i, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_miui_market_fail_code", Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadMarketOptNetworkHelper", "sendMiuiNewMarketErrorEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUserEvent("bdal_get_miui_market_compliance_error", jSONObject, nativeDownloadModel);
    }

    public void sendMiuiNewMarketForWebErrorEvent(int i, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_miui_market_fail_code", Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadMarketOptNetworkHelper", "sendMiuiNewMarketForWebErrorEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUserEvent("bdal_get_miui_market_compliance_error_web", jSONObject, nativeDownloadModel);
    }

    public void parseMarketResponseForWeb(NativeDownloadModel nativeDownloadModel, String str, IMiuiMarketDownloadCallback iMiuiMarketDownloadCallback) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            sendMiuiNewMarketForWebErrorEvent(BuildConfig.VERSION_CODE, nativeDownloadModel);
            iMiuiMarketDownloadCallback.onFailed();
            return;
        }
        ComplianceResult complianceResultFromJson = ComplianceResult.fromJson(str);
        AppStoreComplianceManager.getInstance().setAppStorePermit(nativeDownloadModel, complianceResultFromJson.getAppstorePermit());
        AppStoreComplianceManager.getInstance().setMarketOnlineStatus(nativeDownloadModel, complianceResultFromJson.getMarketOnlineStatus());
        if (complianceResultFromJson.getCode() != 0) {
            sendMiuiNewMarketForWebErrorEvent(503, nativeDownloadModel);
            iMiuiMarketDownloadCallback.onFailed();
        } else if (TextUtils.isEmpty(complianceResultFromJson.getMarketDeepLink())) {
            sendMiuiNewMarketForWebErrorEvent(505, nativeDownloadModel);
            iMiuiMarketDownloadCallback.onFailed();
        } else {
            iMiuiMarketDownloadCallback.onSuccess(complianceResultFromJson.getMarketDeepLink());
        }
    }

    private void parseMarketResponse(NativeDownloadModel nativeDownloadModel, String str, IMiuiMarketDownloadCallback iMiuiMarketDownloadCallback) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (TextUtils.isEmpty(str)) {
                sendMiuiNewMarketErrorEvent(404, nativeDownloadModel);
                iMiuiMarketDownloadCallback.onFailed();
                return;
            }
            this.deepLinkApiRetryPostCount.set(0);
            ComplianceResult complianceResultFromJson = ComplianceResult.fromJson(str);
            complianceResultFromJson.setId(nativeDownloadModel.getId());
            long requestDuration = AdLpComplianceManager.getInstance().getRequestDuration(nativeDownloadModel);
            complianceResultFromJson.setRequestDuration(requestDuration);
            jSONObject.putOpt("download_miui_market_request_duration", Long.valueOf(requestDuration));
            ComplianceResultCache.getInstance().putComplianceResult(nativeDownloadModel.getDownloadUrl(), complianceResultFromJson);
            if (complianceResultFromJson.getCode() != 0) {
                sendMiuiNewMarketErrorEvent(403, nativeDownloadModel);
                iMiuiMarketDownloadCallback.onFailed();
            } else if (TextUtils.isEmpty(complianceResultFromJson.getMarketDeepLink())) {
                sendMiuiNewMarketErrorEvent(405, nativeDownloadModel);
                iMiuiMarketDownloadCallback.onFailed();
            } else {
                iMiuiMarketDownloadCallback.onSuccess(complianceResultFromJson.getMarketDeepLink());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadMarketOptNetworkHelper", "parseMarketResponse", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "DownloadMiuiMarketHelper parseResponse");
        }
    }

    public void parseHuaweiMarketOptResponse(AdMarketOpenProcessor adMarketOpenProcessor, String str, Context context, NativeDownloadModel nativeDownloadModel, IDownloadMarketOptCallback iDownloadMarketOptCallback) throws JSONException {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.deepLinkApiRetryPostCount.set(0);
                JSONObject jSONObject = new JSONObject();
                String strOptString = new JSONObject(str).optString("hw_app_id");
                jSONObject.putOpt("market_opt_network_response", new JSONObject(str));
                if (!TextUtils.isEmpty(strOptString)) {
                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                    String str2 = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("成功获取到了当前包名应用在华为应用商店的appId为:");
                    sb.append(strOptString);
                    tTDownloaderLogger.innerLogD(str2, "parseHwAppId", StringBuilderCache.release(sb));
                    jSONObject.putOpt("market_opt_hw_market_app_id", strOptString);
                    if (!strOptString.matches("^C\\d+$")) {
                        tTDownloaderLogger.innerLogD(str2, "parseHwAppId", "当前获取到的appId格式不匹配,不执行优化逻辑");
                        iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 28, jSONObject, null, null, "am_hr3"));
                        return;
                    }
                    tTDownloaderLogger.innerLogD(str2, "parseHwAppId", "当前获取的appId格式匹配,继续执行优化逻辑");
                    String strOptString2 = DownloadSettingUtils.getSetting(nativeDownloadModel).optString("s");
                    String strDecrypt = DecryptUtils.decrypt(DownloadSettingUtils.getSetting(nativeDownloadModel).optString("bz"), strOptString2);
                    String strDecrypt2 = DecryptUtils.decrypt(DownloadSettingUtils.getSetting(nativeDownloadModel).optString("ca"), strOptString2);
                    Object objDecrypt = DecryptUtils.decrypt(DownloadSettingUtils.getSetting(nativeDownloadModel).optString("cb"), strOptString2);
                    String strDecrypt3 = DecryptUtils.decrypt(DownloadSettingUtils.getSetting(nativeDownloadModel).optString("ce"), strOptString2);
                    try {
                        String strDecrypt4 = DecryptUtils.decrypt(DownloadSettingUtils.getSetting(nativeDownloadModel).optString("cf"), strOptString2);
                        jSONObject.putOpt("bz", strDecrypt);
                        jSONObject.putOpt("ca", strDecrypt2);
                        jSONObject.putOpt("cb", objDecrypt);
                        jSONObject.putOpt("ce", strDecrypt3);
                        jSONObject.putOpt("cf", strDecrypt4);
                        Uri.Builder builder = new Uri.Builder();
                        builder.scheme("hiapplink").authority("com.huawei.appmarket");
                        if (!TextUtils.isEmpty(strDecrypt) && !TextUtils.isEmpty(strDecrypt3) && !TextUtils.isEmpty(strDecrypt2) && !TextUtils.isEmpty(strDecrypt4)) {
                            tTDownloaderLogger.innerLogD(str2, "parseHwAppId", "settings已下发所有的必要信息,尝试构建优化的Uri");
                            builder.appendQueryParameter(strDecrypt, strOptString);
                            builder.appendQueryParameter(strDecrypt3, "share");
                            builder.appendQueryParameter(strDecrypt2, strDecrypt4);
                            Uri uriBuild = builder.build();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("构造出的优化Uri为");
                            sb2.append(uriBuild);
                            tTDownloaderLogger.innerLogD(str2, "parseHwAppId", StringBuilderCache.release(sb2));
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(ToolUtils.jointIgnoreInterceptInMarketScheme(uriBuild));
                            intent.putExtra("start_only_for_android", true);
                            String marketPackageName = RomUtils.getMarketPackageName();
                            if (ToolUtils.isInstalledApp(context, marketPackageName)) {
                                intent.setPackage(marketPackageName);
                            }
                            intent.addFlags(335544320);
                            iDownloadMarketOptCallback.onSuccess(adMarketOpenProcessor.generateOpenAppBeforeResult(10, 0, jSONObject, intent, uriBuild, "am_hr3"));
                            return;
                        }
                        tTDownloaderLogger.innerLogD(str2, "parseHwAppId", "settings下发的必要信息不全，不走优化逻辑");
                        iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 26, jSONObject, null, null, "am_hr3"));
                        return;
                    } catch (JSONException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadMarketOptNetworkHelper", "parseHuaweiMarketOptResponse", "org/json/JSONException", ProfileManager.VERSION);
                        TTDownloaderMonitor.inst().monitorException(false, e, "华为商店优化策略解析接口返回值出现异常,不执行优化策略");
                        iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 32, null, null, null, "am_hr3"));
                        return;
                    }
                }
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseHwAppId", "解析得到的appId为空,不执行优化策略");
                iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 27, jSONObject, null, null, "am_hr3"));
                return;
            }
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseHwAppId", "接口返回内容为空，不执行优化策略");
            iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 30, null, null, null, "am_hr3"));
        } catch (JSONException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:133)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:238)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:145)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:123)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:101)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:70)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:116)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0133: INVOKE 
      (r1 I:com.ss.android.downloadlib.applink.IDownloadMarketOptCallback)
      (r0 I:com.ss.android.downloadlib.addownload.model.OpenAppResult)
     INTERFACE call: com.ss.android.downloadlib.applink.IDownloadMarketOptCallback.onFailed(com.ss.android.downloadlib.addownload.model.OpenAppResult):void A[MD:(com.ss.android.downloadlib.addownload.model.OpenAppResult):void (m)] (LINE:84345139), block:B:21:0x0113 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x012c: MOVE (r4 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:84345132), block:B:21:0x0113 */
    public void parseMiuiMarketOptResponse(AdMarketOpenProcessor adMarketOpenProcessor, Context context, NativeDownloadModel nativeDownloadModel, String str, IDownloadMarketOptCallback iDownloadMarketOptCallback) throws JSONException {
        AdMarketOpenProcessor adMarketOpenProcessor2;
        IDownloadMarketOptCallback iDownloadMarketOptCallbackOnFailed;
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str)) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseMiuiMarketOptResponse", "接口返回内容为空，不执行优化策略");
                iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 30, null, null, null, "am_miui_new"));
                return;
            }
            this.deepLinkApiRetryPostCount.set(0);
            ComplianceResult complianceResultFromJson = ComplianceResult.fromJson(str);
            complianceResultFromJson.setId(nativeDownloadModel.getId());
            long requestDuration = AdLpComplianceManager.getInstance().getRequestDuration(nativeDownloadModel);
            complianceResultFromJson.setRequestDuration(requestDuration);
            jSONObject.putOpt("download_miui_market_request_duration", Long.valueOf(requestDuration));
            jSONObject.putOpt("download_market_opt_network_response", str);
            ComplianceResultCache.getInstance().putComplianceResult(nativeDownloadModel.getDownloadUrl(), complianceResultFromJson);
            if (complianceResultFromJson.getCode() != 0) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseMiuiMarketOptResponse", "服务端接口返回值的结果不是成功");
                sendMiuiNewMarketErrorEvent(403, nativeDownloadModel);
                iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 33, jSONObject, null, null, "am_miui_new"));
                return;
            }
            if (TextUtils.isEmpty(complianceResultFromJson.getMarketDeepLink())) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseMiuiMarketOptResponse", "没有从网络接口的返回值中获取到跳转链接");
                sendMiuiNewMarketErrorEvent(405, nativeDownloadModel);
                iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 29, jSONObject, null, null, "am_miui_new"));
                return;
            }
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("成功获取到小米商店2.0的跳转链接为:");
            sb.append(complianceResultFromJson.getMarketDeepLink());
            tTDownloaderLogger.innerLogD(str2, "parseMiuiMarketOptResponse", StringBuilderCache.release(sb));
            Intent intent = new Intent("android.intent.action.VIEW");
            Uri uri = Uri.parse(complianceResultFromJson.getMarketDeepLink());
            intent.setData(ToolUtils.jointIgnoreInterceptInMarketScheme(uri));
            intent.putExtra("start_only_for_android", true);
            String marketPackageName = RomUtils.getMarketPackageName();
            if (ToolUtils.isInstalledApp(context, marketPackageName)) {
                intent.setPackage(marketPackageName);
            }
            intent.addFlags(335544320);
            iDownloadMarketOptCallback.onSuccess(adMarketOpenProcessor.generateOpenAppBeforeResult(10, 0, jSONObject, intent, uri, "am_miui_new"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadMarketOptNetworkHelper", "parseMiuiMarketOptResponse", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "DownloadMiuiMarketHelper parseResponse");
            iDownloadMarketOptCallbackOnFailed.onFailed(adMarketOpenProcessor2.generateOpenAppBeforeResult(11, 32, jSONObject, null, null, "am_miui_new"));
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r8v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:133)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:238)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r8v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:145)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:123)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:101)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:70)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:116)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0126: INVOKE 
      (r1 I:com.ss.android.downloadlib.applink.IDownloadMarketOptCallback)
      (r0 I:com.ss.android.downloadlib.addownload.model.OpenAppResult)
     INTERFACE call: com.ss.android.downloadlib.applink.IDownloadMarketOptCallback.onFailed(com.ss.android.downloadlib.addownload.model.OpenAppResult):void A[MD:(com.ss.android.downloadlib.addownload.model.OpenAppResult):void (m)] (LINE:84345126), block:B:21:0x0104 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x011f: MOVE (r12 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:84345119), block:B:21:0x0104 */
    public void parseMiuiMarketOptResponseForWeb(AdMarketOpenProcessor adMarketOpenProcessor, Context context, NativeDownloadModel nativeDownloadModel, String str, IDownloadMarketOptCallback iDownloadMarketOptCallback) throws JSONException {
        AdMarketOpenProcessor adMarketOpenProcessor2;
        IDownloadMarketOptCallback iDownloadMarketOptCallbackOnFailed;
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str)) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseMiuiMarketOptResponseForWeb", "接口返回内容为空，不执行优化策略");
                sendMiuiNewMarketForWebErrorEvent(BuildConfig.VERSION_CODE, nativeDownloadModel);
                iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 30, null, null, null, "am_miui_new_web"));
                return;
            }
            ComplianceResult complianceResultFromJson = ComplianceResult.fromJson(str);
            AppStoreComplianceManager.getInstance().setAppStorePermit(nativeDownloadModel, complianceResultFromJson.getAppstorePermit());
            AppStoreComplianceManager.getInstance().setMarketOnlineStatus(nativeDownloadModel, complianceResultFromJson.getMarketOnlineStatus());
            jSONObject.putOpt("download_market_opt_network_response", str);
            if (complianceResultFromJson.getCode() != 0) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseMiuiMarketOptResponseForWeb", "服务端接口返回值的结果不是成功");
                sendMiuiNewMarketForWebErrorEvent(503, nativeDownloadModel);
                iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 33, jSONObject, null, null, "am_miui_new_web"));
                return;
            }
            if (TextUtils.isEmpty(complianceResultFromJson.getMarketDeepLink())) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseMiuiMarketOptResponseForWeb", "没有从网络接口的返回值中获取到跳转链接");
                sendMiuiNewMarketForWebErrorEvent(505, nativeDownloadModel);
                iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 29, jSONObject, null, null, "am_miui_new_web"));
                return;
            }
            String marketDeepLink = complianceResultFromJson.getMarketDeepLink();
            jSONObject.putOpt("download_miui_market_deeplink", marketDeepLink);
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("成功获取到小米商店2.0的跳转链接为:");
            sb.append(marketDeepLink);
            tTDownloaderLogger.innerLogD(str2, "parseMiuiMarketOptResponseForWeb", StringBuilderCache.release(sb));
            Intent intent = new Intent("android.intent.action.VIEW");
            Uri uri = Uri.parse(marketDeepLink);
            intent.setData(ToolUtils.jointIgnoreInterceptInMarketScheme(uri));
            intent.putExtra("start_only_for_android", true);
            String marketPackageName = RomUtils.getMarketPackageName();
            if (ToolUtils.isInstalledApp(context, marketPackageName)) {
                intent.setPackage(marketPackageName);
            }
            intent.addFlags(335544320);
            iDownloadMarketOptCallback.onSuccess(adMarketOpenProcessor.generateOpenAppBeforeResult(10, 0, jSONObject, intent, uri, "am_miui_new_web"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadMarketOptNetworkHelper", "parseMiuiMarketOptResponseForWeb", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "DownloadMiuiMarketHelper parseResponse");
            iDownloadMarketOptCallbackOnFailed.onFailed(adMarketOpenProcessor2.generateOpenAppBeforeResult(11, 32, jSONObject, null, null, "am_miui_new_web"));
        }
    }

    private void postMiuiMarketComplianceDataForWeb(final NativeDownloadModel nativeDownloadModel, String str, byte[] bArr, final Context context, final IMiuiMarketDownloadCallback iMiuiMarketDownloadCallback, IAdNetworkProvider iAdNetworkProvider) {
        iAdNetworkProvider.postBody(str, bArr, "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper.4
            @Override // com.ss.android.download.api.config.IHttpCallback
            public void onResponse(String str2) throws JSONException {
                DownloadMarketOptNetworkHelper.this.parseMarketResponseForWeb(nativeDownloadModel, str2, iMiuiMarketDownloadCallback);
            }

            @Override // com.ss.android.download.api.config.IHttpCallback
            public void onError(Throwable th) throws JSONException {
                AppStoreComplianceManager.getInstance().setAppStorePermit(nativeDownloadModel, 0);
                AdLpComplianceManager.getInstance().requestComplianceData(nativeDownloadModel, context);
                DownloadMarketOptNetworkHelper.this.sendMiuiNewMarketForWebErrorEvent(502, nativeDownloadModel);
            }
        });
    }

    public void postMiuiMarketOptForWebComplianceData(final AdMarketOpenProcessor adMarketOpenProcessor, final Context context, final NativeDownloadModel nativeDownloadModel, final String str, final byte[] bArr, final IDownloadMarketOptCallback iDownloadMarketOptCallback) {
        final IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        if (iAdNetworkProvider == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
            sendMiuiNewMarketForWebErrorEvent(501, nativeDownloadModel);
            iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 34, null, null, null, "am_miui_new_web"));
            return;
        }
        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                iAdNetworkProvider.postBody(str, bArr, "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper.3.1
                    @Override // com.ss.android.download.api.config.IHttpCallback
                    public void onResponse(String str2) throws JSONException {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        DownloadMarketOptNetworkHelper.this.parseMiuiMarketOptResponseForWeb(adMarketOpenProcessor, context, nativeDownloadModel, str2, iDownloadMarketOptCallback);
                    }

                    @Override // com.ss.android.download.api.config.IHttpCallback
                    public void onError(Throwable th) throws JSONException {
                        TTDownloaderMonitor.inst().monitorException(false, th, "第三方落地页场景访问服务端接口抛出异常");
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        DownloadMarketOptNetworkHelper.this.sendMiuiNewMarketForWebErrorEvent(502, nativeDownloadModel);
                        AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                        iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 32, null, null, null, "am_miui_new_web"));
                    }
                });
            }
        });
    }

    public void postHuaweiMarketOptComplianceData(final AdMarketOpenProcessor adMarketOpenProcessor, final Context context, final NativeDownloadModel nativeDownloadModel, final String str, final String str2, final byte[] bArr, final IDownloadMarketOptCallback iDownloadMarketOptCallback) {
        final IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        if (iAdNetworkProvider == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
            iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 34, null, null, null, "am_hr3"));
        } else {
            DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    iAdNetworkProvider.postBody(str2, bArr, "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper.1.1
                        @Override // com.ss.android.download.api.config.IHttpCallback
                        public void onError(Throwable th) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            DownloadMarketOptNetworkHelper.this.retryOptMarketRequest(adMarketOpenProcessor, context, nativeDownloadModel, str, str2, bArr, 2, iDownloadMarketOptCallback, "am_hr3");
                        }

                        @Override // com.ss.android.download.api.config.IHttpCallback
                        public void onResponse(String str3) throws JSONException {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            DownloadMarketOptNetworkHelper.this.parseHuaweiMarketOptResponse(adMarketOpenProcessor, str3, context, nativeDownloadModel, iDownloadMarketOptCallback);
                        }
                    });
                }
            });
        }
    }

    public void postMiuiMarketOptComplianceData(final AdMarketOpenProcessor adMarketOpenProcessor, final Context context, final NativeDownloadModel nativeDownloadModel, final String str, final String str2, final byte[] bArr, final IDownloadMarketOptCallback iDownloadMarketOptCallback) {
        final IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        if (iAdNetworkProvider == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
            sendMiuiNewMarketErrorEvent(401, nativeDownloadModel);
            iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 34, null, null, null, "am_miui_new"));
            return;
        }
        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                iAdNetworkProvider.postBody(str2, bArr, "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.utils.DownloadMarketOptNetworkHelper.2.1
                    @Override // com.ss.android.download.api.config.IHttpCallback
                    public void onError(Throwable th) {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        DownloadMarketOptNetworkHelper.this.retryOptMarketRequest(adMarketOpenProcessor, context, nativeDownloadModel, str, str2, bArr, 3, iDownloadMarketOptCallback, "am_miui_new");
                    }

                    @Override // com.ss.android.download.api.config.IHttpCallback
                    public void onResponse(String str3) throws JSONException {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        DownloadMarketOptNetworkHelper.this.parseMiuiMarketOptResponse(adMarketOpenProcessor, context, nativeDownloadModel, str3, iDownloadMarketOptCallback);
                    }
                });
            }
        });
    }

    public void retryOptMarketRequest(AdMarketOpenProcessor adMarketOpenProcessor, Context context, NativeDownloadModel nativeDownloadModel, String str, String str2, byte[] bArr, int i, IDownloadMarketOptCallback iDownloadMarketOptCallback, String str3) {
        if (this.deepLinkApiRetryPostCount.get() < 6) {
            this.deepLinkApiRetryPostCount.incrementAndGet();
            if (i == 2) {
                if (!TextUtils.isEmpty(str) && iDownloadMarketOptCallback != null) {
                    postHuaweiMarketOptComplianceData(adMarketOpenProcessor, context, nativeDownloadModel, str, str2, bArr, iDownloadMarketOptCallback);
                    return;
                }
            } else if (i == 3 && iDownloadMarketOptCallback != null) {
                postMiuiMarketOptComplianceData(adMarketOpenProcessor, context, nativeDownloadModel, str, str2, bArr, iDownloadMarketOptCallback);
                return;
            }
            TTDownloaderMonitor.inst().monitorException(false, null, "缺少必要数据，商店优化场景重试逻辑失败");
            return;
        }
        toastMessageWhenAdpDialogUnShown("当前网络不佳，请稍后再试");
        this.deepLinkApiRetryPostCount.set(0);
        if (i == 3) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "retryOptMarketRequest", "小米商店优化2.0，超过重试次数网络请求依然没有成功");
        } else if (i == 2) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "retryOptMarketRequest", "华为优化功能，超过重试次数网络请求依然没有成功");
        }
        EventSender.sendErrorEvent(107, nativeDownloadModel.getId());
        iDownloadMarketOptCallback.onFailed(adMarketOpenProcessor.generateOpenAppBeforeResult(11, 31, null, null, null, str3));
    }
}
