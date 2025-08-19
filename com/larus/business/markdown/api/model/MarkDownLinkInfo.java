package com.larus.business.markdown.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MarkDownLinkInfo {
    public final Integer endIndex;
    public final String linkText;
    public final String linkUrl;
    public final Integer startIndex;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarkDownLinkInfo)) {
            return false;
        }
        MarkDownLinkInfo markDownLinkInfo = (MarkDownLinkInfo) obj;
        return Intrinsics.areEqual(this.linkUrl, markDownLinkInfo.linkUrl) && Intrinsics.areEqual(this.linkText, markDownLinkInfo.linkText) && Intrinsics.areEqual(this.startIndex, markDownLinkInfo.startIndex) && Intrinsics.areEqual(this.endIndex, markDownLinkInfo.endIndex);
    }

    public final int hashCode() {
        String str = this.linkUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.linkText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.startIndex;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.endIndex;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkDownLinkInfo(linkUrl=");
        sb.append(this.linkUrl);
        sb.append(", linkText=");
        sb.append(this.linkText);
        sb.append(", startIndex=");
        sb.append(this.startIndex);
        sb.append(", endIndex=");
        sb.append(this.endIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getEndIndex() {
        return this.endIndex;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final Integer getStartIndex() {
        return this.startIndex;
    }

    public MarkDownLinkInfo() {
        this("", "", 0, 0);
    }

    public MarkDownLinkInfo(String str, String str2, Integer num, Integer num2) {
        this.linkUrl = str;
        this.linkText = str2;
        this.startIndex = num;
        this.endIndex = num2;
    }
}
