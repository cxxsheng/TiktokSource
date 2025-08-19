package com.ss.android.ugc.asve.editor.nlepro.operate.effect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RewindParams {
    public final Type LIZ;
    public final String LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AUDIO;
        public static final Type VIDEO;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("VIDEO", 0);
            VIDEO = type;
            Type type2 = new Type("AUDIO", 1);
            AUDIO = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public RewindParams(Type type, String filePath) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = type;
        this.LIZIZ = filePath;
    }
}
