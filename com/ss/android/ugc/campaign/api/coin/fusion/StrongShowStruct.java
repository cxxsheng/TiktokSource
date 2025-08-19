package com.ss.android.ugc.campaign.api.coin.fusion;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class StrongShowStruct {

    @SerializedName("bnt_text")
    public final String bntText;

    @SerializedName("bubble")
    public final FlameBubbleStruct bubble;

    @SerializedName("click_schema")
    public final String clickSchema;

    @SerializedName("duration")
    public final Long duration;

    @SerializedName("not_login_ui")
    public final int notLoginUi;

    @SerializedName("popup")
    public final FlamePopup popup;

    @SerializedName("show")
    public final int show;

    @SerializedName("show_popup")
    public final boolean showPopup;

    @SerializedName("text")
    public final String text;

    @SerializedName("tips")
    public final String tips;

    public final StrongShowStruct copy(int i, String str, Long l, FlameBubbleStruct flameBubbleStruct, String str2, String str3, String str4, boolean z, FlamePopup flamePopup, int i2) {
        return new StrongShowStruct(i, str, l, flameBubbleStruct, str2, str3, str4, z, flamePopup, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrongShowStruct)) {
            return false;
        }
        StrongShowStruct strongShowStruct = (StrongShowStruct) obj;
        return this.show == strongShowStruct.show && Intrinsics.areEqual(this.text, strongShowStruct.text) && Intrinsics.areEqual(this.duration, strongShowStruct.duration) && Intrinsics.areEqual(this.bubble, strongShowStruct.bubble) && Intrinsics.areEqual(this.tips, strongShowStruct.tips) && Intrinsics.areEqual(this.clickSchema, strongShowStruct.clickSchema) && Intrinsics.areEqual(this.bntText, strongShowStruct.bntText) && this.showPopup == strongShowStruct.showPopup && Intrinsics.areEqual(this.popup, strongShowStruct.popup) && this.notLoginUi == strongShowStruct.notLoginUi;
    }

    public int hashCode() {
        int i = this.show * 31;
        String str = this.text;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.duration;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        FlameBubbleStruct flameBubbleStruct = this.bubble;
        int iHashCode3 = (iHashCode2 + (flameBubbleStruct == null ? 0 : flameBubbleStruct.hashCode())) * 31;
        String str2 = this.tips;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickSchema;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bntText;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.showPopup ? 1231 : 1237)) * 31;
        FlamePopup flamePopup = this.popup;
        return ((iHashCode6 + (flamePopup != null ? flamePopup.hashCode() : 0)) * 31) + this.notLoginUi;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrongShowStruct(show=");
        sb.append(this.show);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", bubble=");
        sb.append(this.bubble);
        sb.append(", tips=");
        sb.append(this.tips);
        sb.append(", clickSchema=");
        sb.append(this.clickSchema);
        sb.append(", bntText=");
        sb.append(this.bntText);
        sb.append(", showPopup=");
        sb.append(this.showPopup);
        sb.append(", popup=");
        sb.append(this.popup);
        sb.append(", notLoginUi=");
        sb.append(this.notLoginUi);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBntText() {
        return this.bntText;
    }

    public final FlameBubbleStruct getBubble() {
        return this.bubble;
    }

    public final String getClickSchema() {
        return this.clickSchema;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final int getNotLoginUi() {
        return this.notLoginUi;
    }

    public final FlamePopup getPopup() {
        return this.popup;
    }

    public final int getShow() {
        return this.show;
    }

    public final boolean getShowPopup() {
        return this.showPopup;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTips() {
        return this.tips;
    }

    public StrongShowStruct(int i, String str, Long l, FlameBubbleStruct flameBubbleStruct, String str2, String str3, String str4, boolean z, FlamePopup flamePopup, int i2) {
        this.show = i;
        this.text = str;
        this.duration = l;
        this.bubble = flameBubbleStruct;
        this.tips = str2;
        this.clickSchema = str3;
        this.bntText = str4;
        this.showPopup = z;
        this.popup = flamePopup;
        this.notLoginUi = i2;
    }
}
