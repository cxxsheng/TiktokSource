package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextOnlyState extends C05I4 {
    public final boolean calculateEmojiSpan;
    public final TextContent content;
    public final boolean isHighLight;
    public final boolean isLimitedWidth;
    public final boolean isPetAIMsg;
    public final boolean isSelfMessage;
    public final boolean isSupportLanguage;
    public final Integer maxLines;
    public final Message msg;
    public final BaseContent originalContent;
    public final boolean otherCellNeedResetBg;
    public final boolean refCellNeedResetBg;
    public final int screenWidth;
    public final SessionInfo sessionInfo;
    public final CharSequence text;
    public final Integer textBackgroundDrawable;
    public final int textColor;

    public final TextOnlyState copy(Message message, SessionInfo sessionInfo, BaseContent baseContent, TextContent textContent, CharSequence charSequence, boolean z, int i, boolean z2, Integer num, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Integer num2, int i2, boolean z8) {
        return new TextOnlyState(message, sessionInfo, baseContent, textContent, charSequence, z, i, z2, num, z3, z4, z5, z6, z7, num2, i2, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextOnlyState)) {
            return false;
        }
        TextOnlyState textOnlyState = (TextOnlyState) obj;
        return Intrinsics.areEqual(this.msg, textOnlyState.msg) && Intrinsics.areEqual(this.sessionInfo, textOnlyState.sessionInfo) && Intrinsics.areEqual(this.originalContent, textOnlyState.originalContent) && Intrinsics.areEqual(this.content, textOnlyState.content) && Intrinsics.areEqual(this.text, textOnlyState.text) && this.isSupportLanguage == textOnlyState.isSupportLanguage && this.textColor == textOnlyState.textColor && this.isSelfMessage == textOnlyState.isSelfMessage && Intrinsics.areEqual(this.textBackgroundDrawable, textOnlyState.textBackgroundDrawable) && this.refCellNeedResetBg == textOnlyState.refCellNeedResetBg && this.otherCellNeedResetBg == textOnlyState.otherCellNeedResetBg && this.calculateEmojiSpan == textOnlyState.calculateEmojiSpan && this.isHighLight == textOnlyState.isHighLight && this.isPetAIMsg == textOnlyState.isPetAIMsg && Intrinsics.areEqual(this.maxLines, textOnlyState.maxLines) && this.screenWidth == textOnlyState.screenWidth && this.isLimitedWidth == textOnlyState.isLimitedWidth;
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode2 = (iHashCode + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        BaseContent baseContent = this.originalContent;
        int iHashCode3 = (iHashCode2 + (baseContent == null ? 0 : baseContent.hashCode())) * 31;
        TextContent textContent = this.content;
        int iHashCode4 = (iHashCode3 + (textContent == null ? 0 : textContent.hashCode())) * 31;
        CharSequence charSequence = this.text;
        int iHashCode5 = (((((((iHashCode4 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + (this.isSupportLanguage ? 1231 : 1237)) * 31) + this.textColor) * 31) + (this.isSelfMessage ? 1231 : 1237)) * 31;
        Integer num = this.textBackgroundDrawable;
        int iHashCode6 = (((((((((((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + (this.refCellNeedResetBg ? 1231 : 1237)) * 31) + (this.otherCellNeedResetBg ? 1231 : 1237)) * 31) + (this.calculateEmojiSpan ? 1231 : 1237)) * 31) + (this.isHighLight ? 1231 : 1237)) * 31) + (this.isPetAIMsg ? 1231 : 1237)) * 31;
        Integer num2 = this.maxLines;
        return ((((iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.screenWidth) * 31) + (this.isLimitedWidth ? 1231 : 1237);
    }

    public String toString() {
        return "TextOnlyState(msg=" + this.msg + ", sessionInfo=" + this.sessionInfo + ", originalContent=" + this.originalContent + ", content=" + this.content + ", text=" + ((Object) this.text) + ", isSupportLanguage=" + this.isSupportLanguage + ", textColor=" + this.textColor + ", isSelfMessage=" + this.isSelfMessage + ", textBackgroundDrawable=" + this.textBackgroundDrawable + ", refCellNeedResetBg=" + this.refCellNeedResetBg + ", otherCellNeedResetBg=" + this.otherCellNeedResetBg + ", calculateEmojiSpan=" + this.calculateEmojiSpan + ", isHighLight=" + this.isHighLight + ", isPetAIMsg=" + this.isPetAIMsg + ", maxLines=" + this.maxLines + ", screenWidth=" + this.screenWidth + ", isLimitedWidth=" + this.isLimitedWidth + ')';
    }

    public final boolean getCalculateEmojiSpan() {
        return this.calculateEmojiSpan;
    }

    public final TextContent getContent() {
        return this.content;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final BaseContent getOriginalContent() {
        return this.originalContent;
    }

    public final boolean getOtherCellNeedResetBg() {
        return this.otherCellNeedResetBg;
    }

    public final boolean getRefCellNeedResetBg() {
        return this.refCellNeedResetBg;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final Integer getTextBackgroundDrawable() {
        return this.textBackgroundDrawable;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final boolean isHighLight() {
        return this.isHighLight;
    }

    public final boolean isLimitedWidth() {
        return this.isLimitedWidth;
    }

    public final boolean isPetAIMsg() {
        return this.isPetAIMsg;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    public final boolean isSupportLanguage() {
        return this.isSupportLanguage;
    }

    public TextOnlyState() {
        this(null, null, null, null, null, true, -1, false, null, false, false, false, false, false, Integer.valueOf(UserPublishActiveness.INVALID_VALUE), 0, false);
    }

    public TextOnlyState(Message message, SessionInfo sessionInfo, BaseContent baseContent, TextContent textContent, CharSequence charSequence, boolean z, int i, boolean z2, Integer num, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Integer num2, int i2, boolean z8) {
        this.msg = message;
        this.sessionInfo = sessionInfo;
        this.originalContent = baseContent;
        this.content = textContent;
        this.text = charSequence;
        this.isSupportLanguage = z;
        this.textColor = i;
        this.isSelfMessage = z2;
        this.textBackgroundDrawable = num;
        this.refCellNeedResetBg = z3;
        this.otherCellNeedResetBg = z4;
        this.calculateEmojiSpan = z5;
        this.isHighLight = z6;
        this.isPetAIMsg = z7;
        this.maxLines = num2;
        this.screenWidth = i2;
        this.isLimitedWidth = z8;
    }
}
