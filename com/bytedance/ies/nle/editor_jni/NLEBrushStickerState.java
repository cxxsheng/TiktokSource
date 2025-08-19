package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEBrushStickerState {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final float LIZ() {
        return NLEMediaJniJNI.NLEBrushStickerState_bottom_get(this.swigCPtr, this);
    }

    public final float LIZIZ() {
        return NLEMediaJniJNI.NLEBrushStickerState_left_get(this.swigCPtr, this);
    }

    public final float LIZJ() {
        return NLEMediaJniJNI.NLEBrushStickerState_right_get(this.swigCPtr, this);
    }

    public final float LIZLLL() {
        return NLEMediaJniJNI.NLEBrushStickerState_top_get(this.swigCPtr, this);
    }

    public final int LJ() {
        return NLEMediaJniJNI.NLEBrushStickerState_undo_count_get(this.swigCPtr, this);
    }

    public NLEBrushStickerState() {
        this(NLEMediaJniJNI.new_NLEBrushStickerState(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEBrushStickerState(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEBrushStickerState(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
