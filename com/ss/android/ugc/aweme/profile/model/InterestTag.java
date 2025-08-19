package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class InterestTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<InterestTag> CREATOR = new C445510HSg(InterestTag.class);

    @SerializedName("is_checked")
    public boolean isChecked;

    @SerializedName("is_user_choice")
    public boolean isUserChoice;

    @SerializedName("tag_id")
    public long tagId;

    @SerializedName("tag_text")
    public String tagText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.tagId);
        parcel.writeString(this.tagText);
        parcel.writeByte(this.isChecked ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isUserChoice ? (byte) 1 : (byte) 0);
    }

    public InterestTag() {
        this.tagText = "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterestTag{tagId=");
        sb.append(this.tagId);
        sb.append(", tagText='");
        sb.append(this.tagText);
        sb.append('\'');
        sb.append(", isChecked=");
        sb.append(this.isChecked);
        sb.append(", isUserChoice=");
        sb.append(this.isUserChoice);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public InterestTag(Parcel parcel) {
        boolean z;
        this.tagText = "";
        this.tagId = parcel.readLong();
        this.tagText = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isChecked = z;
        this.isUserChoice = parcel.readByte() != 0;
    }

    public InterestTag(long j, String str, boolean z, boolean z2) {
        this.tagId = j;
        this.tagText = str;
        this.isChecked = z;
        this.isUserChoice = z2;
    }
}
