package com.bytedance.common.jato.gc;

/* loaded from: classes21.dex */
public abstract class SimpleGCListener extends GCListener {
    @Override // com.bytedance.common.jato.gc.GCListener
    public void onGCEnd(int i, int i2, int i3, long j, boolean z, long j2, long j3, long j4, long j5, long j6) {
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public void onGCStart(int i, int i2, int i3) {
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public void onWaitGc(int i, int i2, int i3) {
    }
}
