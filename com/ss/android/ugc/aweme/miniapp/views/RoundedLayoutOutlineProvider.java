package com.ss.android.ugc.aweme.miniapp.views;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes12.dex */
public class RoundedLayoutOutlineProvider extends ViewOutlineProvider {
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(new Rect(0, 0, this.LIZIZ, this.LIZJ), this.LIZ);
    }

    public RoundedLayoutOutlineProvider(float f, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
