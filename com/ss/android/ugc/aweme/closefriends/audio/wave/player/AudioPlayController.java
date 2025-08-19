package com.ss.android.ugc.aweme.closefriends.audio.wave.player;

import X.C09DR;
import X.C1406700mbJ;
import X.C1685020tqD;
import X.C1689470txO;
import X.C1689490txQ;
import X.C20106213ez;
import X.InterfaceC1684230tow;
import X.InterfaceC1685030tqE;
import android.content.Context;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.audio.wave.AudioMuteController;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AudioPlayController implements IAudioPlayerContext {
    public final Context LIZ;
    public InterfaceC1684230tow LIZIZ;
    public C20106213ez LIZJ;
    public AudioMuteController LIZLLL;

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext
    public final void tryPause() {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext
    public final void tryStop() {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.stop();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext
    public final void LIZIZ() {
        C09DR player;
        C20106213ez c20106213ez = this.LIZJ;
        if (c20106213ez != null) {
            c20106213ez.setLoop(false);
        }
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.resume();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext
    public final long getCurrentPosition() {
        C09DR player;
        C1689490txQ playInfo;
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
            return playInfo.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext
    public final AudioPlayerState getState() {
        DPlayerState playerState;
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player.getPlayerState();
        } else {
            playerState = null;
        }
        return C1406700mbJ.LIZ(playerState);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext
    public final long getVideoLength() {
        C09DR player;
        C1689470txO videoInfo;
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (videoInfo = player.getVideoInfo()) != null) {
            return videoInfo.getDuration();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext
    public final void unbind() {
        AudioMuteController audioMuteController = this.LIZLLL;
        if (audioMuteController != null) {
            LJ(audioMuteController);
            IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) audioMuteController.LIZ.getValue();
            if (iVoiceSceneService != null) {
                iVoiceSceneService.LIZIZ(audioMuteController.LIZIZ);
            }
        }
        this.LIZLLL = null;
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null) {
            interfaceC1684230tow.release();
        }
        this.LIZJ = null;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext
    public final void LIZ() {
        AudioManager audioManager;
        C09DR player;
        C20106213ez c20106213ez = this.LIZJ;
        if (c20106213ez != null) {
            c20106213ez.LJJJJL(0);
            c20106213ez.setLoop(false);
            InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.LJJLJ(c20106213ez);
            }
            if (this.LIZ != null) {
                Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("audio");
                if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3) == 0) {
                    String string = this.LIZ.getString(R.string.__res_0x7f115de4);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.LIZ, string, null, null, 0, false, null, false, 236, null);
                }
            }
        }
    }

    public AudioPlayController(Context context) {
        this.LIZ = context;
    }

    public final void LIZJ(InterfaceC1685030tqE listener) {
        C09DR player;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ(new C1685020tqD(listener));
        }
    }

    public final void LJ(InterfaceC1685030tqE listener) {
        C09DR player;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(new C1685020tqD(listener));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0tow r0 = r3.LIZIZ
            if (r0 == 0) goto L17
            X.09DR r0 = r0.getPlayer()
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r1 = r0.getPlayerState()
        L13:
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_RELEASED
            if (r1 != r0) goto L30
        L17:
            X.0toI r1 = new X.0toI
            com.ss.android.ugc.aweme.o.oplayer.DPlayerScene r0 = com.ss.android.ugc.aweme.o.oplayer.DPlayerScene.AUDIO_WAVE_PLAYER
            r1.<init>(r0)
            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r0 = r1.LIZ
            X.0tow r0 = X.C1684210tou.LIZLLL(r0)
            r3.LIZIZ = r0
            X.09DR r1 = r0.getPlayer()
            if (r1 == 0) goto L30
            r0 = 0
            r1.setLoop(r0)
        L30:
            X.0tow r1 = r3.LIZIZ
            if (r1 == 0) goto L3c
            X.0abP r0 = new X.0abP
            r0.<init>()
            r1.LJIILL(r0)
        L3c:
            X.0txB r2 = X.InterfaceC1685040tqF.LIZIZ
            kotlin.jvm.internal.ALambdaS917S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS917S0100000_33
            r0 = 172(0xac, float:2.41E-43)
            r1.<init>(r3, r0)
            X.13ez r0 = r2.LIZIZ(r4, r1)
            r3.LIZJ = r0
            com.ss.android.ugc.aweme.closefriends.audio.wave.AudioMuteController r0 = new com.ss.android.ugc.aweme.closefriends.audio.wave.AudioMuteController
            r0.<init>()
            r3.LIZJ(r0)
            r3.LIZLLL = r0
            return
        L56:
            r1 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayController.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
