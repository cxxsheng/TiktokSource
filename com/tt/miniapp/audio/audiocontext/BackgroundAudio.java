package com.tt.miniapp.audio.audiocontext;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.audio.audiocontext.AudioManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BackgroundAudio extends TTVideoAudio {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final AudioManager.BgSendMsgStateListener listener;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.audio.audiocontext.TTVideoAudio, com.tt.miniapp.audio.audiocontext.AudioManager
    public String getTAG() {
        return "BackGroundAudio";
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final AudioManager.BgSendMsgStateListener getListener() {
        return this.listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundAudio(BdpAppContext bdpAppContext, AudioManager.BgSendMsgStateListener listener) {
        super(bdpAppContext, "backgroundAudio");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.appContext = bdpAppContext;
        this.listener = listener;
    }

    @Override // com.tt.miniapp.audio.audiocontext.TTVideoAudio, com.tt.miniapp.audio.audiocontext.AudioManager
    public void sendMsgState(int i, String state, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.listener.onSendMsgState(i, state, map);
    }
}
