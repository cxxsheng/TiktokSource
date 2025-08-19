package com.ss.android.ugc.aweme.base.module.player.recall;

import X.C1181120gjT;
import X.C865370XqO;
import X.C866190Xri;
import X.C866200Xrj;
import X.InterfaceC1971307h6;
import Y.AObjectS159S0100000_21;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.base.module.player.recall.RecallPresenter;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class RecallPresenter extends SearchBasePresenter {
    public ViewGroup j;
    public final C866190Xri i = new InterfaceC1971307h6() { // from class: X.0Xri
        @Override // X.InterfaceC1971307h6
        public final void LLLLLJLJLL(Set<String> aidSet) throws Throwable {
            String aid;
            C0YWY c0ywy;
            SearchVideoPlayer searchVideoPlayer;
            PlayStatusHelper playStatusHelper;
            int i;
            QLiveData<Unit> qLiveData;
            Intrinsics.checkNotNullParameter(aidSet, "aidSet");
            RecallPresenter recallPresenter = this.a;
            recallPresenter.getClass();
            if (recallPresenter.getAweme() != null && !CollectionUtils.isEmpty(aidSet)) {
                Aweme aweme = recallPresenter.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (CollectionsKt___CollectionsKt.contains(aidSet, aid)) {
                    SearchVideoPlayer searchVideoPlayer2 = (SearchVideoPlayer) recallPresenter.k.getValue();
                    if (searchVideoPlayer2 != null) {
                        c0ywy = searchVideoPlayer2.LJI;
                    } else {
                        c0ywy = null;
                    }
                    if (c0ywy != null && (searchVideoPlayer = (SearchVideoPlayer) recallPresenter.k.getValue()) != null && (playStatusHelper = searchVideoPlayer.LJII) != null && ((i = playStatusHelper.LIZ) == 1 || i == 2 || i == 4)) {
                        C865370XqO c865370XqOU = recallPresenter.U();
                        if (c865370XqOU != null && (qLiveData = c865370XqOU.x) != null) {
                            qLiveData.setValue(null);
                        }
                        recallPresenter.d0();
                    }
                    Aweme aweme2 = recallPresenter.getAweme();
                    if (aweme2 != null) {
                        aweme2.setSearchRecalled(true);
                    }
                }
            }
        }
    };
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 113));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 114));

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8648m = new AObjectS159S0100000_21(this, 107);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        C866190Xri c866190Xri = this.i;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJIIIZ(c866190Xri);
    }

    public final C866200Xrj c0() {
        return (C866200Xrj) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<Boolean> qLiveData;
        super.X();
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.C) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.f8648m);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        Aweme aweme;
        Aweme aweme2;
        if (getAweme() != null && (aweme = getAweme()) != null && aweme.getSearchRecalled() && (aweme2 = getAweme()) != null) {
            aweme2.setAwemeType(-1);
        }
        if (getAweme() != null) {
            Aweme aweme3 = getAweme();
            if (aweme3 != null && aweme3.getSearchRecalled()) {
                return;
            }
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            C866190Xri c866190Xri = this.i;
            feedRecallHelper.getClass();
            FeedRecallHelper.LJII(c866190Xri);
        }
    }

    public final void d0() throws Throwable {
        SearchCardParams searchCardParams;
        Boolean boolValueOf;
        ViewGroup viewGroup = this.j;
        if (viewGroup == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ofj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            return;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d11a1, this.j, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.04fj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1198404fj.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1198404fj viewOnClickListenerC1198404fj, View view) {
                String simpleName;
                viewOnClickListenerC1198404fj.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1198404fj.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.recall.RecallPresenter$showRecallVideoView$1", "com_ss_android_ugc_aweme_base_module_player_recall_RecallPresenter$showRecallVideoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ViewGroup viewGroup2 = this.j;
        if (viewGroup2 != null) {
            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0Nxi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width;
                    int height;
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                    ViewGroup viewGroup3 = this.j;
                    if (viewGroup3 != null) {
                        width = viewGroup3.getWidth();
                    } else {
                        width = 0;
                    }
                    layoutParams.width = width;
                    ViewGroup viewGroup4 = this.j;
                    if (viewGroup4 != null) {
                        height = viewGroup4.getHeight();
                    } else {
                        height = 0;
                    }
                    layoutParams.height = height;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                    ViewGroup viewGroup5 = this.j;
                    if (viewGroup5 != null) {
                        viewGroup5.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    RecallPresenter recallPresenter = this;
                    View viewRootView = recallPresenter.getQContext().getUiManager().rootView();
                    recallPresenter.getClass();
                    if (viewRootView != null && (viewRootView instanceof ViewGroup)) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(viewRootView);
                        while (!linkedList.isEmpty()) {
                            ViewGroup viewGroup6 = (ViewGroup) linkedList.removeFirst();
                            if (viewGroup6 != null) {
                                int childCount = viewGroup6.getChildCount();
                                for (int i = 0; i < childCount; i++) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup6, i);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setClickable(false);
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setEnabled(false);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                                            linkedList.addLast(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
        if ((!SearchIterationCodeSettings.LIZIZ("fix_recall_splayer")) && (searchCardParams = this.h) != null && searchCardParams.k) {
            String str = this.a;
            Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[showRecallVideoView] set showRecall:true current:");
            C866200Xrj c866200XrjC0 = c0();
            Integer numValueOf = null;
            if (c866200XrjC0 != null) {
                boolValueOf = Boolean.valueOf(c866200XrjC0.b);
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(" sPlayerVM:");
            C866200Xrj c866200XrjC02 = c0();
            if (c866200XrjC02 != null) {
                numValueOf = Integer.valueOf(c866200XrjC02.hashCode());
            }
            sb.append(numValueOf);
            C1181120gjT.LIZLLL(str, StringBuilderCache.release(sb));
            C866200Xrj c866200XrjC03 = c0();
            if (c866200XrjC03 != null) {
                c866200XrjC03.b = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) throws Throwable {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        this.j = (ViewGroup) getQuery().findViewByIdFromParent(R.id.lk0);
        Aweme aweme = model.f8617m;
        if (aweme != null && aweme.getSearchRecalled()) {
            d0();
            return;
        }
        View viewRootView = getQContext().getUiManager().rootView();
        Intrinsics.checkNotNull(viewRootView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.ofj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hideRecallVideoView] set showRecall:false current:");
        C866200Xrj c866200XrjC0 = c0();
        Integer numValueOf = null;
        if (c866200XrjC0 != null) {
            boolValueOf = Boolean.valueOf(c866200XrjC0.b);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" sPlayerVM:");
        C866200Xrj c866200XrjC02 = c0();
        if (c866200XrjC02 != null) {
            numValueOf = Integer.valueOf(c866200XrjC02.hashCode());
        }
        sb.append(numValueOf);
        C1181120gjT.LIZLLL(str, StringBuilderCache.release(sb));
        C866200Xrj c866200XrjC03 = c0();
        if (c866200XrjC03 == null) {
            return;
        }
        c866200XrjC03.b = false;
    }
}
