package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class TextLayer extends Layer {
    public transient long LIZJ;
    public transient boolean LIZLLL;

    @Override // com.bytedance.ies.nleimage.jni.Layer
    public final void finalize() {
        LIZ();
    }

    public final String LJIILJJIL() {
        return NLEImageSwigJNI.TextLayer_getText(this.LIZJ, this);
    }

    @Override // com.bytedance.ies.nleimage.jni.Layer
    public final synchronized void LIZ() {
        long j = this.LIZJ;
        if (j != 0) {
            if (this.LIZLLL) {
                this.LIZLLL = false;
                NLEImageSwigJNI.delete_TextLayer(j);
            }
            this.LIZJ = 0L;
        }
        super.LIZ();
    }

    public TextLayer(long j) {
        super(NLEImageSwigJNI.TextLayer_SWIGSmartPtrUpcast(j));
        this.LIZLLL = true;
        this.LIZJ = j;
    }

    public static TextLayer LJIILIIL(Layer layer) {
        long jTextLayer_dynamicCast = NLEImageSwigJNI.TextLayer_dynamicCast(Layer.LIZIZ(layer), layer);
        if (jTextLayer_dynamicCast == 0) {
            return null;
        }
        return new TextLayer(jTextLayer_dynamicCast);
    }
}
