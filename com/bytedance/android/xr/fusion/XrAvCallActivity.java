package com.bytedance.android.xr.fusion;

import X.ActivityC1394580mHl;
import X.C1254810ieK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1811210x7k;
import X.C1814570xDA;
import X.C1814720xDP;
import X.C1817880xIV;
import X.C1822560xQ3;
import X.C1822580xQ5;
import X.C1822620xQ9;
import X.C2234501CQz;
import X.InterfaceC1822590xQ6;
import X.InterfaceC19404810p9;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.impl.preload.XrtcPreloadHelper;
import com.bytedance.android.xr.impl.view.XrtcViewScene;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.SwipeBackHelper;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.android.xrsdk.api.host.monitor.IXrMonitorApi;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrtc.host.monitor.XrMonitorImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.rocket.android.rtc.ui.util.XrPrecompileViewUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class XrAvCallActivity extends ActivityC1394580mHl implements InterfaceC19404810p9, IActivityResult {
    public InterfaceC1822590xQ6 a;
    public InterfaceC1822590xQ6 b;
    public ActivityResultListener c;
    public SwipeBackHelper d;
    public final XrAvCallActivity$xrFeedShareEventCallback$1 e;

    @Override // X.InterfaceC19404810p9
    public final boolean F0() {
        return true;
    }

    @Override // X.InterfaceC19404810p9
    public final boolean I3() {
        return false;
    }

    @Override // X.InterfaceC19404810p9
    public final boolean K3() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMultiVoipLeave(C1811210x7k event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    static {
        new Object() { // from class: X.0xKT
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.xr.fusion.XrAvCallActivity$xrFeedShareEventCallback$1] */
    public XrAvCallActivity() {
        final WeakReference weakReference = new WeakReference(this);
        this.e = new XrBaseFeedShareEventCallback(weakReference) { // from class: com.bytedance.android.xr.fusion.XrAvCallActivity$xrFeedShareEventCallback$1
            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onRequestLandscape() {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onRequestLandscape();
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final View getGameListView() {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    return iXrFeedShareEventCallbackLJJ.getGameListView();
                }
                return null;
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final View getMicrophoneViewExternal() {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    return iXrFeedShareEventCallbackLJJ.getMicrophoneViewExternal();
                }
                return null;
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedShareFinish() {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onFeedShareFinish", 1);
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onFeedShareFinish();
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedShareVideoPause() {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onFeedShareVideoPause", 1);
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onFeedShareVideoPause();
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onVideoFirstFrameShow() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onVideoFirstFrameShow", 1);
                C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36(this.c, 117));
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onClickStartFeedShare(Object obj) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onClickStartFeedShare(obj);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public void onEnterCleanModeEvent(boolean z) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onEnterCleanModeEvent(z);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedShareFragmentDestroy(Fragment fragment) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onFeedShareFragmentDestroy currentDestroyFragment", 1);
                super.onFeedShareFragmentDestroy(fragment);
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onRequestPortrait(Function0<Unit> function0) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onRequestPortrait(function0);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onSwitchPanel(boolean z) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onSwitchPanel(z);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void switchToFloat(String str) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.switchToFloat(str);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void updatePinchMode(boolean z) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.updatePinchMode(z);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void updateTextureViewVisible(boolean z) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.updateTextureViewVisible(z);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback
            public final void LIZ(Fragment fragment) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null) {
                    iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ();
                } else {
                    iXrFeedShareEventCallbackLJJ = null;
                }
                Intrinsics.checkNotNull(iXrFeedShareEventCallbackLJJ, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback");
                ((XrBaseFeedShareEventCallback) iXrFeedShareEventCallbackLJJ).LIZ(fragment);
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedShareDebugInfoShow(String debugInfo) {
                Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
                C1822620xQ9.LIZLLL(new ALambdaS212S1100000_36(this.c, debugInfo, 11));
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedShareFragmentInit(Fragment fragment) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onFeedShareFragmentInit currentAttachFragment ", 1);
                C1814720xDP.LIZ().LIZLLL();
                super.onFeedShareFragmentInit(fragment);
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedShareFragmentShowInvisible(Fragment fragment) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onFeedShareFragmentShowInvisible", 1);
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onFeedShareFragmentShowInvisible(fragment);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback
            public final void LIZIZ(Fragment fragment) {
                XrBaseFeedShareEventCallback xrBaseFeedShareEventCallback;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ = null;
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "doRealFeedShareFragmentInit isToFeedShareOnCreat", 1);
                FragmentTransaction fragmentTransactionBeginTransaction = this.c.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.d1q, fragment);
                fragmentTransactionBeginTransaction.show(fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null) {
                    iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ();
                }
                if ((iXrFeedShareEventCallbackLJJ instanceof XrBaseFeedShareEventCallback) && (xrBaseFeedShareEventCallback = (XrBaseFeedShareEventCallback) iXrFeedShareEventCallbackLJJ) != null) {
                    xrBaseFeedShareEventCallback.LIZIZ(fragment);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onApplyFeedShareResult(boolean z) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onApplyFeedShareResult isSuccess: ");
                sb.append(z);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "FusionAvCallActivityTag", StringBuilderCache.release(sb), 1);
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onApplyFeedShareResult(z);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedVideoTypeChange(boolean z) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFeedVideoTypeChange, isRecommendFeed=");
                sb.append(z);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "FusionAvCallActivityTag", StringBuilderCache.release(sb), 1);
                C1822620xQ9.LIZLLL(new ALambdaS147S0110000_36(this.c, z, 12));
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onInitRoomABAbility(FeedShareRoomABInfo roomABInfo) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                Intrinsics.checkNotNullParameter(roomABInfo, "roomABInfo");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInitRoomABAbility ");
                sb.append(roomABInfo);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "FusionAvCallActivityTag", StringBuilderCache.release(sb), 1);
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onInitRoomABAbility(roomABInfo);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onScreenUserChange(long j) {
                boolean z;
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onScreenUserChange fromUid = ");
                sb.append(j);
                sb.append(", isCurrentUserScreen = ");
                if (j == XrUserManager.LIZJ()) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "FusionAvCallActivityTag", StringBuilderCache.release(sb), 1);
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onScreenUserChange(j);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onActivityInfoChanged(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onActivityInfoChanged(xrTogetherFeedActivityInfo, xrTogetherFeedActivityCallback);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onCurrentSelectPageChanged(String str, HashMap<String, String> map) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onCurrentSelectPageChanged(str, map);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedShareFragmentShow(Fragment fragment, boolean z, Function0<Unit> function0) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onFeedShareFragmentShow", 1);
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onFeedShareFragmentShow(fragment, z, function0);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFirstInsertAwemeGet(String aid, String ownerUid, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                Intrinsics.checkNotNullParameter(aid, "aid");
                Intrinsics.checkNotNullParameter(ownerUid, "ownerUid");
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onFirstInsertAwemeGet(aid, ownerUid, xrTogetherFeedActivityCallback);
                }
            }

            @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
            public final void onFeedShareFragmentHide(Fragment fragment, boolean z, boolean z2, Function0<Unit> function0) {
                IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onFeedShareFragmentHide", 1);
                InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.c.a;
                if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
                    iXrFeedShareEventCallbackLJJ.onFeedShareFragmentHide(fragment, z, z2, function0);
                }
            }
        };
    }

    @Override // android.app.Activity
    public final void finish() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "finish activity", 1);
        super.finish();
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if (interfaceC1822590xQ6 != null) {
            interfaceC1822590xQ6.finish();
        }
        XrEnvImpl.LIZ.checkInviteActivityFinished();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onBackPressed,", 1);
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if (interfaceC1822590xQ6 != null) {
            interfaceC1822590xQ6.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        AvCallViewDelegate avCallViewDelegate;
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if ((interfaceC1822590xQ6 instanceof AvCallViewDelegate) && (avCallViewDelegate = (AvCallViewDelegate) interfaceC1822590xQ6) != null && avCallViewDelegate.s) {
            overridePendingTransition(0, 0);
        }
        InterfaceC1822590xQ6 interfaceC1822590xQ62 = this.a;
        if (interfaceC1822590xQ62 != null) {
            interfaceC1822590xQ62.onPause();
        }
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if (interfaceC1822590xQ6 != null) {
            interfaceC1822590xQ6.onResume();
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLJLILLLLZIIL();
        }
    }

    public final InterfaceC1822590xQ6 X3() {
        String stringExtra = getIntent().getStringExtra("kefu_call_uuid_v2");
        if (IMExtensionsKt.isNonNullOrEmpty(stringExtra)) {
            AwemeCallExtraParam.CustomerCallParams customerCallParams = (AwemeCallExtraParam.CustomerCallParams) ((LinkedHashMap) C1817880xIV.d).get(stringExtra);
            if (customerCallParams != null) {
                boolean booleanExtra = getIntent().getBooleanExtra("kefu_call_reload_v2", false);
                View viewFindViewById = findViewById(R.id.root_view);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return new AvCallViewDelegateKefuV2(this, (FrameLayout) viewFindViewById, customerCallParams, booleanExtra);
            }
            finish();
        }
        View viewFindViewById2 = findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        return new AvCallViewDelegate(this, (FrameLayout) viewFindViewById2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "xrAvCallActivity onDestroy", 1);
        try {
            this.d = null;
            XrUserManager.LIZ.clear();
            ((LinkedHashMap) XrUserManager.LIZJ).clear();
            XrPrecompileViewUtil.LIZ.getClass();
            C2234501CQz.LIZ = null;
            getLifecycle().removeObserver(XrtcPreloadHelper.a);
            InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
            if (interfaceC1822590xQ6 != null) {
                interfaceC1822590xQ6.onDestroy();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.xra1", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
        super.onDestroy();
        try {
            C1814570xDA.LIZJ("XrCrashUploadHelper", "onAvCallPageDestroy");
            IXrMonitorApi iXrMonitorApiLIZ = XrMonitorImpl.LIZ();
            if (iXrMonitorApiLIZ != null) {
                iXrMonitorApiLIZ.addNpthTags(MapsKt__MapsJVMKt.mapOf(new Pair("xrtc_activity", "0")));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.ut.xrc2", "oavcalpagdes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.ActivityC1394580mHl, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if (interfaceC1822590xQ6 != null) {
            interfaceC1822590xQ6.onStop();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.fus.xra1", "com_bytedance_android_xr_fusion_XrAvCallActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.x.fus.xra1", "com_bytedance_android_xr_fusion_XrAvCallActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivityTag", "onRestoreInstanceState", 1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(C1822580xQ5.LIZ(XrPageZoomLargeExp.LIZIZ(this), R.layout.__res_0x7f0d4518, XrtcViewScene.VOIP_ACTIIVTY));
        C1254810ieK.LIZ(this, getWindow().getDecorView());
    }

    public final void W3(boolean z) {
        super.onWindowFocusChanged(z);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChanged. hasFocus=");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FusionAvCallActivityTag", StringBuilderCache.release(sb), 1);
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if (interfaceC1822590xQ6 != null) {
            interfaceC1822590xQ6.onWindowFocusChanged(z);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
            if (interfaceC1822590xQ6 != null) {
                interfaceC1822590xQ6.dispatchTouchEvent(ev);
            }
            return super.dispatchTouchEvent(ev);
        }
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC1822590xQ6 interfaceC1822590xQ62 = this.a;
        if (interfaceC1822590xQ62 != null) {
            interfaceC1822590xQ62.dispatchTouchEvent(ev);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OperateMonitor.LIZJ(ev);
        return zDispatchTouchEvent;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.xra1", "INVOKESPECIAL_com_bytedance_android_xr_fusion_XrAvCallActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if (interfaceC1822590xQ6 != null) {
            interfaceC1822590xQ6.onConfigurationChanged(newConfig);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivity", "onNewIntent", 1);
        if (intent != null && intent.getBooleanExtra("is_switch_to_av_call", false)) {
            InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
            if (interfaceC1822590xQ6 != null) {
                interfaceC1822590xQ6.LJJIII();
            }
            InterfaceC1822590xQ6 interfaceC1822590xQ62 = this.b;
            if (interfaceC1822590xQ62 == null) {
                InterfaceC1822590xQ6 interfaceC1822590xQ6X3 = X3();
                this.b = interfaceC1822590xQ6X3;
                Intrinsics.checkNotNull(interfaceC1822590xQ6X3);
                interfaceC1822590xQ6X3.LJIILLIIL(intent, null);
            } else {
                Intrinsics.checkNotNull(interfaceC1822590xQ62);
                interfaceC1822590xQ62.onNewIntent(intent);
            }
            InterfaceC1822590xQ6 interfaceC1822590xQ63 = this.b;
            this.a = interfaceC1822590xQ63;
            if (interfaceC1822590xQ63 != null) {
                interfaceC1822590xQ63.LJIILIIL();
                return;
            }
            return;
        }
        InterfaceC1822590xQ6 interfaceC1822590xQ64 = this.a;
        if (interfaceC1822590xQ64 == null) {
            return;
        }
        interfaceC1822590xQ64.onNewIntent(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            W3(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        W3(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c8  */
    /* JADX WARN: Type inference failed for: r1v32, types: [X.0jzk, com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent event) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), XrAvCallActivity.class.getName(), null);
        }
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if (interfaceC1822590xQ6 != null) {
            interfaceC1822590xQ6.onKeyDown(i, event);
        }
        return super.onKeyDown(i, event);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("XrAvCallActivity");
        }
        super.onActivityResult(i, i2, intent);
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = this.a;
        if (interfaceC1822590xQ6 != null) {
            interfaceC1822590xQ6.onActivityResult(i, i2, intent);
        }
        ActivityResultListener activityResultListener = this.c;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
