package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public class Layer {
    public transient long LIZ;
    public transient boolean LIZIZ = true;

    public void finalize() {
        LIZ();
    }

    public final String LIZJ() {
        return NLEImageSwigJNI.Layer_getId(this.LIZ, this);
    }

    public final float LIZLLL() {
        return NLEImageSwigJNI.Layer_getRotate(this.LIZ, this);
    }

    public final float LJ() {
        return NLEImageSwigJNI.Layer_getScaleX(this.LIZ, this);
    }

    public final float LJFF() {
        return NLEImageSwigJNI.Layer_getScaleY(this.LIZ, this);
    }

    public final float LJI() {
        return NLEImageSwigJNI.Layer_getTranslateX(this.LIZ, this);
    }

    public final float LJII() {
        return NLEImageSwigJNI.Layer_getTranslateY(this.LIZ, this);
    }

    public final String LJIIIIZZ() {
        return NLEImageSwigJNI.Layer_getType(this.LIZ, this);
    }

    public synchronized void LIZ() {
        long j = this.LIZ;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEImageSwigJNI.delete_Layer(j);
            }
            this.LIZ = 0L;
        }
    }

    public static long LIZIZ(Layer layer) {
        if (layer == null) {
            return 0L;
        }
        return layer.LIZ;
    }

    public final void LJIIIZ(float f) {
        NLEImageSwigJNI.Layer_setScaleX(this.LIZ, this, f);
    }

    public final void LJIIJ(float f) {
        NLEImageSwigJNI.Layer_setScaleY(this.LIZ, this, f);
    }

    public final void LJIIJJI(float f) {
        NLEImageSwigJNI.Layer_setTranslateX(this.LIZ, this, f);
    }

    public final void LJIIL(float f) {
        NLEImageSwigJNI.Layer_setTranslateY(this.LIZ, this, f);
    }

    public Layer(long j) {
        this.LIZ = j;
    }
}
