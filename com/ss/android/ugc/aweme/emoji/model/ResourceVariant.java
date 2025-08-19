package com.ss.android.ugc.aweme.emoji.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes29.dex */
public final class ResourceVariant implements Serializable, Parcelable {
    public static final Parcelable.Creator<ResourceVariant> CREATOR = new C445510HSg(ResourceVariant.class);

    @SerializedName("animate_type")
    public String animateType;

    @SerializedName("animate_url")
    public String animateUrl;

    @SerializedName("display_name")
    public String displayName;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("static_type")
    public String staticType;

    @SerializedName("static_url")
    public String staticUrl;

    @SerializedName("sticker_quick_reply")
    public ArrayList<StickerQuickReply> stickerQuickReply;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.displayName);
        parcel.writeString(this.staticUrl);
        parcel.writeString(this.staticType);
        parcel.writeString(this.animateUrl);
        parcel.writeString(this.animateType);
        parcel.writeMap(this.extra);
        parcel.writeList(this.stickerQuickReply);
    }

    public ResourceVariant() {
    }

    public final String getAnimateType() {
        return this.animateType;
    }

    public final String getAnimateUrl() {
        return this.animateUrl;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getStaticType() {
        return this.staticType;
    }

    public final String getStaticUrl() {
        return this.staticUrl;
    }

    public final ArrayList<StickerQuickReply> getStickerQuickReply() {
        return this.stickerQuickReply;
    }

    public final void setAnimateType(String str) {
        this.animateType = str;
    }

    public final void setAnimateUrl(String str) {
        this.animateUrl = str;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setStaticType(String str) {
        this.staticType = str;
    }

    public final void setStaticUrl(String str) {
        this.staticUrl = str;
    }

    public final void setStickerQuickReply(ArrayList<StickerQuickReply> arrayList) {
        this.stickerQuickReply = arrayList;
    }

    public ResourceVariant(Parcel parcel) {
        this.displayName = parcel.readString();
        this.staticUrl = parcel.readString();
        this.staticType = parcel.readString();
        this.animateUrl = parcel.readString();
        this.animateType = parcel.readString();
        this.extra = parcel.readHashMap(ResourceVariant.class.getClassLoader());
        this.stickerQuickReply = parcel.readArrayList(ResourceVariant.class.getClassLoader());
    }
}
