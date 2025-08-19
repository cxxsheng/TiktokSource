package kotlin.jvm.internal;

import X.C0RM2;
import X.C1766870vyE;
import X.C1767280vyt;
import X.C705110ReU;
import X.InterfaceC1766890vyG;
import X.InterfaceC1766990vyQ;
import X.InterfaceC1767010vyS;
import X.InterfaceC629560Ofv;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import com.ss.android.vesdk.VECameraCapture;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes30.dex */
public class ALambdaS9S1102000_35 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1102000_35 aLambdaS9S1102000_35) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        final BizApiCameraController bizApiCameraController = (BizApiCameraController) aLambdaS9S1102000_35.l1;
        int i = aLambdaS9S1102000_35.i3;
        int i2 = aLambdaS9S1102000_35.i2;
        String str = aLambdaS9S1102000_35.s0;
        Function3<? super Integer, ? super Integer, ? super String, Unit> function3 = bizApiCameraController.f7463O;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), str);
        }
        if (i != 0) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 5 && (interfaceC1767010vyS = bizApiCameraController.f7464m) != null) {
                        interfaceC1767010vyS.LJIJ();
                    }
                } else {
                    InterfaceC1767010vyS interfaceC1767010vyS2 = bizApiCameraController.f7464m;
                    if (interfaceC1767010vyS2 != null) {
                        interfaceC1767010vyS2.LJIILIIL();
                    }
                }
            } else {
                if (C705110ReU.LIZJ(bizApiCameraController)) {
                    bizApiCameraController.w.LIZJ();
                }
                bizApiCameraController.w.queryZoomAbility(bizApiCameraController.LLLIIL());
                bizApiCameraController.LLILLL().LIZJ();
                bizApiCameraController.w.LLIIZ(new C0RM2() { // from class: X.0vym
                });
            }
        } else {
            InterfaceC1767010vyS interfaceC1767010vyS3 = bizApiCameraController.f7464m;
            if (interfaceC1767010vyS3 != null) {
                interfaceC1767010vyS3.LJIJI();
            }
            Iterator<InterfaceC1766990vyQ> it = bizApiCameraController.h.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            VECameraCapture vECameraCapture = bizApiCameraController.w;
            InterfaceC629560Ofv interfaceC629560Ofv = new InterfaceC629560Ofv() { // from class: X.0vyj
                @Override // X.InterfaceC629560Ofv
                public final void getISORange(int[] iArr) {
                    BizApiCameraController bizApiCameraController2 = bizApiCameraController;
                    bizApiCameraController2.f7462J = iArr[0];
                    bizApiCameraController2.I = iArr[1];
                }
            };
            C1767280vyt c1767280vyt = vECameraCapture.k;
            c1767280vyt.getClass();
            TECameraServer.INSTANCE.getISORange(c1767280vyt, interfaceC629560Ofv);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1102000_35 aLambdaS9S1102000_35) {
        final LiteCamVECameraController liteCamVECameraController = (LiteCamVECameraController) aLambdaS9S1102000_35.l1;
        int i = aLambdaS9S1102000_35.i3;
        if (i != 0) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        liteCamVECameraController.getClass();
                    } else {
                        InterfaceC1766890vyG interfaceC1766890vyG = liteCamVECameraController.n;
                        if (interfaceC1766890vyG != null) {
                            interfaceC1766890vyG.LJIJ();
                        }
                    }
                } else {
                    InterfaceC1766890vyG interfaceC1766890vyG2 = liteCamVECameraController.n;
                    if (interfaceC1766890vyG2 != null) {
                        interfaceC1766890vyG2.LJIILIIL();
                    }
                }
            } else {
                liteCamVECameraController.getClass();
                if (C1766870vyE.LIZIZ(liteCamVECameraController)) {
                    liteCamVECameraController.LJIIL().LIZJ();
                }
                liteCamVECameraController.LJIIL().queryZoomAbility(liteCamVECameraController.LJIILL());
                liteCamVECameraController.LJIILJJIL().LIZJ();
                liteCamVECameraController.LJIIL().LLIIZ(new C0RM2() { // from class: X.0vyO
                });
            }
        } else {
            InterfaceC1766890vyG interfaceC1766890vyG3 = liteCamVECameraController.n;
            if (interfaceC1766890vyG3 != null) {
                interfaceC1766890vyG3.LJIJI();
            }
            Iterator<InterfaceC1766990vyQ> it = liteCamVECameraController.k.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            VECameraCapture vECameraCaptureLJIIL = liteCamVECameraController.LJIIL();
            InterfaceC629560Ofv interfaceC629560Ofv = new InterfaceC629560Ofv() { // from class: X.0vyN
                @Override // X.InterfaceC629560Ofv
                public final void getISORange(int[] iArr) {
                    liteCamVECameraController.getClass();
                    liteCamVECameraController.getClass();
                }
            };
            C1767280vyt c1767280vyt = vECameraCaptureLJIIL.k;
            c1767280vyt.getClass();
            TECameraServer.INSTANCE.getISORange(c1767280vyt, interfaceC629560Ofv);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S1102000_35 aLambdaS9S1102000_35) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        final VECameraController vECameraController = (VECameraController) aLambdaS9S1102000_35.l1;
        int i = aLambdaS9S1102000_35.i3;
        int i2 = aLambdaS9S1102000_35.i2;
        String str = aLambdaS9S1102000_35.s0;
        Function3<? super Integer, ? super Integer, ? super String, Unit> function3 = vECameraController.V;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), str);
        }
        if (i != 0) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 5 && (interfaceC1767010vyS = vECameraController.p) != null) {
                        interfaceC1767010vyS.LJIJ();
                    }
                } else {
                    InterfaceC1767010vyS interfaceC1767010vyS2 = vECameraController.p;
                    if (interfaceC1767010vyS2 != null) {
                        interfaceC1767010vyS2.LJIILIIL();
                    }
                }
            } else {
                if (C705110ReU.LIZJ(vECameraController)) {
                    vECameraController.A.LIZJ();
                }
                vECameraController.A.queryZoomAbility(vECameraController.LLLIIL());
                vECameraController.LLILLL().LIZJ();
                vECameraController.A.LLIIZ(new C0RM2() { // from class: X.0vyo
                });
            }
        } else {
            InterfaceC1767010vyS interfaceC1767010vyS3 = vECameraController.p;
            if (interfaceC1767010vyS3 != null) {
                interfaceC1767010vyS3.LJIJI();
            }
            Iterator<InterfaceC1766990vyQ> it = vECameraController.k.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            VECameraCapture vECameraCapture = vECameraController.A;
            InterfaceC629560Ofv interfaceC629560Ofv = new InterfaceC629560Ofv() { // from class: X.0vyk
                @Override // X.InterfaceC629560Ofv
                public final void getISORange(int[] iArr) {
                    VECameraController vECameraController2 = vECameraController;
                    vECameraController2.Q = iArr[0];
                    vECameraController2.P = iArr[1];
                }
            };
            C1767280vyt c1767280vyt = vECameraCapture.k;
            c1767280vyt.getClass();
            TECameraServer.INSTANCE.getISORange(c1767280vyt, interfaceC629560Ofv);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1102000_35(VECameraController vECameraController, int i, int i2, String str, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = vECameraController;
        this.i3 = i;
        this.i2 = i2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1102000_35(BizApiCameraController bizApiCameraController, int i, int i2, String str, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = bizApiCameraController;
        this.i3 = i;
        this.i2 = i2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1102000_35(LiteCamVECameraController liteCamVECameraController, int i, int i2, String str, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = liteCamVECameraController;
        this.i3 = i;
        this.i2 = i2;
        this.s0 = str;
    }
}
