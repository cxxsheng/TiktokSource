package com.lynx.tasm.utils;

import android.view.Choreographer;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class LynxFrameRateControl {
    public Choreographer mChoreographer;
    public WeakReference<VSyncListener> mListener;
    public boolean mPreState;
    public boolean mRunning;
    public final Choreographer.FrameCallback mVSyncFrameCallback;

    public interface VSyncListener {
        void OnVSync(long j);
    }

    public void onScreenOn() {
        if (this.mPreState) {
            start();
        }
    }

    public void onScreenOff() {
        boolean z = this.mRunning;
        this.mPreState = z;
        if (z) {
            stop();
        }
    }

    public void stop() {
        Choreographer choreographer = this.mChoreographer;
        if (choreographer != null) {
            try {
                choreographer.removeFrameCallback(this.mVSyncFrameCallback);
            } catch (Throwable unused) {
            }
        }
        this.mRunning = false;
    }

    public void start() {
        if (!this.mRunning) {
            Choreographer choreographer = this.mChoreographer;
            if (choreographer != null) {
                try {
                    choreographer.postFrameCallback(this.mVSyncFrameCallback);
                } catch (Throwable unused) {
                }
            }
            this.mRunning = true;
        }
    }

    public LynxFrameRateControl(VSyncListener vSyncListener) {
        this.mListener = new WeakReference<>(vSyncListener);
        try {
            this.mChoreographer = Choreographer.getInstance();
        } catch (Throwable unused) {
        }
        this.mVSyncFrameCallback = new Choreographer.FrameCallback() { // from class: com.lynx.tasm.utils.LynxFrameRateControl.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                VSyncListener vSyncListener2;
                WeakReference<VSyncListener> weakReference = LynxFrameRateControl.this.mListener;
                if (weakReference != null && (vSyncListener2 = weakReference.get()) != null) {
                    try {
                        vSyncListener2.OnVSync(j);
                        LynxFrameRateControl lynxFrameRateControl = LynxFrameRateControl.this;
                        lynxFrameRateControl.mChoreographer.postFrameCallback(lynxFrameRateControl.mVSyncFrameCallback);
                    } catch (Throwable unused2) {
                    }
                }
            }
        };
    }
}
