package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class TextTemplateLayer extends Layer {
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
                NLEImageSwigJNI.delete_TextTemplateLayer(j);
            }
            this.LIZJ = 0L;
        }
        super.LIZ();
    }

    public TextTemplateLayer(long j) {
        super(NLEImageSwigJNI.TextTemplateLayer_SWIGSmartPtrUpcast(j));
        this.LIZLLL = true;
        this.LIZJ = j;
    }

    public static TextTemplateLayer LJIILIIL(Layer layer) {
        long jTextTemplateLayer_dynamicCast = NLEImageSwigJNI.TextTemplateLayer_dynamicCast(Layer.LIZIZ(layer), layer);
        if (jTextTemplateLayer_dynamicCast == 0) {
            return null;
        }
        return new TextTemplateLayer(jTextTemplateLayer_dynamicCast);
    }

    public TextTemplateLayer(String str, Resource resource, ResourceVector resourceVector) {
        this(NLEImageSwigJNI.new_TextTemplateLayer(str, Resource.LIZ(resource), resource, resourceVector.a, resourceVector));
    }
}
