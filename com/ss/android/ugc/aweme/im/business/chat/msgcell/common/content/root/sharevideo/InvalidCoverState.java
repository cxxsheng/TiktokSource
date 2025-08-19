package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InvalidCoverState extends C05I4 {
    public final int backgroundRes;
    public final boolean contentValid;
    public final boolean needBorder;
    public final CharSequence subText;
    public final CharSequence titleText;
    public final Integer width;

    public final InvalidCoverState copy(boolean z, CharSequence titleText, CharSequence subText, int i, Integer num, boolean z2) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(subText, "subText");
        return new InvalidCoverState(z, titleText, subText, i, num, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InvalidCoverState)) {
            return false;
        }
        InvalidCoverState invalidCoverState = (InvalidCoverState) obj;
        return this.contentValid == invalidCoverState.contentValid && Intrinsics.areEqual(this.titleText, invalidCoverState.titleText) && Intrinsics.areEqual(this.subText, invalidCoverState.subText) && this.backgroundRes == invalidCoverState.backgroundRes && Intrinsics.areEqual(this.width, invalidCoverState.width) && this.needBorder == invalidCoverState.needBorder;
    }

    public int hashCode() {
        int iHashCode = (((((((this.contentValid ? 1231 : 1237) * 31) + this.titleText.hashCode()) * 31) + this.subText.hashCode()) * 31) + this.backgroundRes) * 31;
        Integer num = this.width;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.needBorder ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvalidCoverState(contentValid=");
        sb.append(this.contentValid);
        sb.append(", titleText=");
        sb.append((Object) this.titleText);
        sb.append(", subText=");
        sb.append((Object) this.subText);
        sb.append(", backgroundRes=");
        sb.append(this.backgroundRes);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", needBorder=");
        sb.append(this.needBorder);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBackgroundRes() {
        return this.backgroundRes;
    }

    public final boolean getContentValid() {
        return this.contentValid;
    }

    public final boolean getNeedBorder() {
        return this.needBorder;
    }

    public final CharSequence getSubText() {
        return this.subText;
    }

    public final CharSequence getTitleText() {
        return this.titleText;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public InvalidCoverState() {
        this(true, "", "", 0, null, true);
    }

    public InvalidCoverState(boolean z, CharSequence titleText, CharSequence subText, int i, Integer num, boolean z2) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(subText, "subText");
        this.contentValid = z;
        this.titleText = titleText;
        this.subText = subText;
        this.backgroundRes = i;
        this.width = num;
        this.needBorder = z2;
    }
}
