package com.bytedance.android.livesdk.livecommerce.room.widgets.anim;

import X.C15FM;
import X.C1800306uc;
import X.C1GFL;
import X.C1GFN;
import X.C2346411GmK;
import X.C2346551GmY;
import X.C2347221Gnd;
import X.InterfaceC1162704Zy;
import X.InterfaceC2347291Gnk;
import Y.AUListenerS214S0200000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes48.dex */
public final class CartCardLinkedAnimController {
    public static final Lazy<List<String>> LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(88));
    public static final Lazy<List<String>> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(90));
    public static final Lazy<List<String>> LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(89));
    public final boolean LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C1GFL LJ;
    public InterfaceC2347291Gnk LJFF;
    public View LJI;
    public final C1GFN LJII = new Runnable() { // from class: X.1GFN
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1GFL c1gfl = this.a.LJ;
            if (c1gfl != null) {
                c1gfl.onCanceled();
            }
            this.a.LJ = null;
        }
    };
    public Function0<Unit> LJIIIIZZ;
    public boolean LJIIIZ;

    public static long LJFF() {
        if (ECLiveABUtils.INSTANCE.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() == 1) {
            return 300L;
        }
        return 500L;
    }

    public static C15FM LJI(boolean z) {
        List listListOf;
        if (z) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_small_card_anim_show_v2.1.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_small_card_anim_show_v2.1.webp"});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_small_card_anim_hide_v2.2.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_small_card_anim_hide_v2.2.webp"});
        }
        return new C15FM(listListOf);
    }

    public static float LJII(View view) {
        float f;
        if (ECLiveABUtils.INSTANCE.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() == 1) {
            f = 0.9f;
        } else {
            f = 0.5f;
        }
        return -((view.getHeight() * (1 - f)) + C1800306uc.LIZ(23.0f));
    }

    public final void LJIIIZ(boolean z) {
        C1GFL c1gfl;
        this.LIZJ = false;
        if (z && (c1gfl = this.LJ) != null) {
            c1gfl.onAnimEnd();
        }
        this.LJ = null;
        if (this.LJIIIZ) {
            if (this.LIZJ) {
                this.LJIIIZ = true;
                return;
            }
            this.LJIIIZ = false;
            InterfaceC2347291Gnk interfaceC2347291Gnk = this.LJFF;
            if (interfaceC2347291Gnk == null) {
                return;
            }
            interfaceC2347291Gnk.LIZLLL(new C15FM(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart//easter_egg/v2.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart//easter_egg/v2.webp"})));
        }
    }

    public static Animator LIZIZ(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(250L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    public final boolean LIZ(View view) {
        View view2;
        int[] iArr = new int[2];
        InterfaceC2347291Gnk interfaceC2347291Gnk = this.LJFF;
        if (interfaceC2347291Gnk == null || (view2 = interfaceC2347291Gnk.getView()) == null || view.getWidth() <= 0 || view2.getWidth() <= 0) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
        int width = iArr[0] + (view2.getWidth() / 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        if (iArr[0] <= 0) {
            iArr[0] = (int) (UIUtils.getScreenWidth(view.getContext()) - UtilityKotlinExtentionsKt.LIZIZ(125));
        }
        float f = iArr[0];
        float f2 = width;
        if (f - UtilityKotlinExtentionsKt.LIZIZ(70) > f2 || f2 > f + UtilityKotlinExtentionsKt.LIZIZ(14)) {
            return false;
        }
        return true;
    }

    public final C15FM LJ(boolean z) {
        RoomCartIcons roomCartIcons;
        List<String> listListOf;
        String str;
        String str2;
        InterfaceC1162704Zy<C2347221Gnd> interfaceC1162704ZyBl1;
        C2347221Gnd value;
        C2346411GmK c2346411GmKLIZ = C2346551GmY.LIZ(Integer.valueOf(this.LIZIZ), this.LIZ);
        if (c2346411GmKLIZ != null && (interfaceC1162704ZyBl1 = c2346411GmKLIZ.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null) {
            roomCartIcons = value.LIZJ;
        } else {
            roomCartIcons = null;
        }
        if (z) {
            if (roomCartIcons == null || (str2 = roomCartIcons.animatedCommonIconUrl) == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2)) == null) {
                if (EComABUtils.isUseNewCartIconStyle()) {
                    if (EComABUtils.isToolbarIconOpt()) {
                        listListOf = LJIIL.getValue();
                    } else {
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_no_flower_v2.4.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_no_flower_v2.4.webp"});
                    }
                } else {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_no_flower_online_v2.1.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_no_flower_online_v2.1.webp"});
                }
            }
        } else if (roomCartIcons == null || (str = roomCartIcons.animatedIconUrl) == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(str)) == null) {
            if (EComABUtils.isUseNewCartIconStyle()) {
                if (EComABUtils.isToolbarIconOpt()) {
                    listListOf = LJIIJJI.getValue();
                } else {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_v2.4.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_v2.4.webp"});
                }
            } else {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_online_v2.1.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_online_v2.1.webp"});
            }
        }
        return new C15FM(listListOf);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1GFN] */
    public CartCardLinkedAnimController(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
        UtilityKotlinExtentionsKt.LIZLLL(Fresco.getImagePipeline(), ECAppInfoService.INSTANCE.getApplicationContext(), new ALambdaS987S0100000_51(this, 24));
    }

    public final void LJIIIIZZ(int i, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                if (i >= 6) {
                    C1GFL c1gfl = this.LJ;
                    if (c1gfl != null) {
                        c1gfl.onAnimEnd();
                    }
                    this.LJ = null;
                }
            } else if (this.LIZJ && this.LIZLLL && i >= 14) {
                Function0<Unit> function0 = this.LJIIIIZZ;
                if (function0 != null) {
                    function0.invoke();
                }
                this.LJIIIIZZ = null;
            }
        }
        C1GFL c1gfl2 = this.LJ;
        if (c1gfl2 != null) {
            c1gfl2.LIZ();
        }
    }

    public static Animator LIZLLL(View view, float f, float f2, boolean z) {
        float f3;
        int i;
        if (ECLiveABUtils.INSTANCE.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() == 1) {
            f3 = 0.3125f;
        } else {
            f3 = 0.1875f;
        }
        if (!z ? f >= 0.0f : f2 >= 0.0f) {
            i = 1;
        } else {
            i = -1;
        }
        float fAbs = Math.abs(f2 - f);
        float f4 = i;
        float f5 = 0.0625f * fAbs * f4;
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fAbs * f3 * f4, 85.0f);
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", f5, fCoerceAtMost);
            objectAnimatorOfFloat.setDuration(LJFF());
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            return objectAnimatorOfFloat;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "rotation", fCoerceAtMost, f5);
        objectAnimatorOfFloat2.setDuration(LJFF());
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        return objectAnimatorOfFloat2;
    }

    public static Animator LIZJ(View view, float f, float f2, float f3, float f4, float f5) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.quadTo(0.0f, f5, f3, f4);
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, pathMeasure.getLength());
        valueAnimatorOfFloat.setDuration(LJFF());
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS214S0200000_13(pathMeasure, view, 0));
        return valueAnimatorOfFloat;
    }
}
