package com.ss.android.ugc.aweme.watchlater.fragment;

import X.AbstractC564900Lyv;
import X.C034B;
import X.C1305300jxl;
import X.C1318204z3;
import X.C1499105n8;
import X.C1503905nu;
import X.C1987907jm;
import X.C1B8C;
import X.C2203921B7j;
import X.C564730Lye;
import X.C564870Lys;
import X.C565000Lz5;
import X.C565010Lz6;
import X.InterfaceC2287851Ea4;
import X.RunnableC564970Lz2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterFinishedActivity;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.extension.WatchLaterComponentExtension;
import com.ss.android.ugc.aweme.watchlater.extension.WatchLaterMobExtension;
import com.ss.android.ugc.aweme.watchlater.extension.WatchLaterUIExtension;
import com.ss.android.ugc.aweme.watchlater.model.WatchLaterDetailFeedParams;
import com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoAddAllCard;
import com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard;
import com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoRecHeaderCard;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public abstract class BasePanelFragment extends Fragment implements SceneInterface {
    public final IDetailFeedContext<FeedParam> c;
    public C2Feed d;
    public RunnableC564970Lz2 e;
    public C1503905nu f;
    public final C564730Lye g;
    public String h;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13700m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final AObjectS142S0100000_2 r;

    public abstract void AV();

    public View EV(Context context) {
        return null;
    }

    public void HV() {
    }

    public void IV(boolean z) {
    }

    public void JV() {
    }

    public void KV() {
    }

    public void MV() {
    }

    public abstract Observer<C034B> getObserver();

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/watchlater/fragment/BasePanelFragment";
    }

    public String getSceneSimpleName() {
        return "BasePanelFragment";
    }

    public abstract void jC();

    public void vV() {
    }

    public void wV() {
    }

    public void xV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void zV();

    public BasePanelFragment() {
        this(null);
    }

    public final WatchLaterRecommendVM FV() {
        return (WatchLaterRecommendVM) this.p.getValue();
    }

    public final C1499105n8 GV() {
        return (C1499105n8) this.f13700m.getValue();
    }

    public final C564870Lys getShareVM() {
        return (C564870Lys) this.n.getValue();
    }

    public final WatchLaterDataFlow getWatchLaterDataFlow() {
        return (WatchLaterDataFlow) this.o.getValue();
    }

    public void NV() {
        boolean z;
        SmartRefreshLayout smartRefreshLayout;
        WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
        if (watchLaterDataFlow != null) {
            AbstractC564900Lyv<T, K> abstractC564900Lyv = watchLaterDataFlow.p.LIZ;
            boolean z2 = false;
            if (abstractC564900Lyv.n) {
                z = true;
            } else {
                z = false;
            }
            this.l = z;
            if (abstractC564900Lyv.o) {
                z2 = true;
            }
            this.k = z2;
            C2Feed c2Feed = this.d;
            if (c2Feed != null && (smartRefreshLayout = c2Feed.f) != null) {
                smartRefreshLayout.setEnableRefresh(z2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        NextLiveData<Aweme> nextLiveData;
        MutableLiveData mutableLiveData;
        super.onDestroy();
        WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
        if (watchLaterDataFlow != null && (mutableLiveData = watchLaterDataFlow.b) != null) {
            mutableLiveData.removeObserver(getObserver());
        }
        C564870Lys shareVM = getShareVM();
        if (shareVM != null && (nextLiveData = shareVM.c) != null) {
            nextLiveData.removeObserver(this.r);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        C2Feed c2Feed;
        RecyclerView recyclerView;
        MutableLiveData<Boolean> mutableLiveData;
        super.onResume();
        C1499105n8 c1499105n8GV = GV();
        if (c1499105n8GV != null && (mutableLiveData = c1499105n8GV.i) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        RunnableC564970Lz2 runnableC564970Lz2 = this.e;
        if (runnableC564970Lz2 != null && (c2Feed = this.d) != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_post(recyclerView, runnableC564970Lz2);
        }
    }

    public void BV() {
        List<Aweme> listBl1;
        NextLiveData<Integer> nextLiveData;
        int iValueOf;
        WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
        if (watchLaterDataFlow != null && (listBl1 = watchLaterDataFlow.bl1()) != null) {
            C564870Lys shareVM = getShareVM();
            if (shareVM != null && (nextLiveData = shareVM.b) != null) {
                WatchLaterDataFlow watchLaterDataFlow2 = getWatchLaterDataFlow();
                if (watchLaterDataFlow2 != null) {
                    iValueOf = Integer.valueOf(watchLaterDataFlow2.y);
                } else {
                    iValueOf = 0;
                }
                nextLiveData.setValue(iValueOf);
            }
            List<C565010Lz6> listLIZ = C565000Lz5.LIZ(listBl1);
            uV(listLIZ);
            C2Feed c2Feed = this.d;
            if (c2Feed != null) {
                C2Feed.feed$default(c2Feed, listLIZ, this.l, false, false, 0, 28, null);
            }
            IV(false);
        }
    }

    public View CV(Context context) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1287, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        String str;
        String str2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Object obj2 = null;
        if (arguments != null) {
            obj = arguments.get("enter_from");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        this.h = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            obj2 = arguments2.get("previous_page");
        }
        if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
            str3 = str2;
        }
        this.j = str3;
    }

    public BasePanelFragment(IDetailFeedContext<FeedParam> iDetailFeedContext) {
        this.c = iDetailFeedContext;
        this.g = new C564730Lye();
        this.h = "";
        this.j = "";
        this.k = true;
        this.l = true;
        this.f13700m = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 721));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 719));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 483));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(412));
        this.r = new AObjectS142S0100000_2(this, 104);
    }

    public final void uV(List<C565010Lz6> newDataList) {
        SmartRefreshLayout smartRefreshLayout;
        InterfaceC2287851Ea4 refreshFooter;
        View view;
        DmtStatusView dmtStatusViewLJIIJJI;
        WatchLaterDataFlow watchLaterDataFlow;
        Set<String> setKl1;
        SmartRefreshLayout smartRefreshLayout2;
        InterfaceC2287851Ea4 refreshFooter2;
        View view2;
        DmtStatusView dmtStatusViewLJIIJJI2;
        Intrinsics.checkNotNullParameter(newDataList, "newDataList");
        if (!this.l && (watchLaterDataFlow = getWatchLaterDataFlow()) != null && (setKl1 = watchLaterDataFlow.kl1()) != null && !setKl1.isEmpty()) {
            if (newDataList.isEmpty()) {
                C2Feed c2Feed = this.d;
                if (c2Feed != null) {
                    c2Feed.LJJIII(C2FeedState.ERROR);
                }
                C2Feed c2Feed2 = this.d;
                if (c2Feed2 != null && (dmtStatusViewLJIIJJI2 = c2Feed2.LJIIJJI()) != null) {
                    dmtStatusViewLJIIJJI2.showError2();
                }
                C2Feed c2Feed3 = this.d;
                if (c2Feed3 != null && (smartRefreshLayout2 = c2Feed3.f) != null && (refreshFooter2 = smartRefreshLayout2.getRefreshFooter()) != null && (view2 = refreshFooter2.getView()) != null) {
                    ViewExtensionsKt.makeGone(view2);
                }
                wV();
                return;
            }
            MV();
            return;
        }
        if (!this.l && newDataList.isEmpty()) {
            C2Feed c2Feed4 = this.d;
            if (c2Feed4 != null) {
                c2Feed4.LJJIII(C2FeedState.EMPTY);
            }
            C2Feed c2Feed5 = this.d;
            if (c2Feed5 != null && (dmtStatusViewLJIIJJI = c2Feed5.LJIIJJI()) != null) {
                dmtStatusViewLJIIJJI.showEmpty();
            }
            C2Feed c2Feed6 = this.d;
            if (c2Feed6 != null && (smartRefreshLayout = c2Feed6.f) != null && (refreshFooter = smartRefreshLayout.getRefreshFooter()) != null && (view = refreshFooter.getView()) != null) {
                ViewExtensionsKt.makeGone(view);
            }
            vV();
            return;
        }
        C1503905nu c1503905nu = this.f;
        if (c1503905nu == null) {
            return;
        }
        c1503905nu.setInvalid(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28, types: [T, X.0LzQ, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, X.0LzP, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard] */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        DmtStatusView dmtStatusViewLJIIJJI;
        DmtStatusView.Builder builderNewBuilder;
        DmtStatusView dmtStatusViewLJIIJJI2;
        List<Aweme> listBl1;
        NextLiveData<Aweme> nextLiveData;
        NextLiveData<Aweme> nextLiveData2;
        AbstractC564900Lyv<T, K>.b bVar;
        NextLiveData<Boolean> nextLiveData3;
        AbstractC564900Lyv<T, K>.b bVar2;
        NextLiveData<Boolean> nextLiveData4;
        AbstractC564900Lyv<T, K>.b bVar3;
        NextLiveData<Boolean> nextLiveData5;
        AbstractC564900Lyv<T, K>.b bVar4;
        NextLiveData<Boolean> nextLiveData6;
        AbstractC564900Lyv<T, K>.b bVar5;
        NextLiveData<Boolean> nextLiveData7;
        AbstractC564900Lyv<T, K>.b bVar6;
        NextLiveData<Boolean> nextLiveData8;
        AbstractC564900Lyv<T, K>.b bVar7;
        NextLiveData<Boolean> nextLiveData9;
        NextLiveData<K> nextLiveData10;
        MutableLiveData mutableLiveData;
        RecyclerView recyclerView;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        SmartRefreshLayout smartRefreshLayout;
        SmartRefreshLayout smartRefreshLayout2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c5i);
        Intrinsics.checkNotNull(viewGroup);
        Context context = getContext();
        if (context != null) {
            C2Feed c2FeedWithConfig = C2Feed.Companion.withConfig(viewGroup, new ALambdaS518S0200000_46(this, context, BalanceExecutionNormalLow.ID));
            this.d = c2FeedWithConfig;
            if (c2FeedWithConfig != null) {
                C1503905nu c1503905nu = new C1503905nu(context);
                this.f = c1503905nu;
                c2FeedWithConfig.LJJII(c1503905nu);
            }
            C2Feed c2Feed = this.d;
            if (c2Feed != null && (smartRefreshLayout2 = c2Feed.f) != null) {
                smartRefreshLayout2.G = true;
            }
            if (c2Feed != null && (smartRefreshLayout = c2Feed.f) != null) {
                smartRefreshLayout.setNestedScrollingEnabled(false);
            }
            Drawable lightDrawable = null;
            if (Intrinsics.areEqual(this.h, "watch_later_play") || !C1987907jm.LIZ) {
                Context context2 = getContext();
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context2);
                boolean zIsNightMode = TiktokSkinHelper.isNightMode();
                if (context2 != null) {
                    if (zIsNightMode) {
                        lightDrawable = ThemeHelperKt.getNightDrawable(context2, R.drawable.__res_0x7f083473);
                    } else {
                        lightDrawable = ThemeHelperKt.getLightDrawable(context2, R.drawable.__res_0x7f083473);
                    }
                }
                builder.placeHolderDrawable(lightDrawable);
                builder.LJFF(getString(R.string.__res_0x7f11b85c));
                builder.LIZJ(getString(R.string.__res_0x7f11b852));
                builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b855, new ACListenerS40S0100000_2(this, 4392));
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                View viewEV = EV(getContext());
                View viewCV = CV(getContext());
                C2Feed c2Feed2 = this.d;
                if (c2Feed2 != null && (dmtStatusViewLJIIJJI = c2Feed2.LJIIJJI()) != null && (builderNewBuilder = dmtStatusViewLJIIJJI.newBuilder()) != null) {
                    builderNewBuilder.LJI(dmtDefaultStatusBuild);
                    builderNewBuilder.setEmptyView(viewCV);
                    if (viewEV != null) {
                        builderNewBuilder.LJII(viewEV);
                    }
                    C2Feed c2Feed3 = this.d;
                    if (c2Feed3 != null && (dmtStatusViewLJIIJJI2 = c2Feed3.LJIIJJI()) != null) {
                        dmtStatusViewLJIIJJI2.setBuilder(builderNewBuilder);
                    }
                }
            }
            C2Feed c2Feed4 = this.d;
            if (c2Feed4 != null) {
                c2Feed4.LJJI(new C1305300jxl() { // from class: X.0Lyz
                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                    public final void onLoadMore() {
                        this.LIZ.zV();
                    }

                    @Override // X.C1305300jxl, com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                    public final void onRefresh() {
                        this.LIZ.AV();
                    }
                }, C2Feed.LoadMoreOrRefresh.Refresh, Intrinsics.areEqual(this.h, "watch_later_play"), false);
            }
            C2Feed c2Feed5 = this.d;
            if (c2Feed5 != null && (recyclerView3 = c2Feed5.getRecyclerView()) != null) {
                recyclerView3.setNestedScrollingEnabled(true);
            }
            C2Feed c2Feed6 = this.d;
            if (c2Feed6 != null && (recyclerView = c2Feed6.getRecyclerView()) != null && (layoutParams = recyclerView.getLayoutParams()) != null) {
                layoutParams.width = -1;
                layoutParams.height = -2;
                C2Feed c2Feed7 = this.d;
                if (c2Feed7 != null && (recyclerView2 = c2Feed7.getRecyclerView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams);
                }
            }
            final C2Feed c2Feed8 = this.d;
            if (c2Feed8 != null) {
                C1B8C c1b8c = new C1B8C() { // from class: X.0Lz1
                    @Override // X.C1B8C
                    public final void HG() {
                    }

                    @Override // X.C1B8C
                    public final int E10() {
                        return c2Feed8.b.LJI;
                    }

                    @Override // X.C1B8C
                    public final int HP0() {
                        return c2Feed8.b.LJI;
                    }

                    @Override // X.C1B8C
                    public final boolean Sp() {
                        return this.l;
                    }

                    @Override // X.C1B8C
                    public final boolean z01() {
                        return this.k;
                    }

                    @Override // X.C1B8C
                    public final boolean Jh1() {
                        C2Feed c2Feed9 = c2Feed8;
                        if (!c2Feed9.r && c2Feed9.p != C2FeedState.INITIAL) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.C1B8C
                    public final boolean Z60() {
                        C2Feed c2Feed9 = c2Feed8;
                        if (!c2Feed9.r && c2Feed9.p != C2FeedState.INITIAL) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.C1B8C
                    public final void Uk1() {
                        C2Feed c2Feed9 = c2Feed8;
                        if (!c2Feed9.r && c2Feed9.u) {
                            c2Feed9.r = true;
                            this.AV();
                        }
                    }

                    @Override // X.C1B8C
                    public final void Wq0() {
                        C2Feed c2Feed9 = c2Feed8;
                        if (!c2Feed9.r && c2Feed9.u) {
                            c2Feed9.r = true;
                            this.zV();
                        }
                    }
                };
                RecyclerView recyclerView4 = c2Feed8.getRecyclerView();
                if (recyclerView4 != null) {
                    C2203921B7j.LIZ(recyclerView4, c1b8c);
                }
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (!Intrinsics.areEqual(this.h, "watch_later_list") && !Intrinsics.areEqual(this.h, "watch_later_finished_list")) {
                final IDetailFeedContext<FeedParam> iDetailFeedContext = this.c;
                ?? r1 = new WatchLaterVideoBaseCard(iDetailFeedContext) { // from class: X.0LzQ
                    public final IDetailFeedContext<FeedParam> h;

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        FragmentActivity activity;
                        if (iDetailFeedContext != null) {
                            activity = iDetailFeedContext.getActivity();
                        } else {
                            activity = null;
                        }
                        super(activity);
                        this.h = iDetailFeedContext;
                    }

                    @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard
                    public final boolean LJFF(Aweme aweme) {
                        String aid;
                        InterfaceC1659530tB6 feedContextNullable;
                        IFeedViewHolder currentViewHolderP;
                        Aweme aweme2;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        IDetailFeedContext<FeedParam> iDetailFeedContext2 = this.h;
                        if (iDetailFeedContext2 != null && (feedContextNullable = iDetailFeedContext2.getFeedContextNullable()) != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null && (aweme2 = currentViewHolderP.getAweme()) != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        return Intrinsics.areEqual(aid, aweme.getAid());
                    }

                    @Override // X.InterfaceC1700700uFV
                    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new C1498605n3(itemView, card, LIZLLL(), LJ(), this.g);
                    }

                    @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard
                    public final void LJI(C1B9D item, C2ItemViewHolder c2ItemViewHolder) {
                        View view2;
                        NextLiveData<Aweme> nextLiveData11;
                        NextLiveData<String> nextLiveData12;
                        FeedParam feedParamLJJIL;
                        FeedParam feedParamLJJIL2;
                        Intrinsics.checkNotNullParameter(item, "item");
                        String aid = null;
                        if (c2ItemViewHolder != null) {
                            view2 = c2ItemViewHolder.itemView;
                        } else {
                            view2 = null;
                        }
                        if (NoDoubleClickUtils.isDoubleClick(view2)) {
                            return;
                        }
                        IDetailFeedContext<FeedParam> iDetailFeedContext2 = this.h;
                        if (iDetailFeedContext2 != null && (feedParamLJJIL2 = iDetailFeedContext2.LJJIL()) != null) {
                            feedParamLJJIL2.getEventType();
                        }
                        IDetailFeedContext<FeedParam> iDetailFeedContext3 = this.h;
                        if (iDetailFeedContext3 != null && (feedParamLJJIL = iDetailFeedContext3.LJJIL()) != null) {
                            feedParamLJJIL.setEnterMethodValue("list_click");
                        }
                        C1499105n8 c1499105n8LIZLLL = LIZLLL();
                        if (c1499105n8LIZLLL != null && (nextLiveData12 = c1499105n8LIZLLL.j) != null) {
                            Aweme aweme = item.b;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            }
                            nextLiveData12.setValue(aid);
                        }
                        C564870Lys c564870LysLJ = LJ();
                        if (c564870LysLJ != null && (nextLiveData11 = c564870LysLJ.c) != null) {
                            nextLiveData11.setValue(item.b);
                        }
                    }
                };
                C2Feed c2Feed9 = this.d;
                if (c2Feed9 != 0) {
                    c2Feed9.addCard(r1);
                }
                objectRef.element = r1;
            } else {
                final FragmentActivity activity = getActivity();
                if (activity != null) {
                    ?? r12 = new WatchLaterVideoBaseCard(activity) { // from class: X.0LzP
                        @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                        public final int layoutId() {
                            Lazy lazy = WatchLaterPageOptExperiment.LIZ;
                            if (WatchLaterPageOptExperiment.LIZIZ) {
                                return R.layout.__res_0x7f0d44ec;
                            }
                            return R.layout.__res_0x7f0d44eb;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(activity);
                            Intrinsics.checkNotNullParameter(activity, "context");
                        }

                        @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard
                        public final boolean LJFF(Aweme aweme) {
                            WatchLaterListActivity watchLaterListActivity;
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            FragmentActivity fragmentActivity = this.d;
                            String str = null;
                            if ((fragmentActivity instanceof WatchLaterListActivity) && (watchLaterListActivity = (WatchLaterListActivity) fragmentActivity) != null) {
                                str = watchLaterListActivity.f;
                            }
                            return Intrinsics.areEqual(str, aweme.getAid());
                        }

                        @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                        public final boolean isMeetCondition(C2Model c2Model) {
                            C565010Lz6 c565010Lz6;
                            if (c2Model instanceof C565010Lz6) {
                                c565010Lz6 = (C565010Lz6) c2Model;
                            } else {
                                c565010Lz6 = null;
                            }
                            if (c565010Lz6 == null || c565010Lz6.b == null || c565010Lz6.c != 0) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                        public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) throws Resources.NotFoundException {
                            super.onBindData(c2Model, c2ItemViewHolder);
                        }

                        @Override // X.InterfaceC1700700uFV
                        public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                            Intrinsics.checkNotNullParameter(itemView, "itemView");
                            Intrinsics.checkNotNullParameter(card, "card");
                            return new C1498605n3(itemView, card, LIZLLL(), LJ(), this.g);
                        }

                        @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard
                        public final void LJI(C1B9D item, C2ItemViewHolder c2ItemViewHolder) {
                            C1499105n8 c1499105n8LIZLLL;
                            View view2;
                            String str;
                            List<Aweme> listBl12;
                            int iIntValue;
                            String aid;
                            WatchLaterFinishedActivity watchLaterFinishedActivity;
                            String str2;
                            int iIntValue2;
                            Integer num;
                            WatchLaterListActivity watchLaterListActivity;
                            String str3;
                            Integer num2;
                            WatchLaterDataFlow watchLaterDataFlow;
                            String aid2;
                            C564870Lys c564870LysLJ;
                            NextLiveData<Aweme> nextLiveData11;
                            NextLiveData<Aweme> nextLiveData12;
                            Aweme value;
                            WatchLaterListActivity watchLaterListActivity2;
                            NextLiveData<Boolean> nextLiveData13;
                            DuxCheckBox duxCheckBox;
                            NextLiveData<Boolean> nextLiveData14;
                            Intrinsics.checkNotNullParameter(item, "item");
                            C1499105n8 c1499105n8LIZLLL2 = LIZLLL();
                            int i = 0;
                            if ((c1499105n8LIZLLL2 != null && (nextLiveData14 = c1499105n8LIZLLL2.c) != null && Intrinsics.areEqual(nextLiveData14.getValue(), Boolean.TRUE)) || ((c1499105n8LIZLLL = LIZLLL()) != null && (nextLiveData13 = c1499105n8LIZLLL.b) != null && Intrinsics.areEqual(nextLiveData13.getValue(), Boolean.TRUE))) {
                                if (c2ItemViewHolder != null && (duxCheckBox = (DuxCheckBox) c2ItemViewHolder.getView(R.id.xn__res_0x7f0a9ab2)) != null) {
                                    duxCheckBox.performClick();
                                    return;
                                }
                                return;
                            }
                            String aid3 = null;
                            if (c2ItemViewHolder != null) {
                                view2 = c2ItemViewHolder.itemView;
                            } else {
                                view2 = null;
                            }
                            if (NoDoubleClickUtils.isDoubleClick(view2)) {
                                return;
                            }
                            FragmentActivity fragmentActivity = this.d;
                            if ((fragmentActivity instanceof WatchLaterListActivity) && (watchLaterListActivity2 = (WatchLaterListActivity) fragmentActivity) != null) {
                                str = watchLaterListActivity2.e;
                            } else {
                                str = null;
                            }
                            if (Intrinsics.areEqual(str, "watch_later_play")) {
                                C564870Lys c564870LysLJ2 = LJ();
                                if (c564870LysLJ2 != null && (nextLiveData12 = c564870LysLJ2.e) != null && (value = nextLiveData12.getValue()) != null) {
                                    aid2 = value.getAid();
                                } else {
                                    aid2 = null;
                                }
                                Aweme aweme = item.b;
                                if (aweme != null) {
                                    aid3 = aweme.getAid();
                                }
                                if (!Intrinsics.areEqual(aid2, aid3) && (c564870LysLJ = LJ()) != null && (nextLiveData11 = c564870LysLJ.c) != null) {
                                    nextLiveData11.setValue(item.b);
                                }
                                ((AmeSSActivity) this.d).finish();
                                return;
                            }
                            C1499105n8 c1499105n8LIZLLL3 = LIZLLL();
                            if (c1499105n8LIZLLL3 != null) {
                                c1499105n8LIZLLL3.l = true;
                            }
                            FragmentActivity fragmentActivity2 = this.d;
                            if (fragmentActivity2 == null) {
                                return;
                            }
                            Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
                            C1230970i1s.LIZ(fragmentActivity2, DetailActivity.class);
                            FragmentActivity fragmentActivity3 = this.d;
                            C564870Lys c564870LysLJ3 = LJ();
                            if (c564870LysLJ3 != null && (watchLaterDataFlow = c564870LysLJ3.a) != null) {
                                listBl12 = watchLaterDataFlow.bl1();
                            } else {
                                listBl12 = null;
                            }
                            Bundle bundle2 = new Bundle();
                            if (c2ItemViewHolder != null && (num2 = c2ItemViewHolder.c) != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            FragmentBundleDataDelegateKt.put(bundle2, "init_index", Integer.valueOf(iIntValue));
                            Aweme aweme2 = item.b;
                            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                aid = "";
                            }
                            FragmentBundleDataDelegateKt.put(bundle2, "aweme_id", aid);
                            if (Intrinsics.areEqual(this.g, "watch_later_list")) {
                                FragmentBundleDataDelegateKt.put(bundle2, "previous_page", "watch_later_list");
                            } else {
                                FragmentBundleDataDelegateKt.put(bundle2, "previous_page", "watch_later_finished_list");
                            }
                            FragmentBundleDataDelegateKt.put(bundle2, "auto_show_dialog", Boolean.FALSE);
                            FragmentActivity fragmentActivity4 = this.d;
                            if ((fragmentActivity4 instanceof WatchLaterListActivity) && (watchLaterListActivity = (WatchLaterListActivity) fragmentActivity4) != null && (str3 = watchLaterListActivity.b) != null) {
                                aid3 = str3;
                            } else if ((fragmentActivity4 instanceof WatchLaterFinishedActivity) && (watchLaterFinishedActivity = (WatchLaterFinishedActivity) fragmentActivity4) != null && (str2 = watchLaterFinishedActivity.l) != null) {
                                aid3 = str2;
                            } else {
                                C1499105n8 c1499105n8LIZLLL4 = LIZLLL();
                                if (c1499105n8LIZLLL4 != null) {
                                    aid3 = c1499105n8LIZLLL4.r;
                                }
                            }
                            FragmentBundleDataDelegateKt.put(bundle2, "ancestor_enter_method", aid3);
                            if (c2ItemViewHolder != null && (num = c2ItemViewHolder.c) != null) {
                                iIntValue2 = num.intValue();
                            } else {
                                iIntValue2 = -1;
                            }
                            FragmentBundleDataDelegateKt.put(bundle2, "watch_later_play_item_position", Integer.valueOf(iIntValue2));
                            FragmentBundleDataDelegateKt.put(bundle2, "enter_method", "detail_click");
                            Aweme aweme3 = item.b;
                            if (aweme3 != null && C565300LzZ.LIZ(aweme3)) {
                                i = 1;
                            }
                            FragmentBundleDataDelegateKt.put(bundle2, "is_finish", Integer.valueOf(i));
                            C565250LzU.LIZ(fragmentActivity3, listBl12, bundle2);
                        }
                    };
                    C2Feed c2Feed10 = this.d;
                    if (c2Feed10 != 0) {
                        c2Feed10.addCard(r12);
                    }
                    objectRef.element = r12;
                    C2Feed c2Feed11 = this.d;
                    if (c2Feed11 != null) {
                        c2Feed11.addCard(new WatchLaterVideoBaseCard(activity) { // from class: X.0LzT
                            public boolean h;
                            public final Set<String> i = new LinkedHashSet();

                            @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard
                            public final boolean LJFF(Aweme aweme) {
                                Intrinsics.checkNotNullParameter(aweme, "aweme");
                                return false;
                            }

                            @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                            public final int layoutId() {
                                return R.layout.__res_0x7f0d44ed;
                            }

                            @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                            public final boolean isMeetCondition(C2Model c2Model) {
                                C565010Lz6 c565010Lz6;
                                if (c2Model instanceof C565010Lz6) {
                                    c565010Lz6 = (C565010Lz6) c2Model;
                                } else {
                                    c565010Lz6 = null;
                                }
                                if (c565010Lz6 == null || c565010Lz6.b == null || c565010Lz6.c != 1) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.InterfaceC1700700uFV
                            public final C2ItemViewHolder LIZ(final View itemView, final AbsCard card) {
                                Intrinsics.checkNotNullParameter(itemView, "itemView");
                                Intrinsics.checkNotNullParameter(card, "card");
                                LIZLLL();
                                LJ();
                                return new C2ItemViewHolder(itemView, card) { // from class: X.0LzV
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(itemView, card);
                                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                                        Intrinsics.checkNotNullParameter(card, "mDisplayListener");
                                    }
                                };
                            }

                            @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard
                            public final void LJI(C1B9D item, C2ItemViewHolder c2ItemViewHolder) {
                                List listEmptyList;
                                Intrinsics.checkNotNullParameter(item, "item");
                                FragmentActivity fragmentActivity = this.d;
                                if (fragmentActivity != null) {
                                    Aweme aweme = item.b;
                                    if (aweme == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(aweme)) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    WatchLaterDetailFeedParams watchLaterDetailFeedParams = new WatchLaterDetailFeedParams();
                                    watchLaterDetailFeedParams.setEventType("watch_later_recommend");
                                    watchLaterDetailFeedParams.setEnterFrom("watch_later_recommend");
                                    watchLaterDetailFeedParams.setPreviousPage("watch_later_list");
                                    DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(fragmentActivity);
                                    detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, listEmptyList);
                                    detailFeedRouterBuildRoute.feedParam(watchLaterDetailFeedParams);
                                    detailFeedRouterBuildRoute.uiExtension(WatchLaterUIExtension.class);
                                    detailFeedRouterBuildRoute.componentExtension(WatchLaterComponentExtension.class);
                                    detailFeedRouterBuildRoute.mobExtension(WatchLaterMobExtension.class);
                                    detailFeedRouterBuildRoute.open();
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_play");
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_watch_later_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.utils.WatchLaterUtils", "com.ss.android.ugc.aweme.watchlater.utils.WatchLaterUtils", "openWatchLaterRecommend", "(Landroid/content/Context;Ljava/util/List;)V", "0");
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                            public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) throws Resources.NotFoundException {
                                C565010Lz6 c565010Lz6;
                                TextView textView;
                                String aid;
                                WatchLaterListActivity watchLaterListActivity;
                                super.onBindData(c2Model, c2ItemViewHolder);
                                String str = null;
                                if ((c2Model instanceof C565010Lz6) && (c565010Lz6 = (C565010Lz6) c2Model) != null) {
                                    if (!this.h) {
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
                                        FragmentActivity fragmentActivity = this.d;
                                        if ((fragmentActivity instanceof WatchLaterListActivity) && (watchLaterListActivity = (WatchLaterListActivity) fragmentActivity) != null) {
                                            str = watchLaterListActivity.b;
                                        }
                                        eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", str);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoRecCard", "com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoRecCard", "mobRecommendPanelShow", "()V", "0");
                                        this.h = true;
                                    }
                                    Aweme aweme = c565010Lz6.b;
                                    if (aweme != null && (aid = aweme.getAid()) != null && !this.i.contains(aid)) {
                                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder2.appendParam("enter_from", "watch_later_list");
                                        eventMapBuilderNewBuilder2.appendParam("group_id", aid);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_recommend_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoRecCard", "com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoRecCard", "mobRecommendCardShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                                        this.i.add(aid);
                                    }
                                    if (c2ItemViewHolder != null && (textView = (TextView) c2ItemViewHolder.getView(R.id._61_res_0x7f0a057c)) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, c565010Lz6, 1194));
                                        C1501105nS.LIZJ(textView, 12.0f, 0.0f, 6);
                                    }
                                }
                            }
                        });
                    }
                    C2Feed c2Feed12 = this.d;
                    if (c2Feed12 != null) {
                        c2Feed12.addCard(new AbsCard() { // from class: X.0Lz4
                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                            public final int layoutId() {
                                return R.layout.__res_0x7f0d12cc;
                            }

                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                            public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
                            }

                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                            public final boolean isMeetCondition(C2Model c2Model) {
                                C565010Lz6 c565010Lz6;
                                if (c2Model instanceof C565010Lz6) {
                                    c565010Lz6 = (C565010Lz6) c2Model;
                                } else {
                                    c565010Lz6 = null;
                                }
                                if (c565010Lz6 == null || c565010Lz6.c != 3) {
                                    return false;
                                }
                                return true;
                            }
                        });
                    }
                    C2Feed c2Feed13 = this.d;
                    if (c2Feed13 != null) {
                        c2Feed13.addCard(new WatchLaterVideoRecHeaderCard(activity));
                    }
                    C2Feed c2Feed14 = this.d;
                    if (c2Feed14 != null) {
                        c2Feed14.addCard(new WatchLaterVideoAddAllCard(activity));
                    }
                }
            }
            WatchLaterVideoBaseCard watchLaterVideoBaseCard = (WatchLaterVideoBaseCard) objectRef.element;
            if (watchLaterVideoBaseCard != null) {
                String str = this.h;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                watchLaterVideoBaseCard.g = str;
            }
            T t2 = objectRef.element;
            if (t2 != 0) {
                Intrinsics.checkNotNullParameter(this.j, "<set-?>");
                t2.getClass();
            }
            HV();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                NV();
                AhaUtil.Companion.getClass();
                if (!NetworkUtils.isNetworkAvailable(activity2)) {
                    C2Feed c2Feed15 = this.d;
                    if (c2Feed15 != null) {
                        c2Feed15.LJJIII(C2FeedState.ERROR);
                    }
                    JV();
                } else {
                    WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
                    if (watchLaterDataFlow != null && (listBl1 = watchLaterDataFlow.bl1()) != null && !listBl1.isEmpty()) {
                        BV();
                    } else {
                        jC();
                    }
                }
                WatchLaterDataFlow watchLaterDataFlow2 = getWatchLaterDataFlow();
                if (watchLaterDataFlow2 != null && (mutableLiveData = watchLaterDataFlow2.b) != null) {
                    mutableLiveData.removeObserver(getObserver());
                }
                WatchLaterDataFlow watchLaterDataFlow3 = getWatchLaterDataFlow();
                if (watchLaterDataFlow3 != null && (nextLiveData10 = watchLaterDataFlow3.b) != 0) {
                    nextLiveData10.observeForever(getObserver(), false);
                }
                WatchLaterDataFlow watchLaterDataFlow4 = getWatchLaterDataFlow();
                if (watchLaterDataFlow4 != null && (bVar7 = watchLaterDataFlow4.p) != null && (nextLiveData9 = bVar7.LIZ.g) != null) {
                    nextLiveData9.observe(activity2, new C1318204z3(new ALambdaS897S0100000_13(this, 661)));
                }
                WatchLaterDataFlow watchLaterDataFlow5 = getWatchLaterDataFlow();
                if (watchLaterDataFlow5 != null && (bVar6 = watchLaterDataFlow5.p) != null && (nextLiveData8 = bVar6.LIZ.h) != null) {
                    nextLiveData8.observe(activity2, new C1318204z3(new ALambdaS897S0100000_13(this, 662)));
                }
                WatchLaterDataFlow watchLaterDataFlow6 = getWatchLaterDataFlow();
                if (watchLaterDataFlow6 != null && (bVar5 = watchLaterDataFlow6.p) != null && (nextLiveData7 = bVar5.LIZ.l) != null) {
                    nextLiveData7.observe(activity2, new C1318204z3(new ALambdaS897S0100000_13(this, 663)));
                }
                WatchLaterDataFlow watchLaterDataFlow7 = getWatchLaterDataFlow();
                if (watchLaterDataFlow7 != null && (bVar4 = watchLaterDataFlow7.p) != null && (nextLiveData6 = bVar4.LIZ.j) != null) {
                    nextLiveData6.observe(activity2, new C1318204z3(new ALambdaS897S0100000_13(this, 664)));
                }
                WatchLaterDataFlow watchLaterDataFlow8 = getWatchLaterDataFlow();
                if (watchLaterDataFlow8 != null && (bVar3 = watchLaterDataFlow8.p) != null && (nextLiveData5 = bVar3.LIZ.i) != null) {
                    nextLiveData5.observe(activity2, new C1318204z3(new ALambdaS897S0100000_13(this, 665)));
                }
                WatchLaterDataFlow watchLaterDataFlow9 = getWatchLaterDataFlow();
                if (watchLaterDataFlow9 != null && (bVar2 = watchLaterDataFlow9.p) != null && (nextLiveData4 = bVar2.LIZ.k) != null) {
                    nextLiveData4.observe(activity2, new C1318204z3(new ALambdaS897S0100000_13(this, 666)));
                }
                WatchLaterDataFlow watchLaterDataFlow10 = getWatchLaterDataFlow();
                if (watchLaterDataFlow10 != null && (bVar = watchLaterDataFlow10.p) != null && (nextLiveData3 = bVar.LIZ.f1661m) != null) {
                    nextLiveData3.observe(activity2, new C1318204z3(new ALambdaS897S0100000_13(this, 667)));
                }
                C564870Lys shareVM = getShareVM();
                if (shareVM != null && (nextLiveData2 = shareVM.c) != null) {
                    nextLiveData2.removeObserver(this.r);
                }
                C564870Lys shareVM2 = getShareVM();
                if (shareVM2 != null && (nextLiveData = shareVM2.c) != null) {
                    nextLiveData.observeForever(this.r, false);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12c9, viewGroup, false);
    }
}
