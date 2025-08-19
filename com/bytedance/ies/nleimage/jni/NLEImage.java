package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class NLEImage {
    public transient long LIZ;
    public transient boolean LIZIZ = true;

    public final int LIZJ() {
        return NLEImageSwigJNI.NLEImage_getHeight(this.LIZ, this);
    }

    public final int LJIIIIZZ() {
        return NLEImageSwigJNI.NLEImage_getWidth(this.LIZ, this);
    }

    public final int LJIIL() {
        return NLEImageSwigJNI.NLEImage_redraw__SWIG_0(this.LIZ, this);
    }

    public final LayerVector LJFF() {
        return new LayerVector(NLEImageSwigJNI.NLEImage_getLayers(this.LIZ, this));
    }

    public final ResourceVector LJII() {
        return new ResourceVector(NLEImageSwigJNI.NLEImage_getResources(this.LIZ, this));
    }

    public final ImageLayer LJI() {
        long jNLEImage_getMainImageLayer = NLEImageSwigJNI.NLEImage_getMainImageLayer(this.LIZ, this);
        if (jNLEImage_getMainImageLayer == 0) {
            return null;
        }
        return new ImageLayer(jNLEImage_getMainImageLayer);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_NLEImage(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public final int LIZIZ(String str) {
        return NLEImageSwigJNI.NLEImage_deleteLayer(this.LIZ, this, str);
    }

    public NLEImage(long j) {
        this.LIZ = j;
    }

    public final int LIZ(NLEImageRender nLEImageRender) {
        long j;
        long j2 = this.LIZ;
        if (nLEImageRender == null) {
            j = 0;
        } else {
            j = nLEImageRender.LIZ;
        }
        return NLEImageSwigJNI.NLEImage_attachRender(j2, this, j, nLEImageRender);
    }

    public final int LJIILJJIL(Layer layer) {
        return NLEImageSwigJNI.NLEImage_updateLayer(this.LIZ, this, Layer.LIZIZ(layer), layer);
    }

    public static NLEImage LJIIJJI(String str) {
        long jNLEImage_openTemplate = NLEImageSwigJNI.NLEImage_openTemplate(str);
        if (jNLEImage_openTemplate == 0) {
            return null;
        }
        return new NLEImage(jNLEImage_openTemplate);
    }

    public static NLEImage LJIILIIL(String str) {
        long jNLEImage_restore = NLEImageSwigJNI.NLEImage_restore(str);
        if (jNLEImage_restore == 0) {
            return null;
        }
        return new NLEImage(jNLEImage_restore);
    }

    public final Layer LIZLLL(String str) {
        long jNLEImage_getLayer = NLEImageSwigJNI.NLEImage_getLayer(this.LIZ, this, str);
        if (jNLEImage_getLayer == 0) {
            return null;
        }
        return new Layer(jNLEImage_getLayer);
    }

    public final int LJ(String str, float[] fArr) {
        return NLEImageSwigJNI.NLEImage_getLayerBoundsInSurface(this.LIZ, this, str, fArr);
    }

    public final Layer LJIIIZ(float f, float f2) {
        long jNLEImage_hittest = NLEImageSwigJNI.NLEImage_hittest(this.LIZ, this, f, f2);
        if (jNLEImage_hittest == 0) {
            return null;
        }
        return new Layer(jNLEImage_hittest);
    }

    public static NLEImage LJIIJ(int i, int i2, String str) {
        long jNLEImage_openImage = NLEImageSwigJNI.NLEImage_openImage(str, i, i2);
        if (jNLEImage_openImage == 0) {
            return null;
        }
        return new NLEImage(jNLEImage_openImage);
    }
}
