package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes29.dex */
public final class TickleConfig implements Parcelable {
    public static final Parcelable.Creator<TickleConfig> CREATOR = new C445510HSg(TickleConfig.class);
    public static final Companion Companion = new Companion();

    @SerializedName("config_type")
    public String configType;

    @SerializedName("emoji_list")
    public List<String> emojiList;

    @SerializedName("resource_list")
    public List<TickleResource> resourceList;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.configType);
        parcel.writeStringList(this.emojiList);
        parcel.writeTypedList(this.resourceList);
    }

    public TickleConfig() {
    }

    public final String getConfigType() {
        return this.configType;
    }

    public final List<String> getEmojiList() {
        return this.emojiList;
    }

    public final List<TickleResource> getResourceList() {
        return this.resourceList;
    }

    public final void setConfigType(String str) {
        this.configType = str;
    }

    public final void setEmojiList(List<String> list) {
        this.emojiList = list;
    }

    public final void setResourceList(List<TickleResource> list) {
        this.resourceList = list;
    }

    public TickleConfig(Parcel parcel) {
        this.configType = parcel.readString();
        this.emojiList = parcel.createStringArrayList();
        this.resourceList = parcel.createTypedArrayList(TickleResource.CREATOR);
    }
}
