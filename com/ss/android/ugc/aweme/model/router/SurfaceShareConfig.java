package com.ss.android.ugc.aweme.model.router;

import java.io.Serializable;

/* loaded from: classes44.dex */
public final class SurfaceShareConfig implements Serializable {
    public final int containerHeight;
    public final int containerWidth;
    public final int diffY;
    public final long enterAnimDuration;
    public final long exitAnimDuration;
    public final int height;
    public final boolean showCover;
    public final int width;
    public final int x;
    public final int y;

    public final int getContainerHeight() {
        return this.containerHeight;
    }

    public final int getContainerWidth() {
        return this.containerWidth;
    }

    public final int getDiffY() {
        return this.diffY;
    }

    public final long getEnterAnimDuration() {
        return this.enterAnimDuration;
    }

    public final long getExitAnimDuration() {
        return this.exitAnimDuration;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getShowCover() {
        return this.showCover;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public SurfaceShareConfig() {
        this(0, 0, 0, 0, 0, 0, 0, 250L, 150L, true);
    }

    public SurfaceShareConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, long j2, boolean z) {
        this.width = i;
        this.height = i2;
        this.x = i3;
        this.y = i4;
        this.containerWidth = i5;
        this.containerHeight = i6;
        this.diffY = i7;
        this.enterAnimDuration = j;
        this.exitAnimDuration = j2;
        this.showCover = z;
    }
}
