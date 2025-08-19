package com.lynx.animax.loader;

import X.InterfaceC2348991GqU;
import android.graphics.Bitmap;

/* loaded from: classes48.dex */
public class AnimaXCloseableBitmapReferenceNativeAdapter {
    public final InterfaceC2348991GqU LIZ;

    public void close() {
        this.LIZ.close();
    }

    public Bitmap get() {
        return this.LIZ.get();
    }

    public boolean isValid() {
        return this.LIZ.isValid();
    }

    public AnimaXCloseableBitmapReferenceNativeAdapter(InterfaceC2348991GqU interfaceC2348991GqU) {
        this.LIZ = interfaceC2348991GqU;
    }
}
