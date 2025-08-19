package com.ss.android.ugc.aweme.davinci.datastore;

import X.C0SB0;
import X.C676810QZw;
import X.InterfaceC744940T3x;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.ugc.android.editor.core.vm.BaseViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditModelProvider extends BaseViewModel {
    public static final C0SB0 Companion = new C0SB0();
    public final MutableLiveData<Integer> _editModelIndex;
    public final MutableLiveData<InterfaceC744940T3x> _editModelLiveData;

    @Override // com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean containsAddClipsPath() {
        InterfaceC744940T3x editModel = getEditModel();
        if (editModel == null) {
            return false;
        }
        return editModel.xm();
    }

    public final InterfaceC744940T3x getEditModel() {
        return this._editModelLiveData.getValue();
    }

    public final Integer getEditModelIndex() {
        return this._editModelIndex.getValue();
    }

    private final List<MultiEditVideoSegmentRecordData> getSegmentDataList() {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn;
        MultiEditVideoRecordData multiEditVideoRecordData;
        InterfaceC744940T3x editModel = getEditModel();
        if (editModel != null && (multiEditVideoStatusRecordDataJn = editModel.Jn()) != null && (multiEditVideoRecordData = multiEditVideoStatusRecordDataJn.curMultiEditVideoRecordData) != null) {
            return multiEditVideoRecordData.segmentDataList;
        }
        return null;
    }

    public final boolean isMultiUpload() {
        Integer editPageType = getEditPageType();
        if (editPageType != null && editPageType.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final ArrayList<String> getSelectedVideoPaths() {
        List<MultiEditVideoSegmentRecordData> segmentDataList = getSegmentDataList();
        if (segmentDataList == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        if (C676810QZw.LIZ(segmentDataList)) {
            return arrayList;
        }
        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : segmentDataList) {
            if (multiEditVideoSegmentRecordData.enable) {
                arrayList.add(multiEditVideoSegmentRecordData.videoPath);
            }
        }
        return arrayList;
    }

    public final long getTotalDuration() {
        List<MultiEditVideoSegmentRecordData> segmentDataList = getSegmentDataList();
        if (segmentDataList == null) {
            segmentDataList = new ArrayList<>();
        }
        long j = 0;
        if (C676810QZw.LIZ(segmentDataList)) {
            return 0L;
        }
        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : segmentDataList) {
            if (multiEditVideoSegmentRecordData.enable) {
                j += multiEditVideoSegmentRecordData.videoLength / 1000;
            }
        }
        return j;
    }

    public final boolean isMultiRecord() {
        boolean z;
        boolean z2;
        ArrayList<TimeSpeedModelExtension> arrayList;
        InterfaceC744940T3x editModel = getEditModel();
        if (editModel == null) {
            return false;
        }
        EditContextModel editContextModel = editModel.getEditContextModel();
        if (editContextModel != null && editContextModel.getOriginal() == 1) {
            z = true;
        } else {
            z = false;
        }
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn = editModel.Jn();
        if (multiEditVideoStatusRecordDataJn != null && (arrayList = multiEditVideoStatusRecordDataJn.originalSegments) != null && arrayList.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Integer getEditPageType() {
        /*
            r5 = this;
            X.0T3x r0 = r5.getEditModel()
            r4 = 0
            if (r0 == 0) goto L3c
            java.lang.Object r1 = r0.getData()
            if (r1 == 0) goto L3c
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel
            r3 = 3
            r2 = 1
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r1
            boolean r0 = r1.isRetakeVideo()
            if (r0 != 0) goto L59
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 != r2) goto L3d
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = r1.getPreviewInfo()
            if (r0 == 0) goto L3d
            java.util.List r0 = r0.getVideoList()
            if (r0 == 0) goto L3d
            int r0 = r0.size()
            if (r0 != r2) goto L3d
            r3 = 0
        L38:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
        L3c:
            return r4
        L3d:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 != r2) goto L5b
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = r1.getPreviewInfo()
            if (r0 == 0) goto L5b
            java.util.List r0 = r0.getVideoList()
            if (r0 == 0) goto L5b
            int r0 = r0.size()
            if (r0 <= r2) goto L5b
        L59:
            r3 = 1
            goto L38
        L5b:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 != 0) goto L79
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = r1.getPreviewInfo()
            if (r0 == 0) goto L79
            java.util.List r0 = r0.getVideoList()
            if (r0 == 0) goto L79
            int r0 = r0.size()
            if (r0 != r2) goto L79
        L77:
            r3 = 2
            goto L38
        L79:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 != 0) goto L77
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = r1.getPreviewInfo()
            if (r0 == 0) goto L77
            java.util.List r0 = r0.getVideoList()
            if (r0 == 0) goto L77
            int r0 = r0.size()
            if (r0 <= r2) goto L77
            goto L38
        L96:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r1
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZ(r1)
            if (r0 != 0) goto Ld4
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 != r2) goto Lbe
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZLLIL(r1)
            if (r0 == 0) goto Lbe
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.e(r1)
            if (r0 == 0) goto Lbe
            r3 = 0
        Lb9:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            return r4
        Lbe:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 != r2) goto Ld6
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZLLIL(r1)
            if (r0 == 0) goto Ld6
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.e(r1)
            if (r0 != 0) goto Ld6
        Ld4:
            r3 = 1
            goto Lb9
        Ld6:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 != 0) goto Lee
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZLLIL(r1)
            if (r0 == 0) goto Lee
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.e(r1)
            if (r0 == 0) goto Lee
        Lec:
            r3 = 2
            goto Lb9
        Lee:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 != 0) goto Lec
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZLLIL(r1)
            if (r0 == 0) goto Lec
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.e(r1)
            if (r0 != 0) goto Lec
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider.getEditPageType():java.lang.Integer");
    }

    public final void setEditModelIndex(Integer num) {
        this._editModelIndex.setValue(num);
    }

    public final void setEditModel(InterfaceC744940T3x editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this._editModelLiveData.setValue(editModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditModelProvider(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this._editModelLiveData = new MutableLiveData<>();
        this._editModelIndex = new MutableLiveData<>();
    }

    public final boolean updateNLEModel(String newNLEData) {
        Intrinsics.checkNotNullParameter(newNLEData, "newNLEData");
        InterfaceC744940T3x editModel = getEditModel();
        if (editModel == null) {
            return false;
        }
        editModel.setNleData(newNLEData);
        return true;
    }
}
