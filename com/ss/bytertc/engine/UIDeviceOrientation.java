package com.ss.bytertc.engine;

/* loaded from: classes30.dex */
public enum UIDeviceOrientation {
    Portrait(0),
    LandscapeLeft(90),
    PortraitUpsidedown(180),
    LandscapeRight(270);

    public int value;

    public int value() {
        return this.value;
    }

    UIDeviceOrientation(int i) {
        this.value = i;
    }
}
