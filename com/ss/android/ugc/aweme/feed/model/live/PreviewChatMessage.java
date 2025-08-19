package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class PreviewChatMessage implements Serializable, Parcelable {
    public static final Parcelable.Creator<PreviewChatMessage> CREATOR = new C445510HSg(PreviewChatMessage.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("nick_name_color")
    public String nickNameColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.nickName);
        parcel.writeString(this.nickNameColor);
        parcel.writeString(this.content);
    }

    public PreviewChatMessage() {
    }

    public final String getContent() {
        return this.content;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getNickNameColor() {
        return this.nickNameColor;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setNickNameColor(String str) {
        this.nickNameColor = str;
    }

    public PreviewChatMessage(Parcel parcel) {
        this.nickName = parcel.readString();
        this.nickNameColor = parcel.readString();
        this.content = parcel.readString();
    }
}
