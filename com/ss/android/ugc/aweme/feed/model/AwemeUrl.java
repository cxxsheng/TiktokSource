package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AwemeUrl implements Serializable, Parcelable {
    public static final Parcelable.Creator<AwemeUrl> CREATOR = new C445510HSg(AwemeUrl.class);

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    public final AwemeUrl copy(List<String> list, String str) {
        return new AwemeUrl(list, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeUrl)) {
            return false;
        }
        AwemeUrl awemeUrl = (AwemeUrl) obj;
        return Intrinsics.areEqual(this.urlList, awemeUrl.urlList) && Intrinsics.areEqual(this.uri, awemeUrl.uri);
    }

    public int hashCode() {
        List<String> list = this.urlList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.uri;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeUrl(urlList=");
        sb.append(this.urlList);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.urlList);
        parcel.writeString(this.uri);
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public AwemeUrl() {
        this(new ArrayList(), null);
    }

    public AwemeUrl(Parcel parcel) {
        this(new ArrayList(), null);
        this.urlList = parcel.createStringArrayList();
        this.uri = parcel.readString();
    }

    public AwemeUrl(List<String> list, String str) {
        this.urlList = list;
        this.uri = str;
    }
}
