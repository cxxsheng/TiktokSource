package com.ss.android.ugc.campaign.coin.alienation.crowd_incentive;

import X.C1034203uL;
import X.C1040803vP;
import X.InterfaceC1034303uM;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CrowdFirstCycleExperienceUICreator implements InterfaceC1034303uM {
    public final CrowdFirstCycleExperienceOwner LIZ;

    @Override // X.InterfaceC1034303uM
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean showCloseBtn() {
        return false;
    }

    public CrowdFirstCycleExperienceUICreator(CrowdFirstCycleExperienceOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1040803vP c1040803vP = new C1040803vP(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1040803vP, new ALambdaS885S0100000_1(this, 300));
        return c1040803vP;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06e5, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS885S0100000_1(this, 299));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a1 A[PHI: r7
      0x01a1: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v5 java.lang.String) binds: [B:54:0x019d, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.View r48, java.lang.String r49) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUICreator.LJIIIIZZ(android.view.View, java.lang.String):void");
    }
}
