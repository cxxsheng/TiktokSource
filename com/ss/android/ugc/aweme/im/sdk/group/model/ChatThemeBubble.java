package com.ss.android.ugc.aweme.im.sdk.group.model;

import X.C445510HSg;
import X.C552360Leh;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatThemeBubble implements Serializable, Parcelable {

    @SerializedName("gradient_color_end")
    public final String gradientColorEnd;

    @SerializedName("gradient_color_start")
    public final String gradientColorStart;

    @SerializedName("identifier")
    public final String id;

    @SerializedName("lb_url")
    public final String lbUrL;

    @SerializedName("lt_url")
    public final String ltUrl;

    @SerializedName("rb_url")
    public final String rbUrl;

    @SerializedName("rt_url")
    public final String rtUrl;
    public static final Parcelable.Creator<ChatThemeBubble> CREATOR = new C445510HSg(ChatThemeBubble.class);
    public static final C552360Leh Companion = new Object() { // from class: X.0Leh
    };
    public static final ChatThemeBubble DEFAULT = new ChatThemeBubble(null, null, null, null, null, null, null);
    public static final String CF_BUBBLE_ID = "CloseFriend";
    public static final String MATE_DEEP_BUBBLE_ID = "BottleGreenFriend";
    public static final String MATE_LIGHT_BUBBLE_ID = "LightGreenFriend";
    public static final String DEFAULT_BNUBBLE_ID = "default";

    public final ChatThemeBubble copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new ChatThemeBubble(str, str2, str3, str4, str5, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatThemeBubble)) {
            return false;
        }
        ChatThemeBubble chatThemeBubble = (ChatThemeBubble) obj;
        return Intrinsics.areEqual(this.id, chatThemeBubble.id) && Intrinsics.areEqual(this.gradientColorStart, chatThemeBubble.gradientColorStart) && Intrinsics.areEqual(this.gradientColorEnd, chatThemeBubble.gradientColorEnd) && Intrinsics.areEqual(this.ltUrl, chatThemeBubble.ltUrl) && Intrinsics.areEqual(this.rtUrl, chatThemeBubble.rtUrl) && Intrinsics.areEqual(this.lbUrL, chatThemeBubble.lbUrL) && Intrinsics.areEqual(this.rbUrl, chatThemeBubble.rbUrl);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.gradientColorStart;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gradientColorEnd;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ltUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rtUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lbUrL;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.rbUrl;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatThemeBubble(id=");
        sb.append(this.id);
        sb.append(", gradientColorStart=");
        sb.append(this.gradientColorStart);
        sb.append(", gradientColorEnd=");
        sb.append(this.gradientColorEnd);
        sb.append(", ltUrl=");
        sb.append(this.ltUrl);
        sb.append(", rtUrl=");
        sb.append(this.rtUrl);
        sb.append(", lbUrL=");
        sb.append(this.lbUrL);
        sb.append(", rbUrl=");
        sb.append(this.rbUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.gradientColorStart);
        parcel.writeString(this.gradientColorEnd);
        parcel.writeString(this.ltUrl);
        parcel.writeString(this.rtUrl);
        parcel.writeString(this.lbUrL);
        parcel.writeString(this.rbUrl);
    }

    public final String getGradientColorEnd() {
        return this.gradientColorEnd;
    }

    public final String getGradientColorStart() {
        return this.gradientColorStart;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLbUrL() {
        return this.lbUrL;
    }

    public final String getLtUrl() {
        return this.ltUrl;
    }

    public final String getRbUrl() {
        return this.rbUrl;
    }

    public final String getRtUrl() {
        return this.rtUrl;
    }

    public ChatThemeBubble() {
        this(null, null, null, null, null, null, null);
    }

    public ChatThemeBubble(Parcel parcel) {
        this(null, null, null, null, null, null, null);
        this.id = parcel.readString();
        this.gradientColorStart = parcel.readString();
        this.gradientColorEnd = parcel.readString();
        this.ltUrl = parcel.readString();
        this.rtUrl = parcel.readString();
        this.lbUrL = parcel.readString();
        this.rbUrl = parcel.readString();
    }

    public ChatThemeBubble(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.id = str;
        this.gradientColorStart = str2;
        this.gradientColorEnd = str3;
        this.ltUrl = str4;
        this.rtUrl = str5;
        this.lbUrL = str6;
        this.rbUrl = str7;
    }
}
