package com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit;

import X.C1897580zN3;
import X.C2317371Fga;
import X.C763880Tr5;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC763930TrA;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit.ChapterVideoDownLoadComponent;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChapterVideoDownLoadComponent extends LogicComponent<InterfaceC763930TrA> implements InterfaceC763930TrA, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final IChapterEditData b;
    public final List<Function0<Unit>> c;
    public final List<Function1<Integer, Unit>> d;
    public final List<Function0<Unit>> e;
    public final C1897580zN3 f;
    public boolean g;
    public final InfiniChapterEditData h;
    public final ChapterReeditData i;
    public AbsDownloadTask j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12419m;
    public Disposable n;
    public final String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f12420t;
    public boolean u;
    public final C763880Tr5 v;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        AbsDownloadTask absDownloadTask = this.j;
        if (absDownloadTask != null) {
            absDownloadTask.mainThreadListener(null);
        }
    }

    @Override // X.InterfaceC763930TrA
    public final void cancel() {
        ((ArrayList) this.c).clear();
        ((ArrayList) this.e).clear();
        ((ArrayList) this.d).clear();
        if (this.l && this.j != null) {
            DownloadServiceManager.INSTANCE.getDownloadService().cancel(this.k);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        int iDownload;
        super.onCreate();
        if (!this.g && !s0() && !this.l && !this.f12419m) {
            this.f12419m = true;
            AbsDownloadTask absDownloadTask = this.j;
            if (absDownloadTask != null) {
                iDownload = absDownloadTask.download();
            } else {
                iDownload = 0;
            }
            this.k = iDownload;
        }
    }

    public final boolean s0() {
        if (!this.u) {
            return false;
        }
        String str = this.s;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadPath");
            str = null;
        }
        boolean zLIZJ = FileUtils.LIZJ(str);
        this.g = zLIZJ;
        if (zLIZJ) {
            this.n = Single.create(new SingleOnSubscribe() { // from class: X.0TiM
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<CreationData> it) {
                    PaymentReeditData paymentReeditData;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String str3 = this.LIZ.s;
                    String str4 = null;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("downloadPath");
                        str3 = null;
                    }
                    ChapterReeditData chapterReeditData = this.LIZ.i;
                    if (chapterReeditData != null && (paymentReeditData = chapterReeditData.getPaymentReeditData()) != null && paymentReeditData.isPaidVideo()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strDecodeSpade = VEUtils.decodeSpade(this.LIZ.i.getPaymentReeditData().getDecryptionKey());
                        String str5 = this.LIZ.s;
                        if (str5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadPath");
                            str5 = null;
                        }
                        String str6 = this.LIZ.f12420t;
                        if (str6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadPathU");
                            str6 = null;
                        }
                        if (VEUtils.decryptVideo(str5, str6, strDecodeSpade) == 0) {
                            String str7 = this.LIZ.f12420t;
                            if (str7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("downloadPathU");
                            } else {
                                str4 = str7;
                            }
                            str3 = str4;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepareMediaData: decrypt video end, cost:");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilderCache.release(sb);
                    }
                    IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
                    Activity activityLJ = C2274291DtI.LJ(this.LIZ);
                    ChapterVideoDownLoadComponent chapterVideoDownLoadComponent = this.LIZ;
                    ObjectContainer objectContainer = chapterVideoDownLoadComponent.a;
                    String creationId = chapterVideoDownLoadComponent.b.getCreationId();
                    if (creationId == null) {
                        creationId = "";
                    }
                    BaseShortVideoContext baseShortVideoContextImportMediaToCreationData = iAVPublishServicePublishService.importMediaToCreationData(activityLJ, objectContainer, creationId, CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(str3, 2)), false);
                    if (!(baseShortVideoContextImportMediaToCreationData instanceof CreationData)) {
                        it.onError(new ClassCastException());
                    } else {
                        it.onSuccess(baseShortVideoContextImportMediaToCreationData);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 101), 15), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 102), 15));
            return true;
        }
        IDownloadService downloadService = DownloadServiceManager.INSTANCE.getDownloadService();
        String str3 = this.p;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
            str3 = null;
        }
        AbsDownloadTask absDownloadTaskWith = downloadService.with(str3);
        String str4 = this.r;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileName");
        } else {
            str2 = str4;
        }
        absDownloadTaskWith.name(str2);
        absDownloadTaskWith.needCommonParams(true);
        absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("tools_publish", UGCMonitor.TYPE_VIDEO));
        absDownloadTaskWith.savePath(this.o);
        absDownloadTaskWith.retryCount(3);
        absDownloadTaskWith.autoDeleteAfterFailed(true);
        absDownloadTaskWith.mainThreadListener(this.v);
        absDownloadTaskWith.monitorScene("tools_publish");
        this.j = absDownloadTaskWith;
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Tr5] */
    public ChapterVideoDownLoadComponent(ObjectContainer diContainer, IChapterEditData chapterEditData) {
        InfiniChapterEditData infiniChapterEditData;
        InfiniChapterEditData infiniChapterEditData2;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(chapterEditData, "chapterEditData");
        this.a = diContainer;
        this.b = chapterEditData;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        ChapterReeditData chapterReeditData = null;
        this.f = (C1897580zN3) diContainer.LJII(null, C1897580zN3.class);
        if (chapterEditData instanceof InfiniChapterEditData) {
            infiniChapterEditData = (InfiniChapterEditData) chapterEditData;
        } else {
            infiniChapterEditData = null;
        }
        this.h = infiniChapterEditData;
        if ((chapterEditData instanceof InfiniChapterEditData) && (infiniChapterEditData2 = (InfiniChapterEditData) chapterEditData) != null) {
            chapterReeditData = infiniChapterEditData2.getChapterReeditData();
        }
        this.i = chapterReeditData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ).getAbsolutePath());
        sb.append(File.separator);
        sb.append("edit_aweme");
        String strRelease = StringBuilderCache.release(sb);
        if (!new File(strRelease).exists()) {
            new File(strRelease).mkdirs();
        }
        this.o = strRelease;
        this.v = new AbsDownloadListener() { // from class: X.0Tr5
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                ChapterVideoDownLoadComponent chapterVideoDownLoadComponent = this.a;
                chapterVideoDownLoadComponent.l = false;
                chapterVideoDownLoadComponent.f12419m = false;
                ((ArrayList) chapterVideoDownLoadComponent.d).clear();
                ((ArrayList) this.a.c).clear();
                ((ArrayList) this.a.e).clear();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                ChapterVideoDownLoadComponent chapterVideoDownLoadComponent = this.a;
                chapterVideoDownLoadComponent.l = true;
                Iterator<Function1<Integer, Unit>> it = chapterVideoDownLoadComponent.d.iterator();
                while (it.hasNext()) {
                    it.next().invoke(Integer.valueOf(entity.getDownloadProcess()));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                ChapterVideoDownLoadComponent chapterVideoDownLoadComponent = this.a;
                chapterVideoDownLoadComponent.l = false;
                chapterVideoDownLoadComponent.f12419m = false;
                Iterator<Function1<Integer, Unit>> it = chapterVideoDownLoadComponent.d.iterator();
                while (it.hasNext()) {
                    it.next().invoke(100);
                }
                this.a.s0();
                ((ArrayList) this.a.d).clear();
                ((ArrayList) this.a.e).clear();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                ChapterVideoDownLoadComponent chapterVideoDownLoadComponent = this.a;
                chapterVideoDownLoadComponent.l = false;
                chapterVideoDownLoadComponent.f12419m = false;
                String str = chapterVideoDownLoadComponent.s;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadPath");
                    str = null;
                }
                FileUtils.LJIJI(str);
                Iterator<Function0<Unit>> it = this.a.e.iterator();
                while (it.hasNext()) {
                    it.next().invoke();
                }
                ((ArrayList) this.a.d).clear();
                ((ArrayList) this.a.c).clear();
                ((ArrayList) this.a.e).clear();
            }
        };
    }
}
