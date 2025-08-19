package com.bytedance.ies.xbridge.base.runtime.depend;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PageTitleBar {
    public final String navBarColor;
    public final String navBtnType;
    public final String title;
    public final String titleColor;

    public final PageTitleBar copy(String str, String str2, String str3, String str4) {
        return new PageTitleBar(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageTitleBar)) {
            return false;
        }
        PageTitleBar pageTitleBar = (PageTitleBar) obj;
        return Intrinsics.areEqual(this.title, pageTitleBar.title) && Intrinsics.areEqual(this.titleColor, pageTitleBar.titleColor) && Intrinsics.areEqual(this.navBarColor, pageTitleBar.navBarColor) && Intrinsics.areEqual(this.navBtnType, pageTitleBar.navBtnType);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.navBarColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.navBtnType;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageTitleBar(title=");
        sb.append(this.title);
        sb.append(", titleColor=");
        sb.append(this.titleColor);
        sb.append(", navBarColor=");
        sb.append(this.navBarColor);
        sb.append(", navBtnType=");
        sb.append(this.navBtnType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getNavBarColor() {
        return this.navBarColor;
    }

    public final String getNavBtnType() {
        return this.navBtnType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public PageTitleBar() {
        this(null, null, null, null);
    }

    public PageTitleBar(String str, String str2, String str3, String str4) {
        this.title = str;
        this.titleColor = str2;
        this.navBarColor = str3;
        this.navBtnType = str4;
    }
}
