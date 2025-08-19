package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PoiItemAnchorTag implements Serializable, Comparable<PoiItemAnchorTag>, Parcelable {
    public static final Parcelable.Creator<PoiItemAnchorTag> CREATOR = new C445510HSg(PoiItemAnchorTag.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("priority")
    public final int priority;
    public boolean shouldShow;

    @SerializedName("style")
    public final int style;

    @SerializedName("type")
    public final int type;

    public final PoiItemAnchorTag copy(String str, int i, int i2, int i3, boolean z) {
        return new PoiItemAnchorTag(str, i, i2, i3, z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiItemAnchorTag)) {
            return false;
        }
        PoiItemAnchorTag poiItemAnchorTag = (PoiItemAnchorTag) obj;
        return Intrinsics.areEqual(this.content, poiItemAnchorTag.content) && this.type == poiItemAnchorTag.type && this.priority == poiItemAnchorTag.priority && this.style == poiItemAnchorTag.style && this.shouldShow == poiItemAnchorTag.shouldShow;
    }

    public int hashCode() {
        String str = this.content;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31) + this.priority) * 31) + this.style) * 31) + (this.shouldShow ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiItemAnchorTag(content=");
        sb.append(this.content);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", shouldShow=");
        sb.append(this.shouldShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.content);
        parcel.writeInt(this.type);
        parcel.writeInt(this.priority);
        parcel.writeInt(this.style);
        parcel.writeByte(this.shouldShow ? (byte) 1 : (byte) 0);
    }

    public final String getContent() {
        return this.content;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getShouldShow() {
        return this.shouldShow;
    }

    public final int getStyle() {
        return this.style;
    }

    public final int getType() {
        return this.type;
    }

    public PoiItemAnchorTag() {
        this("", 0, 0, 0, true);
    }

    public final void setShouldShow(boolean z) {
        this.shouldShow = z;
    }

    @Override // java.lang.Comparable
    public int compareTo(PoiItemAnchorTag other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.priority > other.priority) {
            return -1;
        }
        return 1;
    }

    public PoiItemAnchorTag(Parcel parcel) {
        boolean z;
        this("", 0, 0, 0, true);
        this.content = parcel.readString();
        this.type = parcel.readInt();
        this.priority = parcel.readInt();
        this.style = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.shouldShow = z;
    }

    public PoiItemAnchorTag(String str, int i, int i2, int i3, boolean z) {
        this.content = str;
        this.type = i;
        this.priority = i2;
        this.style = i3;
        this.shouldShow = z;
    }
}
