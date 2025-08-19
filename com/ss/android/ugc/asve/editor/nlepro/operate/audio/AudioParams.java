package com.ss.android.ugc.asve.editor.nlepro.operate.audio;

import X.C712830Rqw;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AudioParams {
    public final Type LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public float LJII;
    public double LJIIIIZZ;
    public float LJIIIZ;
    public boolean LJIIJ;
    public List<NLEPoint> LJIIJJI;
    public String LJIIL;
    public final List<C712830Rqw> LJIILIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AUDIO_RECORD;
        public static final Type BGM;
        public static final Type CUTSAME_MUTE;
        public static final Type CUTSAME_USER;
        public static final Type DUB;
        public static final Type EDITOR_MUSIC;
        public static final Type EFFECT_MUSIC_PGC;
        public static final Type EFFECT_MUSIC_UGC;
        public static final Type KTV_AUDIO_TUNING;
        public static final Type KTV_BGM;
        public static final Type KTV_ORIGIN;
        public static final Type KTV_VOICE;
        public static final Type ORIGIN;
        public static final Type ORIGIN_VOICE_CONVERSION;
        public static final Type REVERSE_AUDIO;
        public static final Type SOUND_EFFECT;
        public static final Type TEXT_SPEAK;
        public static final Type VOICE_PUBLISH;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("BGM", 0);
            BGM = type;
            Type type2 = new Type("TEXT_SPEAK", 1);
            TEXT_SPEAK = type2;
            Type type3 = new Type("ORIGIN", 2);
            ORIGIN = type3;
            Type type4 = new Type("REVERSE_AUDIO", 3);
            REVERSE_AUDIO = type4;
            Type type5 = new Type("KTV_BGM", 4);
            KTV_BGM = type5;
            Type type6 = new Type("KTV_VOICE", 5);
            KTV_VOICE = type6;
            Type type7 = new Type("KTV_ORIGIN", 6);
            KTV_ORIGIN = type7;
            Type type8 = new Type("CUTSAME_USER", 7);
            CUTSAME_USER = type8;
            Type type9 = new Type("CUTSAME_MUTE", 8);
            CUTSAME_MUTE = type9;
            Type type10 = new Type("KTV_AUDIO_TUNING", 9);
            KTV_AUDIO_TUNING = type10;
            Type type11 = new Type("DUB", 10);
            DUB = type11;
            Type type12 = new Type("VOICE_PUBLISH", 11);
            VOICE_PUBLISH = type12;
            Type type13 = new Type("EDITOR_MUSIC", 12);
            EDITOR_MUSIC = type13;
            Type type14 = new Type("SOUND_EFFECT", 13);
            SOUND_EFFECT = type14;
            Type type15 = new Type("ORIGIN_VOICE_CONVERSION", 14);
            ORIGIN_VOICE_CONVERSION = type15;
            Type type16 = new Type("AUDIO_RECORD", 15);
            AUDIO_RECORD = type16;
            Type type17 = new Type("EFFECT_MUSIC_UGC", 16);
            EFFECT_MUSIC_UGC = type17;
            Type type18 = new Type("EFFECT_MUSIC_PGC", 17);
            EFFECT_MUSIC_PGC = type18;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9, type10, type11, type12, type13, type14, type15, type16, type17, type18};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public String toString() {
        return "AudioParams(type=" + this.LIZ + ", filePath=" + this.LIZIZ + ", uuid=" + this.LIZJ + ", timeClipStart=" + this.LIZLLL + ", timeClipEnd=" + this.LJ + ", startTime=" + this.LJFF + ", endTime=" + this.LJI + ", volume=" + this.LJII + ", dbRange=" + this.LJIIIIZZ + ", speed=" + this.LJIIIZ + ", filterList=" + this.LJIILIIL + ')';
    }

    public AudioParams(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LJI = -2L;
        this.LJII = 1.0f;
        this.LJIIIZ = 1.0f;
        this.LJIILIIL = new ArrayList();
    }
}
