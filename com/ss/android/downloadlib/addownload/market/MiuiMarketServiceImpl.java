package com.ss.android.downloadlib.addownload.market;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class MiuiMarketServiceImpl implements IMiuiMarketService {
    public static boolean isRegistered;
    public static final MiuiMarketServiceImpl INSTANCE = new MiuiMarketServiceImpl();
    public static MiuiMarketDownloadReceiver mMiuiMarketDownloadReceiver = new MiuiMarketDownloadReceiver();

    public final void tryDelayUnRegisterBroadcast() {
        JSONObject tTDownloaderAdSettings;
        JSONObject jSONObjectOptJSONObject;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class, null);
        long jOptLong = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        if (iAdSDKSettingsProvider != null && (tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings()) != null && (jSONObjectOptJSONObject = tTDownloaderAdSettings.optJSONObject("ad")) != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("miui_broadcast_unregister_delay_time_millis", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.market.MiuiMarketServiceImpl.tryDelayUnRegisterBroadcast.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiuiMarketServiceImpl.INSTANCE.unRegisterMiuiBroadcast();
            }
        }, jOptLong);
    }

    @Override // com.ss.android.downloadlib.addownload.market.IMiuiMarketService
    public void registerMiuiBroadcast() {
        TTDownloadSettingsModel tTDownloadSettingsModel;
        if (!isRegistered && (tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get()) != null && tTDownloadSettingsModel.getEnableMiuiMarketDownloadListenerOpt() == 1) {
            TTDownloaderLogger.INSTANCE.innerLogD("MiuiMarketServiceImpl", "registerMiuiBroadcast", "开启小米商店转化状态同步开关，允许对广播进行注册");
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(GlobalInfo.getContext(), mMiuiMarketDownloadReceiver, new IntentFilter("com.xiaomi.market.DIRECT_MAIL_STATUS"));
                isRegistered = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mar10.MiuiMarketServiceImpl", "registerMiuiBroadcast", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("注册广播时出现异常:");
                sb.append(e.getMessage());
                tTDownloaderLogger.innerLogE("MiuiMarketServiceImpl", "registerMiuiBroadcast", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.ss.android.downloadlib.addownload.market.IMiuiMarketService
    public void unRegisterMiuiBroadcast() {
        if (isRegistered) {
            Context context = GlobalInfo.getContext();
            if (context != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, mMiuiMarketDownloadReceiver);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mar10.MiuiMarketServiceImpl", "unRegisterMiuiBroadcast", "java/lang/Exception", ProfileManager.VERSION);
                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("对广播解注册时出现异常");
                    sb.append(e.getMessage());
                    tTDownloaderLogger.innerLogE("MiuiMarketServiceImpl", "unRegisterMiuiBroadcast", StringBuilderCache.release(sb));
                    return;
                }
            }
            isRegistered = false;
            TTDownloaderLogger.INSTANCE.innerLogD("MiuiMarketServiceImpl", "unRegisterMiuiBroadcast", "转化流程结束，尝试对广播进行解注册");
        }
    }

    public final boolean needUnRegisterMiuiBroadcast(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null || nativeDownloadModel.getInstallScene() != 4 || !RomUtils.isMiui()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.downloadlib.addownload.market.IMiuiMarketService
    public JSONObject queryMiuiContentResolver(NativeDownloadModel nativeDownloadModel) throws JSONException {
        Context context;
        TTDownloadSettingsModel tTDownloadSettingsModel;
        ArrayList parcelableArrayList;
        int i;
        String string = null;
        if (nativeDownloadModel != null && (context = GlobalInfo.getContext()) != null && (tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get()) != null) {
            boolean z = true;
            if (tTDownloadSettingsModel.getEnableMiuiMarketDownloadListenerOpt() == 1) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("packageNames", CollectionsKt__CollectionsKt.arrayListOf(nativeDownloadModel.getPackageName()));
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                    tTDownloaderLogger.innerLogD("MiuiMarketServiceImpl", "queryMiuiContentResolver", "尝试通过contentResolver主动向小米商店查询转化状态");
                    Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context.getContentResolver(), Uri.parse("content://com.xiaomi.market.provider.DirectMailProvider/status"), "queryDownloadStatus", null, bundle);
                    if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
                        parcelableArrayList = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getParcelableArrayList("packageNames");
                    } else {
                        parcelableArrayList = null;
                    }
                    if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        JSONObject jSONObjectGenerateCommonInfoForQuery = generateCommonInfoForQuery(nativeDownloadModel.getPackageName(), -1, -1, System.currentTimeMillis() - jCurrentTimeMillis, nativeDownloadModel);
                        AdEventHandler.getInstance().sendUserEvent("bdal_miui_market_query_convert_status_success", jSONObjectGenerateCommonInfoForQuery, nativeDownloadModel);
                        return jSONObjectGenerateCommonInfoForQuery;
                    }
                    Iterator it = parcelableArrayList.iterator();
                    if (!it.hasNext()) {
                        return null;
                    }
                    Bundle bundle2 = (Bundle) it.next();
                    if (bundle2 != null) {
                        string = bundle2.getString("packageName");
                    }
                    int i2 = -1;
                    if (bundle2 != null) {
                        i = bundle2.getInt("status");
                    } else {
                        i = -1;
                    }
                    if (bundle2 != null) {
                        i2 = bundle2.getInt("progress");
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("查询成功,包名为");
                    sb.append(string);
                    sb.append(",当前状态为");
                    sb.append(i);
                    sb.append(",当前进度为");
                    sb.append(i2);
                    sb.append(",总体耗时为");
                    sb.append(jCurrentTimeMillis2);
                    tTDownloaderLogger.innerLogD("MiuiMarketServiceImpl", "queryMiuiContentResolver", StringBuilderCache.release(sb));
                    JSONObject jSONObjectGenerateCommonInfoForQuery2 = INSTANCE.generateCommonInfoForQuery(string, i, i2, jCurrentTimeMillis2, nativeDownloadModel);
                    AdEventHandler.getInstance().sendUserEvent("bdal_miui_market_query_convert_status_success", jSONObjectGenerateCommonInfoForQuery2, nativeDownloadModel);
                    return jSONObjectGenerateCommonInfoForQuery2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mar10.MiuiMarketServiceImpl", "queryMiuiContentResolver", "java/lang/Exception", ProfileManager.VERSION);
                    TTDownloaderLogger.INSTANCE.innerLogE("MiuiMarketServiceImpl", "queryMiuiContentResolver", "查询应用状态出现异常" + e.getMessage());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("miui_market_query_result", 2);
                    return jSONObject;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.json.JSONObject generateCommonInfoForQuery(java.lang.String r6, int r7, int r8, long r9, com.ss.android.downloadad.api.model.NativeDownloadModel r11) throws org.json.JSONException {
        /*
            r5 = this;
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r0 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "miui_market_query_result"
            r3.putOpt(r0, r2)
            java.lang.String r0 = "miui_market_download_real_package_name"
            r3.putOpt(r0, r6)
            java.lang.String r1 = "miui_market_query_timestamp"
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            r3.putOpt(r1, r0)
            java.lang.String r4 = "miui_market_download_status_code"
            r0 = -1
            if (r7 == r0) goto L5b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r3.putOpt(r4, r0)
        L29:
            if (r8 < 0) goto L41
            r0 = 100
            if (r0 < r8) goto L41
            java.lang.String r1 = "miui_market_download_percent"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r3.putOpt(r1, r0)
            r0 = 3003(0xbbb, float:4.208E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.putOpt(r4, r0)
        L41:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L58
            if (r11 == 0) goto L59
            java.lang.String r0 = r11.getPackageName()
        L4d:
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 == 0) goto L58
            java.lang.String r0 = "miui_market_package_name_error_sign"
            r3.putOpt(r0, r2)
        L58:
            return r3
        L59:
            r0 = 0
            goto L4d
        L5b:
            if (r8 != r0) goto L29
            r0 = 3000(0xbb8, float:4.204E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.putOpt(r4, r0)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.market.MiuiMarketServiceImpl.generateCommonInfoForQuery(java.lang.String, int, int, long, com.ss.android.downloadad.api.model.NativeDownloadModel):org.json.JSONObject");
    }
}
