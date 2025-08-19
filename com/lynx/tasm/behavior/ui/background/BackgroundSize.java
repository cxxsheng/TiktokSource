package com.lynx.tasm.behavior.ui.background;

import com.lynx.react.bridge.Dynamic;
import com.lynx.tasm.behavior.ui.utils.PlatformLength;

/* loaded from: classes46.dex */
public class BackgroundSize {
    public final PlatformLength mLength;

    public boolean isAuto() {
        if (this.mLength.asNumber() == -32.0f) {
            return true;
        }
        return false;
    }

    public boolean isContain() {
        if (this.mLength.asNumber() == -34.0f) {
            return true;
        }
        return false;
    }

    public boolean isCover() {
        if (this.mLength.asNumber() == -33.0f) {
            return true;
        }
        return false;
    }

    public BackgroundSize(Dynamic dynamic, int i) {
        this.mLength = new PlatformLength(dynamic, i);
    }

    public float apply(float f, float f2) {
        if (isAuto()) {
            return f2;
        }
        return this.mLength.getValue(f);
    }
}
