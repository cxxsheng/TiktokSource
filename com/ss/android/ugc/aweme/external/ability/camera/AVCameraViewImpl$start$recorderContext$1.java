package com.ss.android.ugc.aweme.external.ability.camera;

import X.AbstractC705660RfN;
import X.C705450Rf2;
import android.view.SurfaceHolder;
import com.ss.android.ugc.asve.constant.AS_CAMERA_LENS_FACING;
import com.ss.android.ugc.asve.constant.AS_CAMERA_OPTION_FLAG;
import com.ss.android.ugc.asve.context.IASCameraContext;
import com.ss.android.ugc.aweme.services.external.ability.camera.IAVRecorderContext;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VESize;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AVCameraViewImpl$start$recorderContext$1 extends AbstractC705660RfN {
    public final C705450Rf2 LIZ;
    public final Function0<Boolean> LIZIZ = AFLambdaS314S0000000_16.get$arr$(215);
    public final /* synthetic */ IAVRecorderContext LIZJ;

    @Override // X.AbstractC705660RfN, X.InterfaceC1764460vuL
    public final Function0<Boolean> LJIIL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1764460vuL
    public final IASCameraContext getCameraContext() {
        return this.LIZ;
    }

    @Override // X.AbstractC705660RfN, X.InterfaceC1764460vuL
    public final boolean getEnableAudioRecord() {
        return this.LIZJ.getEnableAudioRecord();
    }

    @Override // X.InterfaceC1764460vuL
    public final SurfaceHolder getSurfaceHolder() {
        return this.LIZJ.getSurfaceHolder();
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean isAutoPreview() {
        return this.LIZJ.isAutoPreview();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Rf2] */
    public AVCameraViewImpl$start$recorderContext$1(final IAVRecorderContext iAVRecorderContext) {
        this.LIZJ = iAVRecorderContext;
        this.LIZ = new IASCameraContext() { // from class: X.0Rf2
            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final boolean LIZ() {
                return true;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final int[] LIZJ() {
                return new int[0];
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final boolean LIZLLL() {
                return false;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final VEDisplaySettings LJ() {
                return null;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final int LJFF() {
                return 0;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final boolean LJI() {
                return false;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final int LJII() {
                return 10;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIIIIZZ() {
                return null;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final int[] LJIIIZ() {
                return null;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIIJ() {
                return null;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIIL() {
                return null;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIILJJIL() {
                return null;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIILLIIL() {
                return null;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final byte LIZIZ() {
                return AS_CAMERA_OPTION_FLAG.AS_OPTION_FLAG_PICTURE_SIZE.getOption();
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final VECameraSettings.PREVIEW_SIZE_STRATEGY LJIIJJI() {
                return IASCameraContext.DefaultImpls.getPreviewSizeStrategy(this);
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final int[] LJIIZILJ() {
                return IASCameraContext.DefaultImpls.getTranslate(this);
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final int[] getCameraRenderSize() {
                return iAVRecorderContext.getCameraContext().getCameraRenderSize();
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final boolean getDontUseVendorCameraType() {
                return iAVRecorderContext.getCameraContext().getDontUseVendorCameraType();
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final VECameraSettings.CAMERA_MODE_TYPE getCameraModeType() {
                int i = C0UJT.LIZIZ[iAVRecorderContext.getCameraContext().getCameraModeType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            return VECameraSettings.CAMERA_MODE_TYPE.AR_MODE;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return VECameraSettings.CAMERA_MODE_TYPE.IMAGE_MODE;
                }
                return VECameraSettings.CAMERA_MODE_TYPE.VIDEO_MODE;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final AS_CAMERA_LENS_FACING getDefaultCameraFacing() {
                int i = C0UJT.LIZ[iAVRecorderContext.getCameraContext().getDefaultCameraFacing().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            return AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_WIDE;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_FRONT;
                }
                return AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_BACK;
            }

            @Override // com.ss.android.ugc.asve.context.IASCameraContext
            public final VEDisplaySettings LJIILL(VESize renderSize) {
                Intrinsics.checkNotNullParameter(renderSize, "renderSize");
                return null;
            }
        };
    }
}
