package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.EditStageVideoSceneParams;
import com.ss.ugc.aweme.creative.PublishStageImageSceneParams;
import com.ss.ugc.aweme.creative.PublishStageVideoSceneParams;
import com.ss.ugc.aweme.creative.SourceStageCanvasSceneParams;
import com.ss.ugc.aweme.creative.SourceStageClassicSceneParams;
import com.ss.ugc.aweme.creative.SourceStageCutsameSceneParams;
import com.ss.ugc.aweme.creative.SourceStageImageSceneParams;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import com.ss.ugc.aweme.creative.SourceStageRecordPreviewParams;
import com.ss.ugc.aweme.creative.SourceStageRecordSceneParams;
import com.ss.ugc.aweme.creative.SourceStageShootLivePhotoParams;
import com.ss.ugc.aweme.creative.SourceStageShootSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class VideoQualityParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityParams> CREATOR = new Parcelable.Creator<VideoQualityParams>() { // from class: X.0Tbs
        @Override // android.os.Parcelable.Creator
        public final VideoQualityParams[] newArray(int i) {
            return new VideoQualityParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            SourceStageRecordSceneParams sourceStageRecordSceneParams = (SourceStageRecordSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            SourceStageShootSceneParams sourceStageShootSceneParams = (SourceStageShootSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            SourceStageImportSceneParams sourceStageImportSceneParams = (SourceStageImportSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            SourceStageCanvasSceneParams sourceStageCanvasSceneParams = (SourceStageCanvasSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            SourceStageImageSceneParams sourceStageImageSceneParams = (SourceStageImageSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            SourceStageClassicSceneParams sourceStageClassicSceneParams = (SourceStageClassicSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            SourceStageCutsameSceneParams sourceStageCutsameSceneParams = (SourceStageCutsameSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            EditStageVideoSceneParams editStageVideoSceneParams = (EditStageVideoSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            PublishStageVideoSceneParams publishStageVideoSceneParams = (PublishStageVideoSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            PublishStageImageSceneParams publishStageImageSceneParams = (PublishStageImageSceneParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            SourceStageRecordPreviewParams sourceStageRecordPreviewParams = (SourceStageRecordPreviewParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(VideoQualityParams.class.getClassLoader()));
            }
            SourceStageShootLivePhotoParams sourceStageShootLivePhotoParams = (SourceStageShootLivePhotoParams) parcel.readParcelable(VideoQualityParams.class.getClassLoader());
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(VideoQualityParams.class.getClassLoader()));
            }
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(parcel.readParcelable(VideoQualityParams.class.getClassLoader()));
            }
            int i7 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList4.add(parcel.readParcelable(VideoQualityParams.class.getClassLoader()));
            }
            int i9 = parcel.readInt();
            ArrayList arrayList5 = new ArrayList(i9);
            for (int i10 = 0; i10 != i9; i10++) {
                arrayList5.add(parcel.readParcelable(VideoQualityParams.class.getClassLoader()));
            }
            int i11 = parcel.readInt();
            ArrayList arrayList6 = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList6.add(parcel.readParcelable(VideoQualityParams.class.getClassLoader()));
            }
            int i13 = parcel.readInt();
            ArrayList arrayList7 = new ArrayList(i13);
            for (int i14 = 0; i14 != i13; i14++) {
                arrayList7.add(parcel.readParcelable(VideoQualityParams.class.getClassLoader()));
            }
            int i15 = parcel.readInt();
            ArrayList arrayList8 = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList8.add(parcel.readParcelable(VideoQualityParams.class.getClassLoader()));
            }
            return new VideoQualityParams(sourceStageRecordSceneParams, sourceStageShootSceneParams, sourceStageImportSceneParams, sourceStageCanvasSceneParams, sourceStageImageSceneParams, sourceStageClassicSceneParams, sourceStageCutsameSceneParams, editStageVideoSceneParams, publishStageVideoSceneParams, publishStageImageSceneParams, sourceStageRecordPreviewParams, arrayList, sourceStageShootLivePhotoParams, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8);
        }
    };

    @SerializedName("camera_preview_params")
    public SourceStageRecordPreviewParams cameraPreviewParams;

    @SerializedName("downgrade_params")
    public List<VideoQualityDowngradeParams> downgradeParams;

    @SerializedName("edit_preview_params_list")
    public List<EditStagePreviewParams> editPreviewParamsList;

    @SerializedName("edit_video_params")
    public EditStageVideoSceneParams editVideoParams;

    @SerializedName("original_import_params_list")
    public List<SourceStageImportSceneParams> originalImportParamsList;

    @SerializedName("publish_image_params")
    public PublishStageImageSceneParams publishImageParams;

    @SerializedName("publish_image_params_list")
    public List<PublishStageImageSceneParams> publishImageParamsList;

    @SerializedName("publish_setting_list")
    public List<PublishStageSettingParams> publishSettingList;

    @SerializedName("publish_video_params")
    public PublishStageVideoSceneParams publishVideoParams;

    @SerializedName("publish_video_params_list")
    public List<PublishStageVideoSceneParams> publishVideoParamsList;

    @SerializedName("source_canvas_params")
    public SourceStageCanvasSceneParams sourceCanvasParams;

    @SerializedName("source_classic_params")
    public SourceStageClassicSceneParams sourceClassicParams;

    @SerializedName("source_cutsame_params")
    public SourceStageCutsameSceneParams sourceCutsameParams;

    @SerializedName("source_image_params")
    public SourceStageImageSceneParams sourceImageParams;

    @SerializedName("source_import_params")
    public SourceStageImportSceneParams sourceImportParams;

    @SerializedName("source_import_params_list")
    public List<SourceStageImportSceneParams> sourceImportParamsList;

    @SerializedName("source_record_params")
    public SourceStageRecordSceneParams sourceRecordParams;

    @SerializedName("source_record_params_list")
    public List<SourceStageRecordSegmentParams> sourceRecordParamsList;

    @SerializedName("source_shoot_live_photo_params")
    public SourceStageShootLivePhotoParams sourceShootLivePhotoParams;

    @SerializedName("source_shoot_params")
    public SourceStageShootSceneParams sourceShootParams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.sourceRecordParams, i);
        dest.writeParcelable(this.sourceShootParams, i);
        dest.writeParcelable(this.sourceImportParams, i);
        dest.writeParcelable(this.sourceCanvasParams, i);
        dest.writeParcelable(this.sourceImageParams, i);
        dest.writeParcelable(this.sourceClassicParams, i);
        dest.writeParcelable(this.sourceCutsameParams, i);
        dest.writeParcelable(this.editVideoParams, i);
        dest.writeParcelable(this.publishVideoParams, i);
        dest.writeParcelable(this.publishImageParams, i);
        dest.writeParcelable(this.cameraPreviewParams, i);
        List<SourceStageRecordSegmentParams> list = this.sourceRecordParamsList;
        dest.writeInt(list.size());
        Iterator<SourceStageRecordSegmentParams> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeParcelable(this.sourceShootLivePhotoParams, i);
        List<SourceStageImportSceneParams> list2 = this.originalImportParamsList;
        dest.writeInt(list2.size());
        Iterator<SourceStageImportSceneParams> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
        List<SourceStageImportSceneParams> list3 = this.sourceImportParamsList;
        dest.writeInt(list3.size());
        Iterator<SourceStageImportSceneParams> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeParcelable(it3.next(), i);
        }
        List<EditStagePreviewParams> list4 = this.editPreviewParamsList;
        dest.writeInt(list4.size());
        Iterator<EditStagePreviewParams> it4 = list4.iterator();
        while (it4.hasNext()) {
            dest.writeParcelable(it4.next(), i);
        }
        List<PublishStageVideoSceneParams> list5 = this.publishVideoParamsList;
        dest.writeInt(list5.size());
        Iterator<PublishStageVideoSceneParams> it5 = list5.iterator();
        while (it5.hasNext()) {
            dest.writeParcelable(it5.next(), i);
        }
        List<PublishStageImageSceneParams> list6 = this.publishImageParamsList;
        dest.writeInt(list6.size());
        Iterator<PublishStageImageSceneParams> it6 = list6.iterator();
        while (it6.hasNext()) {
            dest.writeParcelable(it6.next(), i);
        }
        List<VideoQualityDowngradeParams> list7 = this.downgradeParams;
        dest.writeInt(list7.size());
        Iterator<VideoQualityDowngradeParams> it7 = list7.iterator();
        while (it7.hasNext()) {
            dest.writeParcelable(it7.next(), i);
        }
        List<PublishStageSettingParams> list8 = this.publishSettingList;
        dest.writeInt(list8.size());
        Iterator<PublishStageSettingParams> it8 = list8.iterator();
        while (it8.hasNext()) {
            dest.writeParcelable(it8.next(), i);
        }
    }

    public final SourceStageRecordPreviewParams getCameraPreviewParams() {
        return this.cameraPreviewParams;
    }

    public final List<VideoQualityDowngradeParams> getDowngradeParams() {
        return this.downgradeParams;
    }

    public final List<EditStagePreviewParams> getEditPreviewParamsList() {
        return this.editPreviewParamsList;
    }

    public final EditStageVideoSceneParams getEditVideoParams() {
        return this.editVideoParams;
    }

    public final List<SourceStageImportSceneParams> getOriginalImportParamsList() {
        return this.originalImportParamsList;
    }

    public final PublishStageImageSceneParams getPublishImageParams() {
        return this.publishImageParams;
    }

    public final List<PublishStageImageSceneParams> getPublishImageParamsList() {
        return this.publishImageParamsList;
    }

    public final List<PublishStageSettingParams> getPublishSettingList() {
        return this.publishSettingList;
    }

    public final PublishStageVideoSceneParams getPublishVideoParams() {
        return this.publishVideoParams;
    }

    public final List<PublishStageVideoSceneParams> getPublishVideoParamsList() {
        return this.publishVideoParamsList;
    }

    public final SourceStageCanvasSceneParams getSourceCanvasParams() {
        return this.sourceCanvasParams;
    }

    public final SourceStageClassicSceneParams getSourceClassicParams() {
        return this.sourceClassicParams;
    }

    public final SourceStageCutsameSceneParams getSourceCutsameParams() {
        return this.sourceCutsameParams;
    }

    public final SourceStageImageSceneParams getSourceImageParams() {
        return this.sourceImageParams;
    }

    public final SourceStageImportSceneParams getSourceImportParams() {
        return this.sourceImportParams;
    }

    public final List<SourceStageImportSceneParams> getSourceImportParamsList() {
        return this.sourceImportParamsList;
    }

    public final SourceStageRecordSceneParams getSourceRecordParams() {
        return this.sourceRecordParams;
    }

    public final List<SourceStageRecordSegmentParams> getSourceRecordParamsList() {
        return this.sourceRecordParamsList;
    }

    public final SourceStageShootLivePhotoParams getSourceShootLivePhotoParams() {
        return this.sourceShootLivePhotoParams;
    }

    public final SourceStageShootSceneParams getSourceShootParams() {
        return this.sourceShootParams;
    }

    public VideoQualityParams() {
        this(null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
    }

    public final void setCameraPreviewParams(SourceStageRecordPreviewParams sourceStageRecordPreviewParams) {
        this.cameraPreviewParams = sourceStageRecordPreviewParams;
    }

    public final void setEditVideoParams(EditStageVideoSceneParams editStageVideoSceneParams) {
        this.editVideoParams = editStageVideoSceneParams;
    }

    public final void setPublishImageParams(PublishStageImageSceneParams publishStageImageSceneParams) {
        this.publishImageParams = publishStageImageSceneParams;
    }

    public final void setPublishVideoParams(PublishStageVideoSceneParams publishStageVideoSceneParams) {
        this.publishVideoParams = publishStageVideoSceneParams;
    }

    public final void setSourceCanvasParams(SourceStageCanvasSceneParams sourceStageCanvasSceneParams) {
        this.sourceCanvasParams = sourceStageCanvasSceneParams;
    }

    public final void setSourceClassicParams(SourceStageClassicSceneParams sourceStageClassicSceneParams) {
        this.sourceClassicParams = sourceStageClassicSceneParams;
    }

    public final void setSourceCutsameParams(SourceStageCutsameSceneParams sourceStageCutsameSceneParams) {
        this.sourceCutsameParams = sourceStageCutsameSceneParams;
    }

    public final void setSourceImageParams(SourceStageImageSceneParams sourceStageImageSceneParams) {
        this.sourceImageParams = sourceStageImageSceneParams;
    }

    public final void setSourceImportParams(SourceStageImportSceneParams sourceStageImportSceneParams) {
        this.sourceImportParams = sourceStageImportSceneParams;
    }

    public final void setSourceRecordParams(SourceStageRecordSceneParams sourceStageRecordSceneParams) {
        this.sourceRecordParams = sourceStageRecordSceneParams;
    }

    public final void setSourceShootLivePhotoParams(SourceStageShootLivePhotoParams sourceStageShootLivePhotoParams) {
        this.sourceShootLivePhotoParams = sourceStageShootLivePhotoParams;
    }

    public final void setSourceShootParams(SourceStageShootSceneParams sourceStageShootSceneParams) {
        this.sourceShootParams = sourceStageShootSceneParams;
    }

    public final void setDowngradeParams(List<VideoQualityDowngradeParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.downgradeParams = list;
    }

    public final void setEditPreviewParamsList(List<EditStagePreviewParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.editPreviewParamsList = list;
    }

    public final void setOriginalImportParamsList(List<SourceStageImportSceneParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.originalImportParamsList = list;
    }

    public final void setPublishImageParamsList(List<PublishStageImageSceneParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.publishImageParamsList = list;
    }

    public final void setPublishSettingList(List<PublishStageSettingParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.publishSettingList = list;
    }

    public final void setPublishVideoParamsList(List<PublishStageVideoSceneParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.publishVideoParamsList = list;
    }

    public final void setSourceImportParamsList(List<SourceStageImportSceneParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sourceImportParamsList = list;
    }

    public final void setSourceRecordParamsList(List<SourceStageRecordSegmentParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sourceRecordParamsList = list;
    }

    public VideoQualityParams(SourceStageRecordSceneParams sourceStageRecordSceneParams, SourceStageShootSceneParams sourceStageShootSceneParams, SourceStageImportSceneParams sourceStageImportSceneParams, SourceStageCanvasSceneParams sourceStageCanvasSceneParams, SourceStageImageSceneParams sourceStageImageSceneParams, SourceStageClassicSceneParams sourceStageClassicSceneParams, SourceStageCutsameSceneParams sourceStageCutsameSceneParams, EditStageVideoSceneParams editStageVideoSceneParams, PublishStageVideoSceneParams publishStageVideoSceneParams, PublishStageImageSceneParams publishStageImageSceneParams, SourceStageRecordPreviewParams sourceStageRecordPreviewParams, List<SourceStageRecordSegmentParams> sourceRecordParamsList, SourceStageShootLivePhotoParams sourceStageShootLivePhotoParams, List<SourceStageImportSceneParams> originalImportParamsList, List<SourceStageImportSceneParams> sourceImportParamsList, List<EditStagePreviewParams> editPreviewParamsList, List<PublishStageVideoSceneParams> publishVideoParamsList, List<PublishStageImageSceneParams> publishImageParamsList, List<VideoQualityDowngradeParams> downgradeParams, List<PublishStageSettingParams> publishSettingList) {
        Intrinsics.checkNotNullParameter(sourceRecordParamsList, "sourceRecordParamsList");
        Intrinsics.checkNotNullParameter(originalImportParamsList, "originalImportParamsList");
        Intrinsics.checkNotNullParameter(sourceImportParamsList, "sourceImportParamsList");
        Intrinsics.checkNotNullParameter(editPreviewParamsList, "editPreviewParamsList");
        Intrinsics.checkNotNullParameter(publishVideoParamsList, "publishVideoParamsList");
        Intrinsics.checkNotNullParameter(publishImageParamsList, "publishImageParamsList");
        Intrinsics.checkNotNullParameter(downgradeParams, "downgradeParams");
        Intrinsics.checkNotNullParameter(publishSettingList, "publishSettingList");
        this.sourceRecordParams = sourceStageRecordSceneParams;
        this.sourceShootParams = sourceStageShootSceneParams;
        this.sourceImportParams = sourceStageImportSceneParams;
        this.sourceCanvasParams = sourceStageCanvasSceneParams;
        this.sourceImageParams = sourceStageImageSceneParams;
        this.sourceClassicParams = sourceStageClassicSceneParams;
        this.sourceCutsameParams = sourceStageCutsameSceneParams;
        this.editVideoParams = editStageVideoSceneParams;
        this.publishVideoParams = publishStageVideoSceneParams;
        this.publishImageParams = publishStageImageSceneParams;
        this.cameraPreviewParams = sourceStageRecordPreviewParams;
        this.sourceRecordParamsList = sourceRecordParamsList;
        this.sourceShootLivePhotoParams = sourceStageShootLivePhotoParams;
        this.originalImportParamsList = originalImportParamsList;
        this.sourceImportParamsList = sourceImportParamsList;
        this.editPreviewParamsList = editPreviewParamsList;
        this.publishVideoParamsList = publishVideoParamsList;
        this.publishImageParamsList = publishImageParamsList;
        this.downgradeParams = downgradeParams;
        this.publishSettingList = publishSettingList;
    }
}
