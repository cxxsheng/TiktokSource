package com.bytedance.android.livesdkapi.depend.model.live.linker;

/* loaded from: classes52.dex */
public final class BlockTouchUpdateEvent {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final float getBottom() {
        return this.LIZLLL;
    }

    public final float getTop() {
        return this.LIZIZ;
    }

    public final boolean isBlock() {
        float f = this.LIZ;
        if (f >= 0.0f) {
            float f2 = this.LIZIZ;
            if (f2 >= 0.0f) {
                float f3 = this.LIZJ;
                if (f3 >= 0.0f) {
                    float f4 = this.LIZLLL;
                    if (f4 >= 0.0f && f < f3 && f2 < f4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public BlockTouchUpdateEvent(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
