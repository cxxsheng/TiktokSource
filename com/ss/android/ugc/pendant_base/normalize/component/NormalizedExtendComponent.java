package com.ss.android.ugc.pendant_base.normalize.component;

import X.AbstractC1130440fPj;
import X.C1010403qV;
import X.C1133230fUE;
import X.C1133430fUY;
import X.C1135110fXG;
import X.InterfaceC1126290fJ2;
import X.InterfaceC1133320fUN;
import X.InterfaceC1133380fUT;
import X.InterfaceC1133860fVF;
import X.InterfaceC1136340fZF;
import X.InterfaceC1136760fZv;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class NormalizedExtendComponent extends AbsBlockComponent<C1133430fUY> implements InterfaceC1133860fVF {
    public final String c;
    public NormalizedExtendData d;
    public NormalizedExtendData e;
    public Animator f;
    public final Set<InterfaceC1133380fUT> g;
    public int h;
    public float i;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return this.c;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.EXTEND;
    }

    @Override // X.InterfaceC1133860fVF
    public final NormalizedExtendData LLZLL() {
        return this.d;
    }

    @Override // X.InterfaceC1133860fVF
    public final void enable() {
        this.b = true;
        LLLLZLLLI(null, null);
    }

    @Override // X.InterfaceC1133860fVF
    public final boolean LJLLL() {
        if (this.d != null && this.b) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1133860fVF
    public final void LIZIZ(int i) {
        boolean z;
        this.h = i;
        List<C1133430fUY> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            Iterator<T> it = listLLLLLIL.iterator();
            while (it.hasNext()) {
                C1135110fXG c1135110fXG = ((C1133430fUY) it.next()).c;
                if (c1135110fXG != null) {
                    if (i != 8388611 && i != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    c1135110fXG.LJFF(z, c1135110fXG.k);
                }
            }
        }
    }

    public final void LJIIJJI(float f) {
        this.i = f;
        List<C1133430fUY> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            for (C1133430fUY c1133430fUY : listLLLLLIL) {
                c1133430fUY.d = f;
                C1135110fXG c1135110fXG = c1133430fUY.c;
                if (c1135110fXG != null) {
                    c1135110fXG.setPendantSizeScale(f);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalizedExtendComponent(InterfaceC1126290fJ2 ctx, String tag) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.c = tag;
        this.g = new LinkedHashSet();
        this.h = 8388611;
        this.i = 1.0f;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        C1133430fUY c1133430fUY = new C1133430fUY(pendant, bContext);
        float f = this.i;
        c1133430fUY.d = f;
        C1135110fXG c1135110fXG = c1133430fUY.c;
        if (c1135110fXG != null) {
            c1135110fXG.setPendantSizeScale(f);
        }
        return c1133430fUY;
    }

    public final View LLLLLL(String str, InterfaceC1136340fZF interfaceC1136340fZF) {
        C1135110fXG c1135110fXG;
        View viewLIZ;
        C1133430fUY c1133430fUYLLLLL = LLLLL(false);
        if (c1133430fUYLLLLL != null && (c1135110fXG = c1133430fUYLLLLL.c) != null && str != null && str.length() != 0) {
            ViewGroup viewGroup = c1135110fXG.h;
            if (!c1135110fXG.C.containsKey(str) && viewGroup != null && (viewLIZ = ((C1133230fUE) interfaceC1136340fZF).LIZ(viewGroup)) != null) {
                viewGroup.addView(viewLIZ);
                viewGroup.setVisibility(0);
                c1135110fXG.C.put(str, viewLIZ);
            }
            return (View) ((LinkedHashMap) c1135110fXG.C).get(str);
        }
        return null;
    }

    @Override // X.InterfaceC1133860fVF
    public final void LLLLZLLLI(NormalizedExtendData normalizedExtendData, InterfaceC1133380fUT interfaceC1133380fUT) {
        NormalizedExtendData normalizedExtendData2;
        if (normalizedExtendData != null && normalizedExtendData.LIZLLL() && ((normalizedExtendData2 = this.e) == null || !normalizedExtendData2.LIZJ(normalizedExtendData))) {
            this.e = normalizedExtendData;
        }
        NormalizedExtendData normalizedExtendData3 = this.d;
        if (normalizedExtendData == null) {
            if (normalizedExtendData3 == null) {
                NormalizedExtendData normalizedExtendData4 = this.e;
                if (normalizedExtendData4 != null) {
                    LLLLZLLLI(normalizedExtendData4, interfaceC1133380fUT);
                    return;
                }
                return;
            }
            LLZ(normalizedExtendData3, interfaceC1133380fUT);
            return;
        }
        if (normalizedExtendData3 == null) {
            if (normalizedExtendData == null) {
                return;
            }
            LLZ(normalizedExtendData, interfaceC1133380fUT);
        } else {
            if (normalizedExtendData == null) {
                return;
            }
            if (normalizedExtendData3.LIZJ(normalizedExtendData)) {
                if (interfaceC1133380fUT != null) {
                    interfaceC1133380fUT.onFailed();
                }
                LLZ(normalizedExtendData3, null);
                return;
            }
            LLZ(normalizedExtendData, interfaceC1133380fUT);
        }
    }

    public final void LLI(String str, final InterfaceC1133320fUN interfaceC1133320fUN) {
        boolean z;
        String str2;
        String str3;
        final C1133430fUY c1133430fUYLLLLL = LLLLL(false);
        NormalizedExtendData normalizedExtendData = this.d;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (normalizedExtendData != null) {
                str2 = normalizedExtendData.LIZIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, str)) {
                if (str.length() > 0) {
                    NormalizedExtendData normalizedExtendData2 = this.e;
                    if (normalizedExtendData2 != null) {
                        str3 = normalizedExtendData2.LIZIZ;
                    } else {
                        str3 = null;
                    }
                    if (Intrinsics.areEqual(str3, str)) {
                        if (interfaceC1133320fUN != null) {
                            interfaceC1133320fUN.LIZIZ(false);
                        }
                        this.e = null;
                        if (interfaceC1133320fUN != null) {
                            interfaceC1133320fUN.LIZJ(false);
                            return;
                        }
                        return;
                    }
                }
                if (interfaceC1133320fUN == null) {
                    return;
                }
                interfaceC1133320fUN.onFailed();
                return;
            }
        }
        ALambdaS153S1200000_25 aLambdaS153S1200000_25 = new ALambdaS153S1200000_25(str, normalizedExtendData, this, 14);
        if (c1133430fUYLLLLL == null) {
            if (interfaceC1133320fUN != null) {
                interfaceC1133320fUN.LIZIZ(false);
            }
            aLambdaS153S1200000_25.invoke();
            List<C1133430fUY> listLLLLLIL = LLLLLIL();
            if (listLLLLLIL != null) {
                Iterator<T> it = listLLLLLIL.iterator();
                while (it.hasNext()) {
                    C1135110fXG c1135110fXG = ((C1133430fUY) it.next()).c;
                    if (c1135110fXG != null) {
                        c1135110fXG.LIZIZ(false, null);
                    }
                }
            }
            if (interfaceC1133320fUN == null) {
                return;
            }
            interfaceC1133320fUN.LIZJ(false);
            return;
        }
        if (interfaceC1133320fUN != null) {
            interfaceC1133320fUN.LIZIZ(true);
        }
        aLambdaS153S1200000_25.invoke();
        C1010403qV c1010403qV = new C1010403qV() { // from class: X.0fUc
            @Override // X.C1010403qV, X.InterfaceC1133320fUN
            public final void LIZJ(boolean z2) {
                C1135110fXG c1135110fXG2;
                List<C1133430fUY> listLLLLLIL2 = this.LIZ.LLLLLIL();
                if (listLLLLLIL2 != null) {
                    C1133430fUY c1133430fUY = c1133430fUYLLLLL;
                    for (C1133430fUY c1133430fUY2 : listLLLLLIL2) {
                        if (!Intrinsics.areEqual(c1133430fUY2, c1133430fUY) && (c1135110fXG2 = c1133430fUY2.c) != null) {
                            c1135110fXG2.LIZIZ(false, null);
                        }
                    }
                }
                InterfaceC1133320fUN interfaceC1133320fUN2 = interfaceC1133320fUN;
                if (interfaceC1133320fUN2 != null) {
                    interfaceC1133320fUN2.LIZJ(true);
                }
            }
        };
        C1135110fXG c1135110fXG2 = c1133430fUYLLLLL.c;
        if (c1135110fXG2 == null) {
            return;
        }
        c1135110fXG2.LIZIZ(true, c1010403qV);
    }

    public final void LLZ(final NormalizedExtendData normalizedExtendData, final InterfaceC1133380fUT interfaceC1133380fUT) {
        String str;
        C1133430fUY c1133430fUYLLLLL;
        C1135110fXG c1135110fXG;
        Animator animator;
        NormalizedExtendData normalizedExtendData2 = this.d;
        this.d = normalizedExtendData;
        final ALambdaS299S0300000_25 aLambdaS299S0300000_25 = new ALambdaS299S0300000_25(this, normalizedExtendData, interfaceC1133380fUT, 16);
        if (interfaceC1133380fUT != null) {
            interfaceC1133380fUT.LIZIZ(true);
        }
        String str2 = normalizedExtendData.LIZIZ;
        String str3 = null;
        if (normalizedExtendData2 != null) {
            str = normalizedExtendData2.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str2, str) && (animator = this.f) != null) {
            animator.cancel();
        }
        String str4 = normalizedExtendData.LIZIZ;
        if (normalizedExtendData2 != null) {
            str3 = normalizedExtendData2.LIZIZ;
        }
        if (!Intrinsics.areEqual(str4, str3) || ((c1133430fUYLLLLL = LLLLL(false)) != null && (c1135110fXG = c1133430fUYLLLLL.c) != null && c1135110fXG.f2952m != null)) {
            LLI("", new C1010403qV() { // from class: X.0fVX
                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                public final void LIZJ(boolean z) {
                    aLambdaS299S0300000_25.invoke();
                }
            });
        } else {
            aLambdaS299S0300000_25.invoke();
        }
        if (!normalizedExtendData.LIZLLL()) {
            if (this.f == null) {
                long j = normalizedExtendData.LIZJ;
                if (j <= 0) {
                    j = PageSessionHandleDelay.DEFAULT;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(j);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0fUa
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        NormalizedExtendComponent normalizedExtendComponent = this.a;
                        String str5 = null;
                        normalizedExtendComponent.f = null;
                        String str6 = normalizedExtendData.LIZIZ;
                        NormalizedExtendData normalizedExtendData3 = normalizedExtendComponent.d;
                        if (normalizedExtendData3 != null) {
                            str5 = normalizedExtendData3.LIZIZ;
                        }
                        if (Intrinsics.areEqual(str6, str5)) {
                            final NormalizedExtendComponent normalizedExtendComponent2 = this.a;
                            String str7 = normalizedExtendData.LIZIZ;
                            final InterfaceC1133380fUT interfaceC1133380fUT2 = interfaceC1133380fUT;
                            normalizedExtendComponent2.LLI(str7, new C1010403qV() { // from class: X.0fUb
                                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                                public final void onFailed() {
                                    InterfaceC1133320fUN interfaceC1133320fUNLIZLLL;
                                    Iterator<InterfaceC1133380fUT> it = normalizedExtendComponent2.g.iterator();
                                    while (it.hasNext()) {
                                        InterfaceC1133320fUN interfaceC1133320fUNLIZLLL2 = it.next().LIZLLL();
                                        if (interfaceC1133320fUNLIZLLL2 != null) {
                                            interfaceC1133320fUNLIZLLL2.onFailed();
                                        }
                                    }
                                    InterfaceC1133380fUT interfaceC1133380fUT3 = interfaceC1133380fUT2;
                                    if (interfaceC1133380fUT3 != null && (interfaceC1133320fUNLIZLLL = interfaceC1133380fUT3.LIZLLL()) != null) {
                                        interfaceC1133320fUNLIZLLL.onFailed();
                                    }
                                    normalizedExtendComponent2.g.clear();
                                }

                                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                                public final void LIZIZ(boolean z) {
                                    InterfaceC1133320fUN interfaceC1133320fUNLIZLLL;
                                    Iterator<InterfaceC1133380fUT> it = normalizedExtendComponent2.g.iterator();
                                    while (it.hasNext()) {
                                        InterfaceC1133320fUN interfaceC1133320fUNLIZLLL2 = it.next().LIZLLL();
                                        if (interfaceC1133320fUNLIZLLL2 != null) {
                                            interfaceC1133320fUNLIZLLL2.LIZIZ(z);
                                        }
                                    }
                                    InterfaceC1133380fUT interfaceC1133380fUT3 = interfaceC1133380fUT2;
                                    if (interfaceC1133380fUT3 != null && (interfaceC1133320fUNLIZLLL = interfaceC1133380fUT3.LIZLLL()) != null) {
                                        interfaceC1133320fUNLIZLLL.LIZIZ(z);
                                    }
                                }

                                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                                public final void LIZJ(boolean z) {
                                    InterfaceC1133320fUN interfaceC1133320fUNLIZLLL;
                                    normalizedExtendComponent2.LLLLZLLLI(null, null);
                                    for (InterfaceC1133380fUT interfaceC1133380fUT3 : normalizedExtendComponent2.g) {
                                        InterfaceC1133320fUN interfaceC1133320fUNLIZLLL2 = interfaceC1133380fUT3.LIZLLL();
                                        if (interfaceC1133320fUNLIZLLL2 != null) {
                                            interfaceC1133320fUNLIZLLL2.LIZJ(z);
                                        }
                                        interfaceC1133380fUT3.LIZJ(true);
                                    }
                                    InterfaceC1133380fUT interfaceC1133380fUT4 = interfaceC1133380fUT2;
                                    if (interfaceC1133380fUT4 != null && (interfaceC1133320fUNLIZLLL = interfaceC1133380fUT4.LIZLLL()) != null) {
                                        interfaceC1133320fUNLIZLLL.LIZJ(z);
                                    }
                                    InterfaceC1133380fUT interfaceC1133380fUT5 = interfaceC1133380fUT2;
                                    if (interfaceC1133380fUT5 != null) {
                                        interfaceC1133380fUT5.LIZJ(true);
                                    }
                                    normalizedExtendComponent2.g.clear();
                                }
                            });
                            return;
                        }
                        Iterator<InterfaceC1133380fUT> it = this.a.g.iterator();
                        while (it.hasNext()) {
                            it.next().LIZJ(true);
                        }
                        InterfaceC1133380fUT interfaceC1133380fUT3 = interfaceC1133380fUT;
                        if (interfaceC1133380fUT3 != null) {
                            interfaceC1133380fUT3.LIZJ(true);
                        }
                        this.a.g.clear();
                    }
                });
                valueAnimatorOfFloat.start();
                this.f = valueAnimatorOfFloat;
                return;
            }
            if (interfaceC1133380fUT == null) {
                return;
            }
            this.g.add(interfaceC1133380fUT);
            return;
        }
        this.e = normalizedExtendData;
    }
}
