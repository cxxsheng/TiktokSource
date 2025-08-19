package com.ss.android.ugc.aweme.innerpush.api.model;

import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerImgRes;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MarketingBannerBuildParams extends BaseBannerBuildParam {
    public BannerImgRes contentLeftBg;
    public BannerImgRes contentRightBg;
    public String frontDesc;
    public String frontTitleLeft;
    public String frontTitleRight;
    public BannerImgRes fullBg;
    public String header;
    public BannerImgRes headerIcon;
    public String mainDesc;
    public BannerImgRes mainDescIcon;
    public String mainTitle;
    public BannerImgRes mainTitleIcon;
    public String marketingStyle;
    public Function1<? super Boolean, Unit> rootViewClickListener;
    public String tailAction;
    public Function0<Unit> tailActionClickListener;
    public String themeColor;

    public final MarketingBannerBuildParams copy(String marketingStyle, String themeColor, String header, BannerImgRes headerIcon, BannerImgRes fullBg, BannerImgRes contentLeftBg, BannerImgRes contentRightBg, String frontTitleLeft, String frontTitleRight, String frontDesc, String mainTitle, BannerImgRes mainTitleIcon, String mainDesc, BannerImgRes mainDescIcon, String tailAction, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(marketingStyle, "marketingStyle");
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
        return new MarketingBannerBuildParams(marketingStyle, themeColor, header, headerIcon, fullBg, contentLeftBg, contentRightBg, frontTitleLeft, frontTitleRight, frontDesc, mainTitle, mainTitleIcon, mainDesc, mainDescIcon, tailAction, function1, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarketingBannerBuildParams)) {
            return false;
        }
        MarketingBannerBuildParams marketingBannerBuildParams = (MarketingBannerBuildParams) obj;
        return Intrinsics.areEqual(this.marketingStyle, marketingBannerBuildParams.marketingStyle) && Intrinsics.areEqual(this.themeColor, marketingBannerBuildParams.themeColor) && Intrinsics.areEqual(this.header, marketingBannerBuildParams.header) && Intrinsics.areEqual(this.headerIcon, marketingBannerBuildParams.headerIcon) && Intrinsics.areEqual(this.fullBg, marketingBannerBuildParams.fullBg) && Intrinsics.areEqual(this.contentLeftBg, marketingBannerBuildParams.contentLeftBg) && Intrinsics.areEqual(this.contentRightBg, marketingBannerBuildParams.contentRightBg) && Intrinsics.areEqual(this.frontTitleLeft, marketingBannerBuildParams.frontTitleLeft) && Intrinsics.areEqual(this.frontTitleRight, marketingBannerBuildParams.frontTitleRight) && Intrinsics.areEqual(this.frontDesc, marketingBannerBuildParams.frontDesc) && Intrinsics.areEqual(this.mainTitle, marketingBannerBuildParams.mainTitle) && Intrinsics.areEqual(this.mainTitleIcon, marketingBannerBuildParams.mainTitleIcon) && Intrinsics.areEqual(this.mainDesc, marketingBannerBuildParams.mainDesc) && Intrinsics.areEqual(this.mainDescIcon, marketingBannerBuildParams.mainDescIcon) && Intrinsics.areEqual(this.tailAction, marketingBannerBuildParams.tailAction) && Intrinsics.areEqual(this.rootViewClickListener, marketingBannerBuildParams.rootViewClickListener) && Intrinsics.areEqual(this.tailActionClickListener, marketingBannerBuildParams.tailActionClickListener);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((this.marketingStyle.hashCode() * 31) + this.themeColor.hashCode()) * 31) + this.header.hashCode()) * 31) + this.headerIcon.hashCode()) * 31) + this.fullBg.hashCode()) * 31) + this.contentLeftBg.hashCode()) * 31) + this.contentRightBg.hashCode()) * 31) + this.frontTitleLeft.hashCode()) * 31) + this.frontTitleRight.hashCode()) * 31) + this.frontDesc.hashCode()) * 31) + this.mainTitle.hashCode()) * 31) + this.mainTitleIcon.hashCode()) * 31) + this.mainDesc.hashCode()) * 31) + this.mainDescIcon.hashCode()) * 31) + this.tailAction.hashCode()) * 31;
        Function1<? super Boolean, Unit> function1 = this.rootViewClickListener;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.tailActionClickListener;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "MarketingBannerBuildParams(marketingStyle=" + this.marketingStyle + ", themeColor=" + this.themeColor + ", header=" + this.header + ", headerIcon=" + this.headerIcon + ", fullBg=" + this.fullBg + ", contentLeftBg=" + this.contentLeftBg + ", contentRightBg=" + this.contentRightBg + ", frontTitleLeft=" + this.frontTitleLeft + ", frontTitleRight=" + this.frontTitleRight + ", frontDesc=" + this.frontDesc + ", mainTitle=" + this.mainTitle + ", mainTitleIcon=" + this.mainTitleIcon + ", mainDesc=" + this.mainDesc + ", mainDescIcon=" + this.mainDescIcon + ", tailAction=" + this.tailAction + ", rootViewClickListener=" + this.rootViewClickListener + ", tailActionClickListener=" + this.tailActionClickListener + ')';
    }

    public final BannerImgRes getContentLeftBg() {
        return this.contentLeftBg;
    }

    public final BannerImgRes getContentRightBg() {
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

    public final BannerImgRes getFullBg() {
        return this.fullBg;
    }

    public final String getHeader() {
        return this.header;
    }

    public final BannerImgRes getHeaderIcon() {
        return this.headerIcon;
    }

    public final String getMainDesc() {
        return this.mainDesc;
    }

    public final BannerImgRes getMainDescIcon() {
        return this.mainDescIcon;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final BannerImgRes getMainTitleIcon() {
        return this.mainTitleIcon;
    }

    public final String getMarketingStyle() {
        return this.marketingStyle;
    }

    public final Function1<Boolean, Unit> getRootViewClickListener() {
        return this.rootViewClickListener;
    }

    public final String getTailAction() {
        return this.tailAction;
    }

    public final Function0<Unit> getTailActionClickListener() {
        return this.tailActionClickListener;
    }

    public final String getThemeColor() {
        return this.themeColor;
    }

    public MarketingBannerBuildParams() {
        this("", "#FF3344", "", new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), "", "", "", "", new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), "", new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), "", null, null);
    }

    public final void setRootViewClickListener(Function1<? super Boolean, Unit> function1) {
        this.rootViewClickListener = function1;
    }

    public final void setTailActionClickListener(Function0<Unit> function0) {
        this.tailActionClickListener = function0;
    }

    public final void setContentLeftBg(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.contentLeftBg = bannerImgRes;
    }

    public final void setContentRightBg(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.contentRightBg = bannerImgRes;
    }

    public final void setFrontDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.frontDesc = str;
    }

    public final void setFrontTitleLeft(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.frontTitleLeft = str;
    }

    public final void setFrontTitleRight(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.frontTitleRight = str;
    }

    public final void setFullBg(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.fullBg = bannerImgRes;
    }

    public final void setHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.header = str;
    }

    public final void setHeaderIcon(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.headerIcon = bannerImgRes;
    }

    public final void setMainDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mainDesc = str;
    }

    public final void setMainDescIcon(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.mainDescIcon = bannerImgRes;
    }

    public final void setMainTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mainTitle = str;
    }

    public final void setMainTitleIcon(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.mainTitleIcon = bannerImgRes;
    }

    public final void setMarketingStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.marketingStyle = str;
    }

    public final void setTailAction(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tailAction = str;
    }

    public final void setThemeColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.themeColor = str;
    }

    public MarketingBannerBuildParams(String marketingStyle, String themeColor, String header, BannerImgRes headerIcon, BannerImgRes fullBg, BannerImgRes contentLeftBg, BannerImgRes contentRightBg, String frontTitleLeft, String frontTitleRight, String frontDesc, String mainTitle, BannerImgRes mainTitleIcon, String mainDesc, BannerImgRes mainDescIcon, String tailAction, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(marketingStyle, "marketingStyle");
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
        this.marketingStyle = marketingStyle;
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
        this.rootViewClickListener = function1;
        this.tailActionClickListener = function0;
    }
}
