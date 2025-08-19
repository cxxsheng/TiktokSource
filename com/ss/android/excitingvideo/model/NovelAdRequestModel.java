package com.ss.android.excitingvideo.model;

/* loaded from: classes50.dex */
public class NovelAdRequestModel {
    public boolean mIsMute;
    public boolean mIsRequestNewStyleNovelAd;
    public boolean mIsShowCard;

    public boolean isMute() {
        return this.mIsMute;
    }

    public boolean isRequestNewStyleNovelAd() {
        return this.mIsRequestNewStyleNovelAd;
    }

    public boolean isShowCard() {
        return this.mIsShowCard;
    }

    public static final class Builder {
        public boolean mIsRequestNewStyleNovelAd;
        public boolean mIsMute = true;
        public boolean mIsShowCard = true;

        public NovelAdRequestModel build() {
            return new NovelAdRequestModel(this);
        }

        public Builder setIsRequestNewStyleNovelAd(boolean z) {
            this.mIsRequestNewStyleNovelAd = z;
            return this;
        }

        public Builder setMute(boolean z) {
            this.mIsMute = z;
            return this;
        }

        public Builder setShowCard(boolean z) {
            this.mIsShowCard = z;
            return this;
        }
    }

    public NovelAdRequestModel(Builder builder) {
        this.mIsRequestNewStyleNovelAd = builder.mIsRequestNewStyleNovelAd;
        this.mIsMute = builder.mIsMute;
        this.mIsShowCard = builder.mIsShowCard;
    }
}
