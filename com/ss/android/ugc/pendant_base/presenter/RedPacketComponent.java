package com.ss.android.ugc.pendant_base.presenter;

import X.AbstractC1133610fUq;
import X.C1126400fJD;
import X.C1132930fTk;
import X.C1133020fTt;
import X.C1133220fUD;
import X.InterfaceC1131920fS7;
import X.InterfaceC1133180fU9;
import X.InterfaceC1133260fUH;
import X.InterfaceC1133280fUJ;
import X.InterfaceC1133300fUL;
import X.InterfaceC1133400fUV;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class RedPacketComponent extends AbstractC1133610fUq implements InterfaceC1133180fU9 {
    public static volatile String h;
    public C1133220fUD c;
    public C1133220fUD d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    public final InterfaceC1133280fUJ LJJLJ() {
        return (InterfaceC1133280fUJ) this.f.getValue();
    }

    public final InterfaceC1133300fUL LLIFFJFJJ() {
        return (InterfaceC1133300fUL) this.e.getValue();
    }

    public final InterfaceC1131920fS7 LLLFF() {
        return (InterfaceC1131920fS7) this.g.getValue();
    }

    @Override // X.InterfaceC1133180fU9
    public final void LIZ() {
        this.b = false;
        InterfaceC1133300fUL interfaceC1133300fULLLIFFJFJJ = LLIFFJFJJ();
        if (interfaceC1133300fULLLIFFJFJJ != null) {
            interfaceC1133300fULLLIFFJFJJ.LJIJ(false, true);
        }
        InterfaceC1133280fUJ interfaceC1133280fUJLJJLJ = LJJLJ();
        if (interfaceC1133280fUJLJJLJ != null) {
            interfaceC1133280fUJLJJLJ.LJIJ(false, true);
        }
        LLLIIL(this);
        InterfaceC1131920fS7 interfaceC1131920fS7LLLFF = LLLFF();
        if (interfaceC1131920fS7LLLFF != null) {
            interfaceC1131920fS7LLLFF.LLLLIL(true);
        }
    }

    @Override // X.InterfaceC1133180fU9
    public final void enable() {
        this.b = true;
        C1133220fUD c1133220fUD = null;
        if (this.d != null && Intrinsics.areEqual(h, "newbie_long_node_video")) {
            LLLIIL(this);
            C1133220fUD c1133220fUD2 = this.d;
            if (c1133220fUD2 != null) {
                c1133220fUD2.LIZ = null;
                c1133220fUD = c1133220fUD2;
            }
            LJIJJ(c1133220fUD);
            return;
        }
        InterfaceC1133280fUJ interfaceC1133280fUJLJJLJ = LJJLJ();
        if (interfaceC1133280fUJLJJLJ != null) {
            interfaceC1133280fUJLJJLJ.LJIJ(false, true);
        }
        if (this.c == null) {
            LLLLJ(null);
            InterfaceC1133300fUL interfaceC1133300fULLLIFFJFJJ = LLIFFJFJJ();
            if (interfaceC1133300fULLLIFFJFJJ != null) {
                interfaceC1133300fULLLIFFJFJJ.LJIJ(false, true);
            }
            InterfaceC1131920fS7 interfaceC1131920fS7LLLFF = LLLFF();
            if (interfaceC1131920fS7LLLFF != null) {
                interfaceC1131920fS7LLLFF.LLLLIL(true);
                return;
            }
            return;
        }
        LLLIIL(this);
        InterfaceC1133300fUL interfaceC1133300fULLLIFFJFJJ2 = LLIFFJFJJ();
        if (interfaceC1133300fULLLIFFJFJJ2 != null) {
            interfaceC1133300fULLLIFFJFJJ2.LLLLLLLZIL(this.c, false, true);
        }
        InterfaceC1131920fS7 interfaceC1131920fS7LLLFF2 = LLLFF();
        if (interfaceC1131920fS7LLLFF2 == null) {
            return;
        }
        interfaceC1131920fS7LLLFF2.LLLLIL(false);
    }

    public static void LLLIIL(RedPacketComponent redPacketComponent) {
        List listLLJZIJLIL = redPacketComponent.a.LLJZIJLIL(InterfaceC1133260fUH.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1133400fUV) it.next()).hide();
            }
        }
    }

    @Override // X.InterfaceC1133180fU9
    public final void LIZIZ(int i) {
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1133260fUH.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1133260fUH) it.next()).LIZIZ(i);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketComponent(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 476));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 475));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 477));
    }

    @Override // X.InterfaceC1133180fU9
    public final void LJIJJ(C1133220fUD c1133220fUD) {
        float fPendantScale;
        if (c1133220fUD != null) {
            this.d = c1133220fUD;
            if (this.b) {
                LLLIIL(this);
                InterfaceC1133280fUJ interfaceC1133280fUJLJJLJ = LJJLJ();
                if (interfaceC1133280fUJLJJLJ != null) {
                    IUgLargeFontService.LIZ.getClass();
                    IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
                    if (iUgLargeFontServiceLIZ != null) {
                        fPendantScale = iUgLargeFontServiceLIZ.pendantScale();
                    } else {
                        fPendantScale = 1.0f;
                    }
                    interfaceC1133280fUJLJJLJ.LJIIJJI(fPendantScale);
                }
                InterfaceC1133280fUJ interfaceC1133280fUJLJJLJ2 = LJJLJ();
                if (interfaceC1133280fUJLJJLJ2 != null) {
                    interfaceC1133280fUJLJJLJ2.LJIJJ(c1133220fUD);
                }
            }
        }
    }

    @Override // X.InterfaceC1133180fU9
    public final void LJJIIJZLJL(Function1<? super View, AnimatorSet> animCreator) {
        Intrinsics.checkNotNullParameter(animCreator, "animCreator");
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1133260fUH.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1133260fUH) it.next()).LJJIIJZLJL(animCreator);
            }
        }
    }

    public final void LLLLJ(Function1<? super View, ? extends Animator> function1) {
        if (function1 == null) {
            List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1133260fUH.class);
            if (listLLJZIJLIL != null) {
                Iterator it = listLLJZIJLIL.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1133400fUV) it.next()).show();
                }
                return;
            }
            return;
        }
        InterfaceC1133400fUV interfaceC1133400fUVLJJ = this.a.LJJ(InterfaceC1133260fUH.class);
        List<InterfaceC1133260fUH> listLLJZIJLIL2 = this.a.LLJZIJLIL(InterfaceC1133260fUH.class);
        if (listLLJZIJLIL2 != null) {
            for (InterfaceC1133260fUH interfaceC1133260fUH : listLLJZIJLIL2) {
                if (Intrinsics.areEqual(interfaceC1133260fUH, interfaceC1133400fUVLJJ)) {
                    interfaceC1133260fUH.LJLJL(function1);
                } else {
                    interfaceC1133260fUH.show();
                }
            }
        }
    }

    @Override // X.InterfaceC1133180fU9
    public final void LJJLIIIIJ(C1133220fUD c1133220fUD, boolean z) {
        float fPendantScale;
        if (c1133220fUD != null) {
            this.c = c1133220fUD;
            if (this.b) {
                LLLIIL(this);
                InterfaceC1133300fUL interfaceC1133300fULLLIFFJFJJ = LLIFFJFJJ();
                if (interfaceC1133300fULLLIFFJFJJ != null) {
                    IUgLargeFontService.LIZ.getClass();
                    IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
                    if (iUgLargeFontServiceLIZ != null) {
                        fPendantScale = iUgLargeFontServiceLIZ.pendantScale();
                    } else {
                        fPendantScale = 1.0f;
                    }
                    interfaceC1133300fULLLIFFJFJJ.LJIIJJI(fPendantScale);
                }
                InterfaceC1133300fUL interfaceC1133300fULLLIFFJFJJ2 = LLIFFJFJJ();
                if (interfaceC1133300fULLLIFFJFJJ2 != null) {
                    interfaceC1133300fULLLIFFJFJJ2.LLLLLLLZIL(c1133220fUD, true, z);
                }
                InterfaceC1131920fS7 interfaceC1131920fS7LLLFF = LLLFF();
                if (interfaceC1131920fS7LLLFF != null) {
                    interfaceC1131920fS7LLLFF.LLLLIL(false);
                }
            }
        }
    }

    @Override // X.InterfaceC1133180fU9
    public final void LLJJ(boolean z, boolean z2) {
        if (this.c == null) {
            return;
        }
        this.c = null;
        if (this.b) {
            InterfaceC1133300fUL interfaceC1133300fULLLIFFJFJJ = LLIFFJFJJ();
            if (interfaceC1133300fULLLIFFJFJJ != null) {
                interfaceC1133300fULLLIFFJFJJ.LJIJ(z, z2);
            }
            if (z && z2) {
                LLLLJ(AFLambdaS353S0000000_1.get$arr$(492));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(200L);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0fUI
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        InterfaceC1131920fS7 interfaceC1131920fS7LLLFF = this.a.LLLFF();
                        if (interfaceC1131920fS7LLLFF != null) {
                            interfaceC1131920fS7LLLFF.LLLLIL(true);
                        }
                    }
                });
                valueAnimatorOfFloat.start();
                return;
            }
            LLLLJ(null);
            InterfaceC1131920fS7 interfaceC1131920fS7LLLFF = LLLFF();
            if (interfaceC1131920fS7LLLFF == null) {
                return;
            }
            interfaceC1131920fS7LLLFF.LLLLIL(true);
        }
    }

    @Override // X.InterfaceC1133180fU9
    public final void LJIILLIIL(boolean z, C1132930fTk c1132930fTk, C1133020fTt c1133020fTt) {
        float fPendantScale;
        if (this.b) {
            LLLIIL(this);
            InterfaceC1133280fUJ interfaceC1133280fUJLJJLJ = LJJLJ();
            if (interfaceC1133280fUJLJJLJ != null) {
                IUgLargeFontService.LIZ.getClass();
                IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
                if (iUgLargeFontServiceLIZ != null) {
                    fPendantScale = iUgLargeFontServiceLIZ.pendantScale();
                } else {
                    fPendantScale = 1.0f;
                }
                interfaceC1133280fUJLJJLJ.LJIIJJI(fPendantScale);
            }
            InterfaceC1133280fUJ interfaceC1133280fUJLJJLJ2 = LJJLJ();
            if (interfaceC1133280fUJLJJLJ2 != null) {
                interfaceC1133280fUJLJJLJ2.LJIILLIIL(true, c1132930fTk, c1133020fTt);
            }
        }
    }
}
