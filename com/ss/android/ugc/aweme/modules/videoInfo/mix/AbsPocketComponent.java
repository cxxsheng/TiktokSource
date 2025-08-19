package com.ss.android.ugc.aweme.modules.videoInfo.mix;

import X.AbstractC554310Lhq;
import X.C0NQ6;
import X.C1363380lTR;
import X.C510260Jsz;
import X.C555090Lj6;
import X.C557370Lmm;
import X.InterfaceC1512505pI;
import X.InterfaceC556620LlZ;
import X.InterfaceC556760Lln;
import X.InterfaceC557380Lmn;
import X.InterfaceC564930Lyy;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.modules.videoInfo.mix.AbsPocketComponent;
import com.ss.android.ugc.aweme.modules.videoInfo.mix.MixListComponent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.PocketRefreshLayout;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public abstract class AbsPocketComponent<K extends FlowAwemeSet, VM extends AbstractC554310Lhq<K>> implements InterfaceC556760Lln, InterfaceC557380Lmn, InterfaceC1512505pI, ByteXGenericLifecycleObserver {
    public PocketRefreshLayout a;
    public RecyclerView b;
    public DmtStatusView c;
    public String d = "";
    public boolean e = true;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 642));

    public abstract C555090Lj6 LIZIZ();

    public abstract AbstractC554310Lhq<FlowAwemeSet> LIZJ();

    public abstract boolean LIZLLL();

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return BaseDataFlowViewModel.this.q;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        LIZJ().rl1(null);
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload start ");
        sb.append(this.e);
        ALog.d("AbsPocketComponent", StringBuilderCache.release(sb));
        if (this.e) {
            loadMore();
        }
    }

    @Override // X.InterfaceC557380Lmn
    public final void LLZL(int i) {
        if (i == 1) {
            if (BaseDataFlowViewModel.this.r) {
                LIZJ().sl1(null);
            }
        } else {
            if (i != 2) {
                return;
            }
            preload();
        }
    }

    public final DmtTextView LIZ(int i) {
        int i2;
        Resources resources;
        MixListComponent mixListComponent = (MixListComponent) this;
        DmtTextView dmtTextView = new DmtTextView(mixListComponent.g);
        if (!LIZLLL()) {
            i2 = R.color.__res_0x7f060095;
        } else {
            i2 = R.color.TextPrimary;
        }
        FragmentActivity fragmentActivity = mixListComponent.g;
        if (fragmentActivity != null && (resources = fragmentActivity.getResources()) != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        }
        dmtTextView.setTextSize(15.0f);
        if (i != 0) {
            dmtTextView.setText(i);
        }
        dmtTextView.setGravity(17);
        return dmtTextView;
    }

    @Override // X.InterfaceC556760Lln
    public final void initStatusView(DmtStatusView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = view;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(((MixListComponent) this).g);
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        DmtTextView dmtTextViewLIZ = LIZ(0);
        dmtTextViewLIZ.setText("暂无内容");
        builderCreateDefaultBuilder.setEmptyView(dmtTextViewLIZ);
        DmtTextView dmtTextViewLIZ2 = LIZ(R.string.__res_0x7f115413);
        builderCreateDefaultBuilder.setErrorView(dmtTextViewLIZ2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLIZ2, new ACListenerS50S0100000_13(this, 226));
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleHasMore:");
        sb.append(z);
        sb.append(',');
        sb.append(Log.getStackTraceString(new Throwable()));
        CrashlyticsWrapper.log("AbsPocketComponent", StringBuilderCache.release(sb));
        if (!z) {
            this.e = false;
            LIZIZ().o = null;
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable(this) { // from class: X.0Lec
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ AbsPocketComponent<K, VM> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ().LLLLLLLLLL();
                    }
                }, 500L);
            }
            LIZIZ().setShowFooter(true);
            return;
        }
        this.e = true;
        LIZIZ().o = this;
        LIZIZ().resetLoadMoreState();
        LIZIZ().setShowFooter(false);
    }

    @Override // X.InterfaceC556760Lln
    public final void mb(PocketRefreshLayout pocketRefreshLayout, FpsRecyclerView recyclerView, String str) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = pocketRefreshLayout;
        this.b = recyclerView;
        this.d = "related_video";
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(LIZIZ());
        recyclerView.setNestedScrollingEnabled(true);
        recyclerView.setLabel(this.d);
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNull(context);
        recyclerView.addItemDecoration(new C0NQ6((int) UIUtils.dip2Px(context, 0.0f)));
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext(), 1));
        final RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            if (ViewCompat.isAttachedToWindow(recyclerView2)) {
                recyclerView2.addOnScrollListener(new C1363380lTR(recyclerView2.getContext()));
            } else {
                recyclerView2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0LlY
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                        recyclerView2.removeOnAttachStateChangeListener(this);
                        recyclerView2.addOnScrollListener(new C1363380lTR(view.getContext()));
                    }
                });
            }
            C557370Lmm c557370Lmm = new C557370Lmm(recyclerView2, this);
            c557370Lmm.LJI = 6;
            c557370Lmm.LJII = 6;
            Object adapter = recyclerView2.getAdapter();
            if (adapter instanceof InterfaceC556620LlZ) {
                ((InterfaceC556620LlZ) adapter).LLLILZ(c557370Lmm);
            } else {
                throw new RuntimeException("RecyclerView'adapter must implement VerticalPreloadAdapter ");
            }
        }
        if (LIZIZ().mItems.size() > 1) {
            ((MixListComponent) this).LJ();
        }
        PocketRefreshLayout pocketRefreshLayout2 = this.a;
        if (pocketRefreshLayout2 != null) {
            pocketRefreshLayout2.setEnabled(true);
            pocketRefreshLayout2.setNestedScrollingEnabled(false);
            pocketRefreshLayout2.setEnableRefresh(false);
            pocketRefreshLayout2.setRecyclerView(this.b);
            final FragmentActivity fragmentActivity = ((MixListComponent) this).g;
            pocketRefreshLayout2.LIZ(new InterfaceC564930Lyy(fragmentActivity) { // from class: X.0hzS
                public final C1379805Ll a;

                @Override // X.InterfaceC2287771EZw
                public final void LIZ(float f, int i, int i2, boolean z, int i3) {
                }

                @Override // X.InterfaceC2287771EZw
                public final boolean LJ() {
                    return false;
                }

                @Override // X.InterfaceC2287771EZw
                public final void LJIIIIZZ(float f, int i, int i2) {
                }

                @Override // X.InterfaceC2287771EZw
                public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
                    Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                }

                @Override // X.InterfaceC2287771EZw
                public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
                    Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                }

                @Override // X.InterfaceC2287771EZw
                public final void LJIILJJIL(C2287631EZi kernel, int i, int i2) {
                    Intrinsics.checkNotNullParameter(kernel, "kernel");
                }

                @Override // X.InterfaceC2287771EZw
                public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
                    Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                    return LivePhotoEditExperiments.DEFAULT;
                }

                @Override // X.InterfaceC2287771EZw
                public final void setPrimaryColors(int... colors) {
                    Intrinsics.checkNotNullParameter(colors, "colors");
                }

                @Override // X.InterfaceC2287771EZw
                public final View getView() {
                    return this.a;
                }

                @Override // X.InterfaceC2287771EZw
                public final C2287831Ea2 getSpinnerStyle() {
                    C2287831Ea2 Translate = C2287831Ea2.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
                    return Translate;
                }

                /* JADX WARN: Type inference failed for: r6v0, types: [X.05Ll, android.view.View, com.bytedance.ies.dmt.ui.widget.DmtStatusView] */
                {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                    ?? r6 = new DmtStatusView(fragmentActivity) { // from class: X.05Ll
                        @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
                        public final void reset() {
                            super.reset();
                        }

                        @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
                        public final void showLoading() {
                            super.showLoading();
                        }

                        @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.mix1.PocketRefreshHeader$Companion$createStatusView$statusView$1", "com_ss_android_ugc_aweme_modules_videoInfo_mix_PocketRefreshHeader$Companion$createStatusView$statusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, new RecyclerView.LayoutParams(-1, (int) UIUtils.dip2Px(fragmentActivity, 60.0f)));
                    View viewInflate = LayoutInflater.from(fragmentActivity).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView = (TextView) viewInflate;
                    textView.setGravity(17);
                    View viewInflate2 = LayoutInflater.from(fragmentActivity).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView2 = (TextView) viewInflate2;
                    textView2.setText(R.string.load_status_click_retry);
                    textView2.setGravity(17);
                    DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(fragmentActivity);
                    builderCreateDefaultBuilder.setEmptyView(textView);
                    builderCreateDefaultBuilder.setErrorView(textView2);
                    r6.setBuilder(builderCreateDefaultBuilder);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: X.04h7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1207004h7.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1207004h7 viewOnClickListenerC1207004h7, View view) {
                            String simpleName;
                            viewOnClickListenerC1207004h7.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1207004h7.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.mix1.PocketRefreshHeader$Companion$createStatusView$1", "com_ss_android_ugc_aweme_modules_videoInfo_mix_PocketRefreshHeader$Companion$createStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    this.a = r6;
                }

                @Override // X.InterfaceC2287841Ea3
                public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
                    Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                    Intrinsics.checkNotNullParameter(oldState, "oldState");
                    Intrinsics.checkNotNullParameter(newState, "newState");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStateChanged: old:");
                    sb.append(oldState);
                    sb.append(",new:");
                    sb.append(newState);
                    CrashlyticsWrapper.log(4, "PocketRefreshHeader", StringBuilderCache.release(sb));
                    int i = C618720O8l.LIZ[newState.ordinal()];
                    if (i != 1 && i != 2 && i != 3) {
                        return;
                    }
                    showLoading();
                }
            });
            pocketRefreshLayout2.H0 = new OnRefreshListener(this) { // from class: X.0LlW
                public final /* synthetic */ AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<Object>> a;

                {
                    this.a = this;
                }

                @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                public final void onRefresh(RefreshLayout it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!NetworkUtils.isNetworkAvailable(((MixListComponent) this.a).g)) {
                        DmtToast.makeNegativeToast(((MixListComponent) this.a).g, R.string.network_unavailable).show();
                        PocketRefreshLayout pocketRefreshLayout3 = this.a.a;
                        if (pocketRefreshLayout3 != null) {
                            pocketRefreshLayout3.setRefreshing(false);
                            return;
                        }
                        return;
                    }
                    this.a.LIZJ().sl1(null);
                }
            };
        }
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        MixListComponent mixListComponent = (MixListComponent) this;
        LIZJ().ol1().observe(mixListComponent.g, new C510260Jsz(new ALambdaS897S0100000_13(this, (AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<Object>>) 589)));
        BaseDataFlowViewModel<T, FlowAwemeSet>.a aVar = LIZJ().f10126t;
        BaseDataFlowViewModel.this.c.observe(mixListComponent.g, new C510260Jsz(new ALambdaS897S0100000_13(this, (AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<Object>>) 590)));
        BaseDataFlowViewModel.this.j.observe(mixListComponent.g, new C510260Jsz(new ALambdaS897S0100000_13(this, (AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<Object>>) 591)));
        BaseDataFlowViewModel.this.g.observe(mixListComponent.g, new C510260Jsz(new ALambdaS897S0100000_13(this, (AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<Object>>) 592)));
        BaseDataFlowViewModel.this.i.observe(mixListComponent.g, new C510260Jsz(new ALambdaS897S0100000_13(this, (AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<Object>>) 593)));
        BaseDataFlowViewModel.this.f.observe(mixListComponent.g, new C510260Jsz(new ALambdaS897S0100000_13(this, (AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<Object>>) 594)));
        BaseDataFlowViewModel.this.e.observe(mixListComponent.g, new C510260Jsz(new ALambdaS897S0100000_13(this, (AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<Object>>) 595)));
    }
}
