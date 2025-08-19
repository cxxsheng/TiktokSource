package com.ss.texturerender.effect.vr.director;

import android.opengl.Matrix;
import android.os.Bundle;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes47.dex */
public class TouchDirector extends GestureDetector.SimpleOnGestureListener implements IDirector {
    public DeviceOrientation mDeviceOriToScreenOri;
    public DeviceOrientation mDeviceOrientation;
    public float mDiffX;
    public float mDiffY;
    public Display mDisplay;
    public float mRadius;
    public float[] mRotationMatrix;
    public boolean mSensorEnabled = true;

    public enum DeviceOrientation {
        PORTRAIT,
        LANDSCAPE_LEFT,
        UPSIDE_DOWN,
        LANDSCAPE_RIGHT
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void setParam(Bundle bundle) {
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void stop() {
    }

    public float getDiffX() {
        return this.mDiffX;
    }

    public float getDiffY() {
        return this.mDiffY;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void reset() {
        this.mDiffX = 0.0f;
        this.mDiffY = 0.0f;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void start() {
        float[] fArr = new float[16];
        this.mRotationMatrix = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    /* renamed from: com.ss.texturerender.effect.vr.director.TouchDirector$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation;

        static {
            int[] iArr = new int[DeviceOrientation.values().length];
            $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation = iArr;
            try {
                iArr[DeviceOrientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.vr.director.TouchDirector$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation[DeviceOrientation.LANDSCAPE_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.texturerender.ef.vr.director.TouchDirector$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation[DeviceOrientation.UPSIDE_DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.texturerender.ef.vr.director.TouchDirector$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation[DeviceOrientation.LANDSCAPE_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.texturerender.ef.vr.director.TouchDirector$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public void setRadius(float f) {
        this.mRadius = f;
    }

    public TouchDirector(Display display) {
        DeviceOrientation deviceOrientation = DeviceOrientation.PORTRAIT;
        this.mDeviceOrientation = deviceOrientation;
        this.mDeviceOriToScreenOri = deviceOrientation;
        this.mDisplay = display;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void getView(float[] fArr, int i) {
        System.arraycopy(this.mRotationMatrix, 0, fArr, i, fArr.length - i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateDeviceOrientation(int r4, boolean r5) {
        /*
            r3 = this;
            r3.mSensorEnabled = r5
            r2 = 315(0x13b, float:4.41E-43)
            if (r4 < r2) goto L2c
            r0 = 360(0x168, float:5.04E-43)
            if (r4 < r0) goto L4f
        La:
            android.view.Display r0 = r3.mDisplay
            if (r0 == 0) goto L2b
            com.ss.texturerender.effect.vr.director.TouchDirector$DeviceOrientation r0 = r3.mDeviceOrientation
            int r1 = r0.ordinal()
            android.view.Display r0 = r3.mDisplay
            int r0 = r0.getRotation()
            int r1 = r1 - r0
            if (r1 >= 0) goto L23
            com.ss.texturerender.effect.vr.director.TouchDirector$DeviceOrientation[] r0 = com.ss.texturerender.effect.vr.director.TouchDirector.DeviceOrientation.values()
            int r0 = r0.length
            int r1 = r1 + r0
        L23:
            com.ss.texturerender.effect.vr.director.TouchDirector$DeviceOrientation[] r0 = com.ss.texturerender.effect.vr.director.TouchDirector.DeviceOrientation.values()
            r0 = r0[r1]
            r3.mDeviceOriToScreenOri = r0
        L2b:
            return
        L2c:
            r0 = 45
            if (r4 < 0) goto La
            if (r4 < r0) goto L4f
            r1 = 135(0x87, float:1.89E-43)
            if (r4 < r0) goto La
            if (r4 >= r1) goto L3d
            com.ss.texturerender.effect.vr.director.TouchDirector$DeviceOrientation r0 = com.ss.texturerender.effect.vr.director.TouchDirector.DeviceOrientation.LANDSCAPE_RIGHT
            r3.mDeviceOrientation = r0
            goto La
        L3d:
            r0 = 225(0xe1, float:3.15E-43)
            if (r4 < r1) goto La
            if (r4 >= r0) goto L48
            com.ss.texturerender.effect.vr.director.TouchDirector$DeviceOrientation r0 = com.ss.texturerender.effect.vr.director.TouchDirector.DeviceOrientation.UPSIDE_DOWN
            r3.mDeviceOrientation = r0
            goto La
        L48:
            if (r4 >= r2) goto La
            com.ss.texturerender.effect.vr.director.TouchDirector$DeviceOrientation r0 = com.ss.texturerender.effect.vr.director.TouchDirector.DeviceOrientation.LANDSCAPE_LEFT
            r3.mDeviceOrientation = r0
            goto La
        L4f:
            com.ss.texturerender.effect.vr.director.TouchDirector$DeviceOrientation r0 = com.ss.texturerender.effect.vr.director.TouchDirector.DeviceOrientation.PORTRAIT
            r3.mDeviceOrientation = r0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.vr.director.TouchDirector.updateDeviceOrientation(int, boolean):void");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3 = this.mRadius;
        float f4 = (float) (((f / f3) / 3.141592653589793d) * 180.0d);
        float f5 = (float) (((f2 / f3) / 3.141592653589793d) * 180.0d);
        if (!this.mSensorEnabled) {
            this.mDiffX += f5;
            this.mDiffY += f4;
            return true;
        }
        int i = AnonymousClass1.$SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation[this.mDeviceOriToScreenOri.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.mDiffX -= f4;
                        this.mDiffY += f5;
                    }
                    return true;
                }
                this.mDiffX -= f5;
                this.mDiffY -= f4;
                return true;
            }
            this.mDiffX += f4;
            this.mDiffY -= f5;
            return true;
        }
        this.mDiffX += f5;
        this.mDiffY += f4;
        return true;
    }
}
