package com.ss.android.videoshop.event;

/* loaded from: classes40.dex */
public class FullScreenChangeEvent extends CommonLayerEvent {
    public final boolean LIZJ;

    public boolean isFullScreen() {
        return this.LIZJ;
    }

    public FullScreenChangeEvent(boolean z) {
        super(300);
        this.LIZJ = z;
    }
}
