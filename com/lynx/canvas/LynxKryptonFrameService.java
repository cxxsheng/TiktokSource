package com.lynx.canvas;

import com.lynx.canvas.KryptonFrameService;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes30.dex */
public class LynxKryptonFrameService extends KryptonFrameService {
    public final ArrayList<KryptonFrameService.FrameCallback> LIZ = new ArrayList<>();
    public final ArrayList<KryptonFrameService.FrameCallback> LIZIZ = new ArrayList<>();
    public long LIZJ;

    private native long nativeCreateFrameService(long j);

    private native void nativeDestroyFrameService(long j);

    private native void nativeDoRegisterBeforeVSyncEndListener(long j);

    private native void nativeDoRequestVSync(long j);

    @Override // com.lynx.canvas.KryptonFrameService
    public final void setPreferredFramesPerSecond(long j) {
    }

    @Override // com.lynx.canvas.KryptonService
    public final void onDestroy() {
        long j = this.LIZJ;
        if (j != 0) {
            nativeDestroyFrameService(j);
            this.LIZJ = 0L;
        }
    }

    @Override // com.lynx.canvas.KryptonFrameService
    public final void registerBeforeVSyncEndListener(KryptonFrameService.FrameCallback frameCallback) {
        this.LIZIZ.add(frameCallback);
        nativeDoRegisterBeforeVSyncEndListener(this.LIZJ);
    }

    @Override // com.lynx.canvas.KryptonFrameService
    public final void requestVSync(KryptonFrameService.FrameCallback frameCallback) {
        if (frameCallback == null) {
            return;
        }
        this.LIZ.add(frameCallback);
        nativeDoRequestVSync(this.LIZJ);
    }

    public LynxKryptonFrameService(long j) {
        this.LIZJ = nativeCreateFrameService(j);
    }

    public void OnBeforeVSyncEnd(long j) {
        Iterator<KryptonFrameService.FrameCallback> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().doFrame(j);
        }
    }

    public void OnVSync(long j) {
        ArrayList arrayList = new ArrayList(this.LIZ);
        this.LIZ.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((KryptonFrameService.FrameCallback) it.next()).doFrame(j);
        }
    }
}
