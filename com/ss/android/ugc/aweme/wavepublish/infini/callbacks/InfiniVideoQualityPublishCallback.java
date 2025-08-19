package com.ss.android.ugc.aweme.wavepublish.infini.callbacks;

import X.C0T5T;
import X.C0TH7;
import X.C2268221DjV;
import X.C502410JgK;
import X.C756600TfL;
import X.C771600U8l;
import X.InterfaceC754350Tbi;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.videoquality.publish.da.VideoQualityCheckMobUtils;
import com.ss.android.ugc.aweme.videoquality.publish.dialog.VideoQualityCheckDialogUtils;
import com.ss.ugc.aweme.creative.PublishStageVideoSceneParams;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import com.ss.ugc.aweme.creative.SourceStageRecordSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniVideoQualityPublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "InfiniVideoQuality";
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
        final CreationData creationData;
        InterfaceC754350Tbi interfaceC754350Tbi;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        if (!SettingsManager.getInstance().getBooleanValue("enable_publish_video_quality_check", true)) {
            return;
        }
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        if (result instanceof C502410JgK) {
            CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
            BaseShortVideoContext editModel = model.getEditModel();
            if ((editModel instanceof CreationData) && (creationData = (CreationData) editModel) != null) {
                int publishType = model.getPublishType();
                if (publishType != 0) {
                    if (publishType == 10) {
                        final String str = createBaseAwemeResponse.itemAwemeId;
                        C771600U8l c771600U8l = C771600U8l.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[VideoQualityPublishCallback:createImageQualityChecker] shootWay: ");
                        sb.append(creationData.getEditReportModel().getShootWay());
                        sb.append(", contentSource: ");
                        sb.append(C0TH7.GV(creationData));
                        sb.append(", contentType: ");
                        sb.append(CreationReviewerExtKt.LJJIL(creationData));
                        sb.append(", awemeType: ");
                        sb.append(CreationReviewerExtKt.LJJIJIL(creationData));
                        StringBuilderCache.release(sb);
                        c771600U8l.LIZJ();
                        new InterfaceC754350Tbi(model, creationData, str) { // from class: X.0Tbh
                            public final CreationData LIZ;
                            public final String LIZIZ;

                            /* JADX WARN: Removed duplicated region for block: B:41:0x0124  */
                            /* JADX WARN: Removed duplicated region for block: B:44:0x013f  */
                            /* JADX WARN: Removed duplicated region for block: B:46:0x0242  */
                            /* JADX WARN: Removed duplicated region for block: B:47:0x0246  */
                            @Override // X.InterfaceC754350Tbi
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ() {
                                /*
                                    Method dump skipped, instructions count: 786
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C754340Tbh.LIZ():void");
                            }

                            public static int LIZIZ(InfiniClipOriginalData infiniClipOriginalData, InfiniPackSyntheticData infiniPackSyntheticData) {
                                if (infiniClipOriginalData.getRotatedWidth() == infiniPackSyntheticData.getImageUploadData().getWidth() && infiniClipOriginalData.getRotatedHeight() == infiniPackSyntheticData.getImageUploadData().getHeight() && infiniClipOriginalData.getOriginFileSize() == infiniPackSyntheticData.getImageUploadData().getSize()) {
                                    return 0;
                                }
                                return 1;
                            }

                            {
                                Intrinsics.checkNotNullParameter(model, "publishModel");
                                Intrinsics.checkNotNullParameter(creationData, "creationData");
                                this.LIZ = creationData;
                                this.LIZIZ = str;
                            }
                        }.LIZ();
                    }
                } else {
                    final String str2 = createBaseAwemeResponse.materialId;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[VideoQualityPublishCallback:createVideoResolutionChecker] shootWay: ");
                    sb2.append(creationData.getEditReportModel().getShootWay());
                    sb2.append(", contentSource: ");
                    sb2.append(C0TH7.GV(creationData));
                    sb2.append(", contentType: ");
                    sb2.append(CreationReviewerExtKt.LJJIL(creationData));
                    sb2.append(", awemeType: ");
                    sb2.append(CreationReviewerExtKt.LJJIJIL(creationData));
                    StringBuilderCache.release(sb2);
                    C756600TfL.LIZIZ();
                    boolean zLLLFF = CreationReviewerExtKt.LLLFF(creationData);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[VideoQualityCheckUtils:isInIgnoreCaseForInfini] ");
                    sb3.append(zLLLFF);
                    StringBuilderCache.release(sb3);
                    C756600TfL.LIZIZ();
                    if (!zLLLFF) {
                        if (creationData.getEditImportModel().isUploadType()) {
                            interfaceC754350Tbi = new InterfaceC754350Tbi(creationData, str2) { // from class: X.0Tc2
                                public final CreationData LIZ;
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
                                        boolean zLIZJ2 = C0TA7.LIZJ(this.LIZ);
                                        boolean zLIZIZ = C754590Tc6.LIZIZ(fileSourceResolution);
                                        if (zLIZIZ) {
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
                                        sb4.append(zLIZJ2);
                                        sb4.append(", isMultiVideo: ");
                                        sb4.append(zLIZIZ);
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
                                        VideoQualityCheckDialogUtils.LJI(this.LIZIZ, zIsFastImportForLog, runtimeEnableRemux, zLIZJ2, zLIZIZ, fileSourceResolution, fileAfterCompressResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution);
                                        VideoQualityCheckMobUtils.LJFF(this.LIZIZ, zIsFastImportForLog, runtimeEnableRemux, zLIZJ2, zLIZIZ, fileSourceResolution, fileAfterCompressResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution);
                                        return;
                                    }
                                    C756600TfL.LIZJ("[UploadResolutionChecker:check] isEnableRemux is null");
                                }

                                {
                                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                                    this.LIZ = creationData;
                                    this.LIZIZ = str2;
                                }
                            };
                        } else if (Intrinsics.areEqual(creationData.getEditReportModel().getContentSource(), "shoot") && Intrinsics.areEqual(CreationReviewerExtKt.LJJIL(creationData), UGCMonitor.TYPE_VIDEO)) {
                            interfaceC754350Tbi = new InterfaceC754350Tbi(creationData, str2) { // from class: X.0Tc4
                                public final CreationData LIZ;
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
                                        boolean zLIZJ2 = C0TA7.LIZJ(this.LIZ);
                                        boolean zLIZIZ = C754590Tc6.LIZIZ(fileResolution);
                                        if (runtimeEnableRemux) {
                                            if (zLIZIZ) {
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
                                        sb4.append(zLIZJ2);
                                        sb4.append(", isMultiVideo: ");
                                        sb4.append(zLIZIZ);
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
                                        VideoQualityCheckDialogUtils.LJFF(this.LIZIZ, runtimeEnableRemux, zLIZJ2, zLIZIZ, fileResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution2);
                                        VideoQualityCheckMobUtils.LJ(this.LIZIZ, runtimeEnableRemux, zLIZJ2, zLIZIZ, fileResolution, runtimeSourceResolution, runtimeOutputResolution, fileResolution2);
                                        return;
                                    }
                                    C756600TfL.LIZJ("[RecordResolutionChecker:check] isEnableRemux is null");
                                }

                                {
                                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                                    this.LIZ = creationData;
                                    this.LIZIZ = str2;
                                }
                            };
                        } else {
                            boolean zIsPhotoMvMode = creationData.getEditContextModel().isPhotoMvMode();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[VideoQualityCheckUtils:isInFallbackCase] ");
                            sb4.append(zIsPhotoMvMode);
                            StringBuilderCache.release(sb4);
                            C756600TfL.LIZIZ();
                            if (zIsPhotoMvMode) {
                                interfaceC754350Tbi = new InterfaceC754350Tbi(creationData, str2) { // from class: X.0Tc5
                                    public final CreationData LIZ;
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
                                        boolean zLIZJ = C0TA7.LIZJ(this.LIZ);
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
                                        boolean zLIZJ2 = C754590Tc6.LIZJ(c754700TcHLIZ2, c754700TcHLIZ);
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("[FallbackResolutionChecker:check] result: ");
                                        sb5.append(zLIZJ2);
                                        sb5.append(", materialId: ");
                                        sb5.append(this.LIZIZ);
                                        sb5.append(", isEnableHD: ");
                                        sb5.append(zLIZJ);
                                        sb5.append(", compileBenchmarkResolution: ");
                                        sb5.append(runtimeSourceResolution);
                                        sb5.append(", compileOutputResolution: ");
                                        sb5.append(runtimeOutputResolution);
                                        sb5.append(", outputFileResolution: ");
                                        sb5.append(fileResolution);
                                        StringBuilderCache.release(sb5);
                                        C756600TfL.LIZIZ();
                                        if (!zLIZJ2) {
                                            return;
                                        }
                                        VideoQualityCheckDialogUtils.LIZLLL(this.LIZIZ, runtimeSourceResolution, runtimeOutputResolution, fileResolution, zLIZJ);
                                        VideoQualityCheckMobUtils.LIZIZ(this.LIZIZ, runtimeSourceResolution, runtimeOutputResolution, fileResolution, zLIZJ);
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(creationData, "creationData");
                                        this.LIZ = creationData;
                                        this.LIZIZ = str2;
                                    }
                                };
                            } else {
                                VideoQualityCheckMobUtils.LIZLLL(creationData, str2);
                            }
                        }
                        interfaceC754350Tbi.LIZ();
                    }
                }
                C0T5T.LJ(new ALambdaS292S0300000_18(model, creationData, createBaseAwemeResponse, 74));
            }
        }
        C2268221DjV.LIZ().LJLIIL().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
