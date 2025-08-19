package com.ss.android.ugc.aweme.familiar.feed.api.pinch;

import X.InterfaceC1072160dtj;
import X.InterfaceC1658510t9S;
import X.InterfaceC1658520t9T;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoPinchConfig {
    public FragmentActivity activity;
    public Aweme aweme;
    public Integer awemeFromPage;
    public Boolean clipChildrenOnAnimationEnd;
    public Boolean enablePinch;
    public Function0<Boolean> enablePinchInVideoClip;
    public Boolean enablePinchPage;
    public boolean enableRelated;
    public Fragment fragment;
    public IImageContext imageContext;
    public Function0<Boolean> isInStoryStartPosition;
    public Function0<Boolean> isPlaying;
    public boolean isStoryItemMode;
    public Function0<Boolean> isVideoClip;
    public Function0<? extends View> originView;
    public Integer pinchBgColor;
    public InterfaceC1658510t9S pinchContext;
    public ViewGroup pinchViewContainer;
    public Function0<Integer> slidesEnterFrom;
    public InterfaceC1072160dtj slidesPinchCallback;
    public Function0<Integer> slidesPosition;
    public Boolean supportStableView;
    public InterfaceC1658520t9T videoContext;
    public String eventType = "";
    public String fromPage = "";
    public Integer pageType = 0;
    public String previousPage = "";

    public final InterfaceC1658510t9S getPinchContext() {
        return null;
    }

    public final InterfaceC1658520t9T getVideoContext() {
        return null;
    }

    public final void setPinchContext(InterfaceC1658510t9S interfaceC1658510t9S) {
    }

    public final void setVideoContext(InterfaceC1658520t9T interfaceC1658520t9T) {
    }

    public static final class Builder {
        public final VideoPinchConfig config = new VideoPinchConfig();

        public final VideoPinchConfig build() {
            return this.config;
        }

        public final VideoPinchConfig getConfig() {
            return this.config;
        }

        public final Builder activity(FragmentActivity fragmentActivity) {
            this.config.setActivity(fragmentActivity);
            return this;
        }

        public final Builder awemeFromPage(int i) {
            this.config.setAwemeFromPage(Integer.valueOf(i));
            return this;
        }

        public final Builder clipChildrenOnAnimationEnd(boolean z) {
            this.config.setClipChildrenOnAnimationEnd(Boolean.valueOf(z));
            return this;
        }

        public final Builder enablePinch(boolean z) {
            this.config.setEnablePinch(Boolean.valueOf(z));
            return this;
        }

        public final Builder enablePinchPage(boolean z) {
            this.config.setEnablePinchPage(Boolean.valueOf(z));
            return this;
        }

        public final Builder eventType(String eventType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            this.config.setEventType(eventType);
            return this;
        }

        public final Builder fragment(Fragment f) {
            Intrinsics.checkNotNullParameter(f, "f");
            this.config.setFragment(f);
            return this;
        }

        public final Builder fromPage(String fromPage) {
            Intrinsics.checkNotNullParameter(fromPage, "fromPage");
            this.config.setFromPage(fromPage);
            return this;
        }

        public final Builder imageContext(IImageContext imageCtx) {
            Intrinsics.checkNotNullParameter(imageCtx, "imageCtx");
            this.config.setImageContext(imageCtx);
            return this;
        }

        public final Builder isInStoryStartPosition(Function0<Boolean> check) {
            Intrinsics.checkNotNullParameter(check, "check");
            this.config.setInStoryStartPosition(check);
            return this;
        }

        public final Builder isPlaying(Function0<Boolean> playing) {
            Intrinsics.checkNotNullParameter(playing, "playing");
            this.config.setPlaying(playing);
            return this;
        }

        public final Builder ofAweme(Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            this.config.setAweme(aweme);
            return this;
        }

        public final Builder originView(Function0<? extends View> oView) {
            Intrinsics.checkNotNullParameter(oView, "oView");
            this.config.setOriginView(oView);
            return this;
        }

        public final Builder pageType(int i) {
            this.config.setPageType(Integer.valueOf(i));
            return this;
        }

        public final Builder pinchContext(InterfaceC1658510t9S pinchCtx) {
            Intrinsics.checkNotNullParameter(pinchCtx, "pinchCtx");
            this.config.setPinchContext(pinchCtx);
            return this;
        }

        public final Builder pinchViewContainer(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.config.setPinchViewContainer(container);
            return this;
        }

        public final Builder previousPage(String page) {
            Intrinsics.checkNotNullParameter(page, "page");
            this.config.setPreviousPage(page);
            return this;
        }

        public final Builder supportStableView(boolean z) {
            this.config.setSupportStableView(Boolean.valueOf(z));
            return this;
        }

        public final Builder videoContext(InterfaceC1658520t9T videoCtx) {
            Intrinsics.checkNotNullParameter(videoCtx, "videoCtx");
            this.config.setVideoContext(videoCtx);
            return this;
        }
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Integer getAwemeFromPage() {
        return this.awemeFromPage;
    }

    public final Boolean getClipChildrenOnAnimationEnd() {
        return this.clipChildrenOnAnimationEnd;
    }

    public final Boolean getEnablePinch() {
        return this.enablePinch;
    }

    public final Function0<Boolean> getEnablePinchInVideoClip() {
        return this.enablePinchInVideoClip;
    }

    public final Boolean getEnablePinchPage() {
        return this.enablePinchPage;
    }

    public final boolean getEnableRelated() {
        return this.enableRelated;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final String getFromPage() {
        return this.fromPage;
    }

    public final IImageContext getImageContext() {
        return this.imageContext;
    }

    public final Function0<View> getOriginView() {
        return this.originView;
    }

    public final Integer getPageType() {
        return this.pageType;
    }

    public final Integer getPinchBgColor() {
        return this.pinchBgColor;
    }

    public final ViewGroup getPinchViewContainer() {
        return this.pinchViewContainer;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final Function0<Integer> getSlidesEnterFrom() {
        return this.slidesEnterFrom;
    }

    public final InterfaceC1072160dtj getSlidesPinchCallback() {
        return this.slidesPinchCallback;
    }

    public final Function0<Integer> getSlidesPosition() {
        return this.slidesPosition;
    }

    public final Boolean getSupportStableView() {
        return this.supportStableView;
    }

    public final Function0<Boolean> isInStoryStartPosition() {
        return this.isInStoryStartPosition;
    }

    public final Function0<Boolean> isPlaying() {
        return this.isPlaying;
    }

    public final boolean isStoryItemMode() {
        return this.isStoryItemMode;
    }

    public final Function0<Boolean> isVideoClip() {
        return this.isVideoClip;
    }

    public VideoPinchConfig() {
        Boolean bool = Boolean.TRUE;
        this.enablePinch = bool;
        this.supportStableView = bool;
        this.enablePinchPage = bool;
        this.enableRelated = true;
        this.clipChildrenOnAnimationEnd = bool;
    }

    public final void setActivity(FragmentActivity fragmentActivity) {
        this.activity = fragmentActivity;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setAwemeFromPage(Integer num) {
        this.awemeFromPage = num;
    }

    public final void setClipChildrenOnAnimationEnd(Boolean bool) {
        this.clipChildrenOnAnimationEnd = bool;
    }

    public final void setEnablePinch(Boolean bool) {
        this.enablePinch = bool;
    }

    public final void setEnablePinchInVideoClip(Function0<Boolean> function0) {
        this.enablePinchInVideoClip = function0;
    }

    public final void setEnablePinchPage(Boolean bool) {
        this.enablePinchPage = bool;
    }

    public final void setEnableRelated(boolean z) {
        this.enableRelated = z;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }

    public final void setImageContext(IImageContext iImageContext) {
        this.imageContext = iImageContext;
    }

    public final void setInStoryStartPosition(Function0<Boolean> function0) {
        this.isInStoryStartPosition = function0;
    }

    public final void setOriginView(Function0<? extends View> function0) {
        this.originView = function0;
    }

    public final void setPageType(Integer num) {
        this.pageType = num;
    }

    public final void setPinchBgColor(Integer num) {
        this.pinchBgColor = num;
    }

    public final void setPinchViewContainer(ViewGroup viewGroup) {
        this.pinchViewContainer = viewGroup;
    }

    public final void setPlaying(Function0<Boolean> function0) {
        this.isPlaying = function0;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setSlidesEnterFrom(Function0<Integer> function0) {
        this.slidesEnterFrom = function0;
    }

    public final void setSlidesPinchCallback(InterfaceC1072160dtj interfaceC1072160dtj) {
        this.slidesPinchCallback = interfaceC1072160dtj;
    }

    public final void setSlidesPosition(Function0<Integer> function0) {
        this.slidesPosition = function0;
    }

    public final void setStoryItemMode(boolean z) {
        this.isStoryItemMode = z;
    }

    public final void setSupportStableView(Boolean bool) {
        this.supportStableView = bool;
    }

    public final void setVideoClip(Function0<Boolean> function0) {
        this.isVideoClip = function0;
    }

    public final void setFromPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fromPage = str;
    }
}
