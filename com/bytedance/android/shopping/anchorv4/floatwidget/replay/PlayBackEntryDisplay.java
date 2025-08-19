package com.bytedance.android.shopping.anchorv4.floatwidget.replay;

import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlayBackEntryDisplay implements Serializable {

    @SerializedName("entry_background")
    public final Background entryBackground;

    @SerializedName("entry_text")
    public final TextElement entryText;

    @SerializedName("float_entry_icon")
    public final ImageModel floatEntryIcon;

    @SerializedName("float_entry_init_position")
    public final Integer initPosition;

    @SerializedName("float_entry_init_state")
    public final Integer initState;

    @SerializedName("replay_change_animation")
    public final ImageModel lottie;

    @SerializedName("play_time")
    public final Integer playTime;

    @SerializedName("replay_view_background")
    public final Background replayViewBackground;

    @SerializedName("float_entry_show_style")
    public final Integer showStyle;

    @SerializedName("text_prefix_icon")
    public final ImageModel textPrefixIcon;

    public final PlayBackEntryDisplay copy(ImageModel imageModel, Background background, TextElement textElement, Integer num, Integer num2, ImageModel imageModel2, ImageModel imageModel3, Integer num3, Background background2, Integer num4) {
        return new PlayBackEntryDisplay(imageModel, background, textElement, num, num2, imageModel2, imageModel3, num3, background2, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayBackEntryDisplay)) {
            return false;
        }
        PlayBackEntryDisplay playBackEntryDisplay = (PlayBackEntryDisplay) obj;
        return Intrinsics.areEqual(this.textPrefixIcon, playBackEntryDisplay.textPrefixIcon) && Intrinsics.areEqual(this.entryBackground, playBackEntryDisplay.entryBackground) && Intrinsics.areEqual(this.entryText, playBackEntryDisplay.entryText) && Intrinsics.areEqual(this.showStyle, playBackEntryDisplay.showStyle) && Intrinsics.areEqual(this.initState, playBackEntryDisplay.initState) && Intrinsics.areEqual(this.floatEntryIcon, playBackEntryDisplay.floatEntryIcon) && Intrinsics.areEqual(this.lottie, playBackEntryDisplay.lottie) && Intrinsics.areEqual(this.playTime, playBackEntryDisplay.playTime) && Intrinsics.areEqual(this.replayViewBackground, playBackEntryDisplay.replayViewBackground) && Intrinsics.areEqual(this.initPosition, playBackEntryDisplay.initPosition);
    }

    public int hashCode() {
        ImageModel imageModel = this.textPrefixIcon;
        int iHashCode = (imageModel == null ? 0 : imageModel.hashCode()) * 31;
        Background background = this.entryBackground;
        int iHashCode2 = (iHashCode + (background == null ? 0 : background.hashCode())) * 31;
        TextElement textElement = this.entryText;
        int iHashCode3 = (iHashCode2 + (textElement == null ? 0 : textElement.hashCode())) * 31;
        Integer num = this.showStyle;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.initState;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ImageModel imageModel2 = this.floatEntryIcon;
        int iHashCode6 = (iHashCode5 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        ImageModel imageModel3 = this.lottie;
        int iHashCode7 = (iHashCode6 + (imageModel3 == null ? 0 : imageModel3.hashCode())) * 31;
        Integer num3 = this.playTime;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Background background2 = this.replayViewBackground;
        int iHashCode9 = (iHashCode8 + (background2 == null ? 0 : background2.hashCode())) * 31;
        Integer num4 = this.initPosition;
        return iHashCode9 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayBackEntryDisplay(textPrefixIcon=");
        sb.append(this.textPrefixIcon);
        sb.append(", entryBackground=");
        sb.append(this.entryBackground);
        sb.append(", entryText=");
        sb.append(this.entryText);
        sb.append(", showStyle=");
        sb.append(this.showStyle);
        sb.append(", initState=");
        sb.append(this.initState);
        sb.append(", floatEntryIcon=");
        sb.append(this.floatEntryIcon);
        sb.append(", lottie=");
        sb.append(this.lottie);
        sb.append(", playTime=");
        sb.append(this.playTime);
        sb.append(", replayViewBackground=");
        sb.append(this.replayViewBackground);
        sb.append(", initPosition=");
        sb.append(this.initPosition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Background getEntryBackground() {
        return this.entryBackground;
    }

    public final TextElement getEntryText() {
        return this.entryText;
    }

    public final ImageModel getFloatEntryIcon() {
        return this.floatEntryIcon;
    }

    public final Integer getInitPosition() {
        return this.initPosition;
    }

    public final Integer getInitState() {
        return this.initState;
    }

    public final ImageModel getLottie() {
        return this.lottie;
    }

    public final Integer getPlayTime() {
        return this.playTime;
    }

    public final Background getReplayViewBackground() {
        return this.replayViewBackground;
    }

    public final Integer getShowStyle() {
        return this.showStyle;
    }

    public final ImageModel getTextPrefixIcon() {
        return this.textPrefixIcon;
    }

    public PlayBackEntryDisplay() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public PlayBackEntryDisplay(ImageModel imageModel, Background background, TextElement textElement, Integer num, Integer num2, ImageModel imageModel2, ImageModel imageModel3, Integer num3, Background background2, Integer num4) {
        this.textPrefixIcon = imageModel;
        this.entryBackground = background;
        this.entryText = textElement;
        this.showStyle = num;
        this.initState = num2;
        this.floatEntryIcon = imageModel2;
        this.lottie = imageModel3;
        this.playTime = num3;
        this.replayViewBackground = background2;
        this.initPosition = num4;
    }
}
