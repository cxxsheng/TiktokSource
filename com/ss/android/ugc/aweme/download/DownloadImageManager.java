package com.ss.android.ugc.aweme.download;

import X.C749750TMk;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.services.download.DuetResourceDownloadListener;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes2.dex */
public final class DownloadImageManager {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ = C749750TMk.LJFF();

    public final Flow<IndexedValue<String>> LJ(List<ImageUrlStruct> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        return FlowKt.channelFlow(new DownloadImageManager$startDownload4$1(images, this, null));
    }

    public final void LIZJ(List images, Function1 onAllImagesDownload, Function2 onSingleImageDownload) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(onSingleImageDownload, "onSingleImageDownload");
        Intrinsics.checkNotNullParameter(onAllImagesDownload, "onAllImagesDownload");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DownloadImageManager$startDownload2$1(images, this, onSingleImageDownload, onAllImagesDownload, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.jvm.functions.Function2 r12, java.util.List r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$1
            r7 = r11
            if (r0 == 0) goto L4d
            r4 = r14
            com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$1 r4 = (com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4d
            int r2 = r2 - r1
            r4.label = r2
        L13:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L53
            java.lang.Object r8 = r4.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.throwOnFailure(r3)
        L27:
            com.ss.android.ugc.aweme.images.ImageAlbumData r1 = new com.ss.android.ugc.aweme.images.ImageAlbumData
            r0 = 0
            r1.<init>(r8, r0, r0, r0)
            return r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$2 r5 = new com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$2
            r10 = 0
            r6 = r13
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4.L$0 = r8
            r4.label = r1
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)
            if (r0 != r2) goto L27
            return r2
        L4d:
            com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$1 r4 = new com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$1
            r4.<init>(r7, r14)
            goto L13
        L53:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.download.DownloadImageManager.LIZIZ(kotlin.jvm.functions.Function2, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LIZLLL(String outPutDir, String fileName, String url, DuetResourceDownloadListener duetResourceDownloadListener) {
        Intrinsics.checkNotNullParameter(outPutDir, "outPutDir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(url, "url");
        BuildersKt__BuildersKt.runBlocking$default(null, new DownloadImageManager$startDownload3$1(duetResourceDownloadListener, this, url, fileName, outPutDir, null), 1, null);
    }

    public final Object LIZ(String str, String str2, String str3, Continuation<? super String> continuation) {
        final String strRelease;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (str3 == null) {
            str3 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append(File.separator);
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str3);
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (FileUtils.LIZJ(strRelease)) {
            Result.m1866constructorimpl(strRelease);
            safeContinuation.resumeWith(strRelease);
        } else {
            AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str);
            absDownloadTaskWith.name(str2);
            absDownloadTaskWith.savePath(str3);
            absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0Gis
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                    Continuation<String> continuation2 = safeContinuation;
                    Result.m1866constructorimpl("");
                    continuation2.resumeWith("");
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo entity) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    if (entity.getSavePath() != null) {
                        Continuation<String> continuation2 = safeContinuation;
                        String str4 = strRelease;
                        Result.m1866constructorimpl(str4);
                        continuation2.resumeWith(str4);
                        return;
                    }
                    Continuation<String> continuation3 = safeContinuation;
                    Result.m1866constructorimpl("");
                    continuation3.resumeWith("");
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    Continuation<String> continuation2 = safeContinuation;
                    Result.m1866constructorimpl("");
                    continuation2.resumeWith("");
                }
            });
            absDownloadTaskWith.retryCount(3);
            absDownloadTaskWith.autoRemoveListener(true);
            absDownloadTaskWith.autoDeleteAfterFailed(true);
            absDownloadTaskWith.monitorScene("tools_publish");
            absDownloadTaskWith.download();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
