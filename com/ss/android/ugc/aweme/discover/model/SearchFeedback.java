package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchFeedback implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchFeedback> CREATOR = new C445510HSg(SearchFeedback.class);

    @SerializedName("url")
    public String url;

    public final SearchFeedback copy(String str) {
        return new SearchFeedback(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchFeedback) && Intrinsics.areEqual(this.url, ((SearchFeedback) obj).url);
    }

    public int hashCode() {
        String str = this.url;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchFeedback(url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.url);
    }

    public final String getUrl() {
        return this.url;
    }

    public SearchFeedback() {
        this((String) null);
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public SearchFeedback(String str) {
        this.url = str;
    }

    public SearchFeedback(Parcel parcel) {
        this((String) null);
        this.url = parcel.readString();
    }
}
