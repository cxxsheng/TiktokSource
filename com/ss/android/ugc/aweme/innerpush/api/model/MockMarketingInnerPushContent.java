package com.ss.android.ugc.aweme.innerpush.api.model;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MockMarketingInnerPushContent extends BannerInfo {
    public final String contentLeftBg;
    public final String contentRightBg;
    public final String frontDesc;
    public final String frontTitleLeft;
    public final String frontTitleRight;
    public final String fullBg;
    public final String header;
    public final String headerIcon;
    public final String mainDesc;
    public final String mainDescIcon;
    public final String mainTitle;
    public final String mainTitleIcon;
    public final String style;
    public final String tailAction;
    public final String themeColor;

    private Object[] getObjects() {
        return new Object[]{this.style, this.themeColor, this.header, this.headerIcon, this.fullBg, this.contentLeftBg, this.contentRightBg, this.frontTitleLeft, this.frontTitleRight, this.frontDesc, this.mainTitle, this.mainTitleIcon, this.mainDesc, this.mainDescIcon, this.tailAction};
    }

    public final MockMarketingInnerPushContent copy(String style, String themeColor, String header, String headerIcon, String fullBg, String contentLeftBg, String contentRightBg, String frontTitleLeft, String frontTitleRight, String frontDesc, String mainTitle, String mainTitleIcon, String mainDesc, String mainDescIcon, String tailAction) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
        Intrinsics.checkNotNullParameter(fullBg, "fullBg");
        Intrinsics.checkNotNullParameter(contentLeftBg, "contentLeftBg");
        Intrinsics.checkNotNullParameter(contentRightBg, "contentRightBg");
        Intrinsics.checkNotNullParameter(frontTitleLeft, "frontTitleLeft");
        Intrinsics.checkNotNullParameter(frontTitleRight, "frontTitleRight");
        Intrinsics.checkNotNullParameter(frontDesc, "frontDesc");
        Intrinsics.checkNotNullParameter(mainTitle, "mainTitle");
        Intrinsics.checkNotNullParameter(mainTitleIcon, "mainTitleIcon");
        Intrinsics.checkNotNullParameter(mainDesc, "mainDesc");
        Intrinsics.checkNotNullParameter(mainDescIcon, "mainDescIcon");
        Intrinsics.checkNotNullParameter(tailAction, "tailAction");
        return new MockMarketingInnerPushContent(style, themeColor, header, headerIcon, fullBg, contentLeftBg, contentRightBg, frontTitleLeft, frontTitleRight, frontDesc, mainTitle, mainTitleIcon, mainDesc, mainDescIcon, tailAction);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MockMarketingInnerPushContent) {
            return CheckNpe.checkEqual(((MockMarketingInnerPushContent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MockMarketingInnerPushContent:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getContentLeftBg() {
        return this.contentLeftBg;
    }

    public final String getContentRightBg() {
        return this.contentRightBg;
    }

    public final String getFrontDesc() {
        return this.frontDesc;
    }

    public final String getFrontTitleLeft() {
        return this.frontTitleLeft;
    }

    public final String getFrontTitleRight() {
        return this.frontTitleRight;
    }

    public final String getFullBg() {
        return this.fullBg;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    public final String getMainDesc() {
        return this.mainDesc;
    }

    public final String getMainDescIcon() {
        return this.mainDescIcon;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final String getMainTitleIcon() {
        return this.mainTitleIcon;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getTailAction() {
        return this.tailAction;
    }

    public final String getThemeColor() {
        return this.themeColor;
    }

    public MockMarketingInnerPushContent() {
        this("coupon", "", "", "", "", "", "", "", "", "", "", "", "", "", "");
    }

    public MockMarketingInnerPushContent(String style, String themeColor, String header, String headerIcon, String fullBg, String contentLeftBg, String contentRightBg, String frontTitleLeft, String frontTitleRight, String frontDesc, String mainTitle, String mainTitleIcon, String mainDesc, String mainDescIcon, String tailAction) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
        Intrinsics.checkNotNullParameter(fullBg, "fullBg");
        Intrinsics.checkNotNullParameter(contentLeftBg, "contentLeftBg");
        Intrinsics.checkNotNullParameter(contentRightBg, "contentRightBg");
        Intrinsics.checkNotNullParameter(frontTitleLeft, "frontTitleLeft");
        Intrinsics.checkNotNullParameter(frontTitleRight, "frontTitleRight");
        Intrinsics.checkNotNullParameter(frontDesc, "frontDesc");
        Intrinsics.checkNotNullParameter(mainTitle, "mainTitle");
        Intrinsics.checkNotNullParameter(mainTitleIcon, "mainTitleIcon");
        Intrinsics.checkNotNullParameter(mainDesc, "mainDesc");
        Intrinsics.checkNotNullParameter(mainDescIcon, "mainDescIcon");
        Intrinsics.checkNotNullParameter(tailAction, "tailAction");
        this.style = style;
        this.themeColor = themeColor;
        this.header = header;
        this.headerIcon = headerIcon;
        this.fullBg = fullBg;
        this.contentLeftBg = contentLeftBg;
        this.contentRightBg = contentRightBg;
        this.frontTitleLeft = frontTitleLeft;
        this.frontTitleRight = frontTitleRight;
        this.frontDesc = frontDesc;
        this.mainTitle = mainTitle;
        this.mainTitleIcon = mainTitleIcon;
        this.mainDesc = mainDesc;
        this.mainDescIcon = mainDescIcon;
        this.tailAction = tailAction;
    }
}
