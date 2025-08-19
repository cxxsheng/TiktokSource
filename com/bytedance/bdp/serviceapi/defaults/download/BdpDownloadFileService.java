package com.bytedance.bdp.serviceapi.defaults.download;

import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpDownloadFileService extends IBdpService {
    void cancelDownload(int i);

    int downloadFile(BdpDownloadFileTask bdpDownloadFileTask, BdpDownloadFileListener bdpDownloadFileListener);
}
