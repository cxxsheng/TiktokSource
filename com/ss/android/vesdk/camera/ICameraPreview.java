package com.ss.android.vesdk.camera;

import X.C1763750vtC;
import X.C1764030vte;
import android.graphics.SurfaceTexture;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VESize;

/* loaded from: classes30.dex */
public interface ICameraPreview {

    /* renamed from: com.ss.android.vesdk.camera.ICameraPreview$-CC, reason: invalid class name */
    /* loaded from: classes9.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$isMockCapture(ICameraPreview iCameraPreview) {
            return false;
        }
    }

    VECameraSettings LIZ();

    VESize LJIILJJIL();

    void LJIILL(SurfaceTexture surfaceTexture);

    boolean LJIILLIIL();

    boolean LJIIZILJ();

    void LJIJ(Object obj, int i);

    int LJIJI(C1763750vtC<C1764030vte> c1763750vtC);

    TECameraSettings getCameraParams();
}
