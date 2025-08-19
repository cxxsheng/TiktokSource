package com.he.lynx;

import android.view.SurfaceHolder;
import android.view.View;

/* loaded from: classes23.dex */
public class Drawable {
    public final SurfaceHolder holder;
    public final long ptr;
    public final View view;

    public Drawable(long j, View view, SurfaceHolder surfaceHolder) {
        this.ptr = j;
        this.view = view;
        this.holder = surfaceHolder;
    }
}
