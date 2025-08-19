package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishDeclareItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishDeclareItem implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishDeclareItem> CREATOR = new Parcelable.Creator<PublishDeclareItem>() { // from class: X.0TDD
        @Override // android.os.Parcelable.Creator
        public final PublishDeclareItem[] newArray(int i) {
            return new PublishDeclareItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishDeclareItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PublishDeclareItem(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("choose_icon")
    public String chooseIcon;

    @SerializedName("choose_text")
    public String chooseText;

    @SerializedName("selected_index")
    public int selectedIndex;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.selectedIndex);
        dest.writeString(this.text);
        dest.writeString(this.chooseText);
        dest.writeString(this.chooseIcon);
    }

    public final String getChooseIcon() {
        return this.chooseIcon;
    }

    public final String getChooseText() {
        return this.chooseText;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final String getText() {
        return this.text;
    }

    public PublishDeclareItem() {
        this(0, null, null, null);
    }

    public final void setChooseIcon(String str) {
        this.chooseIcon = str;
    }

    public final void setChooseText(String str) {
        this.chooseText = str;
    }

    public final void setSelectedIndex(int i) {
        this.selectedIndex = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public PublishDeclareItem(int i, String str, String str2, String str3) {
        this.selectedIndex = i;
        this.text = str;
        this.chooseText = str2;
        this.chooseIcon = str3;
    }
}
