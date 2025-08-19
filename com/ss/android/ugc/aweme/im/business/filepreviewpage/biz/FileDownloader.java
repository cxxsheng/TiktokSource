package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.AbstractC525240Kc3;
import X.AbstractC525330KcC;
import X.C0L1D;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C525200Kbz;
import X.C525210Kc0;
import X.C525220Kc1;
import X.C525260Kc5;
import X.C525270Kc6;
import X.C525280Kc7;
import X.C525300Kc9;
import X.C525310KcA;
import X.C525320KcB;
import X.C525340KcD;
import X.C525350KcE;
import android.util.LruCache;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$Downloader$doFileDecrypt$1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes5.dex */
public final class FileDownloader {
    public static final FileDownloader LIZ = new FileDownloader();
    public static final LruCache<String, C525280Kc7> LIZIZ = new LruCache<>(50);
    public static final Map<String, Downloader> LIZJ = new LinkedHashMap();

    public static final class Downloader {
        public final Message LIZ;
        public final MutableStateFlow<AbstractC525240Kc3> LIZIZ;
        public C525270Kc6 LIZJ;
        public boolean LIZLLL;
        public Job LJ;
        public long LJFF;
        public long LJI;
        public int LJII;
        public final C525200Kbz LJIIIIZZ;

        public final void LIZJ() {
            if (this.LIZLLL) {
                return;
            }
            this.LIZLLL = true;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new FileDownloader$Downloader$start$1(this, null), 3, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super X.C525270Kc6> r9) {
            /*
                r8 = this;
                boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$Downloader$getDownloadParams$1
                if (r0 == 0) goto La1
                r4 = r9
                com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$Downloader$getDownloadParams$1 r4 = (com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$Downloader$getDownloadParams$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto La1
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r0 = r4.result
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r3 = 0
                r7 = 1
                if (r1 == 0) goto L56
                if (r1 != r7) goto La8
                java.lang.Object r5 = r4.L$0
                com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent r5 = (com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent) r5
                kotlin.ResultKt.throwOnFailure(r0)
            L27:
                X.0Kc7 r0 = (X.C525280Kc7) r0
                if (r0 == 0) goto Lb0
            L2b:
                java.util.List r1 = r0.LIZJ()
                if (r1 == 0) goto Lb0
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto Lb0
                X.0Kc6 r4 = new X.0Kc6
                java.lang.String r3 = r5.getOriginMD5()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                java.lang.String r2 = r5.getSecretKey()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                java.lang.String r1 = r5.getFormat()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                java.util.List r0 = r0.LIZJ()
                r4.<init>(r3, r2, r1, r0)
                return r4
            L56:
                kotlin.ResultKt.throwOnFailure(r0)
                com.bytedance.im.core.model.Message r0 = r8.LIZ
                java.lang.String r1 = r0.getContent()
                java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent.class
                java.lang.Object r5 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJII(r0, r1)
                com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent r5 = (com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent) r5
                if (r5 == 0) goto Lb0
                boolean r0 = r5.isAllSet()
                if (r0 == 0) goto Lb0
                android.util.LruCache<java.lang.String, X.0Kc7> r1 = com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader.LIZIZ
                com.bytedance.im.core.model.Message r0 = r8.LIZ
                java.lang.String r0 = r0.getUuid()
                java.lang.Object r0 = r1.get(r0)
                X.0Kc7 r0 = (X.C525280Kc7) r0
                if (r0 == 0) goto L86
                boolean r1 = r0.LIZLLL()
                if (r1 == 0) goto L86
                goto L2b
            L86:
                com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader r0 = com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader.LIZ
                com.bytedance.im.core.model.Message r2 = r8.LIZ
                r4.L$0 = r5
                r4.label = r7
                r0.getClass()
                kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$getFileMetaFromRemote$2 r0 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$getFileMetaFromRemote$2
                r0.<init>(r5, r2, r3)
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
                if (r0 != r6) goto L27
                return r6
            La1:
                com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$Downloader$getDownloadParams$1 r4 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$Downloader$getDownloadParams$1
                r4.<init>(r8, r9)
                goto L12
            La8:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            Lb0:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader.Downloader.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void LIZIZ(Triple<Boolean, Integer, String> triple) {
            FileContent fileContent = (FileContent) GsonUtil.LJII(FileContent.class, this.LIZ.getContent());
            if (fileContent == null) {
                return;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("file_type", fileContent.getMobFileType());
            c1849320y7D.LJIJJLI(fileContent.getFileSize(), "file_size");
            c1849320y7D.LJJIFFI("file_md5", fileContent.getOriginMD5());
            c1849320y7D.LJIL(triple.getFirst().booleanValue() ? 1 : 0, "is_success");
            c1849320y7D.LJJIFFI("conversation_id", this.LIZ.getConversationId());
            c1849320y7D.LJIJJLI(this.LJFF, "decrypt_duration");
            c1849320y7D.LJIJJLI(this.LJI, "down_duration");
            c1849320y7D.LJJIFFI("enter_method", "click_file_download_page");
            c1849320y7D.LJJIFFI("enter_from", "chat");
            if (!triple.getFirst().booleanValue()) {
                c1849320y7D.LJIL(triple.getSecond().intValue(), "error_code");
                c1849320y7D.LJJIFFI("error_msg", triple.getThird());
            }
            C1866710yZG.LJFF("im_file_download", c1849320y7D.builder());
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [X.0Kbz] */
        public Downloader(Message message, boolean z) {
            Object c525220Kc1;
            Intrinsics.checkNotNullParameter(message, "message");
            this.LIZ = message;
            if (z) {
                c525220Kc1 = new C525220Kc1(0);
            } else {
                c525220Kc1 = C525260Kc5.LIZ;
            }
            this.LIZIZ = StateFlowKt.MutableStateFlow(c525220Kc1);
            this.LJIIIIZZ = new IDownloadListener() { // from class: X.0Kbz
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstStart(DownloadInfo downloadInfo) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFirstStart: ");
                    sb.append(downloadInfo);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstSuccess(DownloadInfo downloadInfo) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFirstSuccess: ");
                    sb.append(downloadInfo);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPrepare(DownloadInfo downloadInfo) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPrepare: ");
                    sb.append(downloadInfo);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo downloadInfo) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStart: ");
                    sb.append(downloadInfo);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCanceled: ");
                    sb.append(downloadInfo);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                    this.a.LIZIZ(new Triple<>(Boolean.FALSE, -1003, "download canceled"));
                    this.a.LIZIZ.setValue(new C525230Kc2("canceled"));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPause(DownloadInfo downloadInfo) {
                    int downloadProcess;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPause: ");
                    sb.append(downloadInfo);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                    MutableStateFlow<AbstractC525240Kc3> mutableStateFlow = this.a.LIZIZ;
                    if (downloadInfo != null) {
                        downloadProcess = downloadInfo.getDownloadProcess();
                    } else {
                        downloadProcess = 0;
                    }
                    mutableStateFlow.setValue(new C525210Kc0(downloadProcess));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    int downloadProcess;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onProgress: ");
                    sb.append(downloadInfo);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                    MutableStateFlow<AbstractC525240Kc3> mutableStateFlow = this.a.LIZIZ;
                    if (downloadInfo != null) {
                        downloadProcess = downloadInfo.getDownloadProcess();
                    } else {
                        downloadProcess = 0;
                    }
                    mutableStateFlow.setValue(new C525220Kc1(downloadProcess));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    long realDownloadTime;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSuccessed: ");
                    sb.append(downloadInfo);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                    FileDownloader.Downloader downloader = this.a;
                    if (downloadInfo != null) {
                        realDownloadTime = downloadInfo.getRealDownloadTime();
                    } else {
                        realDownloadTime = 0;
                    }
                    downloader.LJI = realDownloadTime;
                    FileDownloader.Downloader downloader2 = this.a;
                    Job job = downloader2.LJ;
                    if (job != null && job.isActive()) {
                        return;
                    }
                    downloader2.LJ = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FileDownloader$Downloader$doFileDecrypt$1(downloader2, null), 2, null);
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRetry: ");
                    sb.append(downloadInfo);
                    sb.append(' ');
                    sb.append(baseException);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRetryDelay: ");
                    sb.append(downloadInfo);
                    sb.append(' ');
                    sb.append(baseException);
                    IMLog.i("FileDownloader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    long realDownloadTime;
                    String errorMessage;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFailed: ");
                    sb.append(downloadInfo);
                    sb.append(' ');
                    sb.append(baseException);
                    IMLog.e("FileDownloader", StringBuilderCache.release(sb));
                    this.a.LIZIZ(new Triple<>(Boolean.FALSE, -1002, "download failed"));
                    FileDownloader.Downloader downloader = this.a;
                    if (downloadInfo != null) {
                        realDownloadTime = downloadInfo.getRealDownloadTime();
                    } else {
                        realDownloadTime = 0;
                    }
                    downloader.LJI = realDownloadTime;
                    MutableStateFlow<AbstractC525240Kc3> mutableStateFlow = this.a.LIZIZ;
                    if (baseException != null) {
                        errorMessage = baseException.getErrorMessage();
                    } else {
                        errorMessage = null;
                    }
                    mutableStateFlow.setValue(new C525230Kc2(String.valueOf(errorMessage)));
                }
            };
            if (z) {
                LIZJ();
            }
        }
    }

    public static void LIZJ() {
        Collection<Downloader> collectionValues;
        Map<String, Downloader> map = LIZJ;
        synchronized (map) {
            collectionValues = ((LinkedHashMap) map).values();
            ((LinkedHashMap) map).clear();
        }
        for (Downloader downloader : collectionValues) {
            downloader.getClass();
            PlatformAbility.LIZIZ.getDownload().cancel(downloader.LJII);
        }
    }

    public static AbstractC525330KcC LIZ(Message message) {
        String originMD5;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() != 150) {
            return new AbstractC525330KcC("not file message") { // from class: X.0Kc8
                {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                }
            };
        }
        FileContent fileContent = (FileContent) GsonUtil.LJII(FileContent.class, message.getContent());
        if (fileContent != null && (originMD5 = fileContent.getOriginMD5()) != null && originMD5.length() != 0) {
            if (C0L1D.LJFF(message)) {
                return new C525300Kc9(fileContent);
            }
            if (C0L1D.LJI(message)) {
                return new C525310KcA(fileContent);
            }
            FileManageUtil fileManageUtil = FileManageUtil.LIZ;
            String originMD52 = fileContent.getOriginMD5();
            Intrinsics.checkNotNull(originMD52);
            fileManageUtil.getClass();
            File fileLJI = FileManageUtil.LJI(originMD52);
            if (fileLJI.exists()) {
                fileLJI.setLastModified(System.currentTimeMillis());
            }
            if (!fileLJI.exists()) {
                return new C525320KcB(fileContent);
            }
            if (CollectionsKt___CollectionsKt.contains(SettingsFileMessageConfig.LIZ().LJ(), fileContent.getFormat())) {
                String absolutePath = fileLJI.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return new C525350KcE(fileContent, absolutePath);
            }
            String absolutePath2 = fileLJI.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            return new C525340KcD(fileContent, absolutePath2);
        }
        return new AbstractC525330KcC("file content empty") { // from class: X.0Kc8
            {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }
        };
    }

    public static Object LIZIZ(Message message, Continuation continuation) {
        return BuildersKt__Builders_commonKt.async$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new FileDownloader$checkMessageFileWithMeta$2(message, null), 3, null).await(continuation);
    }

    public static Downloader LJ(Message message, boolean z) {
        Downloader downloader;
        Intrinsics.checkNotNullParameter(message, "message");
        Map<String, Downloader> map = LIZJ;
        synchronized (map) {
            downloader = (Downloader) ((LinkedHashMap) map).get(message.getUuid());
            if (downloader != null) {
                AbstractC525240Kc3 value = downloader.LIZIZ.getValue();
                if (!(value instanceof C525260Kc5) && !(value instanceof C525220Kc1) && !(value instanceof C525210Kc0)) {
                }
            }
            downloader = new Downloader(message, z);
            map.put(message.getUuid(), downloader);
        }
        return downloader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent r9, com.bytedance.im.core.model.Message r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$doCheckFileMeta$1
            if (r0 == 0) goto Lb5
            r3 = r11
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$doCheckFileMeta$1 r3 = (com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$doCheckFileMeta$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb5
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r7 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r5 = 1
            if (r0 == 0) goto L51
            if (r0 != r5) goto Lbc
            java.lang.Object r6 = r3.L$1
            java.lang.Object r10 = r3.L$0
            com.bytedance.im.core.model.Message r10 = (com.bytedance.im.core.model.Message) r10
            kotlin.ResultKt.throwOnFailure(r7)
        L28:
            X.0Kc7 r7 = (X.C525280Kc7) r7
            if (r7 == 0) goto L4e
        L2c:
            long r0 = r7.LIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "a:file_expire_time"
            r10.addLocalExt(r0, r1)
            int r0 = r7.LIZIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "a:file_status"
            r10.addLocalExt(r0, r1)
            X.C1736770vBg.LJJII(r10)
            android.util.LruCache<java.lang.String, X.0Kc7> r0 = com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader.LIZIZ
            r0.put(r6, r7)
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L51:
            kotlin.ResultKt.throwOnFailure(r7)
            long r1 = r10.getConversationShortId()
            r6 = 0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 == 0) goto Lc4
            long r1 = r10.getMsgId()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 == 0) goto Lc4
            java.lang.String r0 = r9.getTosUri()
            if (r0 == 0) goto Lc4
            int r0 = r0.length()
            if (r0 == 0) goto Lc4
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            long r0 = r10.getConversationShortId()
            r2.append(r0)
            r0 = 95
            r2.append(r0)
            long r0 = r10.getMsgId()
            r2.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            android.util.LruCache<java.lang.String, X.0Kc7> r0 = com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader.LIZIZ
            java.lang.Object r7 = r0.get(r6)
            X.0Kc7 r7 = (X.C525280Kc7) r7
            r2 = 0
            if (r7 == 0) goto L9f
            boolean r0 = r7.LIZLLL()
            if (r0 == 0) goto L9f
            goto L2c
        L9f:
            r3.L$0 = r10
            r3.L$1 = r6
            r3.label = r5
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$getFileMetaFromRemote$2 r0 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$getFileMetaFromRemote$2
            r0.<init>(r9, r10, r2)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r3)
            if (r7 != r4) goto L28
            return r4
        Lb5:
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$doCheckFileMeta$1 r3 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$doCheckFileMeta$1
            r3.<init>(r8, r11)
            goto L12
        Lbc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader.LIZLLL(com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent, com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
