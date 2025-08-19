package com.ss.android.ugc.aweme.services;

import X.AbstractC1023460cdB;
import X.C0RIJ;
import X.C423330Gc4;
import X.InterfaceC730810Seq;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.services.external.DuetMobEventConfig;
import com.ss.android.ugc.aweme.services.external.IDownloadCallback;
import com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VEDownloaderConfig;
import com.ss.android.vesdk.VEFileDownloader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes47.dex */
public final class DuetAndDuetSingServiceImpl implements IDuetAndDuetSingService {
    public static final Companion Companion = new Companion();
    public static final Lazy<DuetAndDuetSingServiceImpl> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(439));
    public static int currentItemOfDuetSingPage;
    public static boolean needRecreate;

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public String recreateUrl() {
        return "snssdk1128://studio/create?shoot_way=duet_page_recreate";
    }

    public static final class Companion {
        public final int getCurrentItemOfDuetSingPage() {
            return DuetAndDuetSingServiceImpl.currentItemOfDuetSingPage;
        }

        public final boolean getNeedRecreate() {
            return DuetAndDuetSingServiceImpl.needRecreate;
        }

        public final DuetAndDuetSingServiceImpl getINSTANCE() {
            return DuetAndDuetSingServiceImpl.INSTANCE$delegate.getValue();
        }

        public final void setCurrentItemOfDuetSingPage(int i) {
            DuetAndDuetSingServiceImpl.currentItemOfDuetSingPage = i;
        }

        public final void setNeedRecreate(boolean z) {
            DuetAndDuetSingServiceImpl.needRecreate = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public boolean canRecreate() {
        return needRecreate;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public int currentItemOfDuetSingPage() {
        return currentItemOfDuetSingPage;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public boolean enablePartialDownload() {
        return ABManager.getInstance().getBooleanValue(true, "duet_video_partial_downloader", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void quitRecordPage() {
        EventBus.getDefault().post(new C0RIJ(false));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void markRecreate(boolean z) {
        needRecreate = z;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void stashDuetSingPage(int i) {
        currentItemOfDuetSingPage = i;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void setListModelForMemoryStation(AbstractC1023460cdB<?, ?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ToolsDetailServiceImpl.LJJIJIIJI().setListModelForMemoryStation(model);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void mobEvent(DuetMobEventConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        CreativeMonitorExperiment.LJII(config.getEventName(), new ALambdaS928S0100000_44(config, BuildConfig.VERSION_CODE));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public boolean partialDownloadVideo(String url, final String dir, String cachePath, long j, long j2, final IDownloadCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VEFileDownloader vEFileDownloader = new VEFileDownloader();
        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFileDownloader url=");
        sb.append(url);
        sb.append(", dir=");
        sb.append(dir);
        sb.append(", cachePath=");
        sb.append(cachePath);
        sb.append(", externalFirstSegOffset=");
        sb.append(j);
        sb.append(", externalMediaSize=");
        sb.append(j2);
        ToolsLogUtil.i(c423330Gc4, StringBuilderCache.release(sb));
        VEDownloaderConfig vEDownloaderConfig = new VEDownloaderConfig(url, dir, null, cachePath, j, j2);
        vEDownloaderConfig.needSaveFile = true;
        return vEFileDownloader.createFileDownload(vEDownloaderConfig, new InterfaceC730810Seq() { // from class: com.ss.android.ugc.aweme.services.DuetAndDuetSingServiceImpl$partialDownloadVideo$result$1
            @Override // X.InterfaceC730810Seq
            public void onConnected(String str) {
            }

            @Override // X.InterfaceC730810Seq
            public void onOpenResult(String str, boolean z) {
            }

            @Override // X.InterfaceC730810Seq
            public void onProgress(String str, float f) {
            }

            @Override // X.InterfaceC730810Seq
            public void onFinished(String str) {
                callback.onFinished(VEFileDownloader.getFilePathWithUrl(dir, str, null));
            }

            @Override // X.InterfaceC730810Seq
            public void onError(String str, int i, int i2, String str2) {
                callback.onError(str, i, i2, str2);
            }
        });
    }
}
