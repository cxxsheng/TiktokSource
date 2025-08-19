package com.ss.android.ugc.aweme.feed.share.task.downLoad;

import X.AbstractC20734715yA;
import X.C1918400zud;
import X.C20050113Qi;
import X.C20733815y1;
import X.C20733915y2;
import X.C20736215yP;
import X.C20736315yQ;
import X.C20737015yX;
import X.C20737115yY;
import X.C20737715ye;
import X.C536020KtR;
import X.InterfaceC20731315xc;
import X.InterfaceC20737215yZ;
import X.InterfaceC20737315ya;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.share.task.downLoad.DownloadLivePhotoExecutor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DownloadLivePhotoExecutor implements InterfaceC20737215yZ {
    public static final DownloadLivePhotoExecutor LIZ = new DownloadLivePhotoExecutor();
    public static final String LIZIZ = UGFileUtilsKt.getStorageDir("/share/multiImage", false);
    public static final Object LIZJ = new Object();

    public static final class DownLoadListener extends AbsDownloadListener {
        public final AbstractC20734715yA a;
        public final InterfaceC20737315ya b;
        public final int c;

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onCanceled(final DownloadInfo downloadInfo) {
            this.a.LJFF(new Runnable() { // from class: X.15yC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloader Canceled");
                    DownloadInfo downloadInfo2 = downloadInfo;
                    if (downloadInfo2 != null) {
                        numValueOf = Integer.valueOf(downloadInfo2.getId());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(' ');
                    sb.append(downloadInfo);
                    CrashlyticsWrapper.log(4, "DownloadLiveExecutor", StringBuilderCache.release(sb));
                    DownloadLivePhotoExecutor.DownLoadListener downLoadListener = this;
                    InterfaceC20737315ya interfaceC20737315ya = downLoadListener.b;
                    if (interfaceC20737315ya != null) {
                        interfaceC20737315ya.LIZIZ(downLoadListener.a);
                    }
                }
            });
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onProgress(final DownloadInfo downloadInfo) {
            this.a.LJFF(new Runnable() { // from class: X.15yK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloader Progress ");
                    DownloadInfo downloadInfo2 = downloadInfo;
                    if (downloadInfo2 != null) {
                        numValueOf = Integer.valueOf(downloadInfo2.getId());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(' ');
                    sb.append(downloadInfo);
                    StringBuilderCache.release(sb);
                    InterfaceC20737315ya interfaceC20737315ya = this.b;
                    if (interfaceC20737315ya != null) {
                        interfaceC20737315ya.LIZ();
                    }
                }
            });
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onStart(DownloadInfo downloadInfo) {
            Integer numValueOf;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloader Start ");
            if (downloadInfo != null) {
                numValueOf = Integer.valueOf(downloadInfo.getId());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(' ');
            sb.append(downloadInfo);
            StringBuilderCache.release(sb);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onSuccessed(final DownloadInfo downloadInfo) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloader Successed ");
            sb.append(downloadInfo);
            CrashlyticsWrapper.log(3, "DownloadLiveExecutor", StringBuilderCache.release(sb));
            this.a.LJFF(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.share.task.downLoad.DownloadLivePhotoExecutor$DownLoadListener$onSuccessed$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C20733915y2 c20733915y2;
                    C20733915y2 c20733915y22;
                    Aweme aweme;
                    C20733915y2 c20733915y23;
                    C20733915y2 c20733915y24;
                    DownloadInfo downloadInfo2 = downloadInfo;
                    if (downloadInfo2 == null) {
                        return;
                    }
                    String value = downloadInfo2.getTargetFilePath();
                    if (TextUtils.isEmpty(value)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("downloader failed because filepath is empty");
                        sb2.append(value);
                        sb2.append(' ');
                        sb2.append(downloadInfo);
                        CrashlyticsWrapper.log(6, "DownloadLiveExecutor", StringBuilderCache.release(sb2));
                        DownloadLivePhotoExecutor.DownLoadListener downLoadListener = this;
                        InterfaceC20737315ya interfaceC20737315ya = downLoadListener.b;
                        if (interfaceC20737315ya != null) {
                            interfaceC20737315ya.LJ(1, downLoadListener.a);
                            return;
                        }
                        return;
                    }
                    if (!UGFileUtilsKt.checkFileExists(value)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("downloader failed because file is null bd ");
                        sb3.append(value);
                        sb3.append(' ');
                        sb3.append(downloadInfo);
                        CrashlyticsWrapper.log(5, "DownloadLiveExecutor", StringBuilderCache.release(sb3));
                        DownloadLivePhotoExecutor.DownLoadListener downLoadListener2 = this;
                        InterfaceC20737315ya interfaceC20737315ya2 = downLoadListener2.b;
                        if (interfaceC20737315ya2 != null) {
                            interfaceC20737315ya2.LJ(1, downLoadListener2.a);
                            return;
                        }
                        return;
                    }
                    C1918400zud c1918400zudLJJJZ = null;
                    if (Intrinsics.areEqual(this.a.LJIIIIZZ.LIZIZ, C20737015yX.LIZ)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("downloader Successed");
                        sb4.append(downloadInfo.getId());
                        CrashlyticsWrapper.log(3, "DownloadLiveExecutor", StringBuilderCache.release(sb4));
                        DownloadLivePhotoExecutor.DownLoadListener downLoadListener3 = this;
                        if (downLoadListener3.c == 1) {
                            AbstractC20734715yA abstractC20734715yA = downLoadListener3.a;
                            if ((abstractC20734715yA instanceof C20733915y2) && (c20733915y24 = (C20733915y2) abstractC20734715yA) != null) {
                                Intrinsics.checkNotNull(value);
                                Intrinsics.checkNotNullParameter(value, "<set-?>");
                                c20733915y24.LJIIZILJ = value;
                            }
                        } else {
                            AbstractC20734715yA abstractC20734715yA2 = downLoadListener3.a;
                            if ((abstractC20734715yA2 instanceof C20733915y2) && abstractC20734715yA2 != null) {
                                Intrinsics.checkNotNull(value);
                                Intrinsics.checkNotNullParameter(value, "value");
                                abstractC20734715yA2.LIZJ = value;
                            }
                        }
                        DownloadLivePhotoExecutor.DownLoadListener downLoadListener4 = this;
                        InterfaceC20737315ya interfaceC20737315ya3 = downLoadListener4.b;
                        if (interfaceC20737315ya3 != null) {
                            interfaceC20737315ya3.LIZJ(downLoadListener4.a);
                            return;
                        }
                        return;
                    }
                    DownloadLivePhotoExecutor.DownLoadListener downLoadListener5 = this;
                    if (downLoadListener5.c == 1) {
                        AbstractC20734715yA abstractC20734715yA3 = downLoadListener5.a;
                        if ((abstractC20734715yA3 instanceof C20733915y2) && (c20733915y23 = (C20733915y2) abstractC20734715yA3) != null) {
                            Intrinsics.checkNotNull(value);
                            Intrinsics.checkNotNullParameter(value, "<set-?>");
                            c20733915y23.LJIIZILJ = value;
                        }
                        DownloadLivePhotoExecutor.DownLoadListener downLoadListener6 = this;
                        InterfaceC20737315ya interfaceC20737315ya4 = downLoadListener6.b;
                        if (interfaceC20737315ya4 != null) {
                            interfaceC20737315ya4.LIZJ(downLoadListener6.a);
                            return;
                        }
                        return;
                    }
                    if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableVEAddLiveVideoWaterMark()) {
                        AbstractC20734715yA abstractC20734715yA4 = this.a;
                        if ((abstractC20734715yA4 instanceof C20733915y2) && (c20733915y2 = (C20733915y2) abstractC20734715yA4) != null && c20733915y2.LJIILJJIL && !((C20733915y2) abstractC20734715yA4).LJII()) {
                            DownloadLivePhotoExecutor.DownLoadListener downLoadListener7 = this;
                            DownloadInfo downloadInfo3 = downloadInfo;
                            final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(downLoadListener7, 231);
                            final ALambdaS926S0100000_42 aLambdaS926S0100000_422 = new ALambdaS926S0100000_42(this, 232);
                            downLoadListener7.getClass();
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            InterfaceC20731315xc interfaceC20731315xc = new InterfaceC20731315xc() { // from class: X.0KtM
                                @Override // X.InterfaceC20731315xc
                                public final void onProgress(int i) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("[composeWaterMark] progress:");
                                    sb5.append(i);
                                    CrashlyticsWrapper.log(3, "DownloadLiveExecutor", StringBuilderCache.release(sb5));
                                }

                                @Override // X.InterfaceC20731315xc
                                public final void onError(int i) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("[composeWaterMark] onError errorCode:");
                                    sb5.append(i);
                                    sb5.append(" cost:");
                                    sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb5.append("ms.");
                                    CrashlyticsWrapper.log(6, "DownloadLiveExecutor", StringBuilderCache.release(sb5));
                                    aLambdaS926S0100000_422.invoke(Integer.valueOf(i));
                                }

                                @Override // X.InterfaceC20731315xc
                                public final void onSuccess(String path) {
                                    Intrinsics.checkNotNullParameter(path, "path");
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("[composeWaterMark] onSuccess, targetPath:");
                                    sb5.append(path);
                                    sb5.append(" cost:");
                                    sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb5.append("ms.");
                                    CrashlyticsWrapper.log(3, "DownloadLiveExecutor", StringBuilderCache.release(sb5));
                                    aLambdaS926S0100000_42.invoke(path);
                                }
                            };
                            StringBuilder sb5 = StringBuilderCache.get();
                            String str = DownloadLivePhotoExecutor.LIZIZ;
                            sb5.append(str);
                            String str2 = File.separator;
                            sb5.append(str2);
                            sb5.append(FilesKt__UtilsKt.getNameWithoutExtension(new File(downloadInfo3.getTargetFilePath())));
                            sb5.append("_with_watermark.mp4");
                            String strRelease = StringBuilderCache.release(sb5);
                            if (!FileHelper.LIZ(strRelease)) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(str);
                                sb6.append(str2);
                                FileHelper.LIZJ(StringBuilderCache.release(sb6), false);
                            }
                            final C536020KtR c536020KtR = new C536020KtR();
                            c536020KtR.LIZ = downloadInfo3.getTargetFilePath();
                            c536020KtR.LIZIZ = strRelease;
                            c536020KtR.LJ = true;
                            c536020KtR.LJFF = false;
                            c536020KtR.LJI = interfaceC20731315xc;
                            c536020KtR.LJII = false;
                            AbstractC20734715yA abstractC20734715yA5 = downLoadListener7.a;
                            if ((abstractC20734715yA5 instanceof C20733915y2) && (c20733915y22 = (C20733915y2) abstractC20734715yA5) != null && (aweme = c20733915y22.LJIILL) != null) {
                                User author = aweme.getAuthor();
                                if (author != null) {
                                    c1918400zudLJJJZ = ShareDependServiceImpl.LJJLIIIJ().LJJJZ(author);
                                }
                                Video video = ((C20733915y2) downLoadListener7.a).LJIILLIIL;
                                c536020KtR.LIZJ = c1918400zudLJJJZ;
                                c536020KtR.LIZLLL = video;
                            }
                            Hive.INSTANCE.loadService(IExternalService.class).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0JcN
                                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                                public final void onSuccess(Object obj, String str3) {
                                    ((IExternalService) obj).abilityService().waterMarkService().waterMark(c536020KtR);
                                }
                            }).requireByUser("composeWaterMark");
                            return;
                        }
                    }
                    AbstractC20734715yA abstractC20734715yA6 = this.a;
                    if ((abstractC20734715yA6 instanceof C20733915y2) && abstractC20734715yA6 != null) {
                        Intrinsics.checkNotNull(value);
                        Intrinsics.checkNotNullParameter(value, "value");
                        abstractC20734715yA6.LIZJ = value;
                    }
                    DownloadLivePhotoExecutor.DownLoadListener downLoadListener8 = this;
                    InterfaceC20737315ya interfaceC20737315ya5 = downLoadListener8.b;
                    if (interfaceC20737315ya5 == null) {
                        return;
                    }
                    interfaceC20737315ya5.LIZJ(downLoadListener8.a);
                }
            });
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onFailed(final DownloadInfo downloadInfo, final BaseException baseException) {
            this.a.LJFF(new Runnable() { // from class: X.15yB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloader Failed! id:");
                    DownloadInfo downloadInfo2 = downloadInfo;
                    if (downloadInfo2 != null) {
                        numValueOf = Integer.valueOf(downloadInfo2.getId());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" entity:");
                    sb.append(downloadInfo);
                    sb.append(" , cause:");
                    sb.append(baseException);
                    sb.append('.');
                    CrashlyticsWrapper.log(6, "DownloadLiveExecutor", StringBuilderCache.release(sb));
                    CrashlyticsWrapper.log(6, "DownloadLiveExecutor", Log.getStackTraceString(baseException));
                    DownloadLivePhotoExecutor.DownLoadListener downLoadListener = this;
                    InterfaceC20737315ya interfaceC20737315ya = downLoadListener.b;
                    if (interfaceC20737315ya != null) {
                        interfaceC20737315ya.LJ(1, downLoadListener.a);
                    }
                }
            });
        }

        public DownLoadListener(AbstractC20734715yA task, C20736315yQ c20736315yQ, int i) {
            Intrinsics.checkNotNullParameter(task, "task");
            this.a = task;
            this.b = c20736315yQ;
            this.c = i;
        }
    }

    @Override // X.InterfaceC20737215yZ
    public final boolean LIZIZ(AbstractC20734715yA task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C20733915y2 c20733915y2 = (C20733915y2) task;
        if (Intrinsics.areEqual(task.LJIIIIZZ.LIZIZ, C20737115yY.LIZ)) {
            synchronized (LIZJ) {
                if (!((C20733915y2) task).LJIILJJIL) {
                    CrashlyticsWrapper.log(4, "DownloadLiveExecutor", "download live photo isFinish: ");
                    return true;
                }
                boolean zLIZ = C20733815y1.LIZ.LIZ(c20733915y2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("encode live photo isFinish: ");
                sb.append(zLIZ);
                CrashlyticsWrapper.log(4, "DownloadLiveExecutor", StringBuilderCache.release(sb));
                return zLIZ;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.15yQ] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.15yQ] */
    @Override // X.InterfaceC20737215yZ
    public final void LIZ(final AbstractC20734715yA task, final C20736215yP c20736215yP) {
        List<String> list;
        String str;
        List<String> arrayList;
        List<String> list2;
        ArrayList arrayList2;
        Video video;
        Intrinsics.checkNotNullParameter(task, "task");
        UrlModel urlModelLJ = task.LJ();
        ImageUrlStruct imageUrlStructLIZJ = task.LIZJ();
        String strLIZLLL = task.LIZLLL();
        String str2 = "";
        if (Intrinsics.areEqual(strLIZLLL, "")) {
            c20736215yP.LJ(1, task);
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger();
        ?? r9 = new InterfaceC20737315ya() { // from class: X.15yQ
            @Override // X.InterfaceC20737315ya
            public final void LIZ() {
                InterfaceC20737315ya interfaceC20737315ya = c20736215yP;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LIZ();
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZIZ(AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20737315ya interfaceC20737315ya = c20736215yP;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LIZIZ(task);
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZLLL(AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20737315ya interfaceC20737315ya = c20736215yP;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LIZLLL(task);
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZJ(AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20737315ya interfaceC20737315ya;
                if (atomicInteger.incrementAndGet() >= 2 && (interfaceC20737315ya = c20736215yP) != null) {
                    interfaceC20737315ya.LIZJ(task);
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LJ(int i, AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20737315ya interfaceC20737315ya = c20736215yP;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LJ(1, abstractC20734715yA);
                }
            }
        };
        String strMd5Hex = DigestUtils.md5Hex(strLIZLLL);
        Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(strLIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strMd5Hex);
        sb.append(".mp4");
        absDownloadTaskWith.name(StringBuilderCache.release(sb));
        absDownloadTaskWith.savePath(LIZIZ);
        absDownloadTaskWith.monitorScene("ug_image_share");
        absDownloadTaskWith.retryCount(task.LIZIZ);
        absDownloadTaskWith.subThreadListener(new DownLoadListener(task, r9, 2));
        absDownloadTaskWith.autoRemoveListener(true);
        C20733915y2 c20733915y2 = null;
        if (urlModelLJ != null) {
            List<String> urlList = urlModelLJ.getUrlList();
            if (urlList != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urlList, 10));
                for (String str3 : urlList) {
                    if (imageUrlStructLIZJ != null) {
                        video = imageUrlStructLIZJ.video;
                    } else {
                        video = null;
                    }
                    String strLIZIZ = C20737715ye.LIZIZ(C20050113Qi.LIZJ(str3), video);
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    arrayList2.add(strLIZIZ);
                }
            } else {
                arrayList2 = null;
            }
            absDownloadTaskWith.LIZJ(arrayList2);
            absDownloadTaskWith.LJJIJIIJIL = task.LIZIZ;
        }
        absDownloadTaskWith.download();
        ?? r4 = new InterfaceC20737315ya() { // from class: X.15yQ
            @Override // X.InterfaceC20737315ya
            public final void LIZ() {
                InterfaceC20737315ya interfaceC20737315ya = c20736215yP;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LIZ();
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZIZ(AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20737315ya interfaceC20737315ya = c20736215yP;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LIZIZ(task);
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZLLL(AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20737315ya interfaceC20737315ya = c20736215yP;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LIZLLL(task);
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZJ(AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20737315ya interfaceC20737315ya;
                if (atomicInteger.incrementAndGet() >= 2 && (interfaceC20737315ya = c20736215yP) != null) {
                    interfaceC20737315ya.LIZJ(task);
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LJ(int i, AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20737315ya interfaceC20737315ya = c20736215yP;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LJ(1, abstractC20734715yA);
                }
            }
        };
        if (task instanceof C20733915y2) {
            c20733915y2 = (C20733915y2) task;
        }
        if (c20733915y2 == null || !c20733915y2.LJII() ? !(imageUrlStructLIZJ == null || (list = imageUrlStructLIZJ.downloadUrlList) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) : !(imageUrlStructLIZJ == null || (list2 = imageUrlStructLIZJ.urlList) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null)) {
            str2 = str;
        }
        AbsDownloadTask absDownloadTaskWith2 = DownloadServiceManager.INSTANCE.getDownloadService().with(str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strMd5Hex);
        sb2.append(".temp");
        absDownloadTaskWith2.name(StringBuilderCache.release(sb2));
        absDownloadTaskWith2.savePath(LIZIZ);
        absDownloadTaskWith2.monitorScene("ug_image_share");
        absDownloadTaskWith2.retryCount(task.LIZIZ);
        absDownloadTaskWith2.subThreadListener(new DownLoadListener(task, r4, 1));
        absDownloadTaskWith2.autoRemoveListener(true);
        if (imageUrlStructLIZJ != null) {
            List<String> list3 = imageUrlStructLIZJ.downloadUrlList;
            if (list3 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3)) == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.isEmpty()) {
                arrayList.remove(0);
            }
            absDownloadTaskWith2.LIZJ(arrayList);
            absDownloadTaskWith2.LJJIJIIJIL = task.LIZIZ;
        }
        absDownloadTaskWith2.download();
    }
}
