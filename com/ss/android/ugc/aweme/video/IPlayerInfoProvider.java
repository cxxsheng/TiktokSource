package com.ss.android.ugc.aweme.video;

import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* loaded from: classes28.dex */
public interface IPlayerInfoProvider {
    float LIZJ();

    boolean LIZLLL();

    int LJIIL();

    int LJIILJJIL();

    int LJIILL();

    int LJIILLIIL();

    int LJIIZILJ();

    SimVideoUrlModel LJJII();

    <T> T execCommand(PlayerCommand<T> playerCommand);

    float getBitrate();

    long getCurrentPosition();

    long getDuration();

    PlayerConfig.Type getPlayerType();

    int getVideoHeight();

    IPlayer.VideoInfo getVideoInfo();

    int getVideoWidth();

    boolean isMute();

    boolean isPlaying();

    boolean isPrepared();
}
