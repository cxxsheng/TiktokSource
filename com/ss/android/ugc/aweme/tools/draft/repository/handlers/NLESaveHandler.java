package com.ss.android.ugc.aweme.tools.draft.repository.handlers;

import X.C0GFS;
import X.C0SKL;
import X.C1G59;
import X.C426320Ggt;
import X.C750150TNy;
import X.InterfaceC429180GlV;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftVideoSegment;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes10.dex */
public final class NLESaveHandler {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(NLEEditor nleEditor, Function1 log) {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ;
        String strLJ;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        Intrinsics.checkNotNullParameter(log, "log");
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLIIIJ()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it3.hasNext()) {
                NLESegment nLESegmentLJJLIIIJILLIZJL = it3.next().LJJLIIIJILLIZJL();
                if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null && (nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getAVFile())) != null) {
                    String strLJ2 = nLEResourceAVLJIJJ.LJ();
                    Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
                    if (!StringsKt__StringsJVMKt.startsWith$default(strLJ2, "http", false, 2, null) && ((strLJ = nLEResourceAVLJIJJ.LJ()) == null || !FileUtils.LIZJ(strLJ))) {
                        arrayList.add(nLEResourceAVLJIJJ.LJ());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" lost file: ");
                        sb.append(nLEResourceAVLJIJJ.LJ());
                        log.invoke(StringBuilderCache.release(sb));
                    }
                }
            }
        }
        return arrayList;
    }

    public static void LIZIZ(NLEEditor nleEditor, InterfaceC429180GlV targetPathService) {
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ2;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        Intrinsics.checkNotNullParameter(targetPathService, "targetPathService");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLIIIJ()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it3.hasNext()) {
                NLESegment nLESegmentLJJLIIIJILLIZJL = it3.next().LJJLIIIJILLIZJL();
                if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null && (nLEResourceAVLJIJJ2 = NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getAVFile())) != null) {
                    LIZJ(nLEResourceAVLJIJJ2.LJ(), targetPathService, new ALambdaS490S0200000_17(nLEResourceAVLJIJJ2, booleanRef, 112));
                }
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
        while (it4.hasNext()) {
            NLETrack next2 = it4.next();
            if (Intrinsics.areEqual(next2.getExtra("business"), "cutsame")) {
                arrayList2.add(next2);
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrack) it5.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
            Iterator<NLETrackSlot> it6 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
            while (it6.hasNext()) {
                NLESegment nLESegmentLJJLIIIJILLIZJL2 = it6.next().LJJLIIIJILLIZJL();
                if (nLESegmentLJJLIIIJILLIZJL2 != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL2)) != null && (nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentAudioDynamicCast.getAVFile())) != null && nLEResourceAVLJIJJ.LJIIIIZZ() == NLEResType.AUDIO) {
                    LIZJ(nLEResourceAVLJIJJ.LJ(), targetPathService, new ALambdaS490S0200000_17(nLEResourceAVLJIJJ, booleanRef, 113));
                }
            }
        }
        if (booleanRef.element) {
            nleEditor.LIZJ();
            nleEditor.LJFF();
            nleEditor.LJIJ(0L, 0L);
        }
    }

    public static void LIZJ(String str, InterfaceC429180GlV interfaceC429180GlV, Function1 function1) {
        if (str == null) {
            return;
        }
        boolean zLJI = interfaceC429180GlV.LJI(new File(str), DraftResourceType.ROOT);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file info : ");
        sb.append(str);
        sb.append(" in draft ");
        sb.append(zLJI);
        String strRelease = StringBuilderCache.release(sb);
        C0GFS c0gfs = C0GFS.LIZIZ;
        C1G59.LIZLLL(c0gfs, "NLESaveHandler", strRelease);
        if (!zLJI) {
            String name = new File(str).getName();
            Intrinsics.checkNotNull(name);
            File fileLIZJ = interfaceC429180GlV.LIZJ(str, name, DraftResourceType.NLE);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("newFile : ");
            sb2.append(fileLIZJ);
            C1G59.LIZLLL(c0gfs, "NLESaveHandler", StringBuilderCache.release(sb2));
            if (fileLIZJ != null) {
                String absolutePath = fileLIZJ.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                function1.invoke(absolutePath);
            }
        }
    }

    public static void LIZLLL(C426320Ggt params, String oldPath, String path) {
        MultiEditVideoRecordData multiEditVideoRecordData;
        List<MultiEditVideoSegmentRecordData> list;
        C0SKL c0sklLLFF;
        List<DraftVideoSegment> listLIZJ;
        List<DraftVideoSegment> listLLJLLL;
        List<EditVideoSegment> listLLFII;
        EditPreviewInfo editPreviewInfoLLFFF;
        List<EditVideoSegment> videoList;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(oldPath, "oldPath");
        Intrinsics.checkNotNullParameter(path, "path");
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI != null && (editPreviewInfoLLFFF = c750150TNyLJJJJI.LLFFF()) != null && (videoList = editPreviewInfoLLFFF.getVideoList()) != null) {
            for (EditVideoSegment editVideoSegment : videoList) {
                if (Intrinsics.areEqual(editVideoSegment.getVideoPath(), oldPath)) {
                    editVideoSegment.setVideoPath(path);
                }
                if (Intrinsics.areEqual(editVideoSegment.getAudioPath(), oldPath)) {
                    editVideoSegment.setAudioPath(path);
                }
                if (Intrinsics.areEqual(editVideoSegment.getMuxPath(), oldPath)) {
                    editVideoSegment.setMuxPath(path);
                }
            }
        }
        C750150TNy c750150TNyLJJJJI2 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI2 != null && (listLLFII = c750150TNyLJJJJI2.LLFII()) != null) {
            for (EditVideoSegment editVideoSegment2 : listLLFII) {
                if (Intrinsics.areEqual(editVideoSegment2.getVideoPath(), oldPath)) {
                    editVideoSegment2.setVideoPath(path);
                }
                if (Intrinsics.areEqual(editVideoSegment2.getAudioPath(), oldPath)) {
                    editVideoSegment2.setAudioPath(path);
                }
                if (Intrinsics.areEqual(editVideoSegment2.getMuxPath(), oldPath)) {
                    editVideoSegment2.setMuxPath(path);
                }
            }
        }
        C750150TNy c750150TNyLJJJJI3 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI3 != null && (listLLJLLL = c750150TNyLJJJJI3.LLJLLL()) != null) {
            for (DraftVideoSegment draftVideoSegment : listLLJLLL) {
                if (Intrinsics.areEqual(draftVideoSegment.getVideoPath(), oldPath)) {
                    draftVideoSegment.setVideoPath(path);
                }
                if (Intrinsics.areEqual(draftVideoSegment.LIZ(), oldPath)) {
                    draftVideoSegment.LJII(path);
                }
                if (Intrinsics.areEqual(draftVideoSegment.LIZJ(), oldPath)) {
                    draftVideoSegment.LJIIIIZZ(path);
                }
                if (Intrinsics.areEqual(draftVideoSegment.LJI(), oldPath)) {
                    draftVideoSegment.LJIIIZ(path);
                }
            }
        }
        C750150TNy c750150TNyLJJJJI4 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI4 != null && (c0sklLLFF = c750150TNyLJJJJI4.LLFF()) != null && (listLIZJ = c0sklLLFF.LIZJ()) != null) {
            for (DraftVideoSegment draftVideoSegment2 : listLIZJ) {
                if (Intrinsics.areEqual(draftVideoSegment2.getVideoPath(), oldPath)) {
                    draftVideoSegment2.setVideoPath(path);
                }
                if (Intrinsics.areEqual(draftVideoSegment2.LIZ(), oldPath)) {
                    draftVideoSegment2.LJII(path);
                }
                if (Intrinsics.areEqual(draftVideoSegment2.LIZJ(), oldPath)) {
                    draftVideoSegment2.LJIIIIZZ(path);
                }
                if (Intrinsics.areEqual(draftVideoSegment2.LJI(), oldPath)) {
                    draftVideoSegment2.LJIIIZ(path);
                }
            }
        }
        if (Intrinsics.areEqual(awemeDraft.LLIL(), oldPath)) {
            awemeDraft.LLLZZ(path);
        }
        if (Intrinsics.areEqual(awemeDraft.LJLLJ(), oldPath)) {
            awemeDraft.LLLLLZL(path);
        }
        if (Intrinsics.areEqual(awemeDraft.LLILLJJLI(), oldPath)) {
            awemeDraft.LLZILL(path);
        }
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI = awemeDraft.LJJLJLI();
        if (multiEditVideoStatusRecordDataLJJLJLI != null && (multiEditVideoRecordData = multiEditVideoStatusRecordDataLJJLJLI.curMultiEditVideoRecordData) != null && (list = multiEditVideoRecordData.segmentDataList) != null) {
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : list) {
                if (Intrinsics.areEqual(multiEditVideoSegmentRecordData.videoPath, oldPath)) {
                    multiEditVideoSegmentRecordData.videoPath = path;
                }
            }
        }
        List<MediaModel> listLJZL = awemeDraft.LJZL();
        if (listLJZL != null) {
            for (MediaModel mediaModel : listLJZL) {
                if (Intrinsics.areEqual(mediaModel.getFileLocalUriPath(), oldPath)) {
                    mediaModel.setFileLocalUriPath(path);
                }
            }
        }
    }
}
