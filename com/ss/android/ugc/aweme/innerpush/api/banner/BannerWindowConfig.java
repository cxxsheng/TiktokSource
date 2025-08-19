package com.ss.android.ugc.aweme.innerpush.api.banner;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BannerWindowConfig {
    public static final Companion Companion = new Companion();
    public BannerInfo bannerContent;
    public final String bannerType;
    public final BaseBannerView bannerView;
    public boolean canSlidePullDown;
    public boolean canSlideUp;
    public int showDuration;

    public static final class Companion {
    }

    public final BannerInfo getBannerContent() {
        return this.bannerContent;
    }

    public final String getBannerType() {
        return this.bannerType;
    }

    public final BaseBannerView getBannerView() {
        return this.bannerView;
    }

    public final boolean getCanSlidePullDown() {
        return this.canSlidePullDown;
    }

    public final boolean getCanSlideUp() {
        return this.canSlideUp;
    }

    public final int getShowDuration() {
        return this.showDuration;
    }

    public final void setBannerContent(BannerInfo bannerInfo) {
        this.bannerContent = bannerInfo;
    }

    public final void setCanSlidePullDown(boolean z) {
        this.canSlidePullDown = z;
    }

    public final void setCanSlideUp(boolean z) {
        this.canSlideUp = z;
    }

    public final void setShowDuration(int i) {
        this.showDuration = i;
    }

    public BannerWindowConfig(BaseBannerView bannerView, BannerInfo bannerInfo, String bannerType) {
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this.bannerView = bannerView;
        this.bannerContent = bannerInfo;
        this.bannerType = bannerType;
        this.showDuration = 5000;
        this.canSlideUp = true;
    }
}
