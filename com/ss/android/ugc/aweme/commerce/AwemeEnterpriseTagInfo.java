package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AwemeEnterpriseTagInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AwemeEnterpriseTagInfo> CREATOR = new C445510HSg(AwemeEnterpriseTagInfo.class);

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final int type;

    public final AwemeEnterpriseTagInfo copy(String str, int i) {
        return new AwemeEnterpriseTagInfo(str, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeEnterpriseTagInfo)) {
            return false;
        }
        AwemeEnterpriseTagInfo awemeEnterpriseTagInfo = (AwemeEnterpriseTagInfo) obj;
        return Intrinsics.areEqual(this.text, awemeEnterpriseTagInfo.text) && this.type == awemeEnterpriseTagInfo.type;
    }

    public int hashCode() {
        String str = this.text;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeEnterpriseTagInfo(text=");
        sb.append(this.text);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeInt(this.type);
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public AwemeEnterpriseTagInfo() {
        this(null, 0);
    }

    public AwemeEnterpriseTagInfo(Parcel parcel) {
        this(null, 0);
        this.text = parcel.readString();
        this.type = parcel.readInt();
    }

    public AwemeEnterpriseTagInfo(String str, int i) {
        this.text = str;
        this.type = i;
    }
}
