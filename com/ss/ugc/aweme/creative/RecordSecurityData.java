package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.RecordSecurityData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class RecordSecurityData implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordSecurityData> CREATOR = new Parcelable.Creator<RecordSecurityData>() { // from class: X.0TRA
        @Override // android.os.Parcelable.Creator
        public final RecordSecurityData[] newArray(int i) {
            return new RecordSecurityData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordSecurityData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RecordSecurityData(parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("extract_frames")
    public List<String> extractFrames;

    @SerializedName("extract_type")
    public String extractType;

    @SerializedName("multi_stickers")
    public List<String> multiStickers;

    @SerializedName("sticker_face")
    public String stickerFace;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.extractType);
        dest.writeString(this.stickerFace);
        dest.writeStringList(this.multiStickers);
        dest.writeStringList(this.extractFrames);
    }

    public final List<String> getExtractFrames() {
        return this.extractFrames;
    }

    public final String getExtractType() {
        return this.extractType;
    }

    public final List<String> getMultiStickers() {
        return this.multiStickers;
    }

    public final String getStickerFace() {
        return this.stickerFace;
    }

    public RecordSecurityData() {
        this(null, null, new ArrayList(), new ArrayList());
    }

    public final void setExtractType(String str) {
        this.extractType = str;
    }

    public final void setStickerFace(String str) {
        this.stickerFace = str;
    }

    public final void setExtractFrames(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.extractFrames = list;
    }

    public final void setMultiStickers(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.multiStickers = list;
    }

    public RecordSecurityData(String str, String str2, List<String> multiStickers, List<String> extractFrames) {
        Intrinsics.checkNotNullParameter(multiStickers, "multiStickers");
        Intrinsics.checkNotNullParameter(extractFrames, "extractFrames");
        this.extractType = str;
        this.stickerFace = str2;
        this.multiStickers = multiStickers;
        this.extractFrames = extractFrames;
    }
}
