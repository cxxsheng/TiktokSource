package com.ss.android.ugc.aweme.shortvideo.chapter;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniChapterEditData implements Parcelable, IChapterEditData, Serializable {
    public static final Parcelable.Creator<InfiniChapterEditData> CREATOR = new Parcelable.Creator<InfiniChapterEditData>() { // from class: X.0T8h
        @Override // android.os.Parcelable.Creator
        public final InfiniChapterEditData[] newArray(int i) {
            return new InfiniChapterEditData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniChapterEditData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniChapterEditData((CreationData) parcel.readParcelable(InfiniChapterEditData.class.getClassLoader()));
        }
    };
    public ChapterReeditData chapterReeditData;
    public final CreationData creationData;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.creationData, i);
    }

    public final ChapterReeditData getChapterReeditData() {
        return this.chapterReeditData;
    }

    public final CreationData getCreationData() {
        return this.creationData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getOriginalResolution() {
        return CreationReviewerExtKt.LJJLL(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getResolution() {
        return CreationReviewerExtKt.LJLJLLL(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getCreationId() {
        return this.creationData.getEditContextModel().getCreationId();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.creationData.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public PublishModel getPublishModel() {
        PublishModel publishModel = this.creationData.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public boolean hasLegalChapter() {
        return !getDraftChapter().getChapterDetails().isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public Chapter getDraftChapter() {
        Chapter chapter = this.creationData.getPublishModel().getChapter();
        if (chapter == null) {
            return new Chapter(new ArrayList(), null, null, null, new ArrayList());
        }
        return chapter;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getNleData() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.creationData.getEditorData().getPackData())).getNleString();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public long getVideoDurationMS() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.creationData.getEditorData().getPackData())).getSyntheticData().getTotalPlayDuration();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public boolean isSupportPublishType() {
        if (!CreationReviewerExtKt.LLLJ(this.creationData) && !CreationReviewerExtKt.a(this.creationData)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public int videoHeight() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.creationData.getEditorData().getPackData())).getSyntheticData().getPreviewDrawHeight();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public int videoWidth() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.creationData.getEditorData().getPackData())).getSyntheticData().getPreviewDrawWidth();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getFirstOriginSoundPath() {
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String originSoundPath;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.creationData.getEditorData().getPackData());
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null && (originSoundPath = infiniClipOriginalData.getOriginSoundPath()) != null) {
            return originSoundPath;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getFirstVideoPath() {
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String originResourcePath;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.creationData.getEditorData().getPackData());
        if (infiniPackData == null || (originDataList = infiniPackData.getOriginDataList()) == null || (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) == null || (originResourcePath = infiniClipOriginalData.getOriginResourcePath()) == null) {
            return "";
        }
        return originResourcePath;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public boolean isFromShoot() {
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.creationData.getEditorData().getPackData());
        InfiniResourceFrom from = null;
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
            from = infiniClipOriginalData.getFrom();
        }
        if (from == InfiniResourceFrom.SHOOT) {
            return true;
        }
        return false;
    }

    public final void setChapterReeditData(ChapterReeditData chapterReeditData) {
        this.chapterReeditData = chapterReeditData;
    }

    public InfiniChapterEditData(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public void setDraftChapter(Chapter value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.creationData.getPublishModel().setChapter(value);
    }
}
