package com.ss.android.ugc.aweme.compliance.protection.teenintropage.episode;

import X.C0M08;
import X.C1308104xQ;
import X.C1320990kN4;
import X.C565330Lzc;
import X.C618680O8h;
import X.InterfaceC1659530tB6;
import X.InterfaceC564930Lyy;
import X.InterfaceC565710M0o;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS151S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedParam;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.episode.TeenEpisodeBottomDialogFragment;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class TeenEpisodeBottomDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C0M08 Companion = new Object() { // from class: X.0M08
    };
    public RecyclerView.Adapter<?> adapter;
    public final Observer<TeenAlbumInfo> albumInfoObserver = new AObjectS151S0100000_13(this, 16);
    public IDetailFeedContext<TeenAlbumDetailFeedParam> detailContext;
    public TeenAlbumDetailFeedParam feedParam;
    public FpsRecyclerView recyclerView;
    public SmartRefreshLayout refreshLayout;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/teenintropage/episode/TeenEpisodeBottomDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenEpisodeBottomDialogFragment";
    }

    private final void initDialogBehavior() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.059z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById;
                    int screenHeight = (int) (ScreenUtils.getScreenHeight(this.a.requireContext()) * 0.75d);
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
                        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                        layoutParams.height = screenHeight;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                        BottomSheetBehavior.from(viewFindViewById).setPeekHeight(screenHeight);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        FragmentActivity activity;
        InterfaceC565710M0o interfaceC565710M0oLIZIZ;
        super.onStart();
        IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext = this.detailContext;
        if (iDetailFeedContext != null && (interfaceC565710M0oLIZIZ = iDetailFeedContext.LIZIZ()) != null) {
            interfaceC565710M0oLIZIZ.LIZJ(false);
        }
        IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext2 = this.detailContext;
        if (iDetailFeedContext2 != null && (activity = iDetailFeedContext2.getActivity()) != null) {
            ((C1320990kN4) ViewModelProviders.of(activity).get(C1320990kN4.class)).d.observe(activity, this.albumInfoObserver);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        InterfaceC565710M0o interfaceC565710M0oLIZIZ;
        FragmentActivity activity;
        super.onStop();
        IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext = this.detailContext;
        if (iDetailFeedContext != null && (activity = iDetailFeedContext.getActivity()) != null) {
            ((C1320990kN4) ViewModelProviders.of(activity).get(C1320990kN4.class)).d.removeObserver(this.albumInfoObserver);
        }
        IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext2 = this.detailContext;
        if (iDetailFeedContext2 != null && (interfaceC565710M0oLIZIZ = iDetailFeedContext2.LIZIZ()) != null) {
            interfaceC565710M0oLIZIZ.LIZJ(true);
        }
    }

    private final void initDialogWindow() {
        Window window;
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                dialog2.setCanceledOnTouchOutside(true);
            }
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        List<Aweme> data;
        Aweme aweme;
        String aid;
        InterfaceC1659530tB6 feedContext;
        IFeedViewHolder currentViewHolderP;
        IDetailDataContext iDetailDataContextDataContext;
        DetailDataEvent detailDataEventCurrentData;
        super.onResume();
        IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext = this.detailContext;
        if (iDetailFeedContext != null && (iDetailDataContextDataContext = iDetailFeedContext.dataContext()) != null && (detailDataEventCurrentData = iDetailDataContextDataContext.currentData()) != null) {
            data = detailDataEventCurrentData.getData();
        } else {
            data = null;
        }
        IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext2 = this.detailContext;
        if (iDetailFeedContext2 != null && (feedContext = iDetailFeedContext2.getFeedContext()) != null && (currentViewHolderP = feedContext.getCurrentViewHolderP()) != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        final int i = -1;
        if (data != null) {
            Iterator<Aweme> it = data.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String aid2 = it.next().getAid();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        FpsRecyclerView fpsRecyclerView = this.recyclerView;
        if (fpsRecyclerView != null) {
            TimonTransmit.android_view_View_post(fpsRecyclerView, new Runnable() { // from class: X.0M0B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.scrollToAnchor(i);
                }
            });
        }
    }

    public final void init(IDetailFeedContext<TeenAlbumDetailFeedParam> detailContext) {
        Intrinsics.checkNotNullParameter(detailContext, "detailContext");
        this.detailContext = detailContext;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.detailContext == null) {
            ALog.w("TeenEpisodeBottomDialogFragment", "onCreate, detailContext is null, dismiss dialog");
            dismiss();
        }
    }

    public final void scrollToAnchor(int i) {
        RecyclerView.LayoutManager layoutManager;
        FpsRecyclerView fpsRecyclerView = this.recyclerView;
        if (fpsRecyclerView != null) {
            fpsRecyclerView.stopScroll();
        }
        FpsRecyclerView fpsRecyclerView2 = this.recyclerView;
        LinearLayoutManager linearLayoutManager = null;
        if (fpsRecyclerView2 != null) {
            layoutManager = fpsRecyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        }
        if (linearLayoutManager != null) {
            linearLayoutManager.setStackFromEnd(false);
        }
        int iMax = Math.max(i - 1, 0);
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(iMax, 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("move to index: ");
        sb.append(iMax);
        ALog.i("TeenEpisodeBottomDialogFragment", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        IDetailDataContext iDetailDataContextDataContext;
        MutableLiveData mutableLiveDataY0;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initDialogWindow();
        initDialogBehavior();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ahz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 409));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        final C1320990kN4 c1320990kN4 = (C1320990kN4) ViewModelProviders.of(fragmentActivityRequireActivity).get(C1320990kN4.class);
        FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.recyclerView = fpsRecyclerView;
        if (fpsRecyclerView != null) {
            fpsRecyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        }
        C565330Lzc c565330Lzc = new C565330Lzc(this, this.detailContext);
        this.adapter = c565330Lzc;
        FpsRecyclerView fpsRecyclerView2 = this.recyclerView;
        if (fpsRecyclerView2 != null) {
            fpsRecyclerView2.setAdapter(c565330Lzc);
        }
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        this.refreshLayout = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.K = true;
        }
        if (smartRefreshLayout != null) {
            SmartRefreshLayout smartRefreshLayout2 = this.refreshLayout;
            Intrinsics.checkNotNull(smartRefreshLayout2);
            Context context = smartRefreshLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            smartRefreshLayout.LJJIII(new C618680O8h(context), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        SmartRefreshLayout smartRefreshLayout3 = this.refreshLayout;
        if (smartRefreshLayout3 != null) {
            SmartRefreshLayout smartRefreshLayout4 = this.refreshLayout;
            Intrinsics.checkNotNull(smartRefreshLayout4);
            final Context context2 = smartRefreshLayout4.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            smartRefreshLayout3.LIZ(new InterfaceC564930Lyy(context2) { // from class: X.0hzT
                public final C1380005Ln a;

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

                /* JADX WARN: Type inference failed for: r6v0, types: [X.05Ln, android.view.View, com.bytedance.ies.dmt.ui.widget.DmtStatusView] */
                {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    ?? r6 = new DmtStatusView(context2) { // from class: X.05Ln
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee83.epi.PocketRefreshHeader$Companion$createStatusView$statusView$1", "com_ss_android_ugc_aweme_compliance_protection_teenintropage_episode_PocketRefreshHeader$Companion$createStatusView$statusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, new RecyclerView.LayoutParams(-1, (int) UIUtils.dip2Px(context2, 60.0f)));
                    View viewInflate = LayoutInflater.from(context2).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView = (TextView) viewInflate;
                    textView.setGravity(17);
                    View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView2 = (TextView) viewInflate2;
                    textView2.setText(R.string.load_status_click_retry);
                    textView2.setGravity(17);
                    DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context2);
                    builderCreateDefaultBuilder.setEmptyView(textView);
                    builderCreateDefaultBuilder.setErrorView(textView2);
                    r6.setBuilder(builderCreateDefaultBuilder);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: X.04gV
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1203204gV.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1203204gV viewOnClickListenerC1203204gV, View view2) {
                            String simpleName;
                            viewOnClickListenerC1203204gV.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1203204gV.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee83.epi.PocketRefreshHeader$Companion$createStatusView$1", "com_ss_android_ugc_aweme_compliance_protection_teenintropage_episode_PocketRefreshHeader$Companion$createStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
                    int i = C618710O8k.LIZ[newState.ordinal()];
                    if (i != 1 && i != 2 && i != 3) {
                        return;
                    }
                    showLoading();
                }
            });
        }
        SmartRefreshLayout smartRefreshLayout5 = this.refreshLayout;
        if (smartRefreshLayout5 != null) {
            smartRefreshLayout5.setNestedScrollingEnabled(false);
        }
        SmartRefreshLayout smartRefreshLayout6 = this.refreshLayout;
        if (smartRefreshLayout6 != null) {
            smartRefreshLayout6.setNestedScrollingEnabled(false);
        }
        IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext = this.detailContext;
        if (iDetailFeedContext != null && (iDetailDataContextDataContext = iDetailFeedContext.dataContext()) != null && (mutableLiveDataY0 = iDetailDataContextDataContext.y0()) != null) {
            mutableLiveDataY0.observe(fragmentActivityRequireActivity, new C1308104xQ(new ALambdaS897S0100000_13(this, 113)));
        }
        c1320990kN4.f.observe(requireActivity(), new C1308104xQ(new ALambdaS897S0100000_13(this, 114)));
        SmartRefreshLayout smartRefreshLayout7 = this.refreshLayout;
        if (smartRefreshLayout7 != null) {
            smartRefreshLayout7.H0 = new OnRefreshListener() { // from class: X.0M09
                @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                public final void onRefresh(RefreshLayout it) {
                    IDetailDataContext iDetailDataContextDataContext2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext2 = this.detailContext;
                    if (iDetailFeedContext2 != null && (iDetailDataContextDataContext2 = iDetailFeedContext2.dataContext()) != null) {
                        iDetailDataContextDataContext2.x0();
                    }
                    C1320990kN4 c1320990kN42 = c1320990kN4;
                    final TeenEpisodeBottomDialogFragment teenEpisodeBottomDialogFragment = this;
                    c1320990kN42.al1(new C1320950kN0<Aweme, Integer>() { // from class: X.0M0A
                        @Override // X.C1320950kN0, X.InterfaceC1315140kDd
                        public final void onError(Throwable th) {
                            SmartRefreshLayout smartRefreshLayout8 = teenEpisodeBottomDialogFragment.refreshLayout;
                            if (smartRefreshLayout8 != null) {
                                smartRefreshLayout8.finishRefresh();
                            }
                        }

                        @Override // X.C1320950kN0, X.InterfaceC1315140kDd
                        public final void LIZ(Object obj, List newData, boolean z) {
                            Intrinsics.checkNotNullParameter(newData, "newData");
                            SmartRefreshLayout smartRefreshLayout8 = teenEpisodeBottomDialogFragment.refreshLayout;
                            if (smartRefreshLayout8 != null) {
                                smartRefreshLayout8.finishRefresh();
                            }
                        }
                    });
                }
            };
            smartRefreshLayout7.LJJIFFI(new OnLoadMoreListener() { // from class: X.0kNA
                @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                public final void onLoadMore(RefreshLayout it) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(it, "it");
                    C1320990kN4 c1320990kN42 = c1320990kN4;
                    final TeenEpisodeBottomDialogFragment teenEpisodeBottomDialogFragment = this;
                    if (!c1320990kN42.bl1(new C1321080kND<Aweme, Integer>() { // from class: X.0kNB
                        @Override // X.C1321080kND, X.InterfaceC1315130kDc
                        public final void onError(Throwable th) {
                            ThreadUtils.runOnUiThread(new RunnableC1321090kNE(teenEpisodeBottomDialogFragment));
                        }

                        @Override // X.C1321080kND, X.InterfaceC1315130kDc
                        public final void LIZ(Object obj, List newData, boolean z2) {
                            Intrinsics.checkNotNullParameter(newData, "newData");
                            ThreadUtils.runOnUiThread(new RunnableC1321090kNE(teenEpisodeBottomDialogFragment));
                        }
                    })) {
                        SmartRefreshLayout smartRefreshLayout8 = this.refreshLayout;
                        if (smartRefreshLayout8 != null) {
                            smartRefreshLayout8.finishLoadMore();
                        }
                        SmartRefreshLayout smartRefreshLayout9 = this.refreshLayout;
                        if (smartRefreshLayout9 != null) {
                            C1320980kN3<Aweme, Integer> c1320980kN3 = c1320990kN4.g;
                            if (c1320980kN3 != null) {
                                z = c1320980kN3.LJFF;
                            } else {
                                z = false;
                            }
                            smartRefreshLayout9.LIZIZ(z);
                        }
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a53, viewGroup, false);
    }
}
