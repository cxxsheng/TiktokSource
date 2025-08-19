package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PFPMessageTipsState extends C05I4 {
    public final boolean show;
    public final Integer textColor;
    public final String tipsPrefixText;
    public final String tipsSuffixText;

    public final PFPMessageTipsState copy(boolean z, String str, String str2, Integer num) {
        return new PFPMessageTipsState(z, str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PFPMessageTipsState)) {
            return false;
        }
        PFPMessageTipsState pFPMessageTipsState = (PFPMessageTipsState) obj;
        return this.show == pFPMessageTipsState.show && Intrinsics.areEqual(this.tipsPrefixText, pFPMessageTipsState.tipsPrefixText) && Intrinsics.areEqual(this.tipsSuffixText, pFPMessageTipsState.tipsSuffixText) && Intrinsics.areEqual(this.textColor, pFPMessageTipsState.textColor);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        String str = this.tipsPrefixText;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tipsSuffixText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.textColor;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PFPMessageTipsState(show=");
        sb.append(this.show);
        sb.append(", tipsPrefixText=");
        sb.append(this.tipsPrefixText);
        sb.append(", tipsSuffixText=");
        sb.append(this.tipsSuffixText);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getShow() {
        return this.show;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final String getTipsPrefixText() {
        return this.tipsPrefixText;
    }

    public final String getTipsSuffixText() {
        return this.tipsSuffixText;
    }

    public PFPMessageTipsState() {
        this(true, null, null, null);
    }

    public PFPMessageTipsState(boolean z, String str, String str2, Integer num) {
        this.show = z;
        this.tipsPrefixText = str;
        this.tipsSuffixText = str2;
        this.textColor = num;
    }
}
