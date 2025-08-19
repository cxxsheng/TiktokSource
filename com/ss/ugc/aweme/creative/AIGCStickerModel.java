package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AIGCStickerModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCStickerModel> CREATOR = new Parcelable.Creator<AIGCStickerModel>() { // from class: X.0K4M
        @Override // android.os.Parcelable.Creator
        public final AIGCStickerModel[] newArray(int i) {
            return new AIGCStickerModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCStickerModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Long lValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new AIGCStickerModel(string, i, string2, string3, string4, numValueOf, string5, string6, lValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("cover_path")
    public String coverPath;

    @SerializedName("created_time")
    public Long createdTime;

    @SerializedName("draft_id")
    public String draftId;

    @SerializedName("effect_name")
    public String effectName;

    @SerializedName("error_code")
    public Integer errorCode;

    @SerializedName("error_msg")
    public String errorMsg;

    @SerializedName("final_generator")
    public String finalGenerator;

    @SerializedName("prop_selected_from")
    public String propSelectedFrom;

    @SerializedName("src_path")
    public String srcPath;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("task_status")
    public int taskStatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.taskId);
        dest.writeInt(this.taskStatus);
        dest.writeString(this.draftId);
        dest.writeString(this.srcPath);
        dest.writeString(this.coverPath);
        Integer num = this.errorCode;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.errorMsg);
        dest.writeString(this.propSelectedFrom);
        Long l = this.createdTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.stickerId);
        dest.writeString(this.finalGenerator);
        dest.writeString(this.effectName);
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final Long getCreatedTime() {
        return this.createdTime;
    }

    public final String getDraftId() {
        return this.draftId;
    }

    public final String getEffectName() {
        return this.effectName;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getFinalGenerator() {
        return this.finalGenerator;
    }

    public final String getPropSelectedFrom() {
        return this.propSelectedFrom;
    }

    public final String getSrcPath() {
        return this.srcPath;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public AIGCStickerModel() {
        this("", 0, "", null, null, null, null, null, null, null, null, null);
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setCreatedTime(Long l) {
        this.createdTime = l;
    }

    public final void setEffectName(String str) {
        this.effectName = str;
    }

    public final void setErrorCode(Integer num) {
        this.errorCode = num;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setFinalGenerator(String str) {
        this.finalGenerator = str;
    }

    public final void setPropSelectedFrom(String str) {
        this.propSelectedFrom = str;
    }

    public final void setSrcPath(String str) {
        this.srcPath = str;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setTaskStatus(int i) {
        this.taskStatus = i;
    }

    public final void setDraftId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.draftId = str;
    }

    public final void setTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public AIGCStickerModel(String taskId, int i, String draftId, String str, String str2, Integer num, String str3, String str4, Long l, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        this.taskId = taskId;
        this.taskStatus = i;
        this.draftId = draftId;
        this.srcPath = str;
        this.coverPath = str2;
        this.errorCode = num;
        this.errorMsg = str3;
        this.propSelectedFrom = str4;
        this.createdTime = l;
        this.stickerId = str5;
        this.finalGenerator = str6;
        this.effectName = str7;
    }
}
