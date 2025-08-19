package com.ss.android.ugc.gamora;

import X.C518030KDe;
import X.C542480L9f;
import X.C542500L9h;
import X.InterfaceC730810Seq;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.musicprovider.util.RunOnThreadKt;
import com.ss.android.vesdk.VEFileDownloader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS125S0110000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VEFileDownloadListenerWrapper implements InterfaceC730810Seq {
    public final String LIZ;
    public final VEFileDownloader LIZIZ;
    public final C542500L9h LIZJ;
    public final List<VEFileDownloadListener> LIZLLL;
    public volatile boolean LJ;
    public volatile MutableLiveData<Integer> LJFF;
    public volatile MutableLiveData<Integer> LJI;
    public volatile C518030KDe LJII;

    public final int LIZIZ(int i) {
        if (this.LJ) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return this.LIZIZ.getBufferTimeWithTimestamp(i);
    }

    public final void LIZ(VEFileDownloadListener vEFileDownloadListener) {
        if (vEFileDownloadListener != null) {
            synchronized (this.LIZLLL) {
                ((ArrayList) this.LIZLLL).add(vEFileDownloadListener);
                if (this.LJ) {
                    vEFileDownloadListener.onFinished(this.LIZ);
                }
                C518030KDe c518030KDe = this.LJII;
                if (c518030KDe != null) {
                    vEFileDownloadListener.onError(c518030KDe.LIZ, c518030KDe.LIZIZ, c518030KDe.LIZJ, c518030KDe.LIZLLL);
                }
            }
        }
    }

    @Override // X.InterfaceC730810Seq
    public final void onConnected(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConnected ");
        sb.append(str);
        C542480L9f.LIZJ(StringBuilderCache.release(sb));
        synchronized (this.LIZLLL) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                ((VEFileDownloadListener) it.next()).onConnected(str);
            }
        }
    }

    @Override // X.InterfaceC730810Seq
    public final void onFinished(String str) {
        this.LJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFinished ");
        sb.append(str);
        C542480L9f.LIZJ(StringBuilderCache.release(sb));
        synchronized (this.LIZLLL) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                ((VEFileDownloadListener) it.next()).onFinished(str);
            }
        }
    }

    @Override // X.InterfaceC730810Seq
    public final void onOpenResult(String str, boolean z) {
        RunOnThreadKt.LIZ(new ALambdaS125S0110000_12(this, z, 5));
    }

    @Override // X.InterfaceC730810Seq
    public final void onProgress(String str, float f) {
        synchronized (this.LIZLLL) {
            Iterator<VEFileDownloadListener> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().onProgress(str, f);
            }
        }
    }

    public VEFileDownloadListenerWrapper(String url, VEFileDownloader downloader, C542500L9h c542500L9h) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        this.LIZ = url;
        this.LIZIZ = downloader;
        this.LIZJ = c542500L9h;
        this.LIZLLL = new ArrayList();
        this.LJFF = new MutableLiveData<>(0);
        this.LJI = new MutableLiveData<>(0);
    }

    @Override // X.InterfaceC730810Seq
    public final void onError(String str, int i, int i2, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError() called with: url = ");
        sb.append(str);
        sb.append(", errorCode = ");
        sb.append(i);
        sb.append(", ext = ");
        sb.append(i2);
        sb.append(", msg = ");
        sb.append(str2);
        C542480L9f.LIZJ(StringBuilderCache.release(sb));
        this.LJII = new C518030KDe(str, i, i2, str2);
        synchronized (this.LIZLLL) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                ((VEFileDownloadListener) it.next()).onError(str, i, i2, str2);
            }
        }
        RunOnThreadKt.LIZ(new ALambdaS843S0100000_12(this, 374));
    }
}
