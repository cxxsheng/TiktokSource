package com.bytedance.android.xr.fusion;

import X.C1810960x7L;
import X.C1811620x8P;
import X.C1811890x8q;
import X.C1812010x92;
import X.C1814720xDP;
import X.C1817500xHt;
import X.C1822330xPg;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.InterfaceC1811550x8I;
import X.InterfaceC1811570x8K;
import X.InterfaceC1811610x8O;
import X.InterfaceC1811970x8y;
import X.InterfaceC1812020x93;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import Y.AUListenerS26S0301000_36;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrModifyVolumeDialog;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS26S2300000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS86S0100100_36;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class AvCallViewDelegate$xrFeedShareEventCallback$1 extends XrBaseFeedShareEventCallback {
    public String c;
    public final /* synthetic */ AvCallViewDelegate d;

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onClickStartFeedShare(Object obj) {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final View getMicrophoneViewExternal() {
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            return interfaceC1811550x8ILJJJ.getMicrophoneViewExternal();
        }
        return null;
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onRequestLandscape() {
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJFF();
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final View getGameListView() {
        InterfaceC1811610x8O interfaceC1811610x8OLIZ;
        InterfaceC1811570x8K interfaceC1811570x8K = this.d.I;
        if (interfaceC1811570x8K != null && (interfaceC1811610x8OLIZ = interfaceC1811570x8K.LIZ()) != null) {
            return interfaceC1811610x8OLIZ.getLayout();
        }
        return null;
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedShareFinish() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "onFeedShareFinish", 1);
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIILLIIL();
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedShareVideoPause() {
        C1811890x8q c1811890x8qLIZIZ;
        InterfaceC1811970x8y interfaceC1811970x8y = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "onFeedShareVideoPause", 1);
        C1811620x8P c1811620x8P = (C1811620x8P) this.d.f7381O.getValue();
        AvCallViewDelegate avCallViewDelegate = this.d;
        XrAvCallActivity xrAvCallActivity = avCallViewDelegate.a;
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = avCallViewDelegate.LJJJ();
        if (interfaceC1811550x8ILJJJ != null && (c1811890x8qLIZIZ = interfaceC1811550x8ILJJJ.LIZIZ()) != null) {
            interfaceC1811970x8y = c1811890x8qLIZIZ.LJJ;
        }
        c1811620x8P.LIZ(xrAvCallActivity, interfaceC1811970x8y, this.d.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoFirstFrameShow() {
        /*
            r5 = this;
            com.bytedance.android.xr.log.XrRtcLogger r3 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            r4 = 0
            java.lang.String r1 = "AvCallViewDelegate"
            java.lang.String r0 = "onVideoFirstFrameShow"
            r2 = 1
            X.C1822560xQ3.LIZLLL(r3, r4, r1, r0, r2)
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            boolean r0 = r0.LJJJZ()
            if (r0 == 0) goto L24
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            com.bytedance.android.xr.fusion.XrAvCallActivity r0 = r0.a
            android.view.Window r0 = r0.getWindow()
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
        L24:
            com.bytedance.android.xr.fusion.AvCallViewDelegate r3 = r5.d
            android.widget.FrameLayout r1 = r3.b
            com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1$onVideoFirstFrameShow$3 r0 = new com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1$onVideoFirstFrameShow$3
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            boolean r0 = r0.LJIILL()
            if (r0 == 0) goto L47
            com.bytedance.android.xr.fusion.AvCallViewDelegate r3 = r5.d
            kotlin.jvm.internal.ALambdaS867S0100000_36 r1 = new kotlin.jvm.internal.ALambdaS867S0100000_36
            r0 = 114(0x72, float:1.6E-43)
            r1.<init>(r3, r0)
            r3.getClass()
            com.bytedance.android.xr.fusion.AvCallViewDelegate.LJJIIJZLJL(r1)
        L47:
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            boolean r0 = r0.LJJJJZI()
            if (r0 == 0) goto Lce
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.e
            if (r0 == 0) goto Lce
            int r0 = r0.LJIILJJIL()
            if (r0 != r2) goto Lce
            com.bytedance.android.xr.fusion.AvCallViewDelegate r1 = r5.d
            boolean r0 = r1.f7384m
            if (r0 != 0) goto Lce
            boolean r0 = r1.x
            if (r0 != 0) goto Lce
            r1.x = r2
            boolean r0 = r1.LJJJZ()
            if (r0 == 0) goto L9a
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.e
            if (r0 == 0) goto L9a
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r0.LJI
            if (r0 == 0) goto L9a
            com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam$XrFeedShareLiveParams r0 = r0.getLiveParam()
            if (r0 == 0) goto L9a
            boolean r0 = r0.getSmoothEnter()
            if (r0 != r2) goto L9a
            X.0xF0 r1 = X.C1815710xF0.LIZJ
            java.lang.String r0 = "xr_feed_share_live"
            X.0xEB r2 = r1.LIZLLL(r0)
            if (r2 == 0) goto L9a
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "invite_panel_time"
            r2.LIZ(r1, r0)
        L9a:
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            X.0xAJ r3 = r0.LJJJJIZL()
            X.0x8N r2 = new X.0x8N
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            r2.<init>()
            r0 = 200(0xc8, double:9.9E-322)
            r3.postDelayed(r2, r0)
        Lac:
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto Lb7
            com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo r4 = r0.LIZJ
        Lb7:
            boolean r0 = X.C1815170xE8.LIZIZ(r4)
            if (r0 == 0) goto Lcd
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = r5.d
            X.0xAJ r3 = r0.LJJJJIZL()
            com.bytedance.android.xr.fusion.AvCallViewDelegate$tryShowScreenLongVideoTabGuide$1 r2 = new com.bytedance.android.xr.fusion.AvCallViewDelegate$tryShowScreenLongVideoTabGuide$1
            r2.<init>(r0)
            r0 = 3000(0xbb8, double:1.482E-320)
            r3.postDelayed(r2, r0)
        Lcd:
            return
        Lce:
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJIIIIZZ()
            goto Lac
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1.onVideoFirstFrameShow():void");
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onEnterCleanModeEvent(boolean z) {
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.onEnterCleanModeEvent(z);
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedShareFragmentDestroy(Fragment fragment) {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "onFeedShareFragmentDestroy currentDestroyFragment", 1);
        super.onFeedShareFragmentDestroy(fragment);
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onRequestPortrait(Function0<Unit> function0) {
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIILL();
        }
        this.d.G3 = function0;
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onSwitchPanel(boolean z) throws Throwable {
        AvCallViewDelegate.LJJLJLI(this.d, Boolean.valueOf(z), null, 2);
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void updatePinchMode(boolean z) {
        if (z) {
            this.d.LJJIII();
        } else {
            this.d.LJIILIIL();
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void updateTextureViewVisible(boolean z) {
        if (z) {
            this.d.LJIILIIL();
        } else {
            this.d.LJJIII();
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onApplyFeedShareResult(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onApplyFeedShareResult isSuccess: ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedShareDebugInfoShow(String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        C1822620xQ9.LIZLLL(new ALambdaS212S1100000_36(this.d, debugInfo, 8));
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedShareFragmentInit(Fragment fragment) {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "onFeedShareFragmentInit currentAttachFragment co_play_container.", 1);
        super.onFeedShareFragmentInit(fragment);
        C1814720xDP.LIZ().LIZLLL();
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void switchToFloat(String str) {
        AvCallViewDelegate avCallViewDelegate = this.d;
        AvCallViewDelegate.LJJLIIIJL(avCallViewDelegate, null, true, new ALambdaS212S1100000_36(avCallViewDelegate, str, 10), 12);
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback
    public final void LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRealFeedShareFragmentInit isToFeedShareOnCreate = ");
        sb.append(this.d.n);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedShareFragmentShowInvisible(Fragment fragment) {
        View view = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "onFeedShareFragmentShowInvisible", 1);
        if (fragment != null) {
            AvCallViewDelegate avCallViewDelegate = this.d;
            View view2 = avCallViewDelegate.f7383Y;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coPlayView");
            } else {
                view = view2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, avCallViewDelegate.LJJIFFI(false));
            FragmentTransaction fragmentTransactionBeginTransaction = avCallViewDelegate.a.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.show(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onInitRoomABAbility(FeedShareRoomABInfo roomABInfo) {
        Intrinsics.checkNotNullParameter(roomABInfo, "roomABInfo");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitRoomABAbility ");
        sb.append(roomABInfo);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.onInitRoomABAbility(roomABInfo);
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onScreenUserChange(long j) {
        boolean z;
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
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        C1822620xQ9.LIZLLL(new ALambdaS86S0100100_36(this.d, j, 0));
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback
    public final void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentTransaction fragmentTransactionBeginTransaction = this.d.a.getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        AvCallPanelContainer avCallPanelContainer = this.d.A;
        if (avCallPanelContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            avCallPanelContainer = null;
        }
        avCallPanelContainer.LJJIJIIJIL(2);
        if (this.d.LJJJ() != null && (this.d.LJJJ() instanceof C1810960x7L)) {
            InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
            Intrinsics.checkNotNull(interfaceC1811550x8ILJJJ, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.ChatInterPanelContainer");
            C1810960x7L c1810960x7L = (C1810960x7L) interfaceC1811550x8ILJJJ;
            c1810960x7L.getClass();
            C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36(c1810960x7L, 116));
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedVideoTypeChange(boolean z) throws Throwable {
        C1811890x8q c1811890x8qLIZIZ;
        InterfaceC1811970x8y interfaceC1811970x8y;
        View view;
        ServerRoom serverRoom;
        C1811890x8q c1811890x8qLIZIZ2;
        InterfaceC1811970x8y interfaceC1811970x8y2;
        View view2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFeedVideoTypeChange, isFeedSharePageShow");
        XrFeedShareSceneManager.a.getClass();
        sb.append(XrFeedShareSceneManager.LJJI());
        String roomId = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        if (!XrFeedShareSceneManager.LJJI()) {
            return;
        }
        this.d.LJJLL();
        if (z) {
            InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
            if (interfaceC1811550x8ILJJJ != null && (c1811890x8qLIZIZ2 = interfaceC1811550x8ILJJJ.LIZIZ()) != null && (interfaceC1811970x8y2 = c1811890x8qLIZIZ2.LJJIII) != null && (view2 = interfaceC1811970x8y2.getView()) != null && view2.getVisibility() == 0) {
                C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36(this.d, 112));
                return;
            }
            return;
        }
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ2 = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ2 == null || (c1811890x8qLIZIZ = interfaceC1811550x8ILJJJ2.LIZIZ()) == null || (interfaceC1811970x8y = c1811890x8qLIZIZ.LJJIII) == null || (view = interfaceC1811970x8y.getView()) == null || view.getVisibility() != 8) {
            return;
        }
        String str = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = this.d.e;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        }
        JSONObject jSONObject = new JSONObject();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplsret1e", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        C1817500xHt.LJJIIZI("livesdk_show_co_play_return", jSONObject);
        C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36(this.d, 113));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvCallViewDelegate$xrFeedShareEventCallback$1(AvCallViewDelegate avCallViewDelegate, WeakReference<AppCompatActivity> weakReference) {
        super(weakReference);
        this.d = avCallViewDelegate;
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onActivityInfoChanged(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.onActivityInfoChanged(xrTogetherFeedActivityInfo, xrTogetherFeedActivityCallback);
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onCurrentSelectPageChanged(String str, HashMap<String, String> map) {
        String roomId;
        boolean z;
        XrEvnModel xrEvnModel;
        AwemeCallExtraParam.XrFeedShareLiveParams liveParam;
        this.c = str;
        XrRoomInfo xrRoomInfo = this.d.e;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (liveParam = xrEvnModel.getLiveParam()) != null) {
            roomId = liveParam.getRoomId();
        } else {
            roomId = null;
        }
        if (!Intrinsics.areEqual(roomId, str)) {
            C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.d, 111));
        }
        boolean z2 = false;
        if (map != null && !TextUtils.equals(map.get("need_landscape_microphone"), ProfileManager.VERSION)) {
            z = false;
        } else {
            z = true;
        }
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJII(z);
        }
        AvCallViewDelegate avCallViewDelegate = this.d;
        if (map == null || TextUtils.equals(map.get("aweme_support_swipe"), ProfileManager.VERSION)) {
            z2 = true;
        }
        avCallViewDelegate.y = z2;
        this.d.LJIILIIL();
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFirstInsertAwemeGet(String aid, String ownerUid, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
        String roomId;
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        AwemeCallExtraParam.XrFeedShareLiveParams liveParam;
        XrEvnModel xrEvnModel2;
        AwemeCallExtraParam.XrFeedShareLiveParams liveParam2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(ownerUid, "ownerUid");
        XrRoomInfo xrRoomInfo2 = this.d.e;
        if (xrRoomInfo2 != null && (xrEvnModel2 = xrRoomInfo2.LJI) != null && (liveParam2 = xrEvnModel2.getLiveParam()) != null) {
            roomId = liveParam2.getRoomId();
        } else {
            roomId = null;
        }
        if (Intrinsics.areEqual(roomId, aid) && (xrRoomInfo = this.d.e) != null && (xrEvnModel = xrRoomInfo.LJI) != null && (liveParam = xrEvnModel.getLiveParam()) != null && liveParam.getEnterFromLive()) {
            C1822620xQ9.LJ(new ALambdaS26S2300000_36(this.d, ownerUid, this, aid, xrTogetherFeedActivityCallback, 1));
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedShareFragmentShow(final Fragment fragment, final boolean z, final Function0<Unit> function0) {
        View view;
        View view2;
        AvCallPanelContainer avCallPanelContainer = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "onFeedShareFragmentShow", 1);
        View view3 = this.d.f7382X;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coPlayContainer");
            view3 = null;
        }
        final float height = view3.getHeight();
        final AvCallViewDelegate avCallViewDelegate = this.d;
        final Function0<Unit> function02 = new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1$onFeedShareFragmentShow$fragmentShowTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC1811550x8I interfaceC1811550x8ILJJJ = avCallViewDelegate.LJJJ();
                if (interfaceC1811550x8ILJJJ instanceof FeedShareInterPanelContainer) {
                    AvCallViewDelegate avCallViewDelegate2 = avCallViewDelegate;
                    avCallViewDelegate2.getClass();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(new AvCallViewDelegate$getComponentListener$1(avCallViewDelegate2));
                    AvCallViewDelegate avCallViewDelegate3 = avCallViewDelegate;
                    avCallViewDelegate3.getClass();
                    ((FeedShareInterPanelContainer) interfaceC1811550x8ILJJJ).LJIJJ(anonymousClass1, new AnonymousClass2(new AvCallViewDelegate$getComponentListener$1(avCallViewDelegate3)));
                }
                Fragment fragment2 = fragment;
                View view4 = null;
                if (fragment2 == null) {
                    return null;
                }
                final AvCallViewDelegate avCallViewDelegate4 = avCallViewDelegate;
                final Function0<Unit> function03 = function0;
                boolean z2 = z;
                final float f = height;
                View view5 = avCallViewDelegate4.f7383Y;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coPlayView");
                    view5 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, avCallViewDelegate4.LJJIFFI(true));
                FragmentTransaction fragmentTransactionBeginTransaction = avCallViewDelegate4.a.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.show(fragment2);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                if (avCallViewDelegate4.n && !avCallViewDelegate4.o) {
                    AvCallPanelContainer avCallPanelContainer2 = avCallViewDelegate4.A;
                    if (avCallPanelContainer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                        avCallPanelContainer2 = null;
                    }
                    avCallPanelContainer2.LJJIJIIJIL(1);
                    if (function03 != null) {
                        function03.invoke();
                    }
                    if (avCallViewDelegate4.P) {
                        XrFeedShareSceneManager.a.getClass();
                        XrFeedShareSceneManager.LJJIJIIJI(null, null);
                    }
                } else if (z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
                    duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0x8M
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            float animatedFraction = animation.getAnimatedFraction();
                            View view6 = avCallViewDelegate4.f7382X;
                            AvCallPanelContainer avCallPanelContainer3 = null;
                            if (view6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("coPlayContainer");
                                view6 = null;
                            }
                            view6.setY(f * (1 - animatedFraction));
                            if (animatedFraction == 1.0f) {
                                avCallViewDelegate4.LJJIIZI(true, true);
                                Function0<Unit> function04 = function03;
                                if (function04 != null) {
                                    function04.invoke();
                                }
                                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "onFeedShareFragmentShow. anim done.", 1);
                            }
                            if (animatedFraction == 0.0f) {
                                AvCallPanelContainer avCallPanelContainer4 = avCallViewDelegate4.A;
                                if (avCallPanelContainer4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                                } else {
                                    avCallPanelContainer3 = avCallPanelContainer4;
                                }
                                avCallPanelContainer3.LJJIJIIJIL(1);
                            }
                        }
                    });
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "onFeedShareFragmentShow. anim start.", 1);
                    duration.start();
                } else {
                    avCallViewDelegate4.LJJIIZI(true, true);
                    AvCallPanelContainer avCallPanelContainer3 = avCallViewDelegate4.A;
                    if (avCallPanelContainer3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                        avCallPanelContainer3 = null;
                    }
                    avCallPanelContainer3.LJJIJIIJIL(1);
                    View view6 = avCallViewDelegate4.f7382X;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coPlayContainer");
                    } else {
                        view4 = view6;
                    }
                    view4.setY(0.0f);
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
                if (avCallViewDelegate4.n && !avCallViewDelegate4.LJJJJZI() && !avCallViewDelegate4.o) {
                    avCallViewDelegate4.LJJLIIIJLJLI();
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
                avCallViewDelegate4.o = true;
                return Unit.INSTANCE;
            }

            /* renamed from: com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1$onFeedShareFragmentShow$fragmentShowTask$1$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<View, Unit> {
                public AnonymousClass1(Object obj) {
                    super(1, obj, InterfaceC1812020x93.class, "onInputTextClick", "onInputTextClick(Landroid/view/View;)V", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    ((InterfaceC1812020x93) this.receiver).LJIIJ(p0);
                }
            }

            /* renamed from: com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1$onFeedShareFragmentShow$fragmentShowTask$1$2, reason: invalid class name */
            public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<View, Unit> {
                public AnonymousClass2(Object obj) {
                    super(1, obj, InterfaceC1812020x93.class, "onInputInviteClick", "onInputInviteClick(Landroid/view/View;)V", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    ((InterfaceC1812020x93) this.receiver).LJIILJJIL(p0);
                }
            }
        };
        if (height <= 0.0f && z) {
            View view4 = this.d.f7382X;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coPlayContainer");
                view4 = null;
            }
            TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0JZx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function02.invoke();
                }
            });
        } else {
            function02.invoke();
        }
        XrRoomInfo xrRoomInfo = this.d.e;
        if (xrRoomInfo != null && xrRoomInfo.LJJII()) {
            AvCallPanelContainer avCallPanelContainer2 = this.d.A;
            if (avCallPanelContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer2 = null;
            }
            C1811890x8q c1811890x8qLJIJ = avCallPanelContainer2.LJIJ();
            c1811890x8qLJIJ.getClass();
            InterfaceC1811970x8y interfaceC1811970x8y = c1811890x8qLJIJ.LIZLLL;
            if (interfaceC1811970x8y != null && (view2 = interfaceC1811970x8y.getView()) != null) {
                view2.setAlpha(1.0f);
            }
            AvCallPanelContainer avCallPanelContainer3 = this.d.A;
            if (avCallPanelContainer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            } else {
                avCallPanelContainer = avCallPanelContainer3;
            }
            C1811890x8q c1811890x8qLJIJ2 = avCallPanelContainer.LJIJ();
            c1811890x8qLJIJ2.getClass();
            InterfaceC1811970x8y interfaceC1811970x8y2 = c1811890x8qLJIJ2.LIZLLL;
            if (interfaceC1811970x8y2 != null && (view = interfaceC1811970x8y2.getView()) != null) {
                view.setClickable(true);
            }
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback, com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public final void onFeedShareFragmentHide(Fragment fragment, boolean z, boolean z2, Function0<Unit> function0) {
        View view;
        View view2;
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ;
        XrModifyVolumeDialog xrModifyVolumeDialog;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        AvCallPanelContainer avCallPanelContainer = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "onFeedShareFragmentHide", 1);
        if (fragment != null) {
            AvCallViewDelegate avCallViewDelegate = this.d;
            C1812010x92 c1812010x92 = avCallViewDelegate.E;
            if (c1812010x92 != null) {
                AvCallPanelContainer avCallPanelContainer2 = avCallViewDelegate.A;
                if (avCallPanelContainer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                    avCallPanelContainer2 = null;
                }
                c1812010x92.LIZLLL(avCallPanelContainer2.LJIJ());
            }
            View view3 = this.d.f7382X;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coPlayContainer");
                view3 = null;
            }
            int height = view3.getHeight();
            if (z2) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new AUListenerS26S0301000_36(this.d, height, fragment, function0, 0));
                this.d.LJJIIZI(true, false);
                duration.start();
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction = this.d.a.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.hide(fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                this.d.LJJIIZI(false, true);
                if (function0 != null) {
                    function0.invoke();
                }
            }
            AvCallViewDelegate avCallViewDelegate2 = this.d;
            if (z) {
                AvCallPanelContainer avCallPanelContainer3 = avCallViewDelegate2.A;
                if (avCallPanelContainer3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                    avCallPanelContainer3 = null;
                }
                avCallPanelContainer3.LJJIJIIJIL(2);
            } else {
                avCallViewDelegate2.getClass();
            }
            C1811620x8P c1811620x8P = (C1811620x8P) this.d.f7381O.getValue();
            c1811620x8P.getClass();
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "FeedShareVolumeUIService", "dismissModifyVolumeDialog", 1);
            WeakReference<XrModifyVolumeDialog> weakReference = c1811620x8P.LIZIZ;
            if (weakReference != null && (xrModifyVolumeDialog = weakReference.get()) != null) {
                xrModifyVolumeDialog.dismiss();
            }
        } else if (function0 != null) {
            function0.invoke();
        }
        if (C1822330xPg.LIZ(this.d.a) && (interfaceC1811550x8ILJJJ = this.d.LJJJ()) != null) {
            interfaceC1811550x8ILJJJ.LJIILL();
        }
        this.d.LJJIL().LIZLLL();
        this.d.LJJIL().LJ(this.d.m4);
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ2 = this.d.LJJJ();
        if (interfaceC1811550x8ILJJJ2 != null) {
            interfaceC1811550x8ILJJJ2.LJI();
        }
        XrRoomInfo xrRoomInfo = this.d.e;
        if (xrRoomInfo != null && xrRoomInfo.LJJII()) {
            AvCallPanelContainer avCallPanelContainer4 = this.d.A;
            if (avCallPanelContainer4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer4 = null;
            }
            C1811890x8q c1811890x8qLJIJ = avCallPanelContainer4.LJIJ();
            c1811890x8qLJIJ.getClass();
            InterfaceC1811970x8y interfaceC1811970x8y = c1811890x8qLJIJ.LIZLLL;
            if (interfaceC1811970x8y != null && (view2 = interfaceC1811970x8y.getView()) != null) {
                view2.setAlpha(0.5f);
            }
            AvCallPanelContainer avCallPanelContainer5 = this.d.A;
            if (avCallPanelContainer5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            } else {
                avCallPanelContainer = avCallPanelContainer5;
            }
            C1811890x8q c1811890x8qLJIJ2 = avCallPanelContainer.LJIJ();
            c1811890x8qLJIJ2.getClass();
            InterfaceC1811970x8y interfaceC1811970x8y2 = c1811890x8qLJIJ2.LIZLLL;
            if (interfaceC1811970x8y2 != null && (view = interfaceC1811970x8y2.getView()) != null) {
                view.setClickable(false);
            }
        }
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJJIIJ();
        }
    }
}
