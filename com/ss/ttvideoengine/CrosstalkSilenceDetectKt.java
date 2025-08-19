package com.ss.ttvideoengine;

import X.C0IPE;
import X.C0IPF;
import X.C0IPG;
import X.InterfaceC2178721A8l;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CrosstalkSilenceDetectKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(481));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(482));

    public static final List<Long> LJFF() {
        return (List) LIZ.getValue();
    }

    public static final List<Long> LJI() {
        return (List) LIZIZ.getValue();
    }

    public static final HashMap<String, Object> LIZLLL(InterfaceC2178721A8l interfaceC2178721A8l) {
        int currentPosition;
        HashMap<String, Object> map = new HashMap<>();
        if (interfaceC2178721A8l == null) {
            return map;
        }
        String tag = interfaceC2178721A8l.getTag();
        if (tag != null) {
            map.put("tag", tag);
        }
        String subTag = interfaceC2178721A8l.getSubTag();
        if (subTag != null) {
            map.put("subtag", subTag);
        }
        map.put("type", "tt_player");
        map.put("is_live", 0);
        map.put("is_mute", Boolean.valueOf(interfaceC2178721A8l.isMute()));
        map.put("volume", Float.valueOf(interfaceC2178721A8l.getVolume()));
        MediaPlayer mediaPlayer = interfaceC2178721A8l.getMediaPlayer();
        if (mediaPlayer != null) {
            currentPosition = mediaPlayer.getCurrentPosition();
        } else {
            currentPosition = -1;
        }
        map.put("crosstalk_progress", Integer.valueOf(currentPosition));
        String videoID = interfaceC2178721A8l.getVideoID();
        if (videoID != null) {
            map.put("video_id", videoID);
        }
        return map;
    }

    public static final HashMap<String, Object> LJ(C0IPE c0ipe) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("hash", Integer.valueOf(c0ipe.LIZIZ));
        map.put("subtag", c0ipe.LIZJ);
        map.put("video_id", c0ipe.LIZLLL);
        map.put("start_ts", Long.valueOf(c0ipe.LJFF));
        map.put("is_mute", Boolean.valueOf(c0ipe.LJII));
        map.put("volume", Float.valueOf(c0ipe.LJI));
        map.put("is_live", Boolean.valueOf(Intrinsics.areEqual(c0ipe.LIZ, "live")));
        map.put("type", c0ipe.LIZ);
        return map;
    }

    public static final int LJII(InterfaceC2178721A8l interfaceC2178721A8l) {
        int iValueOf;
        MediaPlayer mediaPlayer;
        if (interfaceC2178721A8l == null) {
            return 0;
        }
        if (PlayerSettingCenter.getCrosstalkProgressNotZeroCheck() && ((mediaPlayer = interfaceC2178721A8l.getMediaPlayer()) == null || mediaPlayer.getCurrentPosition() <= 0)) {
            return 4;
        }
        if (PlayerSettingCenter.getCrosstalkProgressUpdateCheck()) {
            Integer num = TTVideoEngineMonitor.allEngineProgress.get(interfaceC2178721A8l.getHash());
            MediaPlayer mediaPlayer2 = interfaceC2178721A8l.getMediaPlayer();
            if (mediaPlayer2 != null) {
                iValueOf = Integer.valueOf(mediaPlayer2.getCurrentPosition());
            } else {
                iValueOf = -1;
            }
            if (Intrinsics.areEqual(num, iValueOf)) {
                return 4;
            }
        }
        if (interfaceC2178721A8l.isMute()) {
            return 1;
        }
        if (interfaceC2178721A8l.getVolume() == 0.0f) {
            return 2;
        }
        MediaPlayer mediaPlayer3 = interfaceC2178721A8l.getMediaPlayer();
        if (mediaPlayer3 == null || mediaPlayer3.getIntOption(61, -1) != 0) {
            return 0;
        }
        return 3;
    }

    public static final C0IPF LJIIIZ(C0IPF c0ipf, C0IPE playInfo) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        if (c0ipf == null) {
            return null;
        }
        C0IPG<String> c0ipgLIZIZ = c0ipf.LIZIZ();
        if (c0ipgLIZIZ != null && c0ipgLIZIZ.LIZ()) {
            String str = playInfo.LIZJ;
            C0IPG<String> c0ipgLIZIZ2 = c0ipf.LIZIZ();
            if (c0ipgLIZIZ2 != null) {
                strLIZIZ = c0ipgLIZIZ2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!Intrinsics.areEqual(str, strLIZIZ)) {
                return null;
            }
        }
        return c0ipf;
    }

    public static final C0IPF LJIIIIZZ(C0IPF c0ipf, InterfaceC2178721A8l engine) {
        String strLIZIZ;
        String strLIZIZ2;
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (c0ipf == null) {
            return null;
        }
        C0IPG<String> c0ipgLIZJ = c0ipf.LIZJ();
        if (c0ipgLIZJ != null && c0ipgLIZJ.LIZ()) {
            String tag = engine.getTag();
            C0IPG<String> c0ipgLIZJ2 = c0ipf.LIZJ();
            if (c0ipgLIZJ2 != null) {
                strLIZIZ2 = c0ipgLIZJ2.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            if (!Intrinsics.areEqual(tag, strLIZIZ2)) {
                return null;
            }
        }
        C0IPG<String> c0ipgLIZIZ = c0ipf.LIZIZ();
        if (c0ipgLIZIZ != null && c0ipgLIZIZ.LIZ()) {
            String subTag = engine.getSubTag();
            C0IPG<String> c0ipgLIZIZ2 = c0ipf.LIZIZ();
            if (c0ipgLIZIZ2 != null) {
                strLIZIZ = c0ipgLIZIZ2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!Intrinsics.areEqual(subTag, strLIZIZ)) {
                return null;
            }
        }
        return c0ipf;
    }

    public static final boolean LIZ(InterfaceC2178721A8l left, InterfaceC2178721A8l right) {
        Set<Long> setLIZIZ;
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        List<C0IPF> listLIZ = PlayerSettingCenter.getCrosstalkWhiteList().LIZ();
        if (listLIZ != null && (!listLIZ.isEmpty()) && (setLIZIZ = PlayerSettingCenter.getCrosstalkWhiteList().LIZIZ()) != null && (!setLIZIZ.isEmpty())) {
            LJFF().clear();
            LJI().clear();
            for (C0IPF c0ipf : listLIZ) {
                C0IPF c0ipfLJIIIIZZ = LJIIIIZZ(c0ipf, left);
                if (c0ipfLJIIIIZZ != null) {
                    LJFF().add(Long.valueOf(c0ipfLJIIIIZZ.LIZ()));
                }
                C0IPF c0ipfLJIIIIZZ2 = LJIIIIZZ(c0ipf, right);
                if (c0ipfLJIIIIZZ2 != null) {
                    LJI().add(Long.valueOf(c0ipfLJIIIIZZ2.LIZ()));
                }
            }
            if (!LJFF().isEmpty() && !LJI().isEmpty()) {
                Iterator<T> it = LJFF().iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    Iterator<T> it2 = LJI().iterator();
                    while (it2.hasNext()) {
                        if (setLIZIZ.contains(Long.valueOf(((Number) it2.next()).longValue() * jLongValue))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LIZIZ(InterfaceC2178721A8l left, C0IPE right) {
        Set<Long> setLIZIZ;
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        List<C0IPF> listLIZ = PlayerSettingCenter.getCrosstalkWhiteList().LIZ();
        if (listLIZ != null && (!listLIZ.isEmpty()) && (setLIZIZ = PlayerSettingCenter.getCrosstalkWhiteList().LIZIZ()) != null && (!setLIZIZ.isEmpty())) {
            LJFF().clear();
            LJI().clear();
            for (C0IPF c0ipf : listLIZ) {
                C0IPF c0ipfLJIIIIZZ = LJIIIIZZ(c0ipf, left);
                if (c0ipfLJIIIIZZ != null) {
                    LJFF().add(Long.valueOf(c0ipfLJIIIIZZ.LIZ()));
                }
                C0IPF c0ipfLJIIIZ = LJIIIZ(c0ipf, right);
                if (c0ipfLJIIIZ != null) {
                    LJI().add(Long.valueOf(c0ipfLJIIIZ.LIZ()));
                }
            }
            if (!LJFF().isEmpty() && !LJI().isEmpty()) {
                Iterator<T> it = LJFF().iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    Iterator<T> it2 = LJI().iterator();
                    while (it2.hasNext()) {
                        if (setLIZIZ.contains(Long.valueOf(((Number) it2.next()).longValue() * jLongValue))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LIZJ(C0IPE left, C0IPE right) {
        Set<Long> setLIZIZ;
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        List<C0IPF> listLIZ = PlayerSettingCenter.getCrosstalkWhiteList().LIZ();
        if (listLIZ != null && (!listLIZ.isEmpty()) && (setLIZIZ = PlayerSettingCenter.getCrosstalkWhiteList().LIZIZ()) != null && (!setLIZIZ.isEmpty())) {
            LJFF().clear();
            LJI().clear();
            for (C0IPF c0ipf : listLIZ) {
                C0IPF c0ipfLJIIIZ = LJIIIZ(c0ipf, left);
                if (c0ipfLJIIIZ != null) {
                    LJFF().add(Long.valueOf(c0ipfLJIIIZ.LIZ()));
                }
                C0IPF c0ipfLJIIIZ2 = LJIIIZ(c0ipf, right);
                if (c0ipfLJIIIZ2 != null) {
                    LJI().add(Long.valueOf(c0ipfLJIIIZ2.LIZ()));
                }
            }
            if (!LJFF().isEmpty() && !LJI().isEmpty()) {
                Iterator<T> it = LJFF().iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    Iterator<T> it2 = LJI().iterator();
                    while (it2.hasNext()) {
                        if (setLIZIZ.contains(Long.valueOf(((Number) it2.next()).longValue() * jLongValue))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
