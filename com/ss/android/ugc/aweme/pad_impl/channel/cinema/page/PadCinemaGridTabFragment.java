package com.ss.android.ugc.aweme.pad_impl.channel.cinema.page;

import X.C109X;
import X.C10BA;
import X.C10CA;
import X.C10CJ;
import X.C14HE;
import X.C1690660tzJ;
import X.C192414109h;
import X.C19245610Ax;
import X.C510480JtL;
import X.C810570VkC;
import X.C920003bv;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS12S0200000_38;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.FriendPlayMovieBall;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.experiment.PadMoviePlayTogetherExperiment;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager;
import com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes33.dex */
public final class PadCinemaGridTabFragment extends BasePadGridTabFragment {
    public boolean H;
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 464));

    /* renamed from: J, reason: collision with root package name */
    public FriendPlayMovieBall f11486J;

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d204a;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/cinema/page/PadCinemaGridTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadCinemaGridTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final String getTabName() {
        return "homepage_pad_cinema";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void GV() {
        CinemaMainDataViewModel.hl1(FV());
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void BV() {
        super.BV();
        View view = this.q;
        if (view != null) {
            view.setAlpha(0.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    /* renamed from: RV, reason: merged with bridge method [inline-methods] */
    public final CinemaMainDataViewModel FV() {
        return (CinemaMainDataViewModel) this.I.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void KV() {
        super.KV();
        FlowKt.launchIn(FlowKt.onEach(FV().w, new PadCinemaGridTabFragment$initDataChangeListener$1(this, null)), ViewModelKt.getViewModelScope(FV()));
    }

    public final void PV() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkReLoadData isStop=");
        sb.append(this.H);
        C109X.LIZLLL("zhangzhi", StringBuilderCache.release(sb));
        this.H = false;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void initView() {
        FriendPlayMovieBall friendPlayMovieBall;
        super.initView();
        View view = getView();
        if (view != null) {
            friendPlayMovieBall = (FriendPlayMovieBall) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jky);
        } else {
            friendPlayMovieBall = null;
        }
        this.f11486J = friendPlayMovieBall;
    }

    public final void SV() {
        final int iMax = Math.max(C192414109h.LIZ(), 1);
        GridLayoutManager gridLayoutManager = this.u;
        if (gridLayoutManager == null) {
            final String str = this.n.LIZ;
            final Context contextLIZIZ = C810570VkC.LIZIZ(this);
            PadBaseGridLayoutManager padBaseGridLayoutManager = new PadBaseGridLayoutManager(iMax, str, contextLIZIZ) { // from class: com.ss.android.ugc.aweme.pad_impl.channel.cinema.page.PadCinemaGridTabFragment$setMyLayoutManager$1
                @Override // com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    super.onLayoutCompleted(state);
                    C109X.LIZLLL("PadCinemaGridTabFragment", "onLayoutCompleted");
                }
            };
            padBaseGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.10CS
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    C10BA c10ba = this.LIZ.f11494t;
                    if (c10ba != null && c10ba.getItemViewType(i) >= 100000) {
                        return 1;
                    }
                    return iMax;
                }
            });
            this.u = padBaseGridLayoutManager;
            return;
        }
        gridLayoutManager.setSpanCount(iMax);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.10CS
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                C10BA c10ba = this.LIZ.f11494t;
                if (c10ba != null && c10ba.getItemViewType(i) >= 100000) {
                    return 1;
                }
                return iMax;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void IV() {
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            C10CA c10ca = new C10CA(this.n, this.r, recyclerView, FV(), C810570VkC.LIZIZ(this), this);
            c10ca.LLLLZLLLI(this);
            c10ca.G = Math.max(C192414109h.LIZ(), 1);
            C10CJ fromPage = EV();
            Intrinsics.checkNotNullParameter(fromPage, "fromPage");
            c10ca.F = fromPage;
            this.E = c10ca;
            this.f11494t = c10ca;
            SV();
            RecyclerView recyclerView2 = this.w;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(this.u);
            }
            recyclerView.setAdapter(this.f11494t);
            recyclerView.setHasFixedSize(true);
            recyclerView.addOnScrollListener(new ASListenerS12S0200000_38(this, recyclerView, 1));
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume isStop=");
        sb.append(this.H);
        C109X.LIZLLL("zhangzhi", StringBuilderCache.release(sb));
        PadLandingReportHelper.PadLandingApi padLandingApi = PadLandingReportHelper.LIZ;
        PadLandingReportHelper.LIZ("homepage_pad_cinema", false);
        if (((Boolean) PadMoviePlayTogetherExperiment.LIZIZ.getValue()).booleanValue() && this.f11486J != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_co_play_button_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.FriendPlayMovieBall", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.FriendPlayMovieBall", "showBallEvent", "()V", "0");
        }
        PV();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void MV() {
        super.MV();
        FV().v.observe(getViewLifecycleOwner(), new C510480JtL(new ALambdaS919S0100000_35(this, 148)));
        if (((Boolean) PadMoviePlayTogetherExperiment.LIZIZ.getValue()).booleanValue()) {
            FriendPlayMovieBall friendPlayMovieBall = this.f11486J;
            if (friendPlayMovieBall != null) {
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = getActivity();
                c14he.getClass();
                int iLJ = C14HE.LJ(activity);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) friendPlayMovieBall.D1(R.id.sw4).getLayoutParams();
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = (int) (iLJ + UIUtils.dip2Px(friendPlayMovieBall.getContext(), 12.0f));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setListener parentFragment=");
                sb.append(this);
                ALog.i("FriendPlayMovieBall", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(friendPlayMovieBall.D1(R.id.sw4), new ACListenerS40S0100000_2(this, 3304));
            }
            FriendPlayMovieBall friendPlayMovieBall2 = this.f11486J;
            if (friendPlayMovieBall2 != null) {
                friendPlayMovieBall2.setVisibility(0);
                return;
            }
            return;
        }
        FriendPlayMovieBall friendPlayMovieBall3 = this.f11486J;
        if (friendPlayMovieBall3 == null) {
            return;
        }
        friendPlayMovieBall3.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, X.C1B2O
    public final boolean nf(boolean z) {
        FV().gl1();
        super.nf(z);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void OV(BreakPointClass currentWindowClass) {
        Intrinsics.checkNotNullParameter(currentWindowClass, "currentWindowClass");
        SV();
        C10BA c10ba = this.f11494t;
        if (c10ba != null) {
            c10ba.G = Math.max(C192414109h.LIZ(), 1);
            c10ba.LLLLZIL();
            c10ba.notifyDataSetChanged();
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        C10CA c10ca;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        this.H = true;
        C10BA c10ba = this.f11494t;
        if ((c10ba instanceof C10CA) && (c10ca = (C10CA) c10ba) != null) {
            c10ca.U.LIZLLL = true;
            OScrollStateHelper oScrollStateHelper = c10ca.T;
            if (oScrollStateHelper != null) {
                oScrollStateHelper.LJ(CardContextState.TriggerReason.LIFECYCLE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        C10CA c10ca;
        boolean zPush = SceneContextTracker.push(this, "handleResumeP", "fragment");
        super.handleResumeP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
        C10BA c10ba = this.f11494t;
        if ((c10ba instanceof C10CA) && (c10ca = (C10CA) c10ba) != null) {
            c10ca.U.LIZLLL = false;
            OScrollStateHelper oScrollStateHelper = c10ca.T;
            if (oScrollStateHelper != null) {
                oScrollStateHelper.LJ(CardContextState.TriggerReason.LIFECYCLE);
            }
        }
        PV();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Resources resources;
        Resources resources2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GV();
        int i = C19245610Ax.LIZ;
        Context context = getContext();
        if (context != null && (resources2 = context.getResources()) != null) {
            resources2.getConfiguration();
        }
        Context context2 = getContext();
        if (context2 != null && (resources = context2.getResources()) != null) {
            resources.getConfiguration();
        }
    }
}
