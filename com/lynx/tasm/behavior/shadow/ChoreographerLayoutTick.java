package com.lynx.tasm.behavior.shadow;

import android.view.Choreographer;

/* loaded from: classes46.dex */
public class ChoreographerLayoutTick implements LayoutTick {
    @Override // com.lynx.tasm.behavior.shadow.LayoutTick
    public void request(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.lynx.tasm.behavior.shadow.ChoreographerLayoutTick.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                runnable.run();
            }
        });
    }
}
