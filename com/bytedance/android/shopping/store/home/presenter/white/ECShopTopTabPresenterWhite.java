package com.bytedance.android.shopping.store.home.presenter.white;

import X.C0BG7;
import X.C0DU9;
import X.C357840Dtj;
import X.C363000E4x;
import X.C598120NRf;
import X.C601510Nbm;
import X.C603250Nea;
import X.C603390Neo;
import X.InterfaceC603750NfO;
import Y.AObjectS152S0100000_14;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.home.presenter.white.ECShopTopTabPresenterWhite;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.shopping.store.tabkit.TabKitPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.base.widget.round.RoundFrameLayoutLite;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECShopTopTabPresenterWhite extends ECShopBasePresenter implements ECTabLayout.OnTabSelectedListener, C0BG7, ByteXGenericLifecycleObserver {
    public final ValueAnimator A;
    public boolean B;
    public final InterfaceC603750NfO r;
    public ECTabLayout s;

    /* renamed from: t, reason: collision with root package name */
    public RoundFrameLayoutLite f7242t;
    public View u;
    public FrameLayout v;
    public ViewGroup w;
    public View x;
    public final Lazy y;
    public C598120NRf z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(ECTabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(ECTabLayout.Tab tab) {
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(ECTabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        d0().Z = SystemClock.elapsedRealtime();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (d0().W != null) {
            SystemClock.elapsedRealtime();
            d0();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        String strLIZIZ;
        C598120NRf c598120NRf = this.z;
        if (c598120NRf != null) {
            ECStoreViewModel eCStoreViewModelD0 = d0();
            String strLIZ = c598120NRf.LIZ(getView());
            PageFinder pageFinderVia = PageFinder.via(getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, String> mapEmptyMap = c598120NRf.LJIILIIL;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C598120NRf c598120NRf2 = d0().W;
            if (c598120NRf2 != null) {
                strLIZIZ = c598120NRf2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            eCStoreViewModelD0.doAnyEventActionWithBtm(strLIZ, pageFinderVia, "stay_store_page_tab", MapsKt__MapsKt.plus(mapEmptyMap, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", strLIZIZ))), new Pair[0]);
        }
    }

    public final void Q0() {
        C603250Nea c603250NeaUH;
        int size;
        MutableLiveData<C603390Neo> mutableLiveData;
        C603390Neo value;
        List<C603390Neo> listLJIIL;
        InterfaceC603750NfO interfaceC603750NfO = this.r;
        View view = null;
        if (interfaceC603750NfO != null) {
            c603250NeaUH = interfaceC603750NfO.uH();
        } else {
            c603250NeaUH = null;
        }
        if (c603250NeaUH != null && (mutableLiveData = c603250NeaUH.j) != null && (value = mutableLiveData.getValue()) != null && (listLJIIL = value.LJIIL()) != null) {
            size = listLJIIL.size();
        } else {
            size = 0;
        }
        if (size > 1) {
            RoundFrameLayoutLite roundFrameLayoutLite = this.f7242t;
            if (roundFrameLayoutLite == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite = null;
            }
            roundFrameLayoutLite.setVisibility(0);
            View view2 = this.u;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayoutPlaceHolder");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.x;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerbg");
            } else {
                view = view3;
            }
            C363000E4x.LJ(view, getQContext().context().getResources().getDrawable(R.drawable.__res_0x7f081acb));
        } else {
            RoundFrameLayoutLite roundFrameLayoutLite2 = this.f7242t;
            if (roundFrameLayoutLite2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite2 = null;
            }
            roundFrameLayoutLite2.setVisibility(8);
            View view4 = this.u;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayoutPlaceHolder");
                view4 = null;
            }
            view4.setVisibility(8);
            View view5 = this.x;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerbg");
            } else {
                view = view5;
            }
            C363000E4x.LJ(view, getQContext().context().getResources().getDrawable(R.drawable.__res_0x7f081acd));
        }
        M0();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0112 A[PHI: r9
      0x0112: PHI (r9v3 com.bytedance.android.ec.model.ECUrlModel) = 
      (r9v2 com.bytedance.android.ec.model.ECUrlModel)
      (r9v5 com.bytedance.android.ec.model.ECUrlModel)
      (r9v5 com.bytedance.android.ec.model.ECUrlModel)
      (r9v5 com.bytedance.android.ec.model.ECUrlModel)
     binds: [B:81:0x016a, B:64:0x0103, B:66:0x010a, B:68:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M0() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.white.ECShopTopTabPresenterWhite.M0():void");
    }

    @Override // X.C0BG7
    public final void LJJLJ(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.C0BG7
    public final void LJLLL(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.C0BG7
    public final void LLLZIL(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.C0BG7
    public final void LLLLLILLIL(ECTabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Q0();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public ECShopTopTabPresenterWhite(InterfaceC603750NfO interfaceC603750NfO) {
        Fragment fragment;
        if (interfaceC603750NfO instanceof Fragment) {
            fragment = (Fragment) interfaceC603750NfO;
        } else {
            fragment = null;
        }
        super(fragment);
        this.r = interfaceC603750NfO;
        new ArrayList();
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 427));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, DimensUtilKt.getDpFloat(32));
        valueAnimatorOfFloat.setDuration(1L);
        this.A = valueAnimatorOfFloat;
    }

    public final void R0(float f) {
        boolean z;
        if (f > 0.95d) {
            z = true;
        } else {
            z = false;
        }
        if (z == this.B) {
            return;
        }
        this.B = z;
        RoundFrameLayoutLite roundFrameLayoutLite = null;
        if (z) {
            RoundFrameLayoutLite roundFrameLayoutLite2 = this.f7242t;
            if (roundFrameLayoutLite2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite2 = null;
            }
            roundFrameLayoutLite2.setBackgroundColor(0);
            RoundFrameLayoutLite roundFrameLayoutLite3 = this.f7242t;
            if (roundFrameLayoutLite3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite3 = null;
            }
            roundFrameLayoutLite3.setLeftTopRadius(0.0f);
            RoundFrameLayoutLite roundFrameLayoutLite4 = this.f7242t;
            if (roundFrameLayoutLite4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite4 = null;
            }
            roundFrameLayoutLite4.setRightTopRadius(0.0f);
            this.A.addUpdateListener(new AUListenerS199S0100000_14(this, 19));
            TimonTransmit.android_animation_Animator_addListener(this.A, new AnimatorListenerAdapter() { // from class: X.0Nbd
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.getView();
                    final ECShopTopTabPresenterWhite eCShopTopTabPresenterWhite = this.a;
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Nbe
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ECTabLayout.Tab next;
                            Integer numLJIILIIL;
                            Integer numValueOf;
                            C601510Nbm c601510Nbm;
                            C603390Neo tab;
                            ECTabLayout eCTabLayout = eCShopTopTabPresenterWhite.s;
                            ECTabLayout eCTabLayout2 = null;
                            if (eCTabLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                eCTabLayout = null;
                            }
                            List<ECTabLayout.Tab> listLJIIIZ = ExtensionsKt.LJIIIZ(eCTabLayout);
                            ECShopTopTabPresenterWhite eCShopTopTabPresenterWhite2 = eCShopTopTabPresenterWhite;
                            Iterator<ECTabLayout.Tab> it = listLJIIIZ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    View customView = next.getCustomView();
                                    if ((customView instanceof C601500Nbl) && (c601510Nbm = (C601510Nbm) customView) != null && (tab = c601510Nbm.getTab()) != null) {
                                        numLJIILIIL = tab.LJIILIIL();
                                    } else {
                                        numLJIILIIL = null;
                                    }
                                    C598120NRf c598120NRf = eCShopTopTabPresenterWhite2.z;
                                    if (c598120NRf != null) {
                                        numValueOf = Integer.valueOf(c598120NRf.LIZLLL);
                                    } else {
                                        numValueOf = null;
                                    }
                                    if (Intrinsics.areEqual(numLJIILIIL, numValueOf)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            ECTabLayout.Tab tab2 = next;
                            if (tab2 == null) {
                                return;
                            }
                            ECTabLayout eCTabLayout3 = eCShopTopTabPresenterWhite.s;
                            if (eCTabLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            } else {
                                eCTabLayout2 = eCTabLayout3;
                            }
                            eCTabLayout2.selectTabWithoutAnimation(tab2);
                        }
                    }, 0L);
                }
            });
            this.A.start();
            RoundFrameLayoutLite roundFrameLayoutLite5 = this.f7242t;
            if (roundFrameLayoutLite5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            } else {
                roundFrameLayoutLite = roundFrameLayoutLite5;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(getView().getMeasuredWidth(), 0);
            if (iCoerceAtLeast <= 0) {
                iCoerceAtLeast = C363000E4x.LIZ;
            }
            C0DU9.LJIIIIZZ(roundFrameLayoutLite, iCoerceAtLeast - C357840Dtj.LIZIZ(124));
        } else {
            this.A.cancel();
            RoundFrameLayoutLite roundFrameLayoutLite6 = this.f7242t;
            if (roundFrameLayoutLite6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite6 = null;
            }
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(getView().getMeasuredWidth(), 0);
            if (iCoerceAtLeast2 <= 0) {
                iCoerceAtLeast2 = C363000E4x.LIZ;
            }
            C0DU9.LJIIIIZZ(roundFrameLayoutLite6, iCoerceAtLeast2);
            RoundFrameLayoutLite roundFrameLayoutLite7 = this.f7242t;
            if (roundFrameLayoutLite7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite7 = null;
            }
            roundFrameLayoutLite7.setX(0.0f);
            RoundFrameLayoutLite roundFrameLayoutLite8 = this.f7242t;
            if (roundFrameLayoutLite8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite8 = null;
            }
            roundFrameLayoutLite8.setLeftTopRadius(DimensUtilKt.getDpFloat(12));
            RoundFrameLayoutLite roundFrameLayoutLite9 = this.f7242t;
            if (roundFrameLayoutLite9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite9 = null;
            }
            roundFrameLayoutLite9.setRightTopRadius(DimensUtilKt.getDpFloat(12));
            RoundFrameLayoutLite roundFrameLayoutLite10 = this.f7242t;
            if (roundFrameLayoutLite10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            } else {
                roundFrameLayoutLite = roundFrameLayoutLite10;
            }
            roundFrameLayoutLite.setBackgroundColor(-1);
        }
        M0();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C603250Nea c603250NeaUH;
        TabKitPresenter tabKitPresenterG5;
        TabKitPresenter tabKitPresenterG52;
        TabKitPresenter tabKitPresenterG53;
        i0().getLifecycle().addObserver(this);
        this.s = (ECTabLayout) getQuery().find(R.id.g_b).view();
        this.f7242t = (RoundFrameLayoutLite) getQuery().find(R.id.g_f).view();
        this.u = getQuery().find(R.id.g_e).view();
        this.v = (FrameLayout) getQuery().find(R.id._0v__res_0x7f0aaef6).view();
        this.w = (ViewGroup) getQuery().find(R.id.g_d).view();
        this.x = getQuery().find(R.id.g82).view();
        ECTabLayout eCTabLayout = this.s;
        if (eCTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            eCTabLayout = null;
        }
        eCTabLayout.setBindListenerAble(true);
        InterfaceC603750NfO interfaceC603750NfO = this.r;
        if (interfaceC603750NfO != null && (tabKitPresenterG53 = interfaceC603750NfO.g5()) != null) {
            ECTabLayout eCTabLayout2 = this.s;
            if (eCTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                eCTabLayout2 = null;
            }
            tabKitPresenterG53.d = eCTabLayout2;
        }
        InterfaceC603750NfO interfaceC603750NfO2 = this.r;
        if (interfaceC603750NfO2 != null && (tabKitPresenterG52 = interfaceC603750NfO2.g5()) != null) {
            tabKitPresenterG52.n = false;
        }
        ECTabLayout eCTabLayout3 = this.s;
        if (eCTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            eCTabLayout3 = null;
        }
        eCTabLayout3.addOnTabSelectedListener(this);
        ECTabLayout eCTabLayout4 = this.s;
        if (eCTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            eCTabLayout4 = null;
        }
        eCTabLayout4.setSelectedTabIndicator((Drawable) this.y.getValue());
        Q0();
        M0();
        getView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Nbc
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                View view2 = this.a.u;
                RoundFrameLayoutLite roundFrameLayoutLite = null;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayoutPlaceHolder");
                    view2 = null;
                }
                RoundFrameLayoutLite roundFrameLayoutLite2 = this.a.f7242t;
                if (roundFrameLayoutLite2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                    roundFrameLayoutLite2 = null;
                }
                view2.setVisibility(roundFrameLayoutLite2.getVisibility());
                View view3 = this.a.u;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayoutPlaceHolder");
                    view3 = null;
                }
                RoundFrameLayoutLite roundFrameLayoutLite3 = this.a.f7242t;
                if (roundFrameLayoutLite3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                    roundFrameLayoutLite3 = null;
                }
                C0DU9.LIZLLL(view3, roundFrameLayoutLite3.getHeight());
                View view4 = this.a.u;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayoutPlaceHolder");
                    view4 = null;
                }
                int[] iArrLIZJ = C0DU9.LIZJ(view4);
                RoundFrameLayoutLite roundFrameLayoutLite4 = this.a.f7242t;
                if (roundFrameLayoutLite4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                } else {
                    roundFrameLayoutLite = roundFrameLayoutLite4;
                }
                roundFrameLayoutLite.setY(iArrLIZJ[1]);
            }
        });
        View view = this.u;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayoutPlaceHolder");
            view = null;
        }
        int[] iArrLIZJ = C0DU9.LIZJ(view);
        ViewGroup viewGroup = this.w;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayoutOriginContainer");
            viewGroup = null;
        }
        RoundFrameLayoutLite roundFrameLayoutLite = this.f7242t;
        if (roundFrameLayoutLite == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            roundFrameLayoutLite = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, roundFrameLayoutLite);
        FrameLayout frameLayout = this.v;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabAnimationContainer");
            frameLayout = null;
        }
        RoundFrameLayoutLite roundFrameLayoutLite2 = this.f7242t;
        if (roundFrameLayoutLite2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            roundFrameLayoutLite2 = null;
        }
        frameLayout.addView(roundFrameLayoutLite2);
        RoundFrameLayoutLite roundFrameLayoutLite3 = this.f7242t;
        if (roundFrameLayoutLite3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            roundFrameLayoutLite3 = null;
        }
        roundFrameLayoutLite3.setX(iArrLIZJ[0]);
        RoundFrameLayoutLite roundFrameLayoutLite4 = this.f7242t;
        if (roundFrameLayoutLite4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            roundFrameLayoutLite4 = null;
        }
        roundFrameLayoutLite4.setY(iArrLIZJ[1]);
        d0().y1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 180), false);
        d0().I4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 181), false);
        d0().x1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 182), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 183), false);
        ECTabLayout eCTabLayout5 = this.s;
        if (eCTabLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            eCTabLayout5 = null;
        }
        eCTabLayout5.setNeedHideIndicatorWhenSingleTab(true);
        InterfaceC603750NfO interfaceC603750NfO3 = this.r;
        if (interfaceC603750NfO3 != null && (tabKitPresenterG5 = interfaceC603750NfO3.g5()) != null) {
            tabKitPresenterG5.c = false;
        }
        InterfaceC603750NfO interfaceC603750NfO4 = this.r;
        if (interfaceC603750NfO4 != null && (c603250NeaUH = interfaceC603750NfO4.uH()) != null) {
            c603250NeaUH.Yk1(this);
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(ECTabLayout.Tab tab, boolean z) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (tab.getCustomView() != null) {
            Integer numLJIILIIL = null;
            if (1 != 0) {
                ECStoreViewModel eCStoreViewModelD0 = d0();
                View customView = tab.getCustomView();
                Intrinsics.checkNotNull(customView, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.view.TopTabItemView");
                C603390Neo tab2 = ((C601510Nbm) customView).getTab();
                if (tab2 != null) {
                    numLJIILIIL = tab2.LJIILIIL();
                }
                C598120NRf c598120NRfVl1 = eCStoreViewModelD0.vl1(numLJIILIIL);
                if (c598120NRfVl1 == null) {
                    return;
                }
                this.z = c598120NRfVl1;
                M0();
            }
        }
    }
}
