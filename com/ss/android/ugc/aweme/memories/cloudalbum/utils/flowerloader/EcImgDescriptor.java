package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import X.AbstractC431950Gpy;
import X.C0HJ8;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ImgDescriptor;
import java.io.File;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class EcImgDescriptor implements ImgDescriptor {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    static {
        Reflection.getOrCreateKotlinClass(EcImgDescriptor.class).getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ImgDescriptor
    public final Object getEncryptedFile(Continuation<? super File> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final String strLIZJ = EcFileUtils.LIZJ(EcFileUtils.WorkspaceDir.IMAGE);
        String url = this.LIZJ;
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypt_");
        sb.append(C0HJ8.LIZIZ(url));
        final String strRelease = StringBuilderCache.release(sb);
        DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZ);
        downloadTaskWith.url(this.LIZJ);
        downloadTaskWith.ignoreDataVerify(true);
        downloadTaskWith.savePath(strLIZJ);
        downloadTaskWith.name(strRelease);
        downloadTaskWith.monitorScene("cloud_album");
        downloadTaskWith.subThreadListener(new AbstractC431950Gpy() { // from class: X.0Gpz
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                CancellableContinuation<File> cancellableContinuation = cancellableContinuationImpl;
                File file = new File(strLIZJ, strRelease);
                Result.m1866constructorimpl(file);
                cancellableContinuation.resumeWith(file);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                CancellableContinuation<File> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(null);
                cancellableContinuation.resumeWith(null);
            }
        });
        downloadTaskWith.download();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public EcImgDescriptor(Context context, String assetId, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = context;
        this.LIZIZ = assetId;
        this.LIZJ = url;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ImgDescriptor
    public final Object decrypt(String str, CoroutineScope coroutineScope, Job job, Continuation<? super File> continuation) {
        CoroutineContext coroutineContextPlus;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (str == null) {
            Result.m1866constructorimpl(null);
            cancellableContinuationImpl.resumeWith(null);
        } else {
            if (job == null) {
                coroutineContextPlus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            } else {
                coroutineContextPlus = job.plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
            }
            if (coroutineScope != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContextPlus, null, new EcImgDescriptor$decrypt$2$1(str, cancellableContinuationImpl, this, job, null), 2, null);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
