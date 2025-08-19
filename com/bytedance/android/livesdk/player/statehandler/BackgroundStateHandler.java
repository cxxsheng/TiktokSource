package com.bytedance.android.livesdk.player.statehandler;

import X.C0ZXY;
import X.C0ZYA;
import X.C0ZYG;
import X.C0ZYS;
import X.C0ZZQ;
import X.C903550ZPy;
import X.C905480ZXj;
import android.content.Context;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BackgroundStateHandler implements C0ZXY {
    public final C905480ZXj LIZ;
    public final LivePlayerStateMachine LIZIZ;

    public final void LIZ(C0ZYG effect) {
        C905480ZXj c905480ZXj;
        C0ZYS c0zys;
        Context context;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!(effect instanceof C0ZYA)) {
            return;
        }
        C905480ZXj c905480ZXj2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundStateHandler handle() ");
        sb.append(effect);
        sb.append(" , enableBackgroundStop : ");
        sb.append(this.LIZ.q);
        c905480ZXj2.LIZIZ(StringBuilderCache.release(sb), false);
        if (!effect.LIZ) {
            if (!((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getAudioFocusRefactor() && (c0zys = (c905480ZXj = this.LIZ).e) != null) {
                IRenderView iRenderViewLIZ = c905480ZXj.LIZ();
                if (iRenderViewLIZ != null) {
                    context = iRenderViewLIZ.getContext();
                } else {
                    context = null;
                }
                c0zys.LIZIZ(context, ((C0ZYA) effect).LIZIZ);
            }
            C0ZYS c0zys2 = this.LIZ.e;
            if (c0zys2 != null) {
                c0zys2.LJ(true);
            }
            ITTLivePlayer iTTLivePlayer = this.LIZ.f2671m;
            if (iTTLivePlayer != null) {
                iTTLivePlayer.setEnableSr(false);
            }
            ITTLivePlayer iTTLivePlayer2 = this.LIZ.f2671m;
            if (iTTLivePlayer2 != null) {
                iTTLivePlayer2.O(false);
            }
            ITTLivePlayer iTTLivePlayer3 = this.LIZ.f2671m;
            if (iTTLivePlayer3 != null) {
                iTTLivePlayer3.R(true);
            }
        }
        C0ZYA c0zya = (C0ZYA) effect;
        ITTLivePlayer iTTLivePlayer4 = this.LIZ.f2671m;
        if (iTTLivePlayer4 != null) {
            iTTLivePlayer4.setMute(c0zya.LIZIZ);
        }
        if (((C0ZZQ) LivePlayerService.INSTANCE.getConfig(C0ZZQ.class)).LIZJ() && !Intrinsics.areEqual(this.LIZ.f.LJIILL.getValue(), Boolean.valueOf(c0zya.LIZIZ))) {
            C903550ZPy.LJ(0L, true, false, new ALambdaS547S0200000_22(this, effect, 108), 5);
        }
        this.LIZ.f.LJJIJLIJ.setValue(Boolean.TRUE);
    }

    public BackgroundStateHandler(C905480ZXj context, LivePlayerStateMachine stateMachine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.LIZ = context;
        this.LIZIZ = stateMachine;
    }
}
