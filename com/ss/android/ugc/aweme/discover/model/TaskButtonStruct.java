package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class TaskButtonStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<TaskButtonStruct> CREATOR = new C445510HSg(TaskButtonStruct.class);

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("schema")
    public String schema;

    @SerializedName("text")
    public String text;

    @SerializedName("tip_text")
    public String tipText;

    @SerializedName("visible")
    public boolean visible;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.tipText);
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.visible ? (byte) 1 : (byte) 0);
        parcel.writeString(this.schema);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTipText() {
        return this.tipText;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public TaskButtonStruct() {
        this.text = "";
        this.tipText = "";
        this.enable = true;
        this.visible = true;
        this.schema = "";
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTipText(String str) {
        this.tipText = str;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    public TaskButtonStruct(Parcel parcel) {
        boolean z;
        this.text = "";
        this.tipText = "";
        this.enable = true;
        this.visible = true;
        this.schema = "";
        this.text = parcel.readString();
        this.tipText = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enable = z;
        this.visible = parcel.readByte() != 0;
        this.schema = parcel.readString();
    }
}
