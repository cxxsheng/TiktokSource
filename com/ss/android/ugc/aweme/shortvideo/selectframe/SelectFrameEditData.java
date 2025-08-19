package com.ss.android.ugc.aweme.shortvideo.selectframe;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.selectframe.SelectFrameEditData;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SelectFrameEditData implements Serializable, Parcelable {
    public static final Parcelable.Creator<SelectFrameEditData> CREATOR = new Parcelable.Creator<SelectFrameEditData>() { // from class: X.0TvC
        @Override // android.os.Parcelable.Creator
        public final SelectFrameEditData[] newArray(int i) {
            return new SelectFrameEditData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SelectFrameEditData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SelectFrameEditData((CreationData) parcel.readParcelable(SelectFrameEditData.class.getClassLoader()), parcel.readLong());
        }
    };
    public final CreationData creationData;
    public final long selectedFrameInVideo;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.creationData, i);
        dest.writeLong(this.selectedFrameInVideo);
    }

    public final CreationData getCreationData() {
        return this.creationData;
    }

    public final long getSelectedFrameInVideo() {
        return this.selectedFrameInVideo;
    }

    public final InfiniProjectData getEditorData() {
        return this.creationData.getEditorData();
    }

    public final String getCreationId() {
        return this.creationData.getEditContextModel().getCreationId();
    }

    public final EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.creationData.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    public final PublishModel getPublishModel() {
        PublishModel publishModel = this.creationData.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    public final long getGetVideoDurationMS() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) getEditorData().getPackData())).getSyntheticData().getTotalPlayDuration();
    }

    public final String getNleData() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) getEditorData().getPackData())).getNleString();
    }

    public final int getVideoHeight() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) getEditorData().getPackData())).getSyntheticData().getPreviewDrawHeight();
    }

    public final int getVideoWidth() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) getEditorData().getPackData())).getSyntheticData().getPreviewDrawWidth();
    }

    public final String getVideoPath() {
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String originResourcePath;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getEditorData().getPackData());
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null && (originResourcePath = infiniClipOriginalData.getOriginResourcePath()) != null) {
            return originResourcePath;
        }
        return "";
    }

    public SelectFrameEditData(CreationData creationData, long j) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
        this.selectedFrameInVideo = j;
    }
}
