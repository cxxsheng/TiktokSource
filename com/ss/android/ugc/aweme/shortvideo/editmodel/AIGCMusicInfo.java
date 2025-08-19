package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMusicInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AIGCMusicInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCMusicInfo> CREATOR = new Parcelable.Creator<AIGCMusicInfo>() { // from class: X.0T5y
        @Override // android.os.Parcelable.Creator
        public final AIGCMusicInfo[] newArray(int i) {
            return new AIGCMusicInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCMusicInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIGCMusicInfo(parcel.readString());
        }
    };

    @SerializedName("sticker_id")
    public String stickerId;

    public final AIGCMusicInfo copy(String str) {
        return new AIGCMusicInfo(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AIGCMusicInfo) && Intrinsics.areEqual(this.stickerId, ((AIGCMusicInfo) obj).stickerId);
    }

    public int hashCode() {
        String str = this.stickerId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCMusicInfo(stickerId=");
        sb.append(this.stickerId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stickerId);
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public AIGCMusicInfo() {
        this(null);
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public AIGCMusicInfo(String str) {
        this.stickerId = str;
    }
}
