package com.ss.android.ugc.asve.editor.nlepro.operate.filter;

import X.C712290Rq4;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FilterParams {
    public final Type LIZ;
    public String LIZIZ;
    public EnableType LIZJ;
    public final HashMap<String, C712290Rq4> LIZLLL;
    public final HashMap<String, C712290Rq4> LJ;

    public FilterParams() {
        this(Type.Unknown);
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
        public static final Type BEAUTY;
        public static final Type COLOR;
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
            Type type4 = new Type("Unknown", 3);
            Unknown = type4;
            Type[] typeArr = {type, type2, type3, type4};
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
        sb.append(this.LIZLLL.keySet().size());
        sb.append(" \n ");
        String strRelease = StringBuilderCache.release(sb);
        for (String str : this.LIZLLL.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String str2 = str;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('[');
            sb2.append(str2);
            String strRelease2 = StringBuilderCache.release(sb2);
            C712290Rq4 c712290Rq4 = this.LIZLLL.get(str2);
            if (c712290Rq4 != null) {
                for (String str3 : c712290Rq4.LIZIZ.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str3, "next(...)");
                    String str4 = str3;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append('(');
                    sb3.append(str4);
                    sb3.append(" : ");
                    sb3.append(c712290Rq4.LIZIZ.get(str4));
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

    public FilterParams(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZJ = EnableType.ENABLE;
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
    }

    public final void LIZ(String nodePath) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        if (this.LJ.get(nodePath) == null) {
            this.LJ.put(nodePath, new C712290Rq4());
        }
        this.LIZLLL.remove(nodePath);
    }

    public final void LIZIZ(String nodePath, String extra) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (this.LIZLLL.get(nodePath) == null) {
            this.LIZLLL.put(nodePath, new C712290Rq4());
        }
        C712290Rq4 c712290Rq4 = this.LIZLLL.get(nodePath);
        Intrinsics.checkNotNull(c712290Rq4);
        c712290Rq4.LIZ = extra;
    }

    public final void LIZLLL(String nodePath, String resId) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(resId, "resId");
        if (this.LIZLLL.get(nodePath) == null) {
            this.LIZLLL.put(nodePath, new C712290Rq4());
        }
        C712290Rq4 c712290Rq4 = this.LIZLLL.get(nodePath);
        Intrinsics.checkNotNull(c712290Rq4);
        C712290Rq4 c712290Rq42 = c712290Rq4;
        c712290Rq42.getClass();
        c712290Rq42.LIZJ = resId;
    }

    public final void LIZJ(String nodePath, Float f, String tag) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.LIZLLL.get(nodePath) == null) {
            this.LIZLLL.put(nodePath, new C712290Rq4());
        }
        C712290Rq4 c712290Rq4 = this.LIZLLL.get(nodePath);
        Intrinsics.checkNotNull(c712290Rq4);
        C712290Rq4 c712290Rq42 = c712290Rq4;
        if (f == null) {
            c712290Rq42.LIZIZ.remove(tag);
        } else {
            c712290Rq42.LIZIZ.put(tag, f);
        }
    }
}
