package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StickerRanking implements Serializable, Parcelable {
    public static final Parcelable.Creator<StickerRanking> CREATOR = new C445510HSg(StickerRanking.class);

    @SerializedName("ranking_tag")
    public final String categoryId;

    @SerializedName("text")
    public final String text;

    public final StickerRanking copy(String str, String str2) {
        return new StickerRanking(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerRanking)) {
            return false;
        }
        StickerRanking stickerRanking = (StickerRanking) obj;
        return Intrinsics.areEqual(this.text, stickerRanking.text) && Intrinsics.areEqual(this.categoryId, stickerRanking.categoryId);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.categoryId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerRanking(text=");
        sb.append(this.text);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.categoryId);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getText() {
        return this.text;
    }

    public StickerRanking() {
        this(null, null);
    }

    public StickerRanking(Parcel parcel) {
        this(null, null);
        this.text = parcel.readString();
        this.categoryId = parcel.readString();
    }

    public StickerRanking(String str, String str2) {
        this.text = str;
        this.categoryId = str2;
    }
}
