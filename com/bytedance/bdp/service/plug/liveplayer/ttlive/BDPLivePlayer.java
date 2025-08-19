package com.bytedance.bdp.service.plug.liveplayer.ttlive;

import X.C1796020wjF;
import X.C1810770x72;
import android.graphics.Point;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.model.LiveURL;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BDPLivePlayer implements ITTLivePlayer {
    public final C1810770x72 LIZ;
    public final String LIZIZ;
    public volatile ITTLivePlayer.PlayerState LIZJ;
    public ITTLivePlayerListener LIZLLL;
    public final Lazy LJ;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final ITTLivePlayer.PlayerState getPlayState() {
        return this.LIZJ;
    }

    public final VideoLiveManager LIZ() {
        return (VideoLiveManager) this.LJ.getValue();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final boolean isMuted() {
        return LIZ().isMute();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void reset() {
        LIZIZ(ITTLivePlayer.PlayerState.INIT);
        LIZ().reset();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final Point getVideoSize() {
        return new Point(LIZ().getVideoWidth(), LIZ().getVideoHeight());
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final boolean isPlaying() {
        int i = C1796020wjF.LIZ[this.LIZJ.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void pause() {
        ITTLivePlayer.PlayerState playerState = this.LIZJ;
        ITTLivePlayer.PlayerState playerState2 = ITTLivePlayer.PlayerState.STOPPED;
        if (playerState == playerState2) {
            return;
        }
        LIZ().stop();
        LIZIZ(playerState2);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void play() {
        if (this.LIZJ == ITTLivePlayer.PlayerState.PLAYING) {
            return;
        }
        LIZ().play();
        LIZIZ(ITTLivePlayer.PlayerState.FETCHING);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void release() {
        this.LIZLLL = null;
        if (LIZ().isPlaying()) {
            LIZ().stop();
        }
        LIZ().release();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void stop() {
        ITTLivePlayer.PlayerState playerState = this.LIZJ;
        ITTLivePlayer.PlayerState playerState2 = ITTLivePlayer.PlayerState.STOPPED;
        if (playerState == playerState2) {
            return;
        }
        LIZ().stop();
        LIZIZ(playerState2);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void muted(boolean z) {
        LIZ().setMute(z);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void setListener(ITTLivePlayerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void setSurface(Surface surface) {
        LIZ().setSurface(surface);
    }

    public BDPLivePlayer(C1810770x72 livePlayerBuilder) {
        Intrinsics.checkNotNullParameter(livePlayerBuilder, "livePlayerBuilder");
        this.LIZ = livePlayerBuilder;
        this.LIZIZ = "DBPLivePlayer";
        this.LIZJ = ITTLivePlayer.PlayerState.INIT;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, NitaOptAB.OPEN_ALL));
    }

    public final void LIZIZ(ITTLivePlayer.PlayerState playerState) {
        synchronized (this) {
            this.LIZJ = playerState;
            ITTLivePlayerListener iTTLivePlayerListener = this.LIZLLL;
            if (iTTLivePlayerListener != null) {
                iTTLivePlayerListener.onPlayStateChanged(this.LIZJ);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer
    public final void setDataSource(String url, Map<String, String> headers, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        LIZ().setPlayURLs(new LiveURL[]{new LiveURL(url, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)});
        LIZ().addExtraHttpRequestHeadersByUser(headers);
    }
}
