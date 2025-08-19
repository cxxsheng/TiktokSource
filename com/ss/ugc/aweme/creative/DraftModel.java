package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.DraftModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class DraftModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<DraftModel> CREATOR = new Parcelable.Creator<DraftModel>() { // from class: X.0TQp
        @Override // android.os.Parcelable.Creator
        public final DraftModel[] newArray(int i) {
            return new DraftModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DraftModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Integer numValueOf2;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            double d = parcel.readDouble();
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new DraftModel(string, string2, d, numValueOf, i, numValueOf2, string3, boolValueOf);
        }
    };

    @SerializedName("draft_id")
    public String draftId;

    @SerializedName("draft_id_for_report")
    public Integer draftIdForReport;

    @SerializedName("edit_frequency")
    public Integer editFrequency;

    @SerializedName("is_normal_draft_and_is_check_point_draft")
    public Boolean isNormalDraftAndIsCheckPointDraft;

    @SerializedName("save_time")
    public double saveTime;

    @SerializedName("user_id")
    public String userId;

    @SerializedName("version")
    public int version;

    @SerializedName("video_path")
    public String videoPath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.draftId);
        dest.writeString(this.userId);
        dest.writeDouble(this.saveTime);
        Integer num = this.editFrequency;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeInt(this.version);
        Integer num2 = this.draftIdForReport;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.videoPath);
        Boolean bool = this.isNormalDraftAndIsCheckPointDraft;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final String getDraftId() {
        return this.draftId;
    }

    public final Integer getDraftIdForReport() {
        return this.draftIdForReport;
    }

    public final Integer getEditFrequency() {
        return this.editFrequency;
    }

    public final double getSaveTime() {
        return this.saveTime;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final int getVersion() {
        return this.version;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final Boolean isNormalDraftAndIsCheckPointDraft() {
        return this.isNormalDraftAndIsCheckPointDraft;
    }

    public DraftModel() {
        this(null, null, 0.0d, null, 3, null, null, null);
    }

    public final void setDraftId(String str) {
        this.draftId = str;
    }

    public final void setDraftIdForReport(Integer num) {
        this.draftIdForReport = num;
    }

    public final void setEditFrequency(Integer num) {
        this.editFrequency = num;
    }

    public final void setNormalDraftAndIsCheckPointDraft(Boolean bool) {
        this.isNormalDraftAndIsCheckPointDraft = bool;
    }

    public final void setSaveTime(double d) {
        this.saveTime = d;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public DraftModel(String str, String str2, double d, Integer num, int i, Integer num2, String str3, Boolean bool) {
        this.draftId = str;
        this.userId = str2;
        this.saveTime = d;
        this.editFrequency = num;
        this.version = i;
        this.draftIdForReport = num2;
        this.videoPath = str3;
        this.isNormalDraftAndIsCheckPointDraft = bool;
    }
}
