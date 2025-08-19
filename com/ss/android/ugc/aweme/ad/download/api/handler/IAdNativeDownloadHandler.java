package com.ss.android.ugc.aweme.ad.download.api.handler;

import X.AbstractC19577011bp;
import X.AbstractC19577611bv;
import X.AbstractC19578111c0;
import X.InterfaceC19773912Ic;
import android.content.Context;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes35.dex */
public interface IAdNativeDownloadHandler {
    void cancel(int i);

    void cancelAll(List<Integer> list);

    AdDownloadModel createDownloadModel(Context context, AwemeRawAd awemeRawAd, boolean z, String str);

    IAppDownloadEventHandler getAppDownloadEventHandler();

    InterfaceC19773912Ic getDownloadDepend();

    int getDownloadId(String str);

    int getDownloadId(String str, String str2);

    DownloadInfo getDownloadInfo(int i);

    DownloadInfo getDownloadInfo(String str);

    DownloadInfo getDownloadInfo(String str, String str2);

    AbsDownloadTask getDownloadTask(int i);

    ITTDownloader getITTDownloader();

    AbstractC19577611bv getPageLifeMonitor(int i);

    TTDownloader getTTDownloader();

    AbstractC19577011bp getViewLifeMonitor(int i);

    AdWebViewDownloadManager getWebViewDownloadManager();

    void init(Context context);

    void pause(int i);

    void pauseAll(List<Integer> list);

    void restart(int i);

    void resume(int i);

    void setAppDownloadEventHandler(IAppDownloadEventHandler iAppDownloadEventHandler);

    void startInstall(int i);

    @Deprecated(message = "not compatible with bpea downloader")
    AbstractC19578111c0 with(String str);

    AbstractC19578111c0 with(String str, Object obj);
}
