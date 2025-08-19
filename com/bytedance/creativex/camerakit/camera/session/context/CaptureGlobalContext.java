package com.bytedance.creativex.camerakit.camera.session.context;

import X.C0RSH;
import X.C0RSJ;
import X.C704160Rcx;
import X.C705110ReU;
import X.InterfaceC704850Re4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class CaptureGlobalContext implements C0RSH {
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public InterfaceC704850Re4 LIZ = new C0RSJ(new C704160Rcx());
    public final C705110ReU LIZIZ = C705110ReU.LIZ;
    public Function0<Boolean> LJI = AFLambdaS314S0000000_16.get$arr$(23);

    @Override // X.C0RSH
    public final void LJFF() {
    }

    @Override // X.C0RSH
    public final int LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0RSH
    public final C705110ReU LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0RSH
    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.C0RSH
    public final boolean LIZLLL() {
        return this.LJ;
    }

    @Override // X.C0RSH
    public final InterfaceC704850Re4 LJ() {
        return this.LIZ;
    }

    @Override // X.C0RSH
    public final boolean LJI() {
        return this.LJFF;
    }

    @Override // X.C0RSH
    public final Function0<Boolean> LJII() {
        return this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableTakePhotoRatioType:");
        sb.append(this.LIZJ);
        sb.append(", useVeBlurReplaceNative:");
        sb.append(this.LJ);
        sb.append(", changePreviewParallel:");
        sb.append(this.LJFF);
        sb.append(", forbidOpenCameraInBackground:");
        sb.append(this.LJI.invoke().booleanValue());
        sb.append(", enableSoftEncodeAcc:");
        sb.append(false);
        sb.append(", enableCloseMicWhenCameraClosed:");
        sb.append(false);
        return StringBuilderCache.release(sb);
    }
}
