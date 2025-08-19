package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes51.dex */
public final class MenuAction implements Serializable, Parcelable {
    public static final Parcelable.Creator<MenuAction> CREATOR = new C445510HSg(MenuAction.class);

    @SerializedName("jump_type")
    public Integer actionType;

    @SerializedName("jump_schema")
    public String content;

    @SerializedName("ext")
    public Map<String, String> ext;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.actionType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.actionType.intValue());
        }
        parcel.writeString(this.content);
        parcel.writeMap(this.ext);
    }

    public MenuAction() {
    }

    public final Integer getActionType() {
        return this.actionType;
    }

    public final String getContent() {
        return this.content;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final void setActionType(Integer num) {
        this.actionType = num;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public MenuAction(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.actionType = numValueOf;
        this.content = parcel.readString();
        this.ext = parcel.readHashMap(MenuAction.class.getClassLoader());
    }
}
