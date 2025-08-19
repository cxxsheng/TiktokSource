package com.bytedance.android.livesdk.player;

import X.C0ZZQ;
import X.C905480ZXj;
import X.C905720ZYh;
import X.C906300ZaD;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveMixedAudioChecker implements Handler.Callback {
    public static final LiveMixedAudioChecker a = new LiveMixedAudioChecker();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(516));
    public static final HashSet<C906300ZaD> c = new HashSet<>();
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(515));

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZIZ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public static boolean LJFF(LivePlayerClient livePlayerClient) {
        ViewParent parent;
        LivePlayerView livePlayerView;
        ITTLivePlayer iTTLivePlayer = livePlayerClient.getPlayerContext().f2671m;
        if (iTTLivePlayer != null && !Intrinsics.areEqual(iTTLivePlayer.getMute(), Boolean.TRUE)) {
            State currentState = livePlayerClient.getCurrentState();
            if (iTTLivePlayer.isPlaying() && !(currentState instanceof State.Stopped) && !(currentState instanceof State.Released)) {
                IRenderView renderView = livePlayerClient.getRenderView();
                View selfView = null;
                if (renderView != null) {
                    parent = renderView.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof LivePlayerView) {
                    livePlayerView = (LivePlayerView) parent;
                } else {
                    livePlayerView = null;
                }
                if (livePlayerView != null && livePlayerView.isInDelayStopOrRelease()) {
                    return true;
                }
                IRenderView renderView2 = livePlayerClient.getRenderView();
                if (renderView2 != null) {
                    selfView = renderView2.getSelfView();
                }
                Rect rect = new Rect();
                if ((selfView != null && selfView.getLocalVisibleRect(rect) && selfView.isShown()) || livePlayerClient.getPlayerContext().f2670J) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.os.Message r6) {
        /*
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.what
            r4 = 1
            if (r0 != r4) goto L5d
            java.lang.Object r0 = r6.obj
            boolean r0 = r0 instanceof X.C906300ZaD
            if (r0 == 0) goto L5d
            r0 = 1
            r1 = 0
            if (r0 == 0) goto L5d
            java.lang.Object r2 = r6.obj
            boolean r0 = r2 instanceof X.C906300ZaD
            if (r0 == 0) goto L5d
            X.0ZaD r2 = (X.C906300ZaD) r2
            if (r2 == 0) goto L5d
            java.lang.ref.WeakReference<com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient> r0 = r2.LIZ
            java.lang.Object r3 = r0.get()
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r3 = (com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient) r3
            if (r3 == 0) goto L5d
            int r2 = r6.arg1
            int r0 = r6.arg2
            if (r0 != r4) goto L98
            r5 = 1
        L2f:
            boolean r0 = LJ(r3, r2)
            if (r0 != 0) goto L52
            if (r5 != 0) goto L5e
            com.bytedance.android.livesdkapi.view.IRenderView r0 = r3.getRenderView()
            if (r0 == 0) goto L41
            android.view.ViewParent r1 = r0.getParent()
        L41:
            boolean r0 = r1 instanceof com.bytedance.android.livesdkapi.roomplayer.LivePlayerView
            if (r0 == 0) goto L5e
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r1 = (com.bytedance.android.livesdkapi.roomplayer.LivePlayerView) r1
            if (r1 == 0) goto L5e
            boolean r0 = r1.isInDelayStopOrRelease()
            if (r0 != r4) goto L5e
            LIZ(r3, r2, r4)
        L52:
            java.util.HashSet<X.0ZaD> r0 = com.bytedance.android.livesdk.player.LiveMixedAudioChecker.c
            java.lang.Object r1 = r6.obj
            java.util.Collection r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableCollection(r0)
            r0.remove(r1)
        L5d:
            return
        L5e:
            com.bytedance.android.livesdkapi.view.IRenderView r0 = r3.getRenderView()
            if (r0 == 0) goto L94
            android.view.View r1 = r0.getSelfView()
            if (r1 == 0) goto L94
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            boolean r0 = r1.getLocalVisibleRect(r0)
            if (r0 == 0) goto L7c
            boolean r0 = r1.isShown()
            if (r0 == 0) goto L7c
            goto L52
        L7c:
            if (r5 != 0) goto L90
            kotlin.Lazy r0 = com.bytedance.android.livesdk.player.LiveMixedAudioChecker.b
            java.lang.Object r0 = r0.getValue()
            X.0ZZQ r0 = (X.C0ZZQ) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L90
            LIZ(r3, r2, r4)
            goto L52
        L90:
            LIZLLL(r3, r2)
            goto L52
        L94:
            LIZLLL(r3, r2)
            goto L52
        L98:
            r5 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LiveMixedAudioChecker.LIZIZ(android.os.Message):void");
    }

    public static void LIZLLL(ILivePlayerClient iLivePlayerClient, int i) {
        String str;
        LivePlayerClient livePlayerClient;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        C905480ZXj playerContext;
        HashMap map = new HashMap();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "UnknownTrigger";
                    } else {
                        str = "tt_video_engine";
                    }
                } else {
                    str = "ResetPlayer";
                }
            } else {
                str = "onDetachFromWindow";
            }
        } else {
            str = "onPrepared";
        }
        map.put("mixed_audio_trigger", str);
        boolean z = iLivePlayerClient instanceof LivePlayerClient;
        if (z) {
            LivePlayerClient livePlayerClient2 = (LivePlayerClient) iLivePlayerClient;
            if (livePlayerClient2 != null && (playerContext = livePlayerClient2.getPlayerContext()) != null) {
                playerContext.f2670J = true;
            }
            if (z && (livePlayerClient = (LivePlayerClient) iLivePlayerClient) != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null) {
                livePlayerExceptionLogger.LIZLLL("mixed_audio", LIZJ(iLivePlayerClient, map), map);
            }
        }
    }

    public static boolean LJ(ILivePlayerClient iLivePlayerClient, int i) {
        boolean z;
        LivePlayerClient livePlayerClient;
        if (iLivePlayerClient.isPrePrepare() && i == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((!iLivePlayerClient.isPlaying() && !z) || (iLivePlayerClient.getCurrentState() instanceof State.Background)) {
            return true;
        }
        LiveStreamType liveStreamType = null;
        if ((iLivePlayerClient instanceof LivePlayerClient) && (livePlayerClient = (LivePlayerClient) iLivePlayerClient) != null) {
            ITTLivePlayer iTTLivePlayer = livePlayerClient.getPlayerContext().f2671m;
            if ((iTTLivePlayer != null && Intrinsics.areEqual(iTTLivePlayer.getMute(), Boolean.TRUE)) || ((LivePlayerClient) iLivePlayerClient).getPlayerContext().f2670J) {
                return true;
            }
            LiveRequest liveRequest = livePlayerClient.getPlayerContext().i;
            if (liveRequest != null) {
                liveStreamType = liveRequest.LIZLLL;
            }
            if (liveStreamType == LiveStreamType.AUDIO || liveStreamType == LiveStreamType.UNDEFINED) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x006c, code lost:
    
        r6.LIZIZ = r7;
        r6.LIZ = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c6, code lost:
    
        r6.LJFF = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c9, code lost:
    
        r6.LIZJ = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00cc, code lost:
    
        r6.LJ = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r10, java.util.HashMap r11) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LiveMixedAudioChecker.LIZJ(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, java.util.HashMap):java.lang.String");
    }

    @JvmStatic
    public static final void LIZ(ILivePlayerClient iLivePlayerClient, int i, int i2) {
        if (iLivePlayerClient != null) {
            Lazy lazy = b;
            if (((C0ZZQ) lazy.getValue()).LIZJ()) {
                C906300ZaD c906300ZaD = new C906300ZaD(iLivePlayerClient);
                if (LJ(iLivePlayerClient, i)) {
                    return;
                }
                HashSet<C906300ZaD> hashSet = c;
                if (hashSet.contains(c906300ZaD)) {
                    QmiHandler.removeMessages2((Handler) d.getValue(), 1, c906300ZaD);
                }
                hashSet.add(c906300ZaD);
                Lazy lazy2 = d;
                Message messageObtain = Message.obtain((Handler) lazy2.getValue(), 1, c906300ZaD);
                messageObtain.arg1 = i;
                messageObtain.arg2 = i2;
                ((Handler) lazy2.getValue()).sendMessageDelayed(messageObtain, ((C0ZZQ) lazy.getValue()).LJFF() * 1000);
            }
        }
    }
}
