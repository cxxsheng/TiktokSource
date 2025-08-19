package com.ss.android.downloadlib.addownload.market;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class MiuiMarketDownloadReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;
    public final String tag = "MiuiMarketDownloadReceiver";

    public void com_ss_android_downloadlib_addownload_market_MiuiMarketDownloadReceiver_fork_by_transmit_onReceive(Context context, Intent intent) throws JSONException {
        com_ss_android_downloadlib_addownload_market_MiuiMarketDownloadReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_android_downloadlib_addownload_market_MiuiMarketDownloadReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final String getTag() {
        return this.tag;
    }

    public void com_ss_android_downloadlib_addownload_market_MiuiMarketDownloadReceiver__onReceive$___twin___(Context context, Intent intent) throws JSONException {
        Integer numValueOf;
        if (context != null && intent != null && TextUtils.equals(intent.getAction(), "com.xiaomi.market.DIRECT_MAIL_STATUS")) {
            Bundle extras = intent.getExtras();
            String string = null;
            if (extras != null) {
                numValueOf = Integer.valueOf(extras.getInt("statusCode"));
                string = extras.getString("packageName");
            } else {
                numValueOf = null;
            }
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = this.tag;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("接收到小米商店的广播,包名为");
            sb.append(string);
            sb.append(",对应的转化状态为");
            sb.append(numValueOf);
            tTDownloaderLogger.innerLogD(str, "onReceive", StringBuilderCache.release(sb));
            handleMiuiBroadcast(string, numValueOf);
        }
    }

    private final void handleMiuiBroadcast(final String str, Integer num) throws JSONException {
        NativeDownloadModel nativeModelByPkg;
        if (str != null && num != null) {
            num.intValue();
            if (!TextUtils.isEmpty(str)) {
                nativeModelByPkg = ModelManager.getInstance().getNativeModelByPkg(str);
            } else {
                nativeModelByPkg = null;
            }
            if (num.intValue() != 1001 && num.intValue() != 1004 && num.intValue() != 1005) {
                if (num.intValue() == 3001) {
                    TTDownloaderLogger.INSTANCE.innerLogD(this.tag, "handleMiuiBroadcast", "用户在商店内开始下载");
                    AdEventHandler.getInstance().sendUserEvent("bdal_miui_market_download_start", generateCommonInfo(str, num.intValue(), nativeModelByPkg), nativeModelByPkg);
                    AdEventHandler.getInstance().sendEvent("embeded_ad", "download_start_from_market", nativeModelByPkg);
                    return;
                }
                if (num.intValue() == 3002) {
                    TTDownloaderLogger.INSTANCE.innerLogD(this.tag, "handleMiuiBroadcast", "当前任务下载完成");
                    AdEventHandler.getInstance().sendUserEvent("bdal_miui_market_download_finish", generateCommonInfo(str, num.intValue(), nativeModelByPkg), nativeModelByPkg);
                    AdEventHandler.getInstance().sendEvent("embeded_ad", "download_finish_from_market", nativeModelByPkg);
                    return;
                }
                if (num.intValue() == 3007) {
                    TTDownloaderLogger.INSTANCE.innerLogD(this.tag, "handleMiuiBroadcast", "当前任务开始安装");
                    AdEventHandler.getInstance().sendEvent("embeded_ad", "install_start_from_market", nativeModelByPkg);
                    return;
                }
                if (num.intValue() == 3008) {
                    TTDownloaderLogger.INSTANCE.innerLogD(this.tag, "handleMiuiBroadcast", "当前任务安装完成");
                    AdEventHandler.getInstance().sendUserEvent("bdal_miui_market_install_finish", generateCommonInfo(str, num.intValue(), nativeModelByPkg), nativeModelByPkg);
                    AdEventHandler.getInstance().sendEvent("embeded_ad", "install_finish_from_market", nativeModelByPkg);
                    TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
                    if (nativeModelByPkg != null && !nativeModelByPkg.hasSendInstallFinish.get() && tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableSendInstallFinishByMiuiMarketBroadcast() == 1) {
                        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.market.MiuiMarketDownloadReceiver.handleMiuiBroadcast.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AdDownloadCompletedEventHandlerImpl.getInstance().onAppInstalled(str, 4);
                            }
                        });
                        return;
                    }
                    return;
                }
                if (num.intValue() == 5001) {
                    TTDownloaderLogger.INSTANCE.innerLogD(this.tag, "handleMiuiBroadcast", "用户在商店详情页内调起了应用");
                    AdEventHandler.getInstance().sendUserEvent("bdal_miui_market_deeplink_success", generateCommonInfo(str, num.intValue(), nativeModelByPkg), nativeModelByPkg);
                    AdEventHandler.getInstance().sendEvent("embeded_ad", "open_success_from_market", nativeModelByPkg);
                    return;
                }
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str2 = this.tag;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("返回预期之外的状态码数据");
                sb.append(num);
                sb.append("，不进行处理");
                tTDownloaderLogger.innerLogE(str2, "handleMiuiBroadcast", StringBuilderCache.release(sb));
                return;
            }
            TTDownloaderLogger.INSTANCE.innerLogD(this.tag, "handleMiuiBroadcast", "前置检查失败，未能成功开始下载");
            AdEventHandler.getInstance().sendUserEvent("bdal_miui_market_check_failed", generateCommonInfo(str, num.intValue(), nativeModelByPkg), nativeModelByPkg);
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("error_code", num);
            AdEventHandler.getInstance().sendEvent("embeded_ad", "check_failed_from_market", jSONObject, nativeModelByPkg);
        }
    }

    public static void com_ss_android_downloadlib_addownload_market_MiuiMarketDownloadReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(MiuiMarketDownloadReceiver miuiMarketDownloadReceiver, Context context, Intent intent) throws JSONException {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_ss_android_downloadlib_addownload_market_MiuiMarketDownloadReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(miuiMarketDownloadReceiver, context, intent);
    }

    private final JSONObject generateCommonInfo(String str, int i, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("miui_market_download_status_code", Integer.valueOf(i));
        jSONObject.putOpt("miui_market_download_real_package_name", str);
        if (nativeDownloadModel == null) {
            jSONObject.putOpt("miui_market_package_name_error_sign", 1);
        }
        return jSONObject;
    }

    public static void com_ss_android_downloadlib_addownload_market_MiuiMarketDownloadReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(MiuiMarketDownloadReceiver miuiMarketDownloadReceiver, Context context, Intent intent) throws JSONException {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        miuiMarketDownloadReceiver.com_ss_android_downloadlib_addownload_market_MiuiMarketDownloadReceiver__onReceive$___twin___(context, intent);
    }
}
