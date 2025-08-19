package com.ss.android.ugc.aweme.trade.goods.container;

import O.O;
import X.C1GFB;
import X.C2220671Bp0;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailInternalPopupController;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class GoodsDetailInternalPopupController {
    public final GoodsDetailBizContainerFragment LIZ;
    public final FrameLayout LIZIZ;
    public final FrameLayout LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final String LJI;
    public final String LJII;
    public final Set<ViewGroup> LJIIIIZZ;
    public final Set<Animator> LJIIIZ;
    public final Set<IPoiLynxKitDelegate> LJIIJ;
    public Integer LJIIJJI;
    public boolean LJIIL;

    public final void LJ() {
        Event event = new Event("goods_detail_close_secondary_page_finished", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", this.LIZ.getTraceSessionId())));
        EventCenter.enqueueEvent(event);
    }

    public final void LIZ() {
        this.LJIIL = false;
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 185));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08IN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.LIZLLL();
                this.a.LJ();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                FrameLayout frameLayout = this.a.LIZIZ;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                GoodsDetailInternalPopupController goodsDetailInternalPopupController = this.a;
                Integer num = goodsDetailInternalPopupController.LJIIJJI;
                if (num != null) {
                    int iIntValue = num.intValue();
                    View view = goodsDetailInternalPopupController.LJFF;
                    if (view != null) {
                        view.setVisibility(iIntValue);
                    }
                }
                this.a.LIZLLL();
                this.a.LJ();
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        this.LJIIIZ.add(valueAnimatorOfFloat);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(this, 184));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.08IJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                ValueAnimator valueAnimator = valueAnimatorOfFloat;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                FrameLayout frameLayout = this.LIZJ;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        this.LJIIIZ.add(valueAnimatorOfFloat2);
        valueAnimatorOfFloat2.start();
    }

    public final void LIZLLL() {
        Iterator<ViewGroup> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(it.next());
        }
        this.LJIIIIZZ.clear();
        Iterator<Animator> it2 = this.LJIIIZ.iterator();
        while (it2.hasNext()) {
            it2.next().cancel();
        }
        this.LJIIIZ.clear();
        for (IPoiLynxKitDelegate iPoiLynxKitDelegate : this.LJIIJ) {
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            Cube.LJIIL(iPoiLynxKitDelegate);
        }
        this.LJIIJ.clear();
    }

    public static int LIZIZ(String str) {
        Object objCreateFailure;
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("container_bg_color");
            if (queryParameter != null && queryParameter.length() == 8) {
                new StringBuilder();
                String strSubstring = queryParameter.substring(6, 8);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = queryParameter.substring(0, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                queryParameter = O.C(strSubstring, strSubstring2);
            }
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(O.C("#", queryParameter)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.con.goo57", "gcon4bgcol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final void LIZJ(String str, FrameLayout frameLayout) {
        C1GFB c1gfb = C1GFB.LIZ;
        if (str == null) {
            str = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfb.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, str);
        IPoiLynxKitDelegate iPoiLynxKitDelegateR40 = this.LIZ.R40(cubeInternalSchemaModelLIZLLL, AFLambdaS395S0000000_37.get$arr$(134));
        if (iPoiLynxKitDelegateR40 != null) {
            iPoiLynxKitDelegateR40.load(cubeInternalSchemaModelLIZLLL, AFLambdaS381S0000000_23.get$arr$(269));
            View viewRealView = iPoiLynxKitDelegateR40.realView();
            if (viewRealView != null) {
                frameLayout.addView(viewRealView);
            }
            this.LJIIJ.add(iPoiLynxKitDelegateR40);
        }
    }

    public GoodsDetailInternalPopupController(GoodsDetailBizContainerFragment fragment, FrameLayout frameLayout, FrameLayout frameLayout2, C2220671Bp0 c2220671Bp0, C2220671Bp0 c2220671Bp02, View view, String str, String str2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = frameLayout;
        this.LIZJ = frameLayout2;
        this.LIZLLL = c2220671Bp0;
        this.LJ = c2220671Bp02;
        this.LJFF = view;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = new LinkedHashSet();
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIJ = new LinkedHashSet();
    }
}
