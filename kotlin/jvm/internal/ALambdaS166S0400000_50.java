package kotlin.jvm.internal;

import X.C1F2A;
import X.C1F2B;
import X.C1FSV;
import X.C1GFL;
import X.C2302961EyR;
import X.C2302971EyS;
import Y.AUListenerS232S0100000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.impl.paramcheck.BcmRuleStore;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.impl.BstServiceImpl;
import com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class ALambdaS166S0400000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS166S0400000_50 aLambdaS166S0400000_50) {
        BSTNodeCreatorManager bSTNodeCreatorManager = ((BstServiceImpl) aLambdaS166S0400000_50.l3).nodeManager;
        BstItem bstItem = (BstItem) aLambdaS166S0400000_50.l1;
        bSTNodeCreatorManager.LIZIZ(bstItem.LJIIIIZZ, bstItem.LIZ, (C1F2A) aLambdaS166S0400000_50.l2, (C1F2B) aLambdaS166S0400000_50.l0, bstItem.LIZLLL, bstItem.LJFF);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(ALambdaS166S0400000_50 aLambdaS166S0400000_50) {
        Object obj = aLambdaS166S0400000_50.l2;
        if (obj != null) {
            C1FSV c1fsv = (C1FSV) aLambdaS166S0400000_50.l0;
            PrioritySerialTaskScheduler prioritySerialTaskScheduler = (PrioritySerialTaskScheduler) aLambdaS166S0400000_50.l3;
            if (c1fsv != null) {
                prioritySerialTaskScheduler.LIZLLL().put(obj, c1fsv);
            }
        }
        Function0 function0 = (Function0) aLambdaS166S0400000_50.l1;
        if (function0 != null) {
            function0.invoke();
            return function0;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS166S0400000_50 aLambdaS166S0400000_50) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse rule success, raw data size: ");
        List<C2302961EyR> listLIZ = ((C2302971EyS) aLambdaS166S0400000_50.l1).LIZ().LIZ();
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", rule size: ");
        sb.append(((BcmRuleStore) aLambdaS166S0400000_50.l3).LIZIZ.size());
        sb.append(',');
        sb.append("accepted rules: ");
        sb.append(((Ref.IntRef) aLambdaS166S0400000_50.l0).element);
        sb.append(", rejected rules: ");
        sb.append(((Ref.IntRef) aLambdaS166S0400000_50.l2).element);
        sb.append(',');
        sb.append("should check bcm size: ");
        sb.append(((BcmRuleStore) aLambdaS166S0400000_50.l3).LIZLLL.size());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS166S0400000_50 aLambdaS166S0400000_50) {
        float f;
        final View view = ((CartCardLinkedAnimController) aLambdaS166S0400000_50.l3).LJI;
        if (view != null) {
            View view2 = (View) aLambdaS166S0400000_50.l0;
            C1GFL c1gfl = (C1GFL) aLambdaS166S0400000_50.l1;
            final CartCardLinkedAnimController cartCardLinkedAnimController = (CartCardLinkedAnimController) aLambdaS166S0400000_50.l2;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setRotation(0.0f);
            view.setVisibility(0);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
            float scaleX = (iArr[0] + ((view2.getScaleX() * view2.getWidth()) / 2)) - (iArr[0] + (view.getWidth() / 2.0f));
            float fLJII = CartCardLinkedAnimController.LJII(view2);
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (eCLiveABUtils.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() == 1) {
                f = 4.0f;
            } else {
                f = 3.0f;
            }
            Animator animatorLIZJ = CartCardLinkedAnimController.LIZJ(view, 0.0f, 0.0f, scaleX, fLJII, fLJII / f);
            Animator animatorLIZLLL = CartCardLinkedAnimController.LIZLLL(view, 0.0f, scaleX, true);
            Animator animatorLIZIZ = CartCardLinkedAnimController.LIZIZ(view);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(CartCardLinkedAnimController.LJFF());
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(c1gfl, 1));
            AnimatorSet animatorSet = new AnimatorSet();
            if (eCLiveABUtils.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() != 1 && eCLiveABUtils.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() != 2) {
                animatorSet.playTogether(animatorLIZJ, animatorLIZLLL, animatorLIZIZ, valueAnimatorOfFloat);
            } else {
                animatorSet.playTogether(animatorLIZJ, animatorLIZLLL, valueAnimatorOfFloat);
            }
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1GFK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view.setVisibility(4);
                    C1GFL c1gfl2 = cartCardLinkedAnimController.LJ;
                    if (c1gfl2 != null) {
                        c1gfl2.onAnimEnd();
                    }
                    cartCardLinkedAnimController.LJ = null;
                }
            });
            animatorSet.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0400000_50(BstServiceImpl bstServiceImpl, BstItem bstItem, C1F2A c1f2a, C1F2B c1f2b, int i) {
        super(0);
        this.$t = i;
        this.l3 = bstServiceImpl;
        this.l1 = bstItem;
        this.l2 = c1f2a;
        this.l0 = c1f2b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS166S0400000_50(Object obj, Object obj2, Function0<? extends Object> function0, C1FSV<Object, Object> c1fsv, PrioritySerialTaskScheduler<Object, Object> prioritySerialTaskScheduler) {
        super(0);
        this.$t = prioritySerialTaskScheduler;
        this.l2 = obj;
        this.l1 = obj2;
        this.l0 = function0;
        this.l3 = c1fsv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0400000_50(CartCardLinkedAnimController cartCardLinkedAnimController, View view, C1GFL c1gfl, CartCardLinkedAnimController cartCardLinkedAnimController2, int i) {
        super(0);
        this.$t = i;
        this.l3 = cartCardLinkedAnimController;
        this.l0 = view;
        this.l1 = c1gfl;
        this.l2 = cartCardLinkedAnimController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0400000_50(BcmRuleStore bcmRuleStore, C2302971EyS c2302971EyS, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(0);
        this.$t = i;
        this.l3 = bcmRuleStore;
        this.l1 = c2302971EyS;
        this.l0 = intRef;
        this.l2 = intRef2;
    }
}
