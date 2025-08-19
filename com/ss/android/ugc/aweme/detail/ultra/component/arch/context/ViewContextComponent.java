package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import X.C0LO2;
import X.C0LO4;
import X.C0LOB;
import X.C0LOV;
import X.C0LP3;
import X.C112J;
import X.C112K;
import X.C546160LNj;
import X.C546490LOq;
import X.C549580LaD;
import X.C550700Lc1;
import X.C566090M2a;
import X.InterfaceC550730Lc4;
import X.InterfaceC551280Lcx;
import X.InterfaceC928370a9o;
import Y.ACListenerS45S0100000_8;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ab.DetailFeedStatusViewOpt;
import com.ss.android.ugc.aweme.detail.popview.DetailFeedPopViewTrigger;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.ViewContextComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.detail.ultra.context.TriggerMethod;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class ViewContextComponent extends C0LOB implements InterfaceC551280Lcx {
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 213));
    public final Lazy c = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 208));
    public final Lazy d = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 211));
    public final Lazy e = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 210));
    public final Lazy f = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 212));
    public final Lazy g = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 209));

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    public final C0LO2 LJIJJLI() {
        return (C0LO2) this.c.getValue();
    }

    public final VerticalViewPager LJIL() {
        return LJIILL().R90().getViewPager();
    }

    public final LoadMoreFrameLayout LJJ() {
        return (LoadMoreFrameLayout) this.e.getValue();
    }

    public final FeedSwipeRefreshLayout LJJI() {
        return (FeedSwipeRefreshLayout) this.d.getValue();
    }

    public final DmtStatusView LJJII() {
        return (DmtStatusView) this.f.getValue();
    }

    public final C0LP3 LJJIII() {
        return (C0LP3) this.b.getValue();
    }

    public final C0LO4 LJJIFFI() {
        return (C0LO4) LJIILL().XR0(Reflection.getOrCreateKotlinClass(C546160LNj.class));
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(LJIILL().getActivity(), C549580LaD.LIZ(LJIILL()));
        if (pinchViewModel != null) {
            if (!pinchViewModel.XA0() && !pinchViewModel.Eg1()) {
                if (pinchViewModel.s30()) {
                    pinchViewModel.Hx();
                    return true;
                }
                return false;
            }
            pinchViewModel.nE(Boolean.TRUE);
            return true;
        }
        return false;
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() throws Throwable {
        View dmtLoadingLayout;
        View viewLJJIIJ;
        View viewLJJIIJ2;
        ViewGroup viewGroup;
        C566090M2a c566090M2a;
        C550700Lc1 c550700Lc1 = LJIILL().getConfig().LIZ.LJFF;
        TextView textView = null;
        if (((Boolean) DetailFeedStatusViewOpt.LIZ.getValue()).booleanValue()) {
            InterfaceC550730Lc4 interfaceC550730Lc4 = c550700Lc1.LIZ;
            if (interfaceC550730Lc4 == null) {
                interfaceC550730Lc4 = new InterfaceC550730Lc4() { // from class: X.0Lc0
                    @Override // X.InterfaceC550730Lc4
                    public final View LIZ(View view) {
                        ViewContextComponent viewContextComponent = this.LIZ;
                        viewContextComponent.getClass();
                        return new DoubleColorBallAnimationView(viewContextComponent.LJIILL().getActivity(), null);
                    }
                };
            }
            InterfaceC550730Lc4 interfaceC550730Lc42 = c550700Lc1.LIZIZ;
            if (interfaceC550730Lc42 == null) {
                interfaceC550730Lc42 = new InterfaceC550730Lc4() { // from class: X.0Lc2
                    @Override // X.InterfaceC550730Lc4
                    public final View LIZ(View view) {
                        return this.LIZ.LJJIIJ(true);
                    }
                };
            }
            InterfaceC550730Lc4 interfaceC550730Lc43 = c550700Lc1.LIZJ;
            if (interfaceC550730Lc43 == null) {
                interfaceC550730Lc43 = new InterfaceC550730Lc4() { // from class: X.0Lc3
                    @Override // X.InterfaceC550730Lc4
                    public final View LIZ(View view) {
                        return this.LIZ.LJJIIJ(false);
                    }
                };
            }
            DmtStatusView dmtStatusViewLJJII = LJJII();
            if ((dmtStatusViewLJJII instanceof C566090M2a) && (c566090M2a = (C566090M2a) dmtStatusViewLJJII) != null) {
                c566090M2a.LIZIZ(interfaceC550730Lc4, interfaceC550730Lc42, interfaceC550730Lc43);
                c566090M2a.setUseScreenHeight(c566090M2a.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
                c566090M2a.updateColorMode(1);
                c566090M2a.setForceDarkTheme(Boolean.TRUE);
                float f = 36;
                c566090M2a.setLoadingViewLayoutParams(new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 17));
            }
        } else {
            InterfaceC550730Lc4 interfaceC550730Lc44 = c550700Lc1.LIZ;
            if (interfaceC550730Lc44 == null || (dmtLoadingLayout = interfaceC550730Lc44.LIZ(LJJII())) == null) {
                dmtLoadingLayout = new DmtLoadingLayout(LJIILL().getActivity());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
            }
            InterfaceC550730Lc4 interfaceC550730Lc45 = c550700Lc1.LIZJ;
            if (interfaceC550730Lc45 == null || (viewLJJIIJ = interfaceC550730Lc45.LIZ(LJJII())) == null) {
                viewLJJIIJ = LJJIIJ(false);
            }
            InterfaceC550730Lc4 interfaceC550730Lc46 = c550700Lc1.LIZIZ;
            if (interfaceC550730Lc46 == null || (viewLJJIIJ2 = interfaceC550730Lc46.LIZ(LJJII())) == null) {
                viewLJJIIJ2 = LJJIIJ(true);
            }
            LJJII().setVisibility(8);
            LJJII().setForceDarkTheme(Boolean.TRUE);
            DmtStatusView dmtStatusViewLJJII2 = LJJII();
            DmtStatusView.Builder builder = new DmtStatusView.Builder(LJIILL().getActivity());
            builder.LJIIIZ(dmtLoadingLayout);
            builder.setEmptyView(viewLJJIIJ2);
            builder.setErrorView(viewLJJIIJ);
            dmtStatusViewLJJII2.setBuilder(builder);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJJI = LJIILL().kV().LJJI();
        if (feedSwipeRefreshLayoutLJJI != null) {
            feedSwipeRefreshLayoutLJJI.setEnabled(LJIILL().getConfig().LIZJ.LJIJJLI());
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJJI2 = LJIILL().kV().LJJI();
        if (feedSwipeRefreshLayoutLJJI2 != null) {
            feedSwipeRefreshLayoutLJJI2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0LOf
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    if (!NetworkUtils.isNetworkAvailable(this.a.LJIILL().getActivity())) {
                        DmtToast.makeNegativeToast(this.a.LJIILL().getActivity(), R.string.network_unavailable).show();
                        FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJJI3 = this.a.LJIILL().kV().LJJI();
                        if (feedSwipeRefreshLayoutLJJI3 != null) {
                            feedSwipeRefreshLayoutLJJI3.setRefreshing(false);
                            return;
                        }
                        return;
                    }
                    this.a.LJIILL().Fu0().LJIILIIL(RequestType.LOAD_LATEST, MapsKt__MapsKt.emptyMap());
                }
            });
        }
        Fragment fragment = LJIILL().getFragment();
        if (fragment != null) {
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, LJIILL().getActivity(), fragment), DetailFeedPopViewTrigger.LIZ);
        }
        LoadMoreFrameLayout loadMoreFrameLayoutLJJ = LJJ();
        if (loadMoreFrameLayoutLJJ != null) {
            DmtStatusView dmtStatusViewLJJII3 = LJJII();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            DmtStatusView dmtStatusView = loadMoreFrameLayoutLJJ.b;
            if (dmtStatusView != null && loadMoreFrameLayoutLJJ.indexOfChild(dmtStatusView) != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(loadMoreFrameLayoutLJJ, loadMoreFrameLayoutLJJ.b);
            }
            loadMoreFrameLayoutLJJ.b = dmtStatusViewLJJII3;
            loadMoreFrameLayoutLJJ.addView(dmtStatusViewLJJII3, layoutParams);
        }
        LoadMoreFrameLayout loadMoreFrameLayoutLJJ2 = LJJ();
        if (loadMoreFrameLayoutLJJ2 != null) {
            VerticalViewPager verticalViewPagerLJIL = LJIL();
            FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJJI3 = LJJI();
            loadMoreFrameLayoutLJJ2.c = verticalViewPagerLJIL;
            loadMoreFrameLayoutLJJ2.d = feedSwipeRefreshLayoutLJJI3;
        }
        LoadMoreFrameLayout loadMoreFrameLayoutLJJ3 = LJJ();
        if (loadMoreFrameLayoutLJJ3 != null) {
            loadMoreFrameLayoutLJJ3.setLoadMoreListener(new InterfaceC928370a9o() { // from class: X.0LOn
                @Override // X.InterfaceC928370a9o
                public final /* synthetic */ void Cc() {
                }

                @Override // X.InterfaceC928370a9o
                public final void onLoadMore() {
                    if (!this.a.LJIILL().getConfig().LIZJ.LJIL()) {
                        LoadMoreFrameLayout loadMoreFrameLayoutLJJ4 = this.a.LJJ();
                        if (loadMoreFrameLayoutLJJ4 != null) {
                            loadMoreFrameLayoutLJJ4.LJIIJJI();
                            return;
                        }
                        return;
                    }
                    this.a.LJIILL().Fu0().LJIILIIL(RequestType.LOAD_MORE, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trigger_method", TriggerMethod.MANUAL)));
                }
            });
        }
        String str = LJIILL().getConfig().LIZ.LJFF.LJ;
        View viewInflate = LayoutInflater.from(LJIILL().getActivity()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
        if (viewInflate instanceof TextView) {
            textView = (TextView) viewInflate;
        }
        if (!TextUtils.isEmpty(str) && textView != null) {
            textView.setGravity(17);
            textView.setText(str);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIILL().getActivity(), R.color.__res_0x7f060097));
            LoadMoreFrameLayout loadMoreFrameLayoutLJJ4 = LJIILL().kV().LJJ();
            if (loadMoreFrameLayoutLJJ4 != null) {
                loadMoreFrameLayoutLJJ4.setLoadMoreEmptyView(textView);
            }
        }
        List<C0LOB> components = LJIILL().getComponents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : components) {
            if (obj instanceof C0LOV) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0LOV c0lov = (C0LOV) it.next();
            if (c0lov.b == null && (viewGroup = (ViewGroup) this.g.getValue()) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), c0lov.LJIJJ(), viewGroup, false);
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                c0lov.LJIJJLI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        }
        CleanModeServiceImpl.LJJIIJ().observeNonHolderClean(LJIILL().getFragment(), C549580LaD.LIZ(LJIILL()), new AObjectS151S0100000_13(this, 25));
        LJIILL().y80(Reflection.getOrCreateKotlinClass(C546490LOq.class), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 119));
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public final void LJIJJ(boolean z) {
        ((ViewPagerFragmentComponent) LJIILL().XR0(Reflection.getOrCreateKotlinClass(ViewPagerFragmentComponent.class))).LJIJJLI(z);
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(LJIILL().getActivity().getWindow(), Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(LJIILL().getActivity().getWindow(), ViewCompat.MEASURED_STATE_MASK);
    }

    public final DuxVacantView LJJIIJ(boolean z) {
        String string;
        String string2;
        int i;
        if (z) {
            string = LJIILL().getActivity().getString(R.string.__res_0x7f1150e1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = "";
            i = R.drawable.__res_0x7f083473;
        } else {
            string = LJIILL().getActivity().getString(R.string.__res_0x7f11b48d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = LJIILL().getActivity().getString(R.string.__res_0x7f110f24);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = R.drawable.__res_0x7f083489;
        }
        String string3 = LJIILL().getActivity().getString(R.string.__res_0x7f110f40);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        DuxVacantView duxVacantView = new DuxVacantView(LJIILL().getActivity(), null, null, 14);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText(string);
        titleView.setPadding(0, 0, 0, 0);
        titleView.setTextSize(1, 17.0f);
        ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleView, marginLayoutParams);
            titleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f060095));
            TextView descView = duxVacantView.getDescView();
            descView.setText(string2);
            descView.setPadding(0, 0, 0, 0);
            descView.setTextSize(1, 14.0f);
            ViewGroup.LayoutParams layoutParams2 = descView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams2);
                descView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f060097));
                DuxButton btnView = duxVacantView.getBtnView();
                btnView.setText(string3);
                ViewGroup.LayoutParams layoutParams3 = btnView.getLayoutParams();
                if (layoutParams3 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 165, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams3);
                    btnView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f060095));
                    btnView.setForegroundDrawable(ContextCompat.getDrawable(duxVacantView.getContext(), R.drawable.__res_0x7f0873ab));
                    ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                    duxVacantView.disableAutoFitImageSize();
                    duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                    Context context = duxVacantView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    duxVacantView.setStatusImage(ThemeHelperKt.getNightDrawable(context, i));
                    duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
                    duxVacantView.setOnGuideBtnClickListener(new ACListenerS45S0100000_8(this, 2));
                    return duxVacantView;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
