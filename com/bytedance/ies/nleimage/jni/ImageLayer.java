package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class ImageLayer extends Layer {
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
                NLEImageSwigJNI.delete_ImageLayer(j);
            }
            this.LIZJ = 0L;
        }
        super.LIZ();
    }

    public ImageLayer(long j) {
        super(NLEImageSwigJNI.ImageLayer_SWIGSmartPtrUpcast(j));
        this.LIZLLL = true;
        this.LIZJ = j;
    }

    public static ImageLayer LJIILIIL(Layer layer) {
        long jImageLayer_dynamicCast = NLEImageSwigJNI.ImageLayer_dynamicCast(Layer.LIZIZ(layer), layer);
        if (jImageLayer_dynamicCast == 0) {
            return null;
        }
        return new ImageLayer(jImageLayer_dynamicCast);
    }
}
