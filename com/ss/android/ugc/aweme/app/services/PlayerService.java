package com.ss.android.ugc.aweme.app.services;

import X.C1690670tzK;
import android.view.Surface;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayerService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;

/* loaded from: classes28.dex */
public class PlayerService implements IPlayerService {
    public static volatile PlayerService LIZJ;
    public IPlayerManager LIZ;
    public OnUIPlayListener LIZIZ;

    public static PlayerService LIZ() {
        if (LIZJ == null) {
            synchronized (PlayerService.class) {
                if (LIZJ == null) {
                    LIZJ = new PlayerService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayerService
    public final void pause() {
        LIZIZ().LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayerService
    public final void startSamplePlayProgress() {
        LIZIZ().startSamplePlayProgress();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayerService
    public final void stopPlay() {
        LIZIZ().stopPlay();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayerService
    public final void stopSamplePlayProgress() {
        LIZIZ().stopSamplePlayProgress();
    }

    public final IPlayerManager LIZIZ() {
        if (this.LIZ == null) {
            this.LIZ = C1690670tzK.LJII();
        }
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayerService
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        this.LIZIZ = onUIPlayListener;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayerService
    public final void resume(Surface surface, Video video) {
        LIZIZ().setOnUIPlayListener(this.LIZIZ);
        LIZIZ().setSurface(surface);
        LIZIZ().LJLLLL(video, this.LIZIZ, "player_service");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayerService
    public final void start(Surface surface, Video video) {
        LIZIZ().setOnUIPlayListener(this.LIZIZ);
        LIZIZ().setSurface(surface);
        LIZIZ().LLI(video, true, "player_service");
    }
}
