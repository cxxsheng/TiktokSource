package com.ss.android.downloadlib.addownload.chain.intercept;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloadIntercept;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.android.downloadlib.applink.AdQuickAppOpenSubManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS87S0201000_39;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdQuickAppIntercept implements ITTDownloadIntercept {
    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public String getTag() {
        return "OPEN_QUICK_APP";
    }

    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public void doProcess(ITTDownloadIntercept.Chain chain, int i) throws JSONException {
        ITTDownloadIntercept.ChainInfo info = chain.getInfo();
        if (info != null) {
            RealChainInfo realChainInfo = (RealChainInfo) info;
            if (AdQuickAppOpenSubManager.getInstance().shouldOpenQuickApp(realChainInfo.getNativeDownloadModel().getModel(), realChainInfo.getDownloadInfo(), realChainInfo.getContext())) {
                tryOpenQuickApp(chain.getAppContext(), realChainInfo, chain, i);
                return;
            } else {
                chain.proceed(i);
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type com.ss.android.downloadlib.addownload.model.RealChainInfo");
    }

    private final void tryOpenQuickApp(Context context, RealChainInfo realChainInfo, ITTDownloadIntercept.Chain chain, int i) throws JSONException {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        tTDownloaderLogger.innerLogD(getTag(), "handleLink", "尝试执行调起快应用的操作");
        NativeDownloadModel nativeDownloadModel = realChainInfo.getNativeDownloadModel();
        if (!AdQuickAppOpenSubManager.getInstance().tryQuickAppOpen(realChainInfo.getClickType(), nativeDownloadModel.getModel(), context, nativeDownloadModel, new ALambdaS87S0201000_39(realChainInfo, chain, i, 4))) {
            ToolUtils.safePut(realChainInfo.getDownloadExtraInfo(), "quick_app_applink_failed_sign", 1);
            try {
                AdEventHandler.getInstance().sendUserEvent("bdal_quick_app_applink_failed", new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(realChainInfo.getDownloadExtraInfo())), nativeDownloadModel);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.cha5.int11.adq", "tropquiapp", "org/json/JSONException", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "发送快应用调起前置检查失败的埋点时，json解析错误");
                AdEventHandler.getInstance().sendUserEvent("bdal_quick_app_applink_failed", new JSONObject(), nativeDownloadModel);
            }
            chain.proceed(i);
            return;
        }
        tTDownloaderLogger.innerLogD(getTag(), "handleDownload", "下载请求已成功处理, 对该点击事件进行拦截");
    }
}
