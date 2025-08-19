package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ShareDescState extends C05I4 {
    public final String desc;
    public final Integer descColor;
    public final boolean show;

    public final ShareDescState copy(boolean z, String str, Integer num) {
        return new ShareDescState(z, str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareDescState)) {
            return false;
        }
        ShareDescState shareDescState = (ShareDescState) obj;
        return this.show == shareDescState.show && Intrinsics.areEqual(this.desc, shareDescState.desc) && Intrinsics.areEqual(this.descColor, shareDescState.descColor);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        String str = this.desc;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.descColor;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareDescState(show=");
        sb.append(this.show);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", descColor=");
        sb.append(this.descColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Integer getDescColor() {
        return this.descColor;
    }

    public final boolean getShow() {
        return this.show;
    }

    public ShareDescState() {
        this(true, null, null);
    }

    public ShareDescState(boolean z, String str, Integer num) {
        this.show = z;
        this.desc = str;
        this.descColor = num;
    }
}
