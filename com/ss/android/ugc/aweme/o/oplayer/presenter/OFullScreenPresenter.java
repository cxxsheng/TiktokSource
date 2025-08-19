package com.ss.android.ugc.aweme.o.oplayer.presenter;

import X.C0Y56;
import X.C1683440tnf;
import X.C1685860trZ;
import X.C2293108ru;
import X.InterfaceC1684060tof;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1684290tp2;
import X.InterfaceC1685920trf;
import android.animation.Animator;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OFullScreenPresenter extends OBasePlayerPresenter implements InterfaceC1685920trf {
    public final C2293108ru b;
    public InterfaceC1684060tof c;
    public float d = 1.0f;
    public float e = 1.0f;
    public C1685860trZ f;
    public Animator g;
    public Animator h;

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.a = null;
    }

    @Override // X.InterfaceC1685920trf
    public final void LJJIJLIJ() {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C1683440tnf c1683440tnfLIZ;
        InterfaceC1684120tol interfaceC1684120tolLIZJ2;
        InterfaceC1684060tof interfaceC1684060tof = this.c;
        if (interfaceC1684060tof != null && (c1683440tnfLIZ = interfaceC1684060tof.LIZ()) != null && c1683440tnfLIZ.LIZJ >= 1.0f) {
            InterfaceC1684230tow interfaceC1684230tow = this.a;
            if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230tow.LIZJ()) != null) {
                interfaceC1684120tolLIZJ2.LJLJJI(new ALambdaS917S0100000_33(this, LivePhotoEditExperiments.DEFAULT));
                return;
            }
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 == null || (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) == null) {
            return;
        }
        interfaceC1684120tolLIZJ.LJLJJI(new ALambdaS917S0100000_33(this, 501));
    }

    public OFullScreenPresenter(C2293108ru c2293108ru) {
        this.b = c2293108ru;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        InterfaceC1684290tp2 interfaceC1684290tp2LJFF;
        super.onBind(qModel);
        if (!(qModel instanceof C0Y56)) {
            return;
        }
        this.c = ((C0Y56) qModel).getPlayModel();
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        C1685860trZ c1685860trZ = null;
        if (interfaceC1684230tow != null) {
            interfaceC1684290tp2LJFF = interfaceC1684230tow.LJFF();
        } else {
            interfaceC1684290tp2LJFF = null;
        }
        if (interfaceC1684290tp2LJFF instanceof C1685860trZ) {
            c1685860trZ = (C1685860trZ) interfaceC1684290tp2LJFF;
        }
        this.f = c1685860trZ;
        if (c1685860trZ != null) {
            c1685860trZ.f = this;
        }
    }

    @Override // X.InterfaceC1685920trf
    public final void m(C1683440tnf screenSize) {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C1683440tnf c1683440tnfLIZ;
        InterfaceC1684120tol interfaceC1684120tolLIZJ2;
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        InterfaceC1684060tof interfaceC1684060tof = this.c;
        if (interfaceC1684060tof != null && (c1683440tnfLIZ = interfaceC1684060tof.LIZ()) != null && c1683440tnfLIZ.LIZJ >= 1.0f) {
            InterfaceC1684230tow interfaceC1684230tow = this.a;
            if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230tow.LIZJ()) != null) {
                interfaceC1684120tolLIZJ2.LJLJJI(new ALambdaS506S0200000_33(this, screenSize, 69));
                return;
            }
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 == null || (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) == null) {
            return;
        }
        interfaceC1684120tolLIZJ.LJLJJI(new ALambdaS506S0200000_33(this, screenSize, 70));
    }
}
