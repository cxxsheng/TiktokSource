package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import X.C0MFH;
import X.C1702080uHj;
import X.C1730850v28;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GifState extends C05I4 {
    public final EmojiContent content;
    public final C0MFH contentClickListener;
    public final Boolean isSender;
    public final boolean isWallpaperFinalSet;
    public final C1730850v28 itemData;
    public final String mentionTipsStr;
    public final Message message;
    public final Function0<Unit> onInvalidViewBind;
    public final Function0<Unit> onReportMob;
    public final float pictureRoundCornerRadius;
    public final C1702080uHj uiData;
    public final boolean useCropViewOutlineRoundCorner;

    public final GifState copy(EmojiContent emojiContent, Message message, Boolean bool, C1730850v28 c1730850v28, C1702080uHj c1702080uHj, boolean z, boolean z2, float f, String str, Function0<Unit> function0, Function0<Unit> function02, C0MFH c0mfh) {
        return new GifState(emojiContent, message, bool, c1730850v28, c1702080uHj, z, z2, f, str, function0, function02, c0mfh);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GifState)) {
            return false;
        }
        GifState gifState = (GifState) obj;
        return Intrinsics.areEqual(this.content, gifState.content) && Intrinsics.areEqual(this.message, gifState.message) && Intrinsics.areEqual(this.isSender, gifState.isSender) && Intrinsics.areEqual(this.itemData, gifState.itemData) && Intrinsics.areEqual(this.uiData, gifState.uiData) && this.useCropViewOutlineRoundCorner == gifState.useCropViewOutlineRoundCorner && this.isWallpaperFinalSet == gifState.isWallpaperFinalSet && Float.compare(this.pictureRoundCornerRadius, gifState.pictureRoundCornerRadius) == 0 && Intrinsics.areEqual(this.mentionTipsStr, gifState.mentionTipsStr) && Intrinsics.areEqual(this.onInvalidViewBind, gifState.onInvalidViewBind) && Intrinsics.areEqual(this.onReportMob, gifState.onReportMob) && Intrinsics.areEqual(this.contentClickListener, gifState.contentClickListener);
    }

    public int hashCode() {
        EmojiContent emojiContent = this.content;
        int iHashCode = (emojiContent == null ? 0 : emojiContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        Boolean bool = this.isSender;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        C1730850v28 c1730850v28 = this.itemData;
        int iHashCode4 = (iHashCode3 + (c1730850v28 == null ? 0 : c1730850v28.hashCode())) * 31;
        C1702080uHj c1702080uHj = this.uiData;
        int iHashCode5 = (((((((iHashCode4 + (c1702080uHj == null ? 0 : c1702080uHj.hashCode())) * 31) + (this.useCropViewOutlineRoundCorner ? 1231 : 1237)) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.pictureRoundCornerRadius)) * 31;
        String str = this.mentionTipsStr;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Function0<Unit> function0 = this.onInvalidViewBind;
        int iHashCode7 = (iHashCode6 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.onReportMob;
        int iHashCode8 = (iHashCode7 + (function02 == null ? 0 : function02.hashCode())) * 31;
        C0MFH c0mfh = this.contentClickListener;
        return iHashCode8 + (c0mfh != null ? c0mfh.hashCode() : 0);
    }

    public String toString() {
        return "GifState(content=" + this.content + ", message=" + this.message + ", isSender=" + this.isSender + ", itemData=" + this.itemData + ", uiData=" + this.uiData + ", useCropViewOutlineRoundCorner=" + this.useCropViewOutlineRoundCorner + ", isWallpaperFinalSet=" + this.isWallpaperFinalSet + ", pictureRoundCornerRadius=" + this.pictureRoundCornerRadius + ", mentionTipsStr=" + this.mentionTipsStr + ", onInvalidViewBind=" + this.onInvalidViewBind + ", onReportMob=" + this.onReportMob + ", contentClickListener=" + this.contentClickListener + ')';
    }

    public final EmojiContent getContent() {
        return this.content;
    }

    public final C0MFH getContentClickListener() {
        return this.contentClickListener;
    }

    public final C1730850v28 getItemData() {
        return this.itemData;
    }

    public final String getMentionTipsStr() {
        return this.mentionTipsStr;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final Function0<Unit> getOnInvalidViewBind() {
        return this.onInvalidViewBind;
    }

    public final Function0<Unit> getOnReportMob() {
        return this.onReportMob;
    }

    public final float getPictureRoundCornerRadius() {
        return this.pictureRoundCornerRadius;
    }

    public final C1702080uHj getUiData() {
        return this.uiData;
    }

    public final boolean getUseCropViewOutlineRoundCorner() {
        return this.useCropViewOutlineRoundCorner;
    }

    public final Boolean isSender() {
        return this.isSender;
    }

    public final boolean isWallpaperFinalSet() {
        return this.isWallpaperFinalSet;
    }

    public GifState() {
        this(null, null, null, null, null, false, false, 0.0f, null, null, null, null);
    }

    public GifState(EmojiContent emojiContent, Message message, Boolean bool, C1730850v28 c1730850v28, C1702080uHj c1702080uHj, boolean z, boolean z2, float f, String str, Function0<Unit> function0, Function0<Unit> function02, C0MFH c0mfh) {
        this.content = emojiContent;
        this.message = message;
        this.isSender = bool;
        this.itemData = c1730850v28;
        this.uiData = c1702080uHj;
        this.useCropViewOutlineRoundCorner = z;
        this.isWallpaperFinalSet = z2;
        this.pictureRoundCornerRadius = f;
        this.mentionTipsStr = str;
        this.onInvalidViewBind = function0;
        this.onReportMob = function02;
        this.contentClickListener = c0mfh;
    }
}
