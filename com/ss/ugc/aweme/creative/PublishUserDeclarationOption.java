package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishUserDeclarationOption;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class PublishUserDeclarationOption implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishUserDeclarationOption> CREATOR = new Parcelable.Creator<PublishUserDeclarationOption>() { // from class: X.0zyJ
        @Override // android.os.Parcelable.Creator
        public final PublishUserDeclarationOption[] newArray(int i) {
            return new PublishUserDeclarationOption[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishUserDeclarationOption createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PublishUserDeclarationOption(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("group")
    public String group;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("router_url")
    public String routerUrl;

    @SerializedName("text")
    public String text;

    @SerializedName("value")
    public String value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeString(this.value);
        dest.writeString(this.imageUrl);
        dest.writeString(this.routerUrl);
        dest.writeString(this.group);
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getRouterUrl() {
        return this.routerUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final String getValue() {
        return this.value;
    }

    public PublishUserDeclarationOption() {
        this(null, null, null, null, null);
    }

    public final void setGroup(String str) {
        this.group = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setRouterUrl(String str) {
        this.routerUrl = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public PublishUserDeclarationOption(String str, String str2, String str3, String str4, String str5) {
        this.text = str;
        this.value = str2;
        this.imageUrl = str3;
        this.routerUrl = str4;
        this.group = str5;
    }
}
