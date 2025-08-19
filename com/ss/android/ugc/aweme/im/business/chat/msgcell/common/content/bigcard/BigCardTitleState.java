package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BigCardTitleState extends C05I4 {
    public final String subTitle;
    public final String title;

    public final BigCardTitleState copy(String str, String str2) {
        return new BigCardTitleState(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BigCardTitleState)) {
            return false;
        }
        BigCardTitleState bigCardTitleState = (BigCardTitleState) obj;
        return Intrinsics.areEqual(this.title, bigCardTitleState.title) && Intrinsics.areEqual(this.subTitle, bigCardTitleState.subTitle);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigCardTitleState(title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public BigCardTitleState() {
        this("", "");
    }

    public BigCardTitleState(String str, String str2) {
        this.title = str;
        this.subTitle = str2;
    }
}
