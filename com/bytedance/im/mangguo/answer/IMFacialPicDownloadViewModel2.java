package com.bytedance.im.mangguo.answer;

import O.O;
import X.C0KVA;
import X.C1740710vI2;
import X.C1900090zR6;
import X.C19586211dJ;
import X.InterfaceC522570KUq;
import android.util.Log;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.mangguo.answer.IMFacialPicDownloadViewModel2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMFacialPicDownloadViewModel2 extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final String a;
    public final String b;
    public final List<Integer> c;

    public final void Yk1() {
        NoticeSessionUtilsKt.LIZJ("check_delete_local_file", new Function0<Unit>() { // from class: com.bytedance.im.mangguo.answer.IMFacialPicDownloadViewModel2$checkDeleteLocalFile$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str = this.this$0.b;
                int maxFileSize = SpringFacialSettings.LIZ().getMaxFileSize();
                try {
                    File file = new File(str);
                    if (file.exists() && file.isDirectory()) {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null) {
                            ArrayList arrayList = new ArrayList();
                            for (File file2 : fileArrListFiles) {
                                if (file2.isFile()) {
                                    arrayList.add(file2);
                                }
                            }
                            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02QN
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t2, T t3) {
                                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t3).lastModified()));
                                }
                            });
                            if (listSortedWith.size() > maxFileSize) {
                                for (File file3 : CollectionsKt___CollectionsKt.take(listSortedWith, listSortedWith.size() - maxFileSize)) {
                                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3)) {
                                        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("删除文件: ");
                                        sb.append(file3.getAbsolutePath());
                                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                                    } else {
                                        IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_MANGGUO_CARD;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("无法删除文件: ");
                                        sb2.append(file3.getAbsolutePath());
                                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                                    }
                                }
                            } else {
                                IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_MANGGUO_CARD;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("文件数未超过最大限制，无需删除，当前空间：");
                                sb3.append(listSortedWith.size());
                                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                            }
                        }
                    } else {
                        IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "指定的路径不存在或不是一个目录");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.imf", "clelrufil3", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag4 = IMModuleTag.CHAT_MANGGUO_CARD;
                    String stackTraceString = Log.getStackTraceString(e);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    IMLog2.LIZJ(iMModuleTag4, stackTraceString);
                }
                return Unit.INSTANCE;
            }
        }, true);
    }

    public IMFacialPicDownloadViewModel2() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
        sb.append("/im/download/");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("facial/");
        String strRelease2 = StringBuilderCache.release(sb2);
        this.a = strRelease2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append("decrypt/");
        this.b = StringBuilderCache.release(sb3);
        this.c = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] cl1(java.lang.String r7) throws java.lang.Throwable {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r7)
            r7 = 0
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L60
            r6.<init>(r0)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L60
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            r5.<init>()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L5d
        L14:
            int r1 = r6.read(r2)     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L5d
            r0 = -1
            if (r1 <= r0) goto L20
            r0 = 0
            r5.write(r2, r0, r1)     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L5d
            goto L14
        L20:
            r5.flush()     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L5d
            r6.close()
            goto L53
        L27:
            r4 = move-exception
            goto L33
        L29:
            r0 = move-exception
            r5 = r7
            r7 = r6
            goto L62
        L2d:
            r4 = move-exception
            r5 = r7
            goto L33
        L30:
            r4 = move-exception
            r5 = r7
            r6 = r7
        L33:
            java.lang.String r3 = "c.b.i.man3.ans.imf"
            java.lang.String r2 = "reaenc1fibyt"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L5d
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_MANGGUO_CARD     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "getStackTraceString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L5d
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r1)     // Catch: java.lang.Throwable -> L5d
            if (r6 == 0) goto L51
            r6.close()
        L51:
            if (r5 == 0) goto L56
        L53:
            r5.close()
        L56:
            if (r5 == 0) goto L5c
            byte[] r7 = r5.toByteArray()
        L5c:
            return r7
        L5d:
            r0 = move-exception
            r7 = r6
            goto L62
        L60:
            r0 = move-exception
            r5 = r7
        L62:
            if (r7 == 0) goto L67
            r7.close()
        L67:
            if (r5 == 0) goto L6c
            r5.close()
        L6c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.mangguo.answer.IMFacialPicDownloadViewModel2.cl1(java.lang.String):byte[]");
    }

    public static String al1(IMFacialPicDownloadViewModel2 iMFacialPicDownloadViewModel2, String str) {
        String str2 = iMFacialPicDownloadViewModel2.b;
        iMFacialPicDownloadViewModel2.getClass();
        if (str2 != null && str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            if (C1900090zR6.LIZ(StringBuilderCache.release(sb))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append(str);
                return StringBuilderCache.release(sb2);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0K59] */
    public final void Zk1(final C0KVA pic, final Function1 function1) {
        final String str;
        Intrinsics.checkNotNullParameter(pic, "pic");
        String strAl1 = al1(this, pic.LIZLLL());
        if (StringExtKt.isNotNullOrEmpty(strAl1)) {
            IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadAndDecrypt pic is exist, path: ");
            sb.append(strAl1);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            pic.LJFF = strAl1;
            if (function1 != null) {
                if (strAl1 == null) {
                    strAl1 = "";
                }
                function1.invoke(strAl1);
                return;
            }
            return;
        }
        ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
        String strLIZJ = pic.LIZJ();
        String strLIZ = pic.LIZ();
        String strLIZLLL = pic.LIZLLL();
        imFrescoHelper.getClass();
        List<String> urlList = ImFrescoHelper.LJIILL(strLIZJ, strLIZ, strLIZLLL).getUrlList();
        if (urlList != null && (str = urlList.get(0)) != null && str.length() != 0) {
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_MANGGUO_CARD;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("download url = ");
            sb2.append(str);
            sb2.append(", \n md5 = ");
            sb2.append(pic.LIZLLL());
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            final String strLIZ2 = pic.LIZ();
            final String strLIZLLL2 = pic.LIZLLL();
            final ?? r5 = new InterfaceC522570KUq() { // from class: X.0K59
                @Override // X.InterfaceC522570KUq
                public final void LIZ(String downloadUrl) {
                    Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                }

                @Override // X.InterfaceC522570KUq
                public final void onPause(String downloadUrl) {
                    Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                }

                @Override // X.InterfaceC522570KUq
                public final void onStart(String downloadUrl) {
                    Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                }

                @Override // X.InterfaceC522570KUq
                public final void onFail(String downloadUrl) {
                    Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                    IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_MANGGUO_CARD;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("downloadAndDecrypt download failed, url: ");
                    sb3.append(downloadUrl);
                    IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
                    Function1<String, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke("");
                    }
                }

                @Override // X.InterfaceC522570KUq
                public final void onSuccess(String downloadUrl) {
                    Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                    String strAl12 = IMFacialPicDownloadViewModel2.al1(this.LIZ, pic.LIZLLL());
                    IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_MANGGUO_CARD;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("downloadAndDecrypt download success, url: ");
                    sb3.append(downloadUrl);
                    sb3.append(" \n path: ");
                    sb3.append(strAl12);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    pic.LJFF = strAl12;
                    Function1<String, Unit> function12 = function1;
                    if (function12 != null) {
                        if (strAl12 == null) {
                            strAl12 = "";
                        }
                        function12.invoke(strAl12);
                    }
                }
            };
            final String str2 = this.a;
            if (str != null && strLIZLLL2 != null) {
                IDownloadListener iDownloadListener = new IDownloadListener() { // from class: X.0KUo
                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstStart(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstSuccess(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPrepare(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "download onCanceled");
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPause(DownloadInfo downloadInfo) {
                        InterfaceC522570KUq interfaceC522570KUq = r5;
                        if (interfaceC522570KUq != null) {
                            interfaceC522570KUq.onPause(str);
                        }
                        IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "download onPause");
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onStart(DownloadInfo downloadInfo) {
                        IMLog2.LJIIJ(IMModuleTag.CHAT_MANGGUO_CARD, "download onStart", null);
                        InterfaceC522570KUq interfaceC522570KUq = r5;
                        if (interfaceC522570KUq != null) {
                            interfaceC522570KUq.onStart(str);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_MANGGUO_CARD;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("download onProgress, progress=");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
                        } else {
                            numValueOf = null;
                        }
                        sb3.append(numValueOf);
                        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                        InterfaceC522570KUq interfaceC522570KUq = r5;
                        if (interfaceC522570KUq != null) {
                            String str3 = str;
                            if (downloadInfo != null) {
                                downloadInfo.getDownloadProcess();
                            }
                            interfaceC522570KUq.LIZ(str3);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_MANGGUO_CARD;
                        IMLog2.LJIIJ(iMModuleTag3, "download onSuccessed", null);
                        if (SpringFacialSettings.LIZ().getDownloadImgBySubThread()) {
                            if (this.bl1(strLIZ2, str2, strLIZLLL2)) {
                                InterfaceC522570KUq interfaceC522570KUq = r5;
                                if (interfaceC522570KUq != null) {
                                    interfaceC522570KUq.onSuccess(str);
                                    return;
                                }
                                return;
                            }
                            IMLog2.LIZJ(iMModuleTag3, "download suc decrypt error");
                            InterfaceC522570KUq interfaceC522570KUq2 = r5;
                            if (interfaceC522570KUq2 == null) {
                                return;
                            }
                            interfaceC522570KUq2.onFail("");
                            return;
                        }
                        final IMFacialPicDownloadViewModel2 iMFacialPicDownloadViewModel2 = this;
                        final String str3 = strLIZ2;
                        final String str4 = str2;
                        final String str5 = strLIZLLL2;
                        final InterfaceC522570KUq interfaceC522570KUq3 = r5;
                        final String str6 = str;
                        ImTask.callInBackground("IMFacialPicDownloadUtils_onSuccessed", new Callable() { // from class: X.0KUp
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                if (iMFacialPicDownloadViewModel2.bl1(str3, str4, str5)) {
                                    InterfaceC522570KUq interfaceC522570KUq4 = interfaceC522570KUq3;
                                    if (interfaceC522570KUq4 != null) {
                                        interfaceC522570KUq4.onSuccess(str6);
                                        return Unit.INSTANCE;
                                    }
                                    return null;
                                }
                                IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "download suc decrypt error");
                                InterfaceC522570KUq interfaceC522570KUq5 = interfaceC522570KUq3;
                                if (interfaceC522570KUq5 != null) {
                                    interfaceC522570KUq5.onFail("");
                                    return Unit.INSTANCE;
                                }
                                return null;
                            }
                        });
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        String message;
                        InterfaceC522570KUq interfaceC522570KUq = r5;
                        if (interfaceC522570KUq != null) {
                            String str3 = str;
                            if (baseException != null) {
                                baseException.getMessage();
                            }
                            interfaceC522570KUq.onFail(str3);
                        }
                        IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_MANGGUO_CARD;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("download onFailed msg=");
                        if (baseException != null) {
                            message = baseException.getMessage();
                        } else {
                            message = null;
                        }
                        sb3.append(message);
                        IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
                    }
                };
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                C19586211dJ c19586211dJWith = platformAbility.getDownload().with(str);
                c19586211dJWith.LIZIZ.savePath(this.a);
                c19586211dJWith.LIZIZ.name(strLIZLLL2);
                c19586211dJWith.LIZIZ.retryCount(3);
                c19586211dJWith.LJJIJIIJI();
                c19586211dJWith.LIZIZ.monitorScene("im_facial_download_origin_pic_from_im");
                if (SpringFacialSettings.LIZ().getDownloadImgBySubThread()) {
                    c19586211dJWith.LJJIJIL(iDownloadListener);
                } else {
                    c19586211dJWith.LJJIIZ(iDownloadListener);
                }
                int iLJIILLIIL = c19586211dJWith.LJIILLIIL();
                ((ArrayList) this.c).add(Integer.valueOf(iLJIILLIIL));
                platformAbility.getDownload().restart(iLJIILLIIL);
                return;
            }
            return;
        }
        IMLog2.LIZJ(IMModuleTag.RECOGNIZE_SENSE, "downloadAndDecrypt url is null");
        if (function1 != null) {
            function1.invoke("");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean bl1(java.lang.String r8, java.lang.String r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_MANGGUO_CARD
            java.lang.String r0 = "download onSuccessed, do decryptFile"
            r6 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.a
            r1.append(r0)
            r1.append(r10)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "encryptFilePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r8 == 0) goto L6f
            if (r9 == 0) goto L6f
            byte[] r1 = cl1(r5)     // Catch: java.lang.Exception -> L55
            if (r1 == 0) goto L6f
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()     // Catch: java.lang.Exception -> L55
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()     // Catch: java.lang.Exception -> L55
            android.util.Pair r1 = r0.decrypt(r1, r8)     // Catch: java.lang.Exception -> L55
            java.lang.Object r2 = r1.first     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = "first"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L55
            byte[] r2 = (byte[]) r2     // Catch: java.lang.Exception -> L55
            java.lang.Object r1 = r1.second     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = "second"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L55
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Exception -> L55
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = r7.b     // Catch: java.lang.Exception -> L55
            boolean r3 = dl1(r1, r0, r10, r2)     // Catch: java.lang.Exception -> L55
            goto L70
        L55:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.i.man3.ans.imf"
            java.lang.String r0 = "dec1fi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_MANGGUO_CARD
            java.lang.String r1 = android.util.Log.getStackTraceString(r4)
            java.lang.String r0 = "getStackTraceString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r1)
        L6f:
            r3 = 0
        L70:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_MANGGUO_CARD
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "download onSuccessed, do decryptFile, res="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r6)
            java.io.File r1 = new java.io.File
            r1.<init>(r5)
            boolean r0 = r1.isFile()
            if (r0 == 0) goto L99
            boolean r0 = r1.exists()
            if (r0 == 0) goto L99
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1)
        L99:
            java.lang.String r0 = "download onSuccessed, deleteFile"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.mangguo.answer.IMFacialPicDownloadViewModel2.bl1(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static boolean dl1(int i, String str, String str2, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        new StringBuilder();
        File file = new File(O.C(str, str2));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                file.createNewFile();
                fileOutputStream = new FileOutputStream(file);
            } finally {
                th = th;
                if (fileOutputStream == null) {
                }
                fileOutputStream.close();
                throw th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            fileOutputStream.write(bArr, 0, i);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.imf", "wrstr1tfi", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            IMLog2.LIZJ(iMModuleTag, stackTraceString);
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return false;
        } catch (Throwable th) {
            th = th;
            fileOutputStream.close();
            throw th;
        }
    }
}
