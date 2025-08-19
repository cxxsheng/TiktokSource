package com.bytedance.sonic.base.service.ui;

import X.C1792090wcu;
import X.ChoreographerFrameCallbackC2377961Hw7;
import android.view.Choreographer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.ui.SonicFrameService;
import com.bytedance.sonic.base.service.ui.SonicLooperFrameService;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SonicLooperFrameService implements SonicFrameService {
    public Choreographer LIZ;
    public List<SonicFrameService.FrameCallback> LIZIZ;
    public ChoreographerFrameCallbackC2377961Hw7 LIZJ;
    public long LJFF;
    public int LIZLLL = 60;
    public long LJ = 16666666;
    public final long LJI = 100;

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onPause() {
        Choreographer choreographer = this.LIZ;
        if (choreographer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
        }
        ChoreographerFrameCallbackC2377961Hw7 choreographerFrameCallbackC2377961Hw7 = this.LIZJ;
        if (choreographerFrameCallbackC2377961Hw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        }
        choreographer.removeFrameCallback(choreographerFrameCallbackC2377961Hw7);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onResume() {
        Choreographer choreographer = this.LIZ;
        if (choreographer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
        }
        ChoreographerFrameCallbackC2377961Hw7 choreographerFrameCallbackC2377961Hw7 = this.LIZJ;
        if (choreographerFrameCallbackC2377961Hw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        }
        choreographer.postFrameCallback(choreographerFrameCallbackC2377961Hw7);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onDestroy() {
        Choreographer choreographer = this.LIZ;
        if (choreographer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
        }
        ChoreographerFrameCallbackC2377961Hw7 choreographerFrameCallbackC2377961Hw7 = this.LIZJ;
        if (choreographerFrameCallbackC2377961Hw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        }
        choreographer.removeFrameCallback(choreographerFrameCallbackC2377961Hw7);
        List<SonicFrameService.FrameCallback> list = this.LIZIZ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
        }
        ((LinkedList) list).clear();
    }

    @Override // com.bytedance.sonic.base.service.ui.SonicFrameService
    public final void LIZIZ(SonicFrameService.FrameCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        List<SonicFrameService.FrameCallback> list = this.LIZIZ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
        }
        ((LinkedList) list).remove(cb);
    }

    @Override // com.bytedance.sonic.base.service.ui.SonicFrameService
    public void addFrameCallback(SonicFrameService.FrameCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        List<SonicFrameService.FrameCallback> list = this.LIZIZ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
        }
        ((LinkedList) list).add(cb);
    }

    @Override // com.bytedance.sonic.base.service.ui.SonicFrameService
    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set fps = ");
        sb.append(i);
        C1792090wcu.LIZIZ("SonicLooperFrameService", StringBuilderCache.release(sb));
        this.LIZLLL = i;
        this.LJ = 1000000000 / i;
        this.LJFF = 0L;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Hw7] */
    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onInit(SonicApp sonicApp) {
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        this.LIZJ = new Choreographer.FrameCallback() { // from class: X.1Hw7
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                Choreographer choreographer = this.a.LIZ;
                if (choreographer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
                }
                ChoreographerFrameCallbackC2377961Hw7 choreographerFrameCallbackC2377961Hw7 = this.a.LIZJ;
                if (choreographerFrameCallbackC2377961Hw7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                }
                choreographer.postFrameCallback(choreographerFrameCallbackC2377961Hw7);
                SonicLooperFrameService sonicLooperFrameService = this.a;
                if (sonicLooperFrameService.LIZLLL == 60) {
                    List<SonicFrameService.FrameCallback> list = sonicLooperFrameService.LIZIZ;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
                    }
                    Iterator<SonicFrameService.FrameCallback> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().doFrame(j);
                    }
                    return;
                }
                if (sonicLooperFrameService.LJFF == 0) {
                    sonicLooperFrameService.LJFF = sonicLooperFrameService.LJ + j;
                }
                long j2 = sonicLooperFrameService.LJFF;
                if (j > j2) {
                    long j3 = sonicLooperFrameService.LJ;
                    long j4 = j2 + j3;
                    sonicLooperFrameService.LJFF = j4;
                    if ((j - j4) / j3 > sonicLooperFrameService.LJI) {
                        sonicLooperFrameService.LJFF = j3 + j;
                    }
                    List<SonicFrameService.FrameCallback> list2 = sonicLooperFrameService.LIZIZ;
                    if (list2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
                    }
                    Iterator<SonicFrameService.FrameCallback> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        it2.next().doFrame(j);
                    }
                }
            }
        };
        Choreographer choreographer = Choreographer.getInstance();
        Intrinsics.checkNotNullExpressionValue(choreographer, "Choreographer.getInstance()");
        this.LIZ = choreographer;
        this.LIZIZ = new LinkedList();
        Choreographer choreographer2 = this.LIZ;
        if (choreographer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
        }
        ChoreographerFrameCallbackC2377961Hw7 choreographerFrameCallbackC2377961Hw7 = this.LIZJ;
        if (choreographerFrameCallbackC2377961Hw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        }
        choreographer2.postFrameCallback(choreographerFrameCallbackC2377961Hw7);
    }
}
