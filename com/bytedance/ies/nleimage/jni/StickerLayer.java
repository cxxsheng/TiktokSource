package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class StickerLayer extends Layer {
    public transient long LIZJ;
    public transient boolean LIZLLL;

    @Override // com.bytedance.ies.nleimage.jni.Layer
    public final void finalize() {
        LIZ();
    }

    @Override // com.bytedance.ies.nleimage.jni.Layer
    public final synchronized void LIZ() {
        long j = this.LIZJ;
        if (j != 0) {
            if (this.LIZLLL) {
                this.LIZLLL = false;
                NLEImageSwigJNI.delete_StickerLayer(j);
            }
            this.LIZJ = 0L;
        }
        super.LIZ();
    }

    public StickerLayer(long j) {
        super(NLEImageSwigJNI.StickerLayer_SWIGSmartPtrUpcast(j));
        this.LIZLLL = true;
        this.LIZJ = j;
    }
}
