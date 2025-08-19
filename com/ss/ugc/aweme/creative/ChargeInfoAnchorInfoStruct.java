package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ChargeInfoAnchorInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ChargeInfoAnchorInfoStruct implements Parcelable, Serializable {
    public static final Parcelable.Creator<ChargeInfoAnchorInfoStruct> CREATOR = new Parcelable.Creator<ChargeInfoAnchorInfoStruct>() { // from class: X.0TGQ
        @Override // android.os.Parcelable.Creator
        public final ChargeInfoAnchorInfoStruct[] newArray(int i) {
            return new ChargeInfoAnchorInfoStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChargeInfoAnchorInfoStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ChargeInfoAnchorInfoStruct(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("item_id")
    public String itemId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.itemId);
        dest.writeString(this.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public ChargeInfoAnchorInfoStruct() {
        this("", null);
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemId = str;
    }

    public ChargeInfoAnchorInfoStruct(String itemId, String str) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.itemId = itemId;
        this.content = str;
    }
}
