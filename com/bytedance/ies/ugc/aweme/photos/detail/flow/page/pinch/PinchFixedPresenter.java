package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch;

import X.C0B9O;
import X.C1068520dnr;
import X.C1072310dty;
import X.C1665930tLQ;
import X.C2355051H0q;
import X.C506790JnO;
import X.InterfaceC1068150dnG;
import X.InterfaceC1657760t8F;
import X.InterfaceC1665920tLP;
import X.InterfaceC1665970tLU;
import X.InterfaceC2355071H0s;
import Y.AObjectS87S0200000_33;
import Y.ATListenerS216S0300000_33;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchFixedPresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class PinchFixedPresenter extends PinchBasicPresenter {
    public boolean F;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7781J;
    public final OwnerViewModelLazy E = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS864S0100000_33((InterfaceC1068150dnG) this, 101), null);
    public float G = 1.0f;
    public float H = 1.0f;
    public final C1665930tLQ K = new ViewPager.OnPageChangeListener() { // from class: X.0tLQ
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            InterfaceC1665920tLP interfaceC1665920tLP;
            PinchFixedPresenter pinchFixedPresenter = this.a;
            if (!pinchFixedPresenter.F || (interfaceC1665920tLP = pinchFixedPresenter.k) == null) {
                return;
            }
            IPinchViewModel iPinchViewModelLJJJJIZL = pinchFixedPresenter.LJJJJIZL();
            View viewLJII = interfaceC1665920tLP.LJII();
            if (viewLJII == null) {
                return;
            }
            iPinchViewModelLJJJJIZL.tS(viewLJII);
            this.a.LJJJZ(interfaceC1665920tLP);
            this.a.LJJJJIZL().tF0(TuplesKt.to(0, 6));
        }
    };

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter
    public final void LJJJJZI() {
        InterfaceC1665920tLP interfaceC1665920tLP = this.k;
        if (interfaceC1665920tLP != null) {
            interfaceC1665920tLP.removeOnPageChangeListener(this.K);
        }
        View view = this.I;
        if (view != null) {
            view.setVisibility(8);
        }
        this.I = null;
        super.LJJJJZI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter, X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        super.LJJIIJZLJL();
        ((C1068520dnr) this.E.getValue()).a.LIZLLL(getOwner(), new C506790JnO(new ALambdaS917S0100000_33(this, 92)));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter
    public final void LJJJI() {
        super.LJJJI();
        LJJJJIZL().QM(true);
        LJJJJIZL().tF0(TuplesKt.to(0, 7));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter
    public final void LJJJJI(boolean z) {
        LJJJJ(false, z);
        this.A = false;
        LJJJJL().a = false;
        LJJJJIZL().VJ(false);
        LJJJJIZL().QM(false);
        LJJJJIZL().tF0(TuplesKt.to(0, 8));
    }

    public final void LJJJLZIJ(InterfaceC1665920tLP interfaceC1665920tLP) {
        Aweme aweme;
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        C1072310dty c1072310dty = this.z;
        if (c1072310dty != null) {
            aweme = c1072310dty.LIZ;
        } else {
            aweme = null;
        }
        if (!photosScaleService.LIZ(aweme)) {
            return;
        }
        View pinchOriginView = interfaceC1665920tLP.getPinchOriginView();
        if (pinchOriginView != null) {
            LJJJJIZL().tS(pinchOriginView);
            LJJJJL().b = false;
        }
        if (pinchOriginView instanceof AssembleScaleView) {
            ((AssembleScaleView) pinchOriginView).LJIILIIL();
        }
    }

    public final void LJJJZ(final InterfaceC1665920tLP interfaceC1665920tLP) {
        final InterfaceC1657760t8F pinchController = interfaceC1665920tLP.getPinchController();
        if (!(pinchController instanceof InterfaceC1665970tLU)) {
            return;
        }
        final HandyViewPager slidesViewPager = interfaceC1665920tLP.getSlidesViewPager();
        if (slidesViewPager.getChildCount() == 0) {
            slidesViewPager.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: X.0tLT
                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public final void onChildViewRemoved(View view, View view2) {
                }

                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public final void onChildViewAdded(View view, View view2) {
                    if (view2 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lgv) != null) {
                        slidesViewPager.setOnHierarchyChangeListener(null);
                        this.LJJJZ(interfaceC1665920tLP);
                    }
                }
            });
            return;
        }
        int childCount = slidesViewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            final AssembleScaleView assembleScaleView = (AssembleScaleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(slidesViewPager.getChildAt(i), R.id.lgv);
            if (assembleScaleView != null) {
                assembleScaleView.setOnScaleChangeListener(new InterfaceC1665970tLU() { // from class: X.0tLO
                    @Override // X.InterfaceC1665970tLU
                    public final void LIZLLL(float f, float f2, float f3) {
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void LJIIIIZZ(float f, float f2, float f3, float f4, float f5) {
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void LJIIL(float f, float f2, float f3, float f4) {
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void LJIILLIIL() {
                        ((InterfaceC1665970tLU) pinchController).LJIILLIIL();
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void onTap() {
                        View pinchOriginView = interfaceC1665920tLP.getPinchOriginView();
                        if ((pinchOriginView instanceof AssembleScaleView) && !((AssembleScaleView) pinchOriginView).LJIILIIL()) {
                            return;
                        }
                        this.LJJJLZIJ(interfaceC1665920tLP);
                        ((InterfaceC1665970tLU) pinchController).onTap();
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void LJIIJ() {
                        ViewParent parent;
                        PinchFixedPresenter pinchFixedPresenter = this;
                        pinchFixedPresenter.A = false;
                        pinchFixedPresenter.LJJJJL().a = false;
                        View pinchOriginView = interfaceC1665920tLP.getPinchOriginView();
                        if (pinchOriginView != null && (parent = pinchOriginView.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                        this.LJJJJIZL().hW(true);
                        this.LJJJLZIJ(interfaceC1665920tLP);
                        if (this.f7781J) {
                            return;
                        }
                        ((InterfaceC1665970tLU) pinchController).LJIIJ();
                        PinchFixedPresenter pinchFixedPresenter2 = this;
                        if (pinchFixedPresenter2.H < 1.0f) {
                            if (pinchFixedPresenter2.G == 1.0f || PhotosScaleService.INSTANCE.LJIIJJI()) {
                                PinchFixedPresenter pinchFixedPresenter3 = this;
                                if (pinchFixedPresenter3.B) {
                                    pinchFixedPresenter3.LJJJJI(false);
                                    this.LJJJJLL("pinch", "clean_mode");
                                }
                            }
                        }
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void LJI(C2355051H0q c2355051H0q) {
                        this.G = assembleScaleView.getScale();
                        ((InterfaceC1665970tLU) pinchController).LJI(c2355051H0q);
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void LJFF(C2355051H0q c2355051H0q) {
                        this.LJJJJL().b = assembleScaleView.LJIILIIL();
                        this.H = assembleScaleView.getScale();
                        ((InterfaceC1665970tLU) pinchController).LJFF(c2355051H0q);
                        PinchFixedPresenter pinchFixedPresenter = this;
                        if (pinchFixedPresenter.H > 1.0f) {
                            pinchFixedPresenter.LJJJJLL("pinch", "fix_mode");
                        } else {
                            if (!pinchFixedPresenter.f7781J) {
                                return;
                            }
                            pinchFixedPresenter.LJJJJLL("pinch", "constant");
                        }
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void LJII(float f, MotionEvent motionEvent) {
                        if (f > 1.0f) {
                            onTap();
                        }
                    }

                    @Override // X.InterfaceC1665970tLU
                    public final void LJIILJJIL(MotionEvent motionEvent, float f, float f2) {
                        ((InterfaceC1665970tLU) pinchController).LJIILJJIL(motionEvent, f, f2);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter
    public final void LJJJLL(C1072310dty cardData) {
        InterfaceC1665920tLP interfaceC1665920tLP;
        View viewAl1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        super.LJJJLL(cardData);
        this.F = false;
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        if (!photosScaleService.LIZ(cardData.LIZ) || (interfaceC1665920tLP = this.k) == null) {
            return;
        }
        this.F = true;
        LJJJZ(interfaceC1665920tLP);
        interfaceC1665920tLP.setOnLongPressInterceptor(new C0B9O() { // from class: X.0tGj
            @Override // X.C0B9O
            public final boolean onLongPressIntercept(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (view instanceof AssembleScaleView) {
                    return ((AssembleScaleView) view).l;
                }
                return false;
            }
        });
        interfaceC1665920tLP.addOnPageChangeListener(this.K);
        LJJJJIZL().IS(getOwner(), new AObjectS87S0200000_33(this, cardData, 1));
        if (photosScaleService.LJIILLIIL() && (viewAl1 = LJJJJJL().al1()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewAl1, R.id.tbg)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS216S0300000_33(new C2355051H0q(getContext(), new InterfaceC2355071H0s() { // from class: X.0tLS
                @Override // X.InterfaceC2355071H0s
                public final boolean LIZ(C2355051H0q c2355051H0q) {
                    return false;
                }

                @Override // X.InterfaceC2355071H0s
                public final void LJFF(C2355051H0q c2355051H0q) {
                    ViewParent parent;
                    View view = this.LIZ.I;
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                }

                @Override // X.InterfaceC2355071H0s
                public final void LJI(C2355051H0q c2355051H0q) {
                    ViewParent parent;
                    View view = this.LIZ.I;
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    this.LIZ.LJJJIL("pinch", false);
                    this.LIZ.f7781J = true;
                }
            }), this, new ArrayList(), 1));
        }
    }
}
