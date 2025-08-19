package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecallTextState extends C05I4 {
    public final boolean isSelfMessage;
    public final Message msg;
    public final boolean refCellNeedResetBg;
    public final CharSequence text;
    public final Integer textBackgroundDrawable;
    public final int textColor;

    public final RecallTextState copy(Message message, CharSequence charSequence, int i, boolean z, Integer num, boolean z2) {
        return new RecallTextState(message, charSequence, i, z, num, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecallTextState)) {
            return false;
        }
        RecallTextState recallTextState = (RecallTextState) obj;
        return Intrinsics.areEqual(this.msg, recallTextState.msg) && Intrinsics.areEqual(this.text, recallTextState.text) && this.textColor == recallTextState.textColor && this.isSelfMessage == recallTextState.isSelfMessage && Intrinsics.areEqual(this.textBackgroundDrawable, recallTextState.textBackgroundDrawable) && this.refCellNeedResetBg == recallTextState.refCellNeedResetBg;
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        CharSequence charSequence = this.text;
        int iHashCode2 = (((((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + this.textColor) * 31) + (this.isSelfMessage ? 1231 : 1237)) * 31;
        Integer num = this.textBackgroundDrawable;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + (this.refCellNeedResetBg ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecallTextState(msg=");
        sb.append(this.msg);
        sb.append(", text=");
        sb.append((Object) this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", isSelfMessage=");
        sb.append(this.isSelfMessage);
        sb.append(", textBackgroundDrawable=");
        sb.append(this.textBackgroundDrawable);
        sb.append(", refCellNeedResetBg=");
        sb.append(this.refCellNeedResetBg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final boolean getRefCellNeedResetBg() {
        return this.refCellNeedResetBg;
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

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    public RecallTextState() {
        this(null, null, -1, false, null, false);
    }

    public RecallTextState(Message message, CharSequence charSequence, int i, boolean z, Integer num, boolean z2) {
        this.msg = message;
        this.text = charSequence;
        this.textColor = i;
        this.isSelfMessage = z;
        this.textBackgroundDrawable = num;
        this.refCellNeedResetBg = z2;
    }
}
