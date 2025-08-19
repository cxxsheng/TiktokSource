package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.MsgPublishPanelInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MsgPublishPanelInfo implements Parcelable {
    public static final Parcelable.Creator<MsgPublishPanelInfo> CREATOR = new Parcelable.Creator<MsgPublishPanelInfo>() { // from class: X.0xdU
        @Override // android.os.Parcelable.Creator
        public final MsgPublishPanelInfo[] newArray(int i) {
            return new MsgPublishPanelInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MsgPublishPanelInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MsgPublishPanelInfo(parcel.readString(), parcel.readString(), (UrlModel) parcel.readSerializable(), parcel.readString());
        }
    };

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String b;

    @SerializedName("head_url")
    public final UrlModel c;

    @SerializedName("button_text")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeSerializable(this.c);
        dest.writeString(this.d);
    }

    public final String LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final UrlModel LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public MsgPublishPanelInfo() {
        this("", "", null, null);
    }

    public MsgPublishPanelInfo(String str, String str2, UrlModel urlModel, String str3) {
        this.a = str;
        this.b = str2;
        this.c = urlModel;
        this.d = str3;
    }
}
