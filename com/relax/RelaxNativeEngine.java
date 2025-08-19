package com.relax;

import android.content.Context;
import com.relax.runtime.gen.AnimationFrame;
import com.relax.runtime.gen.GlobalEventEmitter;
import com.relax.runtime.gen.MediaQuery;
import com.relax.runtime.gen.RendererFunction;

/* loaded from: classes16.dex */
public final class RelaxNativeEngine extends RelaxEngine {
    public AnimationFrame createAnimationFrame() {
        RelaxJNI relaxJNI;
        if (!this.LIZJ.LIZIZ() || (relaxJNI = this.LIZIZ) == null) {
            return null;
        }
        return new AnimationFrame(relaxJNI.LJ);
    }

    public GlobalEventEmitter createGlobalEventEmitter() {
        RelaxJNI relaxJNI;
        if (!this.LIZJ.LIZIZ() || (relaxJNI = this.LIZIZ) == null) {
            return null;
        }
        return new GlobalEventEmitter(relaxJNI.LJ);
    }

    public MediaQuery createMediaQuery() {
        RelaxJNI relaxJNI;
        if (!this.LIZJ.LIZIZ() || (relaxJNI = this.LIZIZ) == null) {
            return null;
        }
        return new MediaQuery(relaxJNI.LJ);
    }

    public RendererFunction createRendererFunction() {
        RelaxJNI relaxJNI;
        if (!this.LIZJ.LIZIZ() || (relaxJNI = this.LIZIZ) == null) {
            return null;
        }
        return new RendererFunction(relaxJNI.LJ);
    }

    public RelaxNativeEngine(Context context) {
        super(context);
    }
}
