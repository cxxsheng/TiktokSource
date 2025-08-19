package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.ShootModel;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniShootModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniShootModel> CREATOR = new Parcelable.Creator<InfiniShootModel>() { // from class: X.0GTZ
        @Override // android.os.Parcelable.Creator
        public final InfiniShootModel[] newArray(int i) {
            return new InfiniShootModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniShootModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            ArrayList arrayList;
            boolean z4;
            SingleImageCoverBitmapData singleImageCoverBitmapDataCreateFromParcel;
            boolean z5;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ShootModel shootModel = (ShootModel) parcel.readParcelable(InfiniShootModel.class.getClassLoader());
            String string = parcel.readString();
            ExtraMentionUserModel extraMentionUserModel = (ExtraMentionUserModel) parcel.readSerializable();
            CameraShootMode cameraShootMode = (CameraShootMode) parcel.readParcelable(InfiniShootModel.class.getClassLoader());
            String string2 = parcel.readString();
            int i = parcel.readInt();
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = (MultiEditVideoStatusRecordData) parcel.readParcelable(InfiniShootModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            AspectRatioData aspectRatioData = (AspectRatioData) parcel.readParcelable(InfiniShootModel.class.getClassLoader());
            MultiSegmentPropExtra multiSegmentPropExtra = (MultiSegmentPropExtra) parcel.readParcelable(InfiniShootModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            UrlModel urlModel = (UrlModel) parcel.readSerializable();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            float f = parcel.readFloat();
            Ratio ratioValueOf = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i4 = parcel.readInt();
                arrayList = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                }
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() == 0) {
                singleImageCoverBitmapDataCreateFromParcel = null;
            } else {
                singleImageCoverBitmapDataCreateFromParcel = SingleImageCoverBitmapData.CREATOR.createFromParcel(parcel);
            }
            SingleImageCoverBitmapData singleImageCoverBitmapData = singleImageCoverBitmapDataCreateFromParcel;
            int i6 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                ratioValueOf = Ratio.valueOf(parcel.readString());
            }
            return new InfiniShootModel(shootModel, string, extraMentionUserModel, cameraShootMode, string2, i, multiEditVideoStatusRecordData, z, z2, aspectRatioData, multiSegmentPropExtra, z3, urlModel, i2, i3, f, arrayList, z4, singleImageCoverBitmapData, i6, z5, numValueOf, string3, string4, string5, ratioValueOf);
        }
    };
    public Integer HDPhotoISO;
    public AspectRatioData aspectRatioContext;
    public UrlModel audioTrack;
    public CameraShootMode cameraShootMode;
    public ArrayList<Integer> countDownModes;
    public ShootModel draftShootModel;
    public String dynamicRecordActivityId;
    public String dynamicRecordActivityInfo;
    public String dynamicRecordSchemaModeId;
    public SingleImageCoverBitmapData fakePreviewData;
    public int hardEncode;
    public boolean hasRetakeRestartShootPage;
    public boolean isOriginUsedMusic;
    public boolean isPhotoMvMusic;
    public boolean isSimpleShootMode;
    public boolean mDurationMode;
    public ExtraMentionUserModel mentionUserModel;
    public MultiEditVideoStatusRecordData multiEditVideoRecordData;
    public MultiSegmentPropExtra multiSegmentPropClipsInfo;
    public Ratio ratio;
    public int recordVideoSelectedFilterIndex;
    public float recordVideoSelectedFilterIntensity;
    public String shootInfiniPath;
    public int shootMode;
    public String shootPreviousPage;
    public int takeHDPhotoSuccess;

    @Deprecated(message = "use CreationData.ShootModel.draftShootModel.countDownModes")
    public static /* synthetic */ void getCountDownModes$annotations() {
    }

    @Deprecated(message = "研发跑路了，线上没见过")
    public static /* synthetic */ void isSimpleShootMode$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.draftShootModel, i);
        dest.writeString(this.shootPreviousPage);
        dest.writeSerializable(this.mentionUserModel);
        dest.writeParcelable(this.cameraShootMode, i);
        dest.writeString(this.shootInfiniPath);
        dest.writeInt(this.hardEncode);
        dest.writeParcelable(this.multiEditVideoRecordData, i);
        dest.writeInt(this.isSimpleShootMode ? 1 : 0);
        dest.writeInt(this.isPhotoMvMusic ? 1 : 0);
        dest.writeParcelable(this.aspectRatioContext, i);
        dest.writeParcelable(this.multiSegmentPropClipsInfo, i);
        dest.writeInt(this.mDurationMode ? 1 : 0);
        dest.writeSerializable(this.audioTrack);
        dest.writeInt(this.shootMode);
        dest.writeInt(this.recordVideoSelectedFilterIndex);
        dest.writeFloat(this.recordVideoSelectedFilterIntensity);
        ArrayList<Integer> arrayList = this.countDownModes;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator<Integer> it = arrayList.iterator();
            while (it.hasNext()) {
                dest.writeInt(it.next().intValue());
            }
        }
        dest.writeInt(this.isOriginUsedMusic ? 1 : 0);
        SingleImageCoverBitmapData singleImageCoverBitmapData = this.fakePreviewData;
        if (singleImageCoverBitmapData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            singleImageCoverBitmapData.writeToParcel(dest, i);
        }
        dest.writeInt(this.takeHDPhotoSuccess);
        dest.writeInt(this.hasRetakeRestartShootPage ? 1 : 0);
        Integer num = this.HDPhotoISO;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.dynamicRecordActivityInfo);
        dest.writeString(this.dynamicRecordActivityId);
        dest.writeString(this.dynamicRecordSchemaModeId);
        Ratio ratio = this.ratio;
        if (ratio == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(ratio.name());
        }
    }

    public final AspectRatioData getAspectRatioContext() {
        return this.aspectRatioContext;
    }

    public final UrlModel getAudioTrack() {
        return this.audioTrack;
    }

    public final CameraShootMode getCameraShootMode() {
        return this.cameraShootMode;
    }

    public final ArrayList<Integer> getCountDownModes() {
        return this.countDownModes;
    }

    public final ShootModel getDraftShootModel() {
        return this.draftShootModel;
    }

    public final String getDynamicRecordActivityId() {
        return this.dynamicRecordActivityId;
    }

    public final String getDynamicRecordActivityInfo() {
        return this.dynamicRecordActivityInfo;
    }

    public final String getDynamicRecordSchemaModeId() {
        return this.dynamicRecordSchemaModeId;
    }

    public final SingleImageCoverBitmapData getFakePreviewData() {
        return this.fakePreviewData;
    }

    public final Integer getHDPhotoISO() {
        return this.HDPhotoISO;
    }

    public final int getHardEncode() {
        return this.hardEncode;
    }

    public final boolean getHasRetakeRestartShootPage() {
        return this.hasRetakeRestartShootPage;
    }

    public final boolean getMDurationMode() {
        return this.mDurationMode;
    }

    public final ExtraMentionUserModel getMentionUserModel() {
        return this.mentionUserModel;
    }

    public final MultiEditVideoStatusRecordData getMultiEditVideoRecordData() {
        return this.multiEditVideoRecordData;
    }

    public final MultiSegmentPropExtra getMultiSegmentPropClipsInfo() {
        return this.multiSegmentPropClipsInfo;
    }

    public final Ratio getRatio() {
        return this.ratio;
    }

    public final int getRecordVideoSelectedFilterIndex() {
        return this.recordVideoSelectedFilterIndex;
    }

    public final float getRecordVideoSelectedFilterIntensity() {
        return this.recordVideoSelectedFilterIntensity;
    }

    public final String getShootInfiniPath() {
        return this.shootInfiniPath;
    }

    public final int getShootMode() {
        return this.shootMode;
    }

    public final String getShootPreviousPage() {
        return this.shootPreviousPage;
    }

    public final int getTakeHDPhotoSuccess() {
        return this.takeHDPhotoSuccess;
    }

    public final boolean isOriginUsedMusic() {
        return this.isOriginUsedMusic;
    }

    public final boolean isPhotoMvMusic() {
        return this.isPhotoMvMusic;
    }

    public final boolean isSimpleShootMode() {
        return this.isSimpleShootMode;
    }

    public InfiniShootModel() {
        this(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null);
    }

    public final void setAspectRatioContext(AspectRatioData aspectRatioData) {
        this.aspectRatioContext = aspectRatioData;
    }

    public final void setAudioTrack(UrlModel urlModel) {
        this.audioTrack = urlModel;
    }

    public final void setCameraShootMode(CameraShootMode cameraShootMode) {
        this.cameraShootMode = cameraShootMode;
    }

    public final void setCountDownModes(ArrayList<Integer> arrayList) {
        this.countDownModes = arrayList;
    }

    public final void setDynamicRecordActivityId(String str) {
        this.dynamicRecordActivityId = str;
    }

    public final void setDynamicRecordActivityInfo(String str) {
        this.dynamicRecordActivityInfo = str;
    }

    public final void setDynamicRecordSchemaModeId(String str) {
        this.dynamicRecordSchemaModeId = str;
    }

    public final void setFakePreviewData(SingleImageCoverBitmapData singleImageCoverBitmapData) {
        this.fakePreviewData = singleImageCoverBitmapData;
    }

    public final void setHDPhotoISO(Integer num) {
        this.HDPhotoISO = num;
    }

    public final void setHardEncode(int i) {
        this.hardEncode = i;
    }

    public final void setHasRetakeRestartShootPage(boolean z) {
        this.hasRetakeRestartShootPage = z;
    }

    public final void setMDurationMode(boolean z) {
        this.mDurationMode = z;
    }

    public final void setMentionUserModel(ExtraMentionUserModel extraMentionUserModel) {
        this.mentionUserModel = extraMentionUserModel;
    }

    public final void setMultiEditVideoRecordData(MultiEditVideoStatusRecordData multiEditVideoStatusRecordData) {
        this.multiEditVideoRecordData = multiEditVideoStatusRecordData;
    }

    public final void setMultiSegmentPropClipsInfo(MultiSegmentPropExtra multiSegmentPropExtra) {
        this.multiSegmentPropClipsInfo = multiSegmentPropExtra;
    }

    public final void setOriginUsedMusic(boolean z) {
        this.isOriginUsedMusic = z;
    }

    public final void setPhotoMvMusic(boolean z) {
        this.isPhotoMvMusic = z;
    }

    public final void setRatio(Ratio ratio) {
        this.ratio = ratio;
    }

    public final void setRecordVideoSelectedFilterIndex(int i) {
        this.recordVideoSelectedFilterIndex = i;
    }

    public final void setRecordVideoSelectedFilterIntensity(float f) {
        this.recordVideoSelectedFilterIntensity = f;
    }

    public final void setShootInfiniPath(String str) {
        this.shootInfiniPath = str;
    }

    public final void setShootMode(int i) {
        this.shootMode = i;
    }

    public final void setSimpleShootMode(boolean z) {
        this.isSimpleShootMode = z;
    }

    public final void setTakeHDPhotoSuccess(int i) {
        this.takeHDPhotoSuccess = i;
    }

    public final void setDraftShootModel(ShootModel shootModel) {
        Intrinsics.checkNotNullParameter(shootModel, "<set-?>");
        this.draftShootModel = shootModel;
    }

    public final void setShootPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shootPreviousPage = str;
    }

    public InfiniShootModel(ShootModel draftShootModel, String shootPreviousPage, ExtraMentionUserModel extraMentionUserModel, CameraShootMode cameraShootMode, String str, int i, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData, boolean z, boolean z2, AspectRatioData aspectRatioData, MultiSegmentPropExtra multiSegmentPropExtra, boolean z3, UrlModel urlModel, int i2, int i3, float f, ArrayList<Integer> arrayList, boolean z4, SingleImageCoverBitmapData singleImageCoverBitmapData, int i4, boolean z5, Integer num, String str2, String str3, String str4, Ratio ratio) {
        Intrinsics.checkNotNullParameter(draftShootModel, "draftShootModel");
        Intrinsics.checkNotNullParameter(shootPreviousPage, "shootPreviousPage");
        this.draftShootModel = draftShootModel;
        this.shootPreviousPage = shootPreviousPage;
        this.mentionUserModel = extraMentionUserModel;
        this.cameraShootMode = cameraShootMode;
        this.shootInfiniPath = str;
        this.hardEncode = i;
        this.multiEditVideoRecordData = multiEditVideoStatusRecordData;
        this.isSimpleShootMode = z;
        this.isPhotoMvMusic = z2;
        this.aspectRatioContext = aspectRatioData;
        this.multiSegmentPropClipsInfo = multiSegmentPropExtra;
        this.mDurationMode = z3;
        this.audioTrack = urlModel;
        this.shootMode = i2;
        this.recordVideoSelectedFilterIndex = i3;
        this.recordVideoSelectedFilterIntensity = f;
        this.countDownModes = arrayList;
        this.isOriginUsedMusic = z4;
        this.fakePreviewData = singleImageCoverBitmapData;
        this.takeHDPhotoSuccess = i4;
        this.hasRetakeRestartShootPage = z5;
        this.HDPhotoISO = num;
        this.dynamicRecordActivityInfo = str2;
        this.dynamicRecordActivityId = str3;
        this.dynamicRecordSchemaModeId = str4;
        this.ratio = ratio;
    }
}
