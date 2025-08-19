package com.ss.android.downloadlib.addownload.chain.intercept;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloadIntercept;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdInstalledAppIntercept implements ITTDownloadIntercept {
    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public String getTag() {
        return "INSTALLED_APP";
    }

    private final void onOpenAppFailed(RealChainInfo realChainInfo, NativeDownloadModel nativeDownloadModel) {
        TTDownloaderLogger.INSTANCE.innerLogD(getTag(), "handleDownload", "调起失败, 但是该场景不继续执行点击逻辑");
        try {
            AdEventHandler.getInstance().sendUserEvent("bdal_applink_final_failed", new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(realChainInfo.getDownloadExtraInfo())), nativeDownloadModel);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.cha5.int11.adi1", "oopappfai", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "发送调起失败用户侧埋点时json解析失败");
            AdEventHandler.getInstance().sendUserEvent("bdal_applink_final_failed", new JSONObject(), nativeDownloadModel);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    @Override // com.ss.android.download.api.ITTDownloadIntercept
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void doProcess(com.ss.android.download.api.ITTDownloadIntercept.Chain r5, int r6) {
        /*
            r4 = this;
            com.ss.android.download.api.ITTDownloadIntercept$ChainInfo r3 = r5.getInfo()
            if (r3 == 0) goto L3e
            com.ss.android.downloadlib.addownload.model.RealChainInfo r3 = (com.ss.android.downloadlib.addownload.model.RealChainInfo) r3
            com.ss.android.downloadad.api.model.NativeDownloadModel r2 = r3.getNativeDownloadModel()
            boolean r0 = com.ss.android.downloadlib.utils.ToolUtils.isInstalledApp(r2)
            if (r0 == 0) goto L3a
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r0 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE
            java.lang.Object r0 = r0.get()
            com.ss.android.download.api.settings.TTDownloadSettingsModel r0 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r0
            if (r0 == 0) goto L38
            int r1 = r0.getEnableCheckMarketSign()
            r0 = 1
            if (r1 != r0) goto L38
        L23:
            r2.setCheckMarketSign(r0)
            com.ss.android.downloadlib.applink.AdInstalledAppOpenSubManager r1 = com.ss.android.downloadlib.applink.AdInstalledAppOpenSubManager.getInstance()
            android.content.Context r0 = r5.getAppContext()
            boolean r0 = r1.tryAppLink(r2, r0)
            if (r0 != 0) goto L37
            r4.onOpenAppFailed(r3, r2)
        L37:
            return
        L38:
            r0 = 0
            goto L23
        L3a:
            r5.proceed(r6)
            return
        L3e:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.downloadlib.addownload.model.RealChainInfo"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.chain.intercept.AdInstalledAppIntercept.doProcess(com.ss.android.download.api.ITTDownloadIntercept$Chain, int):void");
    }
}
