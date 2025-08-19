package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import X.C416970GGm;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskDetailEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskStruct;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiPortraitTaskStruct implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiPortraitTaskStruct> CREATOR = new Parcelable.Creator<AiPortraitTaskStruct>() { // from class: X.0GGW
        @Override // android.os.Parcelable.Creator
        public final AiPortraitTaskStruct[] newArray(int i) {
            return new AiPortraitTaskStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiPortraitTaskStruct createFromParcel(Parcel parcel) {
            Integer numValueOf;
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            AiPortraitTaskDetailEnum aiPortraitTaskDetailEnumValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList arrayList4 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            int i = parcel.readInt();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i4 = parcel.readInt();
                arrayList2 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList2.add(parcel.readSerializable());
                }
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i6 = parcel.readInt();
                arrayList3 = new ArrayList(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayList3.add(parcel.readSerializable());
                }
            }
            if (parcel.readInt() == 0) {
                aiPortraitTaskDetailEnumValueOf = null;
            } else {
                aiPortraitTaskDetailEnumValueOf = AiPortraitTaskDetailEnum.valueOf(parcel.readString());
            }
            UrlStruct urlStruct = (UrlStruct) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                int i8 = parcel.readInt();
                arrayList4 = new ArrayList(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    arrayList4.add(parcel.readSerializable());
                }
            }
            return new AiPortraitTaskStruct(string, numValueOf, i, string2, arrayList, arrayList2, arrayList3, aiPortraitTaskDetailEnumValueOf, urlStruct, arrayList4, (UrlStruct) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("cover")
    public final UrlStruct cover;

    @SerializedName("detail")
    public final AiPortraitTaskDetailEnum detail;

    @SerializedName("effect_extra")
    public final String effectExtra;

    @SerializedName("generated_images")
    public final List<UrlStruct> generatedImages;

    @SerializedName("model_id")
    public final String modelId;

    @SerializedName("original_images")
    public final List<UrlStruct> originalImages;

    @SerializedName("sticker_id")
    public final String stickerId;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("task_status")
    public final Integer taskStatus;

    @SerializedName("thumb_generated_images")
    public final List<UrlStruct> thumbGeneratedImages;

    @SerializedName("video_addr")
    public final UrlStruct videoAddr;

    @SerializedName("waiting_minutes")
    public final int waitingMinutes;

    @SerializedName("wait_time_tip")
    public final String waitingTimeTip;

    @SerializedName("water_mark_images")
    public final List<UrlStruct> waterMarkImages;

    public final AiPortraitTaskStruct copy(String str, Integer num, int i, String str2, List<UrlStruct> list, List<UrlStruct> list2, List<UrlStruct> list3, AiPortraitTaskDetailEnum aiPortraitTaskDetailEnum, UrlStruct urlStruct, List<UrlStruct> list4, UrlStruct urlStruct2, String str3, String str4, String str5) {
        return new AiPortraitTaskStruct(str, num, i, str2, list, list2, list3, aiPortraitTaskDetailEnum, urlStruct, list4, urlStruct2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiPortraitTaskStruct)) {
            return false;
        }
        AiPortraitTaskStruct aiPortraitTaskStruct = (AiPortraitTaskStruct) obj;
        return Intrinsics.areEqual(this.taskId, aiPortraitTaskStruct.taskId) && Intrinsics.areEqual(this.taskStatus, aiPortraitTaskStruct.taskStatus) && this.waitingMinutes == aiPortraitTaskStruct.waitingMinutes && Intrinsics.areEqual(this.waitingTimeTip, aiPortraitTaskStruct.waitingTimeTip) && Intrinsics.areEqual(this.originalImages, aiPortraitTaskStruct.originalImages) && Intrinsics.areEqual(this.generatedImages, aiPortraitTaskStruct.generatedImages) && Intrinsics.areEqual(this.waterMarkImages, aiPortraitTaskStruct.waterMarkImages) && this.detail == aiPortraitTaskStruct.detail && Intrinsics.areEqual(this.cover, aiPortraitTaskStruct.cover) && Intrinsics.areEqual(this.thumbGeneratedImages, aiPortraitTaskStruct.thumbGeneratedImages) && Intrinsics.areEqual(this.videoAddr, aiPortraitTaskStruct.videoAddr) && Intrinsics.areEqual(this.stickerId, aiPortraitTaskStruct.stickerId) && Intrinsics.areEqual(this.effectExtra, aiPortraitTaskStruct.effectExtra) && Intrinsics.areEqual(this.modelId, aiPortraitTaskStruct.modelId);
    }

    public final AigcTaskCodeInfo getCodeInfo() {
        return null;
    }

    public final Long getCreateTime() {
        return null;
    }

    public final AigcRetryDetail getRetryDetail() {
        return null;
    }

    public final AigcRetryInfo getRetryInfo() {
        return null;
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.taskStatus;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.waitingMinutes) * 31;
        String str2 = this.waitingTimeTip;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<UrlStruct> list = this.originalImages;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<UrlStruct> list2 = this.generatedImages;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<UrlStruct> list3 = this.waterMarkImages;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        AiPortraitTaskDetailEnum aiPortraitTaskDetailEnum = this.detail;
        int iHashCode7 = (iHashCode6 + (aiPortraitTaskDetailEnum == null ? 0 : aiPortraitTaskDetailEnum.hashCode())) * 31;
        UrlStruct urlStruct = this.cover;
        int iHashCode8 = (iHashCode7 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        List<UrlStruct> list4 = this.thumbGeneratedImages;
        int iHashCode9 = (iHashCode8 + (list4 == null ? 0 : list4.hashCode())) * 31;
        UrlStruct urlStruct2 = this.videoAddr;
        int iHashCode10 = (iHashCode9 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        String str3 = this.stickerId;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.effectExtra;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.modelId;
        return iHashCode12 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "AiPortraitTaskStruct(taskId=" + this.taskId + ", taskStatus=" + this.taskStatus + ", waitingMinutes=" + this.waitingMinutes + ", waitingTimeTip=" + this.waitingTimeTip + ", originalImages=" + this.originalImages + ", generatedImages=" + this.generatedImages + ", waterMarkImages=" + this.waterMarkImages + ", detail=" + this.detail + ", cover=" + this.cover + ", thumbGeneratedImages=" + this.thumbGeneratedImages + ", videoAddr=" + this.videoAddr + ", stickerId=" + this.stickerId + ", effectExtra=" + this.effectExtra + ", modelId=" + this.modelId + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.taskId);
        Integer num = this.taskStatus;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeInt(this.waitingMinutes);
        dest.writeString(this.waitingTimeTip);
        List<UrlStruct> list = this.originalImages;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<UrlStruct> it = list.iterator();
            while (it.hasNext()) {
                dest.writeSerializable(it.next());
            }
        }
        List<UrlStruct> list2 = this.generatedImages;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<UrlStruct> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeSerializable(it2.next());
            }
        }
        List<UrlStruct> list3 = this.waterMarkImages;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<UrlStruct> it3 = list3.iterator();
            while (it3.hasNext()) {
                dest.writeSerializable(it3.next());
            }
        }
        AiPortraitTaskDetailEnum aiPortraitTaskDetailEnum = this.detail;
        if (aiPortraitTaskDetailEnum == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aiPortraitTaskDetailEnum.name());
        }
        dest.writeSerializable(this.cover);
        List<UrlStruct> list4 = this.thumbGeneratedImages;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<UrlStruct> it4 = list4.iterator();
            while (it4.hasNext()) {
                dest.writeSerializable(it4.next());
            }
        }
        dest.writeSerializable(this.videoAddr);
        dest.writeString(this.stickerId);
        dest.writeString(this.effectExtra);
        dest.writeString(this.modelId);
    }

    public final UrlStruct getCoverImpl() {
        return this.cover;
    }

    public final AiPortraitTaskDetailEnum getDetailImpl() {
        return this.detail;
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final String getEffectExtrampl() {
        return this.effectExtra;
    }

    public final List<UrlStruct> getGeneratedImagesImpl() {
        return this.generatedImages;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getModelIdImpl() {
        return this.modelId;
    }

    public final List<UrlStruct> getOriginalImagesImpl() {
        return this.originalImages;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getStickerIdImpl() {
        return this.stickerId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskIdImpl() {
        return this.taskId;
    }

    public final Integer getTaskStatus() {
        return this.taskStatus;
    }

    public final Integer getTaskStatusImpl() {
        return this.taskStatus;
    }

    public final List<UrlStruct> getThumbGeneratedImagesImpl() {
        return this.thumbGeneratedImages;
    }

    public final UrlStruct getVideoAddrImpl() {
        return this.videoAddr;
    }

    public final String getWaitTimeTip() {
        return this.waitingTimeTip;
    }

    public final String getWaitTimeTipImpl() {
        return this.waitingTimeTip;
    }

    public final int getWaitingMinutesImpl() {
        return this.waitingMinutes;
    }

    public final List<UrlStruct> getWaterMarkImagesImpl() {
        return this.waterMarkImages;
    }

    public final Integer getWaitingMinutes() {
        return Integer.valueOf(this.waitingMinutes);
    }

    public final UrlModel getCover() {
        UrlStruct urlStruct = this.cover;
        if (urlStruct != null) {
            return C416970GGm.LIZ(urlStruct);
        }
        return null;
    }

    public final Integer getDetail() {
        AiPortraitTaskDetailEnum aiPortraitTaskDetailEnum = this.detail;
        if (aiPortraitTaskDetailEnum != null) {
            return Integer.valueOf(aiPortraitTaskDetailEnum.getValue());
        }
        return null;
    }

    public final List<UrlModel> getGeneratedImages() {
        List<UrlStruct> list = this.generatedImages;
        if (list != null) {
            return C416970GGm.LIZIZ(list);
        }
        return null;
    }

    public final List<UrlModel> getOriginalImages() {
        List<UrlStruct> list = this.originalImages;
        if (list != null) {
            return C416970GGm.LIZIZ(list);
        }
        return null;
    }

    public final List<UrlModel> getThumbGeneratedImages() {
        List<UrlStruct> list = this.thumbGeneratedImages;
        if (list != null) {
            return C416970GGm.LIZIZ(list);
        }
        return null;
    }

    public final UrlModel getVideoAddr() {
        UrlStruct urlStruct = this.videoAddr;
        if (urlStruct != null) {
            return C416970GGm.LIZ(urlStruct);
        }
        return null;
    }

    public final List<UrlModel> getWaterMarkImages() {
        List<UrlStruct> list = this.waterMarkImages;
        if (list != null) {
            return C416970GGm.LIZIZ(list);
        }
        return null;
    }

    public AiPortraitTaskStruct() {
        this(null, null, -1, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AiPortraitTaskStruct(String str, Integer num, int i, String str2, List<UrlStruct> list, List<UrlStruct> list2, List<UrlStruct> list3, AiPortraitTaskDetailEnum aiPortraitTaskDetailEnum, UrlStruct urlStruct, List<UrlStruct> list4, UrlStruct urlStruct2, String str3, String str4, String str5) {
        this.taskId = str;
        this.taskStatus = num;
        this.waitingMinutes = i;
        this.waitingTimeTip = str2;
        this.originalImages = list;
        this.generatedImages = list2;
        this.waterMarkImages = list3;
        this.detail = aiPortraitTaskDetailEnum;
        this.cover = urlStruct;
        this.thumbGeneratedImages = list4;
        this.videoAddr = urlStruct2;
        this.stickerId = str3;
        this.effectExtra = str4;
        this.modelId = str5;
    }
}
