package com.ss.android.ugc.aweme.videoquality.watch;

import X.C0T5T;
import X.C2268221DjV;
import X.C756600TfL;
import X.C761380Tn3;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.port.in.common.VqScoreFrom;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import com.ss.ugc.aweme.creative.SourceStageShootSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.ALambdaS1S4100000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoQualityChangelogReport {
    public static final Map<String, PreviewRenderInfo> LIZ = new LinkedHashMap();
    public static BaseShortVideoContext LIZIZ;

    public static void LIZLLL(CreationData creationData, InfiniPackData pack, PreviewRenderInfo renderInfo) {
        String string;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        Map<String, PreviewRenderInfo> map = LIZ;
        PreviewRenderInfo previewRenderInfo = (PreviewRenderInfo) ((LinkedHashMap) map).get(pack.getUuid());
        String packUuid = pack.getUuid();
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (previewRenderInfo == null) {
            map.put(packUuid, renderInfo);
            string = C761380Tn3.LIZIZ(renderInfo);
        } else {
            JsonObject jsonObject = new JsonObject();
            LIZ(jsonObject, "canvasWidthOnSurface", Integer.valueOf(renderInfo.getCanvasWidthOnSurface()), Integer.valueOf(previewRenderInfo.getCanvasWidthOnSurface()));
            LIZ(jsonObject, "canvasHeightOnSurface", Integer.valueOf(renderInfo.getCanvasHeightOnSurface()), Integer.valueOf(previewRenderInfo.getCanvasHeightOnSurface()));
            LIZ(jsonObject, "originWidthOnSurface", Integer.valueOf(renderInfo.getOriginWidthOnSurface()), Integer.valueOf(previewRenderInfo.getOriginWidthOnSurface()));
            LIZ(jsonObject, "originalHeightOnSurface", Integer.valueOf(renderInfo.getOriginalHeightOnSurface()), Integer.valueOf(previewRenderInfo.getOriginalHeightOnSurface()));
            LIZ(jsonObject, "renderCanvasWidth", Integer.valueOf(renderInfo.getRenderCanvasWidth()), Integer.valueOf(previewRenderInfo.getRenderCanvasWidth()));
            LIZ(jsonObject, "renderCanvasHeight", Integer.valueOf(renderInfo.getRenderCanvasHeight()), Integer.valueOf(previewRenderInfo.getRenderCanvasHeight()));
            LIZ(jsonObject, "resizeWidth", Integer.valueOf(renderInfo.getResizeWidth()), Integer.valueOf(previewRenderInfo.getResizeWidth()));
            LIZ(jsonObject, "resizeHeight", Integer.valueOf(renderInfo.getResizeHeight()), Integer.valueOf(previewRenderInfo.getResizeHeight()));
            LIZ(jsonObject, "imageFillMode", Integer.valueOf(renderInfo.getImageFillMode().getMode()), Integer.valueOf(previewRenderInfo.getImageFillMode().getMode()));
            LIZ(jsonObject, "previewMode", Integer.valueOf(renderInfo.getPreviewMode().getMode()), Integer.valueOf(previewRenderInfo.getPreviewMode().getMode()));
            LIZ(jsonObject, "imageResizeAlgorithm", Integer.valueOf(renderInfo.getImageResizeAlgorithm().getAlgro()), Integer.valueOf(previewRenderInfo.getImageResizeAlgorithm().getAlgro()));
            LIZ(jsonObject, "style", renderInfo.getStyle(), previewRenderInfo.getStyle());
            LIZ(jsonObject, "ratio", Float.valueOf(renderInfo.getRatio()), Float.valueOf(previewRenderInfo.getRatio()));
            LIZ(jsonObject, "disableSeekAfterPrepare", Boolean.valueOf(renderInfo.getDisableSeekAfterPrepare()), Boolean.valueOf(previewRenderInfo.getDisableSeekAfterPrepare()));
            map.put(packUuid, renderInfo);
            string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        if (string.length() > 0 && !Intrinsics.areEqual(string, "{}")) {
            ExecutorService executorService = VideoQualityWatchDog.LIZ;
            VideoQualityWatchDog.LJIIZILJ(creationData, pack, renderInfo);
            CreativeMonitorExperiment.LJII("image_quality_changelogs", new ALambdaS241S0300000_18(creationData, pack, renderInfo, 130));
        }
    }

    public static void LIZ(JsonObject jsonObject, String str, Object obj, Object obj2) {
        if (!Intrinsics.areEqual(obj, obj2)) {
            jsonObject.addProperty(str, String.valueOf(obj));
        }
    }

    public static void LIZIZ(String creationId, String assetId, RenderChangeFrom changeFrom, String contents) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        Intrinsics.checkNotNullParameter(contents, "contents");
        CreativeMonitorExperiment.LJII("image_quality_changelogs", new ALambdaS1S4100000_18(creationId, assetId, "", changeFrom, contents, 1));
    }

    public static void LIZJ(CreationData creationData, InfiniPackData pack, RenderChangeFrom buzFrom, String contents) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(buzFrom, "buzFrom");
        Intrinsics.checkNotNullParameter(contents, "contents");
        CreativeMonitorExperiment.LJII("image_quality_changelogs", new ALambdaS50S1300000_18(creationData, pack, buzFrom, contents, 7));
    }

    public static void LJ(String oldOriginPath, String newOriginPath, RenderChangeFrom changeFrom, String newResourcePath, int i, int i2, boolean z) {
        String creationId;
        EditReportModel editReportModel;
        VideoQualityParams videoQualityParams;
        Float fLJI;
        EditContextModel editContextModel;
        Intrinsics.checkNotNullParameter(oldOriginPath, "oldOriginPath");
        Intrinsics.checkNotNullParameter(newOriginPath, "newOriginPath");
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        Intrinsics.checkNotNullParameter(newResourcePath, "newResourcePath");
        BaseShortVideoContext baseShortVideoContext = LIZIZ;
        if (baseShortVideoContext == null || (editContextModel = baseShortVideoContext.getEditContextModel()) == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newResourceId:");
        sb.append(newOriginPath);
        sb.append(",newResourcePath:");
        sb.append(newResourcePath);
        LIZIZ(creationId, oldOriginPath, changeFrom, StringBuilderCache.release(sb));
        BaseShortVideoContext baseShortVideoContext2 = LIZIZ;
        if (baseShortVideoContext2 != null && (editReportModel = baseShortVideoContext2.getEditReportModel()) != null && (videoQualityParams = editReportModel.getVideoQualityParams()) != null) {
            for (SourceStageImportSceneParams sourceStageImportSceneParams : videoQualityParams.getSourceImportParamsList()) {
                if (Intrinsics.areEqual(sourceStageImportSceneParams.getMaterialPathEdited(), oldOriginPath)) {
                    sourceStageImportSceneParams.setMaterialIdEdited(newOriginPath);
                    sourceStageImportSceneParams.setMaterialPathEdited(newResourcePath);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i);
                    sb2.append('*');
                    sb2.append(i2);
                    sourceStageImportSceneParams.setFileSourceResolution(StringBuilderCache.release(sb2));
                    if (z) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("reportReplaceMaterial: isImage=");
                        sb3.append(z);
                        sb3.append(", newResourcePath=");
                        sb3.append(newResourcePath);
                        C756600TfL.LIZLLL(StringBuilderCache.release(sb3));
                        if (changeFrom.getBuz() == RenderBuz.TAKE_PHOTO_HD && (fLJI = C2268221DjV.LIZ().LJLIIL().LJI(C0T5T.LIZJ(newResourcePath))) != null) {
                            SourceStageShootSceneParams sourceShootParams = videoQualityParams.getSourceShootParams();
                            if (sourceShootParams != null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(i);
                                sb4.append('*');
                                sb4.append(i2);
                                sourceShootParams.setRuntimeShootResolution(StringBuilderCache.release(sb4));
                                sourceShootParams.setShootHdVqscore(fLJI);
                            }
                        } else {
                            C2268221DjV.LIZ().LJLIIL().LIZJ(newResourcePath, VqScoreFrom.MAIN_TRACK_REPLACE);
                        }
                    }
                }
            }
        }
    }
}
