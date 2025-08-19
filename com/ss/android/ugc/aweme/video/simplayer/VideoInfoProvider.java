package com.ss.android.ugc.aweme.video.simplayer;

import X.C1399070mP0;
import X.C13Z1;
import X.C20070713Yg;
import X.C20084113bQ;
import X.C20091113cY;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;

/* loaded from: classes36.dex */
public class VideoInfoProvider implements ISimPlayer.IVideoInfoProvider {
    public final ISimplifyPlayer LIZ;
    public final SimPlayer LIZIZ;

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public Callable<C1399070mP0> LJ(float f) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public /* synthetic */ Bitmap LJIIJ(float f) {
        return ISimPlayer.IVideoInfoProvider.CC.$default$getProgressThumb(this, f);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public IVideoThumbInfo LJIJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final PlayerConfig.Type getPlayerType() {
        return PlayerConfig.Type.TT;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final IResolution[] LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final ManualResolution LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final ManualResolution[] LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final float LJIILJJIL() {
        return this.LIZ.LJJI(3);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final PrepareData LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final float LJIJI() {
        return this.LIZ.LJJI(2);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final PrepareData LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final SimVideoUrlModel LJJIII() {
        return this.LIZIZ.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final String LJJIIZ() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final PrepareData LJJIJIIJI() {
        return this.LIZIZ.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final IResolution getCurrentResolution() {
        return this.LIZ.getCurrentResolution();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final String getPlayerVersion() {
        return this.LIZ.getVersion();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final IPlayer.VideoInfo getVideoInfo() {
        return this.LIZ.getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final boolean isMute() {
        return this.LIZ.isMute();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public void startSamplePlayProgress() {
        ISimplifyPlayer iSimplifyPlayer = this.LIZ;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.startSamplePlayProgress();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public void stopSamplePlayProgress() {
        ISimplifyPlayer iSimplifyPlayer = this.LIZ;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.stopSamplePlayProgress();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final float LIZJ() {
        return this.LIZ.LJJI(10);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJIIL() {
        IPlayer.VideoInfo videoInfo = this.LIZ.getVideoInfo();
        if (videoInfo != null) {
            return videoInfo.LIZ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJIILL() {
        IPlayer.VideoInfo videoInfo = this.LIZ.getVideoInfo();
        if (videoInfo != null) {
            return videoInfo.codecName;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJIILLIIL() {
        IPlayer.VideoInfo videoInfo = this.LIZ.getVideoInfo();
        if (videoInfo != null) {
            return videoInfo.LIZIZ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJIL() {
        return (int) this.LIZ.LJJI(19);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJJIIZI() {
        return (int) this.LIZ.LJJI(9);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final float getBitrate() {
        return this.LIZ.LJJI(8);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final long getCurrentPosition() {
        return this.LIZ.getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final long getDuration() {
        return this.LIZ.getDuration();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final String getFileFormat() {
        String str = (String) this.LIZ.execCommand(C20070713Yg.e);
        if (str == null) {
            return "Unknown";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int getHeight() {
        IPlayer.VideoInfo videoInfo = this.LIZ.getVideoInfo();
        if (videoInfo != null) {
            return videoInfo.height;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int getWatchedDuration() {
        ISimplifyPlayer iSimplifyPlayer = this.LIZ;
        if (iSimplifyPlayer != null) {
            return iSimplifyPlayer.getWatchedDuration();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int getWidth() {
        IPlayer.VideoInfo videoInfo = this.LIZ.getVideoInfo();
        if (videoInfo != null) {
            return videoInfo.width;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final OnUIPlayListener getOnUIPlayListener() {
        if (this.LIZ.getOnUIPlayListener() != null) {
            return this.LIZ.getOnUIPlayListener().getWrapperedListener();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final float getSpeed() {
        Float f;
        ISimplifyPlayer iSimplifyPlayer = this.LIZ;
        if (iSimplifyPlayer != null && (f = (Float) iSimplifyPlayer.execCommand(C13Z1.e)) != null) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public void LIZIZ(int i) {
        ISimplifyPlayer iSimplifyPlayer = this.LIZ;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.LIZIZ(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final IPlayer.VideoInfo LJIIIIZZ(String str) {
        return this.LIZ.LJIIIIZZ(str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final boolean LJIILIIL(String str) {
        return this.LIZ.LJIILIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final String LJJI(String str) {
        return this.LIZ.LJJJJJL(str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final long getCurrentPosition(String str) {
        return this.LIZ.getCurrentPosition(str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final long getDuration(String str) {
        return this.LIZ.getDuration(str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJIIJJI(String str) {
        IPlayer.VideoInfo videoInfoLJIIIIZZ = this.LIZ.LJIIIIZZ(str);
        if (videoInfoLJIIIIZZ != null) {
            return videoInfoLJIIIIZZ.height;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final String LJIJJ(String str) {
        String str2 = (String) this.LIZ.execCommand(str, C20070713Yg.e);
        if (str2 == null) {
            return "Unknown";
        }
        return str2;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final String LJIJJLI(String str) {
        IPlayer.VideoInfo videoInfoLJIIIIZZ = this.LIZ.LJIIIIZZ(str);
        if (videoInfoLJIIIIZZ != null) {
            return videoInfoLJIIIIZZ.hwCodecName;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJJ(String str) {
        IPlayer.VideoInfo videoInfoLJIIIIZZ = this.LIZ.LJIIIIZZ(str);
        if (videoInfoLJIIIIZZ != null) {
            return videoInfoLJIIIIZZ.codecName;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJJIIJ(String str) {
        return (int) this.LIZ.LJIIIZ(9, str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJJIJ(String str) {
        IPlayer.VideoInfo videoInfoLJIIIIZZ = this.LIZ.LJIIIIZZ(str);
        if (videoInfoLJIIIIZZ != null) {
            return videoInfoLJIIIIZZ.LIZIZ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final float LJJIJIL(String str) {
        return this.LIZ.LJIIIZ(8, str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJJIJL(String str) {
        IPlayer.VideoInfo videoInfoLJIIIIZZ = this.LIZ.LJIIIIZZ(str);
        if (videoInfoLJIIIIZZ != null) {
            return videoInfoLJIIIIZZ.LIZ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final float LJJIJLIJ(String str) {
        return this.LIZ.LJIIIZ(10, str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJJIZ(String str) {
        IPlayer.VideoInfo videoInfoLJIIIIZZ = this.LIZ.LJIIIIZZ(str);
        if (videoInfoLJIIIIZZ != null) {
            return videoInfoLJIIIIZZ.width;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        SimPlayer simPlayer = this.LIZIZ;
        if (simPlayer != null) {
            return (T) simPlayer.execCommand(playerCommand);
        }
        return (T) playerCommand.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final SimVideoUrlModel LJJIFFI(String str) {
        SimPlayer simPlayer;
        LinkedHashMap<String, SimVideoUrlModel> linkedHashMap;
        if (str == null || (simPlayer = this.LIZIZ) == null || (linkedHashMap = simPlayer.LJJ) == null) {
            return null;
        }
        return linkedHashMap.get(str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final C20084113bQ LJJIL(String str) {
        SimPlayer simPlayer = this.LIZIZ;
        if (simPlayer != null && str != null) {
            return simPlayer.getFirstFrameTimePeriod(str);
        }
        return new C20084113bQ();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final C20091113cY getPrepareTimeInfo(String str) {
        SimPlayer simPlayer;
        if (!TextUtils.isEmpty(str) && (simPlayer = this.LIZIZ) != null) {
            return simPlayer.getPrepareTimeInfo(str);
        }
        return new C20091113cY();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final float LJIIIZ(int i, String str) {
        return this.LIZ.LJIIIZ(i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final Object LJJIJIIJIL(String str, PlayerCommand.Getter getter) {
        SimPlayer simPlayer = this.LIZIZ;
        if (simPlayer != null) {
            return simPlayer.execCommand(str, getter);
        }
        return getter.c;
    }

    public VideoInfoProvider(ISimplifyPlayer iSimplifyPlayer, SimPlayer simPlayer, KeepState keepState) {
        this.LIZ = iSimplifyPlayer;
        this.LIZIZ = simPlayer;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final int LJJIIJZLJL(PlayerConfig.Type type, boolean z, boolean z2) {
        return this.LIZIZ.getWaterLevelOfStartPlaying(type, false, z, z2);
    }
}
