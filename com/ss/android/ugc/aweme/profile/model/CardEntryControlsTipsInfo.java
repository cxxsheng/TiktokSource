package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CardEntryControlsTipsInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<CardEntryControlsTipsInfo> CREATOR = new C445510HSg(CardEntryControlsTipsInfo.class);

    @SerializedName("dark_style")
    public ToolBarStyle darkStyle;

    @SerializedName("tool_bar_id")
    public String id;

    @SerializedName("light_style")
    public ToolBarStyle lightStyle;

    @SerializedName("url")
    public String schema;

    @SerializedName("tool_bar_text")
    public String text;

    @SerializedName("type")
    public int type;

    public final CardEntryControlsTipsInfo copy(String str, String str2, String str3, int i, ToolBarStyle toolBarStyle, ToolBarStyle toolBarStyle2) {
        return new CardEntryControlsTipsInfo(str, str2, str3, i, toolBarStyle, toolBarStyle2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardEntryControlsTipsInfo)) {
            return false;
        }
        CardEntryControlsTipsInfo cardEntryControlsTipsInfo = (CardEntryControlsTipsInfo) obj;
        return Intrinsics.areEqual(this.text, cardEntryControlsTipsInfo.text) && Intrinsics.areEqual(this.schema, cardEntryControlsTipsInfo.schema) && Intrinsics.areEqual(this.id, cardEntryControlsTipsInfo.id) && this.type == cardEntryControlsTipsInfo.type && Intrinsics.areEqual(this.lightStyle, cardEntryControlsTipsInfo.lightStyle) && Intrinsics.areEqual(this.darkStyle, cardEntryControlsTipsInfo.darkStyle);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.type) * 31;
        ToolBarStyle toolBarStyle = this.lightStyle;
        int iHashCode4 = (iHashCode3 + (toolBarStyle == null ? 0 : toolBarStyle.hashCode())) * 31;
        ToolBarStyle toolBarStyle2 = this.darkStyle;
        return iHashCode4 + (toolBarStyle2 != null ? toolBarStyle2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardEntryControlsTipsInfo(text=");
        sb.append(this.text);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", lightStyle=");
        sb.append(this.lightStyle);
        sb.append(", darkStyle=");
        sb.append(this.darkStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        parcel.writeString(this.id);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.lightStyle, i);
        parcel.writeParcelable(this.darkStyle, i);
    }

    public final ToolBarStyle getDarkStyle() {
        return this.darkStyle;
    }

    public final String getId() {
        return this.id;
    }

    public final ToolBarStyle getLightStyle() {
        return this.lightStyle;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public CardEntryControlsTipsInfo() {
        this(null, null, null, 0, null, null);
    }

    public final void setDarkStyle(ToolBarStyle toolBarStyle) {
        this.darkStyle = toolBarStyle;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLightStyle(ToolBarStyle toolBarStyle) {
        this.lightStyle = toolBarStyle;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public CardEntryControlsTipsInfo(Parcel parcel) {
        this(null, null, null, 0, null, null);
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.id = parcel.readString();
        this.type = parcel.readInt();
        this.lightStyle = (ToolBarStyle) parcel.readParcelable(ToolBarStyle.class.getClassLoader());
        this.darkStyle = (ToolBarStyle) parcel.readParcelable(ToolBarStyle.class.getClassLoader());
    }

    public CardEntryControlsTipsInfo(String str, String str2, String str3, int i, ToolBarStyle toolBarStyle, ToolBarStyle toolBarStyle2) {
        this.text = str;
        this.schema = str2;
        this.id = str3;
        this.type = i;
        this.lightStyle = toolBarStyle;
        this.darkStyle = toolBarStyle2;
    }
}
