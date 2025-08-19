package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiAnchorGuideStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAnchorGuideStruct> CREATOR = new C445510HSg(PoiAnchorGuideStruct.class);

    @SerializedName("is_guide")
    public boolean isGuide;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final PoiAnchorGuideStruct copy(boolean z, String str) {
        return new PoiAnchorGuideStruct(z, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAnchorGuideStruct)) {
            return false;
        }
        PoiAnchorGuideStruct poiAnchorGuideStruct = (PoiAnchorGuideStruct) obj;
        return this.isGuide == poiAnchorGuideStruct.isGuide && Intrinsics.areEqual(this.title, poiAnchorGuideStruct.title);
    }

    public int hashCode() {
        int i = (this.isGuide ? 1231 : 1237) * 31;
        String str = this.title;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorGuideStruct(isGuide=");
        sb.append(this.isGuide);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isGuide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.title);
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isGuide() {
        return this.isGuide;
    }

    public PoiAnchorGuideStruct() {
        this(false, "");
    }

    public final void setGuide(boolean z) {
        this.isGuide = z;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public PoiAnchorGuideStruct(Parcel parcel) {
        this(false, "");
        this.isGuide = parcel.readByte() != 0;
        this.title = parcel.readString();
    }

    public PoiAnchorGuideStruct(boolean z, String str) {
        this.isGuide = z;
        this.title = str;
    }
}
