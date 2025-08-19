package com.bytedance.android.shopping.store.home.presenter.kol;

import X.C0BG7;
import X.C363000E4x;
import X.C598120NRf;
import X.C601510Nbm;
import X.C603250Nea;
import X.C603390Neo;
import X.InterfaceC603750NfO;
import Y.AObjectS152S0100000_14;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.tabkit.TabKitPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.base.widget.round.RoundFrameLayoutLite;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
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

/* loaded from: classes7.dex */
public final class ECShopTopTabPresenterV2 extends ECShopBasePresenter implements ECTabLayout.OnTabSelectedListener, C0BG7, ByteXGenericLifecycleObserver {
    public final InterfaceC603750NfO r;
    public ECTabLayout s;

    /* renamed from: t, reason: collision with root package name */
    public RoundFrameLayoutLite f7236t;
    public View u;
    public final Lazy v;
    public C598120NRf w;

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
        C598120NRf c598120NRf = this.w;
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
            RoundFrameLayoutLite roundFrameLayoutLite = this.f7236t;
            if (roundFrameLayoutLite == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite = null;
            }
            roundFrameLayoutLite.setVisibility(0);
            View view2 = this.u;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerbg");
            } else {
                view = view2;
            }
            C363000E4x.LJ(view, getQContext().context().getResources().getDrawable(R.drawable.__res_0x7f081acc));
        } else {
            RoundFrameLayoutLite roundFrameLayoutLite2 = this.f7236t;
            if (roundFrameLayoutLite2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                roundFrameLayoutLite2 = null;
            }
            roundFrameLayoutLite2.setVisibility(8);
            View view3 = this.u;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerbg");
            } else {
                view = view3;
            }
            C363000E4x.LJ(view, getQContext().context().getResources().getDrawable(R.drawable.__res_0x7f081acd));
        }
        M0();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0107 A[PHI: r15
      0x0107: PHI (r15v2 com.bytedance.android.ec.model.ECUrlModel) = 
      (r15v1 com.bytedance.android.ec.model.ECUrlModel)
      (r15v4 com.bytedance.android.ec.model.ECUrlModel)
      (r15v4 com.bytedance.android.ec.model.ECUrlModel)
      (r15v4 com.bytedance.android.ec.model.ECUrlModel)
     binds: [B:77:0x0173, B:58:0x00f8, B:60:0x00ff, B:62:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M0() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.kol.ECShopTopTabPresenterV2.M0():void");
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
    public ECShopTopTabPresenterV2(InterfaceC603750NfO interfaceC603750NfO) {
        Fragment fragment;
        if (interfaceC603750NfO instanceof Fragment) {
            fragment = (Fragment) interfaceC603750NfO;
        } else {
            fragment = null;
        }
        super(fragment);
        this.r = interfaceC603750NfO;
        new ArrayList();
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 413));
        ValueAnimator.ofFloat(0.0f, DimensUtilKt.getDpFloat(32)).setDuration(1L);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C603250Nea c603250NeaUH;
        TabKitPresenter tabKitPresenterG5;
        TabKitPresenter tabKitPresenterG52;
        TabKitPresenter tabKitPresenterG53;
        i0().getLifecycle().addObserver(this);
        this.s = (ECTabLayout) getQuery().find(R.id.g_b).view();
        this.f7236t = (RoundFrameLayoutLite) getQuery().find(R.id.g_f).view();
        this.u = getQuery().find(R.id.g82).view();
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
        Q0();
        M0();
        d0().y1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 113), false);
        d0().I4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 114), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 115), false);
        ECTabLayout eCTabLayout4 = this.s;
        if (eCTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            eCTabLayout4 = null;
        }
        eCTabLayout4.setNeedHideIndicatorWhenSingleTab(true);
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
                this.w = c598120NRfVl1;
                M0();
            }
        }
    }
}
