package com.ss.android.downloadlib.addownload.chain.tools;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.ComplianceDataItem;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadHelper;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.android.downloadlib.applink.MarketOnlineStatusChecker;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TTDownloadBusinessTool {
    public static final TTDownloadBusinessTool INSTANCE = new TTDownloadBusinessTool();
    public static final String tag = "TTDownloadBusinessTool";

    public final String getTag() {
        return tag;
    }

    public final boolean checkDownloadManagementCallScene(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel.getCallScene() != 9 && nativeDownloadModel.getCallScene() != 10) {
            return false;
        }
        return true;
    }

    private final boolean isOrderDownload(AdDownloadModel adDownloadModel) {
        if (adDownloadModel != null && !TextUtils.isEmpty(adDownloadModel.getLogExtra())) {
            try {
                if (new JSONObject(adDownloadModel.getLogExtra()).optInt("external_action") == 173) {
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.cha5.t.TTDownloadBusinessTool", "isOrderDownload", "java/lang/Exception", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(e, "external_action did not get");
            }
        }
        return false;
    }

    public final boolean needHandleOrderDownload(RealChainInfo realChainInfo) {
        if (realChainInfo.getClickType() == 1 || !DownloadInsideHelper.isOrderDownload(realChainInfo.getNativeDownloadModel().getModel())) {
            return false;
        }
        AdDownloadModel model = realChainInfo.getNativeDownloadModel().getModel();
        Intrinsics.checkExpressionValueIsNotNull(model, "chainInfo.nativeDownloadModel.model");
        if (model.isOrderAndShelved()) {
            return false;
        }
        return true;
    }

    public final boolean needBeginDownload(RealChainInfo realChainInfo) {
        DownloadInfo downloadInfo = realChainInfo.getDownloadInfo();
        if (downloadInfo == null || ((downloadInfo.getStatus() == -3 && downloadInfo.getCurBytes() <= 0) || downloadInfo.getStatus() == 0 || downloadInfo.getStatus() == -4)) {
            return true;
        }
        try {
            if (DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName())) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.cha5.t.TTDownloadBusinessTool", "neebegdow", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogD(tag, "needBeginDownload", "出现异常，无法判断是否需要开始下载");
            return false;
        }
    }

    public final boolean needOpenWeb(RealChainInfo realChainInfo) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class, null);
        if (realChainInfo.isNormalScene() && realChainInfo.getNativeDownloadModel().getDownloadMode() == 4) {
            TTDownloaderLogger.INSTANCE.innerLogD(tag, "needOpenWeb", "广告本身的配置需要跳落地页");
            return true;
        }
        if (realChainInfo.isNormalScene() && realChainInfo.getNativeDownloadModel().isAd() && !realChainInfo.getNativeDownloadModel().hasShowPkgInfo() && DownloadSettingUtils.getSetting(realChainInfo.getNativeDownloadModel().getModel()).optInt("disable_feed_download") == 1 && realChainInfo.getNativeDownloadModel().getDownloadMode() == 0) {
            TTDownloaderLogger.INSTANCE.innerLogD(tag, "needOpenWeb", "外卡，未披露五要素，命中强管控开关需要跳落地页");
            return true;
        }
        if (realChainInfo.isNormalScene() && realChainInfo.getNativeDownloadModel().getDownloadMode() == 2 && iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_smartisan_market", 1) == 1 && RomUtils.isSmartisan()) {
            TTDownloaderLogger.INSTANCE.innerLogD(tag, "needOpenWeb", "锤子手机的适配");
            return true;
        }
        if (realChainInfo.isNormalScene() && realChainInfo.getNativeDownloadModel().isAd() && DownloadHelper.isMarketDownloadAd(realChainInfo.getNativeDownloadModel().getController(), realChainInfo.getNativeDownloadModel().getComplianceItem())) {
            ComplianceDataItem complianceItem = realChainInfo.getNativeDownloadModel().getComplianceItem();
            Intrinsics.checkExpressionValueIsNotNull(complianceItem, "chainInfo.nativeDownloadModel.complianceItem");
            if (!MarketOnlineStatusChecker.isApkInMarket(complianceItem.getMarketOnlineStatus())) {
                TTDownloaderLogger.INSTANCE.innerLogD(tag, "shouldOpenWeb", "非落地页场景，商店直投类广告但应用未在应用商店上架，切换到渠道包下载");
                return true;
            }
            return false;
        }
        return false;
    }

    public final Boolean needSendClickEvent(RealChainInfo realChainInfo) {
        int clickType = realChainInfo.getClickType();
        if (clickType != 1) {
            if (clickType != 2) {
                return null;
            }
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = tag;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleDownload id:");
            AdDownloadModel model = realChainInfo.getNativeDownloadModel().getModel();
            Intrinsics.checkExpressionValueIsNotNull(model, "chainInfo.nativeDownloadModel.model");
            sb.append(model.getId());
            sb.append(",tryPerformButtonClick");
            tTDownloaderLogger.innerLogD(str, "doProcess", StringBuilderCache.release(sb));
            if (DownloadSettingUtils.getSetting(realChainInfo.getNativeDownloadModel()).optInt("fix_lp_send_extra_click_event", 0) == 1) {
                return Boolean.valueOf(realChainInfo.isNormalScene());
            }
            return Boolean.TRUE;
        }
        TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
        String str2 = tag;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleDownload id:");
        AdDownloadModel model2 = realChainInfo.getNativeDownloadModel().getModel();
        Intrinsics.checkExpressionValueIsNotNull(model2, "chainInfo.nativeDownloadModel.model");
        sb2.append(model2.getId());
        sb2.append(",tryPerformItemClick");
        tTDownloaderLogger2.innerLogD(str2, "doProcess", StringBuilderCache.release(sb2));
        return Boolean.TRUE;
    }
}
