package com.bytedance.locallife.pdp.container;

import O.O;
import X.C1276160jCl;
import X.C1GFA;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.pdp.container.GoodsDetailInternalPopupController;
import com.bytedance.locallife.pdp.view.GoodsDetailInternalPopupView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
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
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 29));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lQc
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
        this.LJIIIZ.add(valueAnimatorOfFloat);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(this, 28));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lJB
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
            C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
            Cube.LJIIJJI(iPoiLynxKitDelegate);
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
            CatcherTrace.reportThrowable(th, "c.b.lo.pd.con.goo57", "gcon4bgcol", "java/lang/Throwable", ProfileManager.VERSION);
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
        C1GFA c1gfa = C1GFA.LIZ;
        if (str == null) {
            str = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfa.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFA.LIZLLL(jCurrentTimeMillis, str);
        IPoiLynxKitDelegate iPoiLynxKitDelegatePO = this.LIZ.PO(cubeInternalSchemaModelLIZLLL, AFLambdaS395S0000000_37.get$arr$(36));
        if (iPoiLynxKitDelegatePO != null) {
            iPoiLynxKitDelegatePO.load(cubeInternalSchemaModelLIZLLL, AFLambdaS395S0000000_37.get$arr$(37));
            View viewRealView = iPoiLynxKitDelegatePO.realView();
            if (viewRealView != null) {
                frameLayout.addView(viewRealView);
            }
            this.LJIIJ.add(iPoiLynxKitDelegatePO);
        }
    }

    public GoodsDetailInternalPopupController(GoodsDetailBizContainerFragment fragment, GoodsDetailInternalPopupView goodsDetailInternalPopupView, GoodsDetailInternalPopupView goodsDetailInternalPopupView2, RoundLinearLayout roundLinearLayout, RoundLinearLayout roundLinearLayout2, View view, String str, String str2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = goodsDetailInternalPopupView;
        this.LIZJ = goodsDetailInternalPopupView2;
        this.LIZLLL = roundLinearLayout;
        this.LJ = roundLinearLayout2;
        this.LJFF = view;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = new LinkedHashSet();
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIJ = new LinkedHashSet();
    }
}
