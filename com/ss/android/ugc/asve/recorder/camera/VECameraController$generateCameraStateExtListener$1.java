package com.ss.android.ugc.asve.recorder.camera;

import X.C1765340vvl;
import X.C1767060vyX;
import X.C705110ReU;
import X.C705580RfF;
import X.InterfaceC1761530vpc;
import X.InterfaceC1767010vyS;
import X.InterfaceC703850RcS;
import X.InterfaceC704500RdV;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS124S0201000_35;
import kotlin.jvm.internal.ALambdaS9S1102000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VECameraController$generateCameraStateExtListener$1 implements VEListener.VECameraStateExtListener {
    public int LIZ = -9999;
    public String LIZIZ = "";
    public final /* synthetic */ VECameraController LIZJ;
    public final /* synthetic */ boolean LIZLLL;

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final /* synthetic */ void onInfoForTrack(int i, int i2, String str, long j) {
        VEListener.VECameraStateExtListener.CC.$default$onInfoForTrack(this, i, i2, str, j);
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
    public final void cameraOpenSuccess() {
        if (this.LIZJ.g.invoke().booleanValue()) {
            return;
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager switchBetweenDual=");
        sb.append(this.LIZLLL);
        sb.append(" VECameraController.cameraOpenSuccess");
        c705580RfF.logD(StringBuilderCache.release(sb));
        InterfaceC1767010vyS interfaceC1767010vyS = this.LIZJ.p;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJIILL();
        }
        if (!this.LIZLLL) {
            this.LIZJ.startPreview();
        }
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
    public final void cameraOpenFailed(int i) {
        if (this.LIZJ.g.invoke().booleanValue()) {
            return;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS124S0201000_35(this.LIZJ, this, i, 2));
    }

    public VECameraController$generateCameraStateExtListener$1(VECameraController vECameraController, boolean z) {
        this.LIZJ = vECameraController;
        this.LIZLLL = z;
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final void onError(int i, String str) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        if (this.LIZJ.g.invoke().booleanValue()) {
            return;
        }
        this.LIZ = i;
        if (str != null) {
            this.LIZIZ = str;
        }
        if ((i != -417 && i != -416) || (interfaceC1767010vyS = this.LIZJ.p) == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        interfaceC1767010vyS.LJIIIIZZ(i, str);
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final void onInfo(int i, int i2, String str) {
        Function0<Unit> function0;
        ArrayList supportedSizes;
        String strSubstring;
        VECameraSettings.CAMERA_TYPE cameraType;
        if (this.LIZJ.g.invoke().booleanValue()) {
            return;
        }
        if (i == 2) {
            VECameraController vECameraController = this.LIZJ;
            vECameraController.u = i2;
            CameraTypeUtils.LIZ.setCurrentCameraType(i2);
            vECameraController.f8357t = true;
            vECameraController.L = 0.0f;
            vECameraController.M = 0.0f;
            vECameraController.N = 1.0f;
            VECameraSettings vECameraSettings = vECameraController.A.a;
            if (vECameraSettings != null && (cameraType = vECameraSettings.getCameraType()) != null) {
                vECameraController.C.setCameraType(cameraType);
                vECameraController.C.setConfigCameraType(cameraType);
            }
            Iterator<InterfaceC704500RdV> it = vECameraController.f8356m.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(vECameraController.u);
            }
        } else if (i == 3) {
            InterfaceC1761530vpc interfaceC1761530vpc = this.LIZJ.h;
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZ("first_frame_captured_to_surface_created", "first_frame_captured_to_effect_first_frame", "first_frame_captured_to_first_frame_render");
            }
            VECameraController vECameraController2 = this.LIZJ;
            vECameraController2.getClass();
            if (C705110ReU.LIZJ(vECameraController2)) {
                vECameraController2.A.LIZJ();
            }
            vECameraController2.A.queryZoomAbility(vECameraController2.LLLIIL());
            Iterator<InterfaceC703850RcS> it2 = vECameraController2.l.iterator();
            while (it2.hasNext()) {
                it2.next().LIZJ();
            }
        } else if (i == 5 && (function0 = this.LIZJ.n) != null) {
            function0.invoke();
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS9S1102000_35(this.LIZJ, i, i2, str, 2));
        VECameraController vECameraController3 = this.LIZJ;
        if (vECameraController3.i && i == 1) {
            Bundle bundleLJJII = vECameraController3.A.LJJII();
            if (bundleLJJII.containsKey("support_picture_sizes")) {
                supportedSizes = bundleLJJII.getParcelableArrayList("support_picture_sizes");
            } else {
                supportedSizes = null;
            }
            VECameraController vECameraController4 = this.LIZJ;
            if (vECameraController4.q == null) {
                vECameraController4.q = new C1767060vyX(0);
            }
            if (supportedSizes != null && !supportedSizes.isEmpty()) {
                VESize vESizeLIZ = C1765340vvl.LIZ(supportedSizes, null);
                C1767060vyX c1767060vyX = this.LIZJ.q;
                if (c1767060vyX != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(vESizeLIZ.width);
                    sb.append('*');
                    sb.append(vESizeLIZ.height);
                    c1767060vyX.LIZ = StringBuilderCache.release(sb);
                }
                VESize vESizeLIZ2 = C1765340vvl.LIZ(supportedSizes, VESize.Ratio.RATIO_4_3);
                C1767060vyX c1767060vyX2 = this.LIZJ.q;
                if (c1767060vyX2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(vESizeLIZ2.width);
                    sb2.append('*');
                    sb2.append(vESizeLIZ2.height);
                    c1767060vyX2.LIZIZ = StringBuilderCache.release(sb2);
                }
                VESize vESizeLIZ3 = C1765340vvl.LIZ(supportedSizes, VESize.Ratio.RATIO_16_9);
                C1767060vyX c1767060vyX3 = this.LIZJ.q;
                if (c1767060vyX3 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(vESizeLIZ3.width);
                    sb3.append('*');
                    sb3.append(vESizeLIZ3.height);
                    c1767060vyX3.LIZJ = StringBuilderCache.release(sb3);
                }
                Intrinsics.checkNotNullParameter(supportedSizes, "supportedSizes");
                StringBuilder sb4 = new StringBuilder();
                Iterator it3 = supportedSizes.iterator();
                while (it3.hasNext()) {
                    TEFrameSizei tEFrameSizei = (TEFrameSizei) it3.next();
                    if (Math.min(tEFrameSizei.a, tEFrameSizei.b) >= 1100) {
                        sb4.append(tEFrameSizei.a);
                        sb4.append("x");
                        sb4.append(tEFrameSizei.b);
                        sb4.append(',');
                    }
                }
                if (sb4.length() == 0) {
                    strSubstring = "";
                } else {
                    strSubstring = sb4.substring(0, sb4.length() - 1);
                }
                C1767060vyX c1767060vyX4 = this.LIZJ.q;
                if (c1767060vyX4 != null) {
                    c1767060vyX4.LJ = strSubstring;
                }
            }
        }
    }
}
