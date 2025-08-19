package com.ss.android.ugc.asve.editor.nlepro.operate.sticker;

import X.C713770RsS;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class BaseStickerParams {
    public final Type LIZ;
    public String LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public C713770RsS LJIIJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AUTO_SUBTITLE;
        public static final Type IMAGE;
        public static final Type INFO;
        public static final Type LYRIC;
        public static final Type TEXT;
        public static final Type TEXT_TEMPLATE;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("LYRIC", 0);
            LYRIC = type;
            Type type2 = new Type("IMAGE", 1);
            IMAGE = type2;
            Type type3 = new Type("TEXT", 2);
            TEXT = type3;
            Type type4 = new Type("INFO", 3);
            INFO = type4;
            Type type5 = new Type("AUTO_SUBTITLE", 4);
            AUTO_SUBTITLE = type5;
            Type type6 = new Type("TEXT_TEMPLATE", 5);
            TEXT_TEMPLATE = type6;
            Type[] typeArr = {type, type2, type3, type4, type5, type6};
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
        sb.append("BaseStickerParams(layer=");
        sb.append(this.LIZJ);
        sb.append(", startTime=");
        sb.append(this.LIZLLL);
        sb.append(", endTime=");
        sb.append(this.LJ);
        sb.append(", x=");
        sb.append(this.LJFF);
        sb.append(", y=");
        sb.append(this.LJI);
        sb.append(", rotation=");
        sb.append(this.LJII);
        sb.append(", alpha=");
        sb.append(this.LJIIIIZZ);
        sb.append(", scale=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public BaseStickerParams(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LJ = -2L;
        this.LJFF = 0.5f;
        this.LJI = 0.5f;
        this.LJIIIIZZ = 1.0f;
        this.LJIIIZ = 1.0f;
    }
}
