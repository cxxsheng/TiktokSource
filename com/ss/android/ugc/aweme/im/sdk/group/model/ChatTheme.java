package com.ss.android.ugc.aweme.im.sdk.group.model;

import X.C445510HSg;
import X.C548860LXt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatTheme implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChatTheme> CREATOR = new C445510HSg(ChatTheme.class);
    public static final C548860LXt Companion = new Object() { // from class: X.0LXt
    };
    public static final ChatTheme DEFAULT_THEME;
    public static final ChatTheme NO_THEME;

    @SerializedName("bubble")
    public final ChatThemeBubble chatThemeBubble;

    @SerializedName("background")
    public ChatThemeBg customBg;

    @SerializedName("dark_theme_item_url")
    public final String darkThemeItemUrl;

    @SerializedName("degrade_theme")
    public ChatTheme degradeTheme;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("key")
    public final String key;

    @SerializedName("locked")
    public final Boolean locked;

    @SerializedName("locked_title")
    public final String lockedTitle;

    @SerializedName("origin_background")
    public final ChatThemeBg oriBg;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName("theme_item_url")
    public final String themeItemUrl;

    @SerializedName("theme_version")
    public final Integer themeVersion;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final String type;

    public final ChatTheme copy(String str, String str2, ChatThemeBg chatThemeBg, ChatThemeBg chatThemeBg2, ChatThemeBubble chatThemeBubble, Long l, Long l2, Integer num, String str3, Boolean bool, String str4, String str5, String str6, ChatTheme chatTheme) {
        return new ChatTheme(str, str2, chatThemeBg, chatThemeBg2, chatThemeBubble, l, l2, num, str3, bool, str4, str5, str6, chatTheme);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatTheme)) {
            return false;
        }
        ChatTheme chatTheme = (ChatTheme) obj;
        return Intrinsics.areEqual(this.key, chatTheme.key) && Intrinsics.areEqual(this.type, chatTheme.type) && Intrinsics.areEqual(this.customBg, chatTheme.customBg) && Intrinsics.areEqual(this.oriBg, chatTheme.oriBg) && Intrinsics.areEqual(this.chatThemeBubble, chatTheme.chatThemeBubble) && Intrinsics.areEqual(this.startTime, chatTheme.startTime) && Intrinsics.areEqual(this.endTime, chatTheme.endTime) && Intrinsics.areEqual(this.themeVersion, chatTheme.themeVersion) && Intrinsics.areEqual(this.title, chatTheme.title) && Intrinsics.areEqual(this.locked, chatTheme.locked) && Intrinsics.areEqual(this.lockedTitle, chatTheme.lockedTitle) && Intrinsics.areEqual(this.themeItemUrl, chatTheme.themeItemUrl) && Intrinsics.areEqual(this.darkThemeItemUrl, chatTheme.darkThemeItemUrl) && Intrinsics.areEqual(this.degradeTheme, chatTheme.degradeTheme);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ChatThemeBg chatThemeBg = this.customBg;
        int iHashCode3 = (iHashCode2 + (chatThemeBg == null ? 0 : chatThemeBg.hashCode())) * 31;
        ChatThemeBg chatThemeBg2 = this.oriBg;
        int iHashCode4 = (iHashCode3 + (chatThemeBg2 == null ? 0 : chatThemeBg2.hashCode())) * 31;
        ChatThemeBubble chatThemeBubble = this.chatThemeBubble;
        int iHashCode5 = (iHashCode4 + (chatThemeBubble == null ? 0 : chatThemeBubble.hashCode())) * 31;
        Long l = this.startTime;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endTime;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.themeVersion;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.locked;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.lockedTitle;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.themeItemUrl;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.darkThemeItemUrl;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ChatTheme chatTheme = this.degradeTheme;
        return iHashCode13 + (chatTheme != null ? chatTheme.hashCode() : 0);
    }

    public String toString() {
        return "ChatTheme(key=" + this.key + ", type=" + this.type + ", customBg=" + this.customBg + ", oriBg=" + this.oriBg + ", chatThemeBubble=" + this.chatThemeBubble + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", themeVersion=" + this.themeVersion + ", title=" + this.title + ", locked=" + this.locked + ", lockedTitle=" + this.lockedTitle + ", themeItemUrl=" + this.themeItemUrl + ", darkThemeItemUrl=" + this.darkThemeItemUrl + ", degradeTheme=" + this.degradeTheme + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeString(this.type);
        parcel.writeParcelable(this.customBg, i);
        parcel.writeParcelable(this.oriBg, i);
        parcel.writeParcelable(this.chatThemeBubble, i);
        if (this.startTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startTime.longValue());
        }
        if (this.endTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.endTime.longValue());
        }
        if (this.themeVersion == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.themeVersion.intValue());
        }
        parcel.writeString(this.title);
        if (this.locked == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.locked.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.lockedTitle);
        parcel.writeString(this.themeItemUrl);
        parcel.writeString(this.darkThemeItemUrl);
        parcel.writeParcelable(this.degradeTheme, i);
    }

    public final String getDarkThemeItemUrl() {
        return this.darkThemeItemUrl;
    }

    public final ChatTheme getDegradeTheme() {
        return this.degradeTheme;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getKey() {
        return this.key;
    }

    public final Boolean getLocked() {
        return this.locked;
    }

    public final String getLockedTitle() {
        return this.lockedTitle;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getThemeItemUrl() {
        return this.themeItemUrl;
    }

    public final Integer getThemeVersion() {
        return this.themeVersion;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final ChatThemeBg getCustomBg() {
        ChatTheme chatTheme = this.degradeTheme;
        if (chatTheme == null) {
            chatTheme = this;
        }
        return chatTheme.customBg;
    }

    public final boolean getExpireTheme() {
        if (this.degradeTheme != null) {
            return true;
        }
        return false;
    }

    public final boolean isDefaultChatTheme() {
        return Intrinsics.areEqual(this.key, "default");
    }

    public ChatTheme() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final List<ChatThemeBg> getBgList() {
        ArrayList arrayList = new ArrayList();
        ChatTheme chatTheme = this.degradeTheme;
        if (chatTheme == null) {
            chatTheme = this;
        }
        arrayList.add(chatTheme.customBg);
        ChatTheme chatTheme2 = this.degradeTheme;
        if (chatTheme2 == null) {
            chatTheme2 = this;
        }
        arrayList.add(chatTheme2.oriBg);
        return arrayList;
    }

    public final ChatThemeBubble getUsingBubble() {
        long jLongValue;
        long serverTime = PlatformAbility.LIZIZ.getGold().getServerTime() / 1000;
        Long l = this.endTime;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        if (serverTime > jLongValue) {
            ChatThemeBubble.Companion.getClass();
            return ChatThemeBubble.DEFAULT;
        }
        ChatTheme chatTheme = this.degradeTheme;
        if (chatTheme == null) {
            chatTheme = this;
        }
        ChatThemeBubble chatThemeBubble = chatTheme.chatThemeBubble;
        if (chatThemeBubble != null) {
            return chatThemeBubble;
        }
        ChatThemeBubble.Companion.getClass();
        return ChatThemeBubble.DEFAULT;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0LXt] */
    static {
        ChatThemeBg.Companion.getClass();
        ChatThemeBg chatThemeBg = ChatThemeBg.DEFAULT;
        ChatThemeBubble.Companion.getClass();
        DEFAULT_THEME = new ChatTheme("default", "", null, chatThemeBg, ChatThemeBubble.DEFAULT, null, null, null, "默认主题", null, null, null, null, null);
        NO_THEME = new ChatTheme("", "", null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final ChatThemeBg getUsingBgV3() {
        long jLongValue;
        ChatTheme chatTheme;
        long serverTime = PlatformAbility.LIZIZ.getGold().getServerTime() / 1000;
        Long l = this.endTime;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        if (serverTime > jLongValue) {
            ChatThemeBg.Companion.getClass();
            return ChatThemeBg.DEFAULT;
        }
        ChatTheme chatTheme2 = this.degradeTheme;
        if (chatTheme2 == null) {
            chatTheme = this;
        } else {
            chatTheme = chatTheme2;
        }
        ChatThemeBg chatThemeBg = chatTheme.customBg;
        if (chatThemeBg != null) {
            return chatThemeBg;
        }
        if (chatTheme2 == null) {
            chatTheme2 = this;
        }
        ChatThemeBg chatThemeBg2 = chatTheme2.oriBg;
        if (chatThemeBg2 != null) {
            return chatThemeBg2;
        }
        ChatThemeBg.Companion.getClass();
        return ChatThemeBg.DEFAULT;
    }

    public final void setCustomBg(ChatThemeBg chatThemeBg) {
        this.customBg = chatThemeBg;
    }

    public final void setDegradeTheme(ChatTheme chatTheme) {
        this.degradeTheme = chatTheme;
    }

    public ChatTheme(Parcel parcel) {
        boolean z;
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        this.key = parcel.readString();
        this.type = parcel.readString();
        this.customBg = (ChatThemeBg) parcel.readParcelable(ChatThemeBg.class.getClassLoader());
        this.oriBg = (ChatThemeBg) parcel.readParcelable(ChatThemeBg.class.getClassLoader());
        this.chatThemeBubble = (ChatThemeBubble) parcel.readParcelable(ChatThemeBubble.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.startTime = null;
        } else {
            this.startTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.endTime = null;
        } else {
            this.endTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.themeVersion = null;
        } else {
            this.themeVersion = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        if (parcel.readByte() == 0) {
            this.locked = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.locked = Boolean.valueOf(z);
        }
        this.lockedTitle = parcel.readString();
        this.themeItemUrl = parcel.readString();
        this.darkThemeItemUrl = parcel.readString();
        this.degradeTheme = (ChatTheme) parcel.readParcelable(ChatTheme.class.getClassLoader());
    }

    public ChatTheme(String str, String str2, ChatThemeBg chatThemeBg, ChatThemeBg chatThemeBg2, ChatThemeBubble chatThemeBubble, Long l, Long l2, Integer num, String str3, Boolean bool, String str4, String str5, String str6, ChatTheme chatTheme) {
        this.key = str;
        this.type = str2;
        this.customBg = chatThemeBg;
        this.oriBg = chatThemeBg2;
        this.chatThemeBubble = chatThemeBubble;
        this.startTime = l;
        this.endTime = l2;
        this.themeVersion = num;
        this.title = str3;
        this.locked = bool;
        this.lockedTitle = str4;
        this.themeItemUrl = str5;
        this.darkThemeItemUrl = str6;
        this.degradeTheme = chatTheme;
    }
}
