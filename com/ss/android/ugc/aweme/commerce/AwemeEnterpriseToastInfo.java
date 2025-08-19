package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AwemeEnterpriseToastInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AwemeEnterpriseToastInfo> CREATOR = new C445510HSg(AwemeEnterpriseToastInfo.class);

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("need_tag_info")
    public final boolean needTagInfo;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final int type;

    public final AwemeEnterpriseToastInfo copy(int i, String str, String str2, boolean z) {
        return new AwemeEnterpriseToastInfo(i, str, str2, z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeEnterpriseToastInfo)) {
            return false;
        }
        AwemeEnterpriseToastInfo awemeEnterpriseToastInfo = (AwemeEnterpriseToastInfo) obj;
        return this.type == awemeEnterpriseToastInfo.type && Intrinsics.areEqual(this.text, awemeEnterpriseToastInfo.text) && Intrinsics.areEqual(this.jumpUrl, awemeEnterpriseToastInfo.jumpUrl) && this.needTagInfo == awemeEnterpriseToastInfo.needTagInfo;
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.text;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.jumpUrl;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.needTagInfo ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeEnterpriseToastInfo(type=");
        sb.append(this.type);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", needTagInfo=");
        sb.append(this.needTagInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.text);
        parcel.writeString(this.jumpUrl);
        parcel.writeByte(this.needTagInfo ? (byte) 1 : (byte) 0);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final boolean getNeedTagInfo() {
        return this.needTagInfo;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public AwemeEnterpriseToastInfo() {
        this(0, null, null, false);
    }

    public AwemeEnterpriseToastInfo(Parcel parcel) {
        boolean z;
        this(0, null, null, false);
        this.type = parcel.readInt();
        this.text = parcel.readString();
        this.jumpUrl = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needTagInfo = z;
    }

    public AwemeEnterpriseToastInfo(int i, String str, String str2, boolean z) {
        this.type = i;
        this.text = str;
        this.jumpUrl = str2;
        this.needTagInfo = z;
    }
}
