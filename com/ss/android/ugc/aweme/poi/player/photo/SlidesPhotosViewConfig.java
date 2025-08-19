package com.ss.android.ugc.aweme.poi.player.photo;

/* loaded from: classes38.dex */
public final class SlidesPhotosViewConfig {
    public boolean dragEnabled;
    public boolean enableLoop;
    public int orientation;
    public boolean autoPlayEnabled = true;
    public boolean showProgressBar = true;
    public long photoPlayDuration = 2300;
    public long scrollAnimationDuration = 700;
    public long progressInterval = 300;
    public boolean stopByDrag = true;

    public static final class Builder {
        public final SlidesPhotosViewConfig config = new SlidesPhotosViewConfig();

        public final SlidesPhotosViewConfig build() {
            return this.config;
        }

        public final Builder enableAutoPlay(boolean z) {
            this.config.setAutoPlayEnabled(z);
            return this;
        }

        public final Builder enableDrag(boolean z) {
            this.config.setDragEnabled(z);
            return this;
        }

        public final Builder enableLoop(boolean z) {
            this.config.setEnableLoop(z);
            return this;
        }

        public final Builder orientation(int i) {
            this.config.setOrientation(i);
            return this;
        }

        public final Builder photoPlayDuration(long j) {
            this.config.setPhotoPlayDuration(j);
            return this;
        }

        public final Builder progressInterval(long j) {
            this.config.setProgressInterval(j);
            return this;
        }

        public final Builder scrollAnimDuration(long j) {
            this.config.setScrollAnimationDuration(j);
            return this;
        }

        public final Builder showProgressBar(boolean z) {
            this.config.setShowProgressBar(z);
            return this;
        }

        public final Builder stopByDrag(boolean z) {
            this.config.setStopByDrag(z);
            return this;
        }
    }

    public final boolean getAutoPlayEnabled() {
        return this.autoPlayEnabled;
    }

    public final boolean getDragEnabled() {
        return this.dragEnabled;
    }

    public final boolean getEnableLoop() {
        return this.enableLoop;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final long getPhotoPlayDuration() {
        return this.photoPlayDuration;
    }

    public final long getProgressInterval() {
        return this.progressInterval;
    }

    public final long getScrollAnimationDuration() {
        return this.scrollAnimationDuration;
    }

    public final boolean getShowProgressBar() {
        return this.showProgressBar;
    }

    public final boolean getStopByDrag() {
        return this.stopByDrag;
    }

    public final void setAutoPlayEnabled(boolean z) {
        this.autoPlayEnabled = z;
    }

    public final void setDragEnabled(boolean z) {
        this.dragEnabled = z;
    }

    public final void setEnableLoop(boolean z) {
        this.enableLoop = z;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setPhotoPlayDuration(long j) {
        this.photoPlayDuration = j;
    }

    public final void setProgressInterval(long j) {
        this.progressInterval = j;
    }

    public final void setScrollAnimationDuration(long j) {
        this.scrollAnimationDuration = j;
    }

    public final void setShowProgressBar(boolean z) {
        this.showProgressBar = z;
    }

    public final void setStopByDrag(boolean z) {
        this.stopByDrag = z;
    }
}
