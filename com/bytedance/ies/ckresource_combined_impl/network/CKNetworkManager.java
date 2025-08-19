package com.bytedance.ies.ckresource_combined_impl.network;

import X.C2315281FdD;
import X.C2317881FhP;
import X.C2318611Fia;
import X.C2318671Fig;
import X.C2318691Fii;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.android.davinciresource.jni.CKDownloadCallback;
import com.ss.ugc.android.davinciresource.jni.CKDownloadInfo;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import com.ss.ugc.android.davinciresource.jni.ICKNetworkManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CKNetworkManager extends ICKNetworkManager {
    public static CKNetworkManager LIZJ;
    public static final C2317881FhP LIZLLL = new Object() { // from class: X.1FhP
    };
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 93));
    public final Context LIZIZ;

    public CKNetworkManager(Context context) {
        this.LIZIZ = context;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKNetworkManager
    public final void cancel(CKDownloadInfo cKDownloadInfo) {
        Pair<CKDownloadInfo, DownloadTask> next;
        CKDownloader cKDownloader = (CKDownloader) this.LIZ.getValue();
        if (cKDownloadInfo != null) {
            C2318671Fig c2318671Fig = (C2318671Fig) cKDownloader.LIZIZ.getValue();
            int iLIZ = C2318691Fii.LIZ(cKDownloadInfo);
            synchronized (c2318671Fig.y) {
                Iterator<Pair<CKDownloadInfo, DownloadTask>> it = c2318671Fig.x.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (C2318691Fii.LIZ(next.getFirst()) == iLIZ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair<CKDownloadInfo, DownloadTask> pair = next;
                if (pair != null) {
                    CKLogger.obtain().d("[Downloader]cancelTask: task is pending, cancel and callback directly");
                    ArrayList<C2318611Fia> arrayList = c2318671Fig.y.get(Integer.valueOf(iLIZ));
                    if (arrayList != null) {
                        Iterator<C2318611Fia> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            C2318611Fia next2 = it2.next();
                            DownloadInfo downloadInfoBuildDownloadInfo = pair.getSecond().buildDownloadInfo();
                            Intrinsics.checkExpressionValueIsNotNull(downloadInfoBuildDownloadInfo, "pendingTask.second.buildDownloadInfo()");
                            next2.onCanceled(downloadInfoBuildDownloadInfo);
                        }
                    }
                    c2318671Fig.x.remove(pair);
                    c2318671Fig.y.remove(Integer.valueOf(iLIZ));
                    return;
                }
                c2318671Fig.z.cancel(iLIZ);
                return;
            }
        }
        cKDownloader.getClass();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKNetworkManager
    public final void pause(CKDownloadInfo cKDownloadInfo) {
        Pair<CKDownloadInfo, DownloadTask> next;
        CKDownloader cKDownloader = (CKDownloader) this.LIZ.getValue();
        if (cKDownloadInfo != null) {
            C2318671Fig c2318671Fig = (C2318671Fig) cKDownloader.LIZIZ.getValue();
            int iLIZ = C2318691Fii.LIZ(cKDownloadInfo);
            synchronized (c2318671Fig.y) {
                Iterator<Pair<CKDownloadInfo, DownloadTask>> it = c2318671Fig.x.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (C2318691Fii.LIZ(next.getFirst()) == iLIZ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair<CKDownloadInfo, DownloadTask> pair = next;
                if (pair != null) {
                    CKLogger.obtain().d("[Downloader]pauseTask: task is pending, pause and callback directly");
                    ArrayList<C2318611Fia> arrayList = c2318671Fig.y.get(Integer.valueOf(iLIZ));
                    if (arrayList != null) {
                        Iterator<C2318611Fia> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            C2318611Fia next2 = it2.next();
                            DownloadInfo downloadInfoBuildDownloadInfo = pair.getSecond().buildDownloadInfo();
                            Intrinsics.checkExpressionValueIsNotNull(downloadInfoBuildDownloadInfo, "pendingTask.second.buildDownloadInfo()");
                            next2.onPause(downloadInfoBuildDownloadInfo);
                        }
                    }
                    c2318671Fig.x.remove(pair);
                    c2318671Fig.y.remove(Integer.valueOf(iLIZ));
                    return;
                }
                c2318671Fig.z.pause(iLIZ);
                return;
            }
        }
        cKDownloader.getClass();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKNetworkManager
    public final void downloadFile(final CKDownloadInfo cKDownloadInfo, final CKDownloadCallback cKDownloadCallback) {
        CKDownloader cKDownloader = (CKDownloader) this.LIZ.getValue();
        cKDownloader.getClass();
        if (cKDownloadInfo == null) {
            if (cKDownloadCallback != null) {
                cKDownloadCallback.onFail(null, -1, "downloadInfo is null");
                return;
            }
            return;
        }
        int iLIZ = C2318691Fii.LIZ(cKDownloadInfo);
        final ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(cKDownloader, 12);
        C2318611Fia c2318611Fia = new C2318611Fia(cKDownloadInfo, cKDownloadCallback, aLambdaS875S0100000_44);
        if (((BaseDownloader) cKDownloader.LIZ.getValue()).isDownloading(iLIZ)) {
            CKLogger cKLoggerObtain = CKLogger.obtain();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Downloader]task is downloading, add listener and return, md5: ");
            sb.append(cKDownloadInfo.getMd5());
            sb.append(", filePath: ");
            sb.append(cKDownloadInfo.getSavePath());
            cKLoggerObtain.d(StringBuilderCache.release(sb));
            ((BaseDownloader) cKDownloader.LIZ.getValue()).addSubThreadListener(iLIZ, c2318611Fia);
            return;
        }
        final C2318671Fig c2318671Fig = (C2318671Fig) cKDownloader.LIZIZ.getValue();
        c2318671Fig.getClass();
        int iLIZ2 = C2318691Fii.LIZ(cKDownloadInfo);
        if (c2318671Fig.y.get(Integer.valueOf(iLIZ2)) == null) {
            c2318671Fig.y.put(Integer.valueOf(iLIZ2), new ArrayList<>());
        }
        ArrayList<C2318611Fia> arrayList = c2318671Fig.y.get(Integer.valueOf(iLIZ2));
        if (arrayList != null) {
            arrayList.add(c2318611Fia);
        }
        DownloadTask downloadTask = new DownloadTask();
        downloadTask.url(cKDownloadInfo.getUrl());
        downloadTask.savePath(C2315281FdD.LJIIIIZZ(cKDownloadInfo.getSavePath()));
        downloadTask.name(C2315281FdD.LJI(cKDownloadInfo.getSavePath()));
        downloadTask.md5(cKDownloadInfo.getMd5());
        downloadTask.taskKey(cKDownloadInfo.getMd5());
        downloadTask.ttnetProtectTimeout(cKDownloadInfo.getTimeout());
        downloadTask.subThreadListener(new C2318611Fia(cKDownloadInfo, cKDownloadCallback, aLambdaS875S0100000_44) { // from class: X.1Fie
            @Override // X.C2318611Fia, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                LIZIZ(downloadInfo);
                super.onCanceled(downloadInfo);
            }

            @Override // X.C2318611Fia, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                LIZIZ(downloadInfo);
                super.onPause(downloadInfo);
            }

            @Override // X.C2318611Fia, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                LIZIZ(downloadInfo);
                super.onSuccessed(downloadInfo);
            }

            public final void LIZIZ(DownloadInfo downloadInfo) {
                c2318671Fig.w.remove(Integer.valueOf(downloadInfo.getId()));
                c2318671Fig.LJ();
            }

            @Override // X.C2318611Fia, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                LIZIZ(downloadInfo);
                super.onFailed(downloadInfo, baseException);
            }
        });
        c2318671Fig.x.add(TuplesKt.to(cKDownloadInfo, downloadTask));
        c2318671Fig.LJ();
        synchronized (cKDownloader) {
            if (cKDownloader.LIZJ) {
                return;
            }
            cKDownloader.LIZJ = true;
            ThreadMethodProxy.start((Thread) cKDownloader.LIZIZ.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2 A[PHI: r7
      0x00f2: PHI (r7v5 com.bytedance.retrofit2.SsResponse<com.bytedance.retrofit2.mime.TypedInput>) = 
      (r7v4 com.bytedance.retrofit2.SsResponse<com.bytedance.retrofit2.mime.TypedInput>)
      (r7v7 com.bytedance.retrofit2.SsResponse<com.bytedance.retrofit2.mime.TypedInput>)
     binds: [B:28:0x00f1, B:26:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.ugc.android.davinciresource.jni.ICKNetworkManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestForJson(com.ss.ugc.android.davinciresource.jni.CKHttpRequest r15, com.ss.ugc.android.davinciresource.jni.CKRequestCallback r16) throws android.accounts.NetworkErrorException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ckresource_combined_impl.network.CKNetworkManager.requestForJson(com.ss.ugc.android.davinciresource.jni.CKHttpRequest, com.ss.ugc.android.davinciresource.jni.CKRequestCallback):void");
    }
}
