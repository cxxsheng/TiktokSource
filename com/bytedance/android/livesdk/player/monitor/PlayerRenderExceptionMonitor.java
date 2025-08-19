package com.bytedance.android.livesdk.player.monitor;

import X.C0ZY7;
import X.C0ZZ2;
import X.C903550ZPy;
import X.C906720Zat;
import X.C906730Zau;
import X.InterfaceC907220Zbh;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.monitor.PlayerRenderExceptionMonitor;
import com.bytedance.android.livesdk.player.monitor.ScreenJumpRenderChecker;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerRenderExceptionMonitor extends C0ZY7 implements InterfaceC907220Zbh {
    public final LivePlayerClient a;
    public IRenderView b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public final C906720Zat LJIILIIL() {
        return (C906720Zat) this.c.getValue();
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onRelease() {
        this.b = null;
        if (LJIILIIL().LIZLLL()) {
            ScreenJumpRenderChecker screenJumpRenderChecker = (ScreenJumpRenderChecker) this.e.getValue();
            screenJumpRenderChecker.getClass();
            C903550ZPy.LJ(0L, false, false, new ALambdaS853S0100000_22(screenJumpRenderChecker, 436), 7);
            C903550ZPy.LJ(0L, false, false, new ScreenJumpRenderChecker$stop$1(screenJumpRenderChecker), 7);
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onStop() {
        this.b = null;
        if (LJIILIIL().LIZLLL()) {
            ScreenJumpRenderChecker screenJumpRenderChecker = (ScreenJumpRenderChecker) this.e.getValue();
            screenJumpRenderChecker.getClass();
            C903550ZPy.LJ(0L, false, false, new ScreenJumpRenderChecker$stop$1(screenJumpRenderChecker), 7);
        }
    }

    public PlayerRenderExceptionMonitor(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(554));
        this.d = LazyKt__LazyJVMKt.lazy((PlayerRenderExceptionMonitor$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.player.monitor.PlayerRenderExceptionMonitor$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlayerRenderExceptionMonitor$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 434));
    }

    @Override // X.InterfaceC907220Zbh
    public final void LIZLLL(long j) {
        if (this.a.getRenderView() != null && !Intrinsics.areEqual(this.a.getRenderView(), this.b) && j > LJIILIIL().LIZIZ()) {
            ((Handler) this.d.getValue()).post(new Runnable() { // from class: X.0Zal
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveStreamType liveStreamType;
                    IRenderView iRenderView;
                    View selfView;
                    View view;
                    C905720ZYh livePlayerLogger$live_player_impl_release;
                    LivePlayerExceptionLogger livePlayerExceptionLogger;
                    Integer numValueOf;
                    View selfView2;
                    View selfView3;
                    IRenderView renderView;
                    C905720ZYh livePlayerLogger$live_player_impl_release2;
                    LivePlayerExceptionLogger livePlayerExceptionLogger2;
                    PlayerRenderExceptionMonitor playerRenderExceptionMonitor = this.a;
                    if (!Intrinsics.areEqual(playerRenderExceptionMonitor.a.getRenderView(), playerRenderExceptionMonitor.b) && !(playerRenderExceptionMonitor.a.getCurrentState() instanceof State.Stopped) && !(playerRenderExceptionMonitor.a.getCurrentState() instanceof State.Released)) {
                        LiveRequest liveRequest = playerRenderExceptionMonitor.a.getPlayerContext().i;
                        String str = null;
                        if (liveRequest != null) {
                            liveStreamType = liveRequest.LIZLLL;
                        } else {
                            liveStreamType = null;
                        }
                        if (liveStreamType != LiveStreamType.AUDIO) {
                            playerRenderExceptionMonitor.b = playerRenderExceptionMonitor.a.getRenderView();
                            int i = 0;
                            if (playerRenderExceptionMonitor.LJIILIIL().LJFF()) {
                                float fIntValue = (playerRenderExceptionMonitor.a.getVideoSize().getFirst().intValue() * 1.0f) / playerRenderExceptionMonitor.a.getVideoSize().getSecond().intValue();
                                IRenderView iRenderView2 = playerRenderExceptionMonitor.b;
                                if (iRenderView2 != null && (selfView2 = iRenderView2.getSelfView()) != null) {
                                    int width = selfView2.getWidth();
                                    IRenderView iRenderView3 = playerRenderExceptionMonitor.b;
                                    if (iRenderView3 != null && (selfView3 = iRenderView3.getSelfView()) != null) {
                                        float fAbs = Math.abs(((width * 1.0f) / selfView3.getHeight()) - fIntValue);
                                        if (fAbs > playerRenderExceptionMonitor.LJIILIIL().LJIIIZ() && (((renderView = playerRenderExceptionMonitor.a.getRenderView()) == null || renderView.getScaleType() != 1) && (livePlayerLogger$live_player_impl_release2 = playerRenderExceptionMonitor.a.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger2 = livePlayerLogger$live_player_impl_release2.LIZLLL) != null)) {
                                            HashMap map = new HashMap();
                                            map.put("stretch_diff", String.valueOf(fAbs));
                                            livePlayerExceptionLogger2.LIZLLL("render_exception", "stretch", map);
                                        }
                                    }
                                }
                            }
                            if (playerRenderExceptionMonitor.LJIILIIL().LJ() && (iRenderView = playerRenderExceptionMonitor.b) != null && (selfView = iRenderView.getSelfView()) != null) {
                                int[] iArr = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(selfView, iArr);
                                int i2 = iArr[0];
                                int i3 = iArr[1];
                                Rect rect = new Rect(i2, i3, selfView.getWidth() + i2, selfView.getHeight() + i3);
                                int i4 = (rect.right - rect.left) * (rect.bottom - rect.top);
                                Object parent = selfView.getParent();
                                if ((parent instanceof LivePlayerView) && (view = (View) parent) != null) {
                                    int[] iArr2 = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr2);
                                    int i5 = iArr2[0];
                                    int i6 = iArr2[1];
                                    Rect rect2 = new Rect(i5, i6, view.getWidth() + i5, view.getHeight() + i6);
                                    int i7 = rect.right;
                                    int i8 = i7 - rect.left;
                                    int i9 = rect.bottom - rect.top;
                                    int i10 = rect2.right;
                                    int i11 = i10 - rect2.left;
                                    int i12 = rect2.bottom - rect2.top;
                                    int iMax = (i8 + i11) - (Math.max(i7, i10) - Math.min(rect.left, rect2.left));
                                    int iMax2 = (i9 + i12) - (Math.max(rect.bottom, rect2.bottom) - Math.min(rect.top, rect2.top));
                                    if (iMax > 0 && iMax2 > 0) {
                                        i = iMax * iMax2;
                                    }
                                    float f = (i * 1.0f) / i4;
                                    float fLIZJ = playerRenderExceptionMonitor.LJIILIIL().LIZJ();
                                    IRenderView renderView2 = playerRenderExceptionMonitor.a.getRenderView();
                                    if (renderView2 != null && (numValueOf = Integer.valueOf(renderView2.getScaleType())) != null && numValueOf.intValue() == 0) {
                                        fLIZJ = playerRenderExceptionMonitor.LJIILIIL().LIZ();
                                    }
                                    if (f < fLIZJ && (livePlayerLogger$live_player_impl_release = playerRenderExceptionMonitor.a.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null) {
                                        HashMap map2 = new HashMap();
                                        map2.put("visible_area", String.valueOf(f));
                                        livePlayerExceptionLogger.LIZLLL("render_exception", "shift", map2);
                                    }
                                }
                            }
                            if (playerRenderExceptionMonitor.LJIILIIL().LIZLLL()) {
                                ScreenJumpRenderChecker screenJumpRenderChecker = (ScreenJumpRenderChecker) playerRenderExceptionMonitor.e.getValue();
                                IRenderView iRenderView4 = playerRenderExceptionMonitor.b;
                                if (iRenderView4 != null) {
                                    if (screenJumpRenderChecker.LIZ.isPlaying()) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("checkRenderException: enterLiveSource:");
                                        LiveRequest liveRequest2 = screenJumpRenderChecker.LIZ.getLiveRequest();
                                        if (liveRequest2 != null) {
                                            str = liveRequest2.LJ;
                                        }
                                        sb.append(str);
                                        StringBuilderCache.release(sb);
                                        screenJumpRenderChecker.LIZ(iRenderView4);
                                        screenJumpRenderChecker.LIZLLL.a = screenJumpRenderChecker.LIZ.getEventHub().getSceneChange().getValue();
                                        screenJumpRenderChecker.LIZ.getEventHub().getSceneChange().removeObserver(screenJumpRenderChecker.LIZLLL);
                                        screenJumpRenderChecker.LIZ.getEventHub().getSceneChange().observeForever(screenJumpRenderChecker.LIZLLL);
                                        return;
                                    }
                                    return;
                                }
                                screenJumpRenderChecker.getClass();
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onSei(String str) {
        if (LJIILIIL().LIZLLL()) {
            C906730Zau c906730Zau = ((ScreenJumpRenderChecker) this.e.getValue()).LJ;
            if ((c906730Zau.LIZ.size() > 10 && c906730Zau.LIZ.pollLast() == null) || str == null) {
                return;
            }
            try {
                c906730Zau.LIZ.addFirst(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.mon.scr31", "osei", "java/lang/Exception", ProfileManager.VERSION);
                C0ZZ2.LIZLLL(e.toString());
            }
        }
    }
}
