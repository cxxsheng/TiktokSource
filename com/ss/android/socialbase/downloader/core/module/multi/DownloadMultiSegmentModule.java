package com.ss.android.socialbase.downloader.core.module.multi;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.RunStatus;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadMultiSegmentException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.segment.Segment;
import com.ss.android.socialbase.downloader.segment.SegmentDispatcher;
import com.ss.android.socialbase.downloader.segment.SegmentStrategy;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadMultiSegmentModule extends BaseDownloadNetworkModule {
    public SegmentDispatcher mSegmentDispatcher;

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void cancel() {
        SegmentDispatcher segmentDispatcher = this.mSegmentDispatcher;
        if (segmentDispatcher != null) {
            segmentDispatcher.cancel();
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void pause() {
        SegmentDispatcher segmentDispatcher = this.mSegmentDispatcher;
        if (segmentDispatcher != null) {
            segmentDispatcher.pause();
        }
    }

    private void doDownload() throws DownloadMultiSegmentException {
        if (this.mDownloadInfo.isExpiredRedownload() || this.mDownloadInfo.getChunkCount() != 1 || this.mDownloadInfo.getThrottleNetSpeed() > 0 || !this.mCommonParams.mEnableSegmentDownload) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = this.mSetting.optJSONObject("segment_config");
        List<Segment> segments = this.mDownloadCache.getSegments(this.mDownloadInfo.getId());
        if (this.mDownloadInfo.getCurBytes() > 0) {
            if (segments != null && !segments.isEmpty()) {
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
            } else {
                return;
            }
        } else if (jSONObjectOptJSONObject == null) {
            return;
        }
        this.mSegmentDispatcher = new SegmentDispatcher(this.mDownloadTask, this.mDownloadInfo, SegmentStrategy.from(jSONObjectOptJSONObject), this);
        if (checkTaskFinishByUser()) {
            if (Logger.debugScene(this.mDownloadInfo)) {
                Logger.taskDebug("DownloadMultiSegmentModule", this.mDownloadInfo, "downloadSegments", "Stopped by user");
            }
            if (this.mCommonParams.mRunStatus == RunStatus.RUN_STATUS_CANCELED) {
                this.mSegmentDispatcher.cancel();
                return;
            } else {
                this.mSegmentDispatcher.pause();
                return;
            }
        }
        this.mCommonParams.mHasRunNetworkModule = true;
        try {
            this.mSegmentDispatcher.downloadSegments(segments);
        } catch (BaseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.mul11.DownloadMultiSegmentModule", "doDownload", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
            throw new DownloadMultiSegmentException(e.getErrorCode(), e.getErrorMessage());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.mul11.DownloadMultiSegmentModule", "doDownload", "java/lang/Throwable", ProfileManager.VERSION);
            throw new DownloadMultiSegmentException(1000, th.getMessage());
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws DownloadMultiSegmentException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadMultiSegmentModule", this.mDownloadInfo, "proceed", "Run");
        }
        if (!hasRunNetworkProceed(iDownloadModuleChain, false) && !checkTaskFinishByUser()) {
            doDownload();
            iDownloadModuleChain.proceed();
        }
    }

    private void handleResponseCodeError(String str, String str2) throws JSONException, BaseException {
        this.mDownloadCache.removeSegments(this.mDownloadInfo.getId());
        DownloadUtils.deleteAllDownloadFiles(this.mDownloadInfo);
        this.mDownloadInfo.resetDataForEtagEndure(str);
        this.mDownloadCache.updateDownloadInfo(this.mDownloadInfo);
        throw new BaseException(1089, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x017c A[Catch: all -> 0x0318, BaseException -> 0x032a, TryCatch #3 {BaseException -> 0x032a, all -> 0x0318, blocks: (B:14:0x008a, B:15:0x00a6, B:17:0x00aa, B:19:0x00b7, B:20:0x00bc, B:23:0x00cf, B:25:0x00d5, B:28:0x00de, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:42:0x0145, B:43:0x015c, B:40:0x0117, B:41:0x0144, B:44:0x015d, B:45:0x0166, B:49:0x016d, B:50:0x0172, B:52:0x017c, B:54:0x018a, B:55:0x019f, B:57:0x01a5, B:59:0x01b1, B:60:0x01c6, B:62:0x01d0, B:75:0x0219, B:77:0x0225, B:79:0x022f, B:81:0x0239, B:82:0x023e, B:91:0x0285, B:93:0x028f, B:95:0x029a, B:97:0x02a4, B:98:0x02c9, B:99:0x02ca, B:101:0x02d2, B:103:0x02de, B:104:0x02e7, B:64:0x01da, B:66:0x01e4, B:68:0x01ee, B:70:0x01f8, B:72:0x0208, B:74:0x0212, B:85:0x0245, B:105:0x02e8, B:106:0x0315, B:86:0x0256, B:88:0x0260, B:89:0x0277), top: B:119:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01da A[Catch: all -> 0x0318, BaseException -> 0x032a, TryCatch #3 {BaseException -> 0x032a, all -> 0x0318, blocks: (B:14:0x008a, B:15:0x00a6, B:17:0x00aa, B:19:0x00b7, B:20:0x00bc, B:23:0x00cf, B:25:0x00d5, B:28:0x00de, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:42:0x0145, B:43:0x015c, B:40:0x0117, B:41:0x0144, B:44:0x015d, B:45:0x0166, B:49:0x016d, B:50:0x0172, B:52:0x017c, B:54:0x018a, B:55:0x019f, B:57:0x01a5, B:59:0x01b1, B:60:0x01c6, B:62:0x01d0, B:75:0x0219, B:77:0x0225, B:79:0x022f, B:81:0x0239, B:82:0x023e, B:91:0x0285, B:93:0x028f, B:95:0x029a, B:97:0x02a4, B:98:0x02c9, B:99:0x02ca, B:101:0x02d2, B:103:0x02de, B:104:0x02e7, B:64:0x01da, B:66:0x01e4, B:68:0x01ee, B:70:0x01f8, B:72:0x0208, B:74:0x0212, B:85:0x0245, B:105:0x02e8, B:106:0x0315, B:86:0x0256, B:88:0x0260, B:89:0x0277), top: B:119:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0277 A[Catch: all -> 0x0318, BaseException -> 0x032a, TryCatch #3 {BaseException -> 0x032a, all -> 0x0318, blocks: (B:14:0x008a, B:15:0x00a6, B:17:0x00aa, B:19:0x00b7, B:20:0x00bc, B:23:0x00cf, B:25:0x00d5, B:28:0x00de, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:42:0x0145, B:43:0x015c, B:40:0x0117, B:41:0x0144, B:44:0x015d, B:45:0x0166, B:49:0x016d, B:50:0x0172, B:52:0x017c, B:54:0x018a, B:55:0x019f, B:57:0x01a5, B:59:0x01b1, B:60:0x01c6, B:62:0x01d0, B:75:0x0219, B:77:0x0225, B:79:0x022f, B:81:0x0239, B:82:0x023e, B:91:0x0285, B:93:0x028f, B:95:0x029a, B:97:0x02a4, B:98:0x02c9, B:99:0x02ca, B:101:0x02d2, B:103:0x02de, B:104:0x02e7, B:64:0x01da, B:66:0x01e4, B:68:0x01ee, B:70:0x01f8, B:72:0x0208, B:74:0x0212, B:85:0x0245, B:105:0x02e8, B:106:0x0315, B:86:0x0256, B:88:0x0260, B:89:0x0277), top: B:119:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0285 A[Catch: all -> 0x0318, BaseException -> 0x032a, TryCatch #3 {BaseException -> 0x032a, all -> 0x0318, blocks: (B:14:0x008a, B:15:0x00a6, B:17:0x00aa, B:19:0x00b7, B:20:0x00bc, B:23:0x00cf, B:25:0x00d5, B:28:0x00de, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:42:0x0145, B:43:0x015c, B:40:0x0117, B:41:0x0144, B:44:0x015d, B:45:0x0166, B:49:0x016d, B:50:0x0172, B:52:0x017c, B:54:0x018a, B:55:0x019f, B:57:0x01a5, B:59:0x01b1, B:60:0x01c6, B:62:0x01d0, B:75:0x0219, B:77:0x0225, B:79:0x022f, B:81:0x0239, B:82:0x023e, B:91:0x0285, B:93:0x028f, B:95:0x029a, B:97:0x02a4, B:98:0x02c9, B:99:0x02ca, B:101:0x02d2, B:103:0x02de, B:104:0x02e7, B:64:0x01da, B:66:0x01e4, B:68:0x01ee, B:70:0x01f8, B:72:0x0208, B:74:0x0212, B:85:0x0245, B:105:0x02e8, B:106:0x0315, B:86:0x0256, B:88:0x0260, B:89:0x0277), top: B:119:0x008a }] */
    @Override // com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule, com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleFirstConnection(java.lang.String r29, com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection r30, long r31) throws com.ss.android.socialbase.downloader.exception.BaseException {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.core.module.multi.DownloadMultiSegmentModule.handleFirstConnection(java.lang.String, com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection, long):void");
    }

    private boolean isResponseCodeError(int i, String str, String str2, boolean z, boolean z2) {
        if (i == 412) {
            return true;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !str.equals(str2) && (z || z2)) {
            return true;
        }
        if ((i == 201 || i == 416) && this.mDownloadInfo.getCurBytes() > 0) {
            return true;
        }
        return false;
    }
}
