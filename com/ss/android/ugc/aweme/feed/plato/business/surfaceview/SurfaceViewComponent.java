package com.ss.android.ugc.aweme.feed.plato.business.surfaceview;

import X.C13Y0;
import X.C1670540tSr;
import X.C1690690tzM;
import X.InterfaceC1659530tB6;
import X.InterfaceC8241033s;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.surfaceview.SurfaceViewComponent;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.lazy.MainPageTabSwitchEvent;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class SurfaceViewComponent extends AbsFeedComponent {
    public final String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C1670540tSr f9996m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SurfaceViewComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIL() {
        /*
            r4 = this;
            X.0tB6 r3 = r4.a
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            r1 = 0
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r3 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r3
            if (r3 == 0) goto L5e
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r2 = r3.getPrevViewHolderWithCache()
        Lf:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L24
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder r2 = (com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder) r2
            if (r2 == 0) goto L24
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r2.H0
            if (r0 == 0) goto L24
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r0.O6
            if (r2 == 0) goto L24
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.setValue(r0)
        L24:
            if (r3 == 0) goto L5b
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r2 = r3.getCurViewHolderWithCache()
        L2a:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder r2 = (com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder) r2
            if (r2 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r2.H0
            if (r0 == 0) goto L3f
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r0.O6
            if (r2 == 0) goto L3f
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.setValue(r0)
        L3f:
            if (r3 == 0) goto L45
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r3.getNextViewHolderWithCache()
        L45:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder r1 = (com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder) r1
            if (r1 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r1.H0
            if (r0 == 0) goto L5a
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.O6
            if (r1 == 0) goto L5a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        L5a:
            return
        L5b:
            r2 = r1
            goto L2a
        L5d:
            r3 = r1
        L5e:
            r2 = r1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.surfaceview.SurfaceViewComponent.LJLIL():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        boolean z;
        FragmentActivity activity;
        super.onDestroyView();
        try {
            String str = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroyView, fragment is null = ");
            boolean z2 = true;
            if (getFragment() != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", activity is null = ");
            Fragment fragment = getFragment();
            if (fragment == null || fragment.getActivity() == null) {
                z2 = false;
            }
            sb.append(z2);
            CrashlyticsWrapper.log(3, str, StringBuilderCache.release(sb));
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (activity = fragment2.getActivity()) != null) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(activity, this.f9996m);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sur11.sur12", "odesv", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.j;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDestroyView, exception is thrown, e = ");
            sb2.append(e);
            CrashlyticsWrapper.log(3, str2, StringBuilderCache.release(sb2));
        }
        if (PlayerSettingCenter.isTranslateSelectedSurfaceWhenSwitchTab()) {
            EventBusWrapper.unregister(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() {
        /*
            r4 = this;
            super.onPause()
            java.lang.String r2 = "SurfaceViewComponent.onPause"
            r1 = 3
            java.lang.String r0 = "SurfaceView"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            X.0tB6 r3 = r4.a
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            r1 = 0
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r3 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r3
            if (r3 == 0) goto L51
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r2 = r3.getPrevViewHolderWithCache()
        L1a:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder r2 = (com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder) r2
            if (r2 == 0) goto L27
            X.0t1S r0 = r2.j
            r0.LIZ()
        L27:
            if (r3 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r2 = r3.getCurViewHolderWithCache()
        L2d:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder r2 = (com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder) r2
            if (r2 == 0) goto L3a
            X.0t1S r0 = r2.j
            r0.LIZ()
        L3a:
            if (r3 == 0) goto L40
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r3.getNextViewHolderWithCache()
        L40:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder r1 = (com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder) r1
            if (r1 == 0) goto L4d
            X.0t1S r0 = r1.j
            r0.LIZ()
        L4d:
            return
        L4e:
            r2 = r1
            goto L2d
        L50:
            r3 = r1
        L51:
            r2 = r1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.surfaceview.SurfaceViewComponent.onPause():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r6 = this;
            super.onResume()
            androidx.fragment.app.FragmentActivity r0 = r6.LJJLIIJ()
            r5 = 0
            if (r0 == 0) goto L97
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L97
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            if (r0 == 0) goto L97
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L97
            r4 = 1
        L1d:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SurfaceViewComponent.onResume, activityVisible = "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = ", event type = "
            r2.append(r0)
            X.0tB6 r0 = r6.a
            r1 = 0
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
            if (r0 == 0) goto L95
            java.lang.String r0 = r0.getEventType()
        L3d:
            r2.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r2 = 3
            java.lang.String r0 = "SurfaceView"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0, r3)
            X.0tB6 r3 = r6.a
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r3 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r3
            if (r3 == 0) goto L93
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r2 = r3.getPrevViewHolderWithCache()
        L58:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder r2 = (com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder) r2
            if (r2 == 0) goto L65
            boolean r0 = r6.k
            r2.onPageResume(r0, r4)
        L65:
            if (r3 == 0) goto L90
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r2 = r3.getCurViewHolderWithCache()
        L6b:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder r2 = (com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder) r2
            if (r2 == 0) goto L78
            boolean r0 = r6.k
            r2.onPageResume(r0, r4)
        L78:
            if (r3 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r3.getNextViewHolderWithCache()
        L7e:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder r1 = (com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder) r1
            if (r1 == 0) goto L8b
            boolean r0 = r6.k
            r1.onPageResume(r0, r4)
        L8b:
            r6.k = r5
            r6.l = r5
            return
        L90:
            r2 = r1
            goto L6b
        L92:
            r3 = r1
        L93:
            r2 = r1
            goto L58
        L95:
            r0 = r1
            goto L3d
        L97:
            r4 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.surfaceview.SurfaceViewComponent.onResume():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tSr] */
    public SurfaceViewComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "SurfaceViewComponent";
        this.f9996m = new BroadcastReceiver() { // from class: X.0tSr
            public final String LIZ = MiPushCommandMessage.KEY_REASON;
            public final String LIZIZ = "recentapps";
            public final String LIZJ = "homekey";
            public final String LIZLLL = "fs_gesture";
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                String stringExtra;
                BaseListFragmentPanel baseListFragmentPanel;
                IFeedViewHolder curViewHolderWithCache;
                FeedItemFragmentVM feedVM;
                MutableLiveData<Boolean> mutableLiveData;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("android.intent.action.CLOSE_SYSTEM_DIALOGS", intent.getAction()) && (stringExtra = intent.getStringExtra(this.LIZ)) != null) {
                    if (Intrinsics.areEqual(stringExtra, this.LIZJ) || Intrinsics.areEqual(stringExtra, this.LIZIZ)) {
                        CrashlyticsWrapper.log(3, "SurfaceView", "SurfaceViewComponent.onReceive, Home key is pressed");
                        this.LJ.k = true;
                    }
                    if (this.LIZLLL.equals(stringExtra)) {
                        CrashlyticsWrapper.log(3, "SurfaceView", "SurfaceViewComponent.onReceive, XiaoMi GestureMode, Home key is pressed");
                        this.LJ.l = true;
                    }
                    SurfaceViewComponent surfaceViewComponent = this.LJ;
                    if (surfaceViewComponent.k || surfaceViewComponent.l) {
                        InterfaceC1659530tB6 interfaceC1659530tB6 = surfaceViewComponent.a;
                        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && (curViewHolderWithCache = baseListFragmentPanel.getCurViewHolderWithCache()) != null && (feedVM = curViewHolderWithCache.getFeedVM()) != null && (mutableLiveData = feedVM.Q6) != null) {
                            mutableLiveData.setValue(Boolean.TRUE);
                        }
                    }
                }
            }
        };
    }

    public static void LJLJI(IFeedViewHolder iFeedViewHolder) {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
        if (iFeedViewHolder == null) {
            return;
        }
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("SurfaceView", "SurfaceViewComponent.processOneHolderWhenScrollEnd");
        }
        if ((iFeedViewHolder instanceof VideoViewHolder) && (baseFeedPlayerViewLJIILIIL = (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) iFeedViewHolder).LJIILIIL()) != null && baseFeedPlayerViewLJIILIIL.LJIIL()) {
            baseFeedVideoViewHolder.LJJIII();
        }
    }

    public static void LJLJJLL(IFeedViewHolder iFeedViewHolder) {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
        if (iFeedViewHolder == null) {
            return;
        }
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("SurfaceView", "SurfaceViewComponent.processOneHolderWhenScrolling");
        }
        if ((iFeedViewHolder instanceof VideoViewHolder) && (baseFeedPlayerViewLJIILIIL = (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) iFeedViewHolder).LJIILIIL()) != null && baseFeedPlayerViewLJIILIIL.LJIIL()) {
            baseFeedVideoViewHolder.LJJIIJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrollStateChanged(int r4) {
        /*
            r3 = this;
            r3.p = r4
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze()
            if (r0 == 0) goto L34
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r1 != r0) goto L34
            if (r4 != 0) goto L34
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isSurfaceViewEnableNewScrolling()
            if (r0 == 0) goto L31
            X.0tB6 r2 = r3.a
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            r1 = 0
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r2 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r2
            if (r2 == 0) goto L36
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r2.getPrevViewHolderWithCache()
        L25:
            LJLJI(r0)
            if (r2 == 0) goto L2e
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r2.getNextViewHolderWithCache()
        L2e:
            LJLJI(r1)
        L31:
            r3.LJLIL()
        L34:
            return
        L35:
            r2 = r1
        L36:
            r0 = r1
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.surfaceview.SurfaceViewComponent.onPageScrollStateChanged(int):void");
    }

    public final void LJJZ(final VideoViewHolder videoViewHolder) {
        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL2;
        View videoView;
        FeedItemFragmentVM feedItemFragmentVM;
        MutableLiveData<Boolean> mutableLiveData;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<String> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM3;
        MutableLiveData<Boolean> mutableLiveData2;
        Surface surface;
        boolean zAreEqual = false;
        if (videoViewHolder != null && (baseFeedPlayerViewLJIILIIL = videoViewHolder.LJIILIIL()) != null && baseFeedPlayerViewLJIILIIL.LJIIL()) {
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAwayFromThisTab, invisible the surfaceview, surface = ");
                if (videoViewHolder != null) {
                    surface = videoViewHolder.getSurface();
                } else {
                    surface = null;
                }
                sb.append(C13Y0.LJ(surface));
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
            }
            if (videoViewHolder != null && (feedItemFragmentVM3 = videoViewHolder.H0) != null && (mutableLiveData2 = feedItemFragmentVM3.e6) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE);
            }
            if (zAreEqual) {
                if (videoViewHolder != null && (feedItemFragmentVM2 = videoViewHolder.H0) != null && (qLiveData = feedItemFragmentVM2.s5) != null) {
                    qLiveData.setValue("onAwayFromThisTab");
                }
                this.n = true;
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "SurfaceViewComponent_onAwayFromThisTab");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0t28
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL3;
                        View videoView2;
                        if (this.a.n) {
                            VideoViewHolder videoViewHolder2 = videoViewHolder;
                            if (videoViewHolder2 != null && (baseFeedPlayerViewLJIILIIL3 = videoViewHolder2.LJIILIIL()) != null && (videoView2 = baseFeedPlayerViewLJIILIIL3.getVideoView()) != null) {
                                videoView2.setVisibility(4);
                            }
                            this.a.n = false;
                        }
                    }
                }, PlayerSettingCenter.getDelayTimeWhenHideSurfaceViewAfterSwitchTab());
                if (PlayerSettingCenter.getPlayerSetSurfaceNullFirst() && PlayerSettingCenter.getDelayTimeWhenHideSurfaceViewAfterSwitchTab() > 0) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).setSurface(null);
                }
                if (videoViewHolder != null && (feedItemFragmentVM = videoViewHolder.H0) != null && (mutableLiveData = feedItemFragmentVM.P6) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (PlayerSettingCenter.getDelayTimeWhenHideOrShowUnselectedSurfaceViewAfterSwitchTab() == 0) {
                if (videoViewHolder == null || (baseFeedPlayerViewLJIILIIL2 = videoViewHolder.LJIILIIL()) == null || (videoView = baseFeedPlayerViewLJIILIIL2.getVideoView()) == null) {
                    return;
                }
                videoView.setVisibility(4);
                return;
            }
            TransmitHandler transmitHandler2 = new TransmitHandler();
            QmiHandler.setName2(transmitHandler2, "SurfaceViewComponent_onAwayFromThisTab");
            transmitHandler2.postDelayed(new Runnable() { // from class: X.0t29
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VideoViewHolder videoViewHolder2;
                    BaseFeedPlayerView baseFeedPlayerViewLJIILIIL3;
                    View videoView2;
                    if (!this.a.o && (videoViewHolder2 = videoViewHolder) != null && (baseFeedPlayerViewLJIILIIL3 = videoViewHolder2.LJIILIIL()) != null && (videoView2 = baseFeedPlayerViewLJIILIIL3.getVideoView()) != null) {
                        videoView2.setVisibility(4);
                    }
                }
            }, PlayerSettingCenter.getDelayTimeWhenHideOrShowUnselectedSurfaceViewAfterSwitchTab());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0090 A[PHI: r5
      0x0090: PHI (r5v1 android.view.View) = (r5v0 android.view.View), (r5v2 android.view.View), (r5v2 android.view.View) binds: [B:14:0x0034, B:43:0x0087, B:45:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder r8) {
        /*
            r7 = this;
            r1 = 1
            r6 = 0
            if (r8 == 0) goto Lba
            com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView r0 = r8.LJIILIIL()
            if (r0 == 0) goto Lba
            boolean r0 = r0.LJIIL()
            if (r0 != r1) goto Lba
            boolean r0 = com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ
            r5 = 0
            if (r0 == 0) goto L34
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onBackToThisTab, visible the surfaceview, surface = "
            r1.append(r0)
            if (r8 == 0) goto Lb7
            android.view.Surface r0 = r8.getSurface()
        L24:
            java.lang.String r0 = X.C13Y0.LJ(r0)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SurfaceView"
            com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZIZ(r0, r1)
        L34:
            if (r8 == 0) goto L90
            com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView r0 = r8.LJIILIIL()
            if (r0 == 0) goto L40
            android.view.View r5 = r0.getVideoView()
        L40:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r8.H0
            if (r0 == 0) goto L87
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e6
            if (r0 == 0) goto L87
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L87
            r7.n = r6
            if (r5 == 0) goto L61
            int r0 = r5.getVisibility()
            if (r0 == 0) goto L61
            r5.setVisibility(r6)
        L61:
            if (r8 == 0) goto L86
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r8.H0
            if (r0 == 0) goto L86
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e6
            if (r0 == 0) goto L86
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L86
            if (r8 == 0) goto L86
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r8.H0
            if (r0 == 0) goto L86
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.P6
            if (r1 == 0) goto L86
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        L86:
            return
        L87:
            if (r5 == 0) goto L90
            int r0 = r5.getVisibility()
            if (r0 != 0) goto L90
            goto L61
        L90:
            long r3 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getDelayTimeWhenHideOrShowUnselectedSurfaceViewAfterSwitchTab()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto La0
            if (r5 == 0) goto L61
            r5.setVisibility(r6)
            goto L61
        La0:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r3.<init>()
            java.lang.String r0 = "SurfaceViewComponent_onBackToThisTab"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r3, r0)
            X.0t2A r2 = new X.0t2A
            r2.<init>()
            long r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getDelayTimeWhenHideOrShowUnselectedSurfaceViewAfterSwitchTab()
            r3.postDelayed(r2, r0)
            goto L61
        Lb7:
            r0 = r5
            goto L24
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.surfaceview.SurfaceViewComponent.LJL(com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder):void");
    }

    @Subscribe
    public final void onTopTabChanged(MainPageTabSwitchEvent event) {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedViewHolder prevViewHolderWithCache;
        VideoViewHolder videoViewHolder;
        IFeedViewHolder curViewHolderWithCache;
        VideoViewHolder videoViewHolder2;
        InterfaceC8241033s nextViewHolderWithCache;
        IFeedViewHolder prevViewHolderWithCache2;
        VideoViewHolder videoViewHolder3;
        IFeedViewHolder curViewHolderWithCache2;
        VideoViewHolder videoViewHolder4;
        InterfaceC8241033s nextViewHolderWithCache2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (PlayerSettingCenter.isTranslateSelectedSurfaceWhenSwitchTab()) {
            CrashlyticsWrapper.log(3, "SurfaceView", "SurfaceViewComponent.onTopTabChanged");
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            VideoViewHolder videoViewHolder5 = null;
            if (interfaceC1659530tB6 instanceof BaseListFragmentPanel) {
                baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6;
            } else {
                baseListFragmentPanel = null;
            }
            int i = event.mFromFragmentHashCode;
            for (Fragment fragment = getFragment(); fragment != null; fragment = fragment.getParentFragment()) {
                if (fragment.hashCode() == i) {
                    this.o = false;
                    if (baseListFragmentPanel != null) {
                        prevViewHolderWithCache2 = baseListFragmentPanel.getPrevViewHolderWithCache();
                    } else {
                        prevViewHolderWithCache2 = null;
                    }
                    if (prevViewHolderWithCache2 instanceof VideoViewHolder) {
                        videoViewHolder3 = (VideoViewHolder) prevViewHolderWithCache2;
                    } else {
                        videoViewHolder3 = null;
                    }
                    LJJZ(videoViewHolder3);
                    if (baseListFragmentPanel != null) {
                        curViewHolderWithCache2 = baseListFragmentPanel.getCurViewHolderWithCache();
                    } else {
                        curViewHolderWithCache2 = null;
                    }
                    if (curViewHolderWithCache2 instanceof VideoViewHolder) {
                        videoViewHolder4 = (VideoViewHolder) curViewHolderWithCache2;
                    } else {
                        videoViewHolder4 = null;
                    }
                    LJJZ(videoViewHolder4);
                    if (baseListFragmentPanel != null) {
                        nextViewHolderWithCache2 = baseListFragmentPanel.getNextViewHolderWithCache();
                    } else {
                        nextViewHolderWithCache2 = null;
                    }
                    if (nextViewHolderWithCache2 instanceof VideoViewHolder) {
                        videoViewHolder5 = (VideoViewHolder) nextViewHolderWithCache2;
                    }
                    LJJZ(videoViewHolder5);
                    return;
                }
            }
            int i2 = event.mToFragmentHashCode;
            for (Fragment fragment2 = getFragment(); fragment2 != null; fragment2 = fragment2.getParentFragment()) {
                if (fragment2.hashCode() == i2) {
                    this.o = true;
                    if (baseListFragmentPanel != null) {
                        prevViewHolderWithCache = baseListFragmentPanel.getPrevViewHolderWithCache();
                    } else {
                        prevViewHolderWithCache = null;
                    }
                    if (prevViewHolderWithCache instanceof VideoViewHolder) {
                        videoViewHolder = (VideoViewHolder) prevViewHolderWithCache;
                    } else {
                        videoViewHolder = null;
                    }
                    LJL(videoViewHolder);
                    if (baseListFragmentPanel != null) {
                        curViewHolderWithCache = baseListFragmentPanel.getCurViewHolderWithCache();
                    } else {
                        curViewHolderWithCache = null;
                    }
                    if (curViewHolderWithCache instanceof VideoViewHolder) {
                        videoViewHolder2 = (VideoViewHolder) curViewHolderWithCache;
                    } else {
                        videoViewHolder2 = null;
                    }
                    LJL(videoViewHolder2);
                    if (baseListFragmentPanel != null) {
                        nextViewHolderWithCache = baseListFragmentPanel.getNextViewHolderWithCache();
                    } else {
                        nextViewHolderWithCache = null;
                    }
                    if (nextViewHolderWithCache instanceof VideoViewHolder) {
                        videoViewHolder5 = (VideoViewHolder) nextViewHolderWithCache;
                    }
                    LJL(videoViewHolder5);
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) throws Exception {
        FragmentActivity activity;
        if (getFragment() != null) {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            Fragment fragment = getFragment();
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(activity, this.f9996m, intentFilter);
            }
        }
        if (PlayerSettingCenter.isTranslateSelectedSurfaceWhenSwitchTab()) {
            EventBusWrapper.register(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(int r5, float r6, int r7) {
        /*
            r4 = this;
            r3 = 0
            if (r7 != 0) goto L3d
            int r1 = r4.p
            r0 = 1
            if (r1 == r0) goto L3d
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze()
            if (r0 == 0) goto L14
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r1 == r0) goto L37
        L14:
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isSurfaceViewEnableNewScrolling()
            if (r0 == 0) goto L34
            X.0tB6 r1 = r4.a
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r1 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r1
            if (r1 == 0) goto L3b
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getPrevViewHolderWithCache()
        L28:
            LJLJI(r0)
            if (r1 == 0) goto L31
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r3 = r1.getNextViewHolderWithCache()
        L31:
            LJLJI(r3)
        L34:
            r4.LJLIL()
        L37:
            r4.q = r7
            return
        L3a:
            r1 = r3
        L3b:
            r0 = r3
            goto L28
        L3d:
            int r0 = r4.q
            if (r0 != 0) goto L37
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isSurfaceViewEnableNewScrolling()
            if (r0 == 0) goto L37
            X.0tB6 r2 = r4.a
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r2 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r2
        L4f:
            float r1 = (float) r5
            float r1 = r1 + r6
            int r0 = r4.LJJLIL()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6f
            if (r2 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r2.getNextViewHolderWithCache()
        L60:
            LJLJJLL(r0)
        L63:
            if (r2 == 0) goto L69
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r3 = r2.getCurViewHolderWithCache()
        L69:
            LJLJJLL(r3)
            goto L37
        L6d:
            r0 = r3
            goto L60
        L6f:
            if (r2 == 0) goto L79
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r2.getPrevViewHolderWithCache()
        L75:
            LJLJJLL(r0)
            goto L63
        L79:
            r0 = r3
            goto L75
        L7b:
            r2 = r3
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.surfaceview.SurfaceViewComponent.onPageScrolled(int, float, int):void");
    }
}
