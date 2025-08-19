package com.ss.android.ugc.aweme.back_ground_play.helper;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BgPlaybackModeHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(178));

    public static boolean LIZ() {
        if (LIZIZ() == PlaybackMode.AUTO_NEXT) {
            return true;
        }
        return false;
    }

    public static Keva LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static void LIZLLL() {
        int iLIZ = BgAudioPlaybackModeConfig.LIZ().LIZ();
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ == 3) {
                    LIZJ().storeInt("bg_play_playback_mode", PlaybackMode.REPEAT_CURRENT.getIndex());
                    return;
                }
                return;
            }
            LIZJ().storeInt("bg_play_playback_mode", PlaybackMode.AUTO_NEXT.getIndex());
            return;
        }
        LIZJ().storeInt("bg_play_playback_mode", PlaybackMode.COMPLETE_PAUSE.getIndex());
    }

    public static PlaybackMode LIZIZ() {
        PlaybackMode playbackMode;
        int iLIZ = BgAudioPlaybackModeConfig.LIZ().LIZ();
        if (iLIZ != 1) {
            if (iLIZ == 2 || iLIZ != 3) {
                playbackMode = PlaybackMode.AUTO_NEXT;
            } else {
                playbackMode = PlaybackMode.REPEAT_CURRENT;
            }
        } else {
            playbackMode = PlaybackMode.COMPLETE_PAUSE;
        }
        int i = LIZJ().getInt("bg_play_playback_mode", playbackMode.getIndex());
        PlaybackMode.Companion.getClass();
        PlaybackMode playbackMode2 = PlaybackMode.indexToMode$delegate.getValue().get(Integer.valueOf(i));
        if (playbackMode2 == null) {
            playbackMode2 = PlaybackMode.AUTO_NEXT;
        }
        return playbackMode2;
    }

    public static void LJ(PlaybackMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        LIZJ().storeInt("bg_play_playback_mode", mode.getIndex());
    }
}
