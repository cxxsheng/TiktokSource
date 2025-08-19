package com.ss.android.ugc.aweme.ad.feed.egg;

import X.C1356440lIF;
import X.C1358360lLL;
import X.C1358390lLO;
import X.C1358410lLQ;
import X.C146D;
import X.C1569020qp7;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21393518h8;
import X.C21393618h9;
import X.C21393718hA;
import X.C21393818hB;
import X.C21406618jF;
import X.C929260aBF;
import X.C951690alQ;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC2335641GNz;
import X.InterfaceC944310aZW;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS181S0100000_44;
import Y.AObjectS92S0200000_40;
import android.animation.Animator;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.feed.egg.Feed2025CNYFireWorksComponent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ItemLikeEggData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.share.viewmodel.FeedPanelStateViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS110S0110000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class Feed2025CNYFireWorksComponent extends BaseAdFeedComponent {
    public static final /* synthetic */ int p1 = 0;
    public C1569020qp7 A;
    public final Lazy B;
    public View C;
    public DuxTextView D;
    public View E;
    public View F;
    public View G;
    public Animator H;
    public final AObjectS92S0200000_40 H0;
    public Animator I;

    /* renamed from: J, reason: collision with root package name */
    public Animator f8476J;
    public Animator K;
    public C21393618h9 L;
    public final AObjectS181S0100000_44 L0;
    public C21406618jF M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8477O;
    public boolean P;
    public final AObjectS181S0100000_44 P0;
    public boolean Q;
    public boolean R;
    public boolean S;
    public View T;
    public FeedPanelStateViewModel U;
    public final AObjectS181S0100000_44 V;
    public final C21393518h8 V0;
    public final AObjectS181S0100000_44 W;

    /* renamed from: X, reason: collision with root package name */
    public final AObjectS181S0100000_44 f8478X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS181S0100000_44 f8479Y;
    public final AObjectS181S0100000_44 Z;
    public final C21393718hA b1;
    public final C21393818hB g1;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.CnyFireWorksEggNew;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        LJJLIIIJJIZ(false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        View viewFindViewById;
        List<CommerceConfigData> commerceConfigDataList;
        ItemLikeEggData itemLikeEggData;
        String str;
        C1673830tYA<Boolean> c1673830tYA;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.l) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE) && (c1673740tY1 = this.b) != null && (c1673830tYA2 = c1673740tY1.l) != null) {
            c1673830tYA2.observe(fragment, this.H0, false);
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            viewFindViewById = activity.findViewById(R.id.eo6);
        } else {
            viewFindViewById = null;
        }
        this.T = viewFindViewById;
        this.S = false;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (commerceConfigDataList = aweme.getCommerceConfigDataList()) != null) {
            for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                if (commerceConfigData.getType() == 1 && (itemLikeEggData = commerceConfigData.getItemLikeEggData()) != null && itemLikeEggData.subType == 3) {
                    ItemLikeEggData itemLikeEggData2 = commerceConfigData.getItemLikeEggData();
                    if (itemLikeEggData2 != null) {
                        str = itemLikeEggData2.likeEggAlphaVideo;
                    } else {
                        str = null;
                    }
                    this.N = str;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        MutableLiveData<Boolean> longPressLayerShowing;
        MutableLiveData<Boolean> commentPanelShowing;
        C1673830tYA<C929260aBF> c1673830tYA5;
        C1673830tYA<Boolean> c1673830tYA6;
        super.LJJJJL();
        View view = this.C;
        if (view != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
        View view2 = (View) this.B.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
        C1569020qp7 c1569020qp7 = this.A;
        if (c1569020qp7 != null && (c1673830tYA6 = c1569020qp7.a) != null) {
            c1673830tYA6.removeObserver(this.W);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA5 = c1673740tY1.j) != null) {
            c1673830tYA5.removeObserver(this.V);
        }
        FeedPanelStateViewModel feedPanelStateViewModel = this.U;
        if (feedPanelStateViewModel != null && (commentPanelShowing = feedPanelStateViewModel.getCommentPanelShowing()) != null) {
            commentPanelShowing.removeObserver(this.f8478X);
        }
        FeedPanelStateViewModel feedPanelStateViewModel2 = this.U;
        if (feedPanelStateViewModel2 != null && (longPressLayerShowing = feedPanelStateViewModel2.getLongPressLayerShowing()) != null) {
            longPressLayerShowing.removeObserver(this.f8479Y);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA4 = c1673740tY12.p) != null) {
            c1673830tYA4.removeObserver(this.Z);
        }
        C1673740tY1 c1673740tY13 = this.b;
        if (c1673740tY13 != null && (c1673830tYA3 = c1673740tY13.l) != null) {
            c1673830tYA3.removeObserver(this.H0);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.g) != null) {
            c1673830tYA2.removeObserver(this.L0);
        }
        AdFeedPlayerVM adFeedPlayerVM2 = this.d;
        if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.f) != null) {
            c1673830tYA.removeObserver(this.P0);
        }
        this.N = "";
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws Throwable {
        C1569020qp7 c1569020qp7;
        FeedPanelStateViewModel feedPanelStateViewModel;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTextView duxTextView;
        ViewGroup viewGroup2;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        MutableLiveData<Boolean> longPressLayerShowing;
        MutableLiveData<Boolean> commentPanelShowing;
        C1673830tYA<C929260aBF> c1673830tYA4;
        C1673830tYA<Boolean> c1673830tYA5;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1569020qp7 = (C1569020qp7) viewModelProviderLIZ.get(C1569020qp7.class);
        } else {
            c1569020qp7 = null;
        }
        this.A = c1569020qp7;
        if (c1569020qp7 != null && (c1673830tYA5 = c1569020qp7.a) != null) {
            c1673830tYA5.observe(fragment, this.W, false);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA4 = c1673740tY1.j) != null) {
            c1673830tYA4.observe(fragment, this.V, false);
        }
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(fragment.getActivity(), null, true);
        if (viewModelProviderLIZIZ != null) {
            feedPanelStateViewModel = (FeedPanelStateViewModel) viewModelProviderLIZIZ.get(FeedPanelStateViewModel.class);
        } else {
            feedPanelStateViewModel = null;
        }
        this.U = feedPanelStateViewModel;
        if (feedPanelStateViewModel != null && (commentPanelShowing = feedPanelStateViewModel.getCommentPanelShowing()) != null) {
            commentPanelShowing.observe(fragment, this.f8478X);
        }
        FeedPanelStateViewModel feedPanelStateViewModel2 = this.U;
        if (feedPanelStateViewModel2 != null && (longPressLayerShowing = feedPanelStateViewModel2.getLongPressLayerShowing()) != null) {
            longPressLayerShowing.observe(fragment, this.f8479Y);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA3 = c1673740tY12.p) != null) {
            c1673830tYA3.observe(fragment, this.Z, false);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.g) != null) {
            c1673830tYA2.observe(fragment, this.L0, false);
        }
        AdFeedPlayerVM adFeedPlayerVM2 = this.d;
        if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.f) != null) {
            c1673830tYA.observe(fragment, this.P0, false);
        }
        View view = (View) this.B.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d1fdb, (ViewGroup) this.B.getValue(), false);
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        View view2 = this.C;
        if (view2 != null) {
            view2.setClickable(true);
        }
        View view3 = this.C;
        if ((view3 == null || view3.getParent() == null) && (viewGroup = (ViewGroup) this.B.getValue()) != null) {
            viewGroup.addView(this.C);
        }
        View view4 = this.C;
        if (view4 != null) {
            view4.setVisibility(4);
        }
        View view5 = this.C;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.wa6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1383));
        }
        View view6 = this.C;
        if (view6 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0es_res_0x7f0aac24);
        } else {
            duxTextView = null;
        }
        this.D = duxTextView;
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.ig__res_0x7f0a3aac);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._1r_res_0x7f0a04aa);
        if (this.L == null) {
            View view7 = this.C;
            if ((view7 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view7) != null) {
                this.L = new C21393618h9(this.a.getContext(), this.a.getFragment(), viewGroup2, null, true, true, false);
            }
        }
    }

    public final void LJJLIIIJJIZ(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        if (z == this.R) {
            return;
        }
        this.R = z;
        View view = this.C;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        if (z) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = ScreenUtils.getStatusBarHeight();
            marginLayoutParams.bottomMargin = 0;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.bottomMargin = 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.18h8] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.18hA] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.18hB] */
    public Feed2025CNYFireWorksComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 108));
        this.V = new AObjectS181S0100000_44(this, 20);
        this.W = new AObjectS181S0100000_44(this, 17);
        this.f8478X = new AObjectS181S0100000_44(this, 14);
        this.f8479Y = new AObjectS181S0100000_44(this, 16);
        this.Z = new AObjectS181S0100000_44(this, 15);
        this.H0 = new AObjectS92S0200000_40(provider, this, 3);
        this.L0 = new AObjectS181S0100000_44(this, 18);
        this.P0 = new AObjectS181S0100000_44(this, 19);
        this.V0 = new InterfaceC21407118jK() { // from class: X.18h8
            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                this.LIZ.LJJLIL(false, true);
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                View view;
                View view2;
                C1673830tYA<C929260aBF> c1673830tYA;
                C929260aBF value;
                C1673740tY1 c1673740tY1 = this.LIZ.b;
                if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && !value.LIZ) {
                    this.LIZ.LJJLIL(false, false);
                    this.LIZ.LJJLIIJ("show_likeegg_ad_fail", "startAction ViewHolderVisible is false");
                    return;
                }
                Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent = this.LIZ;
                if (feed2025CNYFireWorksComponent.S && (view = feed2025CNYFireWorksComponent.T) != null && view.getVisibility() == 0 && (view2 = this.LIZ.T) != null) {
                    view2.setVisibility(8);
                }
                Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent2 = this.LIZ;
                feed2025CNYFireWorksComponent2.f8477O = true;
                feed2025CNYFireWorksComponent2.P = true;
                feed2025CNYFireWorksComponent2.Q = true;
                feed2025CNYFireWorksComponent2.LJJLIIJ("show_likeegg_ad", null);
            }
        };
        this.b1 = new InterfaceC21406918jI() { // from class: X.18hA
            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                if (!z) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS875S0100000_44(this.LIZ, 107));
                    Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("alphaVideoMonitor: ");
                    sb.append(str2);
                    feed2025CNYFireWorksComponent.LJJLIIJ("show_likeegg_ad_fail", StringBuilderCache.release(sb));
                }
            }
        };
        this.g1 = new InterfaceC2335641GNz() { // from class: X.18hB
            @Override // X.InterfaceC2335641GNz
            public final void onProgress(long j) {
                int duration;
                Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent = this;
                if (feed2025CNYFireWorksComponent.f8477O && j >= 0) {
                    feed2025CNYFireWorksComponent.f8477O = false;
                    Handler handlerLJIIIIZZ = provider.LJIIIIZZ(0, null);
                    final Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent2 = this;
                    handlerLJIIIIZZ.post(new Runnable() { // from class: X.0lLT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent3 = feed2025CNYFireWorksComponent2;
                            View view = feed2025CNYFireWorksComponent3.E;
                            if (view != null) {
                                C1358390lLO c1358390lLOLIZIZ = C1358410lLQ.LIZIZ(view);
                                c1358390lLOLIZIZ.LJFF = new C1356440lIF(view, 0.0f, 1.0f);
                                c1358390lLOLIZIZ.LIZJ(500L);
                                c1358390lLOLIZIZ.LIZIZ = new ALambdaS913S0100000_29(feed2025CNYFireWorksComponent3, 66);
                                c1358390lLOLIZIZ.LIZJ = new ALambdaS913S0100000_29(feed2025CNYFireWorksComponent3, 67);
                                Animator animatorLIZIZ = c1358390lLOLIZIZ.LIZIZ();
                                feed2025CNYFireWorksComponent3.K = animatorLIZIZ;
                                if (animatorLIZIZ != null) {
                                    animatorLIZIZ.start();
                                }
                            }
                        }
                    });
                }
                Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent3 = this;
                if (feed2025CNYFireWorksComponent3.P && j >= PageSessionHandleDelay.DEFAULT) {
                    feed2025CNYFireWorksComponent3.P = false;
                    Handler handlerLJIIIIZZ2 = provider.LJIIIIZZ(0, null);
                    final Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent4 = this;
                    handlerLJIIIIZZ2.post(new Runnable() { // from class: X.0lLS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent5 = feed2025CNYFireWorksComponent4;
                            DuxTextView duxTextView = feed2025CNYFireWorksComponent5.D;
                            if (duxTextView != null) {
                                C1358390lLO c1358390lLOLIZIZ = C1358410lLQ.LIZIZ(duxTextView);
                                c1358390lLOLIZIZ.LJFF = new C1356440lIF(duxTextView, 0.0f, 1.0f);
                                c1358390lLOLIZIZ.LIZJ(500L);
                                c1358390lLOLIZIZ.LIZIZ = new ALambdaS913S0100000_29(feed2025CNYFireWorksComponent5, 68);
                                c1358390lLOLIZIZ.LIZJ = new ALambdaS913S0100000_29(feed2025CNYFireWorksComponent5, 69);
                                Animator animatorLIZIZ = c1358390lLOLIZIZ.LIZIZ();
                                feed2025CNYFireWorksComponent5.f8476J = animatorLIZIZ;
                                if (animatorLIZIZ != null) {
                                    animatorLIZIZ.start();
                                }
                            }
                        }
                    });
                }
                Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent5 = this;
                if (feed2025CNYFireWorksComponent5.Q) {
                    C21406618jF c21406618jF = feed2025CNYFireWorksComponent5.M;
                    if (c21406618jF != null) {
                        duration = c21406618jF.getDuration();
                    } else {
                        duration = 6500;
                    }
                    if (j >= duration - 500) {
                        this.Q = false;
                        Handler handlerLJIIIIZZ3 = provider.LJIIIIZZ(0, null);
                        final Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent6 = this;
                        handlerLJIIIIZZ3.post(new Runnable() { // from class: X.18hC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                feed2025CNYFireWorksComponent6.LJJLIIIJLJLI(false);
                                feed2025CNYFireWorksComponent6.LJJLIIIJL(false);
                            }
                        });
                    }
                }
            }
        };
    }

    public final void LJJLIIIJLJLI(boolean z) {
        View view;
        Animator animator = this.I;
        if ((animator == null || !animator.isRunning()) && (view = this.C) != null) {
            C1358390lLO c1358390lLOLIZIZ = C1358410lLQ.LIZIZ(view);
            c1358390lLOLIZIZ.LJFF = new C1356440lIF(view, 1.0f, 0.0f);
            c1358390lLOLIZIZ.LIZJ(500L);
            c1358390lLOLIZIZ.LIZIZ = new ALambdaS110S0110000_44(z, this, 3);
            c1358390lLOLIZIZ.LIZJ = new ALambdaS110S0110000_44(z, this, 4);
            Animator animatorLIZIZ = c1358390lLOLIZIZ.LIZIZ();
            this.I = animatorLIZIZ;
            if (animatorLIZIZ != null) {
                animatorLIZIZ.start();
            }
        }
    }

    public final void LJJLIIIJL(boolean z) {
        C1356440lIF c1356440lIF;
        C1356440lIF c1356440lIF2;
        View rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.F != null && this.G != null) {
            Animator animator = this.H;
            if (animator != null && animator.isRunning()) {
                return;
            }
            if (z) {
                c1356440lIF = new C1356440lIF(this.F, 1.0f, 0.0f);
                c1356440lIF2 = new C1356440lIF(this.G, 1.0f, 0.0f);
            } else {
                c1356440lIF = new C1356440lIF(this.F, 0.0f, 1.0f);
                c1356440lIF2 = new C1356440lIF(this.G, 0.0f, 1.0f);
            }
            C1358360lLL c1358360lLLLIZ = C1358410lLQ.LIZ().LIZ(c1356440lIF, c1356440lIF2);
            c1358360lLLLIZ.LIZ(300L);
            c1358360lLLLIZ.LJI = new ALambdaS110S0110000_44(z, this, 1);
            c1358360lLLLIZ.LJII = new ALambdaS110S0110000_44(z, this, 2);
            Animator animatorLIZJ = c1358360lLLLIZ.LIZJ();
            this.H = animatorLIZJ;
            if (animatorLIZJ != null) {
                animatorLIZJ.start();
            }
            if (z && (rootView = this.a.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._07_res_0x7f0a0492)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        View view;
        View view2;
        ViewGroup viewGroup;
        C21406618jF c21406618jF;
        View view3 = this.C;
        if (view3 != null) {
            view3.setVisibility(4);
        }
        View view4 = this.C;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
        Animator animator = this.H;
        if (animator != null) {
            animator.cancel();
        }
        View view5 = this.F;
        if (view5 != null) {
            view5.setAlpha(1.0f);
        }
        View view6 = this.F;
        if (view6 != null) {
            view6.setVisibility(0);
        }
        View view7 = this.G;
        if (view7 != null) {
            view7.setAlpha(1.0f);
        }
        View view8 = this.G;
        if (view8 != null) {
            view8.setVisibility(0);
        }
        C21406618jF c21406618jF2 = this.M;
        if (c21406618jF2 != null) {
            c21406618jF2.stop();
        }
        View view9 = this.C;
        if ((view9 instanceof ViewGroup) && view9 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.d0q)) != null && (c21406618jF = this.M) != null) {
            c21406618jF.LIZJ(viewGroup);
        }
        C21406618jF c21406618jF3 = this.M;
        if (c21406618jF3 != null) {
            c21406618jF3.cancel();
        }
        C21406618jF c21406618jF4 = this.M;
        if (c21406618jF4 != null) {
            c21406618jF4.reset();
        }
        C21393618h9 c21393618h9 = this.L;
        if (c21393618h9 != null) {
            C21406618jF c21406618jF5 = c21393618h9.LJI;
            if (c21406618jF5 != null) {
                c21406618jF5.release();
            }
            c21393618h9.LJI = null;
        }
        Animator animator2 = this.K;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.f8476J;
        if (animator3 != null) {
            animator3.cancel();
        }
        View view10 = this.E;
        if (view10 != null) {
            view10.setAlpha(0.0f);
        }
        DuxTextView duxTextView = this.D;
        if (duxTextView != null) {
            duxTextView.setAlpha(0.0f);
        }
        if (z && this.S) {
            View view11 = this.T;
            if (((view11 != null && view11.getVisibility() == 8) || ((view = this.T) != null && view.getVisibility() == 4)) && (view2 = this.T) != null) {
                view2.setVisibility(0);
            }
        }
    }

    public final void LJJLIL(boolean z, boolean z2) {
        if (z) {
            LJJLIIIJLJLI(true);
            LJJLIIIJL(false);
        } else {
            Animator animator = this.I;
            if (animator != null) {
                animator.cancel();
            }
            LJJLIIIJLLLLLLLZ(z2);
        }
    }

    public final void LJJLIIJ(String str, String str2) {
        String groupIdForMob;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        eventMapBuilderNewBuilder.appendParam("fail_reason", str2);
        eventMapBuilderNewBuilder.appendParam("sub_type", 3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.feed.egg.Feed2025CNYFireWorksComponent", "com.ss.android.ugc.aweme.ad.feed.egg.Feed2025CNYFireWorksComponent", "sendLog", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
