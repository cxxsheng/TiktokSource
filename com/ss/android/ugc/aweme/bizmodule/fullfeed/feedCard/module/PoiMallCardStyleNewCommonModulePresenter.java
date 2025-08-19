package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module;

import X.AbstractC1011080cJD;
import X.AbstractC1011380cJh;
import X.C053E;
import X.C1005610cAO;
import X.C1005620cAP;
import X.C1010560cIN;
import X.C1010620cIT;
import X.C1010660cIX;
import X.C1010670cIY;
import X.C1010680cIZ;
import X.C14HE;
import X.C920003bv;
import X.InterfaceC1010580cIP;
import X.InterfaceC1651806Sb;
import X.InterfaceC836150WkM;
import X.RunnableC1010300cHx;
import X.RunnableC1010310cHy;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS2S0201000_3;
import Y.ACListenerS36S0200000_23;
import Y.AObserverS253S0100000_23;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardDislikeDialog;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardStyleNewInfoView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.ExtraInfo;
import com.ss.android.ugc.aweme.feed.model.poi.MallShopPoiStruct;
import com.ss.android.ugc.aweme.feed.model.poi.PoiEntryStruct;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class PoiMallCardStyleNewCommonModulePresenter extends AbstractC1011080cJD implements InterfaceC1651806Sb {
    public AnimatorSet B;
    public AnimatorSet C;
    public volatile long D;
    public final TransmitHandler E;
    public PoiMallCardDislikeDialog F;
    public final RunnableC1010310cHy G;
    public final RunnableC1010300cHx H;
    public ConstraintLayout e;
    public SmartImageView f;
    public FrameLayout g;
    public PoiMallCardStyleNewInfoView h;
    public ImageView i;
    public LinearLayout j;
    public DmtTextView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f8746m;
    public ImageView n;
    public ImageView o;
    public View p;
    public View q;
    public View r;
    public PoiMallCardStruct s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8747t;
    public boolean u;
    public int w;
    public int v = 3;
    public int x = -1;
    public float y = -1.0f;
    public float z = -1.0f;
    public float A = -1.0f;

    public abstract void W();

    public abstract void X();

    public abstract void Y();

    public abstract C1010560cIN Z();

    public void a0() {
    }

    public void b0() {
    }

    public void c0() {
    }

    public void d0() {
    }

    @Override // X.AbstractC1011080cJD
    public void unBindSafe() {
        V();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0cHy] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0cHx] */
    public PoiMallCardStyleNewCommonModulePresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiMallCardStyleNewCommonModulePresenter_<init>_mHandler");
        this.E = transmitHandler;
        this.G = new Runnable() { // from class: X.0cHy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiMallCardStyleNewInfoView poiMallCardStyleNewInfoView = this.a.h;
                if (poiMallCardStyleNewInfoView != null) {
                    AnimatorSet animatorSet = poiMallCardStyleNewInfoView.E;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(poiMallCardStyleNewInfoView.e, "alpha", 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(poiMallCardStyleNewInfoView.e, "translationY", 56.0f, 0.0f));
                    arrayList.add(ObjectAnimator.ofFloat(poiMallCardStyleNewInfoView.c, "alpha", 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(poiMallCardStyleNewInfoView.c, "translationY", 56.0f, 0.0f));
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(arrayList);
                    animatorSet2.setDuration(300L);
                    poiMallCardStyleNewInfoView.E = animatorSet2;
                    animatorSet2.start();
                }
            }
        };
        this.H = new Runnable() { // from class: X.0cHx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiMallCardStyleNewInfoView poiMallCardStyleNewInfoView = this.a.h;
                if (poiMallCardStyleNewInfoView != null) {
                    AnimatorSet animatorSet = poiMallCardStyleNewInfoView.F;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(poiMallCardStyleNewInfoView.d, "alpha", 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(poiMallCardStyleNewInfoView.d, "translationY", 76.0f, 0.0f));
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(arrayList);
                    animatorSet2.setDuration(300L);
                    poiMallCardStyleNewInfoView.F = animatorSet2;
                    animatorSet2.start();
                }
                ArrayList arrayList2 = new ArrayList();
                LinearLayout linearLayout = this.a.j;
                if (linearLayout != null) {
                    arrayList2.add(ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f, 1.0f));
                    arrayList2.add(ObjectAnimator.ofFloat(linearLayout, "translationY", 76.0f, 0.0f));
                }
                AnimatorSet animatorSet3 = this.a.B;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                }
                if (!arrayList2.isEmpty()) {
                    PoiMallCardStyleNewCommonModulePresenter poiMallCardStyleNewCommonModulePresenter = this.a;
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(arrayList2);
                    animatorSet4.setDuration(300L);
                    poiMallCardStyleNewCommonModulePresenter.B = animatorSet4;
                    AnimatorSet animatorSet5 = this.a.B;
                    if (animatorSet5 != null) {
                        animatorSet5.start();
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1651806Sb
    public final boolean LJJIZ() {
        Aweme aweme;
        C1010620cIT.LJ(this.s, "life_offline_module_click", "long_press");
        Context context = getQContext().context();
        InterfaceC836150WkM interfaceC836150WkM = new InterfaceC836150WkM() { // from class: X.0cIO
            @Override // X.InterfaceC836150WkM
            public final void dismiss() {
                this.LIZ.c0();
            }
        };
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null) {
            aweme = abstractC1011380cJh.b;
        } else {
            aweme = null;
        }
        PoiMallCardDislikeDialog poiMallCardDislikeDialogLJFF = C1010620cIT.LJFF(context, aweme, interfaceC836150WkM);
        if (poiMallCardDislikeDialogLJFF != null) {
            b0();
        }
        this.F = poiMallCardDislikeDialogLJFF;
        if (poiMallCardDislikeDialogLJFF != null) {
            return true;
        }
        return false;
    }

    public final void V() {
        QmiHandler.removeCallbacks2(this.E, this.G);
        QmiHandler.removeCallbacks2(this.E, this.H);
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.setAlpha(1.0f);
        }
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 != null) {
            linearLayout2.setTranslationY(0.0f);
        }
        AnimatorSet animatorSet2 = this.C;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
        }
        View view = this.q;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            imageView2.setTranslationY(0.0f);
        }
        View view2 = this.q;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
        }
        PoiMallCardStyleNewInfoView poiMallCardStyleNewInfoView = this.h;
        if (poiMallCardStyleNewInfoView != null) {
            AnimatorSet animatorSet3 = poiMallCardStyleNewInfoView.E;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = poiMallCardStyleNewInfoView.F;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
            poiMallCardStyleNewInfoView.e.setAlpha(1.0f);
            poiMallCardStyleNewInfoView.c.setAlpha(1.0f);
            poiMallCardStyleNewInfoView.d.setAlpha(1.0f);
            poiMallCardStyleNewInfoView.e.setTranslationY(0.0f);
            poiMallCardStyleNewInfoView.c.setTranslationY(0.0f);
            poiMallCardStyleNewInfoView.d.setTranslationY(0.0f);
        }
    }

    @Override // X.AbstractC1011080cJD
    public void T() {
        this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dqq);
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_o_res_0x7f0a5944);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i2__res_0x7f0a3e1d);
        this.h = (PoiMallCardStyleNewInfoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i3a);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_n_res_0x7f0a5943);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2rd_res_0x7f0abac9);
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2rf_res_0x7f0abacb);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2re_res_0x7f0abaca);
        this.f8746m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i3b);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_p_res_0x7f0a5945);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_q_res_0x7f0a5946);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yqe);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pm3);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.r1i);
        PoiMallCardStyleNewInfoView poiMallCardStyleNewInfoView = this.h;
        if (poiMallCardStyleNewInfoView != null) {
            poiMallCardStyleNewInfoView.setClickListener(this);
        }
    }

    @Override // X.InterfaceC1651806Sb
    public final void c(PoiMallCardStruct poiMallCardStruct) {
        PoiEntryStruct mainPoiClickEntry;
        C1010620cIT.LJ(poiMallCardStruct, "life_offline_module_click", "click_title");
        Context context = getQContext().context();
        SimplePoiInfoStruct mainPoiInfo = null;
        if (poiMallCardStruct != null) {
            mainPoiClickEntry = poiMallCardStruct.getMainPoiClickEntry();
            mainPoiInfo = poiMallCardStruct.getMainPoiInfo();
        } else {
            mainPoiClickEntry = null;
        }
        C1010620cIT.LIZLLL(context, mainPoiClickEntry, mainPoiInfo, "life_offline_click_title");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1011080cJD
    public final void observeVM(Fragment fragment) {
        if (fragment != 0) {
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            nearbyFeedCardVM.a.observe(fragment, new AObserverS253S0100000_23(this, 10));
            nearbyFeedCardVM.d.observe(fragment, new C053E(new ALambdaS907S0100000_23(this, 283)));
        }
    }

    @Override // X.AbstractC1011080cJD
    public final void U(AbstractC1011380cJh abstractC1011380cJh) throws Resources.NotFoundException {
        PoiMallCardStruct poiMallCardStruct;
        int iDip2Px;
        int statusBarHeight;
        int iDip2Px2;
        int statusBarHeight2;
        ViewGroup.LayoutParams layoutParams;
        ExtraInfo extraInfo;
        String showMoreText;
        boolean enhanceRecommendReason;
        SimplePoiInfoStruct mainPoiInfo;
        String poiName;
        String mainPoiHotDesc;
        List<MallShopPoiStruct> mallShopPoiList;
        int mallType;
        InterfaceC1010580cIP c1010670cIY;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ExtraInfo extraInfo2;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        FrameLayout.LayoutParams layoutParams2;
        Aweme aweme;
        AbstractC1011380cJh abstractC1011380cJh2 = this.d;
        if (abstractC1011380cJh2 != null && (aweme = abstractC1011380cJh2.b) != null) {
            poiMallCardStruct = aweme.getPoiMallCardStruct();
        } else {
            poiMallCardStruct = null;
        }
        this.s = poiMallCardStruct;
        CrashlyticsWrapper.log(4, "PoiMallCardNewCommon", "bind data");
        Context context = getQContext().context();
        this.x = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0708a6);
        X();
        this.A = UIUtils.dip2Px(context, 603.0f);
        Y();
        this.z = UIUtils.dip2Px(context, 550.0f);
        W();
        this.y = UIUtils.dip2Px(context, 560.0f);
        int i2 = this.x;
        if (C14HE.LJIJ <= 0) {
            C920003bv.LIZ.getClass();
            iDip2Px = (int) UIUtils.dip2Px(context, C14HE.LJIIJ(context));
        } else {
            iDip2Px = 0;
        }
        if (C14HE.LJIIJJI() <= 0) {
            statusBarHeight = ScreenUtils.getStatusBarHeight();
        } else {
            statusBarHeight = 0;
        }
        int i3 = ((C14HE.LJIJI - iDip2Px) - statusBarHeight) - i2;
        int i4 = 3;
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            this.w = 1;
            if (i3 < this.y) {
                i4 = 2;
            }
            this.v = i4;
        } else {
            float f = i3;
            if (f < this.A) {
                this.w = 1;
            } else {
                this.w = 0;
            }
            if (f < this.z) {
                i4 = 2;
            }
            this.v = i4;
        }
        if (C14HE.LJIJ <= 0) {
            Context context2 = getQContext().context();
            C14HE c14he = C920003bv.LIZ;
            Context context3 = getQContext().context();
            c14he.getClass();
            iDip2Px2 = (int) UIUtils.dip2Px(context2, C14HE.LJIIJ(context3));
            View view = this.r;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = this.r;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            iDip2Px2 = 0;
        }
        if (C14HE.LJIIJJI() <= 0) {
            statusBarHeight2 = ScreenUtils.getStatusBarHeight();
        } else {
            statusBarHeight2 = 0;
        }
        ConstraintLayout constraintLayout = this.e;
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.bottomMargin = iDip2Px2;
            ConstraintLayout constraintLayout2 = this.e;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
            }
        }
        View view3 = this.p;
        int i5 = statusBarHeight2 + this.x;
        if (view3 != null && i5 >= 0) {
            ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams4.topMargin = i5;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams4);
            }
        }
        a0();
        PoiMallCardStruct poiMallCardStruct2 = this.s;
        C1010560cIN theme = Z();
        ImageView imageView = this.n;
        if (imageView != null) {
            PoiMallCardStruct poiMallCardStruct3 = this.s;
            if (poiMallCardStruct3 != null && poiMallCardStruct3.getMallType() == 2) {
                i = theme.LIZ;
            } else {
                i = theme.LIZIZ;
            }
            imageView.setImageResource(i);
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            imageView2.setImageResource(theme.LIZJ);
        }
        final PoiMallCardStyleNewInfoView poiMallCardStyleNewInfoView = this.h;
        int i6 = -1;
        if (poiMallCardStyleNewInfoView != null) {
            int i7 = this.v;
            int i8 = this.w;
            Intrinsics.checkNotNullParameter(theme, "theme");
            if (poiMallCardStruct2 != null && (extraInfo2 = poiMallCardStruct2.getExtraInfo()) != null) {
                enhanceRecommendReason = extraInfo2.getEnhanceRecommendReason();
            } else {
                enhanceRecommendReason = false;
            }
            if (i8 == 1) {
                if (enhanceRecommendReason) {
                    poiMallCardStyleNewInfoView.f = poiMallCardStyleNewInfoView.j;
                    poiMallCardStyleNewInfoView.k = poiMallCardStyleNewInfoView.o;
                    poiMallCardStyleNewInfoView.p = poiMallCardStyleNewInfoView.f8753t;
                    poiMallCardStyleNewInfoView.u = poiMallCardStyleNewInfoView.y;
                    poiMallCardStyleNewInfoView.z = poiMallCardStyleNewInfoView.D;
                } else {
                    poiMallCardStyleNewInfoView.f = poiMallCardStyleNewInfoView.h;
                    poiMallCardStyleNewInfoView.k = poiMallCardStyleNewInfoView.f8752m;
                    poiMallCardStyleNewInfoView.p = poiMallCardStyleNewInfoView.r;
                    poiMallCardStyleNewInfoView.u = poiMallCardStyleNewInfoView.w;
                    poiMallCardStyleNewInfoView.z = poiMallCardStyleNewInfoView.B;
                }
            } else if (enhanceRecommendReason) {
                poiMallCardStyleNewInfoView.f = poiMallCardStyleNewInfoView.i;
                poiMallCardStyleNewInfoView.k = poiMallCardStyleNewInfoView.n;
                poiMallCardStyleNewInfoView.p = poiMallCardStyleNewInfoView.s;
                poiMallCardStyleNewInfoView.u = poiMallCardStyleNewInfoView.x;
                poiMallCardStyleNewInfoView.z = poiMallCardStyleNewInfoView.C;
            } else {
                poiMallCardStyleNewInfoView.f = poiMallCardStyleNewInfoView.g;
                poiMallCardStyleNewInfoView.k = poiMallCardStyleNewInfoView.l;
                poiMallCardStyleNewInfoView.p = poiMallCardStyleNewInfoView.q;
                poiMallCardStyleNewInfoView.u = poiMallCardStyleNewInfoView.v;
                poiMallCardStyleNewInfoView.z = poiMallCardStyleNewInfoView.A;
            }
            LinearLayout linearLayout = poiMallCardStyleNewInfoView.d;
            int i9 = poiMallCardStyleNewInfoView.u;
            int i10 = poiMallCardStyleNewInfoView.z;
            if (linearLayout != null && (i9 >= 0 || i10 >= 0)) {
                ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    if (i9 >= 0) {
                        marginLayoutParams3.topMargin = i9;
                    }
                    if (i10 >= 0) {
                        marginLayoutParams3.bottomMargin = i10;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams3);
                }
            }
            LinearLayout linearLayout2 = poiMallCardStyleNewInfoView.e;
            int i11 = poiMallCardStyleNewInfoView.k;
            if (linearLayout2 != null && i11 >= 0) {
                ViewGroup.LayoutParams layoutParams5 = linearLayout2.getLayoutParams();
                if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                    marginLayoutParams2.topMargin = i11;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams2);
                }
            }
            DmtTextView dmtTextView = poiMallCardStyleNewInfoView.c;
            int i12 = poiMallCardStyleNewInfoView.p;
            if (dmtTextView != null && i12 >= 0) {
                ViewGroup.LayoutParams layoutParams6 = dmtTextView.getLayoutParams();
                if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                    marginLayoutParams.bottomMargin = i12;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
                }
            }
            if (poiMallCardStruct2 != null) {
                mainPoiInfo = poiMallCardStruct2.getMainPoiInfo();
            } else {
                mainPoiInfo = null;
            }
            DmtTextView dmtTextView2 = poiMallCardStyleNewInfoView.b;
            if (mainPoiInfo != null) {
                poiName = mainPoiInfo.getPoiName();
            } else {
                poiName = null;
            }
            dmtTextView2.setText(poiName);
            DmtTextView dmtTextView3 = poiMallCardStyleNewInfoView.c;
            if (poiMallCardStruct2 != null) {
                mainPoiHotDesc = poiMallCardStruct2.getMainPoiHotDesc();
            } else {
                mainPoiHotDesc = null;
            }
            C1010680cIZ.LJ(dmtTextView3, mainPoiHotDesc);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiMallCardStyleNewInfoView.a, new ACListenerS17S0200000_3(poiMallCardStyleNewInfoView, poiMallCardStruct2, 58));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(poiMallCardStyleNewInfoView.a, new View.OnLongClickListener() { // from class: X.06Sa
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view4) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view4);
                    }
                    OperateMonitor.onLongClick(view4, ViewOnLongClickListenerC1651706Sa.class.getName());
                    return LIZ(this, view4);
                }

                public static boolean LIZ(ViewOnLongClickListenerC1651706Sa viewOnLongClickListenerC1651706Sa, View view4) {
                    boolean zLJJIZ;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC1651706Sa.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.PoiMallCardStyleNewInfoView$bindView$2", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_PoiMallCardStyleNewInfoView$bindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    InterfaceC1651806Sb clickListener = poiMallCardStyleNewInfoView.getClickListener();
                    if (clickListener != null) {
                        zLJJIZ = clickListener.LJJIZ();
                    } else {
                        zLJJIZ = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zLJJIZ);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            if (poiMallCardStruct2 != null) {
                mallShopPoiList = poiMallCardStruct2.getMallShopPoiList();
                mallType = poiMallCardStruct2.getMallType();
            } else {
                mallShopPoiList = null;
                mallType = 1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(poiMallCardStyleNewInfoView.d);
            if (mallShopPoiList != null) {
                int i13 = 0;
                for (MallShopPoiStruct mallShopPoiStruct : mallShopPoiList) {
                    if (enhanceRecommendReason) {
                        Context context4 = poiMallCardStyleNewInfoView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        c1010670cIY = new C1010660cIX(context4);
                    } else {
                        Context context5 = poiMallCardStyleNewInfoView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        c1010670cIY = new C1010670cIY(context5);
                    }
                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(i6, -2);
                    if (i13 != 0) {
                        layoutParams7.topMargin = poiMallCardStyleNewInfoView.f;
                    }
                    poiMallCardStyleNewInfoView.d.addView(c1010670cIY.getItemView(), layoutParams7);
                    c1010670cIY.LIZ(mallType, mallShopPoiStruct);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1010670cIY.getItemView(), new ACListenerS2S0201000_3(poiMallCardStyleNewInfoView, i13, mallShopPoiStruct, 5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1010670cIY.getItemView(), new View.OnLongClickListener() { // from class: X.06SZ
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view4) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view4);
                            }
                            OperateMonitor.onLongClick(view4, C06SZ.class.getName());
                            return LIZ(this, view4);
                        }

                        public static boolean LIZ(C06SZ c06sz, View view4) {
                            boolean zLJJIZ;
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(c06sz.toString());
                                    sb.append(',');
                                    if (view4 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view4.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.PoiMallCardStyleNewInfoView$bindItemView$2", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_PoiMallCardStyleNewInfoView$bindItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            InterfaceC1651806Sb clickListener = poiMallCardStyleNewInfoView.getClickListener();
                            if (clickListener != null) {
                                zLJJIZ = clickListener.LJJIZ();
                            } else {
                                zLJJIZ = false;
                            }
                            Boolean boolValueOf = Boolean.valueOf(zLJJIZ);
                            if (boolValueOf != null) {
                                return boolValueOf.booleanValue();
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    i13++;
                    if (i13 >= i7) {
                        break;
                    } else {
                        i6 = -1;
                    }
                }
            }
        }
        LinearLayout linearLayout3 = this.j;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS36S0200000_23(this, poiMallCardStruct2, 7));
        }
        ConstraintLayout constraintLayout3 = this.e;
        if (constraintLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(constraintLayout3, new View.OnLongClickListener() { // from class: X.051W
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view4) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view4);
                    }
                    OperateMonitor.onLongClick(view4, C051W.class.getName());
                    return LIZ(this, view4);
                }

                public static boolean LIZ(C051W c051w, View view4) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c051w.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.PoiMallCardStyleNewCommonModulePresenter$bindView$2", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_module_PoiMallCardStyleNewCommonModulePresenter$bindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Boolean boolValueOf = Boolean.valueOf(c051w.a.LJJIZ());
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        LinearLayout linearLayout4 = this.j;
        if (linearLayout4 != null) {
            linearLayout4.setBackgroundResource(theme.LJ);
        }
        DmtTextView dmtTextView4 = this.k;
        if (dmtTextView4 != null) {
            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), theme.LJI));
        }
        if (poiMallCardStruct2 != null && (extraInfo = poiMallCardStruct2.getExtraInfo()) != null && (showMoreText = extraInfo.getShowMoreText()) != null && showMoreText.length() != 0) {
            DmtTextView dmtTextView5 = this.k;
            if (dmtTextView5 != null) {
                dmtTextView5.setText(showMoreText);
            }
            if (theme.LJFF == -1) {
                ImageView imageView3 = this.l;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
            } else {
                ImageView imageView4 = this.l;
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                }
                ImageView imageView5 = this.l;
                if (imageView5 != null) {
                    imageView5.setImageResource(theme.LJFF);
                }
            }
        } else {
            DmtTextView dmtTextView6 = this.k;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(R.string.__res_0x7f1161d2);
            }
            ImageView imageView6 = this.l;
            if (imageView6 != null) {
                imageView6.setVisibility(8);
            }
        }
        if (this.s == null) {
            C1005620cAP.LJ(new C1005610cAO("poi_mall_client_card_show_result", 0, "poi_mall_card_invalid", null, null, null, null, 120), null);
        }
        CrashlyticsWrapper.log(4, "PoiMallCardNewCommon", "bind data finished");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    @Override // X.InterfaceC1651806Sb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(int r13, com.ss.android.ugc.aweme.feed.model.poi.MallShopPoiStruct r14) {
        /*
            r12 = this;
            java.lang.String r9 = "life_offline_module_click"
            java.lang.String r10 = "click_poi_card"
            java.lang.String r11 = "mall"
            com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct r0 = r12.s
            r3 = 0
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r8 = r0.getMainPoiInfo()
        Lf:
            com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct r7 = r12.s
            X.0cIV r4 = new X.0cIV
            r6 = r14
            r5 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            X.C1010680cIZ.LIZ(r4)
            if (r6 == 0) goto L6c
            com.ss.android.ugc.aweme.feed.model.poi.PoiEntryStruct r0 = r6.getDetailEntry()
            if (r0 == 0) goto L6c
            int r0 = r0.getEntryType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L2b:
            com.ss.android.ugc.aweme.feed.model.poi.PoiEntryType r0 = com.ss.android.ugc.aweme.feed.model.poi.PoiEntryType.ENTRY_TYPE_LIFE_MALL
            int r1 = r0.getType()
            if (r2 == 0) goto L55
            int r0 = r2.intValue()
            if (r0 != r1) goto L55
            com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct r0 = r12.s
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r2 = r0.getMainPoiInfo()
        L41:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r12.getQContext()
            android.content.Context r1 = r0.context()
            if (r6 == 0) goto L4f
            com.ss.android.ugc.aweme.feed.model.poi.PoiEntryStruct r3 = r6.getDetailEntry()
        L4f:
            java.lang.String r0 = "life_offline_click_poi_card"
            X.C1010620cIT.LIZLLL(r1, r3, r2, r0)
            return
        L55:
            com.ss.android.ugc.aweme.feed.model.poi.PoiEntryType r0 = com.ss.android.ugc.aweme.feed.model.poi.PoiEntryType.ENTRY_TYPE_POI_DETAIL
            int r1 = r0.getType()
            if (r2 == 0) goto L6a
            int r0 = r2.intValue()
            if (r0 != r1) goto L6a
            if (r6 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r2 = r6.getPoiInfo()
            goto L41
        L6a:
            r2 = r3
            goto L41
        L6c:
            r2 = r3
            goto L2b
        L6e:
            r8 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter.z(int, com.ss.android.ugc.aweme.feed.model.poi.MallShopPoiStruct):void");
    }
}
