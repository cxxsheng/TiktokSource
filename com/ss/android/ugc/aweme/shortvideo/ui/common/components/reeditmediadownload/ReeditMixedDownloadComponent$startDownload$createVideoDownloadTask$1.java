package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload;

import X.C0TF3;
import X.C428040Gjf;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$createVideoDownloadTask$1", f = "ReeditMixedDownloadComponent.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ReeditMixedDownloadComponent$startDownload$createVideoDownloadTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>>, Object> {
    public final /* synthetic */ ImageUrlStruct $imageUrlStruct;
    public final /* synthetic */ int $index;
    public final /* synthetic */ String $saveDir;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C428040Gjf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReeditMixedDownloadComponent$startDownload$createVideoDownloadTask$1(ImageUrlStruct imageUrlStruct, C428040Gjf c428040Gjf, int i, String str, Continuation<? super ReeditMixedDownloadComponent$startDownload$createVideoDownloadTask$1> continuation) {
        super(2, continuation);
        this.$imageUrlStruct = imageUrlStruct;
        this.this$0 = c428040Gjf;
        this.$index = i;
        this.$saveDir = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReeditMixedDownloadComponent$startDownload$createVideoDownloadTask$1(this.$imageUrlStruct, this.this$0, this.$index, this.$saveDir, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, Integer>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Integer>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        VideoUrlModel playAddrH264;
        List<String> urlList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ImageUrlStruct imageUrlStruct = this.$imageUrlStruct;
            final C428040Gjf c428040Gjf = this.this$0;
            int i2 = this.$index;
            final String str2 = this.$saveDir;
            this.L$0 = imageUrlStruct;
            this.L$1 = c428040Gjf;
            this.L$2 = str2;
            this.I$0 = i2;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Video video = imageUrlStruct.video;
            if (video == null || (playAddrH264 = video.getPlayAddrH264()) == null || (urlList = playAddrH264.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            String strMd5Hex = DigestUtils.md5Hex(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strMd5Hex);
            sb.append(".mp4");
            final String strRelease = StringBuilderCache.release(sb);
            C0TF3 c0tf3 = c428040Gjf.d;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("download video index: ");
            sb2.append(i2);
            sb2.append(", url: ");
            sb2.append(str);
            sb2.append(", filePath: ");
            sb2.append(str2);
            sb2.append(File.separator);
            sb2.append(strRelease);
            c0tf3.LIZJ(StringBuilderCache.release(sb2));
            AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0Gjc
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                    String savePath;
                    c428040Gjf.e = false;
                    StringBuilder sb3 = StringBuilderCache.get();
                    String name = null;
                    if (downloadInfo != null) {
                        savePath = downloadInfo.getSavePath();
                    } else {
                        savePath = null;
                    }
                    sb3.append(savePath);
                    sb3.append(File.separator);
                    if (downloadInfo != null) {
                        name = downloadInfo.getName();
                    }
                    sb3.append(name);
                    FileUtils.LJIJI(StringBuilderCache.release(sb3));
                    c428040Gjf.d.LIZJ("download video failed");
                    CancellableContinuation<Pair<String, Integer>> cancellableContinuation = cancellableContinuationImpl;
                    Object objCreateFailure = ResultKt.createFailure(new Throwable());
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    String savePath;
                    C0TF3 c0tf32 = c428040Gjf.d;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("download video success filePath: ");
                    sb3.append(str2);
                    String str3 = File.separator;
                    sb3.append(str3);
                    sb3.append(strRelease);
                    c0tf32.LIZJ(StringBuilderCache.release(sb3));
                    if (C2274291DtI.LJ(c428040Gjf).isFinishing() || C2274291DtI.LJ(c428040Gjf).isDestroyed()) {
                        CancellableContinuation<Pair<String, Integer>> cancellableContinuation = cancellableContinuationImpl;
                        Object objCreateFailure = ResultKt.createFailure(new Throwable());
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation.resumeWith(objCreateFailure);
                    }
                    CancellableContinuation<Pair<String, Integer>> cancellableContinuation2 = cancellableContinuationImpl;
                    StringBuilder sb4 = StringBuilderCache.get();
                    String name = null;
                    if (downloadInfo != null) {
                        savePath = downloadInfo.getSavePath();
                    } else {
                        savePath = null;
                    }
                    sb4.append(savePath);
                    sb4.append(str3);
                    if (downloadInfo != null) {
                        name = downloadInfo.getName();
                    }
                    sb4.append(name);
                    Pair pair = new Pair(StringBuilderCache.release(sb4), 2);
                    Result.m1866constructorimpl(pair);
                    cancellableContinuation2.resumeWith(pair);
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    String savePath;
                    c428040Gjf.d.LIZJ("download video failed");
                    c428040Gjf.e = false;
                    StringBuilder sb3 = StringBuilderCache.get();
                    String name = null;
                    if (downloadInfo != null) {
                        savePath = downloadInfo.getSavePath();
                    } else {
                        savePath = null;
                    }
                    sb3.append(savePath);
                    sb3.append(File.separator);
                    if (downloadInfo != null) {
                        name = downloadInfo.getName();
                    }
                    sb3.append(name);
                    FileUtils.LJIJI(StringBuilderCache.release(sb3));
                    CancellableContinuation<Pair<String, Integer>> cancellableContinuation = cancellableContinuationImpl;
                    Object objCreateFailure = ResultKt.createFailure(new Throwable());
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                }
            };
            AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str);
            absDownloadTaskWith.name(strRelease);
            absDownloadTaskWith.needCommonParams(true);
            absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("tools_publish", UGCMonitor.TYPE_VIDEO));
            absDownloadTaskWith.savePath(str2);
            absDownloadTaskWith.retryCount(3);
            absDownloadTaskWith.mainThreadListener(absDownloadListener);
            absDownloadTaskWith.autoRemoveListener(true);
            absDownloadTaskWith.autoDeleteAfterFailed(true);
            absDownloadTaskWith.monitorScene("tools_publish");
            absDownloadTaskWith.download();
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
