package com.ss.android.ugc.aweme.videoquality.publish;

import X.C0TH7;
import X.C3071010w;
import X.C502410JgK;
import X.C756600TfL;
import X.C771600U8l;
import X.InterfaceC754350Tbi;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageEditInfo;
import com.ss.android.ugc.aweme.images.ImageOriginInfo;
import com.ss.android.ugc.aweme.images.ImagePublishInfo;
import com.ss.android.ugc.aweme.images.ImageQualityInfo;
import com.ss.android.ugc.aweme.property.EnableOpenImageQualityReport;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.videoquality.publish.da.VideoQualityCheckMobUtils;
import com.ss.android.ugc.aweme.videoquality.publish.dialog.VideoQualityCheckDialogUtils;
import com.ss.ugc.aweme.creative.PublishStageVideoSceneParams;
import com.ss.ugc.aweme.creative.SourceStageClassicSceneParams;
import com.ss.ugc.aweme.creative.SourceStageCutsameSceneParams;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import com.ss.ugc.aweme.creative.SourceStageRecordSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class VideoQualityPublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "VideoQuality";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, final PublishModel model) {
        final VideoPublishEditModel videoPublishEditModel;
        InterfaceC754350Tbi interfaceC754350Tbi;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        boolean z = true;
        if (!SettingsManager.getInstance().getBooleanValue("enable_publish_video_quality_check", true)) {
            return;
        }
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        if (result instanceof C502410JgK) {
            CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
            BaseShortVideoContext editModel = model.getEditModel();
            if ((editModel instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) editModel) != null) {
                int publishType = model.getPublishType();
                if (publishType != 0) {
                    if (publishType == 10) {
                        if (EnableOpenImageQualityReport.LIZ() || C3071010w.LIZ()) {
                            C771600U8l c771600U8l = C771600U8l.LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[VideoQualityPublishCallback:createImageQualityChecker] shootWay: ");
                            sb.append(videoPublishEditModel.getEditReportModel().getShootWay());
                            sb.append(", contentSource: ");
                            sb.append(C0TH7.GV(videoPublishEditModel));
                            sb.append(", contentType: ");
                            sb.append(VideoPublishEditModelExtKt.LJIL(videoPublishEditModel));
                            sb.append(", awemeType: ");
                            sb.append(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel));
                            StringBuilderCache.release(sb);
                            c771600U8l.LIZJ();
                            if (videoPublishEditModel.isImageEditMode() && videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size() > 1) {
                                new InterfaceC754350Tbi(model, videoPublishEditModel) { // from class: X.0Tbg
                                    public final PublishModel LIZ;
                                    public final VideoPublishEditModel LIZIZ;

                                    @Override // X.InterfaceC754350Tbi
                                    public final void LIZ() {
                                        ImageOriginInfo originInfo;
                                        ImageEditInfo editInfo;
                                        ImagePublishInfo encodeInfo;
                                        int i;
                                        String str;
                                        Integer numValueOf;
                                        Integer numValueOf2;
                                        Integer numValueOf3;
                                        Integer numValueOf4;
                                        Integer numValueOf5;
                                        Integer numValueOf6;
                                        Integer numValueOf7;
                                        Long lValueOf;
                                        String path;
                                        C771600U8l.LIZJ.LIZJ();
                                        for (ImageEditBean imageEditBean : this.LIZIZ.getImageAlbumData().getImageAlbumItems()) {
                                            if (imageEditBean.hasCropped()) {
                                                return;
                                            }
                                            ImageQualityInfo imageQualityInfo = imageEditBean.getImageQualityInfo();
                                            Long lValueOf2 = null;
                                            if (imageQualityInfo != null) {
                                                originInfo = imageQualityInfo.getImageOriginInfo();
                                            } else {
                                                originInfo = null;
                                            }
                                            ImageQualityInfo imageQualityInfo2 = imageEditBean.getImageQualityInfo();
                                            if (imageQualityInfo2 != null) {
                                                editInfo = imageQualityInfo2.getImageEditInfo();
                                            } else {
                                                editInfo = null;
                                            }
                                            ImageQualityInfo imageQualityInfo3 = imageEditBean.getImageQualityInfo();
                                            if (imageQualityInfo3 != null) {
                                                encodeInfo = imageQualityInfo3.getImagePublishInfo();
                                            } else {
                                                encodeInfo = null;
                                            }
                                            boolean z2 = true;
                                            if (originInfo != null && editInfo != null && encodeInfo != null && !imageEditBean.hasCropped()) {
                                                if (encodeInfo.getIsreencode() == 0) {
                                                    if (originInfo.getSourceWidth() != encodeInfo.getWidth() || originInfo.getSourceHeight() != encodeInfo.getHeight() || originInfo.getSourceFileSize() != encodeInfo.getFileSize()) {
                                                        C771600U8l c771600U8l2 = C771600U8l.LIZJ;
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("image quality error，isreencode: ");
                                                        sb2.append(encodeInfo.getIsreencode());
                                                        sb2.append(", origin:");
                                                        sb2.append(originInfo.getSourceWidth());
                                                        sb2.append('x');
                                                        sb2.append(originInfo.getSourceHeight());
                                                        sb2.append(" fileSize: ");
                                                        sb2.append(originInfo.getSourceFileSize());
                                                        sb2.append(" encode:");
                                                        sb2.append(encodeInfo.getWidth());
                                                        sb2.append('x');
                                                        sb2.append(encodeInfo.getHeight());
                                                        sb2.append(" fileSize: ");
                                                        sb2.append(encodeInfo.getFileSize());
                                                        sb2.append(" \"");
                                                        c771600U8l2.LJ(StringBuilderCache.release(sb2));
                                                    } else {
                                                        return;
                                                    }
                                                } else {
                                                    if (originInfo.getSourceWidth() < originInfo.getSourceHeight()) {
                                                        i = 1440;
                                                    } else {
                                                        i = 1920;
                                                    }
                                                    if (originInfo.getSourceWidth() <= i) {
                                                        if (originInfo.getSourceWidth() != encodeInfo.getWidth()) {
                                                            C771600U8l c771600U8l3 = C771600U8l.LIZJ;
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("image quality error，origin:");
                                                            sb3.append(originInfo.getSourceWidth());
                                                            sb3.append('x');
                                                            sb3.append(originInfo.getSourceHeight());
                                                            sb3.append(" encode:");
                                                            sb3.append(encodeInfo.getWidth());
                                                            sb3.append('x');
                                                            sb3.append(encodeInfo.getHeight());
                                                            c771600U8l3.LJ(StringBuilderCache.release(sb3));
                                                        } else {
                                                            return;
                                                        }
                                                    } else if (encodeInfo.getWidth() != i) {
                                                        C771600U8l c771600U8l4 = C771600U8l.LIZJ;
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("image quality error，origin:");
                                                        sb4.append(originInfo.getSourceWidth());
                                                        sb4.append('x');
                                                        sb4.append(originInfo.getSourceHeight());
                                                        sb4.append(" encode:");
                                                        sb4.append(encodeInfo.getWidth());
                                                        sb4.append('x');
                                                        sb4.append(encodeInfo.getHeight());
                                                        c771600U8l4.LJ(StringBuilderCache.release(sb4));
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                List<Pair<String, String>> localImages = this.LIZ.getLocalImages();
                                                Object first = "";
                                                if (localImages != null) {
                                                    Iterator<T> it = localImages.iterator();
                                                    while (it.hasNext()) {
                                                        Pair pair = (Pair) it.next();
                                                        Object second = pair.getSecond();
                                                        if (encodeInfo != null) {
                                                            path = encodeInfo.getPath();
                                                        } else {
                                                            path = null;
                                                        }
                                                        if (second == path) {
                                                            first = pair.getFirst();
                                                        }
                                                    }
                                                }
                                                StringBuilder sb5 = new StringBuilder("图片tos: ");
                                                String str2 = (String) first;
                                                sb5.append(str2);
                                                sb5.append("\n是否透传: ");
                                                if (encodeInfo != null && encodeInfo.getIsreencode() == 0) {
                                                    str = "是";
                                                } else {
                                                    str = "否";
                                                }
                                                sb5.append(str);
                                                sb5.append("\n是否使用剪裁: ");
                                                sb5.append(imageEditBean.hasCropped());
                                                sb5.append("\n是否使用封面模版: ");
                                                if (imageEditBean.getImageTemplateInfo() == null) {
                                                    z2 = false;
                                                }
                                                sb5.append(z2);
                                                sb5.append("\n原始素材旋转角度: ");
                                                if (originInfo != null) {
                                                    numValueOf = Integer.valueOf(originInfo.getSourceDegree());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                sb5.append(numValueOf);
                                                sb5.append("\n原始素材分辨率: ");
                                                if (originInfo != null) {
                                                    numValueOf2 = Integer.valueOf(originInfo.getSourceWidth());
                                                } else {
                                                    numValueOf2 = null;
                                                }
                                                sb5.append(numValueOf2);
                                                sb5.append('x');
                                                if (originInfo != null) {
                                                    numValueOf3 = Integer.valueOf(originInfo.getSourceHeight());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                sb5.append(numValueOf3);
                                                sb5.append("\n原始素材导入压缩后分辨率: ");
                                                if (editInfo != null) {
                                                    numValueOf4 = Integer.valueOf(editInfo.getResizeWidth());
                                                } else {
                                                    numValueOf4 = null;
                                                }
                                                sb5.append(numValueOf4);
                                                sb5.append('x');
                                                if (editInfo != null) {
                                                    numValueOf5 = Integer.valueOf(editInfo.getResizeHeight());
                                                } else {
                                                    numValueOf5 = null;
                                                }
                                                sb5.append(numValueOf5);
                                                sb5.append("\n合成文件实际分辨率: ");
                                                if (encodeInfo != null) {
                                                    numValueOf6 = Integer.valueOf(encodeInfo.getWidth());
                                                } else {
                                                    numValueOf6 = null;
                                                }
                                                sb5.append(numValueOf6);
                                                sb5.append('x');
                                                if (encodeInfo != null) {
                                                    numValueOf7 = Integer.valueOf(encodeInfo.getHeight());
                                                } else {
                                                    numValueOf7 = null;
                                                }
                                                sb5.append(numValueOf7);
                                                sb5.append("\n原素材体积: ");
                                                if (originInfo != null) {
                                                    lValueOf = Long.valueOf(originInfo.getSourceFileSize());
                                                } else {
                                                    lValueOf = null;
                                                }
                                                sb5.append(lValueOf);
                                                sb5.append(" \n合成体积: ");
                                                if (encodeInfo != null) {
                                                    lValueOf2 = Long.valueOf(encodeInfo.getFileSize());
                                                }
                                                sb5.append(lValueOf2);
                                                String string = sb5.toString();
                                                VideoQualityCheckDialogUtils.LJ(string);
                                                C771600U8l c771600U8l5 = C771600U8l.LIZJ;
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("image quality info: ");
                                                sb6.append(string);
                                                c771600U8l5.LJ(StringBuilderCache.release(sb6));
                                                Intrinsics.checkNotNull(originInfo);
                                                Intrinsics.checkNotNull(editInfo);
                                                Intrinsics.checkNotNull(encodeInfo);
                                                Intrinsics.checkNotNullParameter(originInfo, "originInfo");
                                                Intrinsics.checkNotNullParameter(editInfo, "editInfo");
                                                Intrinsics.checkNotNullParameter(encodeInfo, "encodeInfo");
                                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                                eventMapBuilderNewBuilder.appendParam("is_reencode", encodeInfo.getIsreencode());
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append(originInfo.getSourceWidth());
                                                sb7.append('x');
                                                sb7.append(originInfo.getSourceHeight());
                                                eventMapBuilderNewBuilder.appendParam("image_album_source_resolution", StringBuilderCache.release(sb7));
                                                StringBuilder sb8 = StringBuilderCache.get();
                                                sb8.append(encodeInfo.getWidth());
                                                sb8.append('x');
                                                sb8.append(encodeInfo.getHeight());
                                                eventMapBuilderNewBuilder.appendParam("image_album_encode_resolution", StringBuilderCache.release(sb8));
                                                eventMapBuilderNewBuilder.appendParam("image_album_source_file_size", originInfo.getSourceFileSize());
                                                eventMapBuilderNewBuilder.appendParam("image_album_encode_file_size", encodeInfo.getFileSize());
                                                eventMapBuilderNewBuilder.appendParam("image_album_source_degree", originInfo.getSourceDegree());
                                                eventMapBuilderNewBuilder.appendParam("is_enable_hd", 0);
                                                eventMapBuilderNewBuilder.appendParam("output_file_resolution", "-1x-1");
                                                eventMapBuilderNewBuilder.appendParam("compile_output_resolution", "-1x-1");
                                                eventMapBuilderNewBuilder.appendParam("is_infini", 0);
                                                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                                                VideoQualityCheckMobUtils.LIZ("image", str2, eventMapBuilderNewBuilder);
                                            } else {
                                                return;
                                            }
                                        }
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(model, "publishModel");
                                        Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                                        this.LIZ = model;
                                        this.LIZIZ = videoPublishEditModel;
                                    }
                                }.LIZ();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                final String str = createBaseAwemeResponse.materialId;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[VideoQualityPublishCallback:createVideoResolutionChecker] shootWay: ");
                sb2.append(videoPublishEditModel.getEditReportModel().getShootWay());
                sb2.append(", contentSource: ");
                sb2.append(C0TH7.GV(videoPublishEditModel));
                sb2.append(", contentType: ");
                sb2.append(VideoPublishEditModelExtKt.LJIL(videoPublishEditModel));
                sb2.append(", awemeType: ");
                sb2.append(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel));
                StringBuilderCache.release(sb2);
                C756600TfL.LIZIZ();
                if (!videoPublishEditModel.isDuet() && !videoPublishEditModel.isTextMode) {
                    z = false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[VideoQualityCheckUtils:isInIgnoreCase] ");
                sb3.append(z);
                StringBuilderCache.release(sb3);
                C756600TfL.LIZIZ();
                if (z) {
                    return;
                }
                if (videoPublishEditModel.isCanvas()) {
                    interfaceC754350Tbi = new InterfaceC754350Tbi(videoPublishEditModel, str) { // from class: X.0Tbx
                        public final VideoPublishEditModel LIZ;
                        public final String LIZIZ;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
                        /* JADX WARN: Type inference failed for: r4v0 */
                        /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r4v3 */
                        @Override // X.InterfaceC754350Tbi
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ() {
                            /*
                                Method dump skipped, instructions count: 306
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C754500Tbx.LIZ():void");
                        }

                        {
                            Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                            this.LIZ = videoPublishEditModel;
                            this.LIZIZ = str;
                        }
                    };
                } else if (videoPublishEditModel.getEditContextModel().isClassicMvMode()) {
                    interfaceC754350Tbi = new InterfaceC754350Tbi(videoPublishEditModel, str) { // from class: X.0Tbz
                        public final VideoPublishEditModel LIZ;
                        public final String LIZIZ;

                        @Override // X.InterfaceC754350Tbi
                        public final void LIZ() {
                            String runtimePreviewResolution;
                            String runtimeSourceResolution;
                            String runtimeOutputResolution;
                            C756600TfL.LIZIZ();
                            VideoQualityParams videoQualityParams = this.LIZ.getEditReportModel().getVideoQualityParams();
                            if (videoQualityParams == null) {
                                C756600TfL.LIZJ("[ClassicResolutionChecker:check] videoQualityParams is null");
                                return;
                            }
                            boolean zLIZIZ = C0TA7.LIZIZ(this.LIZ);
                            SourceStageClassicSceneParams sourceClassicParams = videoQualityParams.getSourceClassicParams();
                            String fileResolution = null;
                            if (sourceClassicParams != null) {
                                runtimePreviewResolution = sourceClassicParams.getRuntimePreviewResolution();
                            } else {
                                runtimePreviewResolution = null;
                            }
                            PublishStageVideoSceneParams publishVideoParams = videoQualityParams.getPublishVideoParams();
                            if (publishVideoParams != null) {
                                runtimeSourceResolution = publishVideoParams.getRuntimeSourceResolution();
                            } else {
                                runtimeSourceResolution = null;
                            }
                            PublishStageVideoSceneParams publishVideoParams2 = videoQualityParams.getPublishVideoParams();
                            if (publishVideoParams2 != null) {
                                runtimeOutputResolution = publishVideoParams2.getRuntimeOutputResolution();
                            } else {
                                runtimeOutputResolution = null;
                            }
                            PublishStageVideoSceneParams publishVideoParams3 = videoQualityParams.getPublishVideoParams();
                            if (publishVideoParams3 != null) {
                                fileResolution = publishVideoParams3.getFileResolution();
                            }
                            C754700TcH c754700TcHLIZ = C754590Tc6.LIZ(fileResolution);
                            if (c754700TcHLIZ == null) {
                                C756600TfL.LIZJ("[ClassicResolutionChecker:check] outputSize is null");
                                return;
                            }
                            C754700TcH c754700TcHLIZ2 = C754590Tc6.LIZ(runtimeOutputResolution);
                            if (c754700TcHLIZ2 == null) {
                                C756600TfL.LIZJ("[ClassicResolutionChecker:check] compileRuntimeSize is null");
                                return;
                            }
                            boolean zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ2, c754700TcHLIZ);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[ClassicResolutionChecker:check] result: ");
                            sb4.append(zLIZJ);
                            sb4.append(", materialId: ");
                            sb4.append(this.LIZIZ);
                            sb4.append(", isEnableHD: ");
                            sb4.append(zLIZIZ);
                            sb4.append(", templatePreviewResolution: ");
                            sb4.append(runtimePreviewResolution);
                            sb4.append(", compileBenchmarkResolution: ");
                            sb4.append(runtimeSourceResolution);
                            sb4.append(", compileOutputResolution: ");
                            sb4.append(runtimeOutputResolution);
                            sb4.append(", outputFileResolution: ");
                            sb4.append(fileResolution);
                            StringBuilderCache.release(sb4);
                            C756600TfL.LIZIZ();
                            if (!zLIZJ) {
                                return;
                            }
                            VideoQualityCheckDialogUtils.LIZIZ(this.LIZIZ, runtimePreviewResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution, zLIZIZ);
                            String str2 = this.LIZIZ;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("is_enable_hd", zLIZIZ ? 1 : 0);
                            eventMapBuilderNewBuilder.appendParam("template_preview_resolution", runtimePreviewResolution);
                            eventMapBuilderNewBuilder.appendParam("compile_benchmark_resolution", runtimeSourceResolution);
                            eventMapBuilderNewBuilder.appendParam("compile_output_resolution", runtimeOutputResolution);
                            eventMapBuilderNewBuilder.appendParam("output_file_resolution", fileResolution);
                            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                            VideoQualityCheckMobUtils.LIZ("classic", str2, eventMapBuilderNewBuilder);
                        }

                        {
                            Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                            this.LIZ = videoPublishEditModel;
                            this.LIZIZ = str;
                        }
                    };
                } else if (videoPublishEditModel.isCutSameVideoType()) {
                    interfaceC754350Tbi = new InterfaceC754350Tbi(videoPublishEditModel, str) { // from class: X.0Tby
                        public final VideoPublishEditModel LIZ;
                        public final String LIZIZ;

                        @Override // X.InterfaceC754350Tbi
                        public final void LIZ() {
                            String runtimeTemplateResolution;
                            String runtimeTemplatePreviewResolution;
                            String runtimeSourceResolution;
                            String runtimeOutputResolution;
                            C756600TfL.LIZIZ();
                            VideoQualityParams videoQualityParams = this.LIZ.getEditReportModel().getVideoQualityParams();
                            if (videoQualityParams == null) {
                                C756600TfL.LIZJ("[CutsameResolutionChecker:check] videoQualityParams is null");
                                return;
                            }
                            boolean zLIZIZ = C0TA7.LIZIZ(this.LIZ);
                            SourceStageCutsameSceneParams sourceCutsameParams = videoQualityParams.getSourceCutsameParams();
                            String fileResolution = null;
                            if (sourceCutsameParams != null) {
                                runtimeTemplateResolution = sourceCutsameParams.getRuntimeTemplateResolution();
                            } else {
                                runtimeTemplateResolution = null;
                            }
                            SourceStageCutsameSceneParams sourceCutsameParams2 = videoQualityParams.getSourceCutsameParams();
                            if (sourceCutsameParams2 != null) {
                                runtimeTemplatePreviewResolution = sourceCutsameParams2.getRuntimeTemplatePreviewResolution();
                            } else {
                                runtimeTemplatePreviewResolution = null;
                            }
                            PublishStageVideoSceneParams publishVideoParams = videoQualityParams.getPublishVideoParams();
                            if (publishVideoParams != null) {
                                runtimeSourceResolution = publishVideoParams.getRuntimeSourceResolution();
                            } else {
                                runtimeSourceResolution = null;
                            }
                            PublishStageVideoSceneParams publishVideoParams2 = videoQualityParams.getPublishVideoParams();
                            if (publishVideoParams2 != null) {
                                runtimeOutputResolution = publishVideoParams2.getRuntimeOutputResolution();
                            } else {
                                runtimeOutputResolution = null;
                            }
                            PublishStageVideoSceneParams publishVideoParams3 = videoQualityParams.getPublishVideoParams();
                            if (publishVideoParams3 != null) {
                                fileResolution = publishVideoParams3.getFileResolution();
                            }
                            C754700TcH c754700TcHLIZ = C754590Tc6.LIZ(fileResolution);
                            if (c754700TcHLIZ == null) {
                                C756600TfL.LIZJ("[CutsameResolutionChecker:check] outputSize is null");
                                return;
                            }
                            C754700TcH c754700TcHLIZ2 = C754590Tc6.LIZ(runtimeOutputResolution);
                            if (c754700TcHLIZ2 == null) {
                                C756600TfL.LIZJ("[CutsameResolutionChecker:check] compileRuntimeSize is null");
                                return;
                            }
                            boolean zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ2, c754700TcHLIZ);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[CutsameResolutionChecker:check] result: ");
                            sb4.append(zLIZJ);
                            sb4.append(", materialId: ");
                            sb4.append(this.LIZIZ);
                            sb4.append(", isEnableHD: ");
                            sb4.append(zLIZIZ);
                            sb4.append(", templateResolution: ");
                            sb4.append(runtimeTemplateResolution);
                            sb4.append(", templatePreviewResolution: ");
                            sb4.append(runtimeTemplatePreviewResolution);
                            sb4.append(", compileBenchmarkResolution: ");
                            sb4.append(runtimeSourceResolution);
                            sb4.append(", compileOutputResolution: ");
                            sb4.append(runtimeOutputResolution);
                            sb4.append(", outputFileResolution: ");
                            sb4.append(fileResolution);
                            StringBuilderCache.release(sb4);
                            C756600TfL.LIZIZ();
                            if (!zLIZJ) {
                                return;
                            }
                            VideoQualityCheckDialogUtils.LIZJ(this.LIZIZ, runtimeTemplateResolution, runtimeTemplatePreviewResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution, zLIZIZ);
                            String str2 = this.LIZIZ;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("is_enable_hd", zLIZIZ ? 1 : 0);
                            eventMapBuilderNewBuilder.appendParam("template_resolution", runtimeTemplateResolution);
                            eventMapBuilderNewBuilder.appendParam("template_preview_resolution", runtimeTemplatePreviewResolution);
                            eventMapBuilderNewBuilder.appendParam("compile_benchmark_resolution", runtimeSourceResolution);
                            eventMapBuilderNewBuilder.appendParam("compile_output_resolution", runtimeOutputResolution);
                            eventMapBuilderNewBuilder.appendParam("output_file_resolution", fileResolution);
                            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                            VideoQualityCheckMobUtils.LIZ("cutsame", str2, eventMapBuilderNewBuilder);
                        }

                        {
                            Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                            this.LIZ = videoPublishEditModel;
                            this.LIZIZ = str;
                        }
                    };
                } else if (videoPublishEditModel.getEditImportModel().isUploadType()) {
                    interfaceC754350Tbi = new InterfaceC754350Tbi(videoPublishEditModel, str) { // from class: X.0Tc1
                        public final VideoPublishEditModel LIZ;
                        public final String LIZIZ;

                        @Override // X.InterfaceC754350Tbi
                        public final void LIZ() {
                            String fileSourceResolution;
                            String fileAfterCompressResolution;
                            String runtimeSourceResolution;
                            String runtimeOutputResolution;
                            boolean zLIZJ;
                            C756600TfL.LIZIZ();
                            VideoQualityParams videoQualityParams = this.LIZ.getEditReportModel().getVideoQualityParams();
                            if (videoQualityParams == null) {
                                C756600TfL.LIZJ("[RecordResolutionChecker:check] videoQualityParams is null");
                                return;
                            }
                            boolean zIsFastImportForLog = this.LIZ.getEditImportModel().isFastImportForLog();
                            PublishStageVideoSceneParams publishVideoParams = videoQualityParams.getPublishVideoParams();
                            if (publishVideoParams != null) {
                                boolean runtimeEnableRemux = publishVideoParams.getRuntimeEnableRemux();
                                SourceStageImportSceneParams sourceImportParams = videoQualityParams.getSourceImportParams();
                                String fileResolution = null;
                                if (sourceImportParams != null) {
                                    fileSourceResolution = sourceImportParams.getFileSourceResolution();
                                } else {
                                    fileSourceResolution = null;
                                }
                                SourceStageImportSceneParams sourceImportParams2 = videoQualityParams.getSourceImportParams();
                                if (sourceImportParams2 != null) {
                                    fileAfterCompressResolution = sourceImportParams2.getFileAfterCompressResolution();
                                } else {
                                    fileAfterCompressResolution = null;
                                }
                                PublishStageVideoSceneParams publishVideoParams2 = videoQualityParams.getPublishVideoParams();
                                if (publishVideoParams2 != null) {
                                    runtimeSourceResolution = publishVideoParams2.getRuntimeSourceResolution();
                                } else {
                                    runtimeSourceResolution = null;
                                }
                                PublishStageVideoSceneParams publishVideoParams3 = videoQualityParams.getPublishVideoParams();
                                if (publishVideoParams3 != null) {
                                    runtimeOutputResolution = publishVideoParams3.getRuntimeOutputResolution();
                                } else {
                                    runtimeOutputResolution = null;
                                }
                                if (Intrinsics.areEqual("-1*-1", runtimeOutputResolution)) {
                                    C756600TfL.LIZIZ();
                                    return;
                                }
                                PublishStageVideoSceneParams publishVideoParams4 = videoQualityParams.getPublishVideoParams();
                                if (publishVideoParams4 != null) {
                                    fileResolution = publishVideoParams4.getFileResolution();
                                }
                                C754700TcH c754700TcHLIZ = C754590Tc6.LIZ(fileResolution);
                                if (c754700TcHLIZ == null) {
                                    C756600TfL.LIZJ("[UploadResolutionChecker:check] outputSize is null");
                                    return;
                                }
                                boolean zLIZIZ = C0TA7.LIZIZ(this.LIZ);
                                boolean zLIZIZ2 = C754590Tc6.LIZIZ(fileSourceResolution);
                                if (zLIZIZ2) {
                                    C754700TcH c754700TcHLIZ2 = C754590Tc6.LIZ(runtimeOutputResolution);
                                    if (c754700TcHLIZ2 == null) {
                                        C756600TfL.LIZJ("[UploadResolutionChecker:isMultiVideoPublishValid] compileRuntimeSize is null");
                                        zLIZJ = false;
                                    } else {
                                        zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ2, c754700TcHLIZ);
                                    }
                                } else if (runtimeEnableRemux) {
                                    if (zIsFastImportForLog) {
                                        C754700TcH c754700TcHLIZ3 = C754590Tc6.LIZ(fileSourceResolution);
                                        if (c754700TcHLIZ3 == null) {
                                            C756600TfL.LIZJ("[UploadResolutionChecker:isSingleVideoPublishValid] sourceSize is null");
                                            zLIZJ = false;
                                        } else {
                                            zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ3, c754700TcHLIZ);
                                        }
                                    } else {
                                        C754700TcH c754700TcHLIZ4 = C754590Tc6.LIZ(fileAfterCompressResolution);
                                        if (c754700TcHLIZ4 == null) {
                                            C756600TfL.LIZJ("[UploadResolutionChecker:isSingleVideoPublishValid] sourceCompressSize is null");
                                            zLIZJ = false;
                                        } else {
                                            zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ4, c754700TcHLIZ);
                                        }
                                    }
                                } else {
                                    C754700TcH c754700TcHLIZ5 = C754590Tc6.LIZ(runtimeOutputResolution);
                                    if (c754700TcHLIZ5 == null) {
                                        C756600TfL.LIZJ("[UploadResolutionChecker:isSingleVideoPublishValid] compileRuntimeSize is null");
                                        zLIZJ = false;
                                    } else {
                                        zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ5, c754700TcHLIZ);
                                    }
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[UploadResolutionChecker:check] result: ");
                                sb4.append(zLIZJ);
                                sb4.append(", materialId: ");
                                sb4.append(this.LIZIZ);
                                sb4.append(", isFastImport: ");
                                sb4.append(zIsFastImportForLog);
                                sb4.append(", isEnableRemux: ");
                                sb4.append(runtimeEnableRemux);
                                sb4.append(", isEnableHD: ");
                                sb4.append(zLIZIZ);
                                sb4.append(", isMultiVideo: ");
                                sb4.append(zLIZIZ2);
                                sb4.append(", sourceFileResolution: ");
                                sb4.append(fileSourceResolution);
                                sb4.append(", compressFileResolution: ");
                                sb4.append(fileAfterCompressResolution);
                                sb4.append(", compileBenchmarkResolution: ");
                                sb4.append(runtimeSourceResolution);
                                sb4.append(", compileOutputResolution: ");
                                sb4.append(runtimeOutputResolution);
                                sb4.append(", outputFileResolution: ");
                                sb4.append(fileResolution);
                                StringBuilderCache.release(sb4);
                                C756600TfL.LIZIZ();
                                if (!zLIZJ) {
                                    return;
                                }
                                VideoQualityCheckDialogUtils.LJI(this.LIZIZ, zIsFastImportForLog, runtimeEnableRemux, zLIZIZ, zLIZIZ2, fileSourceResolution, fileAfterCompressResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution);
                                VideoQualityCheckMobUtils.LJFF(this.LIZIZ, zIsFastImportForLog, runtimeEnableRemux, zLIZIZ, zLIZIZ2, fileSourceResolution, fileAfterCompressResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution);
                                return;
                            }
                            C756600TfL.LIZJ("[UploadResolutionChecker:check] isEnableRemux is null");
                        }

                        {
                            Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                            this.LIZ = videoPublishEditModel;
                            this.LIZIZ = str;
                        }
                    };
                } else if (Intrinsics.areEqual(videoPublishEditModel.getEditReportModel().getContentSource(), "shoot") && Intrinsics.areEqual(VideoPublishEditModelExtKt.LJIL(videoPublishEditModel), UGCMonitor.TYPE_VIDEO)) {
                    interfaceC754350Tbi = new InterfaceC754350Tbi(videoPublishEditModel, str) { // from class: X.0Tc3
                        public final VideoPublishEditModel LIZ;
                        public final String LIZIZ;

                        @Override // X.InterfaceC754350Tbi
                        public final void LIZ() {
                            String fileResolution;
                            String runtimeSourceResolution;
                            String runtimeOutputResolution;
                            boolean zLIZJ;
                            C754700TcH c754700TcHLIZ;
                            C756600TfL.LIZIZ();
                            VideoQualityParams videoQualityParams = this.LIZ.getEditReportModel().getVideoQualityParams();
                            if (videoQualityParams == null) {
                                C756600TfL.LIZJ("[RecordResolutionChecker:check] videoQualityParams is null");
                                return;
                            }
                            PublishStageVideoSceneParams publishVideoParams = videoQualityParams.getPublishVideoParams();
                            if (publishVideoParams != null) {
                                boolean runtimeEnableRemux = publishVideoParams.getRuntimeEnableRemux();
                                SourceStageRecordSceneParams sourceRecordParams = videoQualityParams.getSourceRecordParams();
                                String fileResolution2 = null;
                                if (sourceRecordParams != null) {
                                    fileResolution = sourceRecordParams.getFileResolution();
                                } else {
                                    fileResolution = null;
                                }
                                PublishStageVideoSceneParams publishVideoParams2 = videoQualityParams.getPublishVideoParams();
                                if (publishVideoParams2 != null) {
                                    runtimeSourceResolution = publishVideoParams2.getRuntimeSourceResolution();
                                } else {
                                    runtimeSourceResolution = null;
                                }
                                PublishStageVideoSceneParams publishVideoParams3 = videoQualityParams.getPublishVideoParams();
                                if (publishVideoParams3 != null) {
                                    runtimeOutputResolution = publishVideoParams3.getRuntimeOutputResolution();
                                } else {
                                    runtimeOutputResolution = null;
                                }
                                PublishStageVideoSceneParams publishVideoParams4 = videoQualityParams.getPublishVideoParams();
                                if (publishVideoParams4 != null) {
                                    fileResolution2 = publishVideoParams4.getFileResolution();
                                }
                                C754700TcH c754700TcHLIZ2 = C754590Tc6.LIZ(fileResolution2);
                                if (c754700TcHLIZ2 == null) {
                                    C756600TfL.LIZJ("[RecordResolutionChecker:check] outputSize is null");
                                    return;
                                }
                                boolean zLIZIZ = C0TA7.LIZIZ(this.LIZ);
                                boolean zLIZIZ2 = C754590Tc6.LIZIZ(fileResolution);
                                if (runtimeEnableRemux) {
                                    if (zLIZIZ2) {
                                        if (fileResolution != null) {
                                            c754700TcHLIZ = C754590Tc6.LIZ(StringsKt__StringsKt.substringBefore(fileResolution, Constants.ACCEPT_TIME_SEPARATOR_SP, ""));
                                        }
                                        C756600TfL.LIZJ("[RecordResolutionChecker:isVideoPublishValid] sourceSize is null");
                                        zLIZJ = false;
                                    } else {
                                        c754700TcHLIZ = C754590Tc6.LIZ(fileResolution);
                                    }
                                    if (c754700TcHLIZ != null) {
                                        zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ, c754700TcHLIZ2);
                                    }
                                    C756600TfL.LIZJ("[RecordResolutionChecker:isVideoPublishValid] sourceSize is null");
                                    zLIZJ = false;
                                } else {
                                    C754700TcH c754700TcHLIZ3 = C754590Tc6.LIZ(runtimeOutputResolution);
                                    if (c754700TcHLIZ3 == null) {
                                        C756600TfL.LIZJ("[RecordResolutionChecker:isVideoPublishValid] compileRuntimeSize is null");
                                        zLIZJ = false;
                                    } else {
                                        zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ3, c754700TcHLIZ2);
                                    }
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[RecordResolutionChecker:check] result: ");
                                sb4.append(zLIZJ);
                                sb4.append(", materialId: ");
                                sb4.append(this.LIZIZ);
                                sb4.append(", isEnableRemux: ");
                                sb4.append(runtimeEnableRemux);
                                sb4.append(", isEnableHD: ");
                                sb4.append(zLIZIZ);
                                sb4.append(", isMultiVideo: ");
                                sb4.append(zLIZIZ2);
                                sb4.append(", sourceFileResolution: ");
                                sb4.append(fileResolution);
                                sb4.append(", compileBenchmarkResolution: ");
                                sb4.append(runtimeSourceResolution);
                                sb4.append(", compileOutputResolution: ");
                                sb4.append(runtimeOutputResolution);
                                sb4.append(", outputFileResolution: ");
                                sb4.append(fileResolution2);
                                StringBuilderCache.release(sb4);
                                C756600TfL.LIZIZ();
                                if (!zLIZJ) {
                                    return;
                                }
                                VideoQualityCheckDialogUtils.LJFF(this.LIZIZ, runtimeEnableRemux, zLIZIZ, zLIZIZ2, fileResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution2);
                                VideoQualityCheckMobUtils.LJ(this.LIZIZ, runtimeEnableRemux, zLIZIZ, zLIZIZ2, fileResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution2);
                                return;
                            }
                            C756600TfL.LIZJ("[RecordResolutionChecker:check] isEnableRemux is null");
                        }

                        {
                            Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                            this.LIZ = videoPublishEditModel;
                            this.LIZIZ = str;
                        }
                    };
                } else {
                    boolean zLJJJJI = VideoPublishEditModelExt.LJJJJI(videoPublishEditModel);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[VideoQualityCheckUtils:isInFallbackCase] ");
                    sb4.append(zLJJJJI);
                    StringBuilderCache.release(sb4);
                    C756600TfL.LIZIZ();
                    if (zLJJJJI) {
                        interfaceC754350Tbi = new InterfaceC754350Tbi(videoPublishEditModel, str) { // from class: X.0Tc0
                            public final VideoPublishEditModel LIZ;
                            public final String LIZIZ;

                            @Override // X.InterfaceC754350Tbi
                            public final void LIZ() {
                                String runtimeSourceResolution;
                                String runtimeOutputResolution;
                                C756600TfL.LIZIZ();
                                VideoQualityParams videoQualityParams = this.LIZ.getEditReportModel().getVideoQualityParams();
                                if (videoQualityParams == null) {
                                    C756600TfL.LIZJ("[FallbackResolutionChecker:check] videoQualityParams is null");
                                    return;
                                }
                                boolean zLIZIZ = C0TA7.LIZIZ(this.LIZ);
                                PublishStageVideoSceneParams publishVideoParams = videoQualityParams.getPublishVideoParams();
                                String fileResolution = null;
                                if (publishVideoParams != null) {
                                    runtimeSourceResolution = publishVideoParams.getRuntimeSourceResolution();
                                } else {
                                    runtimeSourceResolution = null;
                                }
                                PublishStageVideoSceneParams publishVideoParams2 = videoQualityParams.getPublishVideoParams();
                                if (publishVideoParams2 != null) {
                                    runtimeOutputResolution = publishVideoParams2.getRuntimeOutputResolution();
                                } else {
                                    runtimeOutputResolution = null;
                                }
                                PublishStageVideoSceneParams publishVideoParams3 = videoQualityParams.getPublishVideoParams();
                                if (publishVideoParams3 != null) {
                                    fileResolution = publishVideoParams3.getFileResolution();
                                }
                                C754700TcH c754700TcHLIZ = C754590Tc6.LIZ(fileResolution);
                                if (c754700TcHLIZ == null) {
                                    C756600TfL.LIZJ("[FallbackResolutionChecker:check] outputSize is null");
                                    return;
                                }
                                C754700TcH c754700TcHLIZ2 = C754590Tc6.LIZ(runtimeOutputResolution);
                                if (c754700TcHLIZ2 == null) {
                                    C756600TfL.LIZJ("[FallbackResolutionChecker:check] compileRuntimeSize is null");
                                    return;
                                }
                                boolean zLIZJ = C754590Tc6.LIZJ(c754700TcHLIZ2, c754700TcHLIZ);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("[FallbackResolutionChecker:check] result: ");
                                sb5.append(zLIZJ);
                                sb5.append(", materialId: ");
                                sb5.append(this.LIZIZ);
                                sb5.append(", isEnableHD: ");
                                sb5.append(zLIZIZ);
                                sb5.append(", compileBenchmarkResolution: ");
                                sb5.append(runtimeSourceResolution);
                                sb5.append(", compileOutputResolution: ");
                                sb5.append(runtimeOutputResolution);
                                sb5.append(", outputFileResolution: ");
                                sb5.append(fileResolution);
                                StringBuilderCache.release(sb5);
                                C756600TfL.LIZIZ();
                                if (!zLIZJ) {
                                    return;
                                }
                                VideoQualityCheckDialogUtils.LIZLLL(this.LIZIZ, runtimeSourceResolution, runtimeOutputResolution, fileResolution, zLIZIZ);
                                VideoQualityCheckMobUtils.LIZIZ(this.LIZIZ, runtimeSourceResolution, runtimeOutputResolution, fileResolution, zLIZIZ);
                            }

                            {
                                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                                this.LIZ = videoPublishEditModel;
                                this.LIZIZ = str;
                            }
                        };
                    } else {
                        VideoQualityCheckMobUtils.LIZJ(videoPublishEditModel, str);
                        return;
                    }
                }
                interfaceC754350Tbi.LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
