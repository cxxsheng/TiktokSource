package com.tt.miniapp.video.console;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class VideoConsole {
    public volatile boolean avBadInterlaced;
    public volatile long bitRate;
    public volatile int componentId;
    public volatile String desensitizedSource;
    public volatile int height;
    public volatile boolean hidden;
    public volatile boolean isPrerenderTask;
    public volatile int playbackState;
    public volatile boolean preCreateSurface;
    public volatile String renderType = "";
    public volatile boolean reusedVideoAcrossPages;
    public volatile String status;
    public volatile boolean usePrerender;
    public volatile boolean usePrerenderForScreen;
    public volatile int width;

    public final boolean getAvBadInterlaced() {
        return this.avBadInterlaced;
    }

    public final long getBitRate() {
        return this.bitRate;
    }

    public final int getComponentId() {
        return this.componentId;
    }

    public final String getDesensitizedSource() {
        return this.desensitizedSource;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getHidden() {
        return this.hidden;
    }

    public final int getPlaybackState() {
        return this.playbackState;
    }

    public final boolean getPreCreateSurface() {
        return this.preCreateSurface;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final boolean getReusedVideoAcrossPages() {
        return this.reusedVideoAcrossPages;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getUsePrerender() {
        return this.usePrerender;
    }

    public final boolean getUsePrerenderForScreen() {
        return this.usePrerenderForScreen;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isPrerenderTask() {
        return this.isPrerenderTask;
    }

    public String toString() {
        if (this.isPrerenderTask) {
            return "";
        }
        return "status=" + this.status + "\nplaybackState=" + this.playbackState + "\nhidden=" + this.hidden + "\nwidth=" + this.width + "\nheight=" + this.height + "\ncomponentId=" + this.componentId + "\nusePrerender=" + this.usePrerender + "\nusePrerenderForScreen=" + this.usePrerenderForScreen + "\npreCreateSurface=" + this.preCreateSurface + "\nbitRate=" + this.bitRate + "\nAVBadInterlaced=" + this.avBadInterlaced + "\nreusedVideoAcrossPages=" + this.reusedVideoAcrossPages + "\ndesensitizedSource=" + this.desensitizedSource + "\nrenderType=" + this.renderType;
    }

    public final void setAvBadInterlaced(boolean z) {
        this.avBadInterlaced = z;
    }

    public final void setBitRate(long j) {
        this.bitRate = j;
    }

    public final void setComponentId(int i) {
        this.componentId = i;
    }

    public final void setDesensitizedSource(String str) {
        this.desensitizedSource = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setHidden(boolean z) {
        this.hidden = z;
    }

    public final void setPlaybackState(int i) {
        this.playbackState = i;
    }

    public final void setPreCreateSurface(boolean z) {
        this.preCreateSurface = z;
    }

    public final void setPrerenderTask(boolean z) {
        this.isPrerenderTask = z;
    }

    public final void setReusedVideoAcrossPages(boolean z) {
        this.reusedVideoAcrossPages = z;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setUsePrerender(boolean z) {
        this.usePrerender = z;
    }

    public final void setUsePrerenderForScreen(boolean z) {
        this.usePrerenderForScreen = z;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setRenderType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.renderType = str;
    }
}
