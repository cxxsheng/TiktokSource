package com.ss.android.ugc.aweme.feed.opt;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.feed.ILoadDownloadModelInfo;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class LoadDownloadModelInfoImpl implements ILoadDownloadModelInfo {
    public static volatile LoadDownloadModelInfoImpl LIZ;

    public static LoadDownloadModelInfoImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LoadDownloadModelInfoImpl.class) {
                if (LIZ == null) {
                    LIZ = new LoadDownloadModelInfoImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.ILoadDownloadModelInfo
    public final String LIZ() {
        JSONObject downloadModelInfo;
        IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
        if (iAdAppDownloadServiceLJIIL != null && (downloadModelInfo = iAdAppDownloadServiceLJIIL.getTTDownloader().getDownloadModelInfo()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadModelInfo);
        }
        return "";
    }
}
