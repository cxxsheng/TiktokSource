package com.ss.ugc.android.editor.components.album.data.model;

import X.AbstractC2184041ASx;
import X.C2183981ASr;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LocalMediaCategory extends AbstractC2184041ASx {
    public static final /* synthetic */ int LIZJ = 0;
    public final Type LIZ;
    public final String LIZIZ;

    static {
        new C2183981ASr();
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalMediaCategory) {
            return CheckNpe.checkEqual(((LocalMediaCategory) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalMediaCategory:%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ALL;
        public static final Type IMAGE;
        public static final Type VIDEO;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("ALL", 0);
            ALL = type;
            Type type2 = new Type("VIDEO", 1);
            VIDEO = type2;
            Type type3 = new Type("IMAGE", 2);
            IMAGE = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public LocalMediaCategory(Type type, String name) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = type;
        this.LIZIZ = name;
    }
}
