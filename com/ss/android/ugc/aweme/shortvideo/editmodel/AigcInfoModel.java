package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcNetWorkInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcInfoModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcInfoModel> CREATOR = new Parcelable.Creator<AigcInfoModel>() { // from class: X.0GIi
        @Override // android.os.Parcelable.Creator
        public final AigcInfoModel[] newArray(int i) {
            return new AigcInfoModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcInfoModel createFromParcel(Parcel parcel) {
            AigcAsyncTemplateInfo aigcAsyncTemplateInfoCreateFromParcel;
            AigcLivePhotoInfo aigcLivePhotoInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AIGCMobParams aIGCMobParamsCreateFromParcel = AIGCMobParams.CREATOR.createFromParcel(parcel);
            AigcNetWorkInfo aigcNetWorkInfoCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                aigcAsyncTemplateInfoCreateFromParcel = null;
            } else {
                aigcAsyncTemplateInfoCreateFromParcel = AigcAsyncTemplateInfo.CREATOR.createFromParcel(parcel);
            }
            AigcAsyncTemplateInfo aigcAsyncTemplateInfo = aigcAsyncTemplateInfoCreateFromParcel;
            if (parcel.readInt() == 0) {
                aigcLivePhotoInfoCreateFromParcel = null;
            } else {
                aigcLivePhotoInfoCreateFromParcel = AigcLivePhotoInfo.CREATOR.createFromParcel(parcel);
            }
            AigcLivePhotoInfo aigcLivePhotoInfo = aigcLivePhotoInfoCreateFromParcel;
            if (parcel.readInt() != 0) {
                aigcNetWorkInfoCreateFromParcel = AigcNetWorkInfo.CREATOR.createFromParcel(parcel);
            }
            return new AigcInfoModel(aIGCMobParamsCreateFromParcel, aigcAsyncTemplateInfo, aigcLivePhotoInfo, aigcNetWorkInfoCreateFromParcel);
        }
    };

    @SerializedName("aigc_async_template")
    public AigcAsyncTemplateInfo aigcAsyncTemplateInfo;

    @SerializedName("aigc_live_photo")
    public AigcLivePhotoInfo aigcLivePhotoInfo;

    @SerializedName("aigc_mob_params")
    public AIGCMobParams aigcMobParams;

    @SerializedName("aigc_network_info")
    public AigcNetWorkInfo aigcNetWorkInfo;

    public final AigcInfoModel copy(AIGCMobParams aigcMobParams, AigcAsyncTemplateInfo aigcAsyncTemplateInfo, AigcLivePhotoInfo aigcLivePhotoInfo, AigcNetWorkInfo aigcNetWorkInfo) {
        Intrinsics.checkNotNullParameter(aigcMobParams, "aigcMobParams");
        return new AigcInfoModel(aigcMobParams, aigcAsyncTemplateInfo, aigcLivePhotoInfo, aigcNetWorkInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcInfoModel)) {
            return false;
        }
        AigcInfoModel aigcInfoModel = (AigcInfoModel) obj;
        return Intrinsics.areEqual(this.aigcMobParams, aigcInfoModel.aigcMobParams) && Intrinsics.areEqual(this.aigcAsyncTemplateInfo, aigcInfoModel.aigcAsyncTemplateInfo) && Intrinsics.areEqual(this.aigcLivePhotoInfo, aigcInfoModel.aigcLivePhotoInfo) && Intrinsics.areEqual(this.aigcNetWorkInfo, aigcInfoModel.aigcNetWorkInfo);
    }

    public int hashCode() {
        int iHashCode = this.aigcMobParams.hashCode() * 31;
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo = this.aigcAsyncTemplateInfo;
        int iHashCode2 = (iHashCode + (aigcAsyncTemplateInfo == null ? 0 : aigcAsyncTemplateInfo.hashCode())) * 31;
        AigcLivePhotoInfo aigcLivePhotoInfo = this.aigcLivePhotoInfo;
        int iHashCode3 = (iHashCode2 + (aigcLivePhotoInfo == null ? 0 : aigcLivePhotoInfo.hashCode())) * 31;
        AigcNetWorkInfo aigcNetWorkInfo = this.aigcNetWorkInfo;
        return iHashCode3 + (aigcNetWorkInfo != null ? aigcNetWorkInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcInfoModel(aigcMobParams=");
        sb.append(this.aigcMobParams);
        sb.append(", aigcAsyncTemplateInfo=");
        sb.append(this.aigcAsyncTemplateInfo);
        sb.append(", aigcLivePhotoInfo=");
        sb.append(this.aigcLivePhotoInfo);
        sb.append(", aigcNetWorkInfo=");
        sb.append(this.aigcNetWorkInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.aigcMobParams.writeToParcel(dest, i);
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo = this.aigcAsyncTemplateInfo;
        if (aigcAsyncTemplateInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcAsyncTemplateInfo.writeToParcel(dest, i);
        }
        AigcLivePhotoInfo aigcLivePhotoInfo = this.aigcLivePhotoInfo;
        if (aigcLivePhotoInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcLivePhotoInfo.writeToParcel(dest, i);
        }
        AigcNetWorkInfo aigcNetWorkInfo = this.aigcNetWorkInfo;
        if (aigcNetWorkInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcNetWorkInfo.writeToParcel(dest, i);
        }
    }

    public final AigcAsyncTemplateInfo getAigcAsyncTemplateInfo() {
        return this.aigcAsyncTemplateInfo;
    }

    public final AigcLivePhotoInfo getAigcLivePhotoInfo() {
        return this.aigcLivePhotoInfo;
    }

    public final AIGCMobParams getAigcMobParams() {
        return this.aigcMobParams;
    }

    public final AigcNetWorkInfo getAigcNetWorkInfo() {
        return this.aigcNetWorkInfo;
    }

    public AigcInfoModel() {
        this(new AIGCMobParams(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L)), null, null, null);
    }

    public final void setAigcAsyncTemplateInfo(AigcAsyncTemplateInfo aigcAsyncTemplateInfo) {
        this.aigcAsyncTemplateInfo = aigcAsyncTemplateInfo;
    }

    public final void setAigcLivePhotoInfo(AigcLivePhotoInfo aigcLivePhotoInfo) {
        this.aigcLivePhotoInfo = aigcLivePhotoInfo;
    }

    public final void setAigcNetWorkInfo(AigcNetWorkInfo aigcNetWorkInfo) {
        this.aigcNetWorkInfo = aigcNetWorkInfo;
    }

    public final void setAigcMobParams(AIGCMobParams aIGCMobParams) {
        Intrinsics.checkNotNullParameter(aIGCMobParams, "<set-?>");
        this.aigcMobParams = aIGCMobParams;
    }

    public AigcInfoModel(AIGCMobParams aigcMobParams, AigcAsyncTemplateInfo aigcAsyncTemplateInfo, AigcLivePhotoInfo aigcLivePhotoInfo, AigcNetWorkInfo aigcNetWorkInfo) {
        Intrinsics.checkNotNullParameter(aigcMobParams, "aigcMobParams");
        this.aigcMobParams = aigcMobParams;
        this.aigcAsyncTemplateInfo = aigcAsyncTemplateInfo;
        this.aigcLivePhotoInfo = aigcLivePhotoInfo;
        this.aigcNetWorkInfo = aigcNetWorkInfo;
    }
}
