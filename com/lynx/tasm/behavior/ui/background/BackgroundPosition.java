package com.lynx.tasm.behavior.ui.background;

import com.lynx.react.bridge.Dynamic;
import com.lynx.tasm.behavior.ui.utils.PlatformLength;

/* loaded from: classes46.dex */
public class BackgroundPosition {
    public final PlatformLength mLength;

    public float apply(float f) {
        return this.mLength.getValue(f);
    }

    public BackgroundPosition(Dynamic dynamic, int i) {
        this.mLength = new PlatformLength(dynamic, i);
    }
}
