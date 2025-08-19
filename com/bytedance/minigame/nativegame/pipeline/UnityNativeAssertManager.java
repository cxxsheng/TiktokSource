package com.bytedance.minigame.nativegame.pipeline;

import X.AbstractC484120Irv;
import X.C472300IXh;
import X.C473420Iaf;
import X.C473750IbC;
import X.C489900J2z;
import X.InterfaceC486690Iw4;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.bdp.unitycontainer.loading.LoadingErrorCode;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.nativegame.UnityNativeGameAbility;
import com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset;
import com.bytedance.minigame.webglgame.event.UnityWebGLErrorEvent;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.container.LaunchData;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityNativeAssertManager extends AbsNativePackageAsset {
    public static final Companion Companion = new Companion();
    public static final String TAG = "UnityNativeAssertManager";
    public final BdpAppContext appContext;
    public volatile boolean appOnBackground;
    public final AbsentValue<Boolean> bindAbilityResult;
    public final MiniAppFileDao fileDao;
    public final AtomicBoolean hasReportPkgLoadEnd;
    public final LaunchData launchData;
    public final UnityNativeAssertManager$mListener$1 mListener;
    public final MpTimeLineReporterService mpTimelineReporter;
    public final AbsentValue<Boolean> pkgEndParam;
    public volatile boolean pkgLoadSucceed;
    public final AtomicBoolean startPipeline;
    public UnityNativeGameAbility unityNativeGameAbility;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final MiniAppFileDao getFileDao() {
        return this.fileDao;
    }

    public final LaunchData getLaunchData() {
        return this.launchData;
    }

    public final MpTimeLineReporterService getMpTimelineReporter() {
        return this.mpTimelineReporter;
    }

    @Override // com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset
    public void playAgainLater() {
        BdpLogger.i(TAG, "clickPlayAgain");
        setHasCLickPlayAgain(true);
        ((MiniAppStatusService) this.appContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ(this.mListener);
        ((LaunchScheduler) this.appContext.getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.CAPSULE_BTN, "");
    }

    public final void bindAbility(AbstractC484120Irv ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        if (ability instanceof UnityNativeGameAbility) {
            this.unityNativeGameAbility = (UnityNativeGameAbility) ability;
        }
        this.bindAbilityResult.setValueIfAbsent(Boolean.TRUE);
    }

    @Override // com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset, com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPrepareStartUpAssetsReady(StarkLocations locations) {
        Intrinsics.checkNotNullParameter(locations, "locations");
        if (this.appOnBackground && getHasCLickPlayAgain()) {
            Chain.Companion.create().waitIfAbsent(this.bindAbilityResult).map(new ALambdaS948S0100000_11(this, 300)).start();
        }
        ((MiniAppStatusService) this.appContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LJFF(this.mListener);
        super.dispatchPrepareStartUpAssetsReady(locations);
        BdpLogger.i(TAG, "native game assets ready");
        Chain.Companion.create().waitIfAbsent(this.bindAbilityResult).map(new ALambdaS587S0200000_11(this, locations, 138)).start();
    }

    public final UnityNativeAssertManager start(C472300IXh gameEngineInfo) {
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        if (!this.startPipeline.compareAndSet(false, true)) {
            return this;
        }
        BdpLogger.i(TAG, "startPipeline");
        Chain chainJoin = Chain.Companion.create().map(new ALambdaS587S0200000_11(this, gameEngineInfo, 140)).join(new ALambdaS948S0100000_11(this, 301));
        chainJoin.postOnIO();
        Chain map = chainJoin.map(new ALambdaS948S0100000_11(this, 302));
        map.postOnMain();
        map.map(new ALambdaS948S0100000_11(this, 303)).start();
        return this;
    }

    @Override // com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset, com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPackageDownloadSuccess(String url, String filePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        super.dispatchPackageDownloadSuccess(url, filePath);
        this.mpTimelineReporter.addPoint("request_ttpkg_end", new Callable() { // from class: com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager.dispatchPackageDownloadSuccess.1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("name", "__APP__");
                return extraBuilder.build();
            }
        });
        this.pkgLoadSucceed = true;
    }

    @Override // com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset, com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPrepareStartUpAssetsError(String errMsg, LaunchSchedulerListener.UCResult errCode) {
        String str;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        super.dispatchPrepareStartUpAssetsError(errMsg, errCode);
        GameTimeline gameTimeline = (GameTimeline) getBdpAppContext().getService(GameTimeline.class);
        LaunchData launchData = this.launchData;
        if (launchData == null || (str = launchData.routeId) == null) {
            str = "";
        }
        gameTimeline.loadFailed(str, LoadFailedType.MiniGameInitError.INSTANCE, errMsg, UnityWebGLErrorEvent.Companion.getErrorMsg(errCode).getValue());
    }

    @Override // com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset, com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPackageDownloadError(String url, String errMsg) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        super.dispatchPackageDownloadError(url, errMsg);
        GameTimeline gameTimeline = (GameTimeline) this.appContext.getService(GameTimeline.class);
        LaunchData launchData = this.launchData;
        if (launchData == null || (str = launchData.routeId) == null) {
            str = "";
        }
        gameTimeline.loadFailed(str, LoadFailedType.PackageFailed.INSTANCE, errMsg, LoadingErrorCode.PACKAGE_DOWNLOAD_ERROR.getValue());
        C489900J2z.LIZ().LJIJ();
        this.mpTimelineReporter.addPoint("request_ttpkg_end", new Callable() { // from class: com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager.dispatchPackageDownloadError.1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("name", "__APP__");
                return extraBuilder.build();
            }
        });
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            C473750IbC.LJFF(this.appContext, "download_fail", c473420IafLIZ.LIZIZ, c473420IafLIZ.LIZ(), c473420IafLIZ.LIZIZ(), c473420IafLIZ.LIZLLL(), errMsg, c473420IafLIZ.LJIIIIZZ, c473420IafLIZ.LJ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    @Override // com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset, com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dispatchPreparingMessage(com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.PrepareMessageType r9, com.bytedance.minigame.nativegame.pipeline.StarkLocations r10) {
        /*
            r8 = this;
            java.lang.String r0 = "messageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r10 != 0) goto L8
            return
        L8:
            long r1 = java.lang.System.currentTimeMillis()
            super.dispatchPreparingMessage(r9, r10)
            com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$PrepareMessageType r0 = com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_START
            r6 = 0
            r5 = 1
            if (r0 != r9) goto L64
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r8.appContext
            java.lang.Class<com.minigame.merge.miniapp.report.gametimeline.GameTimeline> r0 = com.minigame.merge.miniapp.report.gametimeline.GameTimeline.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.report.gametimeline.GameTimeline r0 = (com.minigame.merge.miniapp.report.gametimeline.GameTimeline) r0
            r0.pkgLoadBeginForUnity()
            long r1 = java.lang.System.currentTimeMillis()
            com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams r7 = com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams.UnityPackageDownloadStart
        L28:
            if (r7 == 0) goto L38
            r10.putPkgLoadEnd(r7, r1)
            com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams r0 = com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams.UnityPackageLinkEnd
            if (r7 != r0) goto L38
            com.bytedance.bdp.appbase.chain.AbsentValue<java.lang.Boolean> r3 = r8.pkgEndParam
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.setValueIfAbsent(r0)
        L38:
            java.lang.Object[] r4 = new java.lang.Object[r5]
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#onPreparingMessage type="
            r3.append(r0)
            if (r7 == 0) goto L4b
            java.lang.String r0 = r7.toString()
            if (r0 != 0) goto L4d
        L4b:
            java.lang.String r0 = "start_game"
        L4d:
            r3.append(r0)
            java.lang.String r0 = " timestamp="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4[r6] = r0
            java.lang.String r0 = "UnityNativeAssertManager"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r4)
            return
        L64:
            com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$PrepareMessageType r0 = com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_END
            if (r0 != r9) goto L6b
            com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams r7 = com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams.UnityPackageDownloadEnd
            goto L28
        L6b:
            com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$PrepareMessageType r0 = com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.PrepareMessageType.UNZIPPING_START
            if (r0 != r9) goto L72
            com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams r7 = com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams.UnityPackageUnzipStart
            goto L28
        L72:
            com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$PrepareMessageType r0 = com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.PrepareMessageType.UNZIPPING_END
            if (r0 != r9) goto L79
            com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams r7 = com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams.UnityPackageUnzipEnd
            goto L28
        L79:
            com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$PrepareMessageType r0 = com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.PrepareMessageType.LINK_START
            if (r0 != r9) goto L80
            com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams r7 = com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams.UnityPackageLinkStart
            goto L28
        L80:
            com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$PrepareMessageType r0 = com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.PrepareMessageType.LINK_END
            if (r0 != r9) goto L87
            com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams r7 = com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams.UnityPackageLinkEnd
            goto L28
        L87:
            com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$PrepareMessageType r0 = com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.PrepareMessageType.StartingGame
            if (r0 != r9) goto Lb2
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.hasReportPkgLoadEnd
            boolean r0 = r0.compareAndSet(r6, r5)
            if (r0 == 0) goto Lb2
            com.bytedance.bdp.appbase.chain.Chain$Companion r0 = com.bytedance.bdp.appbase.chain.Chain.Companion
            com.bytedance.bdp.appbase.chain.Chain r3 = r0.create()
            com.bytedance.bdp.appbase.chain.AbsentValue<java.lang.Boolean> r0 = r8.pkgEndParam
            com.bytedance.bdp.appbase.chain.Chain r4 = r3.waitIfAbsent(r0)
            java.lang.String r0 = "set pkg load end"
            r4.trace(r0)
            kotlin.jvm.internal.ALambdaS587S0200000_11 r3 = new kotlin.jvm.internal.ALambdaS587S0200000_11
            r0 = 139(0x8b, float:1.95E-43)
            r3.<init>(r8, r10, r0)
            com.bytedance.bdp.appbase.chain.Chain r0 = r4.join(r3)
            r0.start()
        Lb2:
            r7 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager.dispatchPreparingMessage(com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$PrepareMessageType, com.bytedance.minigame.nativegame.pipeline.StarkLocations):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager$mListener$1] */
    public UnityNativeAssertManager(BdpAppContext appContext, LaunchData launchData, MiniAppFileDao fileDao) {
        super(appContext, fileDao);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.appContext = appContext;
        this.launchData = launchData;
        this.fileDao = fileDao;
        this.pkgEndParam = new AbsentValue<>();
        this.mListener = new InterfaceC486690Iw4() { // from class: com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager$mListener$1
            @Override // X.InterfaceC486690Iw4
            public void onBackgroundOverLimitTime() {
            }

            @Override // X.InterfaceC486690Iw4
            public void onBackground() {
                this.this$0.appOnBackground = true;
            }

            @Override // X.InterfaceC486690Iw4
            public void onForeground() {
                this.this$0.appOnBackground = false;
            }
        };
        this.bindAbilityResult = new AbsentValue<>();
        this.mpTimelineReporter = (MpTimeLineReporterService) appContext.getService(MpTimeLineReporterService.class);
        this.startPipeline = new AtomicBoolean(false);
        this.hasReportPkgLoadEnd = new AtomicBoolean(false);
    }
}
