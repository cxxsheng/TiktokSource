package com.ss.android.ugc.aweme.shortvideo.record;

import X.C701470RWs;
import X.C704070Rco;
import X.C705430Rf0;
import X.InterfaceC1763120vsB;
import X.InterfaceC1764460vuL;
import X.InterfaceC1764510vuQ;
import X.InterfaceC1764530vuS;
import android.content.Context;
import android.view.SurfaceHolder;
import com.ss.android.ugc.asve.context.IASCameraContext;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.vesdk.VESize;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecorderContext implements InterfaceC1764460vuL {
    public final Context LIZ;
    public final CameraComponentModel LIZIZ;
    public final Function0<Workspace> LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public C705430Rf0 LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final ASRecorderWorkspaceProvider LJIIL;
    public final C701470RWs LJIILIIL;
    public final C704070Rco LJIILJJIL;
    public final Pair<Integer, Integer> LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public Function0<Boolean> LJIJI;
    public boolean LJIJJ;
    public final boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public final boolean LJJII;
    public boolean LJJIII;
    public boolean LJJIIJ;
    public final int LJJIIJZLJL;
    public Function0<Boolean> LJJIIZ;
    public boolean LJJIIZI;
    public Function0<Unit> LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public VESize LJJIJIL;
    public Function0<? extends VESize.Ratio> LJJIJL;
    public Function3<? super VESize, ? super List<? extends VESize>, ? super Integer, ? extends VESize> LJJIJLIJ;

    @Override // X.InterfaceC1764460vuL
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJJ() {
        return false;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJJIIJZLJL() {
        return false;
    }

    public final Object[] LJJIJIL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecorderContext) {
            return CheckNpe.checkEqual(((RecorderContext) obj).LJJIJIL(), LJJIJIL());
        }
        return false;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean getEnableAudioRecord() {
        return false;
    }

    @Override // X.InterfaceC1764460vuL
    public final int getRotation() {
        return 0;
    }

    @Override // X.InterfaceC1764460vuL
    public final /* bridge */ /* synthetic */ SurfaceHolder getSurfaceHolder() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(LJJIJIL());
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean isAutoPreview() {
        return false;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecorderContext:%s,%s,%s", LJJIJIL());
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LIZ() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LIZIZ() {
        return this.LJJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LIZJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJ() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJFF() {
        return this.LJJII;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJI() {
        return this.LJIL;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJII() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJIIIIZZ() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final InterfaceC1764530vuS LJIIIZ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJIIJ() {
        return this.LJJIIJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final InterfaceC1763120vsB LJIIJJI() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC1764460vuL
    public final Function0<Boolean> LJIIL() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJIILIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJIILJJIL() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1764460vuL
    public final Function0<VESize.Ratio> LJIILL() {
        return this.LJJIJL;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJIILLIIL() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final int LJIIZILJ() {
        return this.LJJIIJZLJL;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJIJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJIJI() {
        return this.LJJIJIIJIL;
    }

    @Override // X.InterfaceC1764460vuL
    public final Function0<Unit> LJIJJ() {
        return this.LJJIJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJIJJLI() {
        return this.LJJIIZI;
    }

    @Override // X.InterfaceC1764460vuL
    public final long LJIL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final InterfaceC1764510vuQ LJJI() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJJIFFI() {
        return this.LJJIJIIJI;
    }

    @Override // X.InterfaceC1764460vuL
    public final Function0<Boolean> LJJII() {
        return this.LJJIIZ;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJJIII() {
        return this.LJIJJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJJIIJ() {
        return this.LJJIII;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJJIIZ() {
        return this.LJJI;
    }

    @Override // X.InterfaceC1764460vuL
    public final Function3<VESize, List<? extends VESize>, Integer, VESize> LJJIIZI() {
        return this.LJJIJLIJ;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJJIJ() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC1764460vuL
    public final boolean LJJIJIIJI() {
        return this.LJII;
    }

    @Override // X.InterfaceC1764460vuL
    public final VESize LJJIJIIJIL() {
        return this.LJJIJIL;
    }

    @Override // X.InterfaceC1764460vuL
    public final IASCameraContext getCameraContext() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1764460vuL
    public final Pair<Integer, Integer> getOutputSize() {
        return this.LJIILL;
    }

    public RecorderContext(Context context, CameraComponentModel cameraComponentModel, Function0<Workspace> workspaceAllocator) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
        Intrinsics.checkNotNullParameter(workspaceAllocator, "workspaceAllocator");
        this.LIZ = context;
        this.LIZIZ = cameraComponentModel;
        this.LIZJ = workspaceAllocator;
        this.LJFF = new C705430Rf0();
        Workspace workspace = cameraComponentModel.j;
        this.LJIIL = new ASRecorderWorkspaceProvider(workspace == null ? workspaceAllocator.invoke() : workspace);
        this.LJIILIIL = new C701470RWs(cameraComponentModel);
        this.LJIILJJIL = new C704070Rco(cameraComponentModel);
        this.LJIILL = new Pair<>(Integer.valueOf(cameraComponentModel.d), Integer.valueOf(cameraComponentModel.e));
        cameraComponentModel.LJFF();
        this.LJIJI = AFLambdaS314S0000000_16.get$arr$(556);
        if (cameraComponentModel.f12345O && !cameraComponentModel.LJII()) {
            z = true;
        } else {
            z = false;
        }
        this.LJIJJLI = z;
        this.LJJII = cameraComponentModel.L;
        this.LJJIIJZLJL = 5;
        this.LJJIIZ = AFLambdaS314S0000000_16.get$arr$(555);
    }
}
