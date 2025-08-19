package com.ss.android.ugc.aweme.services.camera;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes30.dex */
public final class MotionShootConfig {
    public int height;
    public boolean needEffect;
    public Function2<? super Bitmap, ? super String, Unit> shootCallback;
    public int width;

    public final int getHeight() {
        return this.height;
    }

    public final boolean getNeedEffect() {
        return this.needEffect;
    }

    public final Function2<Bitmap, String, Unit> getShootCallback() {
        return this.shootCallback;
    }

    public final int getWidth() {
        return this.width;
    }

    public MotionShootConfig() {
        this(0, 0, null);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setNeedEffect(boolean z) {
        this.needEffect = z;
    }

    public final void setShootCallback(Function2<? super Bitmap, ? super String, Unit> function2) {
        this.shootCallback = function2;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public MotionShootConfig(int i, int i2, Function2<? super Bitmap, ? super String, Unit> function2) {
        this.width = i;
        this.height = i2;
        this.shootCallback = function2;
        this.needEffect = true;
    }
}
