package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import X.C1DSE;
import X.C2259911DQs;
import X.C2259921DQt;
import X.InterfaceC2259851DQm;
import X.InterfaceC722480SFn;
import X.InterfaceC729560Scp;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.SoundEffectPlayHelper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class SoundEffectPlayHelper {
    public final LifecycleAwareMusicPlayer LIZ;
    public MusicBuzModel LIZIZ;
    public final Lazy LIZJ;
    public final List<C1DSE> LIZLLL;

    public SoundEffectPlayHelper(LifecycleAwareMusicPlayer musicPlayer) {
        Intrinsics.checkNotNullParameter(musicPlayer, "musicPlayer");
        this.LIZ = musicPlayer;
        musicPlayer.LIZ(new InterfaceC729560Scp() { // from class: X.1DSC
            @Override // X.InterfaceC729560Scp
            public final void LJ() {
            }

            @Override // X.InterfaceC729560Scp
            public final void LJJIFFI() {
            }

            @Override // X.InterfaceC729560Scp
            public final void LJJII() {
            }

            @Override // X.InterfaceC729560Scp
            public final void LJJIJLIJ(float f, int i) {
            }

            @Override // X.InterfaceC729560Scp
            public final void LJL() {
            }

            @Override // X.InterfaceC729560Scp
            public final void onPrepared() {
            }

            @Override // X.InterfaceC729560Scp
            public final void onPlayCompleted() {
                SoundEffectPlayHelper soundEffectPlayHelper = this.LIZ;
                soundEffectPlayHelper.LIZ.e = false;
                MusicBuzModel musicBuzModel = soundEffectPlayHelper.LIZIZ;
                if (musicBuzModel != null) {
                    ((C1DSE) soundEffectPlayHelper.LIZJ.getValue()).LIZIZ(musicBuzModel);
                }
                soundEffectPlayHelper.LIZIZ = null;
            }

            @Override // X.InterfaceC729560Scp
            public final void onFailed(int i, String failedMsg) {
                Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
                this.LIZ.LIZ.e = false;
            }
        });
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 600));
        this.LIZLLL = new ArrayList();
    }

    public static boolean LIZ(MusicBuzModel musicBuzModel) {
        String strLIZJ;
        String strLIZJ2 = C2259921DQt.LIZJ(musicBuzModel);
        if (strLIZJ2 != null && strLIZJ2.length() != 0) {
            Intrinsics.checkNotNull(strLIZJ2);
        } else {
            strLIZJ2 = "";
        }
        InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
        String urlKey = null;
        if (interfaceC2259851DQmLJ != null) {
            UrlModel playUrl = musicBuzModel.getMusic().getPlayUrl();
            if (playUrl != null) {
                strLIZJ = C2259911DQs.LIZJ(playUrl);
            } else {
                strLIZJ = null;
            }
            UrlModel playUrl2 = musicBuzModel.getMusic().getPlayUrl();
            if (playUrl2 != null) {
                urlKey = playUrl2.getUrlKey();
            }
            String strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(strLIZJ, urlKey);
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                Intrinsics.checkNotNull(strLIZIZ);
                strLIZJ2 = strLIZIZ;
            }
        }
        musicBuzModel.setLocalPath(strLIZJ2);
        return !StringsKt__StringsKt.isBlank(strLIZJ2);
    }

    public final void LIZIZ(final MusicBuzModel musicBuzModel) {
        Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
        this.LIZIZ = musicBuzModel;
        if (LIZ(musicBuzModel)) {
            musicBuzModel.setMusicType(MusicBuzModel.MusicType.LOCAL);
            ((C1DSE) this.LIZJ.getValue()).LJ(musicBuzModel);
            this.LIZ.LJ(musicBuzModel, 0, musicBuzModel.getDuration(), false);
        } else {
            ((C1DSE) this.LIZJ.getValue()).LIZJ(musicBuzModel);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
            if (interfaceC2259851DQmLJ == null) {
                return;
            }
            interfaceC2259851DQmLJ.LIZJ(musicBuzModel.getMusic().getPlayUrl(), "adv_sound_effect_panel", new InterfaceC722480SFn() { // from class: com.ss.android.ugc.aweme.tools.infini.music.soundeffect.SoundEffectPlayHelper$startStreamDownload$1
                @Override // X.InterfaceC722480SFn
                public final void LIZ(String str) {
                }

                @Override // X.InterfaceC722480SFn
                public final void onStart() {
                }

                @Override // X.InterfaceC722480SFn
                public final void onFinish(String str) {
                    SoundEffectPlayHelper soundEffectPlayHelper = this.LIZ;
                    MusicBuzModel musicBuzModel2 = musicBuzModel;
                    soundEffectPlayHelper.getClass();
                    SoundEffectPlayHelper.LIZ(musicBuzModel2);
                    SoundEffectPlayHelper soundEffectPlayHelper2 = this.LIZ;
                    MusicBuzModel musicBuzModel3 = musicBuzModel;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    soundEffectPlayHelper2.getClass();
                    CreativeMonitorExperiment.LJII("tool_performance_resource_download", new SoundEffectPlayHelper$mobSoundEffectDownload$1(1, musicBuzModel3, jCurrentTimeMillis2, null));
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS573S0200000_48(this.LIZ, musicBuzModel, 95));
                }

                @Override // X.InterfaceC722480SFn
                public final void onError(String str, String str2) {
                    String str3;
                    SoundEffectPlayHelper soundEffectPlayHelper = this.LIZ;
                    MusicBuzModel musicBuzModel2 = musicBuzModel;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    soundEffectPlayHelper.getClass();
                    CreativeMonitorExperiment.LJII("tool_performance_resource_download", new SoundEffectPlayHelper$mobSoundEffectDownload$1(0, musicBuzModel2, jCurrentTimeMillis2, str3));
                    C1DSE c1dse = (C1DSE) this.LIZ.LIZJ.getValue();
                    MusicBuzModel musicBuzModel3 = musicBuzModel;
                    boolean zAreEqual = Intrinsics.areEqual(musicBuzModel3, this.LIZ.LIZIZ);
                    if (str2 == null) {
                        str2 = "";
                    }
                    c1dse.LIZ(musicBuzModel3, zAreEqual, str2);
                }
            });
        }
    }
}
