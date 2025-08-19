package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.shopcard;

import X.AbstractC1011080cJD;
import X.AbstractC1011380cJh;
import X.C0XNL;
import X.C1010650cIW;
import X.C1010780cIj;
import X.C14HE;
import X.C507700Jor;
import X.C547560LSt;
import X.C920003bv;
import X.InterfaceC1010840cIp;
import X.InterfaceC2154508Pk;
import Y.AObserverS253S0100000_23;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.FeedNearbyShopView;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.MainPoiViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt;
import com.ss.android.ugc.aweme.feed.model.poi.NearbyPoiInfoStruct;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedShopCardPresenter extends AbstractC1011080cJD implements InterfaceC1010840cIp, View.OnLongClickListener, InterfaceC2154508Pk {
    public ConstraintLayout e;
    public SmartImageView f;
    public LottieAnimationView g;
    public ViewGroup h;
    public LottieAnimationView i;
    public FeedNearbyShopView j;
    public FeedNearbyShopView k;
    public AppCompatImageView l;

    /* renamed from: m, reason: collision with root package name */
    public View f8748m;
    public MainPoiViewHolder n;
    public View o;
    public float q;
    public volatile boolean r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f8749t;
    public volatile boolean u;
    public volatile boolean v;
    public volatile boolean w;
    public volatile boolean x;
    public View y;
    public int p = 1;
    public final GeckoResourceLoader z = new GeckoResourceLoader("nearby_resource_feeds_shop_card");
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 282));

    @Override // X.InterfaceC1010840cIp
    public final void dismiss() {
        Z();
    }

    public final void X() {
        Boolean boolValueOf;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = this.g;
        if (lottieAnimationView2 != null) {
            boolValueOf = Boolean.valueOf(lottieAnimationView2.isAnimating());
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false) && (lottieAnimationView = this.g) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    public final void Y() {
        Boolean boolValueOf;
        if (this.s) {
            LottieAnimationView lottieAnimationView = this.g;
            if (lottieAnimationView != null) {
                boolValueOf = Boolean.valueOf(lottieAnimationView.isAnimating());
            } else {
                boolValueOf = null;
            }
            if (!C547560LSt.LIZLLL(boolValueOf, false) && this.v) {
                LottieAnimationView lottieAnimationView2 = this.g;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.playAnimation();
                }
                this.x = true;
            }
        }
    }

    public final void Z() {
        Boolean boolValueOf;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = this.g;
        if (lottieAnimationView2 != null && lottieAnimationView2.getVisibility() == 0) {
            LottieAnimationView lottieAnimationView3 = this.g;
            if (lottieAnimationView3 != null) {
                boolValueOf = Boolean.valueOf(lottieAnimationView3.isAnimating());
            } else {
                boolValueOf = null;
            }
            if (!C547560LSt.LIZLLL(boolValueOf, false) && this.v && this.x && (lottieAnimationView = this.g) != null) {
                lottieAnimationView.resumeAnimation();
            }
        }
    }

    @Override // X.AbstractC1011080cJD
    public final void unBindSafe() {
        this.u = false;
        this.v = false;
        this.x = false;
        this.x = false;
        LottieAnimationView lottieAnimationView = this.g;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.i;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.cancelAnimation();
        }
        ((Animator) this.A.getValue()).cancel();
        MainPoiViewHolder mainPoiViewHolder = this.n;
        if (mainPoiViewHolder != null) {
            mainPoiViewHolder.LIZJ.LIZ();
        }
    }

    @Override // X.AbstractC1011080cJD
    public final void T() throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        int iDip2Px;
        ViewGroup.LayoutParams layoutParams2;
        int iDip2Px2;
        float f;
        int i;
        Aweme aweme;
        FrameLayout.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pmz);
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.mzn);
        this.g = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p_u);
        this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p_w);
        this.j = (FeedNearbyShopView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dsf);
        this.k = (FeedNearbyShopView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dsg);
        this.f8748m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yqa);
        this.l = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.mzo);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_h_res_0x7f0a593d);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b9k);
        Context context = getQContext().context();
        float fDip2Px = UIUtils.dip2Px(getQContext().context(), 44.0f);
        int statusBarHeight = ScreenUtils.getStatusBarHeight();
        View view = this.f8748m;
        FeedShopCardStruct feedShopCardStruct = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (C14HE.LJIIJJI() <= 0) {
                fDip2Px += statusBarHeight;
            }
            this.q = fDip2Px;
            marginLayoutParams.topMargin = (int) fDip2Px;
            View view2 = this.f8748m;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            }
        }
        boolean z = false;
        if (C14HE.LJIJ <= 0) {
            Context context2 = getQContext().context();
            C920003bv.LIZ.getClass();
            iDip2Px = (int) UIUtils.dip2Px(context2, C14HE.LJIIJ(context));
            View view3 = this.o;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            View view4 = this.o;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            iDip2Px = 0;
        }
        ConstraintLayout constraintLayout = this.e;
        if (constraintLayout != null) {
            layoutParams2 = constraintLayout.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams3.bottomMargin = iDip2Px;
            ConstraintLayout constraintLayout2 = this.e;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams3);
            }
        }
        if (C14HE.LJIJ <= 0) {
            C920003bv.LIZ.getClass();
            iDip2Px2 = (int) UIUtils.dip2Px(context, C14HE.LJIIJ(context));
        } else {
            iDip2Px2 = 0;
        }
        int i2 = (C14HE.LJIJI - iDip2Px2) - ((int) this.q);
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
            feedShopCardStruct = aweme.getFeedShopCardStruct();
        }
        if (FeedShopCardStructKt.LIZIZ(feedShopCardStruct)) {
            f = 562.0f;
        } else {
            f = 543.0f;
        }
        if (i2 < UIUtils.dip2Px(context, f)) {
            i = 2;
        } else {
            i = 1;
        }
        this.p = i;
        Context context3 = getQContext().context();
        if (this.p == 2) {
            z = true;
        }
        this.n = new MainPoiViewHolder(context3, z);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ixq);
        MainPoiViewHolder mainPoiViewHolder = this.n;
        if (mainPoiViewHolder != null) {
            View rootView = mainPoiViewHolder.LIZ;
            Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
            viewGroup.addView(rootView, new ViewGroup.LayoutParams(-1, -2));
        }
        this.h = viewGroup;
        View view5 = this.o;
        if (view5 != null) {
            C14HE c14he = C920003bv.LIZ;
            Context context4 = getQContext().context();
            c14he.getClass();
            IMExtKt.setHeight(view5, C14HE.LJFF(context4));
        }
        ConstraintLayout constraintLayout3 = this.e;
        if (constraintLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(constraintLayout3, this);
        }
        FeedNearbyShopView feedNearbyShopView = this.j;
        if (feedNearbyShopView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(feedNearbyShopView, this);
        }
        FeedNearbyShopView feedNearbyShopView2 = this.k;
        if (feedNearbyShopView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(feedNearbyShopView2, this);
        }
    }

    @Override // X.InterfaceC1010840cIp
    public final void LLIILZL(String str) {
        FeedShopCardStruct feedShopCardStruct;
        Aweme aweme;
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
            feedShopCardStruct = aweme.getFeedShopCardStruct();
        } else {
            feedShopCardStruct = null;
        }
        C1010650cIW.LIZLLL(feedShopCardStruct, str, 0);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return W(this, view);
        }
        OperateMonitor.onLongClick(view, FeedShopCardPresenter.class.getName());
        return W(this, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1011080cJD
    public final void observeVM(Fragment fragment) {
        if (fragment != 0) {
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            nearbyFeedCardVM.a.observe(fragment, new AObserverS253S0100000_23(this, 11));
            nearbyFeedCardVM.d.observe(fragment, new C507700Jor(new ALambdaS907S0100000_23(this, 285)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105  */
    @Override // X.AbstractC1011080cJD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(X.AbstractC1011380cJh r14) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.shopcard.FeedShopCardPresenter.U(X.0cJh):void");
    }

    public static void V(View view, List list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 150.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat2.setDuration(400L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(objectAnimatorOfFloat);
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
    }

    @Override // X.InterfaceC2154508Pk
    public final void LJJJJI(String clickArea, NearbyPoiInfoStruct nearbyPoiInfoStruct) {
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        FeedShopCardStruct feedShopCardStruct = null;
        if (Intrinsics.areEqual("long_press", clickArea)) {
            AbstractC1011380cJh abstractC1011380cJh = this.d;
            if (abstractC1011380cJh != null) {
                aweme2 = abstractC1011380cJh.b;
            } else {
                aweme2 = null;
            }
            Context context = getQContext().context();
            C1010780cIj.LIZ.getClass();
            C1010780cIj.LJFF(context, aweme2, this);
            X();
        }
        AbstractC1011380cJh abstractC1011380cJh2 = this.d;
        if (abstractC1011380cJh2 != null && (aweme = abstractC1011380cJh2.b) != null) {
            feedShopCardStruct = aweme.getFeedShopCardStruct();
        }
        C1010650cIW.LIZJ(clickArea, feedShopCardStruct, nearbyPoiInfoStruct, 0);
    }

    public static boolean W(FeedShopCardPresenter feedShopCardPresenter, View view) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(feedShopCardPresenter.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.sho23.fee285", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_module_shopcard_FeedShopCardPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        feedShopCardPresenter.getClass();
        feedShopCardPresenter.LJJJJI("long_press", null);
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
