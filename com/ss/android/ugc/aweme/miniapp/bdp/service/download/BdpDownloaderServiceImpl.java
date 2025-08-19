package com.ss.android.ugc.aweme.miniapp.bdp.service.download;

import X.InterfaceC19778512Jw;
import com.bytedance.bdp.app.miniapp.appdownloader.downloader.BdpDownloaderService;

/* loaded from: classes35.dex */
public final class BdpDownloaderServiceImpl implements BdpDownloaderService {
    @Override // com.bytedance.bdp.app.miniapp.appdownloader.downloader.BdpDownloaderService
    public final InterfaceC19778512Jw createDefaultDownloader() {
        return new BdpDownloaderImpl();
    }
}
