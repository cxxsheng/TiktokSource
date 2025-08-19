package com.ss.android.ugc.aweme.ad.download;

import X.AbstractC19577011bp;
import X.AbstractC19577611bv;
import X.AbstractC19578111c0;
import X.InterfaceC19773912Ic;
import android.content.Context;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppDownloadServiceDefaultImpl implements IAdAppDownloadService {
    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final void LIZJ(DownloadModel downloadModel, int i) {
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final AdDownloadModel LJIIIZ(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final ITTDownloader LJIIJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void cancel(int i) {
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final AdDownloadModel createDownloadModel(Context context, AwemeRawAd awemeRawAd) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final InterfaceC19773912Ic getDownloadDepend() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final int getDownloadId(String str, String str2) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(String str, String str2) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask getDownloadTask(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577611bv getPageLifeMonitor(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final TTDownloader getTTDownloader() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577011bp getViewLifeMonitor(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final AdWebViewDownloadManager getWebViewDownloadManager() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final void init(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void restart(int i) {
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService, com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19578111c0 with(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final /* bridge */ /* synthetic */ AbsDownloadTask with(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask with(String str, Object obj) {
        return null;
    }
}
