package com.ss.android.ugc.aweme.ad.download.api;

import X.AbstractC19578111c0;
import X.InterfaceC19773912Ic;
import android.content.Context;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAdAppDownloadService extends IBaseDownloadService {
    void LIZJ(DownloadModel downloadModel, int i);

    AdDownloadModel LJIIIZ(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6);

    ITTDownloader LJIIJ();

    AdDownloadModel createDownloadModel(Context context, AwemeRawAd awemeRawAd);

    InterfaceC19773912Ic getDownloadDepend();

    TTDownloader getTTDownloader();

    AdWebViewDownloadManager getWebViewDownloadManager();

    void init(Context context);

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    AbstractC19578111c0 with(String str);
}
