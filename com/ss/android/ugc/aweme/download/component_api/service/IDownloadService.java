package com.ss.android.ugc.aweme.download.component_api.service;

import X.C1239540iFh;
import X.InterfaceC19579511cE;
import android.content.Context;
import com.ss.android.ugc.aweme.ad.download.depend.DownloadConfigDepend;
import java.util.List;

/* loaded from: classes35.dex */
public interface IDownloadService extends IBaseDownloadService {
    void LIZ(C1239540iFh c1239540iFh);

    boolean LJ(int i);

    void LJI(Context context, InterfaceC19579511cE interfaceC19579511cE, DownloadConfigDepend downloadConfigDepend);

    void cancelAll(List<Integer> list);

    boolean isDownloading(int i);

    void pause(int i);

    void pauseAll(List<Integer> list);

    void resume(int i);
}
