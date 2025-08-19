package com.ss.android.ugc.aweme.videoquality.watch;

import O.O;
import X.C019Q;
import X.C0S1H;
import X.C0TA7;
import X.C0TMH;
import X.C0TRJ;
import X.C1879620yu5;
import X.C1879630yu6;
import X.C2268221DjV;
import X.C703450Rbo;
import X.C733480Sj9;
import X.C756160Ted;
import X.C756600TfL;
import X.InterfaceC744940T3x;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.cutsame.util.VEUtils;
import com.bytedance.ies.nle.editor_jni.NLEVideoCompileEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEVideoHWEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEVideoSWEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLE_ENCODE_BITRATE_MODE;
import com.bytedance.ies.nle.editor_jni.NLE_ENCODE_PROFILE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.common.VqScoreFrom;
import com.ss.android.ugc.aweme.property.ToolsVqMobUpdate;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoHWEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoSWEncodeSettings;
import com.ss.ugc.aweme.creative.EditStagePreviewParams;
import com.ss.ugc.aweme.creative.EditStageVideoSceneParams;
import com.ss.ugc.aweme.creative.PublishStageImageSceneParams;
import com.ss.ugc.aweme.creative.PublishStageSettingParams;
import com.ss.ugc.aweme.creative.PublishStageVideoSceneParams;
import com.ss.ugc.aweme.creative.SourceStageCanvasSceneParams;
import com.ss.ugc.aweme.creative.SourceStageClassicSceneParams;
import com.ss.ugc.aweme.creative.SourceStageCutsameSceneParams;
import com.ss.ugc.aweme.creative.SourceStageImageSceneParams;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import com.ss.ugc.aweme.creative.SourceStageShootSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes11.dex */
public final class VideoQualityWatchDog {
    public static final ExecutorService LIZ;

    static {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "tools_vq";
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
        LIZ = executorServiceCreateExecutor;
    }

    public static void LJIILL(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LJIILJJIL(new Runnable() { // from class: X.0Jbc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                block.invoke();
            }
        });
    }

    public static EditStageVideoSceneParams LIZJ(VideoPublishEditModel videoPublishEditModel) {
        VideoQualityParams videoQualityParamsLJIIJ = LJIIJ(videoPublishEditModel);
        EditStageVideoSceneParams editVideoParams = videoQualityParamsLJIIJ.getEditVideoParams();
        if (editVideoParams == null) {
            EditStageVideoSceneParams editStageVideoSceneParams = new EditStageVideoSceneParams(0, null, null, null, null, null);
            videoQualityParamsLJIIJ.setEditVideoParams(editStageVideoSceneParams);
            return editStageVideoSceneParams;
        }
        return editVideoParams;
    }

    public static List LIZLLL(BaseShortVideoContext baseShortVideoContext) {
        VideoQualityParams videoQualityParamsLJIIJ = LJIIJ(baseShortVideoContext);
        List<PublishStageImageSceneParams> publishImageParamsList = videoQualityParamsLJIIJ.getPublishImageParamsList();
        if (publishImageParamsList == null) {
            ArrayList arrayList = new ArrayList();
            videoQualityParamsLJIIJ.setPublishImageParamsList(arrayList);
            return arrayList;
        }
        return publishImageParamsList;
    }

    public static PublishStageImageSceneParams LJ(VideoPublishEditModel videoPublishEditModel) {
        VideoQualityParams videoQualityParamsLJIIJ = LJIIJ(videoPublishEditModel);
        PublishStageImageSceneParams publishImageParams = videoQualityParamsLJIIJ.getPublishImageParams();
        if (publishImageParams == null) {
            PublishStageImageSceneParams publishStageImageSceneParams = new PublishStageImageSceneParams(null, null, null, null, null, null, null, null, null);
            videoQualityParamsLJIIJ.setPublishImageParams(publishStageImageSceneParams);
            return publishStageImageSceneParams;
        }
        return publishImageParams;
    }

    public static List LJFF(BaseShortVideoContext baseShortVideoContext) {
        VideoQualityParams videoQualityParamsLJIIJ = LJIIJ(baseShortVideoContext);
        List<PublishStageVideoSceneParams> publishVideoParamsList = videoQualityParamsLJIIJ.getPublishVideoParamsList();
        if (publishVideoParamsList == null) {
            ArrayList arrayList = new ArrayList();
            videoQualityParamsLJIIJ.setPublishVideoParamsList(arrayList);
            return arrayList;
        }
        return publishVideoParamsList;
    }

    public static SourceStageCanvasSceneParams LJII(ShortVideoContext shortVideoContext) {
        VideoQualityParams videoQualityParamsLJIIJJI = LJIIJJI(shortVideoContext);
        SourceStageCanvasSceneParams sourceCanvasParams = videoQualityParamsLJIIJJI.getSourceCanvasParams();
        if (sourceCanvasParams == null) {
            SourceStageCanvasSceneParams sourceStageCanvasSceneParams = new SourceStageCanvasSceneParams(false, null, null, null, 0.0f, null, null);
            videoQualityParamsLJIIJJI.setSourceCanvasParams(sourceStageCanvasSceneParams);
            return sourceStageCanvasSceneParams;
        }
        return sourceCanvasParams;
    }

    public static SourceStageShootSceneParams LJIIIZ(ShortVideoContext shortVideoContext) {
        VideoQualityParams videoQualityParamsLJIIJJI = LJIIJJI(shortVideoContext);
        SourceStageShootSceneParams sourceShootParams = videoQualityParamsLJIIJJI.getSourceShootParams();
        if (sourceShootParams == null) {
            SourceStageShootSceneParams sourceStageShootSceneParams = new SourceStageShootSceneParams(false, null, null, null, null, null, null);
            videoQualityParamsLJIIJJI.setSourceShootParams(sourceStageShootSceneParams);
            return sourceStageShootSceneParams;
        }
        return sourceShootParams;
    }

    public static SourceStageImportSceneParams LJIIIIZZ(ShortVideoContext shortVideoContext) {
        VideoQualityParams videoQualityParamsLJIIJJI = LJIIJJI(shortVideoContext);
        SourceStageImportSceneParams sourceImportParams = videoQualityParamsLJIIJJI.getSourceImportParams();
        if (sourceImportParams == null) {
            SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
            videoQualityParamsLJIIJJI.setSourceImportParams(sourceStageImportSceneParams);
            return sourceStageImportSceneParams;
        }
        return sourceImportParams;
    }

    public static void LJIILJJIL(final Runnable runnable) {
        try {
            LIZ.execute(new Runnable() { // from class: X.0IQM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        runnable.run();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$ioTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C756600TfL.LIZJ(O.C("[VideoQualityWatchDog:ioTask:submit] ", e.getMessage()));
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.wat8.vid100", "iota", "java/lang/Exception", ProfileManager.VERSION);
            C756600TfL.LIZJ(O.C("[VideoQualityWatchDog:ioTask:ThreadPool] ", e.getMessage()));
        }
    }

    public static PublishStageVideoSceneParams LJI(BaseShortVideoContext baseShortVideoContext) {
        VideoQualityParams videoQualityParamsLJIIJ = LJIIJ(baseShortVideoContext);
        PublishStageVideoSceneParams publishVideoParams = videoQualityParamsLJIIJ.getPublishVideoParams();
        if (publishVideoParams == null) {
            PublishStageVideoSceneParams publishStageVideoSceneParams = new PublishStageVideoSceneParams(false, false, 0, false, null, null, null, null, null, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, false, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null);
            videoQualityParamsLJIIJ.setPublishVideoParams(publishStageVideoSceneParams);
            return publishStageVideoSceneParams;
        }
        return publishVideoParams;
    }

    public static VideoQualityParams LJIIJ(BaseShortVideoContext videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        VideoQualityParams videoQualityParams = videoPublishEditModel.getEditReportModel().getVideoQualityParams();
        if (videoQualityParams == null) {
            VideoQualityParams videoQualityParams2 = new VideoQualityParams(null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
            videoPublishEditModel.getEditReportModel().setVideoQualityParams(videoQualityParams2);
            return videoQualityParams2;
        }
        return videoQualityParams;
    }

    public static VideoQualityParams LJIIJJI(ShortVideoContext shortVideoContext) {
        VideoQualityParams videoQualityParams = shortVideoContext.getEditReportModel().getVideoQualityParams();
        if (videoQualityParams == null) {
            VideoQualityParams videoQualityParams2 = new VideoQualityParams(null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
            shortVideoContext.getEditReportModel().setVideoQualityParams(videoQualityParams2);
            return videoQualityParams2;
        }
        return videoQualityParams;
    }

    public static void LJJIII(InterfaceC744940T3x interfaceC744940T3x, int[] iArr) {
        LJI(interfaceC744940T3x.Ri()).setRuntimeSourceResolution(C0TRJ.LIZ(iArr));
    }

    public static void LJJIJL(CreationData creationData, List packs) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packs, "packs");
        LJIILIIL(LJIIJ(creationData), packs);
    }

    public static void LIZ(CreationData creationData, String enterFrom) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearPublishResult from=");
        sb.append(enterFrom);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        LJFF(creationData).clear();
        LIZLLL(creationData).clear();
        LJIIJ(creationData).getPublishSettingList().clear();
    }

    @Deprecated(message = "老图文逻辑，不再维护")
    public static void LJJIIZ(ShortVideoContext shortVideoContext, List list) {
        if (list == null || shortVideoContext == null) {
            return;
        }
        VideoQualityParams videoQualityParamsLJIIJJI = LJIIJJI(shortVideoContext);
        SourceStageImageSceneParams sourceImageParams = videoQualityParamsLJIIJJI.getSourceImageParams();
        if (sourceImageParams == null) {
            sourceImageParams = new SourceStageImageSceneParams(null);
            videoQualityParamsLJIIJJI.setSourceImageParams(sourceImageParams);
        }
        sourceImageParams.setRuntimeSourceResolution(CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS365S0000000_12.get$arr$(907), 30, null));
    }

    @Deprecated(message = "老导入逻辑，不再维护")
    public static void LJJIJ(ShortVideoContext shortVideoContext, List fileInfos) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(fileInfos, "fileInfos");
        SourceStageImportSceneParams sourceStageImportSceneParamsLJIIIIZZ = LJIIIIZZ(shortVideoContext);
        sourceStageImportSceneParamsLJIIIIZZ.setFileAfterCompressResolution(CollectionsKt___CollectionsKt.joinToString$default(fileInfos, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(335), 30, null));
        sourceStageImportSceneParamsLJIIIIZZ.setFileAfterCompressBitrate(CollectionsKt___CollectionsKt.joinToString$default(fileInfos, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(336), 30, null));
        sourceStageImportSceneParamsLJIIIIZZ.setFileAfterCompressFps(CollectionsKt___CollectionsKt.joinToString$default(fileInfos, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(337), 30, null));
    }

    public static final void LJJ(EditStagePreviewParams editStagePreviewParams, C0TMH c0tmh) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0tmh.LIZ.getFirst().intValue());
        sb.append('*');
        sb.append(c0tmh.LIZ.getSecond().intValue());
        editStagePreviewParams.setRenderOutputSize(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c0tmh.LIZIZ.getFirst().intValue());
        sb2.append('*');
        sb2.append(c0tmh.LIZIZ.getSecond().intValue());
        editStagePreviewParams.setRenderInitCalculateSize(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(c0tmh.LIZJ.getFirst().intValue());
        sb3.append('*');
        sb3.append(c0tmh.LIZJ.getSecond().intValue());
        editStagePreviewParams.setRenderCanvasExportSize(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(c0tmh.LIZLLL.getFirst().intValue());
        sb4.append('*');
        sb4.append(c0tmh.LIZLLL.getSecond().intValue());
        editStagePreviewParams.setRenderUpSampleSize(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(c0tmh.LJ.getSecond().intValue());
        sb5.append('*');
        sb5.append(c0tmh.LJ.getFirst().intValue());
        editStagePreviewParams.setRenderDownloadSampleSize(StringBuilderCache.release(sb5));
    }

    public static void LJJIJIL(VideoQualityParams videoQualityParams, List packs) {
        VideoQualityMaterialType videoQualityMaterialType;
        String label;
        Intrinsics.checkNotNullParameter(videoQualityParams, "videoQualityParams");
        Intrinsics.checkNotNullParameter(packs, "packs");
        ArrayList arrayList = new ArrayList();
        Iterator it = packs.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((PackComposer) it.next()).getClips());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            final ClipComposer clipComposer = (ClipComposer) it2.next();
            List<SourceStageImportSceneParams> originalImportParamsList = videoQualityParams.getOriginalImportParamsList();
            final SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
            sourceStageImportSceneParams.setMaterialId(clipComposer.getFileUri());
            if (clipComposer.isLivePhoto()) {
                label = VideoQualityMaterialType.LIVEPHOTO.getLabel();
            } else {
                if (clipComposer.getType() == InfiniResourceMode.IMAGE) {
                    videoQualityMaterialType = VideoQualityMaterialType.IMAGE;
                } else {
                    videoQualityMaterialType = VideoQualityMaterialType.VIDEO;
                }
                label = videoQualityMaterialType.getLabel();
            }
            sourceStageImportSceneParams.setMaterialType(label);
            sourceStageImportSceneParams.setRuntimeIsFastImport(!clipComposer.isLivePhoto());
            LJIILJJIL(new Runnable() { // from class: X.0Tbp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ClipComposer clipComposer2 = clipComposer;
                    SourceStageImportSceneParams sourceStageImportSceneParams2 = sourceStageImportSceneParams;
                    try {
                        if (clipComposer2.getType() == InfiniResourceMode.IMAGE) {
                            int[] iArrLIZIZ = C527120Kf5.LIZIZ(clipComposer2.getFileUrl());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(iArrLIZIZ[0]);
                            sb.append('*');
                            sb.append(iArrLIZIZ[1]);
                            sourceStageImportSceneParams2.setFileSourceResolution(StringBuilderCache.release(sb));
                        } else {
                            VEUtils vEUtils = VEUtils.LIZ;
                            String strInVideo = clipComposer2.getFileUrl();
                            vEUtils.getClass();
                            Intrinsics.checkNotNullParameter(strInVideo, "strInVideo");
                            VEUtils.VEVideoFileInfo videoFileInfo = com.ss.android.vesdk.VEUtils.getVideoFileInfo(strInVideo);
                            if (videoFileInfo != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(videoFileInfo.width);
                                sb2.append('*');
                                sb2.append(videoFileInfo.height);
                                sourceStageImportSceneParams2.setFileSourceResolution(StringBuilderCache.release(sb2));
                                sourceStageImportSceneParams2.setFileSourceBitrate(String.valueOf(clipComposer2.getOriginBitrate()));
                                sourceStageImportSceneParams2.setFileSourceFps(String.valueOf(clipComposer2.getOriginFps()));
                            } else {
                                return;
                            }
                        }
                        sourceStageImportSceneParams2.setFileSourceFileSize(Long.valueOf(C1898770zOy.LIZ(clipComposer2.getFileUrl(), true).length() / 1024));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchSourceImportListWithDecode$2$1$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
            originalImportParamsList.add(sourceStageImportSceneParams);
            videoQualityParams.getSourceImportParamsList().addAll(originalImportParamsList);
        }
    }

    public static void LJJIJLIJ(ShortVideoContext shortVideoContext, final ClipComposer result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (shortVideoContext == null) {
            return;
        }
        final SourceStageShootSceneParams sourceStageShootSceneParamsLJIIIZ = LJIIIZ(shortVideoContext);
        sourceStageShootSceneParamsLJIIIZ.setMaterialId(result.getFileUri());
        VideoQualityMaterialType videoQualityMaterialType = VideoQualityMaterialType.IMAGE;
        sourceStageShootSceneParamsLJIIIZ.setMaterialType(videoQualityMaterialType.getLabel());
        sourceStageShootSceneParamsLJIIIZ.setRuntimeIsShootHd(result.isHDR());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(result.getOriginWidth());
        sb.append('*');
        sb.append(result.getOriginHeight());
        sourceStageShootSceneParamsLJIIIZ.setRuntimeShootResolution(StringBuilderCache.release(sb));
        long j = 1024;
        sourceStageShootSceneParamsLJIIIZ.setRuntimeFileSize(Long.valueOf(result.getOriginFileSize() / j));
        List<SourceStageImportSceneParams> sourceImportParamsList = LJIIJJI(shortVideoContext).getSourceImportParamsList();
        sourceImportParamsList.clear();
        final SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
        sourceStageImportSceneParams.setMaterialId(result.getFileUri());
        sourceStageImportSceneParams.setMaterialType(videoQualityMaterialType.getLabel());
        sourceStageImportSceneParams.setRuntimeIsFastImport(true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(result.getOriginWidth());
        sb2.append('*');
        sb2.append(result.getOriginHeight());
        sourceStageImportSceneParams.setFileSourceResolution(StringBuilderCache.release(sb2));
        sourceStageImportSceneParams.setFileSourceBitrate(GeckoXAdapter.INVALID_BUCKET_ID);
        sourceStageImportSceneParams.setFileSourceFps(GeckoXAdapter.INVALID_BUCKET_ID);
        sourceStageImportSceneParams.setFileSourceFileSize(Long.valueOf(result.getOriginFileSize() / j));
        sourceStageImportSceneParams.setMaterialPathEdited(result.getFileUrl());
        sourceImportParamsList.add(sourceStageImportSceneParams);
        C2268221DjV.LIZ().LJLIIL().LIZJ(result.getFileUrl(), VqScoreFrom.SHOOT);
        LJIILJJIL(new Runnable() { // from class: X.0Tbv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ClipComposer clipComposer = result;
                SourceStageShootSceneParams sourceStageShootSceneParams = sourceStageShootSceneParamsLJIIIZ;
                SourceStageImportSceneParams sourceStageImportSceneParams2 = sourceStageImportSceneParams;
                try {
                    if (clipComposer.getOriginFileSize() == 0) {
                        long length = C1898770zOy.LIZ(clipComposer.getFileUrl(), true).length() / 1024;
                        sourceStageShootSceneParams.setRuntimeFileSize(Long.valueOf(length));
                        sourceStageImportSceneParams2.setFileSourceFileSize(Long.valueOf(length));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchSourceShoot$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public static void LJIILIIL(VideoQualityParams videoQualityParams, List list) {
        VideoQualityMaterialType videoQualityMaterialType;
        String label;
        boolean zIsFastImport;
        int originBitrate;
        VideoQualityMaterialType videoQualityMaterialType2;
        String label2;
        int originBitrate2;
        List<SourceStageImportSceneParams> originalImportParamsList = videoQualityParams.getOriginalImportParamsList();
        originalImportParamsList.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((PackComposer) it.next()).getClips());
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean zIsFastImport2 = false;
            if (!it2.hasNext()) {
                break;
            }
            ClipComposer clipComposer = (ClipComposer) it2.next();
            SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
            sourceStageImportSceneParams.setMaterialId(clipComposer.getFileUri());
            if (clipComposer.isLivePhoto()) {
                label2 = VideoQualityMaterialType.LIVEPHOTO.getLabel();
            } else {
                if (clipComposer.getType() == InfiniResourceMode.IMAGE) {
                    videoQualityMaterialType2 = VideoQualityMaterialType.IMAGE;
                } else {
                    videoQualityMaterialType2 = VideoQualityMaterialType.VIDEO;
                }
                label2 = videoQualityMaterialType2.getLabel();
            }
            sourceStageImportSceneParams.setMaterialType(label2);
            if (!clipComposer.isLivePhoto()) {
                zIsFastImport2 = clipComposer.isFastImport();
            }
            sourceStageImportSceneParams.setRuntimeIsFastImport(zIsFastImport2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(clipComposer.getOriginWidth());
            sb.append('*');
            sb.append(clipComposer.getOriginHeight());
            sourceStageImportSceneParams.setFileSourceResolution(StringBuilderCache.release(sb));
            if (clipComposer.getType() != InfiniResourceMode.VIDEO) {
                originBitrate2 = -1;
            } else {
                originBitrate2 = clipComposer.getOriginBitrate();
            }
            sourceStageImportSceneParams.setFileSourceBitrate(String.valueOf(originBitrate2));
            sourceStageImportSceneParams.setFileSourceFps(String.valueOf(clipComposer.getOriginFps()));
            sourceStageImportSceneParams.setFileSourceFileSize(Long.valueOf(clipComposer.getOriginFileSize() / 1024));
            originalImportParamsList.add(sourceStageImportSceneParams);
        }
        List<SourceStageImportSceneParams> sourceImportParamsList = videoQualityParams.getSourceImportParamsList();
        sourceImportParamsList.clear();
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((PackComposer) it3.next()).getClips());
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            ClipComposer clipComposer2 = (ClipComposer) it4.next();
            SourceStageImportSceneParams sourceStageImportSceneParams2 = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
            sourceStageImportSceneParams2.setMaterialId(clipComposer2.getFileUri());
            if (clipComposer2.isLivePhoto()) {
                label = VideoQualityMaterialType.LIVEPHOTO.getLabel();
            } else {
                if (clipComposer2.getType() == InfiniResourceMode.IMAGE) {
                    videoQualityMaterialType = VideoQualityMaterialType.IMAGE;
                } else {
                    videoQualityMaterialType = VideoQualityMaterialType.VIDEO;
                }
                label = videoQualityMaterialType.getLabel();
            }
            sourceStageImportSceneParams2.setMaterialType(label);
            if (clipComposer2.isLivePhoto()) {
                zIsFastImport = false;
            } else {
                zIsFastImport = clipComposer2.isFastImport();
            }
            sourceStageImportSceneParams2.setRuntimeIsFastImport(zIsFastImport);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(clipComposer2.getOriginWidth());
            sb2.append('*');
            sb2.append(clipComposer2.getOriginHeight());
            sourceStageImportSceneParams2.setFileSourceResolution(StringBuilderCache.release(sb2));
            if (clipComposer2.getType() != InfiniResourceMode.VIDEO) {
                originBitrate = -1;
            } else {
                originBitrate = clipComposer2.getOriginBitrate();
            }
            sourceStageImportSceneParams2.setFileSourceBitrate(String.valueOf(originBitrate));
            sourceStageImportSceneParams2.setFileSourceFps(String.valueOf(clipComposer2.getOriginFps()));
            sourceStageImportSceneParams2.setFileSourceFileSize(Long.valueOf(clipComposer2.getOriginFileSize() / 1024));
            sourceStageImportSceneParams2.setMaterialPathEdited(clipComposer2.getFileUrl());
            if (clipComposer2.getType() == InfiniResourceMode.IMAGE) {
                C2268221DjV.LIZ().LJLIIL().LIZJ(clipComposer2.getFileUrl(), VqScoreFrom.PIXEL);
            }
            sourceImportParamsList.add(sourceStageImportSceneParams2);
        }
    }

    @Deprecated(message = "老发布逻辑，不再维护")
    public static void LJJIFFI(InterfaceC744940T3x dataProvider, VEVideoEncodeSettings settings) {
        boolean zLJ;
        boolean z;
        long j;
        double d;
        double d2;
        int i;
        double d3;
        int i2;
        int i3;
        double d4;
        double d5;
        double d6;
        int i4;
        int i5;
        VEVideoSWEncodeSettings vEVideoSWEncodeSettings;
        VEVideoSWEncodeSettings vEVideoSWEncodeSettings2;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings2;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings3;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings4;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings5;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings6;
        VEVideoSWEncodeSettings vEVideoSWEncodeSettings3;
        VEVideoSWEncodeSettings vEVideoSWEncodeSettings4;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings7;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings8;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings9;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings10;
        VEVideoHWEncodeSettings vEVideoHWEncodeSettings11;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(settings, "settings");
        PublishStageVideoSceneParams publishStageVideoSceneParamsLJI = LJI(dataProvider.Ri());
        BaseShortVideoContext baseShortVideoContext = dataProvider.Ri();
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "baseShortVideoContext");
        boolean z2 = false;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            zLJ = C0TA7.LIZLLL((VideoPublishEditModel) baseShortVideoContext);
        } else if (baseShortVideoContext instanceof CreationData) {
            zLJ = C0TA7.LJ((CreationData) baseShortVideoContext);
        } else {
            zLJ = false;
        }
        publishStageVideoSceneParamsLJI.setRuntimeEnableHd(zLJ);
        publishStageVideoSceneParamsLJI.setRuntimeFrameRate(settings.getFrameRate());
        publishStageVideoSceneParamsLJI.setRuntimeSelectSynthesisSetting(settings.getExternalSettingsJsonStr());
        publishStageVideoSceneParamsLJI.setRuntimeEnableRemux(settings.isEnableRemuxVideo());
        VEVideoCompileEncodeSettings videoCompileEncodeSetting = settings.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting != null) {
            z = videoCompileEncodeSetting.useHWEncoder;
        } else {
            z = false;
        }
        publishStageVideoSceneParamsLJI.setRuntimeIsHwEncode(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(settings.getVideoRes().width);
        sb.append('*');
        sb.append(settings.getVideoRes().height);
        publishStageVideoSceneParamsLJI.setRuntimeOutputResolution(StringBuilderCache.release(sb));
        VEVideoCompileEncodeSettings videoCompileEncodeSetting2 = settings.getVideoCompileEncodeSetting();
        long j2 = -1;
        if (videoCompileEncodeSetting2 != null && (vEVideoHWEncodeSettings11 = videoCompileEncodeSetting2.mHWEncodeSetting) != null) {
            j = vEVideoHWEncodeSettings11.mBitrate;
        } else {
            j = -1;
        }
        publishStageVideoSceneParamsLJI.setRuntimeHwBenchmarkBitrate(j);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting3 = settings.getVideoCompileEncodeSetting();
        double d7 = -1.0d;
        if (videoCompileEncodeSetting3 != null && (vEVideoHWEncodeSettings10 = videoCompileEncodeSetting3.mHWEncodeSetting) != null) {
            d = vEVideoHWEncodeSettings10.mFullHd_bitrate_ratio;
        } else {
            d = -1.0d;
        }
        publishStageVideoSceneParamsLJI.setRuntimeHwResHdRatio(d);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting4 = settings.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting4 != null && (vEVideoHWEncodeSettings9 = videoCompileEncodeSetting4.mHWEncodeSetting) != null) {
            d2 = vEVideoHWEncodeSettings9.mSd_bitrate_ratio;
        } else {
            d2 = -1.0d;
        }
        publishStageVideoSceneParamsLJI.setRuntimeHwResSdRatio(d2);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting5 = settings.getVideoCompileEncodeSetting();
        int i6 = -1;
        if (videoCompileEncodeSetting5 != null && (vEVideoHWEncodeSettings8 = videoCompileEncodeSetting5.mHWEncodeSetting) != null) {
            i = vEVideoHWEncodeSettings8.mProfile;
        } else {
            i = -1;
        }
        publishStageVideoSceneParamsLJI.setRuntimeHwProfile(i);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting6 = settings.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting6 != null && (vEVideoHWEncodeSettings7 = videoCompileEncodeSetting6.mHWEncodeSetting) != null) {
            d3 = vEVideoHWEncodeSettings7.mHp_bitrate_ratio;
        } else {
            d3 = -1.0d;
        }
        publishStageVideoSceneParamsLJI.setRuntimeHwProfileRatio(d3);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting7 = settings.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting7 != null && (vEVideoSWEncodeSettings4 = videoCompileEncodeSetting7.mSWEncodeSetting) != null) {
            i2 = vEVideoSWEncodeSettings4.mBitrateMode;
        } else {
            i2 = -1;
        }
        publishStageVideoSceneParamsLJI.setRuntimeSwBitrateMode(i2);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting8 = settings.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting8 != null && (vEVideoSWEncodeSettings3 = videoCompileEncodeSetting8.mSWEncodeSetting) != null) {
            i3 = vEVideoSWEncodeSettings3.mCrf;
        } else {
            i3 = -1;
        }
        publishStageVideoSceneParamsLJI.setRuntimeSwCrf(i3);
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting != null) {
            z2 = watermarkCompileEncodeSetting.useHWEncoder;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkIsHwEncode(z2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(settings.getWatermarkVideoRes().width);
        sb2.append('*');
        sb2.append(settings.getWatermarkVideoRes().height);
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkOutputResolution(StringBuilderCache.release(sb2));
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting2 = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting2 != null && (vEVideoHWEncodeSettings6 = watermarkCompileEncodeSetting2.mHWEncodeSetting) != null) {
            j2 = vEVideoHWEncodeSettings6.mBitrate;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkHwBenchmarkBitrate(j2);
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting3 = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting3 != null && (vEVideoHWEncodeSettings5 = watermarkCompileEncodeSetting3.mHWEncodeSetting) != null) {
            d4 = vEVideoHWEncodeSettings5.mFullHd_bitrate_ratio;
        } else {
            d4 = -1.0d;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkHwResHdRatio(d4);
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting4 = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting4 != null && (vEVideoHWEncodeSettings4 = watermarkCompileEncodeSetting4.mHWEncodeSetting) != null) {
            d5 = vEVideoHWEncodeSettings4.mSd_bitrate_ratio;
        } else {
            d5 = -1.0d;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkHwResSdRatio(d5);
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting5 = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting5 != null && (vEVideoHWEncodeSettings3 = watermarkCompileEncodeSetting5.mHWEncodeSetting) != null) {
            d6 = vEVideoHWEncodeSettings3.mH_fps_bitrate_ratio;
        } else {
            d6 = -1.0d;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkHwFpsRatio(d6);
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting6 = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting6 != null && (vEVideoHWEncodeSettings2 = watermarkCompileEncodeSetting6.mHWEncodeSetting) != null) {
            i4 = vEVideoHWEncodeSettings2.mProfile;
        } else {
            i4 = -1;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkHwProfile(i4);
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting7 = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting7 != null && (vEVideoHWEncodeSettings = watermarkCompileEncodeSetting7.mHWEncodeSetting) != null) {
            d7 = vEVideoHWEncodeSettings.mHp_bitrate_ratio;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkHwProfileRatio(d7);
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting8 = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting8 != null && (vEVideoSWEncodeSettings2 = watermarkCompileEncodeSetting8.mSWEncodeSetting) != null) {
            i5 = vEVideoSWEncodeSettings2.mBitrateMode;
        } else {
            i5 = -1;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkSwBitrateMode(i5);
        VEVideoCompileEncodeSettings watermarkCompileEncodeSetting9 = settings.getWatermarkCompileEncodeSetting();
        if (watermarkCompileEncodeSetting9 != null && (vEVideoSWEncodeSettings = watermarkCompileEncodeSetting9.mSWEncodeSetting) != null) {
            i6 = vEVideoSWEncodeSettings.mCrf;
        }
        publishStageVideoSceneParamsLJI.setRuntimeWatermarkSwCrf(i6);
        C019Q.LIZ();
    }

    public static void LJJIJIIJIL(Intent intent, CreationData creationData) {
        VideoQualityParams videoQualityParams;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!ToolsVqMobUpdate.LIZ()) {
            return;
        }
        VideoQualityParams videoQualityParamsLJIIJ = LJIIJ(creationData);
        Parcelable parcelableExtra = intent.getParcelableExtra("infini_video_quality_params");
        if ((parcelableExtra instanceof VideoQualityParams) && (videoQualityParams = (VideoQualityParams) parcelableExtra) != null) {
            List<SourceStageImportSceneParams> sourceImportParamsList = videoQualityParams.getSourceImportParamsList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceImportParamsList, 10));
            Iterator<T> it = sourceImportParamsList.iterator();
            while (it.hasNext()) {
                arrayList.add(((SourceStageImportSceneParams) it.next()).getMaterialId());
            }
            List<SourceStageImportSceneParams> originalImportParamsList = videoQualityParamsLJIIJ.getOriginalImportParamsList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : originalImportParamsList) {
                if (arrayList.contains(((SourceStageImportSceneParams) obj).getMaterialId())) {
                    arrayList2.add(obj);
                }
            }
            List<SourceStageImportSceneParams> sourceImportParamsList2 = videoQualityParamsLJIIJ.getSourceImportParamsList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : sourceImportParamsList2) {
                if (arrayList.contains(((SourceStageImportSceneParams) obj2).getMaterialId())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((SourceStageImportSceneParams) it2.next()).getMaterialId());
            }
            List<SourceStageImportSceneParams> originalImportParamsList2 = videoQualityParamsLJIIJ.getOriginalImportParamsList();
            originalImportParamsList2.clear();
            originalImportParamsList2.addAll(arrayList2);
            List<SourceStageImportSceneParams> originalImportParamsList3 = videoQualityParams.getOriginalImportParamsList();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : originalImportParamsList3) {
                if (!arrayList4.contains(((SourceStageImportSceneParams) obj3).getMaterialId())) {
                    arrayList5.add(obj3);
                }
            }
            originalImportParamsList2.addAll(arrayList5);
            List<SourceStageImportSceneParams> sourceImportParamsList3 = videoQualityParamsLJIIJ.getSourceImportParamsList();
            sourceImportParamsList3.clear();
            sourceImportParamsList3.addAll(arrayList3);
            List<SourceStageImportSceneParams> sourceImportParamsList4 = videoQualityParams.getSourceImportParamsList();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : sourceImportParamsList4) {
                if (!arrayList4.contains(((SourceStageImportSceneParams) obj4).getMaterialId())) {
                    arrayList6.add(obj4);
                }
            }
            sourceImportParamsList3.addAll(arrayList6);
            Iterator it3 = sourceImportParamsList3.iterator();
            while (it3.hasNext()) {
                String materialPathEdited = ((SourceStageImportSceneParams) it3.next()).getMaterialPathEdited();
                if (materialPathEdited != null) {
                    C2268221DjV.LIZ().LJLIIL().LIZJ(materialPathEdited, VqScoreFrom.ALBUM_RECHOSEN);
                }
            }
        }
    }

    @Deprecated(message = "老编辑逻辑，不再维护")
    public static void LJJII(VideoPublishEditModel videoPublishEditModel, int i, int i2) {
        if (videoPublishEditModel == null) {
            return;
        }
        PublishStageImageSceneParams publishStageImageSceneParamsLJ = LJ(videoPublishEditModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('*');
        sb.append(i2);
        publishStageImageSceneParamsLJ.setFileSourceResolution(StringBuilderCache.release(sb));
    }

    public static void LJJIJIIJI(VideoQualityParams videoQualityParams, List tarotModelList, List packs) {
        Intrinsics.checkNotNullParameter(videoQualityParams, "videoQualityParams");
        Intrinsics.checkNotNullParameter(tarotModelList, "tarotModelList");
        Intrinsics.checkNotNullParameter(packs, "packs");
        LJIIL(videoQualityParams, tarotModelList, packs);
    }

    @Deprecated(message = "老逻辑，不再维护")
    public static void LJJIIJ(ShortVideoContext shortVideoContext, int i, int i2) {
        if (shortVideoContext == null) {
            return;
        }
        VideoQualityParams videoQualityParamsLJIIJJI = LJIIJJI(shortVideoContext);
        SourceStageClassicSceneParams sourceClassicParams = videoQualityParamsLJIIJJI.getSourceClassicParams();
        if (sourceClassicParams == null) {
            sourceClassicParams = new SourceStageClassicSceneParams(null);
            videoQualityParamsLJIIJJI.setSourceClassicParams(sourceClassicParams);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('*');
        sb.append(i2);
        sourceClassicParams.setRuntimePreviewResolution(StringBuilderCache.release(sb));
    }

    public static void LJJIL(ShortVideoContext shortVideoContext, int i, int i2) {
        if (!ToolsVqMobUpdate.LIZ() && shortVideoContext != null) {
            SourceStageShootSceneParams sourceStageShootSceneParamsLJIIIZ = LJIIIZ(shortVideoContext);
            sourceStageShootSceneParamsLJIIIZ.setRuntimeIsShootHd(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('*');
            sb.append(i2);
            sourceStageShootSceneParamsLJIIIZ.setRuntimeShootResolution(StringBuilderCache.release(sb));
        }
    }

    @Deprecated(message = "老编辑逻辑，不再维护")
    public static void LJIILLIIL(VideoPublishEditModel videoPublishEditModel, C0S1H c0s1h, List list) {
        if (c0s1h != null && videoPublishEditModel != null && list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C733480Sj9) {
                    arrayList.add(obj);
                }
            }
            EditStageVideoSceneParams editStageVideoSceneParamsLIZJ = LIZJ(videoPublishEditModel);
            if (list.isEmpty()) {
                editStageVideoSceneParamsLIZJ.setRuntimeInfoStickerDynamic("");
            } else {
                editStageVideoSceneParamsLIZJ.setRuntimeInfoStickerIds(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(275), 30, null));
                editStageVideoSceneParamsLIZJ.setRuntimeInfoStickerDynamic(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(333), 30, null));
            }
        }
    }

    public static void LJIIZILJ(CreationData creationData, InfiniPackData pack, PreviewRenderInfo previewInfo) {
        Object next;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(previewInfo, "previewInfo");
        List<EditStagePreviewParams> editPreviewParamsList = LJIIJ(creationData).getEditPreviewParamsList();
        if (editPreviewParamsList == null) {
            editPreviewParamsList = new ArrayList<>();
        }
        String uuid = pack.getUuid();
        Iterator<T> it = editPreviewParamsList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((EditStagePreviewParams) next).getPackUuid(), uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        EditStagePreviewParams editStagePreviewParams = (EditStagePreviewParams) next;
        if (editStagePreviewParams != null) {
            LJIJ(editStagePreviewParams, pack, previewInfo);
            return;
        }
        EditStagePreviewParams editStagePreviewParams2 = new EditStagePreviewParams(new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        LJIJ(editStagePreviewParams2, pack, previewInfo);
        editPreviewParamsList.add(editStagePreviewParams2);
    }

    public static final void LJIJJLI(EditStagePreviewParams editStagePreviewParams, InfiniPackData infiniPackData, Rect rect) {
        List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
        Iterator<T> it = originDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniClipOriginalData) it.next()).getOriginResourcePath());
        }
        editStagePreviewParams.setMaterialIdList(TypeIntrinsics.asMutableList(arrayList));
        editStagePreviewParams.setPackUuid(infiniPackData.getUuid());
        if (rect != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(rect.width());
            sb.append('*');
            sb.append(rect.height());
            editStagePreviewParams.setSurfaceSize(StringBuilderCache.release(sb));
        }
    }

    public static final void LJIJ(EditStagePreviewParams editStagePreviewParams, InfiniPackData infiniPackData, PreviewRenderInfo previewRenderInfo) {
        List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
        Iterator<T> it = originDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniClipOriginalData) it.next()).getOriginResourcePath());
        }
        editStagePreviewParams.setMaterialIdList(TypeIntrinsics.asMutableList(arrayList));
        editStagePreviewParams.setPackUuid(infiniPackData.getUuid());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(previewRenderInfo.getCanvasWidthOnSurface());
        sb.append('*');
        sb.append(previewRenderInfo.getCanvasHeightOnSurface());
        editStagePreviewParams.setCanvasSizeOnSurface(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(previewRenderInfo.getOriginWidthOnSurface());
        sb2.append('*');
        sb2.append(previewRenderInfo.getOriginalHeightOnSurface());
        editStagePreviewParams.setOriginSizeOnSurface(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(previewRenderInfo.getRenderCanvasWidth());
        sb3.append('*');
        sb3.append(previewRenderInfo.getRenderCanvasHeight());
        editStagePreviewParams.setRenderCanvasSize(StringBuilderCache.release(sb3));
        editStagePreviewParams.setRenderChangeBusiness(previewRenderInfo.getBuzFrom().getBuz().toString());
        editStagePreviewParams.setRenderChangeOperation(previewRenderInfo.getBuzFrom().getOp().toString());
    }

    @Deprecated(message = "老导入逻辑，不再维护")
    public static void LJJIIZI(ShortVideoContext shortVideoContext, boolean z, List videoSegment) {
        Comparable comparableValueOf;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(videoSegment, "videoSegment");
        SourceStageImportSceneParams sourceStageImportSceneParamsLJIIIIZZ = LJIIIIZZ(shortVideoContext);
        sourceStageImportSceneParamsLJIIIIZZ.setRuntimeIsFastImport(z);
        sourceStageImportSceneParamsLJIIIIZZ.setFileSourceResolution(CollectionsKt___CollectionsKt.joinToString$default(videoSegment, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(496), 30, null));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoSegment, 10));
        Iterator it = videoSegment.iterator();
        while (it.hasNext()) {
            VideoSegment videoSegment2 = (VideoSegment) it.next();
            if (videoSegment2.B) {
                comparableValueOf = Long.valueOf(FileAdapterUtils.LJFF(videoSegment2.LJI(false)));
            } else {
                comparableValueOf = Integer.valueOf(videoSegment2.LIZIZ());
            }
            arrayList.add(comparableValueOf);
        }
        sourceStageImportSceneParamsLJIIIIZZ.setFileSourceBitrate(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sourceStageImportSceneParamsLJIIIIZZ.setFileSourceFps(CollectionsKt___CollectionsKt.joinToString$default(videoSegment, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(276), 30, null));
    }

    public static void LIZIZ(PublishStageSettingParams publishStageSettingParams, CreationData creationData, NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        boolean zLIZLLL;
        long jLIZIZ;
        float fLIZJ;
        float fLJII;
        int iOrdinal;
        float fLJFF;
        int iOrdinal2;
        int iLIZLLL;
        float fLIZJ2;
        float fLJII2;
        float fLJ;
        int iOrdinal3;
        int iOrdinal4;
        NLEVideoSWEncodeSettings nLEVideoSWEncodeSettingsLIZJ;
        NLEVideoSWEncodeSettings nLEVideoSWEncodeSettingsLIZJ2;
        NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_modeLIZIZ;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ2;
        NLE_ENCODE_PROFILE nle_encode_profileLJI;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ3;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ4;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ5;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ6;
        NLEVideoSWEncodeSettings nLEVideoSWEncodeSettingsLIZJ3;
        NLEVideoSWEncodeSettings nLEVideoSWEncodeSettingsLIZJ4;
        NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_modeLIZIZ2;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ7;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ8;
        NLE_ENCODE_PROFILE nle_encode_profileLJI2;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ9;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ10;
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettingsLIZIZ11;
        publishStageSettingParams.setRuntimeEnableHd(C0TA7.LJ(creationData));
        publishStageSettingParams.setRuntimeFrameRate(nLEVideoEncodeSettings.LJIILLIIL());
        publishStageSettingParams.setRuntimeSelectSynthesisSetting(nLEVideoEncodeSettings.LJIILL());
        publishStageSettingParams.setRuntimeEnableRemux(nLEVideoEncodeSettings.LJIIIZ());
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIJZLJL = nLEVideoEncodeSettings.LJJIIJZLJL();
        boolean zLIZLLL2 = false;
        if (nLEVideoCompileEncodeSettingsLJJIIJZLJL != null) {
            zLIZLLL = nLEVideoCompileEncodeSettingsLJJIIJZLJL.LIZLLL();
        } else {
            zLIZLLL = false;
        }
        publishStageSettingParams.setRuntimeIsHwEncode(zLIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nLEVideoEncodeSettings.LJJIJIIJI().getFirst());
        sb.append('*');
        sb.append(nLEVideoEncodeSettings.LJJIJIIJI().getSecond());
        publishStageSettingParams.setRuntimeOutputResolution(StringBuilderCache.release(sb));
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIJZLJL2 = nLEVideoEncodeSettings.LJJIIJZLJL();
        long jLIZIZ2 = -1;
        if (nLEVideoCompileEncodeSettingsLJJIIJZLJL2 != null && (nLEVideoHWEncodeSettingsLIZIZ11 = nLEVideoCompileEncodeSettingsLJJIIJZLJL2.LIZIZ()) != null) {
            jLIZIZ = nLEVideoHWEncodeSettingsLIZIZ11.LIZIZ();
        } else {
            jLIZIZ = -1;
        }
        publishStageSettingParams.setRuntimeHwBenchmarkBitrate(jLIZIZ);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIJZLJL3 = nLEVideoEncodeSettings.LJJIIJZLJL();
        float fLJFF2 = -1.0f;
        if (nLEVideoCompileEncodeSettingsLJJIIJZLJL3 != null && (nLEVideoHWEncodeSettingsLIZIZ10 = nLEVideoCompileEncodeSettingsLJJIIJZLJL3.LIZIZ()) != null) {
            fLIZJ = nLEVideoHWEncodeSettingsLIZIZ10.LIZJ();
        } else {
            fLIZJ = -1.0f;
        }
        publishStageSettingParams.setRuntimeHwResHdRatio(fLIZJ);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIJZLJL4 = nLEVideoEncodeSettings.LJJIIJZLJL();
        if (nLEVideoCompileEncodeSettingsLJJIIJZLJL4 != null && (nLEVideoHWEncodeSettingsLIZIZ9 = nLEVideoCompileEncodeSettingsLJJIIJZLJL4.LIZIZ()) != null) {
            fLJII = nLEVideoHWEncodeSettingsLIZIZ9.LJII();
        } else {
            fLJII = -1.0f;
        }
        publishStageSettingParams.setRuntimeHwResSdRatio(fLJII);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIJZLJL5 = nLEVideoEncodeSettings.LJJIIJZLJL();
        int iLIZLLL2 = -1;
        if (nLEVideoCompileEncodeSettingsLJJIIJZLJL5 != null && (nLEVideoHWEncodeSettingsLIZIZ8 = nLEVideoCompileEncodeSettingsLJJIIJZLJL5.LIZIZ()) != null && (nle_encode_profileLJI2 = nLEVideoHWEncodeSettingsLIZIZ8.LJI()) != null) {
            iOrdinal = nle_encode_profileLJI2.ordinal();
        } else {
            iOrdinal = -1;
        }
        publishStageSettingParams.setRuntimeHwProfile(iOrdinal);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIJZLJL6 = nLEVideoEncodeSettings.LJJIIJZLJL();
        if (nLEVideoCompileEncodeSettingsLJJIIJZLJL6 != null && (nLEVideoHWEncodeSettingsLIZIZ7 = nLEVideoCompileEncodeSettingsLJJIIJZLJL6.LIZIZ()) != null) {
            fLJFF = nLEVideoHWEncodeSettingsLIZIZ7.LJFF();
        } else {
            fLJFF = -1.0f;
        }
        publishStageSettingParams.setRuntimeHwProfileRatio(fLJFF);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIJZLJL7 = nLEVideoEncodeSettings.LJJIIJZLJL();
        if (nLEVideoCompileEncodeSettingsLJJIIJZLJL7 != null && (nLEVideoSWEncodeSettingsLIZJ4 = nLEVideoCompileEncodeSettingsLJJIIJZLJL7.LIZJ()) != null && (nle_encode_bitrate_modeLIZIZ2 = nLEVideoSWEncodeSettingsLIZJ4.LIZIZ()) != null) {
            iOrdinal2 = nle_encode_bitrate_modeLIZIZ2.ordinal();
        } else {
            iOrdinal2 = -1;
        }
        publishStageSettingParams.setRuntimeSwBitrateMode(iOrdinal2);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIJZLJL8 = nLEVideoEncodeSettings.LJJIIJZLJL();
        if (nLEVideoCompileEncodeSettingsLJJIIJZLJL8 != null && (nLEVideoSWEncodeSettingsLIZJ3 = nLEVideoCompileEncodeSettingsLJJIIJZLJL8.LIZJ()) != null) {
            iLIZLLL = nLEVideoSWEncodeSettingsLIZJ3.LIZLLL();
        } else {
            iLIZLLL = -1;
        }
        publishStageSettingParams.setRuntimeSwCrf(iLIZLLL);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI != null) {
            zLIZLLL2 = nLEVideoCompileEncodeSettingsLJJIIZI.LIZLLL();
        }
        publishStageSettingParams.setRuntimeWatermarkIsHwEncode(zLIZLLL2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(nLEVideoEncodeSettings.LJJJJ().getFirst());
        sb2.append('*');
        sb2.append(nLEVideoEncodeSettings.LJJJJ().getSecond());
        publishStageSettingParams.setRuntimeWatermarkOutputResolution(StringBuilderCache.release(sb2));
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI2 = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI2 != null && (nLEVideoHWEncodeSettingsLIZIZ6 = nLEVideoCompileEncodeSettingsLJJIIZI2.LIZIZ()) != null) {
            jLIZIZ2 = nLEVideoHWEncodeSettingsLIZIZ6.LIZIZ();
        }
        publishStageSettingParams.setRuntimeWatermarkHwBenchmarkBitrate(jLIZIZ2);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI3 = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI3 != null && (nLEVideoHWEncodeSettingsLIZIZ5 = nLEVideoCompileEncodeSettingsLJJIIZI3.LIZIZ()) != null) {
            fLIZJ2 = nLEVideoHWEncodeSettingsLIZIZ5.LIZJ();
        } else {
            fLIZJ2 = -1.0f;
        }
        publishStageSettingParams.setRuntimeWatermarkHwResHdRatio(fLIZJ2);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI4 = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI4 != null && (nLEVideoHWEncodeSettingsLIZIZ4 = nLEVideoCompileEncodeSettingsLJJIIZI4.LIZIZ()) != null) {
            fLJII2 = nLEVideoHWEncodeSettingsLIZIZ4.LJII();
        } else {
            fLJII2 = -1.0f;
        }
        publishStageSettingParams.setRuntimeWatermarkHwResSdRatio(fLJII2);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI5 = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI5 != null && (nLEVideoHWEncodeSettingsLIZIZ3 = nLEVideoCompileEncodeSettingsLJJIIZI5.LIZIZ()) != null) {
            fLJ = nLEVideoHWEncodeSettingsLIZIZ3.LJ();
        } else {
            fLJ = -1.0f;
        }
        publishStageSettingParams.setRuntimeWatermarkHwFpsRatio(fLJ);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI6 = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI6 != null && (nLEVideoHWEncodeSettingsLIZIZ2 = nLEVideoCompileEncodeSettingsLJJIIZI6.LIZIZ()) != null && (nle_encode_profileLJI = nLEVideoHWEncodeSettingsLIZIZ2.LJI()) != null) {
            iOrdinal3 = nle_encode_profileLJI.ordinal();
        } else {
            iOrdinal3 = -1;
        }
        publishStageSettingParams.setRuntimeWatermarkHwProfile(iOrdinal3);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI7 = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI7 != null && (nLEVideoHWEncodeSettingsLIZIZ = nLEVideoCompileEncodeSettingsLJJIIZI7.LIZIZ()) != null) {
            fLJFF2 = nLEVideoHWEncodeSettingsLIZIZ.LJFF();
        }
        publishStageSettingParams.setRuntimeWatermarkHwProfileRatio(fLJFF2);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI8 = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI8 != null && (nLEVideoSWEncodeSettingsLIZJ2 = nLEVideoCompileEncodeSettingsLJJIIZI8.LIZJ()) != null && (nle_encode_bitrate_modeLIZIZ = nLEVideoSWEncodeSettingsLIZJ2.LIZIZ()) != null) {
            iOrdinal4 = nle_encode_bitrate_modeLIZIZ.ordinal();
        } else {
            iOrdinal4 = -1;
        }
        publishStageSettingParams.setRuntimeWatermarkSwBitrateMode(iOrdinal4);
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettingsLJJIIZI9 = nLEVideoEncodeSettings.LJJIIZI();
        if (nLEVideoCompileEncodeSettingsLJJIIZI9 != null && (nLEVideoSWEncodeSettingsLIZJ = nLEVideoCompileEncodeSettingsLJJIIZI9.LIZJ()) != null) {
            iLIZLLL2 = nLEVideoSWEncodeSettingsLIZJ.LIZLLL();
        }
        publishStageSettingParams.setRuntimeWatermarkSwCrf(iLIZLLL2);
    }

    public static void LJIIL(VideoQualityParams videoQualityParams, List list, List list2) {
        C1879620yu5 c1879620yu5;
        C1879620yu5 c1879620yu52;
        VideoQualityMaterialType videoQualityMaterialType;
        String strValueOf;
        String fileUrl;
        Object next;
        VideoQualityMaterialType videoQualityMaterialType2;
        String label;
        boolean z;
        int i;
        List<SourceStageImportSceneParams> originalImportParamsList = videoQualityParams.getOriginalImportParamsList();
        originalImportParamsList.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1879630yu6 c1879630yu6 = (C1879630yu6) it.next();
            SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
            sourceStageImportSceneParams.setMaterialId(c1879630yu6.LIZ.toString());
            C756160Ted c756160Ted = c1879630yu6.LIZIZ;
            if (c756160Ted.LJIJ) {
                label = VideoQualityMaterialType.LIVEPHOTO.getLabel();
            } else {
                if (c756160Ted.LJIIL) {
                    videoQualityMaterialType2 = VideoQualityMaterialType.IMAGE;
                } else {
                    videoQualityMaterialType2 = VideoQualityMaterialType.VIDEO;
                }
                label = videoQualityMaterialType2.getLabel();
            }
            sourceStageImportSceneParams.setMaterialType(label);
            C756160Ted c756160Ted2 = c1879630yu6.LIZIZ;
            if (!c756160Ted2.LJIJ && (c756160Ted2.LIZ() || c1879630yu6.LIZIZ.LJIIL)) {
                z = true;
            } else {
                z = false;
            }
            sourceStageImportSceneParams.setRuntimeIsFastImport(z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1879630yu6.LIZIZ.LIZ);
            sb.append('*');
            sb.append(c1879630yu6.LIZIZ.LIZIZ);
            sourceStageImportSceneParams.setFileSourceResolution(StringBuilderCache.release(sb));
            C756160Ted c756160Ted3 = c1879630yu6.LIZIZ;
            if (c756160Ted3.LJIIL) {
                i = -1;
            } else {
                i = c756160Ted3.LJI;
            }
            sourceStageImportSceneParams.setFileSourceBitrate(String.valueOf(i));
            sourceStageImportSceneParams.setFileSourceFps(String.valueOf(c1879630yu6.LIZIZ.LJII));
            sourceStageImportSceneParams.setFileSourceFileSize(Long.valueOf(c1879630yu6.LIZIZ.LIZJ / 1024));
            originalImportParamsList.add(sourceStageImportSceneParams);
        }
        List<SourceStageImportSceneParams> sourceImportParamsList = videoQualityParams.getSourceImportParamsList();
        sourceImportParamsList.clear();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C1879630yu6 c1879630yu62 = (C1879630yu6) it2.next();
            if (c1879630yu62.LIZIZ.LJIJ) {
                C703450Rbo c703450Rbo = c1879630yu62.LJI().LJII;
                if (c703450Rbo != null && (c1879620yu52 = c703450Rbo.LIZIZ) != null) {
                    SourceStageImportSceneParams sourceStageImportSceneParams2 = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    sourceStageImportSceneParams2.setMaterialId(c1879630yu62.LIZ.toString());
                    sourceStageImportSceneParams2.setMaterialType(VideoQualityMaterialType.LIVEPHOTO_VIDEO.getLabel());
                    sourceStageImportSceneParams2.setRuntimeIsFastImport(c1879620yu52.LIZIZ.LIZ());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c1879620yu52.LIZIZ.LIZ);
                    sb2.append('*');
                    sb2.append(c1879620yu52.LIZIZ.LIZIZ);
                    sourceStageImportSceneParams2.setFileSourceResolution(StringBuilderCache.release(sb2));
                    sourceStageImportSceneParams2.setFileSourceBitrate(String.valueOf(c1879620yu52.LIZIZ.LJI));
                    sourceStageImportSceneParams2.setFileSourceFps(String.valueOf(c1879620yu52.LIZIZ.LJII));
                    sourceStageImportSceneParams2.setFileSourceFileSize(Long.valueOf(c1879620yu52.LIZIZ.LIZJ / 1024));
                    String materialId = c1879620yu52.LIZ;
                    if (materialId == null) {
                        materialId = sourceStageImportSceneParams2.getMaterialId();
                    }
                    sourceStageImportSceneParams2.setMaterialPathEdited(materialId);
                    sourceImportParamsList.add(sourceStageImportSceneParams2);
                }
                C703450Rbo c703450Rbo2 = c1879630yu62.LJI().LJII;
                if (c703450Rbo2 != null && (c1879620yu5 = c703450Rbo2.LIZ) != null) {
                    SourceStageImportSceneParams sourceStageImportSceneParams3 = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    sourceStageImportSceneParams3.setMaterialId(c1879630yu62.LIZ.toString());
                    sourceStageImportSceneParams3.setMaterialType(VideoQualityMaterialType.LIVEPHOTO_IMAGE.getLabel());
                    sourceStageImportSceneParams3.setRuntimeIsFastImport(c1879620yu5.LIZIZ.LIZ());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c1879620yu5.LIZIZ.LIZ);
                    sb3.append('*');
                    sb3.append(c1879620yu5.LIZIZ.LIZIZ);
                    sourceStageImportSceneParams3.setFileSourceResolution(StringBuilderCache.release(sb3));
                    sourceStageImportSceneParams3.setFileSourceBitrate(String.valueOf(c1879620yu5.LIZIZ.LJI));
                    sourceStageImportSceneParams3.setFileSourceFps(String.valueOf(c1879620yu5.LIZIZ.LJII));
                    sourceStageImportSceneParams3.setFileSourceFileSize(Long.valueOf(c1879620yu5.LIZIZ.LIZJ / 1024));
                    String materialId2 = c1879620yu5.LIZ;
                    if (materialId2 == null) {
                        materialId2 = sourceStageImportSceneParams3.getMaterialId();
                    }
                    sourceStageImportSceneParams3.setMaterialPathEdited(materialId2);
                    String materialPathEdited = sourceStageImportSceneParams3.getMaterialPathEdited();
                    if (materialPathEdited != null) {
                        C2268221DjV.LIZ().LJLIIL().LIZJ(materialPathEdited, VqScoreFrom.LIVE_PHOTO);
                    }
                    sourceImportParamsList.add(sourceStageImportSceneParams3);
                }
            } else {
                C756160Ted c756160Ted4 = c1879630yu62.LJI().LIZIZ;
                SourceStageImportSceneParams sourceStageImportSceneParams4 = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
                sourceStageImportSceneParams4.setMaterialId(c1879630yu62.LIZ.toString());
                if (c756160Ted4.LJIIL) {
                    videoQualityMaterialType = VideoQualityMaterialType.IMAGE;
                } else {
                    videoQualityMaterialType = VideoQualityMaterialType.VIDEO;
                }
                sourceStageImportSceneParams4.setMaterialType(videoQualityMaterialType.getLabel());
                sourceStageImportSceneParams4.setRuntimeIsFastImport(c756160Ted4.LIZ());
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(c756160Ted4.LIZ);
                sb4.append('*');
                sb4.append(c756160Ted4.LIZIZ);
                sourceStageImportSceneParams4.setFileSourceResolution(StringBuilderCache.release(sb4));
                if (c756160Ted4.LJIIL) {
                    strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                } else {
                    strValueOf = String.valueOf(c756160Ted4.LJI);
                }
                sourceStageImportSceneParams4.setFileSourceBitrate(strValueOf);
                sourceStageImportSceneParams4.setFileSourceFps(String.valueOf(c756160Ted4.LJII));
                sourceStageImportSceneParams4.setFileSourceFileSize(Long.valueOf(c756160Ted4.LIZJ / 1024));
                ArrayList arrayList = new ArrayList();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((PackComposer) it3.next()).getClips());
                }
                Iterator it4 = arrayList.iterator();
                while (true) {
                    fileUrl = null;
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (Intrinsics.areEqual(((ClipComposer) next).getFileUri(), sourceStageImportSceneParams4.getMaterialId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ClipComposer clipComposer = (ClipComposer) next;
                if (clipComposer != null) {
                    fileUrl = clipComposer.getFileUrl();
                }
                sourceStageImportSceneParams4.setMaterialPathEdited(fileUrl);
                sourceImportParamsList.add(sourceStageImportSceneParams4);
            }
        }
    }

    public static void LJIJI(CreationData creationData, InfiniPackData pack, final String path, NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(path, "path");
        boolean z = true;
        LJIL(creationData, pack, true, true);
        String originResourcePath = null;
        if (nLEVideoEncodeSettings != null) {
            LJJI(nLEVideoEncodeSettings, null, creationData, pack);
        }
        List listLIZLLL = LIZLLL(creationData);
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) pack.getOriginDataList());
        if (infiniClipOriginalData != null) {
            originResourcePath = infiniClipOriginalData.getOriginResourcePath();
        }
        String uuid = pack.getUuid();
        if (nLEVideoEncodeSettings == null) {
            z = false;
        }
        final PublishStageImageSceneParams publishStageImageSceneParams = new PublishStageImageSceneParams(null, null, originResourcePath, null, uuid, Boolean.valueOf(z), null, null, null);
        LJIILJJIL(new Runnable() { // from class: X.0TZF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = path;
                PublishStageImageSceneParams publishStageImageSceneParams2 = publishStageImageSceneParams;
                try {
                    C0TZI c0tziLIZ = C0TZG.LIZ(str);
                    if (c0tziLIZ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c0tziLIZ.LIZ);
                        sb.append('*');
                        sb.append(c0tziLIZ.LIZIZ);
                        publishStageImageSceneParams2.setFileOutputResolution(StringBuilderCache.release(sb));
                        publishStageImageSceneParams2.setCodecType(c0tziLIZ.LIZLLL);
                        publishStageImageSceneParams2.setColorSpace(c0tziLIZ.LJ);
                    }
                    publishStageImageSceneParams2.setFileOutputSize(Long.valueOf(C1898770zOy.LIZ(str, true).length() / 1024));
                    publishStageImageSceneParams2.setCompileFileVqscore(C2268221DjV.LIZ().LJLIIL().LJ(str, VqScoreFrom.SAVE_LOCAL_FILE));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchEditSaveLocalImageResult$2$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        listLIZLLL.add(publishStageImageSceneParams);
    }

    public static void LJIL(CreationData creationData, InfiniPackData pack, boolean z, boolean z2) {
        Object next;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        C0TMH c0tmhLJJIIJ = C2268221DjV.LIZ().LJIIJJI().LJJIIJ(creationData, pack, z, z2);
        List<EditStagePreviewParams> editPreviewParamsList = LJIIJ(creationData).getEditPreviewParamsList();
        if (editPreviewParamsList == null) {
            editPreviewParamsList = new ArrayList<>();
        }
        String uuid = pack.getUuid();
        Iterator<T> it = editPreviewParamsList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((EditStagePreviewParams) next).getPackUuid(), uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        EditStagePreviewParams editStagePreviewParams = (EditStagePreviewParams) next;
        if (editStagePreviewParams != null) {
            LJJ(editStagePreviewParams, c0tmhLJJIIJ);
            return;
        }
        EditStagePreviewParams editStagePreviewParams2 = new EditStagePreviewParams(new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        LJJ(editStagePreviewParams2, c0tmhLJJIIJ);
        editPreviewParamsList.add(editStagePreviewParams2);
    }

    @Deprecated(message = "老逻辑，不再维护")
    public static void LJJIIJZLJL(ShortVideoContext shortVideoContext, int i, int i2, EditPreviewInfo previewInfo) {
        Intrinsics.checkNotNullParameter(previewInfo, "previewInfo");
        if (shortVideoContext == null) {
            return;
        }
        VideoQualityParams videoQualityParamsLJIIJJI = LJIIJJI(shortVideoContext);
        SourceStageCutsameSceneParams sourceCutsameParams = videoQualityParamsLJIIJJI.getSourceCutsameParams();
        if (sourceCutsameParams == null) {
            sourceCutsameParams = new SourceStageCutsameSceneParams(null, null);
            videoQualityParamsLJIIJJI.setSourceCutsameParams(sourceCutsameParams);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('*');
        sb.append(i2);
        sourceCutsameParams.setRuntimeTemplateResolution(StringBuilderCache.release(sb));
        sourceCutsameParams.setRuntimeTemplatePreviewResolution(CollectionsKt___CollectionsKt.joinToString$default(previewInfo.getVideoList(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(334), 30, null));
    }

    public static void LJIJJ(CreationData creationData, InfiniPackData pack, final String path, NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        boolean zLJIIIZ;
        boolean zLJIJJ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(path, "path");
        boolean z = false;
        LJIL(creationData, pack, false, false);
        if (nLEVideoEncodeSettings != null) {
            LJJI(nLEVideoEncodeSettings, null, creationData, pack);
        }
        List listLJFF = LJFF(creationData);
        List<InfiniClipOriginalData> originDataList = pack.getOriginDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
        Iterator<T> it = originDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniClipOriginalData) it.next()).getOriginResourcePath());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (nLEVideoEncodeSettings != null) {
            zLJIIIZ = nLEVideoEncodeSettings.LJIIIZ();
            zLJIJJ = nLEVideoEncodeSettings.LJIJJ();
        } else {
            zLJIIIZ = false;
            zLJIJJ = false;
        }
        String uuid = pack.getUuid();
        if (nLEVideoEncodeSettings != null) {
            z = true;
        }
        final PublishStageVideoSceneParams publishStageVideoSceneParams = new PublishStageVideoSceneParams(false, zLJIIIZ, 0, zLJIJJ, null, null, null, null, null, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, false, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, null, null, null, null, null, null, mutableList, null, uuid, Boolean.valueOf(z), null, null, null, null, null, null, null, null);
        LJIILJJIL(new Runnable() { // from class: X.0Tbl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strInVideo = path;
                PublishStageVideoSceneParams publishStageVideoSceneParams2 = publishStageVideoSceneParams;
                try {
                    com.bytedance.ies.cutsame.util.VEUtils.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(strInVideo, "strInVideo");
                    VEUtils.VEVideoFileInfo videoFileInfo = com.ss.android.vesdk.VEUtils.getVideoFileInfo(strInVideo);
                    if (videoFileInfo != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(videoFileInfo.width);
                        sb.append('*');
                        sb.append(videoFileInfo.height);
                        publishStageVideoSceneParams2.setFileResolution(StringBuilderCache.release(sb));
                        publishStageVideoSceneParams2.setFileBitrate(String.valueOf(videoFileInfo.bitrate));
                        publishStageVideoSceneParams2.setFileSize(Long.valueOf(C1898770zOy.LIZ(strInVideo, true).length() / 1024));
                        publishStageVideoSceneParams2.setHdr(Boolean.valueOf(videoFileInfo.bHDR));
                        publishStageVideoSceneParams2.setColorSpace(String.valueOf(videoFileInfo.Color_Space));
                        publishStageVideoSceneParams2.setBitDepth(Integer.valueOf(videoFileInfo.bitDepth));
                        publishStageVideoSceneParams2.setFileFps(String.valueOf(videoFileInfo.fps));
                        publishStageVideoSceneParams2.setFileDuration(Long.valueOf(videoFileInfo.duration));
                        publishStageVideoSceneParams2.setCodecType(String.valueOf(videoFileInfo.codec));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchEditSaveLocalVideoResult$2$2$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        listLJFF.add(publishStageVideoSceneParams);
    }

    public static void LJJI(NLEVideoEncodeSettings settings, SynthetiseResult synthetiseResult, CreationData creationData, InfiniPackData pack) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(settings, "settings");
        List<PublishStageSettingParams> publishSettingList = LJIIJ(creationData).getPublishSettingList();
        PublishStageSettingParams publishStageSettingParams = new PublishStageSettingParams(false, false, 0, false, null, null, null, null, null, null, 0L, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, 0, false, null, 0L, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, 0, new ArrayList(), null, null);
        List<InfiniClipOriginalData> originDataList = pack.getOriginDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
        Iterator<T> it = originDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniClipOriginalData) it.next()).getOriginResourcePath());
        }
        publishStageSettingParams.setMaterialIdList(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        publishStageSettingParams.setPackUuid(pack.getUuid());
        if (synthetiseResult != null) {
            publishStageSettingParams.setRuntimeUnableRemuxCode(Long.valueOf(synthetiseResult.unableRemuxCode));
        }
        LIZIZ(publishStageSettingParams, creationData, settings);
        publishSettingList.add(publishStageSettingParams);
    }
}
