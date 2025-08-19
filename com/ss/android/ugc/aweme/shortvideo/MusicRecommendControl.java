package com.ss.android.ugc.aweme.shortvideo;

import X.C1DRE;
import X.C701690RXo;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class MusicRecommendControl {
    public static final Map<MusicSource, AVMusic> LIZ = new LinkedHashMap();
    public static ToolEntrance LIZIZ = ToolEntrance.UNKNOWN;
    public static String LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes30.dex */
    public static final class MusicEntrance {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MusicEntrance[] $VALUES;
        public static final MusicEntrance RECORD;
        public static final MusicEntrance SLIDE_SHOW;
        public static final MusicEntrance UPLOAD;

        public static EnumEntries<MusicEntrance> getEntries() {
            return $ENTRIES;
        }

        public static MusicEntrance[] values() {
            return (MusicEntrance[]) $VALUES.clone();
        }

        static {
            MusicEntrance musicEntrance = new MusicEntrance("RECORD", 0);
            RECORD = musicEntrance;
            MusicEntrance musicEntrance2 = new MusicEntrance("UPLOAD", 1);
            UPLOAD = musicEntrance2;
            MusicEntrance musicEntrance3 = new MusicEntrance("SLIDE_SHOW", 2);
            SLIDE_SHOW = musicEntrance3;
            MusicEntrance[] musicEntranceArr = {musicEntrance, musicEntrance2, musicEntrance3};
            $VALUES = musicEntranceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(musicEntranceArr);
        }

        public static MusicEntrance valueOf(String str) {
            return (MusicEntrance) Enum.valueOf(MusicEntrance.class, str);
        }

        public MusicEntrance(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MusicSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MusicSource[] $VALUES;
        public static final MusicSource AI;
        public static final MusicSource CHALLENGE;
        public static final MusicSource DEFAULT;
        public static final MusicSource EFFECT_FORCE_BIND;
        public static final MusicSource KIND_EFFECT;
        public static final MusicSource NONE;
        public static final MusicSource SHOT_SAME;
        public static final MusicSource SLIDE_SHOW;
        public static final MusicSource USER_SELECT;

        public static EnumEntries<MusicSource> getEntries() {
            return $ENTRIES;
        }

        public static MusicSource[] values() {
            return (MusicSource[]) $VALUES.clone();
        }

        static {
            MusicSource musicSource = new MusicSource("USER_SELECT", 0);
            USER_SELECT = musicSource;
            MusicSource musicSource2 = new MusicSource("EFFECT_FORCE_BIND", 1);
            EFFECT_FORCE_BIND = musicSource2;
            MusicSource musicSource3 = new MusicSource("AI", 2);
            AI = musicSource3;
            MusicSource musicSource4 = new MusicSource("SLIDE_SHOW", 3);
            SLIDE_SHOW = musicSource4;
            MusicSource musicSource5 = new MusicSource("CHALLENGE", 4);
            CHALLENGE = musicSource5;
            MusicSource musicSource6 = new MusicSource("SHOT_SAME", 5);
            SHOT_SAME = musicSource6;
            MusicSource musicSource7 = new MusicSource("KIND_EFFECT", 6);
            KIND_EFFECT = musicSource7;
            MusicSource musicSource8 = new MusicSource("DEFAULT", 7);
            DEFAULT = musicSource8;
            MusicSource musicSource9 = new MusicSource("NONE", 8);
            NONE = musicSource9;
            MusicSource[] musicSourceArr = {musicSource, musicSource2, musicSource3, musicSource4, musicSource5, musicSource6, musicSource7, musicSource8, musicSource9};
            $VALUES = musicSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(musicSourceArr);
        }

        public static MusicSource valueOf(String str) {
            return (MusicSource) Enum.valueOf(MusicSource.class, str);
        }

        public MusicSource(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ToolEntrance {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ToolEntrance[] $VALUES;
        public static final ToolEntrance CHALLENGE;
        public static final ToolEntrance DEFAULT;
        public static final ToolEntrance DETAIL;
        public static final ToolEntrance PLUS;
        public static final ToolEntrance UNKNOWN;
        public static final ToolEntrance USER;

        public static EnumEntries<ToolEntrance> getEntries() {
            return $ENTRIES;
        }

        public static ToolEntrance[] values() {
            return (ToolEntrance[]) $VALUES.clone();
        }

        static {
            ToolEntrance toolEntrance = new ToolEntrance("UNKNOWN", 0);
            UNKNOWN = toolEntrance;
            ToolEntrance toolEntrance2 = new ToolEntrance("PLUS", 1);
            PLUS = toolEntrance2;
            ToolEntrance toolEntrance3 = new ToolEntrance("DETAIL", 2);
            DETAIL = toolEntrance3;
            ToolEntrance toolEntrance4 = new ToolEntrance("CHALLENGE", 3);
            CHALLENGE = toolEntrance4;
            ToolEntrance toolEntrance5 = new ToolEntrance("USER", 4);
            USER = toolEntrance5;
            ToolEntrance toolEntrance6 = new ToolEntrance("DEFAULT", 5);
            DEFAULT = toolEntrance6;
            ToolEntrance[] toolEntranceArr = {toolEntrance, toolEntrance2, toolEntrance3, toolEntrance4, toolEntrance5, toolEntrance6};
            $VALUES = toolEntranceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(toolEntranceArr);
        }

        public static ToolEntrance valueOf(String str) {
            return (ToolEntrance) Enum.valueOf(ToolEntrance.class, str);
        }

        public ToolEntrance(String str, int i) {
        }
    }

    public static RecommendForChooseMusic LIZIZ() {
        if (LIZIZ == ToolEntrance.UNKNOWN) {
            return null;
        }
        int i = C1DRE.LIZ[LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new RecommendForChooseMusic("0", "NONE", null);
                }
                AVMusic aVMusic = (AVMusic) ((LinkedHashMap) LIZ).get(MusicSource.CHALLENGE);
                if (aVMusic != null) {
                    return new RecommendForChooseMusic(String.valueOf(aVMusic.id), "CHALLENGE", LIZJ);
                }
            } else if (C701690RXo.LJ().LIZ == null) {
                AVMusic aVMusic2 = (AVMusic) ((LinkedHashMap) LIZ).get(MusicSource.SHOT_SAME);
                if (aVMusic2 != null) {
                    return new RecommendForChooseMusic(String.valueOf(aVMusic2.id), "SHOT_SAME", null);
                }
            } else {
                LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
                AVMusic aVMusic3 = (AVMusic) linkedHashMap.get(MusicSource.EFFECT_FORCE_BIND);
                if (aVMusic3 != null) {
                    AVMusic aVMusic4 = C701690RXo.LJ().LIZ;
                    if (aVMusic4 != null && aVMusic3.id == aVMusic4.id) {
                        AVMusic aVMusic5 = (AVMusic) linkedHashMap.get(MusicSource.SHOT_SAME);
                        if (aVMusic5 != null) {
                            return new RecommendForChooseMusic(String.valueOf(aVMusic5.id), "SHOT_SAME", null);
                        }
                        return new RecommendForChooseMusic(String.valueOf(aVMusic3.id), "EFFECT_FORCE_BIND", null);
                    }
                    return new RecommendForChooseMusic(String.valueOf(aVMusic3.id), "EFFECT_FORCE_BIND", null);
                }
                AVMusic aVMusic6 = (AVMusic) linkedHashMap.get(MusicSource.KIND_EFFECT);
                if (aVMusic6 != null) {
                    return new RecommendForChooseMusic(String.valueOf(aVMusic6.id), "KIND_EFFECT", null);
                }
            }
        } else {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) LIZ;
            if (linkedHashMap2.get(MusicSource.USER_SELECT) != null) {
                AVMusic aVMusic7 = (AVMusic) linkedHashMap2.get(MusicSource.EFFECT_FORCE_BIND);
                if (aVMusic7 != null) {
                    return new RecommendForChooseMusic(String.valueOf(aVMusic7.id), "EFFECT_FORCE_BIND", null);
                }
                return new RecommendForChooseMusic("0", "NONE", null);
            }
            AVMusic aVMusic8 = (AVMusic) linkedHashMap2.get(MusicSource.EFFECT_FORCE_BIND);
            if (aVMusic8 != null) {
                return new RecommendForChooseMusic(String.valueOf(aVMusic8.id), "EFFECT_FORCE_BIND", null);
            }
        }
        return new RecommendForChooseMusic("0", "NONE", null);
    }

    public static void LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "homepage", false, 2, (Object) null) && !"message".equals(str)) {
                if (!"music_detail".equals(str) && !"prop_page".equals(str) && !"single_song".equals(str)) {
                    if ("challenge".equals(str)) {
                        LIZIZ = ToolEntrance.CHALLENGE;
                        return;
                    }
                    if ("draft".equals(str)) {
                        LIZIZ = ToolEntrance.PLUS;
                        return;
                    }
                    if ("collection_music".equals(str)) {
                        LIZIZ = ToolEntrance.USER;
                        return;
                    } else if ("has_music_default".equals(str)) {
                        LIZIZ = ToolEntrance.DEFAULT;
                        return;
                    } else {
                        LIZIZ = ToolEntrance.UNKNOWN;
                        return;
                    }
                }
                LIZIZ = ToolEntrance.DETAIL;
                return;
            }
            LIZIZ = ToolEntrance.PLUS;
        }
    }

    public static RecommendForChooseMusic LIZ(int i, boolean z) {
        MusicEntrance musicEntrance;
        MusicEntrance musicEntrance2 = MusicEntrance.RECORD;
        if (z) {
            musicEntrance = MusicEntrance.SLIDE_SHOW;
        } else if (i == 2 || i != 6) {
            musicEntrance = MusicEntrance.UPLOAD;
        } else {
            musicEntrance = MusicEntrance.RECORD;
        }
        if (musicEntrance == MusicEntrance.SLIDE_SHOW) {
            AVMusic aVMusic = (AVMusic) ((LinkedHashMap) LIZ).get(MusicSource.SLIDE_SHOW);
            if (aVMusic != null) {
                return new RecommendForChooseMusic(String.valueOf(aVMusic.id), "SLIDE_SHOW", null);
            }
        }
        String str = null;
        if (LIZIZ == ToolEntrance.UNKNOWN) {
            return null;
        }
        int i2 = C1DRE.LIZ[LIZIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    return new RecommendForChooseMusic("0", "NONE", null);
                }
                AVMusic aVMusic2 = (AVMusic) ((LinkedHashMap) LIZ).get(MusicSource.CHALLENGE);
                if (aVMusic2 != null) {
                    return new RecommendForChooseMusic(String.valueOf(aVMusic2.id), "CHALLENGE", LIZJ);
                }
            } else if (C701690RXo.LJ().LIZ == null) {
                AVMusic aVMusic3 = (AVMusic) ((LinkedHashMap) LIZ).get(MusicSource.SHOT_SAME);
                if (aVMusic3 != null) {
                    return new RecommendForChooseMusic(String.valueOf(aVMusic3.id), "SHOT_SAME", null);
                }
            } else {
                LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
                AVMusic aVMusic4 = (AVMusic) linkedHashMap.get(MusicSource.AI);
                if (aVMusic4 != null) {
                    AVMusic aVMusic5 = (AVMusic) linkedHashMap.get(MusicSource.SHOT_SAME);
                    if (aVMusic5 != null) {
                        str = aVMusic5.mid;
                    }
                    if (Intrinsics.areEqual(str, aVMusic4.mid)) {
                        return new RecommendForChooseMusic("0", "NONE", null);
                    }
                    return new RecommendForChooseMusic(String.valueOf(aVMusic4.id), "AI", null);
                }
                AVMusic aVMusic6 = (AVMusic) linkedHashMap.get(MusicSource.KIND_EFFECT);
                if (aVMusic6 != null) {
                    return new RecommendForChooseMusic(String.valueOf(aVMusic6.id), "KIND_EFFECT", null);
                }
                return new RecommendForChooseMusic("0", "NONE", null);
            }
        } else {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) LIZ;
            if (linkedHashMap2.get(MusicSource.USER_SELECT) != null) {
                return new RecommendForChooseMusic("0", "NONE", null);
            }
            AVMusic aVMusic7 = (AVMusic) linkedHashMap2.get(MusicSource.EFFECT_FORCE_BIND);
            if (aVMusic7 != null) {
                return new RecommendForChooseMusic(String.valueOf(aVMusic7.id), "EFFECT_FORCE_BIND", null);
            }
            AVMusic aVMusic8 = (AVMusic) linkedHashMap2.get(MusicSource.AI);
            if (aVMusic8 != null) {
                return new RecommendForChooseMusic(String.valueOf(aVMusic8.id), "AI", null);
            }
        }
        return new RecommendForChooseMusic("0", "NONE", null);
    }

    public static void LIZLLL(MusicSource musicSource, AVMusic aVMusic, String str) {
        Intrinsics.checkNotNullParameter(musicSource, "musicSource");
        LIZ.put(musicSource, aVMusic);
        if (musicSource == MusicSource.CHALLENGE) {
            LIZJ = str;
        }
    }
}
