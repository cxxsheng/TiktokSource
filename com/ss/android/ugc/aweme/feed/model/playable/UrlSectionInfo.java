package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UrlSectionInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<UrlSectionInfo> CREATOR = new C445510HSg(UrlSectionInfo.class);

    @SerializedName("section")
    public final String section;

    @SerializedName("steps")
    public final List<Step> steps;

    @SerializedName("url")
    public final String url;

    public final UrlSectionInfo copy(String str, String str2, List<Step> list) {
        return new UrlSectionInfo(str, str2, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlSectionInfo)) {
            return false;
        }
        UrlSectionInfo urlSectionInfo = (UrlSectionInfo) obj;
        return Intrinsics.areEqual(this.section, urlSectionInfo.section) && Intrinsics.areEqual(this.url, urlSectionInfo.url) && Intrinsics.areEqual(this.steps, urlSectionInfo.steps);
    }

    public int hashCode() {
        String str = this.section;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Step> list = this.steps;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlSectionInfo(section=");
        sb.append(this.section);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", steps=");
        sb.append(this.steps);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.section);
        parcel.writeString(this.url);
        parcel.writeTypedList(this.steps);
    }

    public final String getSection() {
        return this.section;
    }

    public final List<Step> getSteps() {
        return this.steps;
    }

    public final String getUrl() {
        return this.url;
    }

    public UrlSectionInfo() {
        this(null, null, null);
    }

    public UrlSectionInfo(Parcel parcel) {
        this(null, null, null);
        this.section = parcel.readString();
        this.url = parcel.readString();
        this.steps = parcel.createTypedArrayList(Step.CREATOR);
    }

    public UrlSectionInfo(String str, String str2, List<Step> list) {
        this.section = str;
        this.url = str2;
        this.steps = list;
    }
}
