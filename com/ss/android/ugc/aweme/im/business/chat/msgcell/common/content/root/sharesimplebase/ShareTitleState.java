package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ShareTitleState extends C05I4 {
    public final String title;
    public final Integer titleColor;

    public final ShareTitleState copy(String str, Integer num) {
        return new ShareTitleState(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareTitleState)) {
            return false;
        }
        ShareTitleState shareTitleState = (ShareTitleState) obj;
        return Intrinsics.areEqual(this.title, shareTitleState.title) && Intrinsics.areEqual(this.titleColor, shareTitleState.titleColor);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.titleColor;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareTitleState(title=");
        sb.append(this.title);
        sb.append(", titleColor=");
        sb.append(this.titleColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTitleColor() {
        return this.titleColor;
    }

    public ShareTitleState() {
        this(null, null);
    }

    public ShareTitleState(String str, Integer num) {
        this.title = str;
        this.titleColor = num;
    }
}
