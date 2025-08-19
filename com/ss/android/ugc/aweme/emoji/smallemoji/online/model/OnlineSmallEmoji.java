package com.ss.android.ugc.aweme.emoji.smallemoji.online.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class OnlineSmallEmoji implements Serializable, Parcelable {
    public static final Parcelable.Creator<OnlineSmallEmoji> CREATOR = new C445510HSg(OnlineSmallEmoji.class);

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("display_name_lang")
    public HashMap<String, String> displayNameLang;

    @SerializedName("height")
    public int height;

    @SerializedName("hide")
    public int hide;

    @SerializedName("is_system_emoji")
    public int isSystemEmoji;

    @SerializedName("show_name")
    public String showName;

    @SerializedName("uri")
    public String uri;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeString(this.displayName);
        parcel.writeMap(this.displayNameLang);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.hide);
        parcel.writeString(this.showName);
        parcel.writeInt(this.isSystemEmoji);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final HashMap<String, String> getDisplayNameLang() {
        return this.displayNameLang;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getHide() {
        return this.hide;
    }

    public final String getShowName() {
        return this.showName;
    }

    public final String getUri() {
        return this.uri;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int isSystemEmoji() {
        return this.isSystemEmoji;
    }

    public final boolean isDouyinEmoji() {
        if (this.isSystemEmoji != 1) {
            return true;
        }
        return false;
    }

    public final boolean showInPanel() {
        if (this.hide != 1) {
            return true;
        }
        return false;
    }

    public OnlineSmallEmoji() {
        this.uri = "";
        this.displayName = "";
        this.showName = "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlineSmallEmoji={uri=");
        sb.append(this.uri);
        sb.append(", displayName=");
        sb.append(this.displayName);
        sb.append(", displayNameLang=");
        sb.append(this.displayName);
        sb.append(", hide=");
        sb.append(this.hide);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setDisplayNameLang(HashMap<String, String> map) {
        this.displayNameLang = map;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setHide(int i) {
        this.hide = i;
    }

    public final void setShowName(String str) {
        this.showName = str;
    }

    public final void setSystemEmoji(int i) {
        this.isSystemEmoji = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayName = str;
    }

    public final void setUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uri = str;
    }

    public OnlineSmallEmoji(Parcel parcel) {
        this.uri = "";
        this.displayName = "";
        this.showName = "";
        this.uri = parcel.readString();
        this.displayName = parcel.readString();
        this.displayNameLang = parcel.readHashMap(OnlineSmallEmoji.class.getClassLoader());
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.hide = parcel.readInt();
        this.showName = parcel.readString();
        this.isSystemEmoji = parcel.readInt();
    }
}
