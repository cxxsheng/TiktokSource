package com.ss.android.ugc.pendant_base.ad_coins_task.ad_coins_capsule;

import X.AbstractC1130440fPj;
import X.C1101304Ci;
import X.C1126400fJD;
import X.C1132190fSY;
import X.C1132320fSl;
import X.C1133640fUt;
import X.C1133650fUu;
import X.C1134430fWA;
import X.InterfaceC1132010fSG;
import X.InterfaceC1136760fZv;
import Y.AContinuationS300S0200000_12;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS13S0202000_1;
import kotlin.jvm.internal.ALambdaS149S0101000_1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AdCoinsCapsuleComponent extends AbsBlockComponent<C1101304Ci> implements InterfaceC1132010fSG {
    public Integer c;
    public C1132190fSY d;
    public boolean e;
    public boolean f;
    public boolean g;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "ad_coins_capsule";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.CAPSULE;
    }

    @Override // X.InterfaceC1132010fSG
    public final void LLJJJJ() {
        Integer numLIZIZ;
        this.g = true;
        C1132190fSY c1132190fSY = this.d;
        if (c1132190fSY != null) {
            numLIZIZ = c1132190fSY.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        LLZLLLL(0, numLIZIZ);
    }

    public final void LLLILZ() {
        View view;
        C1101304Ci c1101304CiLLLLL = LLLLL(false);
        if (c1101304CiLLLLL != null && (view = c1101304CiLLLLL.c) != null) {
            view.setVisibility(8);
        }
        this.g = false;
    }

    public final void LLLLLL() {
        C1132190fSY c1132190fSY = this.d;
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
            C1132190fSY c1132190fSY2 = this.d;
            if (c1132190fSY2 == null || !Intrinsics.areEqual(c1132190fSY2.LIZLLL(), Boolean.TRUE)) {
                ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 453);
                C1132190fSY c1132190fSY3 = this.d;
                if (c1132190fSY3 != null && Intrinsics.areEqual(c1132190fSY3.LIZJ(), Boolean.TRUE)) {
                    LLZ();
                    this.e = true;
                    Task.delay(5000L).continueWith(new AContinuationS300S0200000_12(aLambdaS856S0100000_25, this, 9), Task.UI_THREAD_EXECUTOR);
                    return;
                } else {
                    aLambdaS856S0100000_25.invoke();
                    this.e = false;
                    return;
                }
            }
            return;
        }
        LLLILZ();
    }

    public final void LLZ() {
        FlipNumberView flipNumberView;
        C1134430fWA.LIZ.getClass();
        if (!C1134430fWA.LJIILLIIL.get()) {
            C1101304Ci c1101304CiLLLLL = LLLLL(true);
            if (c1101304CiLLLLL != null) {
                View view = c1101304CiLLLLL.c;
                if (view != null) {
                    view.setVisibility(0);
                }
                DuxTextView duxTextView = c1101304CiLLLLL.e;
                if ((duxTextView != null && duxTextView.getVisibility() == 0) || ((flipNumberView = c1101304CiLLLLL.f) != null && flipNumberView.getVisibility() == 8)) {
                    DuxTextView duxTextView2 = c1101304CiLLLLL.e;
                    if (duxTextView2 != null) {
                        duxTextView2.setText("待领取");
                    }
                    c1101304CiLLLLL.LJJLIIJ(C1101304Ci.LJJIJL(c1101304CiLLLLL.e));
                    DuxTextView duxTextView3 = c1101304CiLLLLL.e;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(0);
                    }
                    DuxTextView duxTextView4 = c1101304CiLLLLL.e;
                    if (duxTextView4 != null) {
                        duxTextView4.setAlpha(1.0f);
                        return;
                    }
                    return;
                }
                DuxTextView duxTextView5 = c1101304CiLLLLL.e;
                if (duxTextView5 != null) {
                    duxTextView5.setText("待领取");
                }
                c1101304CiLLLLL.LJJLJ(c1101304CiLLLLL.f, c1101304CiLLLLL.e, null);
                return;
            }
            return;
        }
        LLLILZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0100  */
    @Override // X.AbstractC1133610fUq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.ad_coins_task.ad_coins_capsule.AdCoinsCapsuleComponent.LLJJJIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdCoinsCapsuleComponent(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // X.InterfaceC1127290fKe
    public final void LIZLLL(C1132320fSl c1132320fSl) {
        C1132190fSY c1132190fSYLIZ;
        Integer numLIZIZ = null;
        if (c1132320fSl != null) {
            c1132190fSYLIZ = c1132320fSl.LIZ();
        } else {
            c1132190fSYLIZ = null;
        }
        C1132190fSY c1132190fSY = this.d;
        if (c1132190fSY != null) {
            numLIZIZ = c1132190fSY.LIZIZ();
        }
        this.c = numLIZIZ;
        this.d = c1132190fSYLIZ;
        LLLLLL();
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        C1132190fSY c1132190fSYLIZ;
        C1134430fWA.LIZ.getClass();
        if (!C1134430fWA.LJIILLIIL.get()) {
            Integer numLIZIZ = null;
            if (c1133640fUt != null) {
                c1132190fSYLIZ = c1133640fUt.LIZ();
            } else {
                c1132190fSYLIZ = null;
            }
            C1132190fSY c1132190fSY = this.d;
            if (c1132190fSY != null) {
                numLIZIZ = c1132190fSY.LIZIZ();
            }
            this.c = numLIZIZ;
            this.d = c1132190fSYLIZ;
            LLLLLL();
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        C1132190fSY c1132190fSYLIZ;
        Integer numLIZIZ = null;
        if (c1133650fUu != null) {
            c1132190fSYLIZ = c1133650fUu.LIZ();
        } else {
            c1132190fSYLIZ = null;
        }
        C1132190fSY c1132190fSY = this.d;
        if (c1132190fSY != null) {
            numLIZIZ = c1132190fSY.LIZIZ();
        }
        this.c = numLIZIZ;
        this.d = c1132190fSYLIZ;
        if (c1132190fSYLIZ != null && Intrinsics.areEqual(c1132190fSYLIZ.LJ(), Boolean.TRUE)) {
            if (LLLLL(true) == null) {
                this.f = true;
            } else {
                LLLLLL();
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return new C1101304Ci(pendant, bContext);
    }

    public final void LLZLLLL(Integer num, Integer num2) {
        int iIntValue;
        DuxTextView duxTextView;
        if (num2 != null && num2.intValue() > 0) {
            C1134430fWA.LIZ.getClass();
            if (!C1134430fWA.LJIILLIIL.get()) {
                C1101304Ci c1101304CiLLLLL = LLLLL(true);
                if (c1101304CiLLLLL != null) {
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int iIntValue2 = num2.intValue();
                    View view = c1101304CiLLLLL.c;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    ALambdaS149S0101000_1 aLambdaS149S0101000_1 = new ALambdaS149S0101000_1(c1101304CiLLLLL, iIntValue2, 8);
                    FlipNumberView flipNumberView = c1101304CiLLLLL.f;
                    if ((flipNumberView != null && flipNumberView.getVisibility() == 0) || ((duxTextView = c1101304CiLLLLL.e) != null && duxTextView.getVisibility() == 8)) {
                        aLambdaS149S0101000_1.invoke();
                        FlipNumberView flipNumberView2 = c1101304CiLLLLL.f;
                        if (flipNumberView2 != null) {
                            List<String> list = FlipNumberView.j;
                            flipNumberView2.LJ(iIntValue, iIntValue2, 0);
                        }
                        FlipNumberView flipNumberView3 = c1101304CiLLLLL.f;
                        if (flipNumberView3 != null) {
                            flipNumberView3.setVisibility(0);
                        }
                        FlipNumberView flipNumberView4 = c1101304CiLLLLL.f;
                        if (flipNumberView4 != null) {
                            flipNumberView4.setAlpha(1.0f);
                            return;
                        }
                        return;
                    }
                    FlipNumberView flipNumberView5 = c1101304CiLLLLL.f;
                    if (flipNumberView5 != null) {
                        List<String> list2 = FlipNumberView.j;
                        flipNumberView5.LJFF(iIntValue, 0);
                    }
                    c1101304CiLLLLL.LJJLJ(c1101304CiLLLLL.e, c1101304CiLLLLL.f, new ALambdaS13S0202000_1((Function0) aLambdaS149S0101000_1, (Function0<Unit>) c1101304CiLLLLL, (C1101304Ci) iIntValue, iIntValue2, 1));
                    return;
                }
                return;
            }
        }
        LLLILZ();
    }
}
