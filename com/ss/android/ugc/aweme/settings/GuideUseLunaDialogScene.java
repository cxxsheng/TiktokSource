package com.ss.android.ugc.aweme.settings;

import X.C2196961Arr;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GuideUseLunaDialogScene implements Parcelable, Serializable {

    @SerializedName("value")
    public final String value;
    public static final C2196961Arr Companion = new Object() { // from class: X.1Arr
    };
    public static final Parcelable.Creator<GuideUseLunaDialogScene> CREATOR = new Parcelable.Creator<GuideUseLunaDialogScene>() { // from class: X.1ArF
        @Override // android.os.Parcelable.Creator
        public final GuideUseLunaDialogScene[] newArray(int i) {
            return new GuideUseLunaDialogScene[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GuideUseLunaDialogScene createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GuideUseLunaDialogScene(parcel.readString());
        }
    };
    public static final GuideUseLunaDialogScene COMMON = new GuideUseLunaDialogScene("common");
    public static final GuideUseLunaDialogScene FEED = new GuideUseLunaDialogScene("feed");
    public static final GuideUseLunaDialogScene MUSIC_DETAIL = new GuideUseLunaDialogScene("music_detail");
    public static final GuideUseLunaDialogScene COMMENT = new GuideUseLunaDialogScene(UGCMonitor.EVENT_COMMENT);
    public static final GuideUseLunaDialogScene DSP_FEED = new GuideUseLunaDialogScene("dsp_player");
    public static final GuideUseLunaDialogScene SEARCH = new GuideUseLunaDialogScene("search");
    public static final GuideUseLunaDialogScene DSP_MY_LUNA = new GuideUseLunaDialogScene("dsp_my_luna_banner");
    public static final GuideUseLunaDialogScene PROFILE_COLLECT = new GuideUseLunaDialogScene("collection");
    public static final GuideUseLunaDialogScene PLAYLIST = new GuideUseLunaDialogScene("playlist");
    public static final GuideUseLunaDialogScene ARTIST = new GuideUseLunaDialogScene("musician_page");
    public static final GuideUseLunaDialogScene MUSIC_CARD_PLAYLIST = new GuideUseLunaDialogScene("music_card_playlist");
    public static final GuideUseLunaDialogScene FREE_VIP = new GuideUseLunaDialogScene("free_vip");
    public static final GuideUseLunaDialogScene MINI_BOTTOM_BAR = new GuideUseLunaDialogScene("mini_bottom_bar");
    public static final GuideUseLunaDialogScene VIDEO_BOTTOM_LUNA_BAR = new GuideUseLunaDialogScene("video_bottom_luna_bar");
    public static final GuideUseLunaDialogScene MINI_COVER_ANCHOR = new GuideUseLunaDialogScene("mini_cover_anchor");
    public static final GuideUseLunaDialogScene ME_TAB_EXPORT_LUNA_BTN = new GuideUseLunaDialogScene("me_tab_export_luna_btn");
    public static final GuideUseLunaDialogScene MINI_DEFAULT_POPUP_VIP = new GuideUseLunaDialogScene("mini_default_popup_vip");
    public static final GuideUseLunaDialogScene MINI_DEFAULT_POPUP = new GuideUseLunaDialogScene("mini_default_popup");

    public final GuideUseLunaDialogScene copy(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new GuideUseLunaDialogScene(value);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.value);
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.value);
    }

    public String toString() {
        return CheckNpe.toStringFormat("GuideUseLunaDialogScene:%s", this.value);
    }

    public GuideUseLunaDialogScene(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuideUseLunaDialogScene)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((GuideUseLunaDialogScene) obj).value}, new Object[]{this.value});
    }
}
