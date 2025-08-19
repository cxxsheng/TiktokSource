package com.ss.android.socialbase.downloader.core.module.normal;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.core.DownloadSingleResponseHandler;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import java.util.List;

/* loaded from: classes35.dex */
public class DownloadSingleSegmentModule extends BaseDownloadNetworkModule {
    public DownloadSingleResponseHandler mDownloadResponseHandler;
    public IDownloadHttpConnection mHttpConnection;

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void cancel() {
        DownloadSingleResponseHandler downloadSingleResponseHandler = this.mDownloadResponseHandler;
        if (downloadSingleResponseHandler != null) {
            downloadSingleResponseHandler.cancel();
        } else {
            closeConnection(this.mHttpConnection);
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void pause() {
        DownloadSingleResponseHandler downloadSingleResponseHandler = this.mDownloadResponseHandler;
        if (downloadSingleResponseHandler != null) {
            downloadSingleResponseHandler.pause();
        } else {
            closeConnection(this.mHttpConnection);
        }
    }

    private void doDownload() {
        String connectionUrl = this.mDownloadInfo.getConnectionUrl();
        long firstOffset = DownloadHelper.getFirstOffset(this.mDownloadInfo);
        int iOptInt = this.mSetting.optInt("verify_response_pre_file_length");
        if (iOptInt > 0 && iOptInt < DownloadConstants.TTNET_DEFAULT_BUFFER_SIZE) {
            long j = iOptInt;
            if (firstOffset > j) {
                this.mDownloadInfo.setVerifyCurBytes(firstOffset);
                firstOffset -= j;
                this.mDownloadInfo.setCurBytes(firstOffset);
            }
        }
        long startOffset = this.mDownloadInfo.getStartOffset() + firstOffset;
        List<HttpHeader> listBuildRequestHeader = buildRequestHeader(startOffset, this.mDownloadInfo.getEndOffset(), true);
        this.mCommonParams.mFailoverStrategy.handleHeader(listBuildRequestHeader);
        this.mDownloadInfo.setHttpRequestHeader(listBuildRequestHeader.toString());
        this.mHttpConnection = sendRequest(connectionUrl, listBuildRequestHeader, startOffset);
        if (checkTaskFinishByUser()) {
            return;
        }
        handleResponseHeader(connectionUrl, firstOffset, this.mHttpConnection);
        long totalBytes = this.mDownloadInfo.getTotalBytes();
        checkMaxBytes(totalBytes, this.mDownloadInfo.getMaxBytes());
        if (checkTaskFinishByUser()) {
            return;
        }
        DownloadSingleResponseHandler downloadSingleResponseHandler = new DownloadSingleResponseHandler(this.mCommonParams, this.mHttpConnection, startOffset, totalBytes - firstOffset, this);
        this.mDownloadResponseHandler = downloadSingleResponseHandler;
        downloadSingleResponseHandler.handleResponse();
    }

    @Override // com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadSingleSegmentModule", this.mDownloadInfo, "proceed", "Run");
        }
        if (!hasRunNetworkProceed(iDownloadModuleChain, true) && !checkTaskFinishByUser()) {
            try {
                doDownload();
                closeConnection(this.mHttpConnection);
                iDownloadModuleChain.proceed();
            } catch (Throwable th) {
                closeConnection(this.mHttpConnection);
                throw th;
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void setThrottleNetSpeed(long j, int i) {
        if (DownloadSetting.obtain(this.mDownloadInfo.getId()).optInt(DownloadSettingKeys.USE_DEFAULT_THROTTLE_SPEED, 1) != 1) {
            IDownloadHttpConnection iDownloadHttpConnection = this.mHttpConnection;
            if (iDownloadHttpConnection != null && (iDownloadHttpConnection instanceof AbsDownloadHttpConnection)) {
                try {
                    ((AbsDownloadHttpConnection) iDownloadHttpConnection).setThrottleNetSpeedWhenRunning(j);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.nor.DownloadSingleSegmentModule", "sethr9net1spe1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return;
                }
            }
            return;
        }
        DownloadSingleResponseHandler downloadSingleResponseHandler = this.mDownloadResponseHandler;
        if (downloadSingleResponseHandler != null) {
            downloadSingleResponseHandler.setThrottleNetSpeed(j, i);
        }
    }
}
