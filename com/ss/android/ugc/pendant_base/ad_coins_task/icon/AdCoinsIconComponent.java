package com.ss.android.ugc.pendant_base.ad_coins_task.icon;

import X.AbstractC1130440fPj;
import X.C1126400fJD;
import X.C1132190fSY;
import X.C1132320fSl;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133100fU1;
import X.C1133640fUt;
import X.C1133650fUu;
import X.C1134430fWA;
import X.C1136810fa0;
import X.C1141290fhE;
import X.C865903Ju;
import X.InterfaceC1126420fJF;
import X.InterfaceC1126510fJO;
import X.InterfaceC1129310fNu;
import X.InterfaceC1132000fSF;
import X.InterfaceC1132160fSV;
import X.InterfaceC1135470fXq;
import X.InterfaceC1136760fZv;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.ad_coins_task.AdCoinsTaskApplog;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AdCoinsIconComponent extends AbsBlockComponent<C1136810fa0> implements InterfaceC1132000fSF {
    public C1132190fSY c;
    public C1132990fTq d;
    public boolean e;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "ad_coins_icon";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.LOADING_ICON;
    }

    @Override // X.InterfaceC1132000fSF
    public final void LLLLLJLJLL() {
        this.e = true;
        LLZ(true);
        AdCoinsTaskApplog.LIZ(AdCoinsTaskApplog.BarType.CAPSULE);
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJJIL() {
        InterfaceC1126510fJO topView;
        View view;
        C1132190fSY c1132190fSY = this.c;
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
            C1132190fSY c1132190fSY2 = this.c;
            if (c1132190fSY2 == null || !Intrinsics.areEqual(c1132190fSY2.LIZLLL(), Boolean.TRUE) || this.e) {
                LLZ(false);
                InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126420fJF.class);
                Object context = null;
                if (interfaceC1126420fJF != null && (topView = interfaceC1126420fJF.getTopView()) != null && (view = topView.getView()) != null) {
                    context = view.getContext();
                }
                if ((context instanceof FragmentActivity) && ((context instanceof InterfaceC1135470fXq) || (context instanceof InterfaceC1129310fNu))) {
                    C1134430fWA.LIZ.getClass();
                    if (!C1134430fWA.LJIILLIIL.get()) {
                        C1134430fWA.LJIJ.observe((LifecycleOwner) context, new C865903Ju(new ALambdaS909S0100000_25(this, 289)));
                    }
                }
            }
        } else {
            LLLLLL(false);
        }
        LLZLLLL();
    }

    public final void LLZLLLL() {
        C1136810fa0 c1136810fa0LLLLL;
        C1132990fTq c1132990fTq;
        C1133000fTr c1133000fTrLJ;
        C1133100fU1 c1133100fU1LIZ;
        DylitePendantIcon dylitePendantIconLIZJ;
        String strLJFF;
        C1132190fSY c1132190fSY = this.c;
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
            C1134430fWA.LIZ.getClass();
            if (!C1134430fWA.LJIILLIIL.get() && (c1136810fa0LLLLL = LLLLL(false)) != null && (c1132990fTq = this.d) != null && (c1133000fTrLJ = c1132990fTq.LJ()) != null && (c1133100fU1LIZ = c1133000fTrLJ.LIZ()) != null && (dylitePendantIconLIZJ = c1133100fU1LIZ.LIZJ()) != null && (strLJFF = dylitePendantIconLIZJ.LJFF()) != null && strLJFF.length() != 0) {
                C1141290fhE.LIZ("ad_coins_icon", c1136810fa0LLLLL.c, strLJFF, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdCoinsIconComponent(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public final void LLLLLL(boolean z) {
        InterfaceC1132160fSV interfaceC1132160fSV = (InterfaceC1132160fSV) this.a.LJJ(InterfaceC1132160fSV.class);
        if (interfaceC1132160fSV != null) {
            interfaceC1132160fSV.LLILII(null);
        }
        this.e = false;
    }

    @Override // X.InterfaceC1127290fKe
    public final void LIZLLL(C1132320fSl c1132320fSl) {
        C1132190fSY c1132190fSYLIZ;
        C1132990fTq c1132990fTqLIZIZ = null;
        if (c1132320fSl != null) {
            c1132190fSYLIZ = c1132320fSl.LIZ();
        } else {
            c1132190fSYLIZ = null;
        }
        this.c = c1132190fSYLIZ;
        if (c1132320fSl != null) {
            c1132990fTqLIZIZ = c1132320fSl.LIZIZ();
        }
        this.d = c1132990fTqLIZIZ;
        C1132190fSY c1132190fSY = this.c;
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
            C1132190fSY c1132190fSY2 = this.c;
            if (c1132190fSY2 == null || !Intrinsics.areEqual(c1132190fSY2.LIZLLL(), Boolean.TRUE)) {
                LLZ(false);
            }
        } else {
            LLLLLL(false);
        }
        LLZLLLL();
    }

    public final void LLZ(boolean z) {
        C1134430fWA.LIZ.getClass();
        if (!C1134430fWA.LJIILLIIL.get()) {
            InterfaceC1132160fSV interfaceC1132160fSV = (InterfaceC1132160fSV) this.a.LJJ(InterfaceC1132160fSV.class);
            if (interfaceC1132160fSV != null) {
                interfaceC1132160fSV.LLLL(null, z);
                return;
            }
            return;
        }
        LLLLLL(false);
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        C1132190fSY c1132190fSYLIZ;
        C1134430fWA.LIZ.getClass();
        if (!C1134430fWA.LJIILLIIL.get()) {
            C1132990fTq c1132990fTqLJIILIIL = null;
            if (c1133640fUt != null) {
                c1132190fSYLIZ = c1133640fUt.LIZ();
            } else {
                c1132190fSYLIZ = null;
            }
            this.c = c1132190fSYLIZ;
            if (c1133640fUt != null) {
                c1132990fTqLJIILIIL = c1133640fUt.LJIILIIL();
            }
            this.d = c1132990fTqLJIILIIL;
            C1132190fSY c1132190fSY = this.c;
            if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
                C1132190fSY c1132190fSY2 = this.c;
                if (c1132190fSY2 == null || !Intrinsics.areEqual(c1132190fSY2.LIZLLL(), Boolean.TRUE)) {
                    LLZ(false);
                }
            } else {
                LLLLLL(false);
            }
            LLZLLLL();
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        C1132190fSY c1132190fSYLIZ;
        C1132990fTq c1132990fTqLJIJI = null;
        if (c1133650fUu != null) {
            c1132190fSYLIZ = c1133650fUu.LIZ();
        } else {
            c1132190fSYLIZ = null;
        }
        this.c = c1132190fSYLIZ;
        if (c1133650fUu != null) {
            c1132990fTqLJIJI = c1133650fUu.LJIJI();
        }
        this.d = c1132990fTqLJIJI;
        C1132190fSY c1132190fSY = this.c;
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
            C1132190fSY c1132190fSY2 = this.c;
            if (c1132190fSY2 == null || !Intrinsics.areEqual(c1132190fSY2.LIZLLL(), Boolean.TRUE)) {
                LLZ(false);
                AdCoinsTaskApplog.LIZ(AdCoinsTaskApplog.BarType.CAPSULE);
            }
        } else {
            LLLLLL(false);
        }
        LLZLLLL();
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return null;
    }
}
