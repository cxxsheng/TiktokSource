package com.bytedance.android.shopping.inflow.theme;

import X.AbstractC334300Cwr;
import X.C0DNT;
import X.C0DOI;
import X.C0DQM;
import X.C333640Cvn;
import X.C342070DMk;
import X.C342200DMx;
import X.C343940DTp;
import X.C344310DVa;
import X.C357840Dtj;
import Y.ACListenerS20S0200000_7;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.theme.ui.ThemeFeedCardAdapter;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedState;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class ThemeFeedFragment extends AbstractC334300Cwr {
    public final lifecycleAwareLazy d;
    public final FpsMonitor e;
    public final FeedCardProductGlobalRecycler f;
    public RecyclerView g;
    public ECDraweeView h;
    public ECDraweeView j;
    public ImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f7151m;
    public ThemeFeedCardAdapter n;
    public final C344310DVa o;
    public final Function0<Unit> p;
    public final ASListenerS3S0100000_7 q;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/inflow/theme/ThemeFeedFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ThemeFeedFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ImmersionBar.with(this).destroy();
    }

    public final ThemeFeedViewModel uV() {
        return (ThemeFeedViewModel) this.d.getValue();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ThemeFeedViewModel themeFeedViewModelUV = uV();
        themeFeedViewModelUV.getClass();
        themeFeedViewModelUV.d = SystemClock.uptimeMillis();
        C0DOI.LJIIJ("mall_mixInflow_feed");
        C0DOI.LJIIIZ("mall_mixInflow_feed");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ThemeFeedViewModel themeFeedViewModelUV = uV();
        themeFeedViewModelUV.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        themeFeedViewModelUV.e += jUptimeMillis - themeFeedViewModelUV.d;
        themeFeedViewModelUV.d = jUptimeMillis;
        C0DOI.LJIIL("mall_mixInflow_feed");
        C0DOI.LJIIJJI();
    }

    public ThemeFeedFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ThemeFeedViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 609);
        this.d = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(20), 19));
        this.e = FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_MALL_THEME_PRODUCT_FEED);
        this.f = new FeedCardProductGlobalRecycler();
        this.o = new C344310DVa();
        this.p = new ALambdaS838S0100000_7(this, 608);
        this.q = new ASListenerS3S0100000_7(this, 29);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InFeedParams inFeedParams;
        String originLogExtra;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("inflow_feed_params");
        }
        if ((serializable instanceof InFeedParams) && (inFeedParams = (InFeedParams) serializable) != null && getActivity() != null) {
            ThemeFeedViewModel themeFeedViewModelUV = uV();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C342070DMk c342070DMk = new C342070DMk(fragmentActivityRequireActivity, this);
            themeFeedViewModelUV.getClass();
            themeFeedViewModelUV.a = inFeedParams;
            themeFeedViewModelUV.b = c342070DMk;
            C342200DMx c342200DMx = new C342200DMx();
            c342200DMx.LIZJ(inFeedParams.getTracker());
            c342200DMx.initEventContext(TuplesKt.to("module_label", "guess_you_like_product"), TuplesKt.to("ecom_entrance_form", "guess_you_like"));
            themeFeedViewModelUV.c = c342200DMx;
            InFeedCardRepository inFeedCardRepositoryLIZLLL = C0DQM.LIZLLL(inFeedParams);
            themeFeedViewModelUV.f = inFeedCardRepositoryLIZLLL;
            inFeedCardRepositoryLIZLLL.LJJII(themeFeedViewModelUV.g);
            C342200DMx c342200DMx2 = themeFeedViewModelUV.c;
            if (c342200DMx2 != null) {
                Pair<String, ? extends Object>[] pairArr = new Pair[1];
                InFeedParams inFeedParams2 = themeFeedViewModelUV.a;
                if (inFeedParams2 == null || (originLogExtra = inFeedParams2.getOriginLogExtra()) == null) {
                    originLogExtra = "";
                }
                pairArr[0] = TuplesKt.to("label_info", originLogExtra);
                c342200DMx2.LIZ(pairArr);
            }
            C342200DMx c342200DMx3 = themeFeedViewModelUV.c;
            if (c342200DMx3 != null) {
                c342200DMx3.LJIIJJI(new BtmItemBuilder("c9107.d72361", Boolean.FALSE));
            }
        }
        if (getContext() != null) {
            FeedCardProductGlobalRecycler feedCardProductGlobalRecycler = this.f;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C343940DTp.LIZ(feedCardProductGlobalRecycler, contextRequireContext);
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String themeBg;
        String bgColor;
        String pageName;
        String themeLabel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds__res_0x7f0a1cdb);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.titleBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        immersionBarWith.init();
        this.h = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gpp);
        this.j = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gpr);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3gh_res_0x7f0abf5d);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqm);
        this.f7151m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bw0);
        InFeedParams inFeedParams = uV().a;
        RecyclerView recyclerView = null;
        if (inFeedParams != null) {
            themeBg = inFeedParams.getThemeBg();
        } else {
            themeBg = null;
        }
        if (themeBg != null && themeBg.length() != 0) {
            ECFrescoHelper.bindImage(this.h, themeBg);
            ECFrescoHelper.bindImage(this.j, themeBg);
        } else {
            InFeedParams inFeedParams2 = uV().a;
            if (inFeedParams2 != null && (bgColor = inFeedParams2.getBgColor()) != null) {
                try {
                    View view2 = this.f7151m;
                    if (view2 != null) {
                        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.the7", "inv", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ThemeFeedFragment ");
                    sb.append(e);
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                }
            }
        }
        InFeedParams inFeedParams3 = uV().a;
        if (inFeedParams3 != null) {
            pageName = inFeedParams3.getPageName();
        } else {
            pageName = null;
        }
        if (Intrinsics.areEqual(pageName, "feed_product_page") && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqm)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        InFeedParams inFeedParams4 = uV().a;
        if (inFeedParams4 != null && (themeLabel = inFeedParams4.getThemeLabel()) != null && themeLabel.length() != 0) {
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.getVisibility();
            }
            TextView textView = this.l;
            if (textView != null) {
                textView.getVisibility();
            }
            TextView textView2 = this.l;
            if (textView2 != null) {
                textView2.setText(themeLabel);
            }
        } else {
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            TextView textView3 = this.l;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 889));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mo8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS20S0200000_7(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 31));
            C0DNT.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
        ThemeFeedCardAdapter themeFeedCardAdapter = new ThemeFeedCardAdapter(this, uV(), this.f);
        themeFeedCardAdapter.setShowFooter(true);
        themeFeedCardAdapter.LLLLLIL(0, C357840Dtj.LIZIZ(16));
        themeFeedCardAdapter.g = C357840Dtj.LIZIZ(186);
        themeFeedCardAdapter.c = C333640Cvn.LIZIZ(R.color.TextReverse3);
        themeFeedCardAdapter.b = C333640Cvn.LIZIZ(R.color.__res_0x7f061958);
        themeFeedCardAdapter.LLLLJI(C333640Cvn.LIZJ(R.string.__res_0x7f118344));
        themeFeedCardAdapter.LLLLL();
        themeFeedCardAdapter.resetLoadMoreState();
        themeFeedCardAdapter.r = this.p;
        this.n = themeFeedCardAdapter;
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.n);
            recyclerView2.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sa
                public final int a = C357840Dtj.LIZIZ(4);
                public final int b = C357840Dtj.LIZIZ(12);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                    int i;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view3) == 0) {
                        i = this.a;
                    } else {
                        i = this.b;
                    }
                    int i2 = this.b;
                    outRect.set(i2, i, i2, 0);
                }
            });
            this.e.startRecyclerView(recyclerView2);
            this.o.attachToRecyclerView(recyclerView2);
            recyclerView2.addOnScrollListener(this.q);
            recyclerView = recyclerView2;
        }
        this.g = recyclerView;
        ISubscriber.DefaultImpls.selectSubscribe$default(this, uV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.inflow.theme.ThemeFeedFragment$initData$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ThemeFeedState) obj).getLoadingMore());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.inflow.theme.ThemeFeedFragment$initData$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ThemeFeedState) obj).getHasMore());
            }
        }, null, new ALambdaS995S0100000_7(this, 15), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, uV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.inflow.theme.ThemeFeedFragment$initData$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ThemeFeedState) obj).getFeedCardList();
            }
        }, null, new ALambdaS944S0100000_7(this, 109), 2, null);
        uV().bl1();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3459, viewGroup, false);
    }
}
