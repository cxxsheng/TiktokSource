package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiBubbleInItemDetail implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiBubbleInItemDetail> CREATOR = new C445510HSg(PoiBubbleInItemDetail.class);

    @SerializedName("text")
    public final String text;

    public final PoiBubbleInItemDetail copy(String str) {
        return new PoiBubbleInItemDetail(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiBubbleInItemDetail) && Intrinsics.areEqual(this.text, ((PoiBubbleInItemDetail) obj).text);
    }

    public int hashCode() {
        String str = this.text;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiBubbleInItemDetail(text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
    }

    public final String getText() {
        return this.text;
    }

    public PoiBubbleInItemDetail() {
        this("");
    }

    public PoiBubbleInItemDetail(String str) {
        this.text = str;
    }

    public PoiBubbleInItemDetail(Parcel parcel) {
        this("");
        this.text = parcel.readString();
    }
}
