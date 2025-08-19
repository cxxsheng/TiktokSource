package com.ss.android.ugc.aweme.aigc.model.monitor;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCBusinessMobParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<AIGCBusinessMobParams> CREATOR = new Parcelable.Creator<AIGCBusinessMobParams>() { // from class: X.0GNI
        @Override // android.os.Parcelable.Creator
        public final AIGCBusinessMobParams[] newArray(int i) {
            return new AIGCBusinessMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCBusinessMobParams createFromParcel(Parcel parcel) {
            Integer numValueOf;
            AigcMediaEnum aigcMediaEnumValueOf;
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            String string2 = parcel.readString();
            AigcClickType aigcClickTypeValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                aigcMediaEnumValueOf = null;
            } else {
                aigcMediaEnumValueOf = AigcMediaEnum.valueOf(parcel.readString());
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                aigcClickTypeValueOf = AigcClickType.valueOf(parcel.readString());
            }
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new AIGCBusinessMobParams(string, i, i2, i3, string2, numValueOf, aigcMediaEnumValueOf, z, aigcClickTypeValueOf, i4, z2, i5, z3, parcel.readInt(), parcel.readLong());
        }
    };

    @SerializedName("aigc_media_enum")
    public AigcMediaEnum aigcMediaEnum;

    @SerializedName("client_start_time")
    public long clientStartTime;

    @SerializedName("error_code")
    public String errorCode;

    @SerializedName("exit_method")
    public AigcClickType exitMethod;

    @SerializedName("input_media_enum")
    public Integer inputMediaEnum;

    @SerializedName("is_async")
    public boolean isAsync;

    @SerializedName("is_draft")
    public boolean isDraft;

    @SerializedName("is_multi_lora")
    public boolean isMultiLora;

    @SerializedName("multi_lora_joined_num")
    public int multiLoraJoinedNum;

    @SerializedName("pic_cnt")
    public int picCnt;

    @SerializedName("ref_image_cnt")
    public int refImageCnt;

    @SerializedName("status")
    public int status;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("upload_media_cnt")
    public int uploadMediaCnt;

    @SerializedName("video_cnt")
    public int videoCnt;

    public final AIGCBusinessMobParams copy(String taskId, int i, int i2, int i3, String errorCode, Integer num, AigcMediaEnum aigcMediaEnum, boolean z, AigcClickType aigcClickType, int i4, boolean z2, int i5, boolean z3, int i6, long j) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        return new AIGCBusinessMobParams(taskId, i, i2, i3, errorCode, num, aigcMediaEnum, z, aigcClickType, i4, z2, i5, z3, i6, j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCBusinessMobParams)) {
            return false;
        }
        AIGCBusinessMobParams aIGCBusinessMobParams = (AIGCBusinessMobParams) obj;
        return Intrinsics.areEqual(this.taskId, aIGCBusinessMobParams.taskId) && this.picCnt == aIGCBusinessMobParams.picCnt && this.videoCnt == aIGCBusinessMobParams.videoCnt && this.status == aIGCBusinessMobParams.status && Intrinsics.areEqual(this.errorCode, aIGCBusinessMobParams.errorCode) && Intrinsics.areEqual(this.inputMediaEnum, aIGCBusinessMobParams.inputMediaEnum) && this.aigcMediaEnum == aIGCBusinessMobParams.aigcMediaEnum && this.isAsync == aIGCBusinessMobParams.isAsync && this.exitMethod == aIGCBusinessMobParams.exitMethod && this.uploadMediaCnt == aIGCBusinessMobParams.uploadMediaCnt && this.isDraft == aIGCBusinessMobParams.isDraft && this.refImageCnt == aIGCBusinessMobParams.refImageCnt && this.isMultiLora == aIGCBusinessMobParams.isMultiLora && this.multiLoraJoinedNum == aIGCBusinessMobParams.multiLoraJoinedNum && this.clientStartTime == aIGCBusinessMobParams.clientStartTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.taskId.hashCode() * 31) + this.picCnt) * 31) + this.videoCnt) * 31) + this.status) * 31) + this.errorCode.hashCode()) * 31;
        Integer num = this.inputMediaEnum;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        AigcMediaEnum aigcMediaEnum = this.aigcMediaEnum;
        int iHashCode3 = (((iHashCode2 + (aigcMediaEnum == null ? 0 : aigcMediaEnum.hashCode())) * 31) + (this.isAsync ? 1231 : 1237)) * 31;
        AigcClickType aigcClickType = this.exitMethod;
        int iHashCode4 = (((((((((((iHashCode3 + (aigcClickType != null ? aigcClickType.hashCode() : 0)) * 31) + this.uploadMediaCnt) * 31) + (this.isDraft ? 1231 : 1237)) * 31) + this.refImageCnt) * 31) + (this.isMultiLora ? 1231 : 1237)) * 31) + this.multiLoraJoinedNum) * 31;
        long j = this.clientStartTime;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "AIGCBusinessMobParams(taskId=" + this.taskId + ", picCnt=" + this.picCnt + ", videoCnt=" + this.videoCnt + ", status=" + this.status + ", errorCode=" + this.errorCode + ", inputMediaEnum=" + this.inputMediaEnum + ", aigcMediaEnum=" + this.aigcMediaEnum + ", isAsync=" + this.isAsync + ", exitMethod=" + this.exitMethod + ", uploadMediaCnt=" + this.uploadMediaCnt + ", isDraft=" + this.isDraft + ", refImageCnt=" + this.refImageCnt + ", isMultiLora=" + this.isMultiLora + ", multiLoraJoinedNum=" + this.multiLoraJoinedNum + ", clientStartTime=" + this.clientStartTime + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.taskId);
        dest.writeInt(this.picCnt);
        dest.writeInt(this.videoCnt);
        dest.writeInt(this.status);
        dest.writeString(this.errorCode);
        Integer num = this.inputMediaEnum;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        AigcMediaEnum aigcMediaEnum = this.aigcMediaEnum;
        if (aigcMediaEnum == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aigcMediaEnum.name());
        }
        dest.writeInt(this.isAsync ? 1 : 0);
        AigcClickType aigcClickType = this.exitMethod;
        if (aigcClickType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aigcClickType.name());
        }
        dest.writeInt(this.uploadMediaCnt);
        dest.writeInt(this.isDraft ? 1 : 0);
        dest.writeInt(this.refImageCnt);
        dest.writeInt(this.isMultiLora ? 1 : 0);
        dest.writeInt(this.multiLoraJoinedNum);
        dest.writeLong(this.clientStartTime);
    }

    public final AigcMediaEnum getAigcMediaEnum() {
        return this.aigcMediaEnum;
    }

    public final long getClientStartTime() {
        return this.clientStartTime;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final AigcClickType getExitMethod() {
        return this.exitMethod;
    }

    public final Integer getInputMediaEnum() {
        return this.inputMediaEnum;
    }

    public final int getMultiLoraJoinedNum() {
        return this.multiLoraJoinedNum;
    }

    public final int getPicCnt() {
        return this.picCnt;
    }

    public final int getRefImageCnt() {
        return this.refImageCnt;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final int getUploadMediaCnt() {
        return this.uploadMediaCnt;
    }

    public final int getVideoCnt() {
        return this.videoCnt;
    }

    public final boolean isAsync() {
        return this.isAsync;
    }

    public final boolean isDraft() {
        return this.isDraft;
    }

    public final boolean isMultiLora() {
        return this.isMultiLora;
    }

    public AIGCBusinessMobParams() {
        this("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L);
    }

    public final void setAigcMediaEnum(AigcMediaEnum aigcMediaEnum) {
        this.aigcMediaEnum = aigcMediaEnum;
    }

    public final void setAsync(boolean z) {
        this.isAsync = z;
    }

    public final void setClientStartTime(long j) {
        this.clientStartTime = j;
    }

    public final void setDraft(boolean z) {
        this.isDraft = z;
    }

    public final void setExitMethod(AigcClickType aigcClickType) {
        this.exitMethod = aigcClickType;
    }

    public final void setInputMediaEnum(Integer num) {
        this.inputMediaEnum = num;
    }

    public final void setMultiLora(boolean z) {
        this.isMultiLora = z;
    }

    public final void setMultiLoraJoinedNum(int i) {
        this.multiLoraJoinedNum = i;
    }

    public final void setPicCnt(int i) {
        this.picCnt = i;
    }

    public final void setRefImageCnt(int i) {
        this.refImageCnt = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setUploadMediaCnt(int i) {
        this.uploadMediaCnt = i;
    }

    public final void setVideoCnt(int i) {
        this.videoCnt = i;
    }

    public final void setErrorCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorCode = str;
    }

    public final void setTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public AIGCBusinessMobParams(String taskId, int i, int i2, int i3, String errorCode, Integer num, AigcMediaEnum aigcMediaEnum, boolean z, AigcClickType aigcClickType, int i4, boolean z2, int i5, boolean z3, int i6, long j) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.taskId = taskId;
        this.picCnt = i;
        this.videoCnt = i2;
        this.status = i3;
        this.errorCode = errorCode;
        this.inputMediaEnum = num;
        this.aigcMediaEnum = aigcMediaEnum;
        this.isAsync = z;
        this.exitMethod = aigcClickType;
        this.uploadMediaCnt = i4;
        this.isDraft = z2;
        this.refImageCnt = i5;
        this.isMultiLora = z3;
        this.multiLoraJoinedNum = i6;
        this.clientStartTime = j;
    }
}
