package com.ss.android.ugc.aweme.search.viewholder;

import X.C0Y11;
import X.C0Y3U;
import X.C0Y3W;
import X.C0YAG;
import X.C869640XxH;
import X.InterfaceC1971307h6;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class SearchBaseVideoViewHolder extends C0YAG {
    public a0 j;
    public Aweme k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C0Y3U f12153m;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final a0 l2() {
        return this.j;
    }

    public final SearchVideoView u2() {
        return (SearchVideoView) this.l.getValue();
    }

    @Override // X.C0YAG
    public final void s2() {
        super.s2();
        InterfaceC872040Y2t core = u2().getCore();
        if (core != null) {
            SearchMediaCenter.LIZ.LJIILJJIL(core);
        }
    }

    @Override // X.C0YAG
    public final void t2() {
        super.t2();
        InterfaceC872040Y2t core = u2().getCore();
        if (core != null) {
            SearchMediaCenter.LIZ.LJIJ(core);
        }
    }

    private final boolean v2() {
        SearchVideoDataProvider dataProvider;
        PlayStatusHelper playStatusHelper;
        int i;
        SearchVideoView searchVideoViewU2 = u2();
        if (searchVideoViewU2 != null && (dataProvider = searchVideoViewU2.getDataProvider()) != null && (playStatusHelper = (PlayStatusHelper) dataProvider.h.getValue()) != null && ((i = playStatusHelper.LIZ) == 1 || i == 2 || i == 4)) {
            return true;
        }
        return false;
    }

    public final void x2() throws Throwable {
        View view = this.itemView;
        if (view instanceof ViewGroup) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup viewGroup = (ViewGroup) view;
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d11a0, viewGroup, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.04jr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1224004jr.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1224004jr viewOnClickListenerC1224004jr, View view2) {
                    String simpleName;
                    viewOnClickListenerC1224004jr.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1224004jr.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vie.SearchBaseVideoViewHolder$showRecallView$1", "com_ss_android_ugc_aweme_search_viewholder_SearchBaseVideoViewHolder$showRecallView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.03Xc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                    layoutParams.width = viewGroup.getWidth();
                    layoutParams.height = viewGroup.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            });
            setIsRecyclable(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final void r2(a0 a0Var) {
        this.j = a0Var;
    }

    @Subscribe
    public final void recallVideo(C869640XxH event) throws Throwable {
        SearchVideoDataProvider dataProvider;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchVideoView searchVideoViewU2 = u2();
        String aid = null;
        if (searchVideoViewU2 != null && (dataProvider = searchVideoViewU2.getDataProvider()) != null && (aweme = dataProvider.d) != null) {
            aid = aweme.getAid();
        }
        if (Intrinsics.areEqual(aid, event.LIZ) && v2()) {
            x2();
        }
    }

    public final void w2(Set<String> set) throws Throwable {
        String aid;
        SearchVideoDataProvider dataProvider;
        Aweme aweme;
        SearchVideoDataProvider dataProvider2;
        Aweme aweme2;
        if (!CollectionUtils.isEmpty(set)) {
            SearchVideoView searchVideoViewU2 = u2();
            if (searchVideoViewU2 != null && (dataProvider2 = searchVideoViewU2.getDataProvider()) != null && (aweme2 = dataProvider2.d) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (CollectionsKt___CollectionsKt.contains(set, aid)) {
                if (v2()) {
                    LJIIIZ();
                    x2();
                }
                SearchVideoView searchVideoViewU22 = u2();
                if (searchVideoViewU22 != null && (dataProvider = searchVideoViewU22.getDataProvider()) != null && (aweme = dataProvider.d) != null) {
                    aweme.setSearchRecalled(true);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Y3U] */
    public SearchBaseVideoViewHolder(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = a0Var;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1014));
        ALambdaS244S0300000_21 aLambdaS244S0300000_21 = new ALambdaS244S0300000_21(this, interfaceC872300Y3t, c0y11, 21);
        C0Y3W c0y3w = new C0Y3W();
        aLambdaS244S0300000_21.invoke(c0y3w);
        this.i = c0y3w;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y3T
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                C0Y3U c0y3u = this.a.f12153m;
                feedRecallHelper.getClass();
                FeedRecallHelper.LJIIIZ(c0y3u);
                EventBusWrapper.unregister(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                SearchVideoDataProvider dataProvider;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchVideoView searchVideoViewU2 = this.a.u2();
                if (searchVideoViewU2 == null || (dataProvider = searchVideoViewU2.getDataProvider()) == null || (aweme = dataProvider.d) == null || !aweme.getSearchRecalled()) {
                    FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                    C0Y3U c0y3u = this.a.f12153m;
                    feedRecallHelper.getClass();
                    FeedRecallHelper.LJII(c0y3u);
                }
                EventBusWrapper.register(this.a);
            }
        });
        this.f12153m = new InterfaceC1971307h6() { // from class: X.0Y3U
            @Override // X.InterfaceC1971307h6
            public final void LLLLLJLJLL(Set<String> aidSet) throws Throwable {
                Intrinsics.checkNotNullParameter(aidSet, "aidSet");
                this.a.w2(aidSet);
            }
        };
    }
}
