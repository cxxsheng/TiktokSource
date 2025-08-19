package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import X.C712320Rq7;
import X.C712880Rr1;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FilterParams {
    public final Type LIZ;
    public C712880Rr1 LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public EnableType LJ;
    public final HashMap<String, C712320Rq7> LJFF;
    public final HashMap<String, C712320Rq7> LJI;

    public FilterParams() {
        this(Type.Unknown);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AdjustmentTrackType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AdjustmentTrackType[] $VALUES;
        public static final AdjustmentTrackType ISOLATE_TRACK;
        public static final AdjustmentTrackType MAIN_TRACK;

        public static EnumEntries<AdjustmentTrackType> getEntries() {
            return $ENTRIES;
        }

        public static AdjustmentTrackType[] values() {
            return (AdjustmentTrackType[]) $VALUES.clone();
        }

        static {
            AdjustmentTrackType adjustmentTrackType = new AdjustmentTrackType("MAIN_TRACK", 0);
            MAIN_TRACK = adjustmentTrackType;
            AdjustmentTrackType adjustmentTrackType2 = new AdjustmentTrackType("ISOLATE_TRACK", 1);
            ISOLATE_TRACK = adjustmentTrackType2;
            AdjustmentTrackType[] adjustmentTrackTypeArr = {adjustmentTrackType, adjustmentTrackType2};
            $VALUES = adjustmentTrackTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(adjustmentTrackTypeArr);
        }

        public static AdjustmentTrackType valueOf(String str) {
            return (AdjustmentTrackType) Enum.valueOf(AdjustmentTrackType.class, str);
        }

        public AdjustmentTrackType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EnableType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EnableType[] $VALUES;
        public static final EnableType DISABLE_BEAUTY;
        public static final EnableType EMPTY;
        public static final EnableType ENABLE;

        public static EnumEntries<EnableType> getEntries() {
            return $ENTRIES;
        }

        public static EnableType[] values() {
            return (EnableType[]) $VALUES.clone();
        }

        static {
            EnableType enableType = new EnableType("ENABLE", 0);
            ENABLE = enableType;
            EnableType enableType2 = new EnableType("DISABLE_BEAUTY", 1);
            DISABLE_BEAUTY = enableType2;
            EnableType enableType3 = new EnableType("EMPTY", 2);
            EMPTY = enableType3;
            EnableType[] enableTypeArr = {enableType, enableType2, enableType3};
            $VALUES = enableTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enableTypeArr);
        }

        public static EnableType valueOf(String str) {
            return (EnableType) Enum.valueOf(EnableType.class, str);
        }

        public EnableType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ADJUSTMENT;
        public static final Type AI_ENHANCE;
        public static final Type BEAUTY;
        public static final Type COLOR;
        public static final Type COLOR_ADJUST;
        public static final Type MULTI_SEGMENT;
        public static final Type Unknown;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("COLOR", 0);
            COLOR = type;
            Type type2 = new Type("BEAUTY", 1);
            BEAUTY = type2;
            Type type3 = new Type("MULTI_SEGMENT", 2);
            MULTI_SEGMENT = type3;
            Type type4 = new Type("COLOR_ADJUST", 3);
            COLOR_ADJUST = type4;
            Type type5 = new Type("AI_ENHANCE", 4);
            AI_ENHANCE = type5;
            Type type6 = new Type("ADJUSTMENT", 5);
            ADJUSTMENT = type6;
            Type type7 = new Type("Unknown", 6);
            Unknown = type7;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("node size ");
        sb.append(this.LJFF.keySet().size());
        sb.append(" \n ");
        String strRelease = StringBuilderCache.release(sb);
        for (String str : this.LJFF.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String str2 = str;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('[');
            sb2.append(str2);
            String strRelease2 = StringBuilderCache.release(sb2);
            C712320Rq7 c712320Rq7 = this.LJFF.get(str2);
            if (c712320Rq7 != null) {
                for (String str3 : c712320Rq7.LIZIZ.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str3, "next(...)");
                    String str4 = str3;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append('(');
                    sb3.append(str4);
                    sb3.append(" : ");
                    sb3.append(c712320Rq7.LIZIZ.get(str4));
                    sb3.append(')');
                    strRelease2 = StringBuilderCache.release(sb3);
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append("] \n");
            strRelease = StringBuilderCache.release(sb4);
        }
        return strRelease;
    }

    public final void LIZ(EnableType enableType) {
        Intrinsics.checkNotNullParameter(enableType, "<set-?>");
        this.LJ = enableType;
    }

    public FilterParams(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LJ = EnableType.ENABLE;
        this.LJFF = new HashMap<>();
        this.LJI = new HashMap<>();
    }

    public final void LIZIZ(String nodePath, String extra) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (this.LJFF.get(nodePath) == null) {
            this.LJFF.put(nodePath, new C712320Rq7());
        }
        C712320Rq7 c712320Rq7 = this.LJFF.get(nodePath);
        Intrinsics.checkNotNull(c712320Rq7);
        c712320Rq7.LIZ = extra;
    }

    public final void LIZLLL(String nodePath, String resId) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(resId, "resId");
        if (this.LJFF.get(nodePath) == null) {
            this.LJFF.put(nodePath, new C712320Rq7());
        }
        C712320Rq7 c712320Rq7 = this.LJFF.get(nodePath);
        Intrinsics.checkNotNull(c712320Rq7);
        C712320Rq7 c712320Rq72 = c712320Rq7;
        c712320Rq72.getClass();
        c712320Rq72.LIZJ = resId;
    }

    public final void LIZJ(String nodePath, Float f, String tag) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.LJFF.get(nodePath) == null) {
            this.LJFF.put(nodePath, new C712320Rq7());
        }
        C712320Rq7 c712320Rq7 = this.LJFF.get(nodePath);
        Intrinsics.checkNotNull(c712320Rq7);
        C712320Rq7 c712320Rq72 = c712320Rq7;
        if (f == null) {
            c712320Rq72.LIZIZ.remove(tag);
        } else {
            c712320Rq72.LIZIZ.put(tag, f);
        }
    }
}
