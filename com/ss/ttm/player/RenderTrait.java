package com.ss.ttm.player;

import android.hardware.HardwareBuffer;

/* loaded from: classes4.dex */
public abstract class RenderTrait extends TraitObject {
    public abstract void onClose();

    public abstract int onDrawFrame(HardwareBuffer hardwareBuffer, int[] iArr, int i);

    public int onDrawFrame(AJCodecHardwareBuffer aJCodecHardwareBuffer) {
        return 0;
    }

    public abstract int onOpen();

    public RenderTrait() {
        super(6, 0, 0L);
    }
}
