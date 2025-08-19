package com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect;

import X.C04CE;
import X.C1034203uL;
import X.C1135110fXG;
import X.InterfaceC1034303uM;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantSatisfactionCollectUICreator implements InterfaceC1034303uM {
    public final PendantSatisfactionCollectBusinessOwner LIZ;

    @Override // X.InterfaceC1034303uM
    public final boolean LIZ() {
        return false;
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
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LJII() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean showCloseBtn() {
        return false;
    }

    public PendantSatisfactionCollectUICreator(PendantSatisfactionCollectBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1135110fXG c1135110fXGLIZIZ = C04CE.LIZIZ.extendAnimationHelper().LIZIZ(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1135110fXGLIZIZ, new ALambdaS885S0100000_1(this, 320));
        return c1135110fXGLIZIZ;
    }
}
