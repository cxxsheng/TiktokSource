package com.ss.android.ugc.aweme.download.component_api.service;

import X.AbstractC19577011bp;
import X.AbstractC19577611bv;
import X.C1239540iFh;
import X.InterfaceC19579511cE;
import android.content.Context;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ad.download.depend.DownloadConfigDepend;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import java.util.List;

/* loaded from: classes35.dex */
public class DownloadServiceDefaultImpl implements IDownloadService {
    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void LIZ(C1239540iFh c1239540iFh) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final boolean LJ(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void LJI(Context context, InterfaceC19579511cE interfaceC19579511cE, DownloadConfigDepend downloadConfigDepend) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void cancel(int i) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void cancelAll(List<Integer> list) {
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

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577011bp getViewLifeMonitor(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final boolean isDownloading(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void pause(int i) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void pauseAll(List<Integer> list) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void restart(int i) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void resume(int i) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask with(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask with(String str, Object obj) {
        return null;
    }
}
