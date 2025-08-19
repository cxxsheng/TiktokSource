package com.lynx.animax;

import X.C1783350wOo;
import X.C2349161Gql;
import X.C2353731Gy8;
import X.InterfaceC2338771Ga0;
import com.lynx.animax.ability.BaseAbility;
import com.lynx.animax.base.VisibilityState;
import com.lynx.animax.base.bridge.JavaOnlyMap;
import com.lynx.animax.base.bridge.ReadableMap;
import com.lynx.animax.composition.AnimaXComposition;
import com.lynx.animax.loader.AnimaXResourceLoaderHolder;
import com.lynx.animax.ui.AnimaXSurfaceDrawable;
import com.lynx.animax.ui.ObjectFit;
import com.lynx.animax.util.AnimaXLog;
import com.lynx.animax.util.AnimaXMetricsCallback;

/* loaded from: classes48.dex */
public class AnimaXPlayer {
    public volatile long LIZ;
    public final BaseAbility LIZIZ;
    public final C2349161Gql LIZJ;
    public AnimaXResourceLoaderHolder LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public C2353731Gy8 LJIIIZ;

    private native void nativeCancel(long j);

    private native long nativeCreate(float f, BaseAbility baseAbility, long j);

    public static native void nativeDestroy(long j);

    private native double nativeGetCurrentFrame(long j);

    private native double nativeGetDurationMs(long j);

    private native ReadableMap nativeGetEventTrackingMap(long j);

    private native void nativeGetMetricsAsync(long j, AnimaXMetricsCallback animaXMetricsCallback);

    private native boolean nativeIsAnimating(long j);

    private native void nativeOnHide(long j, long j2);

    private native void nativeOnShow(long j, long j2);

    private native void nativeOnSurfaceChanged(long j, AnimaXSurfaceDrawable animaXSurfaceDrawable);

    private native void nativeOnSurfaceCreated(long j, AnimaXSurfaceDrawable animaXSurfaceDrawable);

    private native void nativeOnTap(long j, float f, float f2);

    private native void nativePause(long j);

    private native void nativePlay(long j);

    private native void nativePlaySegment(long j, int i, int i2);

    private native void nativeReload(long j);

    private native void nativeResume(long j);

    private native void nativeSeek(long j, int i);

    private native void nativeSetAutoPlay(long j, boolean z);

    private native void nativeSetAutoReverse(long j, boolean z);

    private native void nativeSetComposition(long j, long j2);

    private native void nativeSetDynamicResource(long j, boolean z);

    private native void nativeSetEndFrame(long j, int i);

    private native void nativeSetFpsEventInterval(long j, long j2);

    private native void nativeSetImageFolder(long j, String str);

    private native void nativeSetJson(long j, String str);

    private native void nativeSetKeepLastFrame(long j, boolean z);

    private native void nativeSetLoop(long j, boolean z);

    private native void nativeSetLoopCount(long j, int i);

    private native void nativeSetMaxFrameRate(long j, double d);

    private native void nativeSetObjectFit(long j, int i);

    private native void nativeSetProgress(long j, float f);

    private native void nativeSetSpeed(long j, float f);

    private native void nativeSetSrc(long j, String str);

    private native void nativeSetSrcPolyfill(long j, JavaOnlyMap javaOnlyMap);

    private native void nativeSetStartFrame(long j, int i);

    private native void nativeSetSurfaceDestroyed(long j, boolean z, boolean z2);

    private native void nativeStop(long j);

    private native void nativeSubscribeUpdateEvent(long j, int i);

    private native void nativeSubscribeUpdateEvents(long j, int[] iArr, boolean z);

    private native void nativeUnsubscribeUpdateEvent(long j, int i);

    public final void LIZ() {
        if (!LIZIZ()) {
            return;
        }
        nativeCancel(this.LIZ);
    }

    public final double LIZJ() {
        if (!LIZIZ()) {
            return 0.0d;
        }
        return nativeGetCurrentFrame(this.LIZ);
    }

    public final double LIZLLL() {
        if (!LIZIZ()) {
            return 0.0d;
        }
        return nativeGetDurationMs(this.LIZ);
    }

    public final boolean LJI() {
        if (!LIZIZ()) {
            return false;
        }
        return nativeIsAnimating(this.LIZ);
    }

    public final void LJIIL() {
        if (!LIZIZ()) {
            return;
        }
        nativePause(this.LIZ);
    }

    public final void LJIILIIL() {
        if (!LIZIZ()) {
            return;
        }
        nativePlay(this.LIZ);
    }

    public final void LJIILL() {
        if (!LIZIZ()) {
            return;
        }
        nativeReload(this.LIZ);
    }

    public final void LJIILLIIL() {
        if (!LIZIZ()) {
            return;
        }
        nativeResume(this.LIZ);
    }

    public final void LJJIJLIJ() {
        if (!LIZIZ()) {
            return;
        }
        nativeStop(this.LIZ);
    }

    public final boolean LIZIZ() {
        if (this.LJ) {
            return false;
        }
        if (this.LIZ != 0) {
            return true;
        }
        AnimaXLog.LIZ("AnimaXPlayer", "checkNativeReady failed, ptr is 0");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF() {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.animax.AnimaXPlayer.LJFF():boolean");
    }

    public AnimaXPlayer(C2349161Gql c2349161Gql) {
        this.LIZJ = c2349161Gql;
        this.LIZIZ = c2349161Gql.LIZ;
    }

    public final void LJ(AnimaXMetricsCallback animaXMetricsCallback) {
        if (!LIZIZ()) {
            return;
        }
        nativeGetMetricsAsync(this.LIZ, animaXMetricsCallback);
    }

    public final void LJIIZILJ(int i) {
        if (!LIZIZ()) {
            return;
        }
        nativeSeek(this.LIZ, i);
    }

    public final void LJIJ(boolean z) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetAutoPlay(this.LIZ, z);
    }

    public final void LJIJI(boolean z) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetAutoReverse(this.LIZ, z);
    }

    public final void LJIJJLI(boolean z) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetDynamicResource(this.LIZ, z);
    }

    public final void LJIL(int i) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetEndFrame(this.LIZ, i);
    }

    public final void LJJ(long j) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetFpsEventInterval(this.LIZ, j);
    }

    public final void LJJII(boolean z) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetKeepLastFrame(this.LIZ, z);
    }

    public final void LJJIII(boolean z) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetLoop(this.LIZ, z);
    }

    public final void LJJIIJ(int i) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetLoopCount(this.LIZ, i);
    }

    public final void LJJIIJZLJL(double d) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetMaxFrameRate(this.LIZ, d);
    }

    public final void LJJIIZI(float f) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetProgress(this.LIZ, f);
    }

    public final void LJJIJ(float f) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetSpeed(this.LIZ, f);
    }

    public final void LJJIJIIJIL(JavaOnlyMap javaOnlyMap) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetSrcPolyfill(this.LIZ, javaOnlyMap);
    }

    public final void LJJIJIL(int i) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetStartFrame(this.LIZ, i);
    }

    public final void LJJIL(int i) {
        if (!LIZIZ()) {
            return;
        }
        nativeSubscribeUpdateEvent(this.LIZ, i);
    }

    public final void LJJJ(int i) {
        if (!LIZIZ()) {
            return;
        }
        nativeUnsubscribeUpdateEvent(this.LIZ, i);
    }

    public final void LJII(VisibilityState visibilityState) {
        if (!LIZIZ()) {
            return;
        }
        nativeOnHide(this.LIZ, visibilityState.getValue());
    }

    public final void LJIIIIZZ(VisibilityState visibilityState) {
        if (!LIZIZ()) {
            return;
        }
        nativeOnShow(this.LIZ, visibilityState.getValue());
    }

    public final void LJIJJ(AnimaXComposition animaXComposition) {
        if (!LIZIZ()) {
            return;
        }
        long j = this.LIZ;
        long j2 = 0;
        if (animaXComposition.LIZ == 0) {
            AnimaXLog.LIZ("AnimaXComposition", "checkNativeReady failed, nativePtr is 0");
        } else {
            j2 = animaXComposition.LIZ;
        }
        nativeSetComposition(j, j2);
    }

    public final void LJJI(String str) {
        if (str == null || str.isEmpty() || !LIZIZ()) {
            return;
        }
        nativeSetImageFolder(this.LIZ, str);
    }

    public final void LJJIIZ(ObjectFit objectFit) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetObjectFit(this.LIZ, objectFit.ordinal());
    }

    public final void LJIIIZ(AnimaXSurfaceDrawable animaXSurfaceDrawable) {
        if (!LIZIZ()) {
            return;
        }
        if (animaXSurfaceDrawable != null) {
            animaXSurfaceDrawable.LJFF = this.LJFF;
            animaXSurfaceDrawable.LJII = this.LJII;
            animaXSurfaceDrawable.LJI = this.LJI;
            String str = C1783350wOo.LIZ;
            animaXSurfaceDrawable.LJIIIZ = false;
            animaXSurfaceDrawable.LJIIIIZZ = this.LJIIIIZZ;
        }
        nativeOnSurfaceChanged(this.LIZ, animaXSurfaceDrawable);
    }

    public final void LJIIJ(AnimaXSurfaceDrawable animaXSurfaceDrawable) {
        if (!LIZIZ()) {
            return;
        }
        animaXSurfaceDrawable.LJFF = this.LJFF;
        animaXSurfaceDrawable.LJII = this.LJII;
        animaXSurfaceDrawable.LJI = this.LJI;
        String str = C1783350wOo.LIZ;
        animaXSurfaceDrawable.LJIIIZ = false;
        animaXSurfaceDrawable.LJIIIIZZ = this.LJIIIIZZ;
        nativeOnSurfaceCreated(this.LIZ, animaXSurfaceDrawable);
    }

    public final void LJJIFFI(String str) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetJson(this.LIZ, str);
        InterfaceC2338771Ga0 interfaceC2338771Ga0 = (InterfaceC2338771Ga0) this.LIZIZ.LJFF.LIZ.LIZ(InterfaceC2338771Ga0.class);
        if (interfaceC2338771Ga0 != null) {
            interfaceC2338771Ga0.LJ();
            InterfaceC2338771Ga0.LIZ.LIZ = "json";
        }
    }

    public final void LJJIJIIJI(String str) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetSrc(this.LIZ, str);
        InterfaceC2338771Ga0 interfaceC2338771Ga0 = (InterfaceC2338771Ga0) this.LIZIZ.LJFF.LIZ.LIZ(InterfaceC2338771Ga0.class);
        if (str != null && interfaceC2338771Ga0 != null) {
            interfaceC2338771Ga0.LJ();
            InterfaceC2338771Ga0.LIZ.LIZ = str;
        }
    }

    public final void LJIIJJI(float f, float f2) {
        if (!LIZIZ()) {
            return;
        }
        nativeOnTap(this.LIZ, f, f2);
    }

    public final void LJIILJJIL(int i, int i2) {
        if (!LIZIZ()) {
            return;
        }
        nativePlaySegment(this.LIZ, i, i2);
    }

    public final void LJJIJL(boolean z, boolean z2) {
        if (!LIZIZ()) {
            return;
        }
        nativeSetSurfaceDestroyed(this.LIZ, z, z2);
    }

    public final void LJJIZ(boolean z, int[] iArr) {
        if (!LIZIZ()) {
            return;
        }
        nativeSubscribeUpdateEvents(this.LIZ, iArr, z);
    }
}
