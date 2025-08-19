package com.ss.android.ugc.aweme.download.component_api;

import X.C13VK;
import X.C19590011dv;
import android.content.Context;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.download.component_api.listener.IAutoUnzipListener;
import java.util.List;

/* loaded from: classes35.dex */
public abstract class AbsDownloadTask {
    public final Context LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final String LJ;
    public String LJFF;
    public boolean LJI;
    public String LJII;
    public List<HttpHeader> LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public long LJIIJJI;
    public int LJIIL;
    public List<String> LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public boolean LJIJJ = true;
    public String LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public IDownloadListener LJJI;
    public IDownloadListener LJJIFFI;
    public IDownloadDepend LJJII;
    public boolean LJJIII;
    public boolean LJJIIJ;
    public DownloadScene LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public String LJJIJ;
    public IAutoUnzipListener LJJIJIIJI;
    public int LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public int LJJIJLIJ;
    public boolean LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public IDownloadListener mainThreadListener;

    public void LIZIZ(int i, C13VK c13vk, ListenerType listenerType) {
    }

    public AbsDownloadTask autoDeleteAfterFailed(boolean z) {
        return this;
    }

    public abstract int download();

    public abstract int download(DownloadScene downloadScene);

    public IDownloadListener getMainThreadListener() {
        return this.mainThreadListener;
    }

    public AbsDownloadTask LIZJ(List<String> list) {
        this.LJIILIIL = list;
        return this;
    }

    public AbsDownloadTask LIZLLL(String str) {
        this.LJIJ = str;
        return this;
    }

    public AbsDownloadTask LJ(C19590011dv c19590011dv) {
        this.LJJIFFI = c19590011dv;
        return this;
    }

    public AbsDownloadTask autoRemoveListener(boolean z) {
        this.LJJIJL = z;
        return this;
    }

    public AbsDownloadTask mainThreadListener(IDownloadListener iDownloadListener) {
        this.mainThreadListener = iDownloadListener;
        return this;
    }

    public AbsDownloadTask mimeType(String str) {
        this.LJIILL = str;
        return this;
    }

    public AbsDownloadTask monitorScene(String str) {
        this.LJIJJLI = str;
        return this;
    }

    public AbsDownloadTask name(String str) {
        this.LIZJ = str;
        return this;
    }

    public AbsDownloadTask needCheckPermissions(boolean z) {
        this.LJJIII = z;
        return this;
    }

    public AbsDownloadTask needCommonParams(boolean z) {
        this.LJIIIZ = z;
        return this;
    }

    public AbsDownloadTask onlyWifi(boolean z) {
        this.LJI = z;
        return this;
    }

    public AbsDownloadTask retryCount(int i) {
        this.LJIIJ = i;
        return this;
    }

    public AbsDownloadTask savePath(String str) {
        this.LJFF = str;
        return this;
    }

    public AbsDownloadTask setCacheLifeTimeMax(long j) {
        this.LJIIJJI = j;
        return this;
    }

    public AbsDownloadTask setUnzipListener(IAutoUnzipListener iAutoUnzipListener) {
        this.LJJIJIIJI = iAutoUnzipListener;
        return this;
    }

    public AbsDownloadTask showNotification(boolean z) {
        this.LJIILJJIL = z;
        return this;
    }

    public AbsDownloadTask subThreadListener(IDownloadListener iDownloadListener) {
        this.LJJI = iDownloadListener;
        return this;
    }

    public AbsDownloadTask taskPriority(int i) {
        this.LJJIJLIJ = i;
        return this;
    }

    public AbsDownloadTask(Context context, String str) {
        this.LIZ = context;
        this.LJ = str;
    }

    public AbsDownloadTask needUnzip(String str, boolean z, IAutoUnzipListener iAutoUnzipListener) {
        this.LJJIIZ = true;
        this.LJJIJ = str;
        this.LJJIIZI = z;
        this.LJJIJIIJI = iAutoUnzipListener;
        this.LJIJ = "";
        return this;
    }
}
