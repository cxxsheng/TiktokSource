package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LongClickInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LongClickInfo> CREATOR = new C445510HSg(LongClickInfo.class);

    @SerializedName("guide_text")
    public final String tipsText;

    public final LongClickInfo copy(String str) {
        return new LongClickInfo(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LongClickInfo) && Intrinsics.areEqual(this.tipsText, ((LongClickInfo) obj).tipsText);
    }

    public int hashCode() {
        String str = this.tipsText;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongClickInfo(tipsText=");
        sb.append(this.tipsText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tipsText);
    }

    public final String getTipsText() {
        return this.tipsText;
    }

    public LongClickInfo() {
        this((String) null);
    }

    public LongClickInfo(Parcel parcel) {
        this((String) null);
        this.tipsText = parcel.readString();
    }

    public LongClickInfo(String str) {
        this.tipsText = str;
    }
}
