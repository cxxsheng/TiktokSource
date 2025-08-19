package com.ss.android.ugc.gamora.editor.cutvideo.controller;

import X.C0S1H;
import X.C0S71;
import X.C1114550f06;
import X.C1ALD;
import X.C1ANI;
import X.C715310Ruw;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.vesdk.ROTATE_DEGREE;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditCutVideoController {
    public final EditCutVideoEditorPresenter LIZ;
    public boolean LIZIZ;
    public VideoPublishEditModel LIZJ;
    public boolean LIZLLL;
    public MultiEditVideoRecordData LJ;
    public ArrayList<TimeSpeedModelExtension> LJFF;
    public ArrayList<TimeSpeedModelExtension> LJI;
    public ArrayList<TimeSpeedModelExtension> LJII;
    public C0S1H LJIIIIZZ;
    public boolean LJIIIZ;
    public final Map<String, String> LJIIJ;
    public final Map<String, String> LJIIJJI;

    public final void LIZLLL() {
        C0S1H c0s1h = this.LJIIIIZZ;
        Intrinsics.checkNotNull(c0s1h);
        C715310Ruw.LIZLLL("EditCutVideoController#deleteTimeEffect", c0s1h, new ALambdaS901S0100000_17(this, 797));
    }

    public final void LIZ() {
        C0S1H c0s1h;
        VideoPublishEditModel videoPublishEditModel = this.LIZJ;
        MultiEditVideoRecordData multiEditVideoRecordData = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel = null;
        }
        EffectPointModel effectPointModel = videoPublishEditModel.mTimeEffect;
        if (effectPointModel != null) {
            C0S1H c0s1h2 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(c0s1h2);
            C715310Ruw.LIZLLL("EditCutVideoController#addTimeEffect", c0s1h2, new ALambdaS490S0200000_17(effectPointModel, this, 402));
            if (this.LIZIZ && (c0s1h = this.LIZ.LIZ) != null) {
                c0s1h.LIZJ();
            }
            EditCutVideoEditorPresenter editCutVideoEditorPresenter = this.LIZ;
            MultiEditVideoRecordData multiEditVideoRecordData2 = this.LJ;
            if (multiEditVideoRecordData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
            } else {
                multiEditVideoRecordData = multiEditVideoRecordData2;
            }
            editCutVideoEditorPresenter.LIZIZ(multiEditVideoRecordData, 0, LIZIZ());
        }
    }

    public final int LIZIZ() {
        MultiEditVideoRecordData multiEditVideoRecordData = this.LJ;
        if (multiEditVideoRecordData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
            multiEditVideoRecordData = null;
        }
        List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoRecordData.segmentDataList;
        Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : segmentDataList) {
            if (((MultiEditVideoSegmentRecordData) obj).enable) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += (int) ((r4.endTime - r4.startTime) / ((MultiEditVideoSegmentRecordData) it.next()).videoSpeed);
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment> LJ() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData r0 = r7.LJ
            if (r0 != 0) goto L9
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L9:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r7.LIZJ
            r6 = 0
            if (r0 != 0) goto L14
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r6
        L14:
            java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo> r1 = r0.importInfoList
            if (r1 == 0) goto L52
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r1.iterator()
        L27:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r3.next()
            com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo r0 = (com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo) r0
            java.lang.String r2 = r0.getReallyImportPath()
            java.lang.String r1 = ""
            if (r2 != 0) goto L3c
            r2 = r1
        L3c:
            java.lang.String r0 = r0.getOriginImportPath()
            if (r0 == 0) goto L43
            r1 = r0
        L43:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r1)
            r4.add(r0)
            goto L27
        L4b:
            java.util.Map r5 = kotlin.collections.MapsKt.toMap(r4)
            if (r5 == 0) goto L52
            goto L56
        L52:
            java.util.Map r5 = kotlin.collections.MapsKt.emptyMap()
        L56:
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData r0 = r7.LJ
            if (r0 != 0) goto L87
            java.lang.String r0 = "curRecordData"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L5f:
            java.util.List r4 = X.C0S71.LJ(r6)
            java.util.Iterator r3 = r4.iterator()
        L67:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r2 = (com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment) r2
            r1 = 0
            java.lang.String r0 = r2.LJI(r1)
            java.lang.Object r0 = r5.get(r0)
            if (r0 != 0) goto L82
            java.lang.String r0 = r2.LJI(r1)
        L82:
            java.lang.String r0 = (java.lang.String) r0
            r2.C = r0
            goto L67
        L87:
            r6 = r0
            goto L5f
        L89:
            java.util.List r4 = (java.util.List) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.cutvideo.controller.EditCutVideoController.LJ():java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ() {
        C0S1H c0s1h;
        List<MultiEditVideoSegmentRecordData> list;
        String str;
        String str2;
        EditCutVideoEditorPresenter editCutVideoEditorPresenter = this.LIZ;
        MultiEditVideoRecordData multiEditVideoRecordData = this.LJ;
        if (multiEditVideoRecordData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
            multiEditVideoRecordData = null;
        }
        Map<String, String> vMap = this.LJIIJ;
        Map<String, String> aMap = this.LJIIJJI;
        boolean z = this.LJIIIZ;
        editCutVideoEditorPresenter.getClass();
        Intrinsics.checkNotNullParameter(vMap, "vMap");
        Intrinsics.checkNotNullParameter(aMap, "aMap");
        if (multiEditVideoRecordData != null && (list = multiEditVideoRecordData.segmentDataList) != null && !list.isEmpty()) {
            List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoRecordData.segmentDataList;
            if (!z) {
                Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
                ArrayList arrayList = new ArrayList();
                for (Object obj : segmentDataList) {
                    if (((MultiEditVideoSegmentRecordData) obj).enable) {
                        arrayList.add(obj);
                    }
                }
                segmentDataList = arrayList;
            }
            int size = segmentDataList.size();
            boolean[] zArr = new boolean[size];
            String[] strArr = new String[size];
            String[] strArr2 = new String[size];
            for (int i = 0; i < size; i++) {
                strArr2[i] = "";
            }
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            float[] fArr = new float[size];
            String[] strArr3 = new String[size];
            String[] strArr4 = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                strArr4[i2] = "";
            }
            int[] iArr3 = new int[size];
            int[] iArr4 = new int[size];
            float[] fArr2 = new float[size];
            ROTATE_DEGREE[] rotate_degreeArr = new ROTATE_DEGREE[size];
            Intrinsics.checkNotNull(segmentDataList);
            int i3 = 0;
            for (Object obj2 : segmentDataList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) obj2;
                zArr[i3] = multiEditVideoSegmentRecordData.enable;
                String str3 = multiEditVideoSegmentRecordData.draftVideoPath;
                if (str3 != null && str3.length() != 0) {
                    str = multiEditVideoSegmentRecordData.draftVideoPath;
                } else {
                    str = multiEditVideoSegmentRecordData.videoPath;
                }
                strArr[i3] = str;
                Object obj3 = ((LinkedHashMap) vMap).get(multiEditVideoSegmentRecordData.videoPath);
                if (obj3 == null) {
                    obj3 = "";
                }
                strArr2[i3] = obj3;
                iArr[i3] = (int) multiEditVideoSegmentRecordData.startTime;
                iArr2[i3] = (int) multiEditVideoSegmentRecordData.endTime;
                fArr[i3] = multiEditVideoSegmentRecordData.videoSpeed;
                String str4 = multiEditVideoSegmentRecordData.draftAudioPath;
                if (str4 != null && str4.length() != 0) {
                    str2 = multiEditVideoSegmentRecordData.draftAudioPath;
                } else {
                    str2 = multiEditVideoSegmentRecordData.audioPath;
                }
                strArr3[i3] = str2;
                Object obj4 = ((LinkedHashMap) aMap).get(multiEditVideoSegmentRecordData.audioPath);
                if (obj4 == null) {
                    obj4 = "";
                }
                strArr4[i3] = obj4;
                float f = multiEditVideoSegmentRecordData.startTime;
                float f2 = multiEditVideoSegmentRecordData.audioSpeed;
                iArr3[i3] = (int) (f * f2);
                iArr4[i3] = (int) (multiEditVideoSegmentRecordData.endTime * f2);
                fArr2[i3] = f2;
                rotate_degreeArr[i3] = C1ANI.LIZJ(multiEditVideoSegmentRecordData.rotate);
                i3 = i4;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i5 = 0; i5 < size; i5++) {
                String str5 = strArr3[i5];
                if (str5 != null && str5.length() != 0) {
                    arrayList2.add(str5);
                }
            }
            String[] strArr5 = strArr4;
            if (arrayList2.isEmpty()) {
                strArr5 = null;
                strArr3 = null;
            }
            if (z) {
                C0S1H c0s1h2 = editCutVideoEditorPresenter.LIZ;
                if (c0s1h2 != null) {
                    c0s1h2.LJZI(zArr, new C1114550f06(strArr, strArr2, iArr, iArr2, fArr, strArr3, strArr5, iArr3, iArr4, fArr2, rotate_degreeArr));
                }
            } else {
                C0S1H c0s1h3 = editCutVideoEditorPresenter.LIZ;
                if (c0s1h3 != null) {
                    c0s1h3.LJJLJLI(new C1114550f06(strArr, strArr2, iArr, iArr2, fArr, strArr3, strArr5, iArr3, iArr4, fArr2, rotate_degreeArr));
                }
            }
        }
        if (this.LJIIIZ) {
            MultiEditVideoRecordData multiEditVideoRecordData2 = this.LJ;
            if (multiEditVideoRecordData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                multiEditVideoRecordData2 = null;
            }
            multiEditVideoRecordData2.segmentDataList.size();
        } else {
            MultiEditVideoRecordData multiEditVideoRecordData3 = this.LJ;
            if (multiEditVideoRecordData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                multiEditVideoRecordData3 = null;
            }
            List<MultiEditVideoSegmentRecordData> segmentDataList2 = multiEditVideoRecordData3.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList2, "segmentDataList");
            ArrayList arrayList3 = new ArrayList();
            for (Object obj5 : segmentDataList2) {
                if (((MultiEditVideoSegmentRecordData) obj5).enable) {
                    arrayList3.add(obj5);
                }
            }
            arrayList3.size();
        }
        if (this.LIZIZ && (c0s1h = this.LIZ.LIZ) != null) {
            c0s1h.LIZJ();
        }
    }

    public EditCutVideoController(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = new EditCutVideoEditorPresenter();
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new LinkedHashMap();
        new ArrayList();
        new ArrayList();
        new ArrayList();
    }

    public final void LJFF(MultiEditVideoRecordData curEditData) {
        EditCutVideoEditorPresenter editCutVideoEditorPresenter = this.LIZ;
        VideoPublishEditModel videoPublishEditModel = this.LIZJ;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel = null;
        }
        boolean zCanvasSupportCut = videoPublishEditModel.canvasSupportCut();
        editCutVideoEditorPresenter.getClass();
        Intrinsics.checkNotNullParameter(curEditData, "curEditData");
        C1ALD c1ald = editCutVideoEditorPresenter.LIZIZ;
        if (c1ald != null) {
            c1ald.LIZ(C0S71.LJ(curEditData), zCanvasSupportCut);
        }
    }
}
