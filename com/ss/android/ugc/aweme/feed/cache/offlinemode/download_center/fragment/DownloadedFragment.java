package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment;

import X.C08WL;
import X.C0XNL;
import X.C1240950iHy;
import X.C1455405g5;
import X.C1499605nD;
import X.C1501905na;
import X.C1510505oy;
import X.C1699130uCy;
import X.C21620319cc;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS390S0100000_2;
import Y.AContinuationS658S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadedAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes23.dex */
public final class DownloadedFragment extends BaseFragment implements InterfaceC1512505pI {
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 250));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 251));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 253));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 252));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 247));
    public final Map<String, Aweme> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final List<C1455405g5> f9810m = new ArrayList();
    public boolean n;

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/cache/offlinemode/download_center/fragment/DownloadedFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DownloadedFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment
    public final int layoutResId() {
        return R.layout.__res_0x7f0d0963;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final TextView wV() {
        return (TextView) this.k.getValue();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        final DownloadedAdapter downloadedAdapter;
        this.n = true;
        RecyclerView recyclerViewUV = uV();
        RecyclerView.Adapter adapter = null;
        if (recyclerViewUV != null) {
            adapter = recyclerViewUV.getAdapter();
        }
        if ((adapter instanceof DownloadedAdapter) && (downloadedAdapter = (DownloadedAdapter) adapter) != null) {
            RecyclerView recyclerViewUV2 = uV();
            if (recyclerViewUV2 != null && !recyclerViewUV2.isComputingLayout()) {
                List listSubList = ((ArrayList) this.f9810m).subList(0, RangesKt___RangesKt.coerceAtMost(downloadedAdapter.getBasicItemCount() + 10, ((ArrayList) this.f9810m).size()));
                if (true ^ listSubList.isEmpty()) {
                    downloadedAdapter.LLLLLZL(new CopyOnWriteArrayList(listSubList), AFLambdaS415S0000000_2.get$arr$(23));
                } else {
                    C1240950iHy.LIZIZ.LIZJ("loadMore subList is empty");
                }
                this.n = false;
                return;
            }
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment.loadMore.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List listSubList2 = ((ArrayList) DownloadedFragment.this.f9810m).subList(0, RangesKt___RangesKt.coerceAtMost(downloadedAdapter.getBasicItemCount() + 10, ((ArrayList) DownloadedFragment.this.f9810m).size()));
                    if (!listSubList2.isEmpty()) {
                        downloadedAdapter.LLLLLZL(new CopyOnWriteArrayList(listSubList2), AFLambdaS415S0000000_2.get$arr$(24));
                    } else {
                        C1240950iHy.LIZIZ.LIZJ("loadMore subList is empty");
                    }
                    DownloadedFragment.this.n = false;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment
    public final void initView() {
        String str;
        String strRelease;
        String strRelease2;
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            View view = (View) this.g.getValue();
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
                t2 = Unit.INSTANCE;
            } else {
                t2 = 0;
            }
            callResult.value = t2;
        }
        callScope.getCallResult();
        View view2 = (View) this.g.getValue();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2054));
        }
        View view3 = (View) this.g.getValue();
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            int i = C08WL.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        layoutParams.height = C1501905na.LIZIZ(MathKt__MathJVMKt.roundToInt(83.94999999999999d));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    layoutParams.height = C1501905na.LIZIZ(MathKt__MathJVMKt.roundToInt(78.11d));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                }
            } else {
                layoutParams.height = C1501905na.LIZIZ(73);
            }
        }
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            str = "推荐";
        } else {
            str = "高热";
        }
        TextView textView = (TextView) this.h.getValue();
        if (textView != null) {
            if (OfflineKevaUtils.LJII()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("缓存更多");
                sb.append(str);
                sb.append("视频");
                strRelease2 = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("已缓存的");
                sb2.append(str);
                sb2.append("视频");
                strRelease2 = StringBuilderCache.release(sb2);
            }
            textView.setText(strRelease2);
        }
        TextView textView2 = (TextView) this.j.getValue();
        if (textView2 != null) {
            if (OfflineKevaUtils.LJII()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("缓存更多");
                sb3.append(str);
                sb3.append("视频，离线正常刷抖音");
                strRelease = StringBuilderCache.release(sb3);
            } else {
                strRelease = "不耗流量看视频，离线正常刷抖音";
            }
            textView2.setText(strRelease);
        }
        TextView textViewWV = wV();
        if (textViewWV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewWV, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment.initView.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, AnonymousClass4.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view4) {
                    anonymousClass4.getClass();
                    Context context = view4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                    duxAlertDialogBuilder.autoDismiss(true);
                    duxAlertDialogBuilder.title("确认清除所有我缓存的视频");
                    duxAlertDialogBuilder.message("");
                    duxAlertDialogBuilder.forceHideCloseIcon(true);
                    duxAlertDialogBuilder.horizontalButton();
                    duxAlertDialogBuilder.positiveButton("确认", new ALambdaS939S0100000_2(DownloadedFragment.this, 38));
                    duxAlertDialogBuilder.negativeButton("取消", AFLambdaS415S0000000_2.get$arr$(22));
                    duxAlertDialogBuilder.show();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + anonymousClass4.toString() + ',' + view4.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.fra.DownloadedFragment$initView$4", "com_ss_android_ugc_aweme_feed_cache_offlinemode_download_center_fragment_DownloadedFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText("暂无我缓存的内容");
        titleView.setPadding(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams2 = titleView.getLayoutParams();
        if (layoutParams2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleView, marginLayoutParams);
            ViewExtensionsKt.makeGone(duxVacantView.getDescView());
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            duxVacantView.disableAutoFitImageSize();
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), R.drawable.__res_0x7f083473));
            duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                ViewGroup.LayoutParams layoutParams3 = statusView.getLayoutParams();
                if (layoutParams3 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    Context context2 = getContext();
                    if (context2 != null) {
                        AhaUtil.Companion.getClass();
                        marginLayoutParams2.height = UIUtils.getScreenHeight(context2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(statusView, marginLayoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
                builderCreateDefaultBuilder.setEmptyView(duxVacantView);
                statusView2.setBuilder(builderCreateDefaultBuilder);
            }
            DmtStatusView statusView3 = getStatusView();
            if (statusView3 != null) {
                statusView3.showLoading();
            }
            initRecyclerView();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDownloadStateEvent(C1510505oy event) {
        RecyclerView.Adapter adapter;
        BaseAdapter baseAdapter;
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 5) {
            TextView textViewWV = wV();
            if (textViewWV != null) {
                ViewExtensionsKt.LJIIIIZZ(textViewWV);
            }
            RecyclerView recyclerViewUV = uV();
            if (recyclerViewUV != null) {
                adapter = recyclerViewUV.getAdapter();
            } else {
                adapter = null;
            }
            if ((adapter instanceof DownloadedAdapter) && (baseAdapter = (BaseAdapter) adapter) != null) {
                Aweme aweme2 = event.LIZ;
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                boolean zLJIJJ = OfflineActiveDownloadManager.LJIJJ();
                if (C1699130uCy.LJIIIIZZ(aweme2)) {
                    if (!this.l.containsKey(aweme2.getMixId())) {
                        this.l.put(aweme2.getMixId(), aweme2);
                        C1455405g5 c1455405g5 = new C1455405g5(1, aweme2);
                        if (baseAdapter.mItems == null) {
                            baseAdapter.mItems = new CopyOnWriteArrayList();
                        }
                        baseAdapter.LLLLLZ(zLJIJJ ? 1 : 0, c1455405g5);
                        ((ArrayList) this.f9810m).add(zLJIJJ ? 1 : 0, c1455405g5);
                        DmtStatusView statusView = getStatusView();
                        if (statusView != null) {
                            ViewExtensionsKt.makeGone(statusView);
                            return;
                        }
                        return;
                    }
                    baseAdapter.notifyDataSetChanged();
                    return;
                }
                List<T> list = baseAdapter.mItems;
                Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
                boolean z = false;
                for (T t2 : list) {
                    Object obj = t2.LIZIZ;
                    if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, aweme2.getAid()) && t2.LIZ != 2) {
                        z = true;
                    }
                }
                if (z) {
                    return;
                }
                C1455405g5 c1455405g52 = new C1455405g5(0, aweme2);
                if (baseAdapter.mItems == null) {
                    baseAdapter.mItems = new CopyOnWriteArrayList();
                }
                baseAdapter.LLLLLZ(zLJIJJ ? 1 : 0, c1455405g52);
                ((ArrayList) this.f9810m).add(zLJIJJ ? 1 : 0, c1455405g52);
                DmtStatusView statusView2 = getStatusView();
                if (statusView2 == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(statusView2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ab, code lost:
    
        r3.mItems.remove(r1);
        r3.notifyItemRemoved(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b7, code lost:
    
        ((java.util.ArrayList) r7.f9810m).remove(0);
     */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDownloadCountChanged(X.C1500905nQ r8) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment.onDownloadCountChanged(X.05nQ):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        boolean z = C1499605nD.LIZ;
        if (z && (view2 = (View) this.f.getValue()) != null) {
            view2.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.05nO
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view3, int i, int i2, int i3, int i4) {
                    ViewGroup viewGroup;
                    if ((view3 instanceof NestedScrollView) && (viewGroup = (ViewGroup) view3) != null) {
                        if (i2 + viewGroup.getHeight() >= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0).getHeight() - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 112, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) {
                            DownloadedFragment downloadedFragment = this.LIZ;
                            if (!downloadedFragment.n) {
                                downloadedFragment.loadMore();
                            }
                        }
                    }
                }
            });
        }
        DownloadedAdapter downloadedAdapter = new DownloadedAdapter();
        downloadedAdapter.x = new ALambdaS833S0100000_2(this, 248);
        downloadedAdapter.setShowFooter(false);
        RecyclerView recyclerViewUV = uV();
        if (recyclerViewUV != null) {
            recyclerViewUV.setAdapter(downloadedAdapter);
        }
        ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 249);
        ALambdaS475S0200000_2 aLambdaS475S0200000_2 = new ALambdaS475S0200000_2(this, downloadedAdapter, 24);
        if (z) {
            Task.callInBackground(new ACallableS390S0100000_2((Function0) aLambdaS833S0100000_2, 3)).continueWith(new AContinuationS658S0100000_2((Function1) aLambdaS475S0200000_2, 5), Task.UI_THREAD_EXECUTOR);
        } else {
            Task.call(new ACallableS390S0100000_2((Function0) aLambdaS833S0100000_2, 3)).continueWith(new AContinuationS658S0100000_2((Function1) aLambdaS475S0200000_2, 5), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
