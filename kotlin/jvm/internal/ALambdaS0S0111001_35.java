package kotlin.jvm.internal;

import X.InterfaceC1766930vyK;
import X.InterfaceC1767150vyg;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS0S0111001_35 extends Lambda implements Function0 {
    public final int $t;
    public float f3;
    public int i2;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0111001_35 aLambdaS0S0111001_35) {
        BizApiCameraController bizApiCameraController = (BizApiCameraController) aLambdaS0S0111001_35.l0;
        float f = aLambdaS0S0111001_35.f3;
        bizApiCameraController.G = f;
        List<InterfaceC1767150vyg> list = bizApiCameraController.N;
        int i = aLambdaS0S0111001_35.i2;
        boolean z = aLambdaS0S0111001_35.z1;
        Iterator<InterfaceC1767150vyg> it = list.iterator();
        while (it.hasNext()) {
            it.next().onChange(i, f, z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0111001_35 aLambdaS0S0111001_35) {
        ((LiteCamVECameraController) aLambdaS0S0111001_35.l0).getClass();
        Iterator it = ((ArrayList) ((LiteCamVECameraController) aLambdaS0S0111001_35.l0).F).iterator();
        while (it.hasNext()) {
            ((InterfaceC1766930vyK) it.next()).onChange();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0111001_35 aLambdaS0S0111001_35) {
        VECameraController vECameraController = (VECameraController) aLambdaS0S0111001_35.l0;
        float f = aLambdaS0S0111001_35.f3;
        vECameraController.N = f;
        List<InterfaceC1767150vyg> list = vECameraController.U;
        int i = aLambdaS0S0111001_35.i2;
        boolean z = aLambdaS0S0111001_35.z1;
        Iterator<InterfaceC1767150vyg> it = list.iterator();
        while (it.hasNext()) {
            it.next().onChange(i, f, z);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0111001_35(VECameraController vECameraController, float f, int i, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = vECameraController;
        this.f3 = f;
        this.i2 = i;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0111001_35(LiteCamVECameraController liteCamVECameraController, float f, int i, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = liteCamVECameraController;
        this.f3 = f;
        this.i2 = i;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0111001_35(BizApiCameraController bizApiCameraController, float f, int i, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = bizApiCameraController;
        this.f3 = f;
        this.i2 = i;
        this.z1 = z;
    }
}
