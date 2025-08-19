package com.ss.ugc.android.editor.core.api.params;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public final class Resolution {
    public int height;
    public String name = "";
    public float ratio;
    public int resolution;
    public int width;

    public final int getHeight() {
        return this.height;
    }

    public final String getName() {
        return this.name;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final int getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name:");
        sb.append(this.name);
        sb.append(" resolution:");
        sb.append(this.resolution);
        sb.append(" ratio:");
        sb.append(this.ratio);
        sb.append(" width:");
        sb.append(this.width);
        sb.append(" height:");
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRatio(float f) {
        this.ratio = f;
    }

    public final void setResolution(int i) {
        this.resolution = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public Resolution(int i, float f) {
        this.resolution = i;
        this.ratio = f;
        this.width = i / 256;
        this.height = (int) ((i / f) / 256);
    }
}
