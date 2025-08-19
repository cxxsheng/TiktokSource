package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SectionInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SectionInfo> CREATOR = new C445510HSg(SectionInfo.class);

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("section")
    public final String section;

    public final SectionInfo copy(String str, String str2) {
        return new SectionInfo(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SectionInfo)) {
            return false;
        }
        SectionInfo sectionInfo = (SectionInfo) obj;
        return Intrinsics.areEqual(this.section, sectionInfo.section) && Intrinsics.areEqual(this.backgroundColor, sectionInfo.backgroundColor);
    }

    public int hashCode() {
        String str = this.section;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionInfo(section=");
        sb.append(this.section);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.section);
        parcel.writeString(this.backgroundColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getSection() {
        return this.section;
    }

    public SectionInfo() {
        this(null, null);
    }

    public SectionInfo(Parcel parcel) {
        this(null, null);
        this.section = parcel.readString();
        this.backgroundColor = parcel.readString();
    }

    public SectionInfo(String str, String str2) {
        this.section = str;
        this.backgroundColor = str2;
    }
}
