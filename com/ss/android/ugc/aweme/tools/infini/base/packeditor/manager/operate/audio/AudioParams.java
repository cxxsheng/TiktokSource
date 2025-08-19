package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C712840Rqx;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AudioParams {
    public static final List<Type> LJIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Type[]{Type.MAIN_TRACK, Type.ORIGIN, Type.KTV_VOICE, Type.KTV_ORIGIN, Type.CUTSAME_USER, Type.CUTSAME_MUTE, Type.VOICE_PUBLISH, Type.ORIGIN_VOICE_CONVERSION, Type.EFFECT_MUSIC_UGC, Type.EFFECT_MUSIC_PGC});
    public static final List<Type> LJIJI = CollectionsKt__CollectionsKt.listOf((Object[]) new Type[]{Type.BGM, Type.REVERSE_AUDIO, Type.KTV_BGM, Type.KTV_AUDIO_TUNING, Type.DUB, Type.EDITOR_MUSIC, Type.GENERIC_TEMPLATE});
    public static final List<Type> LJIJJ = CollectionsKt__CollectionsJVMKt.listOf(Type.TEXT_SPEAK);
    public final Type LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public float LJIIIZ;
    public Float LJIIJ;
    public float LJIIJJI;
    public String LJIIL;
    public List<NLEPoint> LJIILIIL;
    public final List<C712840Rqx> LJIILJJIL;
    public Integer LJIILL;
    public Integer LJIILLIIL;
    public NLEResType LJIIZILJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type BGM;
        public static final Type CUTSAME_MUTE;
        public static final Type CUTSAME_USER;
        public static final Type DUB;
        public static final Type EDITOR_MUSIC;
        public static final Type EFFECT_MUSIC_PGC;
        public static final Type EFFECT_MUSIC_UGC;
        public static final Type GENERIC_TEMPLATE;
        public static final Type KTV_AUDIO_TUNING;
        public static final Type KTV_BGM;
        public static final Type KTV_ORIGIN;
        public static final Type KTV_VOICE;
        public static final Type MAIN_TRACK;
        public static final Type ORIGIN;
        public static final Type ORIGIN_VOICE_CONVERSION;
        public static final Type REVERSE_AUDIO;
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
            Type type14 = new Type("ORIGIN_VOICE_CONVERSION", 13);
            ORIGIN_VOICE_CONVERSION = type14;
            Type type15 = new Type("EFFECT_MUSIC_UGC", 14);
            EFFECT_MUSIC_UGC = type15;
            Type type16 = new Type("EFFECT_MUSIC_PGC", 15);
            EFFECT_MUSIC_PGC = type16;
            Type type17 = new Type("GENERIC_TEMPLATE", 16);
            GENERIC_TEMPLATE = type17;
            Type type18 = new Type("MAIN_TRACK", 17);
            MAIN_TRACK = type18;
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioParams(type=");
        sb.append(this.LIZ);
        sb.append(", filePath=");
        sb.append(this.LIZJ);
        sb.append(", uuid=");
        sb.append(this.LJ);
        sb.append(", timeClipStart=");
        sb.append(this.LJFF);
        sb.append(", timeClipEnd=");
        sb.append(this.LJI);
        sb.append(", startTime=");
        sb.append(this.LJII);
        sb.append(", endTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(", volume=");
        sb.append(this.LJIIIZ);
        sb.append(", speed=");
        sb.append(this.LJIIJJI);
        sb.append(", filterList=");
        sb.append(this.LJIILJJIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AudioParams(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LJIIIIZZ = -2L;
        this.LJIIIZ = 1.0f;
        this.LJIIJJI = 1.0f;
        this.LJIILJJIL = new ArrayList();
        this.LJIIZILJ = NLEResType.AUDIO;
    }
}
