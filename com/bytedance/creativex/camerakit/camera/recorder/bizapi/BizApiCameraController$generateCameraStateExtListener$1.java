package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.C705110ReU;
import X.C705580RfF;
import X.InterfaceC1761530vpc;
import X.InterfaceC1767010vyS;
import X.InterfaceC703850RcS;
import X.InterfaceC704500RdV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.camera.CameraTypeUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEListener;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS124S0201000_35;
import kotlin.jvm.internal.ALambdaS9S1102000_35;

/* loaded from: classes30.dex */
public final class BizApiCameraController$generateCameraStateExtListener$1 implements VEListener.VECameraStateExtListener {
    public int LIZ = -9999;
    public String LIZIZ = "";
    public final /* synthetic */ BizApiCameraController LIZJ;
    public final /* synthetic */ boolean LIZLLL;

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final /* synthetic */ void onInfoForTrack(int i, int i2, String str, long j) {
        VEListener.VECameraStateExtListener.CC.$default$onInfoForTrack(this, i, i2, str, j);
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
    public final void cameraOpenSuccess() {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append("/ VECameraController.cameraOpenSuccess");
        c705580RfF.logD(StringBuilderCache.release(sb));
        InterfaceC1767010vyS interfaceC1767010vyS = this.LIZJ.f7464m;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJIILL();
        }
        if (!this.LIZLLL) {
            this.LIZJ.startPreview();
        }
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
    public final void cameraOpenFailed(int i) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS124S0201000_35(this.LIZJ, this, i, 0));
    }

    public BizApiCameraController$generateCameraStateExtListener$1(boolean z, BizApiCameraController bizApiCameraController) {
        this.LIZJ = bizApiCameraController;
        this.LIZLLL = z;
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final void onError(int i, String str) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        this.LIZ = i;
        if (str != null) {
            this.LIZIZ = str;
        }
        if ((i != -417 && i != -416) || (interfaceC1767010vyS = this.LIZJ.f7464m) == null) {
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
        if (i == 2) {
            BizApiCameraController bizApiCameraController = this.LIZJ;
            bizApiCameraController.r = i2;
            CameraTypeUtils.LIZ.setCurrentCameraType(i2);
            bizApiCameraController.p = true;
            bizApiCameraController.E = 0.0f;
            bizApiCameraController.F = 0.0f;
            bizApiCameraController.G = 1.0f;
            Iterator<InterfaceC704500RdV> it = bizApiCameraController.j.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(bizApiCameraController.r);
            }
        } else if (i == 3) {
            InterfaceC1761530vpc interfaceC1761530vpc = this.LIZJ.f;
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZ("first_frame_captured_to_surface_created", "first_frame_captured_to_effect_first_frame", "first_frame_captured_to_first_frame_render");
            }
            BizApiCameraController bizApiCameraController2 = this.LIZJ;
            bizApiCameraController2.getClass();
            if (C705110ReU.LIZJ(bizApiCameraController2)) {
                bizApiCameraController2.w.LIZJ();
            }
            bizApiCameraController2.w.queryZoomAbility(bizApiCameraController2.LLLIIL());
            Iterator<InterfaceC703850RcS> it2 = bizApiCameraController2.i.iterator();
            while (it2.hasNext()) {
                it2.next().LIZJ();
            }
        } else if (i == 5 && (function0 = this.LIZJ.k) != null) {
            function0.invoke();
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS9S1102000_35(this.LIZJ, i, i2, str, 0));
    }
}
