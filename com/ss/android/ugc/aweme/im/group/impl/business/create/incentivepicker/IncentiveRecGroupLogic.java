package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import X.AbstractC559790Lqg;
import X.C0LU9;
import X.C0MQ5;
import X.C1490220om1;
import X.C1841150xu2;
import X.C1841300xuH;
import X.C1841560xuh;
import X.C1841640xup;
import X.C1841660xur;
import X.C1841670xus;
import X.C1842120xvb;
import X.C580010MiC;
import X.InterfaceC1101400eet;
import X.InterfaceC1838040xp1;
import X.InterfaceC1841240xuB;
import X.InterfaceC1841320xuJ;
import X.InterfaceC1841800xv5;
import X.InterfaceC1844650xzg;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImCreateGroupNumLimitExp;
import com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupLogic;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class IncentiveRecGroupLogic implements InterfaceC1841320xuJ, InterfaceC1844650xzg, C0MQ5 {
    public final InterfaceC1841240xuB LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final int LJFF;
    public final int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.InterfaceC1841320xuJ
    public final InterfaceC1101400eet LIZIZ() {
        return null;
    }

    @Override // X.C0MQ5
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1841320xuJ
    public final C0MQ5 LJ() {
        return this;
    }

    @Override // X.C0MQ5
    public final void LJI() {
    }

    @Override // X.InterfaceC1844650xzg
    public final int LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1844650xzg
    public final boolean LJIIIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1844650xzg
    public final int LJIIJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1844650xzg
    public final int LJIIJJI() {
        return this.LJII;
    }

    @Override // X.InterfaceC1841320xuJ
    public final InterfaceC1841800xv5 LIZJ() {
        return new InterfaceC1841800xv5() { // from class: X.0xuG
            @Override // X.InterfaceC1841800xv5
            public final void onDismiss(DialogInterface dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                this.LIZ.LIZ.onDismiss();
            }

            @Override // X.InterfaceC1841800xv5
            public final void onShow(DialogInterface dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                IncentiveRecGroupLogic incentiveRecGroupLogic = this.LIZ;
                incentiveRecGroupLogic.getClass();
                new C1841860xvB(incentiveRecGroupLogic, "show").report();
            }
        };
    }

    @Override // X.InterfaceC1841320xuJ
    public final void LJII(InterfaceC1838040xp1 pickerContext) {
        Intrinsics.checkNotNullParameter(pickerContext, "pickerContext");
    }

    public static CombineFilter LJIIL(C0LU9 c0lu9) {
        return new CombineFilter(CollectionsKt__CollectionsKt.listOf((Object[]) new C0LU9[]{C1841640xup.LIZIZ, C1841660xur.LIZIZ, C1841670xus.LIZIZ, new AbstractC559790Lqg() { // from class: X.0xut
            @Override // X.AbstractC559790Lqg
            public final boolean LJ(IMContact item) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (!(item instanceof IMUser)) {
                    return true;
                }
                return !((IMUser) item).isBlocked();
            }
        }, C1841560xuh.LIZIZ, C580010MiC.LIZIZ, c0lu9}));
    }

    public IncentiveRecGroupLogic(InterfaceC1841240xuB recPickerContext) {
        int size;
        Intrinsics.checkNotNullParameter(recPickerContext, "recPickerContext");
        this.LIZ = recPickerContext;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 379));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 303));
        this.LJFF = ImCreateGroupNumLimitExp.LIZ() - 1;
        List<Long> recommendUserIds = recPickerContext.LJI().getRecommendUserIds();
        if (recommendUserIds != null) {
            size = recommendUserIds.size();
        } else {
            size = 0;
        }
        this.LJI = size;
        this.LJII = size;
        this.LJIIIZ = true;
    }

    @Override // X.C0MQ5
    public final void LIZ(boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        C1841150xu2 c1841150xu2LIZJ = this.LIZ.LIZJ();
        final boolean z2 = !z;
        final ConstraintLayout constraintLayout = c1841150xu2LIZJ.LIZJ;
        if (constraintLayout != null) {
            if (z2) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            }
            c1841150xu2LIZJ.LIZLLL = valueAnimatorOfFloat;
            int dp2px = UnitExtKt.getDp2px(100.0f);
            ValueAnimator valueAnimator = c1841150xu2LIZJ.LIZLLL;
            if (valueAnimator != null) {
                valueAnimator.addUpdateListener(new AUListenerS20S0101000_1(dp2px, constraintLayout, 16));
            }
            ValueAnimator valueAnimator2 = c1841150xu2LIZJ.LIZLLL;
            if (valueAnimator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.0Bqn
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewExtentionKt.LIZIZ(constraintLayout, z2);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        animation.cancel();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewExtentionKt.LIZIZ(constraintLayout, true);
                    }
                });
            }
            ValueAnimator valueAnimator3 = c1841150xu2LIZJ.LIZLLL;
            if (valueAnimator3 != null) {
                valueAnimator3.setDuration(300L);
            }
            ValueAnimator valueAnimator4 = c1841150xu2LIZJ.LIZLLL;
            if (valueAnimator4 != null) {
                valueAnimator4.start();
            }
        }
    }

    @Override // X.InterfaceC1841320xuJ
    public final void LJFF(List<C1842120xvb> selectedDataList) {
        boolean z;
        Intrinsics.checkNotNullParameter(selectedDataList, "selectedDataList");
        int size = selectedDataList.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : selectedDataList) {
            if (((List) this.LIZLLL.getValue()).contains(((C1842120xvb) obj).LIZ)) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        this.LJII = size2;
        this.LJIIIIZZ = RangesKt___RangesKt.coerceAtLeast(size - size2, 0);
        boolean z2 = true;
        if (this.LJII >= C1490220om1.LIZ(this.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIIZ = z;
        if (size < this.LJFF) {
            z2 = false;
        }
        this.LIZIZ = z2;
        IncentiveRecGroupBottomRender incentiveRecGroupBottomRenderLJII = this.LIZ.LJII();
        ALambdaS135S0101000_36 aLambdaS135S0101000_36 = new ALambdaS135S0101000_36(this, size, 0);
        incentiveRecGroupBottomRenderLJII.getClass();
        C1841300xuH c1841300xuH = new C1841300xuH(0);
        aLambdaS135S0101000_36.invoke(c1841300xuH);
        incentiveRecGroupBottomRenderLJII.LIZIZ(c1841300xuH, false);
    }
}
