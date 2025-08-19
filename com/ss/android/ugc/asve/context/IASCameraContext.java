package com.ss.android.ugc.asve.context;

import com.ss.android.ugc.asve.constant.AS_CAMERA_LENS_FACING;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VESize;

/* loaded from: classes9.dex */
public interface IASCameraContext {
    boolean LIZ();

    byte LIZIZ();

    int[] LIZJ();

    boolean LIZLLL();

    VEDisplaySettings LJ();

    int LJFF();

    boolean LJI();

    int LJII();

    Boolean LJIIIIZZ();

    int[] LJIIIZ();

    Boolean LJIIJ();

    VECameraSettings.PREVIEW_SIZE_STRATEGY LJIIJJI();

    Boolean LJIIL();

    boolean LJIILIIL();

    Boolean LJIILJJIL();

    VEDisplaySettings LJIILL(VESize vESize);

    Boolean LJIILLIIL();

    int[] LJIIZILJ();

    VECameraSettings.CAMERA_MODE_TYPE getCameraModeType();

    int[] getCameraRenderSize();

    AS_CAMERA_LENS_FACING getDefaultCameraFacing();

    boolean getDontUseVendorCameraType();

    public static final class DefaultImpls {
        public static int[] getTranslate(IASCameraContext iASCameraContext) {
            return new int[0];
        }

        public static VECameraSettings.PREVIEW_SIZE_STRATEGY getPreviewSizeStrategy(IASCameraContext iASCameraContext) {
            return VECameraSettings.PREVIEW_SIZE_STRATEGY.DEFAULT;
        }
    }
}
