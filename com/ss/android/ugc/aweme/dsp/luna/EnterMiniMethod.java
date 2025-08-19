package com.ss.android.ugc.aweme.dsp.luna;

import X.C2196241Aqh;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class EnterMiniMethod implements Parcelable, Serializable {

    @SerializedName("method")
    public final String method;
    public static final C2196241Aqh Companion = new C2196241Aqh();
    public static final Parcelable.Creator<EnterMiniMethod> CREATOR = new Parcelable.Creator<EnterMiniMethod>() { // from class: X.1ArC
        @Override // android.os.Parcelable.Creator
        public final EnterMiniMethod[] newArray(int i) {
            return new EnterMiniMethod[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EnterMiniMethod createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EnterMiniMethod(parcel.readString());
        }
    };
    public static final EnterMiniMethod FEED_FAV_POP = new EnterMiniMethod("feed_fav_pop");
    public static final EnterMiniMethod FEED_FAV_ARROW = new EnterMiniMethod("feed_fav_arrow");
    public static final EnterMiniMethod VIDEO_TICKER_ICON_ENTRANCE_SELF = new EnterMiniMethod("video_ticker_icon_entrance_self");
    public static final EnterMiniMethod VIDEO_TICKER_ICON_ENTRANCE_POPUP = new EnterMiniMethod("video_ticker_icon_entrance_popup");
    public static final EnterMiniMethod VIDEO_COMMENT_SELF = new EnterMiniMethod("video_comment_self");
    public static final EnterMiniMethod VIDEO_COMMENT_POPUP = new EnterMiniMethod("video_comment_popup");
    public static final EnterMiniMethod MUSIC_DETAIL_ARROW = new EnterMiniMethod("music_detail_arrow");
    public static final EnterMiniMethod MUSIC_DETAIL_COVER = new EnterMiniMethod("music_detail_cover");
    public static final EnterMiniMethod MUSIC_DETAIL_BLANK = new EnterMiniMethod("music_detail_blank");
    public static final EnterMiniMethod MUSIC_DETAIL_SNAME = new EnterMiniMethod("music_detail_sname");
    public static final EnterMiniMethod MUSIC_DETAIL_PLAYLIST = new EnterMiniMethod("music_detail_playlist");
    public static final EnterMiniMethod PUSH = new EnterMiniMethod("push");
    public static final EnterMiniMethod IM_CHAT = new EnterMiniMethod("mini_share_im");
    public static final EnterMiniMethod FEED_META_SONG = new EnterMiniMethod("feed_meta_song");
    public static final EnterMiniMethod MUSICIAN_MUSIC_TAB = new EnterMiniMethod("musician_music_tab");
    public static final EnterMiniMethod MUSICIAN_FAV_POP = new EnterMiniMethod("musician_fav_pop");
    public static final EnterMiniMethod SHARE_BACK_FLOW = new EnterMiniMethod("share_backflow");
    public static final EnterMiniMethod FEED_LIKE_POP = new EnterMiniMethod("feed_like_pop");
    public static final EnterMiniMethod FEED_LATER_LISTEN_POP = new EnterMiniMethod("feed_later_listen_pop");
    public static final EnterMiniMethod FEED_TODAY_PLAYLIST = new EnterMiniMethod("feed_today_playlist");
    public static final EnterMiniMethod FEED_LISTEN_ALBUM = new EnterMiniMethod("feed_listen_album");
    public static final EnterMiniMethod VIDEO_BOTTOM_LUNA_BAR_POPUP = new EnterMiniMethod("video_bottom_luna_bar_popup");
    public static final EnterMiniMethod FEED_FRIEND_PLAYLIST = new EnterMiniMethod("feed_friend_playlist");
    public static final EnterMiniMethod MUSIC_DETAIL_APPEND_PLAYLIST = new EnterMiniMethod("music_detail_append_playlist");
    public static final EnterMiniMethod SEARCH = new EnterMiniMethod("search");
    public static final EnterMiniMethod ACTIVITY = new EnterMiniMethod("mini_luna_activity");
    public static final EnterMiniMethod ROUTER = new EnterMiniMethod("router");
    public static final EnterMiniMethod MY_MUSIC_ENTRANCE = new EnterMiniMethod("my_music_entrance");

    public final EnterMiniMethod copy(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return new EnterMiniMethod(method);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.method);
    }

    public final String getMethod() {
        return this.method;
    }

    public int hashCode() {
        return Objects.hash(this.method);
    }

    public String toString() {
        return CheckNpe.toStringFormat("EnterMiniMethod:%s", this.method);
    }

    public EnterMiniMethod(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.method = method;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterMiniMethod)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((EnterMiniMethod) obj).method}, new Object[]{this.method});
    }
}
