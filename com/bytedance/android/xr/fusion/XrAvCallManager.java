package com.bytedance.android.xr.fusion;

import X.AbstractC1814050xCK;
import X.AbstractC1814990xDq;
import X.AbstractC1815110xE2;
import X.C1442905e4;
import X.C1759240vlv;
import X.C1811500x8D;
import X.C1812620xA1;
import X.C1813070xAk;
import X.C1813660xBh;
import X.C1814360xCp;
import X.C1814390xCs;
import X.C1814420xCv;
import X.C1814570xDA;
import X.C1814770xDU;
import X.C1814930xDk;
import X.C1815130xE4;
import X.C1816900xGv;
import X.C1817110xHG;
import X.C1817200xHP;
import X.C1817210xHQ;
import X.C1817340xHd;
import X.C1817510xHu;
import X.C1817880xIV;
import X.C1817890xIW;
import X.C1817900xIX;
import X.C1817920xIZ;
import X.C1818020xIj;
import X.C1818250xJ6;
import X.C1818280xJ9;
import X.C1818310xJC;
import X.C1819770xLY;
import X.C1819830xLe;
import X.C1819980xLt;
import X.C1820470xMg;
import X.C1820610xMu;
import X.C1822370xPk;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1822660xQD;
import X.C1824720xTX;
import X.C1828450xZY;
import X.C19590911e4;
import X.InterfaceC1813980xCD;
import X.InterfaceC1814370xCq;
import X.InterfaceC1816770xGi;
import X.InterfaceC1818240xJ5;
import X.InterfaceC1818530xJY;
import X.InterfaceC1818870xK6;
import X.InterfaceC1819680xLP;
import X.RunnableC1815470xEc;
import X.RunnableC1818290xJA;
import Y.AUListenerS161S0300000_1;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0200000_1;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.toast.IXQToast;
import com.bytedance.android.xferrari.toast.IXQToastApi;
import com.bytedance.android.xferrari.toast.XQToastUtilsKt;
import com.bytedance.android.xr.ab.XrAbnormalTerminalOptExp;
import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.ab.XrKefuMediaModeExp;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.floatwindow.XrtcFloatWindowDowngradeHelper;
import com.bytedance.android.xr.business.floatwindow.ZoomAnimHelper;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.XrBaseManager;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.rtcmanager.XrNoNetworkTimeoutMonitor;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.business.rtcmanager.systemservice.RingMode;
import com.bytedance.android.xr.business.rtcmanager.systemservice.RingPlayer;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.event.AvStateEventHelper;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController$onParticipantAudioVolumeChanged$1;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrViewUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.android.xrsdk.api.host.bus.IXQBus;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.FeedLiveSpringSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.bytertc.engine.data.AudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.ConnectionState;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS47S0310000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public abstract class XrAvCallManager extends XrBaseManager implements InterfaceC1813980xCD, InterfaceC1816770xGi, InterfaceC1814370xCq {
    public InterfaceC1818530xJY K;
    public InterfaceC1818530xJY L;
    public int N;
    public C1817900xIX Q;
    public long W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f7388X;
    public Pair<String, Integer> M = new Pair<>("", 0);

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f7387O = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(117));
    public final Lazy P = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(116));
    public final C1818310xJC R = new C1818310xJC(this);
    public final Lazy S = LazyKt__LazyJVMKt.lazy((XrAvCallManager$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.xr.fusion.XrAvCallManager$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            return XQContext.INSTANCE.getMainHandler();
        }
    });
    public final RunnableC1815470xEc T = new Runnable() { // from class: X.0xEc
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1816960xH1 c1816960xH1LJIJ;
            XrRoomInfo xrRoomInfo = this.a.c;
            if (xrRoomInfo != null && (c1816960xH1LJIJ = xrRoomInfo.LJIJ()) != null) {
                C1816960xH1.LIZLLL(c1816960xH1LJIJ, null, 3);
            }
        }
    };
    public final C1817920xIZ U = new C1817920xIZ(this);
    public final C1817890xIW V = new C1817890xIW(this);

    @Override // X.InterfaceC1816770xGi
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJII(long j, String str, boolean z) {
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJIIIZ(BizInfo bizInfo) {
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager
    public final XrFusionTextureViewController LJIILL() {
        return this.f7370m;
    }

    static {
        new Object() { // from class: X.0xFJ
        };
    }

    public final Handler LJJIIZ() {
        return (Handler) this.S.getValue();
    }

    public final void LJJIJLIJ() {
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null) {
            xrRoomInfo.LJJIZ(this);
        }
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null) {
            xrRoomInfo2.LJJJI(this);
        }
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void onConnectionInterrupted() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "onConnectionInterrupted", null, null, 6);
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void onConnectionLost() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "onConnectionLost", null, null, 6);
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LJLJL() {
        Iterator<InterfaceC1818240xJ5> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    public final void LJJIIZI() {
        AbstractC1814990xDq abstractC1814990xDq;
        XrSceneEnum xrSceneEnum;
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null) {
            if (abstractC1814990xDq.LJI() || abstractC1814990xDq.LJ()) {
                abstractC1814990xDq.LJIILIIL(null, true, true, null);
                C1817900xIX c1817900xIX = this.Q;
                if (c1817900xIX != null) {
                    if (this.c != null) {
                        XrFeedShareSceneManager.a.getClass();
                        if (XrFeedShareSceneManager.LJIILLIIL()) {
                            xrSceneEnum = XrSceneEnum.INTERACT;
                        } else {
                            xrSceneEnum = XrSceneEnum.CALLING;
                        }
                    } else {
                        xrSceneEnum = XrSceneEnum.CALLING;
                    }
                    c1817900xIX.switchOnTheCall(xrSceneEnum);
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("joinRoomConfig-> real value=");
                sb.append(xrRoomInfo.LJI.getCallerPreJoinRoom());
                xrRtcLogger.LJI("XrFusionCallManager", StringBuilderCache.release(sb));
                C1818020xIj.LIZIZ.LIZ(xrRoomInfo);
            }
        }
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager
    public final void LJIIZILJ() throws JSONException {
        boolean z;
        String localClassName;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrFusionTextureViewController xrFusionTextureViewController;
        XrFusionTexturePresenter xrFusionTexturePresenter;
        XrEvnModel xrEvnModel3;
        XQContext xQContext = XQContext.INSTANCE;
        if (C19590911e4.LJFF(xQContext.getContextSecurity()) && XrHostInquireUtils.LIZ().LJIIZILJ()) {
            z = true;
        } else {
            z = false;
        }
        this.f7388X = z;
        IXRLiveCore iXRLiveCore = this.e;
        if (iXRLiveCore != null) {
            iXRLiveCore.onBackground(z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/background, onBackground...enableBackgroundWindow=");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (!z) {
            IXRLiveCore iXRLiveCore2 = this.e;
            if (iXRLiveCore2 != null) {
                iXRLiveCore2.changeLiveCorePreview(true);
            }
            XrRoomInfo xrRoomInfo = this.c;
            if (xrRoomInfo != null && (xrEvnModel3 = xrRoomInfo.LJI) != null && xrEvnModel3.isFloatWindow()) {
                XrCallingFloatWindowController.LJ(true);
                return;
            }
            return;
        }
        Runnable runnable = this.x;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(xQContext.getMainHandler(), runnable);
        }
        this.x = new Runnable() { // from class: X.0xJN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XrCallingFloatWindowController.g.invoke(null, "background");
            }
        };
        Handler mainHandler = xQContext.getMainHandler();
        Runnable runnable2 = this.x;
        Intrinsics.checkNotNull(runnable2);
        mainHandler.postDelayed(runnable2, 200L);
        C1819980xLt.LIZ.getClass();
        if (!C1819980xLt.LIZ() && (xrFusionTextureViewController = this.f7370m) != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            xrFusionTexturePresenter.LJIL(false);
        }
        Activity topActivity = ActivityStack.getTopActivity();
        InterfaceC1818530xJY interfaceC1818530xJY = null;
        if (topActivity != null) {
            localClassName = topActivity.getLocalClassName();
        } else {
            localClassName = null;
        }
        if (!Intrinsics.areEqual(localClassName, Reflection.getOrCreateKotlinClass(XrAvCallActivity.class).getQualifiedName())) {
            return;
        }
        XrFusionTextureViewController xrFusionTextureViewController2 = this.f7370m;
        if (xrFusionTextureViewController2 != null) {
            interfaceC1818530xJY = xrFusionTextureViewController2.LIZLLL;
        }
        this.L = interfaceC1818530xJY;
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL() && XrFeedShareSceneManager.LJJI()) {
            XrRoomInfo xrRoomInfo2 = this.c;
            if (xrRoomInfo2 == null || (xrEvnModel2 = xrRoomInfo2.LJI) == null || xrEvnModel2.isFeedShareFloatWindow()) {
                return;
            }
            LJJIII(XQContextImpl.LJIIIIZZ().getCurrentActivity(), true, null, false, false, true, false, AFLambdaS327S0000000_29.get$arr$(118));
            return;
        }
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 == null || (xrEvnModel = xrRoomInfo3.LJI) == null || xrEvnModel.isFloatWindow()) {
            return;
        }
        LJJIII(XQContextImpl.LJIIIIZZ().getCurrentActivity(), true, null, true, false, false, false, AFLambdaS312S0000000_15.get$arr$(216));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0159  */
    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallManager.LJIJI():void");
    }

    @Override // X.InterfaceC1814370xCq
    public final void LIZ(boolean z) {
        XQContext xQContext = XQContext.INSTANCE;
        xQContext.getMainHandler().post(new Runnable() { // from class: X.0xFg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<InterfaceC1818240xJ5> it = this.a.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LJJI(0, 0, Boolean.TRUE, false);
                }
            }
        });
        xQContext.getMainHandler().postDelayed(new Runnable() { // from class: X.0xFe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<InterfaceC1818240xJ5> it = this.a.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LJJI(0, 0, Boolean.FALSE, false);
                }
            }
        }, 2000L);
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LLF(boolean z) throws JSONException {
        C1817880xIV c1817880xIV;
        String strLJIIZILJ;
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (c1817880xIV = xrRoomInfo.LJIIJ) != null) {
            XrRoomInfo xrRoomInfo2 = this.c;
            if (xrRoomInfo2 == null || (strLJIIZILJ = xrRoomInfo2.LJIIZILJ()) == null) {
                strLJIIZILJ = "";
            }
            c1817880xIV.LIZLLL(strLJIIZILJ);
        }
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        Iterator<InterfaceC1819680xLP> it = C1812620xA1.LIZ().LJII.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(z);
        }
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager
    public void LJIJJLI(Object obj) {
        XrEvnModel xrEvnModel;
        AtomicBoolean useStatus;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, null, "releaseManager", 3);
        super.LJIJJLI(obj);
        C1824720xTX<InterfaceC1814370xCq> c1824720xTX = C1814360xCp.LIZ;
        C1814360xCp.LIZ.remove(this);
        this.Q = null;
        this.L = null;
        this.K = null;
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (useStatus = xrEvnModel.getUseStatus()) != null) {
            useStatus.set(false);
        }
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null) {
            xrRoomInfo2.LJJJJIZL(this);
        }
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null) {
            xrRoomInfo3.LJJJJJ(this);
        }
        this.f7370m = null;
        AvStateEventHelper.LIZ.getClass();
        XQContext.INSTANCE.getMainHandler().postDelayed(RunnableC1818290xJA.a, 1000L);
        this.c = null;
        XrViewUtils.LIZIZ = null;
        this.M = new Pair<>("", 0);
        this.N = 0;
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LLIILII(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
        int i;
        Pair<String, Integer> pair;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRoomInfo xrRoomInfo = this.c;
        if ((xrRoomInfo == null || (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) == null || xrCollectDeviceManagerLJIIIZ.LJ()) && localAudioPropertiesInfoArr != null) {
            Iterator it = ArrayIteratorKt.iterator(localAudioPropertiesInfoArr);
            while (it.hasNext()) {
                LocalAudioPropertiesInfo localAudioPropertiesInfo = (LocalAudioPropertiesInfo) it.next();
                if (localAudioPropertiesInfo.streamIndex == StreamIndex.STREAM_INDEX_MAIN) {
                    AudioPropertiesInfo audioPropertiesInfo = localAudioPropertiesInfo.audioPropertiesInfo;
                    if (audioPropertiesInfo != null) {
                        i = audioPropertiesInfo.linearVolume;
                    } else {
                        i = 0;
                    }
                    this.N = i;
                    if (this.M.getSecond().intValue() < this.N) {
                        pair = new Pair<>(String.valueOf(XrUserManager.LIZJ()), Integer.valueOf(this.N));
                    } else {
                        pair = this.M;
                    }
                    InterfaceC1818530xJY interfaceC1818530xJY = this.K;
                    if (interfaceC1818530xJY != null) {
                        interfaceC1818530xJY.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.VOLUME_CHANGE.getValue(), new Pair(Long.valueOf(Long.parseLong(pair.getFirst())), pair.getSecond()));
                    }
                    XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
                    if (xrFusionTextureViewController != null) {
                        C1822620xQ9.LJ(new XrFusionTextureViewController$onParticipantAudioVolumeChanged$1(xrFusionTextureViewController, Long.parseLong(pair.getFirst()), pair.getSecond().intValue()));
                    }
                    Iterator<InterfaceC1818240xJ5> it2 = this.d.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().LIZ(this.N);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01b9  */
    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallManager.LJIJ(java.lang.String):void");
    }

    public final void LJJII(String str) {
        int iLJIILJJIL;
        XrRoomInfo xrRoomInfo;
        AbstractC1814990xDq abstractC1814990xDq;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrRoomInfo xrRoomInfo2;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo3;
        AbstractC1814990xDq abstractC1814990xDq2;
        RoomRole roomRole;
        AbstractC1814990xDq abstractC1814990xDq3;
        AbstractC1814990xDq abstractC1814990xDq4;
        XrEvnModel xrEvnModel2;
        Set<String> rtcRoomParticipants;
        XrRoomInfo xrRoomInfo4 = this.c;
        if (xrRoomInfo4 != null && (xrEvnModel2 = xrRoomInfo4.LJI) != null && (rtcRoomParticipants = xrEvnModel2.getRtcRoomParticipants()) != null && rtcRoomParticipants.contains(str)) {
            return;
        }
        XrRoomInfo xrRoomInfo5 = this.c;
        if (xrRoomInfo5 != null) {
            iLJIILJJIL = xrRoomInfo5.LJIILJJIL();
        } else {
            iLJIILJJIL = 0;
        }
        if (iLJIILJJIL > 2) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserLeave participantSize=");
            sb.append(iLJIILJJIL);
            C1822560xQ3.LIZLLL(xrRtcLogger, "XrFusionCallManager", null, StringBuilderCache.release(sb), 2);
            return;
        }
        XrRoomInfo xrRoomInfo6 = this.c;
        if ((xrRoomInfo6 == null || xrRoomInfo6.LJI(IMExtKt.safeToLong(str)) == null) && iLJIILJJIL > 1) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrFusionCallManager", null, "onUserLeave curPartContainLeave null", 2);
            return;
        }
        XrRoomInfo xrRoomInfo7 = this.c;
        if (xrRoomInfo7 != null && (abstractC1814990xDq4 = xrRoomInfo7.LJJIIZ) != null && abstractC1814990xDq4.LJIIIZ()) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onUserLeave, name=");
        sb2.append(str);
        sb2.append(", coreUser.name=");
        sb2.append(str);
        C1814570xDA.LIZJ("XrFusionCallManager", StringBuilderCache.release(sb2));
        XrRoomInfo xrRoomInfo8 = this.c;
        if (xrRoomInfo8 != null && (xrEvnModel = xrRoomInfo8.LJI) != null && xrEvnModel.isToolPanelOpen() && (xrRoomInfo3 = this.c) != null && (abstractC1814990xDq2 = xrRoomInfo3.LJJIIZ) != null && abstractC1814990xDq2.LJ()) {
            XrRoomInfo xrRoomInfo9 = this.c;
            if (xrRoomInfo9 != null) {
                roomRole = xrRoomInfo9.LIZ;
            } else {
                roomRole = null;
            }
            if (roomRole == RoomRole.CALLER) {
                XrRoomInfo xrRoomInfo10 = this.c;
                if (xrRoomInfo10 != null && (abstractC1814990xDq3 = xrRoomInfo10.LJJIIZ) != null) {
                    abstractC1814990xDq3.LJIIZILJ(false, null);
                    return;
                }
                return;
            }
        }
        if (Intrinsics.areEqual(String.valueOf(XrUserManager.LIZJ()), str)) {
            LJJIIJZLJL("302", "user_offline", true);
            return;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("hasEnteringFeedShareScene = ");
        XrFeedShareSceneManager.a.getClass();
        sb3.append(XrFeedShareSceneManager.LJIILLIIL());
        C1822560xQ3.LIZLLL(xrRtcLogger2, "XrFusionCallManager", null, StringBuilderCache.release(sb3), 2);
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            return;
        }
        XrRoomInfo xrRoomInfo11 = this.c;
        if ((xrRoomInfo11 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo11.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII() && (xrRoomInfo2 = this.c) != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo2.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI2.LJIIJJI(XrUserManager.LIZJ())) || (xrRoomInfo = this.c) == null || (abstractC1814990xDq = xrRoomInfo.LJJIIZ) == null) {
            return;
        }
        if (!abstractC1814990xDq.LJ() && !abstractC1814990xDq.LJI()) {
            if (!abstractC1814990xDq.LJFF()) {
                return;
            }
            abstractC1814990xDq.LIZIZ(new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "302", "user_leave", 3));
            return;
        }
        abstractC1814990xDq.LIZIZ(new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "302", "user_leave", 3));
    }

    public void LJJIL(C1811500x8D rtcEnterData) {
        Integer numValueOf;
        Boolean boolValueOf;
        XrRoomInfo xrRoomInfo;
        WeakReference<C1828450xZY> weakReference;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        ServerRoom serverRoom;
        VoipType voipType;
        Intrinsics.checkNotNullParameter(rtcEnterData, "rtcEnterData");
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 == null) {
            return;
        }
        boolean z = !xrRoomInfo2.LJIIIZ().LIZLLL();
        IXRLiveCore iXRLiveCore = this.e;
        if (iXRLiveCore == null) {
            return;
        }
        XrEvnModel xrEvnModel = xrRoomInfo2.LJI;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLiveCorePreview voipType: ");
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null && (voipType = serverRoom.getVoipType()) != null) {
            numValueOf = Integer.valueOf(voipType.getValue());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", isInitialCameraOff: ");
        sb.append(C1814390xCs.LJ(this.c));
        sb.append(", currentUserCameraOff: ");
        sb.append(z);
        sb.append(", currentRoomInfo?.xrEvnModel?.callMediaStatus?.isLocaCameraOn= ");
        XrRoomInfo xrRoomInfo4 = this.c;
        if (xrRoomInfo4 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo4.LJIIIZ()) != null) {
            boolValueOf = Boolean.valueOf(xrCollectDeviceManagerLJIIIZ.LIZLLL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager_avCallcost", StringBuilderCache.release(sb), 1);
        if (xrRoomInfo2.LJJIJL() && !z) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", "startLiveCorePreview", 1);
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
            if (iXRLiveCore2 != null) {
                iXRLiveCore2.setCameraDevice(xrEvnModel.getCameraFacing());
            }
            iXRLiveCore.startVideoCapture("startLiveCorePreview");
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("realStartPreview, currentUserCameraOff=");
        sb2.append(boolValueOf2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager_avCallcost", StringBuilderCache.release(sb2), 1);
        if (this.e != null) {
            if (C1820470xMg.LIZ() && (xrRoomInfo = this.c) != null && xrRoomInfo.LJJIFFI() && (weakReference = XrViewUtils.LIZIZ) != null && weakReference.get() != null) {
                C1822620xQ9.LJ(new ALambdaS310S0300000_36(this, XrViewUtils.LIZIZ(XQContext.INSTANCE.getContextSecurity()), boolValueOf2, 10));
            } else {
                C1828450xZY c1828450xZYLJ = XrViewUtils.LJ(XQContext.INSTANCE.getContextSecurity());
                c1828450xZYLJ.setTag("local view");
                c1828450xZYLJ.setTag(R.id._5ej_res_0x7f0acbb1, "local view");
                IXRLiveCore iXRLiveCore3 = this.e;
                if (iXRLiveCore3 != null) {
                    iXRLiveCore3.initLocalPreview(c1828450xZYLJ, false, new ALambdaS310S0300000_36(this, c1828450xZYLJ, boolValueOf2, 12));
                }
            }
            if (XQContextImpl.LJIIIIZZ().LJFF()) {
                C1814570xDA.LIZ("AVFeedbackPageAction", "XrAvCallManager 非wifi环境 Toast已屏蔽");
                IMAVShowFeedbackPageSetting.LIZ.getClass();
                if (!((C1820610xMu) IMAVShowFeedbackPageSetting.LIZJ.getValue()).LIZ()) {
                    XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb4a, ToastType.TYPE_NORMAL, null, 9);
                }
            }
        }
    }

    public final void LJJIIJ(boolean z) {
        RoomRole roomRole;
        int i;
        XrRoomInfo xrRoomInfo;
        boolean z2;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo2;
        ServerRoom serverRoom;
        Boolean boolValueOf;
        ArrayList arrayList;
        Integer numValueOf;
        AbstractC1814990xDq abstractC1814990xDq;
        List<ServerRoomParticipant> listLJIILL;
        String callId;
        XrEvnModel xrEvnModel2;
        AbstractC1814990xDq abstractC1814990xDq2;
        XrEvnModel xrEvnModel3;
        XrRoomInfo xrRoomInfo3;
        XrEvnModel xrEvnModel4;
        XrRoomInfo xrRoomInfo4;
        ServerRoom serverRoom2;
        boolean z3;
        RingToneInfoData ringToneInfoDataLIZIZ;
        XrRingToneInfo xrRingToneInfo;
        ServerRoom serverRoom3;
        C1816900xGv roomMetaData;
        XrEvnModel xrEvnModel5;
        boolean z4;
        XrEvnModel xrEvnModel6;
        AtomicBoolean useStatus;
        XrEvnModel xrEvnModel7;
        Boolean boolValueOf2;
        RoomState roomState;
        XrRoomInfo xrRoomInfo5;
        XrRoomInfo xrRoomInfo6;
        AbstractC1814990xDq abstractC1814990xDq3;
        XrRingToneInfo xrRingToneInfo2;
        AbstractC1814990xDq abstractC1814990xDq4;
        AbstractC1814990xDq abstractC1814990xDq5;
        AbstractC1814990xDq abstractC1814990xDq6;
        AbstractC1814990xDq abstractC1814990xDq7;
        Boolean boolValueOf3;
        RoomState roomState2;
        XrEvnModel xrEvnModel8;
        XrEvnModel xrEvnModel9;
        XrEvnModel xrEvnModel10;
        XrRoomInfo xrRoomInfo7;
        XrEvnModel xrEvnModel11;
        AbstractC1814990xDq abstractC1814990xDq8;
        XrRoomInfo xrRoomInfo8;
        ServerRoom serverRoom4;
        VoipType voipType;
        AbstractC1814990xDq abstractC1814990xDq9;
        String callId2;
        XrEvnModel xrEvnModel12;
        RoomRole roomRole2;
        int i2 = this.b;
        if (i2 >= 3) {
            LJJIIJZLJL(GeckoXAdapter.INVALID_BUCKET_ID, "more_than_3_when_connect", true);
            return;
        }
        this.b = i2 + 1;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connectServer role: ");
        XrRoomInfo xrRoomInfo9 = this.c;
        RingToneInfoData ringToneInfoDataLIZIZ2 = null;
        if (xrRoomInfo9 != null) {
            roomRole = xrRoomInfo9.LIZ;
        } else {
            roomRole = null;
        }
        sb.append(roomRole);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager_avCallcost", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo10 = this.c;
        if (xrRoomInfo10 != null && (roomRole2 = xrRoomInfo10.LIZ) != null) {
            i = C1813660xBh.LIZ[roomRole2.ordinal()];
        } else {
            i = -1;
        }
        String str = "";
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    XrRoomInfo xrRoomInfo11 = this.c;
                    if (xrRoomInfo11 != null && (xrEvnModel12 = xrRoomInfo11.LJI) != null) {
                        xrEvnModel12.setStartAcceptTime(SystemClock.elapsedRealtime());
                    }
                    C1818020xIj c1818020xIj = C1818020xIj.LIZIZ;
                    XrRoomInfo xrRoomInfo12 = this.c;
                    C1818250xJ6 c1818250xJ6 = c1818020xIj.LIZ;
                    c1818250xJ6.getClass();
                    if (xrRoomInfo12 != null) {
                        XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
                        ServerRoom serverRoom5 = xrRoomInfo12.LIZJ;
                        if (serverRoom5 == null || (callId2 = serverRoom5.getCallId()) == null) {
                            callId2 = "";
                        }
                        xRLiveCoreController.LJIIIIZZ(callId2, false);
                        QmiHandler.removeCallbacks2(c1818250xJ6.LIZ, c1818250xJ6.LIZIZ);
                    }
                    XrRoomInfo xrRoomInfo13 = this.c;
                    if (xrRoomInfo13 != null && (abstractC1814990xDq9 = xrRoomInfo13.LJJIIZ) != null) {
                        abstractC1814990xDq9.LJIILIIL(null, true, true, null);
                    }
                    XRLiveCoreController.a.getClass();
                    boolean zLIZLLL = XRLiveCoreController.LIZLLL();
                    if ((C1814390xCs.LJ(this.c) || ((xrRoomInfo8 = this.c) != null && (serverRoom4 = xrRoomInfo8.LIZJ) != null && (voipType = serverRoom4.getVoipType()) != null && voipType.getValue() == VoipType.VOIP_TYPE_AUDIO.getValue())) && zLIZLLL && (xrRoomInfo7 = this.c) != null && (xrEvnModel11 = xrRoomInfo7.LJI) != null && xrEvnModel11.isPreJoinRoom()) {
                        C1822560xQ3.LIZLLL(xrRtcLogger, "XrFusionCallManager", "onStartInteractSuccess. onReceiveFirstAudioFrame.", null, 4);
                        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(XRLiveCoreController.w);
                        if (str2 != null) {
                            str = str2;
                        }
                        LJJIJIL(str, "connectServer", zLIZLLL);
                    }
                    XrRoomInfo xrRoomInfo14 = this.c;
                    if (xrRoomInfo14 != null && (abstractC1814990xDq8 = xrRoomInfo14.LJJIIZ) != null) {
                        abstractC1814990xDq8.LJIILL();
                    }
                }
            } else {
                QmiHandler.removeCallbacks2(LJJIIZ(), LJIIL());
                LJJIIZ().postDelayed(LJIIL(), ((Number) RtcConfig.LJ.getValue()).longValue());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("connectServer hasClickAccept hasClickAccept: ");
                XrRoomInfo xrRoomInfo15 = this.c;
                if (xrRoomInfo15 != null && (xrEvnModel10 = xrRoomInfo15.LJI) != null) {
                    boolValueOf2 = Boolean.valueOf(xrEvnModel10.getHasClickAccept());
                } else {
                    boolValueOf2 = null;
                }
                sb2.append(boolValueOf2);
                sb2.append(",state=");
                XrRoomInfo xrRoomInfo16 = this.c;
                if (xrRoomInfo16 != null) {
                    roomState = xrRoomInfo16.LJJIL;
                } else {
                    roomState = null;
                }
                sb2.append(roomState);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager_avCallcost", StringBuilderCache.release(sb2), 1);
                XrRoomInfo xrRoomInfo17 = this.c;
                if ((xrRoomInfo17 != null && (xrEvnModel9 = xrRoomInfo17.LJI) != null && xrEvnModel9.getHasClickAccept()) || ((xrRoomInfo5 = this.c) != null && (abstractC1814990xDq7 = xrRoomInfo5.LJJIIZ) != null && abstractC1814990xDq7.LIZLLL())) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("connectServer111 hasClickAccept hasClickAccept: ");
                    XrRoomInfo xrRoomInfo18 = this.c;
                    if (xrRoomInfo18 != null && (xrEvnModel8 = xrRoomInfo18.LJI) != null) {
                        boolValueOf3 = Boolean.valueOf(xrEvnModel8.getHasClickAccept());
                    } else {
                        boolValueOf3 = null;
                    }
                    sb3.append(boolValueOf3);
                    sb3.append(",state=");
                    XrRoomInfo xrRoomInfo19 = this.c;
                    if (xrRoomInfo19 != null) {
                        roomState2 = xrRoomInfo19.LJJIL;
                    } else {
                        roomState2 = null;
                    }
                    sb3.append(roomState2);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager_avCallcost", StringBuilderCache.release(sb3), 1);
                    LJIIIIZZ("connectServer");
                } else {
                    XrRoomInfo xrRoomInfo20 = this.c;
                    if ((xrRoomInfo20 != null && (abstractC1814990xDq6 = xrRoomInfo20.LJJIIZ) != null && abstractC1814990xDq6.LJII()) || ((xrRoomInfo6 = this.c) != null && (abstractC1814990xDq3 = xrRoomInfo6.LJJIIZ) != null && abstractC1814990xDq3.LJI())) {
                        XrRoomInfo xrRoomInfo21 = this.c;
                        if (xrRoomInfo21 != null && (abstractC1814990xDq4 = xrRoomInfo21.LJJIIZ) != null && abstractC1814990xDq4.LJII()) {
                            XrRoomInfo xrRoomInfo22 = this.c;
                            if (xrRoomInfo22 != null && (abstractC1814990xDq5 = xrRoomInfo22.LJJIIZ) != null) {
                                abstractC1814990xDq5.LJIILLIIL(true);
                            }
                        } else {
                            Iterator<InterfaceC1818240xJ5> it = this.d.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                it.next().LJJIFFI();
                            }
                        }
                        if (z) {
                            int i3 = AVNoticeManager.LIZ;
                            XrRoomInfo xrRoomInfo23 = this.c;
                            if (xrRoomInfo23 != null && (xrRingToneInfo2 = xrRoomInfo23.LJII) != null) {
                                ringToneInfoDataLIZIZ2 = xrRingToneInfo2.LIZIZ();
                            }
                            AVNoticeManager.LJI("connectServer-callee", true, false, ringToneInfoDataLIZIZ2);
                        }
                    }
                }
                Runnable runnable = this.g;
                if (runnable != null) {
                    LJJIIZ().post(runnable);
                }
            }
        } else {
            XrRoomInfo xrRoomInfo24 = this.c;
            if ((xrRoomInfo24 != null && (xrEvnModel5 = xrRoomInfo24.LJI) != null && xrEvnModel5.isFeedShareCall()) || ((xrRoomInfo = this.c) != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isInitGameCall() && (xrRoomInfo2 = this.c) != null && (serverRoom = xrRoomInfo2.LIZJ) != null && serverRoom.isGroup().booleanValue())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && !z2) {
                int i4 = AVNoticeManager.LIZ;
                XrRoomInfo xrRoomInfo25 = this.c;
                if (xrRoomInfo25 != null && (serverRoom3 = xrRoomInfo25.LIZJ) != null && (roomMetaData = serverRoom3.getRoomMetaData()) != null && roomMetaData.LJFF() != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                XrRoomInfo xrRoomInfo26 = this.c;
                if (xrRoomInfo26 != null && (xrRingToneInfo = xrRoomInfo26.LJII) != null) {
                    ringToneInfoDataLIZIZ = xrRingToneInfo.LIZIZ();
                } else {
                    ringToneInfoDataLIZIZ = null;
                }
                AVNoticeManager.LJI("connectServer-caller", false, z3, ringToneInfoDataLIZIZ);
            }
            QmiHandler.removeCallbacks2(LJJIIZ(), LJIIL());
            QmiHandler.removeCallbacks2(LJJIIZ(), LJIIJJI());
            XrRoomInfo xrRoomInfo27 = this.c;
            if (xrRoomInfo27 != null && (xrEvnModel3 = xrRoomInfo27.LJI) != null && !xrEvnModel3.isFeedShareCall() && ((xrRoomInfo3 = this.c) == null || (xrEvnModel4 = xrRoomInfo3.LJI) == null || !xrEvnModel4.isInitGameCall() || (xrRoomInfo4 = this.c) == null || (serverRoom2 = xrRoomInfo4.LIZJ) == null || !serverRoom2.isGroup().booleanValue())) {
                LJJIIZ().postDelayed(LJIIL(), ((Number) RtcConfig.LIZJ.getValue()).longValue());
            }
            XrRoomInfo xrRoomInfo28 = this.c;
            if (xrRoomInfo28 != null && xrRoomInfo28.LJIILJJIL() > 1) {
                LJJIIZ().postDelayed(LJIIJJI(), 30000L);
            }
            XrRoomInfo xrRoomInfo29 = this.c;
            if (xrRoomInfo29 != null && (abstractC1814990xDq2 = xrRoomInfo29.LJJIIZ) != null) {
                abstractC1814990xDq2.LJIIL();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("joinRoomConfig-> pre value=");
            XrRoomInfo xrRoomInfo30 = this.c;
            if (xrRoomInfo30 != null && (xrEvnModel2 = xrRoomInfo30.LJI) != null) {
                boolValueOf = Boolean.valueOf(xrEvnModel2.getCallerPreJoinRoom());
            } else {
                boolValueOf = null;
            }
            sb4.append(boolValueOf);
            xrRtcLogger.LJI("XrFusionCallManager", StringBuilderCache.release(sb4));
            C1818020xIj c1818020xIj2 = C1818020xIj.LIZIZ;
            XrRoomInfo xrRoomInfo31 = this.c;
            C1818250xJ6 c1818250xJ62 = c1818020xIj2.LIZ;
            c1818250xJ62.getClass();
            if (xrRoomInfo31 != null && xrRoomInfo31.LJI.getCallerPreJoinRoom()) {
                XRLiveCoreController xRLiveCoreController2 = XRLiveCoreController.a;
                ServerRoom serverRoom6 = xrRoomInfo31.LIZJ;
                if (serverRoom6 != null && (callId = serverRoom6.getCallId()) != null) {
                    str = callId;
                }
                xRLiveCoreController2.LJIIIIZZ(str, false);
                c1818250xJ62.LIZ.postDelayed(c1818250xJ62.LIZIZ, c1818250xJ62.LIZJ);
            }
            XrRoomInfo xrRoomInfo32 = this.c;
            if (xrRoomInfo32 != null && (listLJIILL = xrRoomInfo32.LJIILL()) != null) {
                arrayList = new ArrayList();
                for (Object obj : listLJIILL) {
                    ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) obj;
                    if (serverRoomParticipant.isAccepted() || serverRoomParticipant.isOnTheCall()) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("acceptMembers.size: ");
            if (arrayList != null) {
                numValueOf = Integer.valueOf(arrayList.size());
            } else {
                numValueOf = null;
            }
            sb5.append(numValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrFusionCallManager", StringBuilderCache.release(sb5), 1);
            if (arrayList != null && !arrayList.isEmpty() && CollectionsKt___CollectionsKt.firstOrNull((List) arrayList) != null) {
                LJJIIZI();
                XrRoomInfo xrRoomInfo33 = this.c;
                if (xrRoomInfo33 != null && (abstractC1814990xDq = xrRoomInfo33.LJJIIZ) != null) {
                    abstractC1814990xDq.LJIILL();
                }
            }
        }
        XrRoomInfo xrRoomInfo34 = this.c;
        if (xrRoomInfo34 != null && (xrEvnModel7 = xrRoomInfo34.LJI) != null && xrEvnModel7.isKefuCallV2()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            IXRLiveCore iXRLiveCore = this.e;
            if (iXRLiveCore != null) {
                iXRLiveCore.enableAudioVolumeIndication(300, 6, true);
            }
        } else {
            IXRLiveCore iXRLiveCore2 = this.e;
            if (iXRLiveCore2 != null) {
                iXRLiveCore2.enableAudioVolumeIndication(CameraPositionSearchWaitTime.DEFAULT, 6, false);
            }
        }
        XrRoomInfo xrRoomInfo35 = this.c;
        if (xrRoomInfo35 != null && (xrEvnModel6 = xrRoomInfo35.LJI) != null && (useStatus = xrEvnModel6.getUseStatus()) != null) {
            useStatus.set(true);
        }
        AvStateEventHelper.LIZ.getClass();
        ((IXQBus) AvStateEventHelper.LIZIZ.getValue()).LIZ(new C1759240vlv(1));
    }

    public final void LJJIZ(XrSceneEnum toScene, XrSceneEnum xrSceneEnum) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchFeedScene supposeCurrentScene = ");
        sb.append(xrSceneEnum);
        sb.append(", toScene = ");
        sb.append(toScene);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
        if (xrFusionTextureViewController != null) {
            XrFusionTextureViewController.LJIIIIZZ(xrFusionTextureViewController, toScene, xrSceneEnum, false, 4);
        }
        C1817900xIX c1817900xIX = this.Q;
        if (c1817900xIX != null) {
            c1817900xIX.switchScene(toScene);
        }
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LLILLL(final String name, C1822660xQD coreUser) {
        XrEvnModel xrEvnModel;
        Set<String> rtcRoomParticipants;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coreUser, "coreUser");
        C1818280xJ9.LJ(name, coreUser);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mRtcEventHandler onUserOffline ");
        sb.append(name);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb), 3);
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (rtcRoomParticipants = xrEvnModel.getRtcRoomParticipants()) != null) {
            rtcRoomParticipants.remove(name);
        }
        if (XrAbnormalTerminalOptExp.LIZ()) {
            Handler mainHandler = XQContext.INSTANCE.getMainHandler();
            Runnable runnable = this.u;
            if (runnable != null) {
                QmiHandler.removeCallbacks2(mainHandler, runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: X.0xJT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJII(name);
                }
            };
            this.u = runnable2;
            mainHandler.postDelayed(runnable2, RtcConfig.LIZLLL);
            return;
        }
        LJJII(name);
    }

    public final void LJJIJL(final String imUid, final InterfaceC1818870xK6 coreUser) {
        Boolean boolValueOf;
        XrEvnModel xrEvnModel;
        C1817340xHd c1817340xHd;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        AtomicBoolean canSwitchOntheCall;
        XrEvnModel xrEvnModel4;
        C1817210xHQ c1817210xHQ;
        XrEvnModel xrEvnModel5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveFirstVideoFrame.. gotFirstFrame = ");
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (xrEvnModel5 = xrRoomInfo.LJI) != null) {
            boolValueOf = Boolean.valueOf(xrEvnModel5.getGotFirstFrame());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null && !xrEvnModel.getGotFirstFrame()) {
            XrRoomInfo xrRoomInfo3 = this.c;
            if (xrRoomInfo3 != null && (c1817210xHQ = xrRoomInfo3.LJIIJJI) != null) {
                C1817210xHQ.LIZ(c1817210xHQ, "first_frame_draw", null, null, 6);
            }
            C1817200xHP.LIZJ(this.c, "receive_first_frame", "receive_first_video");
            C1817200xHP.LIZLLL(this.c, imUid);
            XrRoomInfo xrRoomInfo4 = this.c;
            if (xrRoomInfo4 != null && (xrEvnModel4 = xrRoomInfo4.LJI) != null) {
                xrEvnModel4.setGotFirstFrame(true);
            }
            XrRoomInfo xrRoomInfo5 = this.c;
            if (xrRoomInfo5 != null && (xrEvnModel3 = xrRoomInfo5.LJI) != null && (canSwitchOntheCall = xrEvnModel3.getCanSwitchOntheCall()) != null) {
                canSwitchOntheCall.set(true);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            XrRoomInfo xrRoomInfo6 = this.c;
            if (xrRoomInfo6 != null && (xrEvnModel2 = xrRoomInfo6.LJI) != null) {
                xrEvnModel2.setFirstFrameTime(Long.valueOf(jElapsedRealtime));
            }
            XrRoomInfo xrRoomInfo7 = this.c;
            if (xrRoomInfo7 != null && (c1817340xHd = xrRoomInfo7.LJJIJIIJIL) != null) {
                c1817340xHd.LIZLLL = jElapsedRealtime;
            }
        } else {
            C1817200xHP.LIZLLL(this.c, imUid);
        }
        final XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
        if (xrFusionTextureViewController != null) {
            Intrinsics.checkNotNullParameter(imUid, "imUid");
            Intrinsics.checkNotNullParameter(coreUser, "coreUser");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onReceiveFirstVideoFrame imUid: ");
            sb2.append(imUid);
            sb2.append(", textureView: ");
            sb2.append(coreUser.LIZ());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTextureViewController", StringBuilderCache.release(sb2), 1);
            C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrFusionTextureViewController$onReceiveFirstVideoFrame$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1828450xZY c1828450xZYLIZ = coreUser.LIZ();
                    if (c1828450xZYLIZ != null) {
                        XrFusionTextureViewController xrFusionTextureViewController2 = xrFusionTextureViewController;
                        String str = imUid;
                        xrFusionTextureViewController2.LIZIZ.put(str, c1828450xZYLIZ);
                        XrFusionTexturePresenter xrFusionTexturePresenter = xrFusionTextureViewController2.LIZJ;
                        if (xrFusionTexturePresenter != null) {
                            xrFusionTexturePresenter.LJJIFFI(Long.parseLong(str), CallerState.ACCEPTED, c1828450xZYLIZ, ModelUpdateReason.REMOTE_FRAME);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072 A[PHI: r3
      0x0072: PHI (r3v4 boolean) = (r3v1 boolean), (r3v0 boolean) binds: [B:33:0x008f, B:22:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086 A[PHI: r3
      0x0086: PHI (r3v2 boolean) = (r3v1 boolean), (r3v4 boolean), (r3v4 boolean), (r3v4 boolean) binds: [B:33:0x008f, B:24:0x0074, B:26:0x007e, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLL(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            X.0xIj r0 = X.C1818020xIj.LIZIZ
            X.0xJ6 r0 = r0.LIZ
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.xr.group.room.XrRoomInfo> r0 = X.C1817110xHG.LIZ
            com.bytedance.android.xr.group.room.XrRoomInfo r2 = X.C1817110xHG.LIZJ(r8)
            com.bytedance.android.xr.log.XrRtcLogger r5 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onStartInteractSuccess, roomId="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", currentRoomInfo="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6 = 0
            java.lang.String r4 = "XrFusionCallManager"
            r3 = 1
            X.C1822560xQ3.LIZLLL(r5, r6, r4, r0, r3)
            X.0xIX r1 = r7.Q
            if (r1 == 0) goto L42
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            boolean r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJIILLIIL()
            if (r0 == 0) goto L92
            com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum r0 = com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum.INTERACT
        L3f:
            r1.onCallJoinChannel(r0)
        L42:
            boolean r0 = X.C1814390xCs.LJ(r2)
            if (r0 != 0) goto L60
            if (r2 == 0) goto L8d
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r2.LIZJ
            if (r0 == 0) goto L8d
            com.bytedance.android.xr.xrsdk_api.business.VoipType r0 = r0.getVoipType()
            if (r0 == 0) goto L8d
            int r1 = r0.getValue()
            com.bytedance.android.xr.xrsdk_api.business.VoipType r0 = com.bytedance.android.xr.xrsdk_api.business.VoipType.VOIP_TYPE_AUDIO
            int r0 = r0.getValue()
            if (r1 != r0) goto L8d
        L60:
            java.lang.String r1 = "onStartInteractSuccess. onReceiveFirstAudioFrame."
            r0 = 4
            X.C1822560xQ3.LIZLLL(r5, r4, r1, r6, r0)
            if (r2 == 0) goto L8e
            X.0xDq r0 = r2.LJJIIZ
            if (r0 == 0) goto L8e
            boolean r0 = r0.LIZLLL()
            if (r0 != r3) goto L8e
        L72:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r2 = r2.LIZJ
            if (r2 == 0) goto L86
            long r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            java.lang.Long r0 = r2.getOtherImUid(r0)
            if (r0 == 0) goto L86
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L88
        L86:
            java.lang.String r1 = ""
        L88:
            java.lang.String r0 = "onStartInteractSuccess"
            r7.LJJIJIL(r1, r0, r3)
        L8d:
            return
        L8e:
            r3 = 0
            if (r2 == 0) goto L86
            goto L72
        L92:
            com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum r0 = com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum.CALLING
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallManager.LJLLLL(java.lang.String, java.lang.String):void");
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LLIIIJ(RemoteAudioPropertiesInfo[] speakers, int i) {
        Pair<String, Integer> pair;
        Intrinsics.checkNotNullParameter(speakers, "speakers");
        this.M = new Pair<>("", 0);
        for (RemoteAudioPropertiesInfo remoteAudioPropertiesInfo : speakers) {
            if (remoteAudioPropertiesInfo.audioPropertiesInfo.linearVolume >= this.M.getSecond().intValue()) {
                this.M = new Pair<>(remoteAudioPropertiesInfo.streamKey.userId, Integer.valueOf(remoteAudioPropertiesInfo.audioPropertiesInfo.linearVolume));
            }
        }
        if (this.M.getSecond().intValue() < this.N) {
            pair = new Pair<>(String.valueOf(XrUserManager.LIZJ()), Integer.valueOf(this.N));
        } else {
            pair = this.M;
        }
        InterfaceC1818530xJY interfaceC1818530xJY = this.K;
        if (interfaceC1818530xJY != null) {
            interfaceC1818530xJY.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.VOLUME_CHANGE.getValue(), new Pair(Long.valueOf(Long.parseLong(pair.getFirst())), pair.getSecond()));
        }
        XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
        if (xrFusionTextureViewController != null) {
            C1822620xQ9.LJ(new XrFusionTextureViewController$onParticipantAudioVolumeChanged$1(xrFusionTextureViewController, Long.parseLong(pair.getFirst()), pair.getSecond().intValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIL(java.lang.String r10, X.C1822660xQD r11) {
        /*
            r9 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "coreUser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            r5 = 0
            java.lang.String r1 = "XrFusionCallManager"
            java.lang.String r0 = "onFirstAudioFrame"
            r3 = 1
            X.C1822560xQ3.LIZLLL(r2, r5, r1, r0, r3)
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r9.c
            r8 = 0
            if (r0 == 0) goto L91
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L91
            java.lang.Long r0 = r0.getFromImUid()
            long r6 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto L91
            long r1 = r0.longValue()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L91
            r6 = 1
        L31:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r9.c
            boolean r4 = X.C1814390xCs.LJ(r0)
            com.bytedance.android.xr.group.room.XrRoomInfo r2 = r9.c
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r10)
            if (r0 == 0) goto L8e
            long r0 = r0.longValue()
        L43:
            boolean r2 = X.C1814390xCs.LJFF(r2, r0)
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r9.c
            if (r0 == 0) goto L66
            X.0xDq r1 = r0.LJJIIZ
            if (r1 == 0) goto L62
            boolean r0 = r1.LJII()
            if (r0 != 0) goto L61
            boolean r0 = r1.LJI()
            if (r0 != 0) goto L61
            boolean r0 = r1.LJ()
            if (r0 == 0) goto L62
        L61:
            r8 = 1
        L62:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r8)
        L66:
            if (r6 == 0) goto L8d
            if (r2 == r3) goto L6c
            if (r4 == 0) goto L8d
        L6c:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L8d
            com.bytedance.android.xferrari.context.XQContext r2 = com.bytedance.android.xferrari.context.XQContext.INSTANCE
            android.os.Handler r1 = r2.getMainHandler()
            X.0xEc r0 = r9.T
            boolean r0 = com.bytedance.qmi.handler.base.QmiHandler.hasCallbacks2(r1, r0)
            if (r0 != 0) goto L8d
            android.os.Handler r3 = r2.getMainHandler()
            X.0xEc r2 = r9.T
            r0 = 1000(0x3e8, double:4.94E-321)
            r3.postDelayed(r2, r0)
        L8d:
            return
        L8e:
            r0 = 0
            goto L43
        L91:
            r6 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallManager.LLIIL(java.lang.String, X.0xQD):void");
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void onConnectionStateChanged(int i, int i2) {
        Boolean boolValueOf;
        XrRoomInfo xrRoomInfo;
        AbstractC1814990xDq abstractC1814990xDq;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConnectionStateChanged, state=");
        sb.append(i);
        sb.append(", reason=");
        sb.append(i2);
        sb.append(", enableRtcHanupOnConnectionLost=");
        sb.append(((Boolean) this.f7387O.getValue()).booleanValue());
        sb.append(", isOnCall=");
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null) {
            boolValueOf = Boolean.valueOf(xrRoomInfo2.LJJIIZI());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        xrRtcLogger.LJI("XrFusionCallManager", StringBuilderCache.release(sb));
        if (((Boolean) this.f7387O.getValue()).booleanValue() && (xrRoomInfo = this.c) != null && xrRoomInfo.LJJIIZI() && i == ConnectionState.CONNECTION_STATE_LOST.getValue()) {
            C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "314", "rtc_connection_lost", 7);
            XrRoomInfo xrRoomInfo3 = this.c;
            if (xrRoomInfo3 != null && (abstractC1814990xDq = xrRoomInfo3.LJJIIZ) != null) {
                abstractC1814990xDq.LIZIZ(c1814420xCv);
            }
        }
    }

    @Override // X.InterfaceC1816770xGi
    public final void LIZLLL(String str, long j, RecordState status) {
        boolean z;
        XrFusionTexturePresenter xrFusionTexturePresenter;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecordStatusUpdate callId: ");
        sb.append(str);
        sb.append(", uid: ");
        sb.append(j);
        sb.append(", status: ");
        sb.append(status);
        String callId = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
        if (xrFusionTextureViewController != null) {
            XrRoomInfo xrRoomInfo = xrFusionTextureViewController.LIZ;
            if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                callId = serverRoom.getCallId();
            }
            if (Intrinsics.areEqual(str, callId) && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
                xrFusionTexturePresenter.LJJII(j, status);
            }
        }
        Iterator<InterfaceC1818240xJ5> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1818240xJ5 next = it.next();
            if (status == RecordState.IS_RECORDING) {
                z = true;
            } else {
                z = false;
            }
            next.LJ(z);
        }
    }

    @Override // X.InterfaceC1816770xGi
    public final void LIZJ(String str, long j, CameraState status) {
        RoomState roomState;
        ServerRoomParticipant serverRoomParticipantLJI;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantCameraStateChanged callId: ");
        sb.append(str);
        sb.append(",  state:");
        XrRoomInfo xrRoomInfo = this.c;
        String callId = null;
        if (xrRoomInfo != null) {
            roomState = xrRoomInfo.LJJIL;
        } else {
            roomState = null;
        }
        sb.append(roomState);
        sb.append(", uid: ");
        sb.append(j);
        sb.append(", status: ");
        sb.append(status);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        final XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 == null) {
            return;
        }
        ServerRoom serverRoom = xrRoomInfo2.LIZJ;
        if (serverRoom != null) {
            callId = serverRoom.getCallId();
        }
        if (!Intrinsics.areEqual(str, callId)) {
            return;
        }
        if (xrRoomInfo2.LJJ() && status == CameraState.CLOSE && C1814390xCs.LIZJ(xrRoomInfo2)) {
            xrRoomInfo2.LJI.setGotFirstFrame(true);
            C1817200xHP.LIZJ(xrRoomInfo2, "all_mute", "onParticipantCameraStateChanged");
        }
        XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
        if (xrFusionTextureViewController != null) {
            String strValueOf = String.valueOf(j);
            if (status == CameraState.CLOSE) {
                z2 = true;
            } else {
                z2 = false;
            }
            xrFusionTextureViewController.LJFF(strValueOf, z2);
        }
        if (j == XrUserManager.LIZJ()) {
            return;
        }
        XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
        String strValueOf2 = String.valueOf(j);
        xRLiveCoreController.getClass();
        if (!XRLiveCoreController.LJ(strValueOf2) || (serverRoomParticipantLJI = xrRoomInfo2.LJI(Long.valueOf(j))) == null) {
            return;
        }
        if (status == CameraState.CLOSE) {
            z = true;
        } else {
            z = false;
        }
        if (serverRoomParticipantLJI.isOnTheCall() && xrRoomInfo2.LJJIIZI() && z && xrRoomInfo2.LJJIJIL()) {
            XQContext.INSTANCE.getMainHandler().postDelayed(new Runnable() { // from class: X.0x9P
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (xrRoomInfo2.LJJIIZI()) {
                        XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11ba3d, ToastType.TYPE_NORMAL, null, 9);
                    }
                }
            }, 500L);
        }
    }

    public final void LJJIIJZLJL(String reason, String subReason, boolean z) {
        Boolean boolValueOf;
        String strLIZ;
        XrEvnModel xrEvnModel;
        AtomicBoolean useStatus;
        AbstractC1814990xDq abstractC1814990xDq;
        AbstractC1814990xDq abstractC1814990xDq2;
        AbstractC1814990xDq abstractC1814990xDq3;
        XrEvnModel xrEvnModel2;
        AtomicBoolean useStatus2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("endCalling, hasUsed = ");
        XrRoomInfo xrRoomInfo = this.c;
        Integer numValueOf = null;
        if (xrRoomInfo != null && (xrEvnModel2 = xrRoomInfo.LJI) != null && (useStatus2 = xrEvnModel2.getUseStatus()) != null) {
            boolValueOf = Boolean.valueOf(useStatus2.get());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(",  state = ");
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null && (abstractC1814990xDq3 = xrRoomInfo2.LJJIIZ) != null) {
            strLIZ = abstractC1814990xDq3.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(", reason = ");
        sb.append(reason);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null && (useStatus = xrEvnModel.getUseStatus()) != null && useStatus.get()) {
            XrRoomInfo xrRoomInfo4 = this.c;
            if (xrRoomInfo4 != null && (abstractC1814990xDq = xrRoomInfo4.LJJIIZ) != null) {
                if (!abstractC1814990xDq.LJFF() && !abstractC1814990xDq.LIZLLL()) {
                    if (abstractC1814990xDq.LJI()) {
                        numValueOf = Integer.valueOf(VoipStatus.REFUSED.getValue());
                    } else if (abstractC1814990xDq.LJ()) {
                        numValueOf = Integer.valueOf(VoipStatus.CANCELLED.getValue());
                    }
                } else {
                    numValueOf = Integer.valueOf(VoipStatus.TERMINATED.getValue());
                }
                C1814420xCv c1814420xCv = new C1814420xCv(z, null, numValueOf, reason, subReason, 2);
                XrRoomInfo xrRoomInfo5 = this.c;
                if (xrRoomInfo5 != null && (abstractC1814990xDq2 = xrRoomInfo5.LJJIIZ) != null) {
                    abstractC1814990xDq2.LIZIZ(c1814420xCv);
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this) {
            if (this.a) {
                return;
            }
            this.a = true;
            LJIJJLI(null);
        }
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LJLL(String uid, C1822660xQD coreUser, String str) {
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrEvnModel xrEvnModel;
        Set<String> rtcRoomParticipants;
        ServerRoom serverRoom;
        List<ServerRoomParticipant> participantList;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(coreUser, "coreUser");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserJoined, name=");
        sb.append(uid);
        Object obj = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (participantList = serverRoom.getParticipantList()) != null) {
            Iterator<T> it = participantList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(uid, String.valueOf(((ServerRoomParticipant) next).getUserId()))) {
                    obj = next;
                    break;
                }
            }
        }
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null && (rtcRoomParticipants = xrEvnModel.getRtcRoomParticipants()) != null) {
            rtcRoomParticipants.add(uid);
        }
        if (obj == null) {
            C1822620xQ9.LJFF(500L, new ALambdaS212S1100000_36(this, uid, 12));
        }
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            XrFeedShareSceneManager.LJJIJLIJ(uid);
            C1822620xQ9.LJFF(500L, new ALambdaS212S1100000_36(this, uid, 13));
            return;
        }
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 == null || (xrGameSceneManagerLJIJJLI = xrRoomInfo3.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI.LJII()) {
            return;
        }
        C1822620xQ9.LJFF(500L, new ALambdaS212S1100000_36(this, uid, 14));
    }

    public final void LJJIJIL(String str, String str2, boolean z) {
        boolean z2;
        RoomState roomState;
        Boolean boolValueOf;
        C1817340xHd c1817340xHd;
        ServerRoom serverRoom;
        ServerRoomParticipant serverRoomParticipant;
        Long lValueOf;
        long userImUid;
        ServerRoom serverRoom2;
        List<ServerRoomParticipant> participantList;
        Object next;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        C1817210xHQ c1817210xHQ;
        XrEvnModel xrEvnModel4;
        ServerRoom serverRoom3;
        VoipType voipType;
        if (!z) {
            return;
        }
        boolean zLJ = C1814390xCs.LJ(this.c);
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (serverRoom3 = xrRoomInfo.LIZJ) != null && (voipType = serverRoom3.getVoipType()) != null && voipType.getValue() == VoipType.VOIP_TYPE_AUDIO.getValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!zLJ && !z2) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveAudioCallFirstFrame，remoteUid=");
        sb.append(str);
        sb.append(",isAudioCall=");
        sb.append(true);
        sb.append(", curState=");
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null) {
            roomState = xrRoomInfo2.LJJIL;
        } else {
            roomState = null;
        }
        sb.append(roomState);
        sb.append(",envModel.gotFirstFrame = ");
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null && (xrEvnModel4 = xrRoomInfo3.LJI) != null) {
            boolValueOf = Boolean.valueOf(xrEvnModel4.getGotFirstFrame());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        xrRtcLogger.LJI("XrFusionCallManager", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfo4 = this.c;
        if (xrRoomInfo4 != null && (xrEvnModel = xrRoomInfo4.LJI) != null && !xrEvnModel.getGotFirstFrame()) {
            XrRoomInfo xrRoomInfo5 = this.c;
            if (xrRoomInfo5 != null && (c1817210xHQ = xrRoomInfo5.LJIIJJI) != null) {
                C1817210xHQ.LIZ(c1817210xHQ, "first_frame_draw", null, null, 6);
            }
            XrRoomInfo xrRoomInfo6 = this.c;
            if (xrRoomInfo6 != null && (xrEvnModel3 = xrRoomInfo6.LJI) != null) {
                xrEvnModel3.setGotFirstFrame(true);
            }
            XrRoomInfo xrRoomInfo7 = this.c;
            if (xrRoomInfo7 != null && (xrEvnModel2 = xrRoomInfo7.LJI) != null) {
                xrEvnModel2.setFirstFrameTime(Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
        XrRoomInfo xrRoomInfo8 = this.c;
        if (xrRoomInfo8 != null && (serverRoom = xrRoomInfo8.LIZJ) != null) {
            Integer callType = serverRoom.getCallType();
            int value = CallType.Call_TYPE_1V1.getValue();
            if (callType != null && callType.intValue() == value && (C1814390xCs.LIZJ(this.c) || C1814390xCs.LJ(this.c))) {
                XrRoomInfo xrRoomInfo9 = this.c;
                if (xrRoomInfo9 != null && (serverRoom2 = xrRoomInfo9.LIZJ) != null && (participantList = serverRoom2.getParticipantList()) != null) {
                    Iterator<T> it = participantList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(String.valueOf(((ServerRoomParticipant) next).getUserId()), str)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    serverRoomParticipant = (ServerRoomParticipant) next;
                } else {
                    serverRoomParticipant = null;
                }
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReceiveJoinRoomSucceed. onParticipantStatusChange uid = ");
                if (serverRoomParticipant != null) {
                    lValueOf = Long.valueOf(serverRoomParticipant.getUserImUid());
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                sb2.append(", updateAction = ");
                UpdateAction updateAction = UpdateAction.UPDATE;
                sb2.append(updateAction);
                sb2.append(", status=");
                VoipStatus voipStatus = VoipStatus.ACCEPTED;
                sb2.append(voipStatus.getValue());
                C1822560xQ3.LIZLLL(xrRtcLogger2, "XrFusionCallManager", StringBuilderCache.release(sb2), null, 4);
                XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
                if (xrFusionTextureViewController != null) {
                    if (serverRoomParticipant != null) {
                        userImUid = serverRoomParticipant.getUserImUid();
                    } else {
                        userImUid = 0;
                    }
                    xrFusionTextureViewController.LJ(updateAction, userImUid, voipStatus.getValue(), null);
                }
            }
        }
        C1817200xHP.LIZJ(this.c, "all_mute", str2);
        XrRoomInfo xrRoomInfo10 = this.c;
        if (xrRoomInfo10 != null && (c1817340xHd = xrRoomInfo10.LJJIJIIJIL) != null) {
            c1817340xHd.LIZJ = SystemClock.elapsedRealtime();
        }
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) throws Resources.NotFoundException {
        Uri uriLJIJI;
        IXRLiveCore iXRLiveCore;
        List<ServerRoomParticipant> listLJIILLIIL;
        ServerRoom serverRoom;
        Long otherImUid;
        long jLongValue;
        ServerRoom serverRoom2;
        Long otherImUid2;
        ServerRoom serverRoom3;
        XrRoomInfo xrRoomInfo;
        ServerRoom serverRoom4;
        VoipType voipType;
        IXQToastApi iXQToastApiLIZ;
        IXQToast iXQToastLIZIZ;
        XrFeedShareLocalInfo xrFeedShareLocalInfo;
        XrFeedShareLocalInfo xrFeedShareLocalInfo2;
        FeedShareRoomABInfo feedShareRoomABInfo;
        Integer mediaType;
        XrFeedShareLocalInfo xrFeedShareLocalInfo3;
        IXRLiveCore iXRLiveCore2;
        IXRLiveCore iXRLiveCore3;
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateChanged key: ");
        sb.append(toState);
        sb.append(", extras: ");
        sb.append(obj);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 == null) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", "onStateChanged key: roomInfo is Null", 1);
            return;
        }
        if ((xrRoomInfo2.LJI.getDelayFinishActivity() || xrRoomInfo2.LJI.isKefuCallV2()) && !XrHostInquireUtils.LIZJ() && !xrRoomInfo2.LJI.getCancelForEachOtherCall()) {
            C1814360xCp.LJFF(xrRoomInfo2, toState, obj);
        }
        int i = C1813660xBh.LIZIZ[toState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            xrRoomInfo2.LJI.setCallStartPoint(SystemClock.elapsedRealtime());
                            xrRoomInfo2.LJI.setCurrentTypeStartMs(SystemClock.elapsedRealtime());
                            if (xrRoomInfo2.LJIIIZ().LJ()) {
                                IXRLiveCore iXRLiveCore4 = this.e;
                                if (iXRLiveCore4 != null) {
                                    iXRLiveCore4.startAudioCapture();
                                }
                                xrRoomInfo2.LJI.setHasEnableLocalAudioOpened(true);
                            }
                            if (xrRoomInfo2.LJIIIZ().LIZLLL() && (iXRLiveCore3 = this.e) != null) {
                                iXRLiveCore3.startVideoCapture("tryPublishVideoStreamIfNeed");
                            }
                            C1817210xHQ c1817210xHQ = xrRoomInfo2.LJIIJJI;
                            if (c1817210xHQ != null) {
                                C1817210xHQ.LIZ(c1817210xHQ, "enable_local_audio", null, null, 6);
                            }
                            if (XrAudioOutputSwitch.LIZ()) {
                                AbstractC1814050xCK abstractC1814050xCK = xrRoomInfo2.LJIIIZ().LIZJ;
                                if (abstractC1814050xCK != null && (iXRLiveCore2 = this.e) != null) {
                                    iXRLiveCore2.switchOutputDevice(abstractC1814050xCK);
                                }
                            } else {
                                Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                                if (!C1812620xA1.LIZ().LJFF()) {
                                    C1812620xA1.LIZ().getClass();
                                    if (!SystemInteractManager.LJI() && (iXRLiveCore = this.e) != null) {
                                        iXRLiveCore.setEnableSpeakerphone(xrRoomInfo2.LJIIIZ().LJFF());
                                    }
                                }
                            }
                            if (((IXrConfigFetchApi) this.n.getValue()).LJIIJ()) {
                                XrFeedShareSceneManager.a.getClass();
                                if (XrFeedShareSceneManager.LJIILLIIL() && (xrFeedShareLocalInfo2 = XrFeedShareSceneManager.g) != null && (feedShareRoomABInfo = xrFeedShareLocalInfo2.LIZJ) != null && (mediaType = feedShareRoomABInfo.getMediaType()) != null && mediaType.intValue() == 1 && (xrFeedShareLocalInfo3 = XrFeedShareSceneManager.g) != null && !xrFeedShareLocalInfo3.LJIILJJIL) {
                                    XrFeedShareSceneManager.LJJJJZ(60, true);
                                }
                            }
                            XrFeedShareSceneManager.a.getClass();
                            if (((XrFeedShareSceneManager.LJIILLIIL() && (xrFeedShareLocalInfo = XrFeedShareSceneManager.g) != null && xrFeedShareLocalInfo.LJIIJJI == 0) || (xrRoomInfo2.LJIJJLI().LJII() && xrRoomInfo2.LJIJJLI().LJIIJJI == 0)) && (iXQToastApiLIZ = XQToastUtilsKt.LIZ()) != null && (iXQToastLIZIZ = iXQToastApiLIZ.LIZIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) != null) {
                                String string = XQContext.INSTANCE.getContextSecurity().getResources().getString(R.string.__res_0x7f11bab5);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                iXQToastLIZIZ.LIZ(string, false, false);
                            }
                            XrFeedShareSceneManager.LJIJJ();
                            if (C1814390xCs.LJ(xrRoomInfo2) && XrFeedShareSceneManager.LJJI()) {
                                this.V.trySwitchCamera();
                            }
                            LJJIIZ().postDelayed(new Runnable() { // from class: X.0xEL
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    XrFeedShareSceneManager.a.getClass();
                                    XrFeedShareSceneManager.LJIIIZ();
                                }
                            }, 1000L);
                            Lazy lazy2 = XrKefuMediaModeExp.LIZ;
                            XRLiveCoreController.a.getClass();
                            if (!XrKefuMediaModeExp.LIZ(XRLiveCoreController.e)) {
                                int i2 = AVNoticeManager.LIZ;
                                C1814570xDA.LIZJ("AVNoticeManager", "ringOnTheCall");
                                AVNoticeManager.LIZLLL().getClass();
                                C1819830xLe.LIZIZ("ringOnTheCall");
                                RingMode ringMode = RingMode.ON_THE_CALL;
                                AVNoticeManager.LJI = ringMode;
                                IXRLiveCore iXRLiveCore5 = XRLiveCoreController.d;
                                if (AVNoticeManager.LJIIIIZZ && iXRLiveCore5 != null) {
                                    iXRLiveCore5.getAudioPlayerAbility().stopEffect(AVNoticeManager.LIZ);
                                    iXRLiveCore5.getAudioPlayerAbility().playEffect(1006, AVNoticeManager.LIZJ, true, 1, 100);
                                    Unit unit = Unit.INSTANCE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("###ret ringOnTheCall = ");
                                    sb2.append(unit);
                                    C1814570xDA.LIZJ("AVNoticeManager", StringBuilderCache.release(sb2));
                                } else {
                                    RingPlayer ringPlayerLIZJ = AVNoticeManager.LIZJ();
                                    Context context = XQContext.INSTANCE.getContextSecurity();
                                    ringPlayerLIZJ.getClass();
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    ringPlayerLIZJ.LIZIZ(context, ringMode);
                                }
                            }
                            IXRLiveCore iXRLiveCore6 = XRLiveCoreController.d;
                            if (iXRLiveCore6 != null) {
                                iXRLiveCore6.toOnTheCall();
                            }
                            Iterator<InterfaceC1818240xJ5> it = this.d.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                it.next().LJIIL();
                            }
                            boolean zLJ = xrRoomInfo2.LJ();
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("isFeedShareFloatWindow 1=");
                            sb3.append(zLJ);
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, null, StringBuilderCache.release(sb3), 3);
                            boolean zLIZJ = C1814390xCs.LIZJ(this.c);
                            XrRoomInfo xrRoomInfo3 = this.c;
                            if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
                                Integer callType = serverRoom.getCallType();
                                int value = CallType.Call_TYPE_1V1.getValue();
                                if (callType != null && callType.intValue() == value && (C1814390xCs.LJ(this.c) || (((xrRoomInfo = this.c) != null && (serverRoom4 = xrRoomInfo.LIZJ) != null && (voipType = serverRoom4.getVoipType()) != null && voipType.getValue() == VoipType.VOIP_TYPE_AUDIO.getValue()) || zLIZJ))) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("@@onParticipantStatusChange uid=");
                                    XrRoomInfo xrRoomInfo4 = this.c;
                                    if (xrRoomInfo4 != null && (serverRoom3 = xrRoomInfo4.LIZJ) != null) {
                                        otherImUid = serverRoom3.getOtherImUid(XrUserManager.LIZJ());
                                    } else {
                                        otherImUid = null;
                                    }
                                    sb4.append(otherImUid);
                                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrFusionCallManager", StringBuilderCache.release(sb4), 1);
                                    XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
                                    if (xrFusionTextureViewController != null) {
                                        UpdateAction updateAction = UpdateAction.UPDATE;
                                        XrRoomInfo xrRoomInfo5 = this.c;
                                        if (xrRoomInfo5 != null && (serverRoom2 = xrRoomInfo5.LIZJ) != null && (otherImUid2 = serverRoom2.getOtherImUid(XrUserManager.LIZJ())) != null) {
                                            jLongValue = otherImUid2.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        xrFusionTextureViewController.LJ(updateAction, jLongValue, VoipStatus.ONTHECALL.getValue(), null);
                                    }
                                }
                            }
                            XrNoNetworkTimeoutMonitor xrNoNetworkTimeoutMonitor = (XrNoNetworkTimeoutMonitor) this.k.getValue();
                            C1813070xAk c1813070xAk = this.C;
                            xrNoNetworkTimeoutMonitor.getClass();
                            xrNoNetworkTimeoutMonitor.LIZ = XQContextImpl.LJIIIIZZ().isNetworkAvailable();
                            xrNoNetworkTimeoutMonitor.LIZIZ = c1813070xAk;
                            XQContextImpl.LJIIIIZZ().LIZ(xrNoNetworkTimeoutMonitor.LIZJ);
                            C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36(this, 118));
                            XrRoomInfo xrRoomInfo6 = this.c;
                            if (xrRoomInfo6 != null && (listLJIILLIIL = xrRoomInfo6.LJIILLIIL(Long.valueOf(XrUserManager.LIZJ()))) != null) {
                                for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                                    XrFusionTextureViewController xrFusionTextureViewController2 = this.f7370m;
                                    if (xrFusionTextureViewController2 != null) {
                                        xrFusionTextureViewController2.LJ(UpdateAction.UPDATE, serverRoomParticipant.getUserImUid(), serverRoomParticipant.getStatus(), null);
                                    }
                                }
                            }
                        }
                    } else {
                        LJIJ("onStateChanged");
                    }
                } else {
                    Iterator<InterfaceC1818240xJ5> it2 = this.d.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().LJI();
                    }
                }
            } else {
                Iterator<InterfaceC1818240xJ5> it3 = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    it3.next().LJJIFFI();
                }
            }
        } else {
            Iterator<InterfaceC1818240xJ5> it4 = this.d.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                it4.next().LJJIIJZLJL();
            }
        }
        RoomState.Companion.getClass();
        if (C1814930xDk.LIZ(toState)) {
            IXRLiveCore iXRLiveCore7 = this.e;
            if (iXRLiveCore7 != null) {
                iXRLiveCore7.stopAudioCapture();
            }
            C1817900xIX c1817900xIX = this.Q;
            if (c1817900xIX != null) {
                c1817900xIX.onCallEnd();
            }
            AVNoticeManager.LJIIIIZZ("toEndState");
            QmiHandler.removeCallbacks2(LJJIIZ(), LJIIL());
            QmiHandler.removeCallbacks2(LJJIIZ(), LJIIJJI());
        }
        if (C1814930xDk.LIZIZ(toState)) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, null, "end call and release MultiRtcManager", 3);
            XrRoomInfo xrRoomInfo7 = this.c;
            if (xrRoomInfo7 != null && (uriLJIJI = xrRoomInfo7.LJIJI()) != null) {
                new C1819770xLY();
                C1819770xLY.LIZ(uriLJIJI);
            }
            synchronized (this) {
                if (this.a) {
                    return;
                }
                this.a = true;
                LJIJJLI(obj);
            }
        }
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LJLLI(String name, C1822660xQD coreUser, RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        Boolean boolValueOf;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coreUser, "coreUser");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstVideoFrame. gotFirstFrame = ");
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            boolValueOf = Boolean.valueOf(xrEvnModel.getGotFirstFrame());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        LJJIJL(name, coreUser);
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LLIIZ(final int i, final int i2, String name, final boolean z) {
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(name, "name");
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && SystemClock.elapsedRealtime() - xrEvnModel.getStartAcceptTime() > 6000) {
            XQContext.INSTANCE.getMainHandler().post(new Runnable() { // from class: X.0xFf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<InterfaceC1818240xJ5> it = this.a.d.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LJJI(i, i2, null, z);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJIIJI(X.C1811500x8D r20, boolean r21, boolean r22, kotlin.jvm.functions.Function0 r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallManager.LJJIJIIJI(X.0x8D, boolean, boolean, kotlin.jvm.functions.Function0):boolean");
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LLILL(int i, int i2, long j, String msg, Object... params) throws JSONException {
        ServerRoom serverRoom;
        ServerRoom serverRoom2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        String roomId;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        ServerRoom serverRoom3;
        ServerRoom serverRoom4;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        C1818280xJ9.LIZ(msg, params);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveCore onError ");
        sb.append(i);
        sb.append(',');
        sb.append(i2);
        sb.append(',');
        sb.append(j);
        sb.append(',');
        sb.append(msg);
        String roomId2 = null;
        XrRtcLogger.LIZ.LJFF("XrFusionCallManager", StringBuilderCache.release(sb), null);
        if (i == 0) {
            if (i2 == -1) {
                LJJIIJZLJL("305", "rtc_error", true);
                return;
            }
            return;
        }
        if (i == 1) {
            XrRoomInfo xrRoomInfo = this.c;
            if (xrRoomInfo == null || (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ.LIZLLL()) {
                return;
            }
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            XrRoomInfo xrRoomInfo2 = this.c;
            if (xrRoomInfo2 != null && (serverRoom4 = xrRoomInfo2.LIZJ) != null) {
                roomId = serverRoom4.getRoomId();
            } else {
                roomId = null;
            }
            Integer numValueOf = Integer.valueOf((int) j);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("room_id", roomId);
                jSONObject.put("error_code", i2);
                jSONObject.put("error_code_2", numValueOf);
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, msg);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lcapfaie", "org/json/JSONException", ProfileManager.VERSION);
            }
            xrRtcMonitorHelper.getClass();
            XrRtcMonitorHelper.LJJJI("video_call_dev_capture_error", jSONObject, null, null);
            XrToast xrToast = XrToast.a;
            XrRoomInfo xrRoomInfo3 = this.c;
            if (xrRoomInfo3 != null && (serverRoom3 = xrRoomInfo3.LIZJ) != null) {
                roomId2 = serverRoom3.getRoomId();
            }
            XrToast.LIZLLL(xrToast, roomId2, R.string.__res_0x7f11bb0d, null, null, 12);
            XrRoomInfo xrRoomInfo4 = this.c;
            if (xrRoomInfo4 == null || (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo4.LJIIIZ()) == null) {
                return;
            }
            xrCollectDeviceManagerLJIIIZ2.LJIIIZ(4, "", false);
            return;
        }
        if (i != 2) {
            return;
        }
        if (i2 != -5005) {
            if (i2 != -5003) {
                if (i2 != -5002) {
                    return;
                }
            } else {
                XrToast xrToast2 = XrToast.a;
                XrRoomInfo xrRoomInfo5 = this.c;
                if (xrRoomInfo5 != null && (serverRoom2 = xrRoomInfo5.LIZJ) != null) {
                    roomId2 = serverRoom2.getRoomId();
                }
                XrToast.LIZLLL(xrToast2, roomId2, R.string.__res_0x7f11bb10, null, null, 12);
                return;
            }
        }
        XrToast xrToast3 = XrToast.a;
        XrRoomInfo xrRoomInfo6 = this.c;
        if (xrRoomInfo6 != null && (serverRoom = xrRoomInfo6.LIZJ) != null) {
            roomId2 = serverRoom.getRoomId();
        }
        XrToast.LIZLLL(xrToast3, roomId2, R.string.__res_0x7f11bb10, null, null, 12);
        LJJIIJZLJL("411", "open_mic_failed", true);
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJIILJJIL(String str, UpdateAction updateAction, long j, int i, Integer num) {
        String strLIZ;
        RoomRole roomRole;
        String callId;
        String callId2;
        XrRoomInfo xrRoomInfo;
        AbstractC1814990xDq abstractC1814990xDq;
        AbstractC1814990xDq abstractC1814990xDq2;
        XrEvnModel xrEvnModel;
        AbstractC1814990xDq abstractC1814990xDq3;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        ServerRoom serverRoom;
        List<ServerRoomParticipant> participantList;
        ServerRoom serverRoom2;
        AbstractC1814990xDq abstractC1814990xDq4;
        RoomRole roomRole2;
        C1817340xHd c1817340xHd;
        AbstractC1814990xDq abstractC1814990xDq5;
        AbstractC1814990xDq abstractC1814990xDq6;
        XrRoomInfo xrRoomInfo2;
        int i2;
        List<ServerRoomParticipant> participantList2;
        String callId3;
        AbstractC1814990xDq abstractC1814990xDq7;
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantStatusChange callId: ");
        sb.append(str);
        sb.append(", updateAction: ");
        sb.append(updateAction);
        sb.append(", uid: ");
        sb.append(j);
        sb.append(", status: ");
        sb.append(i);
        sb.append(", index = ");
        sb.append(num);
        sb.append("currentStatus: ");
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null && (abstractC1814990xDq7 = xrRoomInfo3.LJJIIZ) != null) {
            strLIZ = abstractC1814990xDq7.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(", role: ");
        XrRoomInfo xrRoomInfo4 = this.c;
        if (xrRoomInfo4 != null) {
            roomRole = xrRoomInfo4.LIZ;
        } else {
            roomRole = null;
        }
        sb.append(roomRole);
        sb.append(',');
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        int i3 = C1813660xBh.LIZJ[updateAction.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                XrRoomInfo xrRoomInfo5 = this.c;
                if (xrRoomInfo5 != null) {
                    ServerRoom serverRoom3 = xrRoomInfo5.LIZJ;
                    if (serverRoom3 != null) {
                        callId3 = serverRoom3.getCallId();
                    } else {
                        callId3 = null;
                    }
                    if (Intrinsics.areEqual(str, callId3) && xrRoomInfo5.LJJIIZ() && xrRoomInfo5.LJJII()) {
                        QmiHandler.removeCallbacks2(LJJIIZ(), LJIIL());
                        LJJIIZ().postDelayed(LJIIL(), ((Number) RtcConfig.LIZJ.getValue()).longValue());
                        if (xrRoomInfo5.LJIILJJIL() == 2) {
                            LJJIIZ().postDelayed(LJIIJJI(), 30000L);
                        }
                        C1818250xJ6 c1818250xJ6 = C1818020xIj.LIZIZ.LIZ;
                        c1818250xJ6.getClass();
                        if (!xrRoomInfo5.LJ && xrRoomInfo5.LJI.getCallerPreJoinRoom()) {
                            c1818250xJ6.LIZ.post(c1818250xJ6.LIZLLL);
                        }
                        QmiHandler.removeCallbacks2(c1818250xJ6.LIZ, c1818250xJ6.LIZIZ);
                        c1818250xJ6.LIZ.postDelayed(c1818250xJ6.LIZIZ, c1818250xJ6.LIZJ);
                    }
                }
            }
        } else {
            XrRoomInfo xrRoomInfo6 = this.c;
            if (xrRoomInfo6 != null) {
                ServerRoom serverRoom4 = xrRoomInfo6.LIZJ;
                if (serverRoom4 != null) {
                    callId = serverRoom4.getCallId();
                } else {
                    callId = null;
                }
                int iLJIILJJIL = xrRoomInfo6.LJIILJJIL();
                if (Intrinsics.areEqual(str, callId) && iLJIILJJIL < 2) {
                    if (xrRoomInfo6.LJJIIZ()) {
                        AVNoticeManager.LJFF("onCallerStatusChange");
                    }
                    C1818020xIj.LIZIZ.LIZ.getClass();
                    if (xrRoomInfo6.LJ) {
                        XRLiveCoreController.a.getClass();
                        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                        if (iXRLiveCore != null) {
                            iXRLiveCore.leaveRoom();
                        }
                    }
                }
            }
        }
        XrRoomInfo xrRoomInfo7 = this.c;
        if (xrRoomInfo7 != null && xrRoomInfo7.LJIILJJIL() > 2) {
            xrRoomInfo7.LJI.setHasSwitchGroupCall(true);
        }
        Iterator<InterfaceC1818240xJ5> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJFF(updateAction, j);
        }
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        this.c = C1817110xHG.LIZJ(str);
        if (FeedLiveSpringSetting.INSTANCE.isMobEnable() && (xrRoomInfo2 = this.c) != null) {
            ServerRoom serverRoom5 = xrRoomInfo2.LIZJ;
            if (serverRoom5 == null || (participantList2 = serverRoom5.getParticipantList()) == null || ((participantList2 instanceof Collection) && participantList2.isEmpty())) {
                i2 = 0;
            } else {
                Iterator<T> it2 = participantList2.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if (((ServerRoomParticipant) it2.next()).isOnTheCall() && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            xrRoomInfo2.LJJIJIL = Math.max(xrRoomInfo2.LJJIJIL, i2);
        }
        if (j != XrUserManager.LIZJ()) {
            XrRoomInfo xrRoomInfo8 = this.c;
            if (xrRoomInfo8 != null) {
                roomRole2 = xrRoomInfo8.LIZ;
            } else {
                roomRole2 = null;
            }
            if (roomRole2 == RoomRole.CALLER && (i == VoipStatus.ACCEPTED.getValue() || i == VoipStatus.ONTHECALL.getValue())) {
                XrRoomInfo xrRoomInfo9 = this.c;
                if (xrRoomInfo9 != null && (abstractC1814990xDq5 = xrRoomInfo9.LJJIIZ) != null && abstractC1814990xDq5.LJ()) {
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrFusionCallManager", "onParticipantStatusChange. onUserJoinOrFirstFrame.", 1);
                    LJJIIZI();
                    XrRoomInfo xrRoomInfo10 = this.c;
                    if (xrRoomInfo10 != null && (abstractC1814990xDq6 = xrRoomInfo10.LJJIIZ) != null) {
                        abstractC1814990xDq6.LJIILL();
                    }
                }
                XrRoomInfo xrRoomInfo11 = this.c;
                if (xrRoomInfo11 != null && (c1817340xHd = xrRoomInfo11.LJJIJIIJIL) != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (c1817340xHd.LIZIZ <= 0) {
                        c1817340xHd.LIZIZ = jElapsedRealtime;
                    }
                }
            }
        }
        XrRoomInfo xrRoomInfo12 = this.c;
        if (xrRoomInfo12 != null && (abstractC1814990xDq4 = xrRoomInfo12.LJJIIZ) != null && abstractC1814990xDq4.LJFF() && j != XrUserManager.LIZJ() && (i == VoipStatus.ACCEPTED.getValue() || i == VoipStatus.ONTHECALL.getValue())) {
            C1818020xIj c1818020xIj = C1818020xIj.LIZIZ;
            XrRoomInfo xrRoomInfo13 = this.c;
            C1818250xJ6 c1818250xJ62 = c1818020xIj.LIZ;
            c1818250xJ62.getClass();
            if (xrRoomInfo13 != null) {
                if (!xrRoomInfo13.LJ) {
                    XRLiveCoreController.a.getClass();
                    IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
                    if (iXRLiveCore2 != null) {
                        iXRLiveCore2.reJoinRoom();
                    }
                }
                QmiHandler.removeCallbacks2(c1818250xJ62.LIZ, c1818250xJ62.LIZIZ);
            }
        }
        XrRoomInfo xrRoomInfo14 = this.c;
        if (xrRoomInfo14 != null && (serverRoom2 = xrRoomInfo14.LIZJ) != null) {
            callId2 = serverRoom2.getCallId();
        } else {
            callId2 = null;
        }
        if (Intrinsics.areEqual(str, callId2)) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onParticipantStatusChange. uid = ");
            sb2.append(j);
            sb2.append(", updateAction = ");
            sb2.append(updateAction);
            sb2.append(", status = ");
            sb2.append(i);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrFusionCallManager", StringBuilderCache.release(sb2), 1);
            XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
            if (xrFusionTextureViewController != null) {
                xrFusionTextureViewController.LJ(updateAction, j, i, num);
            }
        }
        RoomRole roomRole3 = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrFusionCallManager", "endRoomCheck.", 1);
        XrRoomInfo xrRoomInfo15 = this.c;
        if (xrRoomInfo15 != null) {
            roomRole3 = xrRoomInfo15.LIZ;
        }
        if (roomRole3 == RoomRole.CALLER && (xrRoomInfo = this.c) != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq.LJ() && updateAction == UpdateAction.DELETE) {
            XrRoomInfo xrRoomInfo16 = this.c;
            if (xrRoomInfo16 != null && (serverRoom = xrRoomInfo16.LIZJ) != null && (participantList = serverRoom.getParticipantList()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : participantList) {
                    Long userId = ((ServerRoomParticipant) obj).getUserId();
                    long jLIZJ = XrUserManager.LIZJ();
                    if (userId == null || userId.longValue() != jLIZJ) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    return;
                }
            }
            XrFeedShareSceneManager.a.getClass();
            if (!XrFeedShareSceneManager.LJIILLIIL()) {
                XrRoomInfo xrRoomInfo17 = this.c;
                if (xrRoomInfo17 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo17.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII()) {
                    return;
                }
                XrRoomInfo xrRoomInfo18 = this.c;
                if (xrRoomInfo18 != null && (xrEvnModel = xrRoomInfo18.LJI) != null && xrEvnModel.isToolPanelOpen()) {
                    XrRoomInfo xrRoomInfo19 = this.c;
                    if (xrRoomInfo19 == null || (abstractC1814990xDq3 = xrRoomInfo19.LJJIIZ) == null) {
                        return;
                    }
                    abstractC1814990xDq3.LJIIZILJ(false, null);
                    return;
                }
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "201", "all_user_hung_up", 3);
                XrRoomInfo xrRoomInfo20 = this.c;
                if (xrRoomInfo20 == null || (abstractC1814990xDq2 = xrRoomInfo20.LJJIIZ) == null) {
                    return;
                }
                abstractC1814990xDq2.LIZIZ(c1814420xCv);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x031e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJJIJ(final X.C1811500x8D r11, com.bytedance.android.xr.fusion.presenter.AVCallPresenter r12, com.bytedance.android.xr.fusion.AvCallViewDelegate r13, com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum r14, com.bytedance.android.xr.group.room.XrRoomInfo r15) {
        /*
            Method dump skipped, instructions count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallManager.LJJIJ(X.0x8D, com.bytedance.android.xr.fusion.presenter.AVCallPresenter, com.bytedance.android.xr.fusion.AvCallViewDelegate, com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum, com.bytedance.android.xr.group.room.XrRoomInfo):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(android.app.Activity r21, java.lang.String r22, boolean r23, java.lang.String r24, java.lang.Boolean r25) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallManager.LJJIJIIJIL(android.app.Activity, java.lang.String, boolean, java.lang.String, java.lang.Boolean):void");
    }

    public final void LJJIII(final Activity activity, boolean z, final RoundKornerFrameLayout roundKornerFrameLayout, boolean z2, boolean z3, final boolean z4, boolean z5, final Function0<Unit> animFinish) throws JSONException {
        int size;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        boolean z6;
        C1815130xE4 c1815130xE4LJIILIIL;
        ViewGroup rootView;
        View viewLJIILL;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ3;
        XrFusionTexturePresenter xrFusionTexturePresenter;
        Boolean boolValueOf;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ4;
        C1817880xIV c1817880xIV;
        List<ServerRoomParticipant> listLJIILL;
        Intrinsics.checkNotNullParameter(animFinish, "animFinish");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configFloatWindow, isShow=");
        sb.append(z);
        sb.append(", enableFloatWindowCameraCapture=");
        sb.append(XrtcFloatWindowDowngradeHelper.LIZIZ());
        xrRtcLogger.LJI("XrFusionCallManager", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (listLJIILL = xrRoomInfo.LJIILL()) != null) {
            size = listLJIILL.size();
        } else {
            size = 1;
        }
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null) {
            xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ();
        } else {
            xrCollectDeviceManagerLJIIIZ = null;
        }
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null && (c1817880xIV = xrRoomInfo3.LJIIJ) != null) {
            XrRoomInfo xrRoomInfo4 = this.c;
            if (xrRoomInfo4 != null) {
                xrRoomInfo4.LJIIZILJ();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_full", !z ? 1 : 0);
            String str = c1817880xIV.a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("room_id", str);
            C1817880xIV.LJII(new DefaultXReadableMapImpl(jSONObject), "im.onKefuCallWindowChanged");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C1817880xIV.LIZJ("im.onKefuCallWindowChanged", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        if (z) {
            if (xrCollectDeviceManagerLJIIIZ != null) {
                XrRoomInfo xrRoomInfo5 = this.c;
                if (xrRoomInfo5 != null && (xrCollectDeviceManagerLJIIIZ4 = xrRoomInfo5.LJIIIZ()) != null) {
                    boolValueOf = Boolean.valueOf(xrCollectDeviceManagerLJIIIZ4.LIZLLL());
                } else {
                    boolValueOf = null;
                }
                xrCollectDeviceManagerLJIIIZ.LJ = boolValueOf;
                if (Intrinsics.areEqual(xrCollectDeviceManagerLJIIIZ.LJ, Boolean.TRUE)) {
                    if (!XrtcFloatWindowDowngradeHelper.LIZIZ()) {
                        xrCollectDeviceManagerLJIIIZ.LJIIIZ(3, "", false);
                    }
                    IXRLiveCore iXRLiveCore = this.e;
                    if (iXRLiveCore != null) {
                        iXRLiveCore.downGrade(true, size, null);
                    }
                }
            }
            XrFusionTextureViewController xrFusionTextureViewController = this.f7370m;
            if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
                xrFusionTexturePresenter.LJ();
            }
            if (z3 && C19590911e4.LJFF(XQContext.INSTANCE.getContextSecurity()) && !z4) {
                if (activity != null && roundKornerFrameLayout != null) {
                    LJJI(true, z2, true, z5, false, false, false, null, new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.XrAvCallManager$configFloatWindow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            C1815130xE4 c1815130xE4LJIILIIL2;
                            ViewGroup rootView2;
                            View viewLJIILL2;
                            Integer numValueOf;
                            Integer numValueOf2;
                            ZoomAnimHelper zoomAnimHelper = ZoomAnimHelper.LIZ;
                            IXrFloatWindow iXrFloatWindow = XrCallingFloatWindowController.b;
                            if (iXrFloatWindow != null) {
                                c1815130xE4LJIILIIL2 = iXrFloatWindow.LJIILIIL();
                            } else {
                                c1815130xE4LJIILIIL2 = null;
                            }
                            IXrFloatWindow iXrFloatWindow2 = XrCallingFloatWindowController.b;
                            if (iXrFloatWindow2 != null) {
                                rootView2 = iXrFloatWindow2.getRootView();
                            } else {
                                rootView2 = null;
                            }
                            IXrFloatWindow iXrFloatWindow3 = XrCallingFloatWindowController.b;
                            if (iXrFloatWindow3 != null) {
                                viewLJIILL2 = iXrFloatWindow3.LJIILL();
                            } else {
                                viewLJIILL2 = null;
                            }
                            Activity activity2 = activity;
                            final RoundKornerFrameLayout view = roundKornerFrameLayout;
                            final ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(this, (XrAvCallManager) animFinish, (Function0<Unit>) 45);
                            ALambdaS147S0110000_36 aLambdaS147S0110000_36 = new ALambdaS147S0110000_36(this, z4, 13);
                            zoomAnimHelper.getClass();
                            Intrinsics.checkNotNullParameter(activity2, "activity");
                            Intrinsics.checkNotNullParameter(view, "view");
                            if (c1815130xE4LJIILIIL2 != null) {
                                activity2.getWindow().setBackgroundDrawableResource(R.color.transparent);
                                Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
                                Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
                                Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.0f, 0.0f, 1.0f, 1.0f);
                                Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
                                final float width = (c1815130xE4LJIILIIL2.LIZJ + (c1815130xE4LJIILIIL2.LIZ / 2)) - (view.getWidth() / 2);
                                final float height = (c1815130xE4LJIILIIL2.LIZLLL + (c1815130xE4LJIILIIL2.LIZIZ / 2)) - (view.getHeight() / 2);
                                view.setPivotX(view.getWidth() / 2);
                                view.setPivotY(view.getHeight() / 2);
                                ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setInterpolator(interpolatorCreate);
                                long j = 420;
                                valueAnimatorOfFloat.setDuration(j * ZoomAnimHelper.LIZ());
                                if (rootView2 != null) {
                                    rootView2.setAlpha(0.0f);
                                }
                                if (viewLJIILL2 != null) {
                                    viewLJIILL2.setAlpha(0.0f);
                                }
                                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("animZoomToCloseNew, floatView width = ");
                                if (rootView2 != null) {
                                    numValueOf = Integer.valueOf(rootView2.getMeasuredWidth());
                                } else {
                                    numValueOf = null;
                                }
                                sb2.append(numValueOf);
                                sb2.append(", height = ");
                                if (rootView2 != null) {
                                    numValueOf2 = Integer.valueOf(rootView2.getMeasuredHeight());
                                } else {
                                    numValueOf2 = null;
                                }
                                sb2.append(numValueOf2);
                                sb2.append(", params.width = ");
                                sb2.append(c1815130xE4LJIILIIL2.LIZ);
                                sb2.append(", params.height = ");
                                sb2.append(c1815130xE4LJIILIIL2.LIZIZ);
                                sb2.append(", params.x = ");
                                sb2.append(c1815130xE4LJIILIIL2.LIZJ);
                                sb2.append(", params.y = ");
                                sb2.append(c1815130xE4LJIILIIL2.LIZLLL);
                                sb2.append(", bgView = ");
                                sb2.append(viewLJIILL2);
                                sb2.append(", view = ");
                                sb2.append(view.getVisibility());
                                sb2.append(", ");
                                sb2.append(view.getAlpha());
                                String strRelease = StringBuilderCache.release(sb2);
                                XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                                xrRtcLogger3.LIZLLL(C1817510xHu.LIZIZ(), "csj_debug_view", strRelease);
                                final C1815130xE4 c1815130xE4 = c1815130xE4LJIILIIL2;
                                final ViewGroup viewGroup = rootView2;
                                final View view2 = viewLJIILL2;
                                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xE1
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        int width2 = view.getWidth();
                                        int height2 = view.getHeight();
                                        if (width2 != 0 && height2 != 0) {
                                            Object animatedValue = it.getAnimatedValue();
                                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                            float fFloatValue = ((Float) animatedValue).floatValue();
                                            view.setTranslationX(width * fFloatValue);
                                            view.setTranslationY(height * fFloatValue);
                                            int width3 = view.getWidth();
                                            float f = 1 - fFloatValue;
                                            float f2 = (((width3 - r1) * f) + c1815130xE4.LIZ) / width2;
                                            int height3 = view.getHeight();
                                            int i = c1815130xE4.LIZIZ;
                                            view.setScaleX(f2);
                                            view.setScaleY((((height3 - i) * f) + i) / height2);
                                            ZoomAnimHelper.LIZ.getClass();
                                            view.setCornerRadius(ZoomAnimHelper.LIZJ * fFloatValue);
                                            C1815130xE4 c1815130xE42 = c1815130xE4;
                                            int i2 = c1815130xE42.LIZ;
                                            int i3 = AbstractC1815110xE2.a * 2;
                                            float f3 = i2 - i3;
                                            float f4 = (((width2 - r2) * f) + f3) / f3;
                                            int i4 = c1815130xE42.LIZIZ - i3;
                                            float f5 = (height2 - i4) * f;
                                            float f6 = i4;
                                            float f7 = (f5 + f6) / f6;
                                            View view3 = viewGroup;
                                            if (view3 != null) {
                                                view3.setScaleX(f4);
                                            }
                                            View view4 = view2;
                                            if (view4 != null) {
                                                view4.setScaleX(1.0f / f4);
                                            }
                                            View view5 = viewGroup;
                                            if (view5 != null) {
                                                view5.setScaleY(f7);
                                            }
                                            View view6 = view2;
                                            if (view6 != null) {
                                                view6.setScaleY(1.0f / f7);
                                            }
                                            View view7 = viewGroup;
                                            if (view7 != null) {
                                                view7.setTranslationX((-f) * width);
                                            }
                                            View view8 = viewGroup;
                                            if (view8 != null) {
                                                view8.setTranslationY((-f) * height);
                                            }
                                            XrRtcLogger xrRtcLogger4 = XrRtcLogger.LIZ;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("floatViewScaleX = ");
                                            sb3.append(f4);
                                            sb3.append(", params.width = ");
                                            sb3.append(c1815130xE4.LIZ);
                                            sb3.append(", params.height = ");
                                            sb3.append(c1815130xE4.LIZIZ);
                                            String strRelease2 = StringBuilderCache.release(sb3);
                                            XrRtcLogger xrRtcLogger5 = XrRtcLogger.LIZ;
                                            C1817510xHu c1817510xHu2 = C1817510xHu.LIZ;
                                            xrRtcLogger5.LIZLLL(C1817510xHu.LIZIZ(), "csj_debug_view", strRelease2);
                                            return;
                                        }
                                        XrRtcLogger xrRtcLogger6 = XrRtcLogger.LIZ;
                                        XrRtcLogger.LIZ.LJFF("animZoomToCloseNew", "viewWidth or view Height is zero.", null);
                                    }
                                });
                                ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(1.0f, 0.0f);
                                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS211S0200000_4(view, rootView2, 3));
                                valueAnimatorOfFloat2.setInterpolator(interpolatorCreate);
                                valueAnimatorOfFloat2.setDuration(ZoomAnimHelper.LIZ() * j);
                                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS161S0300000_1(viewLJIILL2, booleanRef, aLambdaS147S0110000_36, 0));
                                valueAnimatorOfFloat3.setStartDelay(100L);
                                valueAnimatorOfFloat3.setInterpolator(interpolatorCreate2);
                                valueAnimatorOfFloat3.setDuration(CameraPositionSearchWaitTime.DEFAULT * ZoomAnimHelper.LIZ());
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03al
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        super.onAnimationEnd(animation);
                                        aLambdaS561S0200000_36.invoke();
                                    }
                                });
                                animatorSet.start();
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                return;
            }
            LJJI(true, z2, true, z5, z4, false, false, new ALambdaS147S0110000_36(this, z4, 14), null);
            animFinish.invoke();
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        XrRoomInfo xrRoomInfo6 = this.c;
        if (xrRoomInfo6 != null && (xrCollectDeviceManagerLJIIIZ3 = xrRoomInfo6.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ3.LJFF) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (xrCollectDeviceManagerLJIIIZ != null && Intrinsics.areEqual(xrCollectDeviceManagerLJIIIZ.LJ, Boolean.TRUE) && !z6) {
            if (!XrtcFloatWindowDowngradeHelper.LIZIZ()) {
                xrCollectDeviceManagerLJIIIZ.LJIIIZ(3, "", true);
            } else {
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
                if (iXRLiveCore2 != null) {
                    Float realCaptureFps = iXRLiveCore2.getRealCaptureFps();
                    if (Intrinsics.areEqual(realCaptureFps, 0.0f)) {
                        C1814770xDU.f3758Y.getClass();
                        String str2 = C1814770xDU.Z;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("configFloatWindow, float window to full screen, getRealCaptureFps=");
                        sb2.append(realCaptureFps);
                        xrRtcLogger.LJI(str2, StringBuilderCache.release(sb2));
                        iXRLiveCore2.stopVideoCapture("tryRestartVideoCapture");
                        iXRLiveCore2.startVideoCapture("tryRestartVideoCapture");
                    }
                }
            }
            IXRLiveCore iXRLiveCore3 = this.e;
            if (iXRLiveCore3 != null) {
                iXRLiveCore3.downGrade(false, size, null);
            }
            XrRoomInfo xrRoomInfo7 = this.c;
            if (xrRoomInfo7 != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo7.LJIIIZ()) != null) {
                xrCollectDeviceManagerLJIIIZ2.LJ = null;
            }
            booleanRef.element = true;
        }
        if (z3) {
            if (activity != null && roundKornerFrameLayout != null) {
                ZoomAnimHelper zoomAnimHelper = ZoomAnimHelper.LIZ;
                IXrFloatWindow iXrFloatWindow = XrCallingFloatWindowController.b;
                if (iXrFloatWindow != null) {
                    c1815130xE4LJIILIIL = iXrFloatWindow.LJIILIIL();
                } else {
                    c1815130xE4LJIILIIL = null;
                }
                IXrFloatWindow iXrFloatWindow2 = XrCallingFloatWindowController.b;
                if (iXrFloatWindow2 != null) {
                    rootView = iXrFloatWindow2.getRootView();
                } else {
                    rootView = null;
                }
                IXrFloatWindow iXrFloatWindow3 = XrCallingFloatWindowController.b;
                if (iXrFloatWindow3 != null) {
                    viewLJIILL = iXrFloatWindow3.LJIILL();
                } else {
                    viewLJIILL = null;
                }
                final ALambdaS47S0310000_36 aLambdaS47S0310000_36 = new ALambdaS47S0310000_36(booleanRef, (Ref.BooleanRef) this, (XrAvCallManager) z2, (boolean) animFinish, (Function0<Unit>) 2);
                zoomAnimHelper.getClass();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("zoomToFullScreen, onFloatWindowZoomAnimStart, voipPanel=");
                sb3.append((Object) null);
                xrRtcLogger.LJI("ZoomAnimHelper", StringBuilderCache.release(sb3));
                if (rootView == null || c1815130xE4LJIILIIL == null) {
                    return;
                }
                activity.getWindow().setBackgroundDrawableResource(R.color.transparent);
                if (rootView.getWidth() == 0 || rootView.getHeight() == 0) {
                    return;
                }
                Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
                Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.0f, 0.0f, 1.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
                int i = c1815130xE4LJIILIIL.LIZ;
                int i2 = AbstractC1815110xE2.a * 2;
                final int i3 = i - i2;
                final int i4 = c1815130xE4LJIILIIL.LIZIZ - i2;
                final Ref.IntRef intRef = new Ref.IntRef();
                int width = roundKornerFrameLayout.getWidth();
                intRef.element = width;
                if (width <= 0) {
                    intRef.element = UIUtils.getScreenWidth(activity);
                }
                final Ref.IntRef intRef2 = new Ref.IntRef();
                int height = roundKornerFrameLayout.getHeight();
                intRef2.element = height;
                if (height <= 0) {
                    intRef2.element = C1822370xPk.LIZJ(activity);
                }
                final int width2 = (intRef.element / 2) - (c1815130xE4LJIILIIL.LIZJ + (rootView.getWidth() / 2));
                final int height2 = (intRef2.element / 2) - (c1815130xE4LJIILIIL.LIZLLL + (rootView.getHeight() / 2));
                roundKornerFrameLayout.setAlpha(0.0f);
                ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setInterpolator(interpolatorCreate);
                long j = 420;
                valueAnimatorOfFloat.setDuration(j * ZoomAnimHelper.LIZ());
                final View view = viewLJIILL;
                final ViewGroup viewGroup = rootView;
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xE0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        viewGroup.setTranslationX(width2 * fFloatValue);
                        viewGroup.setTranslationY(height2 * fFloatValue);
                        int i5 = intRef.element;
                        float f = (i5 - r0) * fFloatValue;
                        float f2 = i3;
                        float f3 = (f + f2) / f2;
                        int i6 = intRef2.element;
                        float f4 = (i6 - r0) * fFloatValue;
                        float f5 = i4;
                        float f6 = (f4 + f5) / f5;
                        viewGroup.setScaleX(f3);
                        viewGroup.setScaleY(f6);
                        View view2 = view;
                        if (view2 != null) {
                            view2.setScaleX(1 / f3);
                        }
                        View view3 = view;
                        if (view3 != null) {
                            view3.setScaleY(1 / f6);
                        }
                        roundKornerFrameLayout.setScaleX((((r4 - r2) * fFloatValue) + i3) / intRef.element);
                        roundKornerFrameLayout.setScaleY((((r4 - r2) * fFloatValue) + i4) / intRef2.element);
                        float f7 = 1 - fFloatValue;
                        roundKornerFrameLayout.setTranslationX((-width2) * f7);
                        roundKornerFrameLayout.setTranslationY((-height2) * f7);
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("floatViewScaleX = ");
                        sb4.append(f3);
                        String strRelease = StringBuilderCache.release(sb4);
                        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                        xrRtcLogger3.LIZLLL(C1817510xHu.LIZIZ(), "csj_debug_view", strRelease);
                    }
                });
                ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS208S0200000_1(rootView, roundKornerFrameLayout, 8));
                valueAnimatorOfFloat2.setInterpolator(interpolatorCreate);
                valueAnimatorOfFloat2.setDuration(ZoomAnimHelper.LIZ() * j);
                ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1(viewLJIILL, 69));
                valueAnimatorOfFloat3.setInterpolator(interpolatorCreate2);
                valueAnimatorOfFloat3.setDuration(CameraPositionSearchWaitTime.DEFAULT * ZoomAnimHelper.LIZ());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0wOd
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ InterfaceC1811530x8G b = null;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        activity.getWindow().setBackgroundDrawable(null);
                        InterfaceC1811530x8G interfaceC1811530x8G = this.b;
                        if (interfaceC1811530x8G != null) {
                            interfaceC1811530x8G.LIZJ();
                        }
                        aLambdaS47S0310000_36.invoke();
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("zoomToFullScreen, onFloatWindowZoomAnimEnd, voipPanel=");
                        sb4.append(this.b);
                        xrRtcLogger2.LJI("ZoomAnimHelper", StringBuilderCache.release(sb4));
                    }
                });
                animatorSet.start();
                return;
            }
            return;
        }
        LJJI(false, z2, true, false, false, false, false, null, null);
        animFinish.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0133  */
    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(boolean r18, final boolean r19, final boolean r20, boolean r21, final boolean r22, final boolean r23, boolean r24, kotlin.jvm.functions.Function0 r25, kotlin.jvm.functions.Function0 r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.XrAvCallManager.LJJI(boolean, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }
}
