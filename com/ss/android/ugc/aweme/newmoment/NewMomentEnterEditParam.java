package com.ss.android.ugc.aweme.newmoment;

import X.InterfaceC692890Qzs;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.NewMomentDraftModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NewMomentEnterEditParam implements Serializable, Parcelable {
    public static final Parcelable.Creator<NewMomentEnterEditParam> CREATOR = new Parcelable.Creator<NewMomentEnterEditParam>() { // from class: X.0RBp
        @Override // android.os.Parcelable.Creator
        public final NewMomentEnterEditParam[] newArray(int i) {
            return new NewMomentEnterEditParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NewMomentEnterEditParam createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            Float fValueOf = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i4 = parcel.readInt();
                arrayList = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList.add(parcel.readParcelable(NewMomentEnterEditParam.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i6 = parcel.readInt();
                arrayList2 = new ArrayList(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayList2.add(parcel.readParcelable(NewMomentEnterEditParam.class.getClassLoader()));
                }
            }
            FilterBean filterBean = (FilterBean) parcel.readParcelable(NewMomentEnterEditParam.class.getClassLoader());
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            float f = parcel.readFloat();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new NewMomentEnterEditParam(i, i2, i3, arrayList, arrayList2, filterBean, string, z, f, string2, string3, string4, z2, string5, fValueOf, (Pair) parcel.readSerializable(), (NewMomentDraftModel) parcel.readParcelable(NewMomentEnterEditParam.class.getClassLoader()));
        }
    };
    public final List<Effect> beautyMetadata;
    public final String cameraDirection;
    public final List<AVChallenge> challenge;
    public final String extraUploadFrames;
    public String extraUploadText;
    public String filePath;
    public final FilterBean filterBean;
    public int height;
    public final boolean isFromUpload;
    public final boolean isMainMode;
    public final float momentRatio;
    public NewMomentDraftModel newMomentDraftModel;
    public InterfaceC692890Qzs recordControlApi;
    public RecordRatioApiComponent recordRatioApi;
    public final int resolution;
    public final String tabName;
    public final Pair<Float, Float> translate;
    public int width;
    public final Float zoomType;

    public final NewMomentEnterEditParam copy(int i, int i2, int i3, List<? extends AVChallenge> list, List<? extends Effect> list2, FilterBean filterBean, String str, boolean z, float f, String str2, String str3, String str4, boolean z2, String str5, Float f2, Pair<Float, Float> pair, NewMomentDraftModel newMomentDraftModel) {
        Intrinsics.checkNotNullParameter(newMomentDraftModel, "newMomentDraftModel");
        return new NewMomentEnterEditParam(i, i2, i3, list, list2, filterBean, str, z, f, str2, str3, str4, z2, str5, f2, pair, newMomentDraftModel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewMomentEnterEditParam)) {
            return false;
        }
        NewMomentEnterEditParam newMomentEnterEditParam = (NewMomentEnterEditParam) obj;
        return this.width == newMomentEnterEditParam.width && this.height == newMomentEnterEditParam.height && this.resolution == newMomentEnterEditParam.resolution && Intrinsics.areEqual(this.challenge, newMomentEnterEditParam.challenge) && Intrinsics.areEqual(this.beautyMetadata, newMomentEnterEditParam.beautyMetadata) && Intrinsics.areEqual(this.filterBean, newMomentEnterEditParam.filterBean) && Intrinsics.areEqual(this.filePath, newMomentEnterEditParam.filePath) && this.isFromUpload == newMomentEnterEditParam.isFromUpload && Float.compare(this.momentRatio, newMomentEnterEditParam.momentRatio) == 0 && Intrinsics.areEqual(this.tabName, newMomentEnterEditParam.tabName) && Intrinsics.areEqual(this.extraUploadFrames, newMomentEnterEditParam.extraUploadFrames) && Intrinsics.areEqual(this.extraUploadText, newMomentEnterEditParam.extraUploadText) && this.isMainMode == newMomentEnterEditParam.isMainMode && Intrinsics.areEqual(this.cameraDirection, newMomentEnterEditParam.cameraDirection) && Intrinsics.areEqual((Object) this.zoomType, (Object) newMomentEnterEditParam.zoomType) && Intrinsics.areEqual(this.translate, newMomentEnterEditParam.translate) && Intrinsics.areEqual(this.newMomentDraftModel, newMomentEnterEditParam.newMomentDraftModel);
    }

    public int hashCode() {
        int i = ((((this.width * 31) + this.height) * 31) + this.resolution) * 31;
        List<AVChallenge> list = this.challenge;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<Effect> list2 = this.beautyMetadata;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        FilterBean filterBean = this.filterBean;
        int iHashCode3 = (iHashCode2 + (filterBean == null ? 0 : filterBean.hashCode())) * 31;
        String str = this.filePath;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + (this.isFromUpload ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.momentRatio)) * 31;
        String str2 = this.tabName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extraUploadFrames;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.extraUploadText;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isMainMode ? 1231 : 1237)) * 31;
        String str5 = this.cameraDirection;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Float f = this.zoomType;
        int iHashCode9 = (iHashCode8 + (f == null ? 0 : f.hashCode())) * 31;
        Pair<Float, Float> pair = this.translate;
        return ((iHashCode9 + (pair != null ? pair.hashCode() : 0)) * 31) + this.newMomentDraftModel.hashCode();
    }

    public String toString() {
        return "NewMomentEnterEditParam(width=" + this.width + ", height=" + this.height + ", resolution=" + this.resolution + ", challenge=" + this.challenge + ", beautyMetadata=" + this.beautyMetadata + ", filterBean=" + this.filterBean + ", filePath=" + this.filePath + ", isFromUpload=" + this.isFromUpload + ", momentRatio=" + this.momentRatio + ", tabName=" + this.tabName + ", extraUploadFrames=" + this.extraUploadFrames + ", extraUploadText=" + this.extraUploadText + ", isMainMode=" + this.isMainMode + ", cameraDirection=" + this.cameraDirection + ", zoomType=" + this.zoomType + ", translate=" + this.translate + ", newMomentDraftModel=" + this.newMomentDraftModel + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeInt(this.resolution);
        List<AVChallenge> list = this.challenge;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AVChallenge> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        List<Effect> list2 = this.beautyMetadata;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Effect> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), i);
            }
        }
        dest.writeParcelable(this.filterBean, i);
        dest.writeString(this.filePath);
        dest.writeInt(this.isFromUpload ? 1 : 0);
        dest.writeFloat(this.momentRatio);
        dest.writeString(this.tabName);
        dest.writeString(this.extraUploadFrames);
        dest.writeString(this.extraUploadText);
        dest.writeInt(this.isMainMode ? 1 : 0);
        dest.writeString(this.cameraDirection);
        Float f = this.zoomType;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeSerializable(this.translate);
        dest.writeParcelable(this.newMomentDraftModel, i);
    }

    public final List<Effect> getBeautyMetadata() {
        return this.beautyMetadata;
    }

    public final String getCameraDirection() {
        return this.cameraDirection;
    }

    public final List<AVChallenge> getChallenge() {
        return this.challenge;
    }

    public final String getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final String getExtraUploadText() {
        return this.extraUploadText;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final FilterBean getFilterBean() {
        return this.filterBean;
    }

    public final int getHeight() {
        return this.height;
    }

    public final float getMomentRatio() {
        return this.momentRatio;
    }

    public final NewMomentDraftModel getNewMomentDraftModel() {
        return this.newMomentDraftModel;
    }

    public final InterfaceC692890Qzs getRecordControlApi() {
        return this.recordControlApi;
    }

    public final RecordRatioApiComponent getRecordRatioApi() {
        return this.recordRatioApi;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final Pair<Float, Float> getTranslate() {
        return this.translate;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Float getZoomType() {
        return this.zoomType;
    }

    public final boolean isFromUpload() {
        return this.isFromUpload;
    }

    public final boolean isMainMode() {
        return this.isMainMode;
    }

    public final void setExtraUploadText(String str) {
        this.extraUploadText = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setRecordControlApi(InterfaceC692890Qzs interfaceC692890Qzs) {
        this.recordControlApi = interfaceC692890Qzs;
    }

    public final void setRecordRatioApi(RecordRatioApiComponent recordRatioApiComponent) {
        this.recordRatioApi = recordRatioApiComponent;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setNewMomentDraftModel(NewMomentDraftModel newMomentDraftModel) {
        Intrinsics.checkNotNullParameter(newMomentDraftModel, "<set-?>");
        this.newMomentDraftModel = newMomentDraftModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewMomentEnterEditParam(int i, int i2, int i3, List<? extends AVChallenge> list, List<? extends Effect> list2, FilterBean filterBean, String str, boolean z, float f, String str2, String str3, String str4, boolean z2, String str5, Float f2, Pair<Float, Float> pair, NewMomentDraftModel newMomentDraftModel) {
        Intrinsics.checkNotNullParameter(newMomentDraftModel, "newMomentDraftModel");
        this.width = i;
        this.height = i2;
        this.resolution = i3;
        this.challenge = list;
        this.beautyMetadata = list2;
        this.filterBean = filterBean;
        this.filePath = str;
        this.isFromUpload = z;
        this.momentRatio = f;
        this.tabName = str2;
        this.extraUploadFrames = str3;
        this.extraUploadText = str4;
        this.isMainMode = z2;
        this.cameraDirection = str5;
        this.zoomType = f2;
        this.translate = pair;
        this.newMomentDraftModel = newMomentDraftModel;
    }
}
