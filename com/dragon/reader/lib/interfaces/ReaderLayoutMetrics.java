package com.dragon.reader.lib.interfaces;

import com.dragon.reader.lib.model.ImmutableRect;

/* loaded from: classes43.dex */
public final class ReaderLayoutMetrics {
    public final ImmutableRect content;
    public final int height;
    public final int width;

    public final ImmutableRect getContent() {
        return this.content;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public ReaderLayoutMetrics() {
        this(0, 0, new ImmutableRect());
    }

    public ReaderLayoutMetrics(int i, int i2, ImmutableRect immutableRect) {
        this.width = i;
        this.height = i2;
        this.content = immutableRect;
    }
}
