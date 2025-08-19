package com.ss.android.ugc.aweme.pad_impl.channel.common.page;

import X.C109C;
import X.C109X;
import X.C10B6;
import X.C10BA;
import X.C10BH;
import X.C10BJ;
import X.C10CE;
import X.C10CF;
import X.C10CH;
import X.C10CJ;
import X.C19244310Ak;
import X.C19244910Aq;
import X.C19248610Cb;
import X.C20222813xn;
import X.C810570VkC;
import X.InterfaceC1017880cUB;
import X.InterfaceC1512505pI;
import Y.AObjectS157S0100000_19;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class PadChannelGridFilterPageFragment extends BasePadGridTabFragment {
    public ConstraintLayout H;

    /* renamed from: J, reason: collision with root package name */
    public RelativeLayout f11495J;
    public String I = "";
    public final AObjectS175S0100000_38 K = new AObjectS175S0100000_38(this, 118);
    public final AObjectS157S0100000_19 L = new AObjectS157S0100000_19(this, 78);
    public final Lazy M = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 489));

    public abstract int PV();

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d2047;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/common/page/PadChannelGridFilterPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PadChannelGridFilterPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final String getTabName() {
        return "二级页";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final ChannelDataViewModel FV() {
        return (ChannelDataViewModel) this.M.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void NV() {
        C10BA c10ba = this.f11494t;
        if (c10ba != null) {
            c10ba.o = new InterfaceC1512505pI() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.common.page.PadChannelGridFilterPageFragment$initLoadMoreListener$1
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    C10BA c10ba2 = this.a.f11494t;
                    if (c10ba2 != null) {
                        c10ba2.showLoadMoreLoading();
                    }
                    ChannelDataViewModel channelDataViewModelFV = this.a.FV();
                    PadChannelGridFilterPageFragment padChannelGridFilterPageFragment = this.a;
                    channelDataViewModelFV.bl1(padChannelGridFilterPageFragment.I, new ALambdaS975S0100000_38(padChannelGridFilterPageFragment, 14));
                }
            };
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C10CE.LIZ.getClass();
        C10CE.LIZJ.removeObserver(this.K);
        C10CE.LIZLLL.removeObserver(this.L);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void IV() {
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            C10B6 c10b6 = new C10B6(this.n, this.r, recyclerView, FV(), C810570VkC.LIZIZ(this));
            c10b6.G = PV();
            C10CJ fromPage = EV();
            Intrinsics.checkNotNullParameter(fromPage, "fromPage");
            c10b6.F = fromPage;
            this.E = c10b6;
            this.f11494t = c10b6;
            int iPV = PV();
            PadChannelGridFilterPageFragment$getMyLayoutManager$1 padChannelGridFilterPageFragment$getMyLayoutManager$1 = new PadChannelGridFilterPageFragment$getMyLayoutManager$1(iPV, C810570VkC.LIZIZ(this));
            padChannelGridFilterPageFragment$getMyLayoutManager$1.setSpanSizeLookup(new C19248610Cb(this, iPV));
            this.u = padChannelGridFilterPageFragment$getMyLayoutManager$1;
            recyclerView.setLayoutManager(padChannelGridFilterPageFragment$getMyLayoutManager$1);
            recyclerView.setAdapter(this.f11494t);
            recyclerView.setHasFixedSize(true);
            recyclerView.setItemViewCacheSize(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void initView() {
        RelativeLayout relativeLayout;
        final DuxNormalTitleBar duxNormalTitleBar;
        super.initView();
        View view = getView();
        ConstraintLayout constraintLayout = null;
        if (view != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.suu);
        } else {
            relativeLayout = null;
        }
        this.f11495J = relativeLayout;
        View view2 = getView();
        if (view2 != null && (duxNormalTitleBar = (DuxNormalTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.suv)) != null) {
            duxNormalTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.10DG
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view3) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view3) {
                    String str;
                    if (C10CH.LIZ(this.a.EV().LIZ)) {
                        str = "homepage_pad_kids_tab";
                    } else {
                        str = "homepage_pad_cinema_tab";
                    }
                    String str2 = this.a.n.LIZ;
                    Context context = duxNormalTitleBar.getContext();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("//search?enter_from=");
                    sb.append(str);
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, StringBuilderCache.release(sb));
                    Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                    C0IIG.LIZIZ(str2, "search_btn", "//search", smartRouteBuildRoute, null);
                }
            });
            duxNormalTitleBar.setCenterText(this.r);
            duxNormalTitleBar.LIZLLL(true);
        }
        View view3 = getView();
        if (view3 != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.svs);
        }
        this.H = constraintLayout;
        C10CE.LIZ.getClass();
        C10CE.LIZJ.observe(this, this.K);
        C10CE.LIZLLL.observe(this, this.L);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void OV(BreakPointClass currentWindowClass) {
        Intrinsics.checkNotNullParameter(currentWindowClass, "currentWindowClass");
        int iPV = PV();
        PadChannelGridFilterPageFragment$getMyLayoutManager$1 padChannelGridFilterPageFragment$getMyLayoutManager$1 = new PadChannelGridFilterPageFragment$getMyLayoutManager$1(iPV, C810570VkC.LIZIZ(this));
        padChannelGridFilterPageFragment$getMyLayoutManager$1.setSpanSizeLookup(new C19248610Cb(this, iPV));
        this.u = padChannelGridFilterPageFragment$getMyLayoutManager$1;
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(padChannelGridFilterPageFragment$getMyLayoutManager$1);
        }
        C10BA c10ba = this.f11494t;
        if (c10ba != null) {
            c10ba.G = PV();
            c10ba.LLLLZIL();
        }
    }

    @Override // X.C1B2O
    public final void vV(long j) {
        List<C10CJ> list = C10CH.LIZ;
        C10CJ c10cj = this.n;
        if (((C10CH.LIZJ(EV()) || Intrinsics.areEqual(c10cj, C10CJ.LJIILJJIL)) && C10CH.LIZLLL(c10cj)) || C10CH.LIZIZ(this.n, EV())) {
            C10CF.LJIIIIZZ(this.n, EV(), this.r, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void CV(boolean z) {
        View view = getView();
        if (view != null) {
            C109C c109cLIZ = C19244310Ak.LIZ(0, z);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c109cLIZ.LIZJ);
            RelativeLayout relativeLayout = this.f11495J;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.st__res_0x7f0a7c23);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c109cLIZ.LIZ);
            DuxNormalTitleBar duxNormalTitleBar = (DuxNormalTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.suv);
            if (duxNormalTitleBar != null) {
                duxNormalTitleBar.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                duxNormalTitleBar.getTitleView().setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                DrawableCompat.setTint(duxNormalTitleBar.getStartBtn().getDrawable(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                DrawableCompat.setTint(duxNormalTitleBar.getEndBtn().getDrawable(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                duxNormalTitleBar.setDividerLineBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxNormalTitleBar.getContext(), c109cLIZ.LJFF));
            }
            C10BA c10ba = this.E;
            if (c10ba != null) {
                c10ba.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
                c10ba.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void JV(C10BH c10bh) {
        C10BJ c10bj;
        InterfaceC1017880cUB interfaceC1017880cUB = this.v;
        int size = 0;
        if (interfaceC1017880cUB != null) {
            interfaceC1017880cUB.setRefreshing(false);
        }
        EventBusWrapper.post(new C20222813xn());
        if (c10bh != null && (c10bj = c10bh.LIZ) != null && c10bj.LIZLLL() == 0 && c10bh.LIZ.LIZ() != null) {
            DmtStatusView dmtStatusView = this.p;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
            DmtStatusView dmtStatusView2 = this.p;
            if (dmtStatusView2 != null) {
                dmtStatusView2.reset();
            }
            if (c10bh.LIZ.LIZ().getHasMore()) {
                C10BA c10ba = this.f11494t;
                if (c10ba != null) {
                    c10ba.resetLoadMoreState();
                }
            } else {
                C10BA c10ba2 = this.f11494t;
                if (c10ba2 != null) {
                    c10ba2.LLLLL();
                }
            }
            if (c10bh.LIZJ == -1) {
                RecyclerView recyclerView = this.w;
                if (recyclerView != null) {
                    recyclerView.smoothScrollToPosition(0);
                }
                HV();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initData response=");
            sb.append(c10bh.LIZ.LIZLLL());
            sb.append(", Thread=");
            sb.append(ThreadMethodProxy.currentThread().getId());
            C109X.LIZ("PadChannelSecondPageFragment", StringBuilderCache.release(sb));
            C10BA c10ba3 = this.f11494t;
            if (c10ba3 != null) {
                ArrayList<C19244910Aq> sectionList = c10bh.LIZ.LIZ().getSectionList();
                if (sectionList != null) {
                    size = sectionList.size();
                }
                c10ba3.LLLLZLL(size);
            }
            C10BA c10ba4 = this.f11494t;
            if (c10ba4 != null) {
                c10ba4.LLLLZLLIL(c10bh);
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView3 = this.p;
        if (dmtStatusView3 == null) {
            return;
        }
        dmtStatusView3.showError();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.setPadding(view.getPaddingLeft(), StatusBarUtil.getStatusBarHeight(), view.getPaddingRight(), view.getPaddingBottom());
    }
}
