package kotlin.jvm.internal;

import X.C1761800vq3;
import android.graphics.Bitmap;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.ss.android.vesdk.VECameraSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS103S0110000_35 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS103S0110000_35 aLambdaS103S0110000_35, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setCameraAntiShake(aLambdaS103S0110000_35.z1);
        it.setRetryCnt(((BizApiCameraController) aLambdaS103S0110000_35.l0).c.getCameraContext().LJII());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS103S0110000_35 aLambdaS103S0110000_35, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS103S0110000_35.z1) {
            C1761800vq3.LIZ.logD("OptimizeAntiShake setCameraAntiShake");
        }
        it.setCameraAntiShake(aLambdaS103S0110000_35.z1);
        it.setRetryCnt(((LiteCamVECameraController) aLambdaS103S0110000_35.l0).b.getCameraContext().LJII());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS103S0110000_35 aLambdaS103S0110000_35, Object obj) {
        Bitmap exportBitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(exportBitmap, "exportBitmap");
        MomentPublishViewModel viewModel = ((ImPublishView) aLambdaS103S0110000_35.l0).getViewModel();
        if (viewModel != null) {
            viewModel.cl1(exportBitmap);
        }
        MomentPublishViewModel viewModel2 = ((ImPublishView) aLambdaS103S0110000_35.l0).getViewModel();
        if (viewModel2 != null) {
            viewModel2.gl1(((ImPublishView) aLambdaS103S0110000_35.l0).getCallback(), ((ImPublishView) aLambdaS103S0110000_35.l0).Q, aLambdaS103S0110000_35.z1);
        }
        ((ImPublishView) aLambdaS103S0110000_35.l0).Q = 0;
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0110000_35(ImPublishView imPublishView, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = imPublishView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0110000_35(boolean z, BizApiCameraController bizApiCameraController, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = bizApiCameraController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0110000_35(boolean z, LiteCamVECameraController liteCamVECameraController, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = liteCamVECameraController;
    }
}
