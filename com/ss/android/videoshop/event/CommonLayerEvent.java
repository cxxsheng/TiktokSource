package com.ss.android.videoshop.event;

/* loaded from: classes40.dex */
public class CommonLayerEvent implements IVideoLayerEvent {
    public final Object LIZ;
    public final int LIZIZ;

    public CommonLayerEvent() {
    }

    @Override // com.ss.android.videoshop.event.IVideoLayerEvent
    public final Object getParams() {
        return this.LIZ;
    }

    @Override // com.ss.android.videoshop.event.IVideoLayerEvent
    public final int getType() {
        return this.LIZIZ;
    }

    public CommonLayerEvent(int i) {
        this.LIZIZ = i;
    }

    public CommonLayerEvent(int i, Object obj) {
        this.LIZIZ = i;
        this.LIZ = obj;
    }
}
