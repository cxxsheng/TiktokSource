package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MessageTipsState extends C05I4 {
    public final boolean isSender;
    public final boolean show;
    public final String text;
    public final Integer textColor;
    public final float textSizeSp;

    public final MessageTipsState copy(String str, float f, Integer num, boolean z, boolean z2) {
        return new MessageTipsState(str, f, num, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageTipsState)) {
            return false;
        }
        MessageTipsState messageTipsState = (MessageTipsState) obj;
        return Intrinsics.areEqual(this.text, messageTipsState.text) && Float.compare(this.textSizeSp, messageTipsState.textSizeSp) == 0 && Intrinsics.areEqual(this.textColor, messageTipsState.textColor) && this.show == messageTipsState.show && this.isSender == messageTipsState.isSender;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.textSizeSp)) * 31;
        Integer num = this.textColor;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.show ? 1231 : 1237)) * 31) + (this.isSender ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageTipsState(text=");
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

    public MessageTipsState() {
        this(null, 12.0f, null, false, false);
    }

    public MessageTipsState(String str, float f, Integer num, boolean z, boolean z2) {
        this.text = str;
        this.textSizeSp = f;
        this.textColor = num;
        this.show = z;
        this.isSender = z2;
    }
}
