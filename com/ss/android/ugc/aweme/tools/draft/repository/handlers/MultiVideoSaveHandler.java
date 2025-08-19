package com.ss.android.ugc.aweme.tools.draft.repository.handlers;

import X.C0GFS;
import X.C0S7X;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import X.C426320Ggt;
import X.C427920GjT;
import X.C676810QZw;
import X.C701980RYr;
import X.C749730TMi;
import X.C750150TNy;
import X.C756600TfL;
import X.InterfaceC426440Gh5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.MVModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes11.dex */
public final class MultiVideoSaveHandler implements InterfaceC426440Gh5 {
    public final HashMap<String, String> LIZ = new HashMap<>();

    @Override // X.InterfaceC426440Gh5
    public final Map<String, String> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZ(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426440Gh5
    public final Set LIZIZ(C426320Ggt params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return SetsKt__SetsKt.hashSetOf(new File(C1FEY.LIZIZ).getPath());
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZLLL(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) params.LIZJ;
        if (videoPublishEditModel != null) {
            final Workspace workspaceLIZ = C749730TMi.LIZ(videoPublishEditModel);
            if (params.LIZ.isManual() && params.LIZ != DraftSaveFrom.SAVE_DRAFT_WHILE_SAVE_LOCAL) {
                IAVPublishService iAVPublishServicePublishService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
                if (iAVPublishServicePublishService.isPublishing()) {
                    C1G59.LIZJ(C0GFS.LIZIZ, "DeleteRecordFilesOnSaveDraft: delay to after cancel");
                    iAVPublishServicePublishService.addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.MultiVideoSaveHandler$onPostSaveDatabase$1$1
                        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                        public String getTag() {
                            return "MultiVideoHandler.onPostSaveDatabase";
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
                        public void onFinish(EndResult result, PublishModel model) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(model, "model");
                            C1G59.LIZJ(C0GFS.LIZIZ, "DeleteRecordFilesOnSaveDraft: delete on after cancel");
                            workspaceLIZ.a.Wh();
                        }

                        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                        @Deprecated(message = "请使用onStageUpdateV2")
                        public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                            PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
                        }
                    }, iAVPublishServicePublishService.getLastTaskId());
                } else {
                    C1G59.LIZJ(C0GFS.LIZIZ, "DeleteRecordFilesOnSaveDraft: delete direct");
                    workspaceLIZ.a.Wh();
                }
            }
        }
    }

    @Override // X.InterfaceC426440Gh5
    public final void LJ(C426320Ggt<VideoPublishEditModel> params) {
        MultiEditVideoRecordData multiEditVideoRecordData;
        List<MultiEditVideoSegmentRecordData> list;
        MVModel mv;
        MvCreateVideoData mvCreateVideoData;
        List<MultiEditVideoSegmentRecordData> list2;
        List<MultiEditVideoSegmentRecordData> list3;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(awemeDraft.LJJIII());
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI = awemeDraft.LJJLJLI();
        if (multiEditVideoStatusRecordDataLJJLJLI != null && multiEditVideoStatusRecordDataLJJLJLI.curMultiEditVideoRecordData != null) {
            if (C676810QZw.LIZ(multiEditVideoStatusRecordDataLJJLJLI.curMultiEditVideoRecordData.segmentDataList)) {
                DraftMonitorLog.LIZIZ("[copyDirMultiRecordData]: segmentDataList is empty");
            } else {
                draftPathServiceLJ.LJIIJ(new File(C1FEY.LIZIZ), DraftResourceType.MULTI_EDIT);
            }
        } else {
            DraftMonitorLog.LIZIZ("[copyDirMultiRecordData]: multiEditVideoRecordData is empty");
        }
        AwemeDraft awemeDraft2 = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft2);
        String str = C1FEY.LIZIZ;
        String strLIZ = C427920GjT.LIZ(draftPathServiceLJ.LIZLLL(DraftResourceType.MULTI_EDIT));
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI2 = awemeDraft2.LJJLJLI();
        ArrayList arrayList = new ArrayList();
        if (multiEditVideoStatusRecordDataLJJLJLI2 != null) {
            MultiEditVideoRecordData multiEditVideoRecordData2 = multiEditVideoStatusRecordDataLJJLJLI2.curMultiEditVideoRecordData;
            if (multiEditVideoRecordData2 != null && (list3 = multiEditVideoRecordData2.segmentDataList) != null) {
                for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : list3) {
                    String str2 = C0S7X.LIZ;
                    Intrinsics.checkNotNull(str);
                    C0S7X.LIZJ(multiEditVideoSegmentRecordData, str, strLIZ, new ALambdaS955S0100000_18(this, 22));
                    String str3 = multiEditVideoSegmentRecordData.draftAudioPath;
                    if (str3 != null) {
                        arrayList.add(str3);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[setMultiRecordDraftPath]: video path = ");
                    sb.append(multiEditVideoSegmentRecordData.videoPath);
                    sb.append(" draft video path = ");
                    sb.append(multiEditVideoSegmentRecordData.draftVideoPath);
                    sb.append("  audio path = ");
                    sb.append(multiEditVideoSegmentRecordData.audioPath);
                    sb.append(" draft audio path = ");
                    sb.append(multiEditVideoSegmentRecordData.draftAudioPath);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                }
            }
            MultiEditVideoRecordData multiEditVideoRecordData3 = multiEditVideoStatusRecordDataLJJLJLI2.restoreMultiEditVideoRecordData;
            if (multiEditVideoRecordData3 != null && (list2 = multiEditVideoRecordData3.segmentDataList) != null) {
                for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData2 : list2) {
                    String str4 = C0S7X.LIZ;
                    Intrinsics.checkNotNull(str);
                    C0S7X.LIZJ(multiEditVideoSegmentRecordData2, str, strLIZ, new ALambdaS955S0100000_18(this, 23));
                }
            }
        }
        if (awemeDraft2.LLJJ()) {
            KtvRecordParam ktvRecordParamLJJLIIIJLJLI = awemeDraft2.LJJLIIIJLJLI();
            if (ktvRecordParamLJJLIIIJLJLI != null) {
                ktvRecordParamLJJLIIIJLJLI.setAudioPaths(arrayList);
            }
            AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft2.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (mv = awemeDraftModelLJJIJ.getMv()) != null && (mvCreateVideoData = mv.getMvCreateVideoData()) != null) {
                mvCreateVideoData.ktvAudioPaths = (String[]) arrayList.toArray(new String[0]);
            }
        }
        C750150TNy c750150TNyLJJJJI = awemeDraft2.LJJJJI();
        if (c750150TNyLJJJJI != null && c750150TNyLJJJJI.LLFFF() != null) {
            DraftMonitorLog.LIZIZ("setPreviewInfo");
            C750150TNy c750150TNyLJJJJI2 = awemeDraft2.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI2);
            EditPreviewInfo editPreviewInfoLLFFF = c750150TNyLJJJJI2.LLFFF();
            Intrinsics.checkNotNull(editPreviewInfoLLFFF);
            int previewWidth = editPreviewInfoLLFFF.getPreviewWidth();
            int previewHeight = editPreviewInfoLLFFF.getPreviewHeight();
            MultiEditVideoRecordData multiEditVideoRecordData4 = awemeDraft2.LJJLJLI().curMultiEditVideoRecordData;
            C750150TNy c750150TNyLJJJJI3 = awemeDraft2.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI3);
            EditPreviewInfo editPreviewInfoLLFFF2 = c750150TNyLJJJJI3.LLFFF();
            Intrinsics.checkNotNull(editPreviewInfoLLFFF2);
            Pair pair = new Pair(multiEditVideoRecordData4, editPreviewInfoLLFFF2);
            C701980RYr c701980RYr = new C701980RYr(previewWidth, previewHeight, 0L, 0L);
            List<MultiEditVideoSegmentRecordData> segmentDataList = ((MultiEditVideoRecordData) pair.getFirst()).segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(segmentDataList, 10));
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData3 : segmentDataList) {
                String str5 = multiEditVideoSegmentRecordData3.draftAudioPath;
                if (str5 == null) {
                    str5 = "";
                }
                String draftVideoPath = multiEditVideoSegmentRecordData3.draftVideoPath;
                Intrinsics.checkNotNullExpressionValue(draftVideoPath, "draftVideoPath");
                EditVideoSegment editVideoSegment = new EditVideoSegment(draftVideoPath, str5, new VideoFileInfo(((EditPreviewInfo) pair.getSecond()).getPreviewWidth(), ((EditPreviewInfo) pair.getSecond()).getPreviewHeight(), multiEditVideoSegmentRecordData3.videoLength / 1000, -100, 0, -1, -1, -1, -100, false, 0, 0));
                editVideoSegment.setVideoCutInfo(new VideoCutInfo(multiEditVideoSegmentRecordData3.startTime, multiEditVideoSegmentRecordData3.endTime, multiEditVideoSegmentRecordData3.videoSpeed, multiEditVideoSegmentRecordData3.rotate));
                arrayList2.add(editVideoSegment);
            }
            EditPreviewInfo editPreviewInfoLIZ = c701980RYr.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
            editPreviewInfoLIZ.setReverseAudioArray(((EditPreviewInfo) pair.getSecond()).getReverseAudioArray());
            editPreviewInfoLIZ.setReverseVideoArray(((EditPreviewInfo) pair.getSecond()).getReverseVideoArray());
            editPreviewInfoLIZ.setTempVideoArray(((EditPreviewInfo) pair.getSecond()).getTempVideoArray());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[MultiRecordDraftPreviewFactory] previewSize: ");
            sb2.append(editPreviewInfoLIZ.getPreviewWidth());
            sb2.append('x');
            sb2.append(editPreviewInfoLIZ.getPreviewHeight());
            sb2.append(", srcWidthArray: ");
            String string = Arrays.toString(editPreviewInfoLIZ.getTotalVideoWidth());
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
            sb2.append(", srcHeightArray: ");
            String string2 = Arrays.toString(editPreviewInfoLIZ.getTotalVideoHeight());
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            sb2.append(string2);
            C756600TfL.LIZLLL(StringBuilderCache.release(sb2));
            awemeDraft2.LLLLLLLLL(editPreviewInfoLIZ);
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI3 = awemeDraft2.LJJLJLI();
            if (multiEditVideoStatusRecordDataLJJLJLI3 != null && (multiEditVideoRecordData = multiEditVideoStatusRecordDataLJJLJLI3.curMultiEditVideoRecordData) != null && (list = multiEditVideoRecordData.segmentDataList) != null) {
                for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData4 : list) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[renamePreviewInfo]: video path = ");
                    sb3.append(multiEditVideoSegmentRecordData4.videoPath);
                    sb3.append(" draft video path = ");
                    sb3.append(multiEditVideoSegmentRecordData4.draftVideoPath);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                }
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("setPreviewInfo draft.extras = ");
        sb4.append(awemeDraft2.LJJJJI());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
    }
}
