package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ImportAICutData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ImportAICutData implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImportAICutData> CREATOR = new Parcelable.Creator<ImportAICutData>() { // from class: X.0TGU
        @Override // android.os.Parcelable.Creator
        public final ImportAICutData[] newArray(int i) {
            return new ImportAICutData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImportAICutData createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new ImportAICutData(string, string2, numValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("ai_cut_id")
    public String aiCutId;

    @SerializedName("video_count")
    public Integer videoCount;

    @SerializedName("video_cut_len_list")
    public String videoCutLenList;

    @SerializedName("video_cut_start_time")
    public String videoCutStartTime;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("video_src_len_list")
    public String videoSrcLenList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.videoId);
        dest.writeString(this.aiCutId);
        Integer num = this.videoCount;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.videoSrcLenList);
        dest.writeString(this.videoCutLenList);
        dest.writeString(this.videoCutStartTime);
    }

    public final String getAiCutId() {
        return this.aiCutId;
    }

    public final Integer getVideoCount() {
        return this.videoCount;
    }

    public final String getVideoCutLenList() {
        return this.videoCutLenList;
    }

    public final String getVideoCutStartTime() {
        return this.videoCutStartTime;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoSrcLenList() {
        return this.videoSrcLenList;
    }

    public ImportAICutData() {
        this(null, null, null, null, null, null);
    }

    public final void setAiCutId(String str) {
        this.aiCutId = str;
    }

    public final void setVideoCount(Integer num) {
        this.videoCount = num;
    }

    public final void setVideoCutLenList(String str) {
        this.videoCutLenList = str;
    }

    public final void setVideoCutStartTime(String str) {
        this.videoCutStartTime = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVideoSrcLenList(String str) {
        this.videoSrcLenList = str;
    }

    public ImportAICutData(String str, String str2, Integer num, String str3, String str4, String str5) {
        this.videoId = str;
        this.aiCutId = str2;
        this.videoCount = num;
        this.videoSrcLenList = str3;
        this.videoCutLenList = str4;
        this.videoCutStartTime = str5;
    }
}
