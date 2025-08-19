package com.bytedance.android.livesdk.player.statehandler;

import X.C0ZXY;
import X.C0ZYB;
import X.C0ZYG;
import X.C0ZYS;
import X.C0ZZQ;
import X.C903550ZPy;
import X.C905480ZXj;
import X.C906540Zab;
import android.content.Context;
import android.view.Surface;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayingStateHandler implements C0ZXY {
    public final C905480ZXj LIZ;
    public final LivePlayerStateMachine LIZIZ;

    public final void LIZIZ(LiveRequest liveRequest) {
        boolean z;
        ITTLivePlayer iTTLivePlayer;
        ITTLivePlayer iTTLivePlayer2;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        C906540Zab c906540Zab = (C906540Zab) livePlayerService.getConfig(C906540Zab.class);
        if (c906540Zab.LJ() && (iTTLivePlayer2 = this.LIZ.f2671m) != null) {
            iTTLivePlayer2.l0(c906540Zab.LIZIZ);
        }
        LiveStreamType liveStreamType = liveRequest.LIZLLL;
        LiveStreamType liveStreamType2 = LiveStreamType.AUDIO;
        boolean z2 = true;
        if (liveStreamType != liveStreamType2) {
            z = true;
        } else {
            z = false;
        }
        ITTLivePlayer iTTLivePlayer3 = this.LIZ.f2671m;
        if (iTTLivePlayer3 != null) {
            iTTLivePlayer3.O(z);
        }
        ITTLivePlayer iTTLivePlayer4 = this.LIZ.f2671m;
        if (iTTLivePlayer4 != null) {
            iTTLivePlayer4.R(false);
        }
        boolean zClientIsPreviewUse = livePlayerService.clientIsPreviewUse(this.LIZ.g);
        if (liveRequest.LIZLLL == liveStreamType2 || (zClientIsPreviewUse && !c906540Zab.LIZJ)) {
            z2 = false;
        }
        if (c906540Zab.LJFF() && (iTTLivePlayer = this.LIZ.f2671m) != null) {
            iTTLivePlayer.l0(false);
        }
        ITTLivePlayer iTTLivePlayer5 = this.LIZ.f2671m;
        if (iTTLivePlayer5 != null) {
            iTTLivePlayer5.setEnableSr(z2);
        }
    }

    public final void LIZ(C0ZYG effect) {
        C0ZYS c0zys;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!(effect instanceof C0ZYB)) {
            return;
        }
        this.LIZ.g.getEventController().onPlaying();
        C905480ZXj c905480ZXj = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayingStateHandler handle() ");
        sb.append(effect);
        c905480ZXj.LIZIZ(StringBuilderCache.release(sb), false);
        C905480ZXj c905480ZXj2 = this.LIZ;
        LiveRequest liveRequest = c905480ZXj2.i;
        if (liveRequest == null) {
            return;
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        Context context = null;
        if ((!((PlayerConfig) livePlayerService.getConfig(PlayerConfig.class)).getAudioFocusRefactor() || !((C0ZYB) effect).LIZIZ) && (c0zys = c905480ZXj2.e) != null) {
            IRenderView iRenderViewLIZ = c905480ZXj2.LIZ();
            if (iRenderViewLIZ != null) {
                context = iRenderViewLIZ.getContext();
            }
            c0zys.LIZIZ(context, ((C0ZYB) effect).LIZIZ);
        }
        ITTLivePlayer iTTLivePlayer = c905480ZXj2.f2671m;
        if (iTTLivePlayer != null) {
            if (liveRequest.LJIILL) {
                iTTLivePlayer.D();
            }
            Long lValueOf = Long.valueOf(liveRequest.LJIIL);
            if (lValueOf.longValue() != -1) {
                iTTLivePlayer.setProcessAudioAddr(lValueOf.longValue());
            }
            Surface surface = c905480ZXj2.d;
            if (surface != null) {
                c905480ZXj2.g.setSurfaceDisplay(surface);
            }
            C0ZYB c0zyb = (C0ZYB) effect;
            iTTLivePlayer.setMute(c0zyb.LIZIZ);
            if (((C0ZZQ) livePlayerService.getConfig(C0ZZQ.class)).LIZJ() && !Intrinsics.areEqual(c905480ZXj2.f.LJIILL.getValue(), Boolean.valueOf(c0zyb.LIZIZ))) {
                C903550ZPy.LJ(0L, true, false, new ALambdaS547S0200000_22(c905480ZXj2, effect, 109), 5);
            }
            iTTLivePlayer.start();
            LIZIZ(liveRequest);
        } else {
            c905480ZXj2.LIZIZ("play failed! player is null", true);
        }
        C0ZYS c0zys2 = c905480ZXj2.e;
        if (c0zys2 != null) {
            c0zys2.LJ(false);
        }
        C903550ZPy.LJ(0L, true, false, new ALambdaS296S0300000_22(this, liveRequest, c905480ZXj2, 43), 5);
        LiveRequest liveRequest2 = this.LIZ.i;
        if (liveRequest2 != null && liveRequest2.LJIIIIZZ) {
            this.LIZIZ.LJ(Event.Background.INSTANCE);
        }
    }

    public PlayingStateHandler(C905480ZXj context, LivePlayerStateMachine livePlayerStateMachine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(livePlayerStateMachine, "livePlayerStateMachine");
        this.LIZ = context;
        this.LIZIZ = livePlayerStateMachine;
    }
}
