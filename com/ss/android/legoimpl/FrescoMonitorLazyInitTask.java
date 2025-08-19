package com.ss.android.legoimpl;

import X.AbstractC1887630z70;
import X.AbstractC1888710z8k;
import X.AbstractC1890700zBx;
import X.C1885090z2u;
import X.C1885360z3L;
import X.C1885470z3W;
import X.C1887080z67;
import X.C1889150z9S;
import X.C1892070zEA;
import X.C1893840zH1;
import X.C1894010zHI;
import X.C1IOJ;
import X.C698002hD;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.dpf.session.fresco.ABFrescoDynamicAdjustMemoryThreshold;
import com.ss.android.ugc.aweme.image.experiment.ABDiskHasKeyOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoAnimationDetachClearOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoAnimationReuseBugfixOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoCountingMemoryCacheOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDiskCacheQueryOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoFixHeifParseOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoFixVvicDecodeOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoGpuCacheOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoImageOOMOptStrategy;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoLazyInit;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoMultiUrlCacheOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoNewResultMsgOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoPreviewBlurHashMetadata;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRGBAForPostProcessorOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoSensibleMonitorOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoSimpleDraweeViewAnrOpt;
import com.ss.android.ugc.aweme.image.experiment.ABNewHeifBitmapOptV3;
import com.ss.android.ugc.aweme.image.experiment.ABPngDecodeOpt;
import com.ss.android.ugc.aweme.image.experiment.PictureInitSizeAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.net.LightenConfigInit;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FrescoMonitorLazyInitTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (ABFrescoLazyInit.LIZ()) {
            ConcurrentHashSet concurrentHashSet = C1893840zH1.LIZ;
            FLog.setLoggingDelegate(C698002hD.LIZIZ);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (applicationContext != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getAbsolutePath());
                sb.append("/picturessr");
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                LightenConfigInit.LIZJ = strRelease;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getAbsolutePath());
                sb2.append("/picture_sharp");
                String strRelease2 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
                LightenConfigInit.LJFF = strRelease2;
            }
            if (((Boolean) PictureInitSizeAB.LIZ.getValue()).booleanValue()) {
                LightenConfigInit.LIZLLL = ScreenUtils.getFixedScreenWidth(applicationContext);
                LightenConfigInit.LJ = ScreenUtils.getFullScreenHeight(applicationContext);
                LightenConfigInit.LJI = ScreenUtils.getFixedScreenWidth(applicationContext);
                LightenConfigInit.LJII = ScreenUtils.getFullScreenHeight(applicationContext);
                C1887080z67.LIZIZ(LightenConfigInit.LIZLLL, LightenConfigInit.LJ);
            } else {
                C1887080z67.LIZIZ(LightenConfigInit.LIZLLL, LightenConfigInit.LJ);
            }
            if (((Boolean) ABPngDecodeOpt.LIZ.getValue()).booleanValue()) {
                AbstractC1888710z8k.setOptPngDecode(true);
            }
            if (((Boolean) ABDiskHasKeyOpt.LIZ.getValue()).booleanValue()) {
                C1894010zHI.LJIJJ = true;
            }
            C1893840zH1.LIZ();
            if (((Boolean) ABFrescoNewResultMsgOpt.LIZ.getValue()).booleanValue()) {
                C1885090z2u.LIZ = true;
            }
            C1893840zH1.LJI();
            if (((Boolean) ABFrescoGpuCacheOpt.LIZ.getValue()).booleanValue()) {
                C1885090z2u.LIZ = true;
            }
            C1893840zH1.LIZLLL();
            if (((Boolean) ABFrescoImageOOMOptStrategy.LIZ.getValue()).booleanValue()) {
                AbstractC1887630z70.setStrategy(new C1885360z3L());
            }
            C1893840zH1.LJ();
            if (((Boolean) ABFrescoDynamicAdjustMemoryThreshold.LIZ.getValue()).booleanValue()) {
                AbstractC1890700zBx.setStrategy(new C1IOJ());
            }
            C1892070zEA c1892070zEA = C1892070zEA.a;
            if (C1892070zEA.LIZ()) {
                AppStatusManager.getInstance().registerAppSwitchListener(c1892070zEA);
            }
            C1893840zH1.LJIILIIL();
            C1893840zH1.LJIIL();
            Fresco.setCanReInitialize(false);
            String str = (String) ABFrescoPreviewBlurHashMetadata.LIZ.getValue();
            if (!TextUtils.isEmpty(str)) {
                C1885470z3W.setGlobalMetaData(str);
            }
            C1889150z9S.setMultiUrlCacheOpt(((Boolean) ABFrescoMultiUrlCacheOpt.LIZ.getValue()).booleanValue());
            if (((Boolean) ABNewHeifBitmapOptV3.LIZ.getValue()).booleanValue()) {
                C1889150z9S.setUseUltimateOptHeifBitmap(true);
            }
            C1893840zH1.LJIILJJIL();
            if (((Boolean) ABFrescoSimpleDraweeViewAnrOpt.LIZ.getValue()).booleanValue()) {
                C1889150z9S.setOptSimpleDraweeViewAnr(true);
            }
            if (((Boolean) ABFrescoCountingMemoryCacheOpt.LIZ.getValue()).booleanValue()) {
                CountingMemoryCache.isForceRunInSubThread = true;
            }
            if (((Boolean) ABFrescoRGBAForPostProcessorOpt.LIZ.getValue()).booleanValue()) {
                C1889150z9S.setOptRgbaForPostProcessor(true);
            }
            if (((Boolean) ABFrescoSensibleMonitorOpt.LIZ.getValue()).booleanValue()) {
                C1889150z9S.setOptSensibleMonitor(true);
            }
            if (((Boolean) ABFrescoDiskCacheQueryOpt.LIZ.getValue()).booleanValue()) {
                C1889150z9S.setIsFallBackMainDisk(true);
            }
            if (((Boolean) ABFrescoAnimationReuseBugfixOpt.LIZ.getValue()).booleanValue()) {
                AnimatedFactoryV2Impl.setAnimationCachingStrategy(2);
            }
            if (((Boolean) ABFrescoAnimationDetachClearOpt.LIZ.getValue()).booleanValue()) {
                C1889150z9S.setOptAnimCacheClear(true);
            }
            if (((Boolean) ABFrescoFixVvicDecodeOpt.LIZ.getValue()).booleanValue()) {
                C1889150z9S.setFixVvicDecode(true);
            }
            if (((Boolean) ABFrescoFixHeifParseOpt.LIZ.getValue()).booleanValue()) {
                C1889150z9S.setOptHeifParse(true);
            }
            C1893840zH1.LJFF();
            Lighten.LIZ.lazyInitOnBootFinish();
        }
    }
}
