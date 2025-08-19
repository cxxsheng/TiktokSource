package com.ss.android.ugc.aweme.search.api.spv.model;

import X.InterfaceC1661720tEd;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosBreakUpVHAB;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosBreakUpVHConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesPhotosConfig {
    public boolean adapterBgColorByBitmap;
    public boolean adapterSkinMode;
    public boolean autoPlayEnabled;
    public Bitmap bitmap;
    public Map<String, ? extends Object> btmMobMap;
    public boolean dragEnabled;
    public boolean enableLoopPlay;
    public boolean enableProgressBarSwitch;
    public boolean enterForceMobSlide;
    public int height;
    public Function3<? super Integer, ? super ViewGroup, ? super Boolean, ? extends View> inflater;
    public int initPlayPosition;
    public boolean needBreakUpVH;
    public boolean needTransferPinchTouch;
    public Integer pageType;
    public boolean pinchEnabled;
    public InterfaceC1661720tEd playerContext;
    public boolean questionEnabled;
    public boolean showProgressBar;
    public boolean showStickerTag;
    public Boolean supportStableView;
    public boolean useMusicBeatsDriver;
    public boolean useNewBreakAdapter;
    public int videoInitialStartTimeMs;
    public int width;
    public int enterFrom = 2;
    public boolean outDragEnabled = true;
    public long photoPlayDuration = 1800;
    public long scrollAnimationDuration = 700;
    public boolean musicBeatsDriveState = true;
    public ScaleType scaleType = ScaleType.AUTO_MODE;
    public long progressInterval = 300;
    public boolean stopByDrag = true;
    public PlayMobType playMobType = PlayMobType.NONE;
    public boolean isDarkMode = TiktokSkinHelper.isNightMode();
    public int importantForAccessibility = -1;
    public boolean shouldInitSelected = true;

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "bgDefaultConfig", imports = {}))
    public static /* synthetic */ void getAdapterSkinMode$annotations() {
    }

    public static final class Builder {
        public final SlidesPhotosConfig config = new SlidesPhotosConfig();

        public final SlidesPhotosConfig getConfig() {
            return this.config;
        }

        public final SlidesPhotosConfig build() {
            SlidesPhotosConfig slidesPhotosConfig = this.config;
            PhotosBreakUpVHConfig photosBreakUpVHConfig = PhotosBreakUpVHAB.LIZ;
            if (PhotosBreakUpVHAB.LIZJ) {
                slidesPhotosConfig.setUseNewBreakAdapter(true);
            }
            return slidesPhotosConfig;
        }

        public final Builder adapterBackGroundColorByBitmap(boolean z) {
            this.config.setAdapterBgColorByBitmap(z);
            return this;
        }

        public final Builder adapterSkinMode(boolean z) {
            this.config.setAdapterSkinMode(z);
            return this;
        }

        public final Builder autoPlay(boolean z) {
            this.config.setAutoPlayEnabled(z);
            return this;
        }

        public final Builder bitmap(Bitmap bitmap) {
            this.config.setBitmap(bitmap);
            return this;
        }

        public final Builder btmMobMap(Map<String, ? extends Object> map) {
            this.config.setBtmMobMap(map);
            return this;
        }

        public final Builder dragEnabled(boolean z) {
            this.config.setDragEnabled(z);
            return this;
        }

        public final Builder enableLoopPlay(boolean z) {
            this.config.setEnableLoopPlay(z);
            return this;
        }

        public final Builder enterForceMobSlide(boolean z) {
            this.config.setEnterForceMobSlide(z);
            return this;
        }

        public final Builder height(int i) {
            this.config.setHeight(i);
            return this;
        }

        public final Builder importantForAccessibility(int i) {
            this.config.setImportantForAccessibility(i);
            return this;
        }

        public final Builder initPosition(int i) {
            if (i >= 0) {
                this.config.setInitPlayPosition(i);
            }
            return this;
        }

        public final Builder isDarkMode(boolean z) {
            this.config.setDarkMode(z);
            return this;
        }

        public final Builder musicBeatsDriveState(boolean z) {
            this.config.setMusicBeatsDriveState(z);
            return this;
        }

        public final Builder needTransferPinchTouch(boolean z) {
            this.config.setNeedTransferPinchTouch(z);
            return this;
        }

        public final Builder pageType(Integer num) {
            this.config.setPageType(num);
            return this;
        }

        public final Builder photoPlayDuration(long j) {
            this.config.setPhotoPlayDuration(j);
            return this;
        }

        public final Builder pinchEnabled(boolean z) {
            this.config.setPinchEnabled(z);
            return this;
        }

        public final Builder progressInterval(long j) {
            this.config.setProgressInterval(j);
            return this;
        }

        public final Builder scrollAnimationDuration(long j) {
            this.config.setScrollAnimationDuration(j);
            return this;
        }

        public final Builder shouldInitSelected(boolean z) {
            this.config.setShouldInitSelected(z);
            return this;
        }

        public final Builder showProgressBar(boolean z) {
            this.config.setShowProgressBar(z);
            return this;
        }

        public final Builder showStickerTag(boolean z) {
            this.config.setShowStickerTag(z);
            return this;
        }

        public final Builder stopByDrag(boolean z) {
            this.config.setStopByDrag(z);
            return this;
        }

        public final Builder useMusicBeatsDriver(boolean z) {
            this.config.setUseMusicBeatsDriver(z);
            return this;
        }

        public final Builder videoInitialStartTimeMs(int i) {
            if (i >= 0) {
                this.config.setVideoInitialStartTimeMs(i);
            }
            return this;
        }

        public final Builder width(int i) {
            this.config.setWidth(i);
            return this;
        }

        public final Builder customInflater(Function3<? super Integer, ? super ViewGroup, ? super Boolean, ? extends View> inflater) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            this.config.setInflater(inflater);
            return this;
        }

        public final Builder playMobType(PlayMobType playMobType) {
            Intrinsics.checkNotNullParameter(playMobType, "playMobType");
            this.config.setPlayMobType(playMobType);
            return this;
        }

        public final Builder scaleType(ScaleType scaleType) {
            Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            this.config.setScaleType(scaleType);
            return this;
        }

        public final Builder supportStableView(boolean z) {
            this.config.setSupportStableView(Boolean.valueOf(z));
            return this;
        }

        public final Builder withPlayerContext(InterfaceC1661720tEd playerContext) {
            Intrinsics.checkNotNullParameter(playerContext, "playerContext");
            this.config.setPlayerContext(playerContext);
            return this;
        }

        public final Builder enterFrom(int i) {
            this.config.setEnterFrom(i);
            PhotosBreakUpVHConfig photosBreakUpVHConfig = PhotosBreakUpVHAB.LIZ;
            List<Integer> list = PhotosBreakUpVHAB.LIZLLL;
            if (list != null && list.contains(Integer.valueOf(this.config.getEnterFrom()))) {
                this.config.setNeedBreakUpVH(true);
            }
            return this;
        }
    }

    public final boolean getAdapterBgColorByBitmap() {
        return this.adapterBgColorByBitmap;
    }

    public final boolean getAdapterSkinMode() {
        return this.adapterSkinMode;
    }

    public final boolean getAutoPlayEnabled() {
        return this.autoPlayEnabled;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final Map<String, Object> getBtmMobMap() {
        return this.btmMobMap;
    }

    public final boolean getDragEnabled() {
        return this.dragEnabled;
    }

    public final boolean getEnableLoopPlay() {
        return this.enableLoopPlay;
    }

    public final boolean getEnableProgressBarSwitch() {
        return this.enableProgressBarSwitch;
    }

    public final boolean getEnterForceMobSlide() {
        return this.enterForceMobSlide;
    }

    public final int getEnterFrom() {
        return this.enterFrom;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getImportantForAccessibility() {
        return this.importantForAccessibility;
    }

    public final Function3<Integer, ViewGroup, Boolean, View> getInflater() {
        return this.inflater;
    }

    public final int getInitPlayPosition() {
        return this.initPlayPosition;
    }

    public final boolean getMusicBeatsDriveState() {
        return this.musicBeatsDriveState;
    }

    public final boolean getNeedBreakUpVH() {
        return this.needBreakUpVH;
    }

    public final boolean getNeedTransferPinchTouch() {
        return this.needTransferPinchTouch;
    }

    public final boolean getOutDragEnabled() {
        return this.outDragEnabled;
    }

    public final Integer getPageType() {
        return this.pageType;
    }

    public final long getPhotoPlayDuration() {
        return this.photoPlayDuration;
    }

    public final boolean getPinchEnabled() {
        return this.pinchEnabled;
    }

    public final PlayMobType getPlayMobType() {
        return this.playMobType;
    }

    public final InterfaceC1661720tEd getPlayerContext() {
        return this.playerContext;
    }

    public final long getProgressInterval() {
        return this.progressInterval;
    }

    public final boolean getQuestionEnabled() {
        return this.questionEnabled;
    }

    public final ScaleType getScaleType() {
        return this.scaleType;
    }

    public final long getScrollAnimationDuration() {
        return this.scrollAnimationDuration;
    }

    public final boolean getShouldInitSelected() {
        return this.shouldInitSelected;
    }

    public final boolean getShowProgressBar() {
        return this.showProgressBar;
    }

    public final boolean getShowStickerTag() {
        return this.showStickerTag;
    }

    public final boolean getStopByDrag() {
        return this.stopByDrag;
    }

    public final Boolean getSupportStableView() {
        return this.supportStableView;
    }

    public final boolean getUseMusicBeatsDriver() {
        return this.useMusicBeatsDriver;
    }

    public final boolean getUseNewBreakAdapter() {
        return this.useNewBreakAdapter;
    }

    public final int getVideoInitialStartTimeMs() {
        return this.videoInitialStartTimeMs;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isDarkMode() {
        return this.isDarkMode;
    }

    public final void setAdapterBgColorByBitmap(boolean z) {
        this.adapterBgColorByBitmap = z;
    }

    public final void setAdapterSkinMode(boolean z) {
        this.adapterSkinMode = z;
    }

    public final void setAutoPlayEnabled(boolean z) {
        this.autoPlayEnabled = z;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final void setBtmMobMap(Map<String, ? extends Object> map) {
        this.btmMobMap = map;
    }

    public final void setDarkMode(boolean z) {
        this.isDarkMode = z;
    }

    public final void setDragEnabled(boolean z) {
        this.dragEnabled = z;
    }

    public final void setEnableLoopPlay(boolean z) {
        this.enableLoopPlay = z;
    }

    public final void setEnableProgressBarSwitch(boolean z) {
        this.enableProgressBarSwitch = z;
    }

    public final void setEnterForceMobSlide(boolean z) {
        this.enterForceMobSlide = z;
    }

    public final void setEnterFrom(int i) {
        this.enterFrom = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setImportantForAccessibility(int i) {
        this.importantForAccessibility = i;
    }

    public final void setInflater(Function3<? super Integer, ? super ViewGroup, ? super Boolean, ? extends View> function3) {
        this.inflater = function3;
    }

    public final void setInitPlayPosition(int i) {
        this.initPlayPosition = i;
    }

    public final void setMusicBeatsDriveState(boolean z) {
        this.musicBeatsDriveState = z;
    }

    public final void setNeedBreakUpVH(boolean z) {
        this.needBreakUpVH = z;
    }

    public final void setNeedTransferPinchTouch(boolean z) {
        this.needTransferPinchTouch = z;
    }

    public final void setOutDragEnabled(boolean z) {
        this.outDragEnabled = z;
    }

    public final void setPageType(Integer num) {
        this.pageType = num;
    }

    public final void setPhotoPlayDuration(long j) {
        this.photoPlayDuration = j;
    }

    public final void setPinchEnabled(boolean z) {
        this.pinchEnabled = z;
    }

    public final void setPlayerContext(InterfaceC1661720tEd interfaceC1661720tEd) {
        this.playerContext = interfaceC1661720tEd;
    }

    public final void setProgressInterval(long j) {
        this.progressInterval = j;
    }

    public final void setQuestionEnabled(boolean z) {
        this.questionEnabled = z;
    }

    public final void setScrollAnimationDuration(long j) {
        this.scrollAnimationDuration = j;
    }

    public final void setShouldInitSelected(boolean z) {
        this.shouldInitSelected = z;
    }

    public final void setShowProgressBar(boolean z) {
        this.showProgressBar = z;
    }

    public final void setShowStickerTag(boolean z) {
        this.showStickerTag = z;
    }

    public final void setStopByDrag(boolean z) {
        this.stopByDrag = z;
    }

    public final void setSupportStableView(Boolean bool) {
        this.supportStableView = bool;
    }

    public final void setUseMusicBeatsDriver(boolean z) {
        this.useMusicBeatsDriver = z;
    }

    public final void setUseNewBreakAdapter(boolean z) {
        this.useNewBreakAdapter = z;
    }

    public final void setVideoInitialStartTimeMs(int i) {
        this.videoInitialStartTimeMs = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setPlayMobType(PlayMobType playMobType) {
        Intrinsics.checkNotNullParameter(playMobType, "<set-?>");
        this.playMobType = playMobType;
    }

    public final void setScaleType(ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "<set-?>");
        this.scaleType = scaleType;
    }
}
