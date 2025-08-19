package com.ss.android.ugc.aweme.livewallpaper.egl;

import android.view.Surface;

/* loaded from: classes30.dex */
public class MusMediaSurface extends Surface {
    @Override // android.view.Surface
    public final void finalize() throws Throwable {
        synchronized (this) {
        }
        super.finalize();
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this) {
        }
    }
}
