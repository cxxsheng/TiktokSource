package com.ss.android.videoshop.event;

/* loaded from: classes40.dex */
public class BufferUpdateEvent extends CommonLayerEvent {
    public int LIZJ;

    public int getPercent() {
        return this.LIZJ;
    }

    public BufferUpdateEvent() {
        super(108);
        this.LIZJ = 0;
    }
}
