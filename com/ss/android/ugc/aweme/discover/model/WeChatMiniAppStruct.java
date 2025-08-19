package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class WeChatMiniAppStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<WeChatMiniAppStruct> CREATOR = new C445510HSg(WeChatMiniAppStruct.class);

    @SerializedName("link_text")
    public String linkText;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("username")
    public String username;

    @SerializedName("wc_open_method")
    public Integer wcOpenMethod;

    @SerializedName("wc_skip_type")
    public Integer wcSkipType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.linkText);
        if (this.wcSkipType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.wcSkipType.intValue());
        }
        if (this.wcOpenMethod == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.wcOpenMethod.intValue());
        }
        parcel.writeString(this.username);
        parcel.writeString(this.path);
    }

    public WeChatMiniAppStruct() {
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getUsername() {
        return this.username;
    }

    public final Integer getWcOpenMethod() {
        return this.wcOpenMethod;
    }

    public final Integer getWcSkipType() {
        return this.wcSkipType;
    }

    public final void setLinkText(String str) {
        this.linkText = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setUsername(String str) {
        this.username = str;
    }

    public final void setWcOpenMethod(Integer num) {
        this.wcOpenMethod = num;
    }

    public final void setWcSkipType(Integer num) {
        this.wcSkipType = num;
    }

    public WeChatMiniAppStruct(Parcel parcel) {
        this.linkText = parcel.readString();
        if (parcel.readByte() == 0) {
            this.wcSkipType = null;
        } else {
            this.wcSkipType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.wcOpenMethod = null;
        } else {
            this.wcOpenMethod = Integer.valueOf(parcel.readInt());
        }
        this.username = parcel.readString();
        this.path = parcel.readString();
    }
}
