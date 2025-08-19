package com.bytedance.creativex.litecam.camera;

import X.C1761800vq3;
import X.C1766870vyE;
import X.C1767000vyR;
import X.InterfaceC1766890vyG;
import X.InterfaceC704500RdV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.vesdk.VEListener;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS124S0201000_35;
import kotlin.jvm.internal.ALambdaS9S1102000_35;

/* loaded from: classes30.dex */
public final class LiteCamVECameraController$generateCameraStateListener$1 implements VEListener.VECameraStateExtListener {
    public int LIZ = -9999;
    public String LIZIZ = "";
    public final /* synthetic */ LiteCamVECameraController LIZJ;
    public final /* synthetic */ boolean LIZLLL;

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final /* synthetic */ void onInfoForTrack(int i, int i2, String str, long j) {
        VEListener.VECameraStateExtListener.CC.$default$onInfoForTrack(this, i, i2, str, j);
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
    public final void cameraOpenSuccess() {
        if (this.LIZJ.f.invoke().booleanValue()) {
            C1761800vq3.LIZ.LIZ("cameraOpenSuccess intercepted");
            return;
        }
        C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
        c1761800vq3.LIZ("cameraOpenSuccess");
        InterfaceC1766890vyG interfaceC1766890vyG = this.LIZJ.n;
        if (interfaceC1766890vyG != null) {
            interfaceC1766890vyG.LJIILL();
        }
        if (!this.LIZLLL) {
            LiteCamVECameraController liteCamVECameraController = this.LIZJ;
            synchronized (liteCamVECameraController.q) {
                liteCamVECameraController.u = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cameraOpenSuccess startPreview startPreviewBeforePipeline=");
                sb.append(liteCamVECameraController.D);
                sb.append(" pipelineReady=");
                sb.append(liteCamVECameraController.s);
                sb.append(" pipelineAttached=");
                sb.append(liteCamVECameraController.f7471t);
                sb.append(' ');
                c1761800vq3.LIZ(StringBuilderCache.release(sb));
                if (liteCamVECameraController.D || liteCamVECameraController.s) {
                    liteCamVECameraController.LJIIJJI();
                }
            }
        }
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
    public final void cameraOpenFailed(int i) {
        if (this.LIZJ.f.invoke().booleanValue()) {
            C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cameraOpenFailed intercepted cameraType=");
            sb.append(i);
            c1761800vq3.logE(StringBuilderCache.release(sb));
            return;
        }
        C1761800vq3 c1761800vq32 = C1761800vq3.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cameraOpenFailed cameraType=");
        sb2.append(i);
        c1761800vq32.logE(StringBuilderCache.release(sb2));
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS124S0201000_35(this.LIZJ, i, this, 1));
    }

    public LiteCamVECameraController$generateCameraStateListener$1(boolean z, LiteCamVECameraController liteCamVECameraController) {
        this.LIZJ = liteCamVECameraController;
        this.LIZLLL = z;
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final void onError(int i, String str) {
        if (this.LIZJ.f.invoke().booleanValue()) {
            C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError intercepted ret=");
            sb.append(i);
            sb.append(" msg=");
            sb.append(str);
            c1761800vq3.logE(StringBuilderCache.release(sb));
            return;
        }
        C1761800vq3 c1761800vq32 = C1761800vq3.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onError ret=");
        sb2.append(i);
        sb2.append(" msg=");
        sb2.append(str);
        c1761800vq32.logE(StringBuilderCache.release(sb2));
        this.LIZ = i;
        if (str != null) {
            this.LIZIZ = str;
        }
        if (i != -417 && i != -416) {
            if (i != -409 && i != -407 && i != 3) {
                return;
            }
            LiteCamVECameraController liteCamVECameraController = this.LIZJ;
            if (str == null) {
                str = "";
            }
            liteCamVECameraController.LJFF(-1, i, str);
            return;
        }
        InterfaceC1766890vyG interfaceC1766890vyG = this.LIZJ.n;
        if (interfaceC1766890vyG == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        interfaceC1766890vyG.LJIJJLI(str);
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final void onInfo(int i, int i2, String str) {
        Function0<Unit> function0;
        if (this.LIZJ.f.invoke().booleanValue()) {
            C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInfo intercepted infoType=");
            sb.append(i);
            sb.append(" ext=");
            sb.append(i2);
            sb.append(" msg=");
            sb.append(str);
            c1761800vq3.LIZ(StringBuilderCache.release(sb));
            return;
        }
        C1761800vq3 c1761800vq32 = C1761800vq3.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onInfo infoType=");
        sb2.append(i);
        sb2.append(" ext=");
        sb2.append(i2);
        sb2.append(" msg=");
        sb2.append(str);
        c1761800vq32.LIZ(StringBuilderCache.release(sb2));
        if (i == 2) {
            LiteCamVECameraController liteCamVECameraController = this.LIZJ;
            liteCamVECameraController.p = i2;
            C1767000vyR.LIZ = i2;
            liteCamVECameraController.o = true;
            liteCamVECameraController.C = 0.0f;
            Iterator<InterfaceC704500RdV> it = liteCamVECameraController.l.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(liteCamVECameraController.p);
            }
        } else if (i == 3) {
            LiteCamVECameraController liteCamVECameraController2 = this.LIZJ;
            liteCamVECameraController2.getClass();
            if (C1766870vyE.LIZIZ(liteCamVECameraController2)) {
                liteCamVECameraController2.LJIIL().LIZJ();
            }
            liteCamVECameraController2.LJIIL().queryZoomAbility(liteCamVECameraController2.LJIILL());
            liteCamVECameraController2.G.LIZJ();
        } else if (i == 5 && (function0 = this.LIZJ.f7470m) != null) {
            function0.invoke();
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS9S1102000_35(this.LIZJ, i, i2, str, 1));
    }
}
