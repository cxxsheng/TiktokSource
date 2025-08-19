package kotlin.jvm.internal;

import X.C0RB7;
import X.C1761800vq3;
import X.C705580RfF;
import X.InterfaceC1766930vyK;
import X.InterfaceC1767150vyg;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS0S0221001_35 extends Lambda implements Function0 {
    public final int $t;
    public float f5;
    public int i4;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0221001_35 aLambdaS0S0221001_35) {
        ((LiteCamVECameraController) aLambdaS0S0221001_35.l1).x = aLambdaS0S0221001_35.f5;
        C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZOOM maxZoom:");
        sb.append(((LiteCamVECameraController) aLambdaS0S0221001_35.l1).x);
        c1761800vq3.LIZ(StringBuilderCache.release(sb));
        ((ArrayList) ((LiteCamVECameraController) aLambdaS0S0221001_35.l1).B).clear();
        List list = (List) aLambdaS0S0221001_35.l0;
        if (list != null) {
            ((ArrayList) ((LiteCamVECameraController) aLambdaS0S0221001_35.l1).B).addAll(list);
        }
        List<InterfaceC1766930vyK> list2 = ((LiteCamVECameraController) aLambdaS0S0221001_35.l1).F;
        int i = aLambdaS0S0221001_35.i4;
        boolean z = aLambdaS0S0221001_35.z3;
        boolean z2 = aLambdaS0S0221001_35.z2;
        float f = aLambdaS0S0221001_35.f5;
        List<Integer> list3 = (List) aLambdaS0S0221001_35.l0;
        Iterator<InterfaceC1766930vyK> it = list2.iterator();
        while (it.hasNext()) {
            it.next().onZoomSupport(i, z, z2, f, list3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0221001_35 aLambdaS0S0221001_35) {
        if (C0RB7.LIZ && ((BizApiCameraController) aLambdaS0S0221001_35.l1).LLLIIL()) {
            BizApiCameraController bizApiCameraController = (BizApiCameraController) aLambdaS0S0221001_35.l1;
            float f = aLambdaS0S0221001_35.f5;
            if (f > 10.0f) {
                f = 10.0f;
            }
            bizApiCameraController.z = f;
        } else {
            ((BizApiCameraController) aLambdaS0S0221001_35.l1).z = aLambdaS0S0221001_35.f5;
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZOOM maxZoom:");
        sb.append(((BizApiCameraController) aLambdaS0S0221001_35.l1).z);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        ((ArrayList) ((BizApiCameraController) aLambdaS0S0221001_35.l1).D).clear();
        List list = (List) aLambdaS0S0221001_35.l0;
        if (list != null) {
            ((ArrayList) ((BizApiCameraController) aLambdaS0S0221001_35.l1).D).addAll(list);
        }
        List<InterfaceC1767150vyg> list2 = ((BizApiCameraController) aLambdaS0S0221001_35.l1).N;
        int i = aLambdaS0S0221001_35.i4;
        boolean z = aLambdaS0S0221001_35.z3;
        boolean z2 = aLambdaS0S0221001_35.z2;
        float f2 = aLambdaS0S0221001_35.f5;
        List<Integer> list3 = (List) aLambdaS0S0221001_35.l0;
        Iterator<InterfaceC1767150vyg> it = list2.iterator();
        while (it.hasNext()) {
            it.next().onZoomSupport(i, z, z2, f2, list3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0221001_35 aLambdaS0S0221001_35) {
        if (C0RB7.LIZ && ((VECameraController) aLambdaS0S0221001_35.l1).LLLIIL()) {
            VECameraController vECameraController = (VECameraController) aLambdaS0S0221001_35.l1;
            float f = aLambdaS0S0221001_35.f5;
            if (f > 10.0f) {
                f = 10.0f;
            }
            vECameraController.D = f;
        } else {
            ((VECameraController) aLambdaS0S0221001_35.l1).D = aLambdaS0S0221001_35.f5;
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZOOM maxZoom:");
        sb.append(((VECameraController) aLambdaS0S0221001_35.l1).D);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        ((ArrayList) ((VECameraController) aLambdaS0S0221001_35.l1).K).clear();
        List list = (List) aLambdaS0S0221001_35.l0;
        if (list != null) {
            ((ArrayList) ((VECameraController) aLambdaS0S0221001_35.l1).K).addAll(list);
        }
        List<InterfaceC1767150vyg> list2 = ((VECameraController) aLambdaS0S0221001_35.l1).U;
        int i = aLambdaS0S0221001_35.i4;
        boolean z = aLambdaS0S0221001_35.z3;
        boolean z2 = aLambdaS0S0221001_35.z2;
        float f2 = aLambdaS0S0221001_35.f5;
        List<Integer> list3 = (List) aLambdaS0S0221001_35.l0;
        Iterator<InterfaceC1767150vyg> it = list2.iterator();
        while (it.hasNext()) {
            it.next().onZoomSupport(i, z, z2, f2, list3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0221001_35(LiteCamVECameraController liteCamVECameraController, LiteCamVECameraController liteCamVECameraController2, float f, List<Integer> list, int i, boolean z, boolean z2) {
        super(0);
        this.$t = z2 ? 1 : 0;
        this.l1 = liteCamVECameraController;
        this.f5 = liteCamVECameraController2;
        this.l0 = f;
        this.i4 = list;
        this.z3 = i;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0221001_35(BizApiCameraController bizApiCameraController, BizApiCameraController bizApiCameraController2, float f, List<Integer> list, int i, boolean z, boolean z2) {
        super(0);
        this.$t = z2 ? 1 : 0;
        this.l1 = bizApiCameraController;
        this.f5 = bizApiCameraController2;
        this.l0 = f;
        this.i4 = list;
        this.z3 = i;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0221001_35(VECameraController vECameraController, VECameraController vECameraController2, float f, List<Integer> list, int i, boolean z, boolean z2) {
        super(0);
        this.$t = z2 ? 1 : 0;
        this.l1 = vECameraController;
        this.f5 = vECameraController2;
        this.l0 = f;
        this.i4 = list;
        this.z3 = i;
        this.z2 = z;
    }
}
