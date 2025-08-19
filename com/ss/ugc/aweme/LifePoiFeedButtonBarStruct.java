package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class LifePoiFeedButtonBarStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifePoiFeedButtonBarStruct> CREATOR = new C445510HSg(LifePoiFeedButtonBarStruct.class);

    @SerializedName("button")
    public LifePoiFeedButtonStruct button;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeParcelable(this.button, i);
    }

    public final LifePoiFeedButtonStruct getButton() {
        return this.button;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public LifePoiFeedButtonBarStruct() {
        this(null, null, null);
    }

    public final void setButton(LifePoiFeedButtonStruct lifePoiFeedButtonStruct) {
        this.button = lifePoiFeedButtonStruct;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public LifePoiFeedButtonBarStruct(Parcel parcel) {
        this(null, null, null);
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.button = (LifePoiFeedButtonStruct) parcel.readParcelable(LifePoiFeedButtonStruct.class.getClassLoader());
    }

    public LifePoiFeedButtonBarStruct(String str, String str2, LifePoiFeedButtonStruct lifePoiFeedButtonStruct) {
        this.title = str;
        this.content = str2;
        this.button = lifePoiFeedButtonStruct;
    }
}
