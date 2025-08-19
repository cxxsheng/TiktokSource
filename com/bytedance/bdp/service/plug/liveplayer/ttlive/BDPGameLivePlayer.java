package com.bytedance.bdp.service.plug.liveplayer.ttlive;

import X.C1810730x6y;
import X.C1810760x71;
import android.graphics.Point;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.model.LiveURL;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BDPGameLivePlayer implements IGameTTLivePlayer {
    public final C1810760x71 LIZ;
    public final String LIZIZ;
    public volatile IGameTTLivePlayer.PlayerState LIZJ;
    public IGameTTLivePlayerListener LIZLLL;
    public final Lazy LJ;

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final IGameTTLivePlayer.PlayerState getPlayState() {
        return this.LIZJ;
    }

    public final VideoLiveManager LIZ() {
        return (VideoLiveManager) this.LJ.getValue();
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final void reset() {
        LIZIZ(IGameTTLivePlayer.PlayerState.INIT);
        LIZ().reset();
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final Point getVideoSize() {
        return new Point(LIZ().getVideoWidth(), LIZ().getVideoHeight());
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final boolean isPlaying() {
        int i = C1810730x6y.LIZ[this.LIZJ.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return true;
        }
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final void pause() {
        IGameTTLivePlayer.PlayerState playerState = this.LIZJ;
        IGameTTLivePlayer.PlayerState playerState2 = IGameTTLivePlayer.PlayerState.STOPPED;
        if (playerState == playerState2) {
            return;
        }
        LIZ().stop();
        LIZIZ(playerState2);
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final void play() {
        if (this.LIZJ == IGameTTLivePlayer.PlayerState.PLAYING) {
            return;
        }
        LIZ().play();
        LIZIZ(IGameTTLivePlayer.PlayerState.FETCHING);
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final void release() {
        this.LIZLLL = null;
        if (LIZ().isPlaying()) {
            LIZ().stop();
        }
        LIZ().release();
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final void stop() {
        IGameTTLivePlayer.PlayerState playerState = this.LIZJ;
        IGameTTLivePlayer.PlayerState playerState2 = IGameTTLivePlayer.PlayerState.STOPPED;
        if (playerState == playerState2) {
            return;
        }
        LIZ().stop();
        LIZIZ(playerState2);
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final void muted(boolean z) {
        LIZ().setMute(z);
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final void setListener(IGameTTLivePlayerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
    public final void setSurface(Surface surface) {
        LIZ().setSurface(surface);
    }

    public BDPGameLivePlayer(C1810760x71 livePlayerBuilder) {
        Intrinsics.checkNotNullParameter(livePlayerBuilder, "livePlayerBuilder");
        this.LIZ = livePlayerBuilder;
        this.LIZIZ = "DBPLivePlayer";
        this.LIZJ = IGameTTLivePlayer.PlayerState.INIT;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 126));
    }

    public final void LIZIZ(IGameTTLivePlayer.PlayerState playerState) {
        synchronized (this) {
            this.LIZJ = playerState;
            IGameTTLivePlayerListener iGameTTLivePlayerListener = this.LIZLLL;
            if (iGameTTLivePlayerListener != null) {
                iGameTTLivePlayerListener.onPlayStateChanged(this.LIZJ);
            }
        }
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer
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
