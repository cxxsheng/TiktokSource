package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MentionState extends C05I4 {
    public final boolean isSender;
    public final boolean show;
    public final String text;
    public final Integer textColor;
    public final float textSizeSp;

    public final MentionState copy(String str, float f, Integer num, boolean z, boolean z2) {
        return new MentionState(str, f, num, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MentionState)) {
            return false;
        }
        MentionState mentionState = (MentionState) obj;
        return Intrinsics.areEqual(this.text, mentionState.text) && Float.compare(this.textSizeSp, mentionState.textSizeSp) == 0 && Intrinsics.areEqual(this.textColor, mentionState.textColor) && this.show == mentionState.show && this.isSender == mentionState.isSender;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.textSizeSp)) * 31;
        Integer num = this.textColor;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.show ? 1231 : 1237)) * 31) + (this.isSender ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionState(text=");
        sb.append(this.text);
        sb.append(", textSizeSp=");
        sb.append(this.textSizeSp);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", show=");
        sb.append(this.show);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final float getTextSizeSp() {
        return this.textSizeSp;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public MentionState() {
        this(null, 11.0f, null, false, false);
    }

    public MentionState(String str, float f, Integer num, boolean z, boolean z2) {
        this.text = str;
        this.textSizeSp = f;
        this.textColor = num;
        this.show = z;
        this.isSender = z2;
    }
}
