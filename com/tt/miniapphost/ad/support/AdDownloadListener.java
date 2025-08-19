package com.tt.miniapphost.ad.support;

import android.content.Context;
import com.ss.android.excitingvideo.IDownloadStatus;
import com.ss.android.excitingvideo.model.AdDownloadInfo;
import com.ss.android.excitingvideo.model.BaseAd;
import com.tt.miniapphost.ad.ipc.AdIpcDownloadListener;
import com.tt.miniapphost.ad.ipc.AdIpcDownloadModel;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class AdDownloadListener extends AbsAdDownloadListener {
    @Override // com.tt.miniapphost.ad.support.AbsAdDownloadListener
    public AdIpcDownloadListener castAdIpcDownloadListener(final IDownloadStatus iDownloadStatus) {
        return new AdIpcDownloadListener() { // from class: com.tt.miniapphost.ad.support.AdDownloadListener.1
            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadStart() {
                IDownloadStatus iDownloadStatus2 = iDownloadStatus;
                if (iDownloadStatus2 != null) {
                    iDownloadStatus2.onDownloadStart();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onIdle() {
                IDownloadStatus iDownloadStatus2 = iDownloadStatus;
                if (iDownloadStatus2 != null) {
                    iDownloadStatus2.onIdle();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadFailed(AdIpcDownloadModel adIpcDownloadModel) {
                IDownloadStatus iDownloadStatus2 = iDownloadStatus;
                if (iDownloadStatus2 != null) {
                    iDownloadStatus2.onFail(AdDownloadListener.this.castAdDownloadInfo(adIpcDownloadModel));
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadFinished(AdIpcDownloadModel adIpcDownloadModel) {
                IDownloadStatus iDownloadStatus2 = iDownloadStatus;
                if (iDownloadStatus2 != null) {
                    iDownloadStatus2.onFinish(AdDownloadListener.this.castAdDownloadInfo(adIpcDownloadModel));
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onInstalled(AdIpcDownloadModel adIpcDownloadModel) {
                IDownloadStatus iDownloadStatus2 = iDownloadStatus;
                if (iDownloadStatus2 != null) {
                    iDownloadStatus2.onInstalled(AdDownloadListener.this.castAdDownloadInfo(adIpcDownloadModel));
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadActive(AdIpcDownloadModel adIpcDownloadModel, int i) {
                IDownloadStatus iDownloadStatus2 = iDownloadStatus;
                if (iDownloadStatus2 != null) {
                    iDownloadStatus2.onDownloading(AdDownloadListener.this.castAdDownloadInfo(adIpcDownloadModel));
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadPaused(AdIpcDownloadModel adIpcDownloadModel, int i) {
                IDownloadStatus iDownloadStatus2 = iDownloadStatus;
                if (iDownloadStatus2 != null) {
                    iDownloadStatus2.onPause(AdDownloadListener.this.castAdDownloadInfo(adIpcDownloadModel));
                }
            }
        };
    }

    public AdDownloadInfo castAdDownloadInfo(AdIpcDownloadModel adIpcDownloadModel) {
        long j = adIpcDownloadModel.currentBytes;
        return new AdDownloadInfo(j, Math.max(adIpcDownloadModel.totalBytes, Math.max(j, 1L)));
    }

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public void download(Context context, String str, BaseAd baseAd) throws JSONException {
        adDownload(context, str, baseAd);
    }
}
