package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C0S71;
import X.C0S7X;
import X.C2268221DjV;
import X.C426320Ggt;
import X.C427300GiT;
import X.C701980RYr;
import X.C750150TNy;
import X.C756600TfL;
import X.InterfaceC426440Gh5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftFileUtils;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CutSaveHandler implements InterfaceC426440Gh5 {
    public final HashMap<String, String> LIZ = new HashMap<>();

    @Override // X.InterfaceC426440Gh5
    public final Map<String, String> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZLLL(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426440Gh5
    public final Set<String> LIZIZ(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashSet hashSet = new HashSet();
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        if (awemeDraft.LJJLJLI() != null && awemeDraft.LJJLJLI().curMultiEditVideoRecordData != null) {
            List<MultiEditVideoSegmentRecordData> segmentDataList = awemeDraft.LJJLJLI().curMultiEditVideoRecordData.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(segmentDataList, 10));
            Iterator<T> it = segmentDataList.iterator();
            while (it.hasNext()) {
                arrayList.add(((MultiEditVideoSegmentRecordData) it.next()).videoPath);
            }
            hashSet.addAll(arrayList);
            return hashSet;
        }
        DraftMonitorLog.LIZIZ("[saveDraftCopyFile]: multiEditVideoRecordData is empty");
        return hashSet;
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZ(C426320Ggt<VideoPublishEditModel> params) {
        MultiEditVideoRecordData multiEditVideoRecordDataLIZIZ;
        List<MultiEditVideoSegmentRecordData> list;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        if (awemeDraft.LJJJJI() != null) {
            C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI);
            if (c750150TNyLJJJJI.LLFFF() != null) {
                DraftMonitorLog.LIZIZ("setPreviewInfo");
                if (awemeDraft.LJJJJI() != null) {
                    C750150TNy c750150TNyLJJJJI2 = awemeDraft.LJJJJI();
                    Intrinsics.checkNotNull(c750150TNyLJJJJI2);
                    if (c750150TNyLJJJJI2.LLFFF() != null) {
                        MultiEditVideoRecordData multiEditVideoRecordData = awemeDraft.LJJLJLI().curMultiEditVideoRecordData;
                        int i = 0;
                        if (multiEditVideoRecordData != null && (list = multiEditVideoRecordData.segmentDataList) != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (((MultiEditVideoSegmentRecordData) obj).enable) {
                                    arrayList.add(obj);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                i += (int) ((r4.endTime - r4.startTime) / ((MultiEditVideoSegmentRecordData) it.next()).videoSpeed);
                            }
                        }
                        if (i > 3600000) {
                            String str = C0S7X.LIZ;
                            multiEditVideoRecordDataLIZIZ = C0S7X.LIZIZ(awemeDraft.LJJLJLI().curMultiEditVideoRecordData, null);
                            C0S71.LJI(multiEditVideoRecordDataLIZIZ, 0L, 3600000L);
                        } else {
                            multiEditVideoRecordDataLIZIZ = awemeDraft.LJJLJLI().curMultiEditVideoRecordData;
                        }
                        C750150TNy c750150TNyLJJJJI3 = awemeDraft.LJJJJI();
                        Intrinsics.checkNotNull(c750150TNyLJJJJI3);
                        EditPreviewInfo editPreviewInfoLLFFF = c750150TNyLJJJJI3.LLFFF();
                        Intrinsics.checkNotNull(editPreviewInfoLLFFF);
                        int previewWidth = editPreviewInfoLLFFF.getPreviewWidth();
                        int previewHeight = editPreviewInfoLLFFF.getPreviewHeight();
                        C750150TNy c750150TNyLJJJJI4 = awemeDraft.LJJJJI();
                        Intrinsics.checkNotNull(c750150TNyLJJJJI4);
                        EditPreviewInfo editPreviewInfoLLFFF2 = c750150TNyLJJJJI4.LLFFF();
                        Intrinsics.checkNotNull(editPreviewInfoLLFFF2);
                        Pair pair = new Pair(multiEditVideoRecordDataLIZIZ, editPreviewInfoLLFFF2);
                        C701980RYr c701980RYr = new C701980RYr(previewWidth, previewHeight, 0L, 0L);
                        List<MultiEditVideoSegmentRecordData> segmentDataList = ((MultiEditVideoRecordData) pair.getFirst()).segmentDataList;
                        Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : segmentDataList) {
                            if (((MultiEditVideoSegmentRecordData) obj2).enable) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) it2.next();
                            String videoPath = multiEditVideoSegmentRecordData.videoPath;
                            Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
                            EditVideoSegment editVideoSegment = new EditVideoSegment(videoPath, multiEditVideoSegmentRecordData.audioPath, new VideoFileInfo(multiEditVideoSegmentRecordData.width, multiEditVideoSegmentRecordData.height, multiEditVideoSegmentRecordData.videoLength / 1000, -100, 0, -1, -1, -1, -100, false, 0, 0));
                            editVideoSegment.setVideoCutInfo(new VideoCutInfo(multiEditVideoSegmentRecordData.startTime, multiEditVideoSegmentRecordData.endTime, multiEditVideoSegmentRecordData.videoSpeed, multiEditVideoSegmentRecordData.rotate));
                            arrayList3.add(editVideoSegment);
                        }
                        EditPreviewInfo editPreviewInfoLIZ = c701980RYr.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
                        editPreviewInfoLIZ.setReverseAudioArray(((EditPreviewInfo) pair.getSecond()).getReverseAudioArray());
                        editPreviewInfoLIZ.setReverseVideoArray(((EditPreviewInfo) pair.getSecond()).getReverseVideoArray());
                        editPreviewInfoLIZ.setTempVideoArray(((EditPreviewInfo) pair.getSecond()).getTempVideoArray());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[MultiRecordDataDraftPreviewFactory2] previewSize: ");
                        sb.append(editPreviewInfoLIZ.getPreviewWidth());
                        sb.append('x');
                        sb.append(editPreviewInfoLIZ.getPreviewHeight());
                        sb.append(", srcWidthArray: ");
                        String string = Arrays.toString(editPreviewInfoLIZ.getTotalVideoWidth());
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        sb.append(string);
                        sb.append(", srcHeightArray: ");
                        String string2 = Arrays.toString(editPreviewInfoLIZ.getTotalVideoHeight());
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        sb.append(string2);
                        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
                        awemeDraft.LLLLLLLLL(editPreviewInfoLIZ);
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setPreviewInfo draft.extras = ");
                sb2.append(awemeDraft.LJJJJI());
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // X.InterfaceC426440Gh5
    public final void LJ(C426320Ggt<VideoPublishEditModel> params) {
        CanvasExtra extra;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(awemeDraft.LJJIII());
        String str = C0S7X.LIZ;
        String path = draftPathServiceLJ.LIZLLL(DraftResourceType.IMPORT).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        ALambdaS955S0100000_18 aLambdaS955S0100000_18 = new ALambdaS955S0100000_18(this, 24);
        String str2 = "success";
        if (awemeDraft.LJJLJLI() != null && awemeDraft.LJJLJLI().curMultiEditVideoRecordData != null) {
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI = awemeDraft.LJJLJLI();
            if (multiEditVideoStatusRecordDataLJJLJLI == null) {
                DraftMonitorLog.LIZIZ("[copyDirMultiRecordData]: multiEditVideoRecordData is empty");
            } else {
                List<MultiEditVideoSegmentRecordData> list = multiEditVideoStatusRecordDataLJJLJLI.curMultiEditVideoRecordData.segmentDataList;
                if (list != null && !list.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[copyDirMultiRecordData]: start copy, destDir = ");
                    sb.append(path);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                    String str3 = "success";
                    for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : list) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(path);
                        sb2.append(File.separator);
                        sb2.append(new File(multiEditVideoSegmentRecordData.videoPath).getName());
                        String strRelease = StringBuilderCache.release(sb2);
                        String strLIZJ = DraftFileUtils.LIZJ(multiEditVideoSegmentRecordData.videoPath, strRelease);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("draftOpt==>copy full video data segment.videoPath = ");
                        sb3.append(multiEditVideoSegmentRecordData.videoPath);
                        sb3.append(" newVideoPath = ");
                        sb3.append(strRelease);
                        sb3.append(" retMsg = ");
                        sb3.append(strLIZJ);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                        if (!Intrinsics.areEqual(strLIZJ, "success")) {
                            str3 = strLIZJ;
                        } else {
                            String videoPath = multiEditVideoSegmentRecordData.videoPath;
                            Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
                            aLambdaS955S0100000_18.invoke(videoPath, strRelease);
                            multiEditVideoSegmentRecordData.draftVideoPath = strRelease;
                            multiEditVideoSegmentRecordData.videoPath = strRelease;
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[copyDirMultiRecordData]: end copy, destDir = ");
                    sb4.append(path);
                    sb4.append(" retCode : + ");
                    sb4.append(str3);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                    str2 = str3;
                } else {
                    DraftMonitorLog.LIZIZ("[copyDirMultiRecordData]: segmentDataList is empty");
                }
            }
        } else {
            DraftMonitorLog.LIZIZ("[saveDraftCopyFile]: multiEditVideoRecordData is empty");
        }
        CanvasVideoData canvasVideoDataLJIJJ = awemeDraft.LJIJJ();
        if (canvasVideoDataLJIJJ != null && (extra = canvasVideoDataLJIJJ.getExtra()) != null && extra.getSocialExpressType() == 11) {
            return;
        }
        DraftCopyException.Companion.getClass();
        C427300GiT.LIZ(str2);
    }
}
