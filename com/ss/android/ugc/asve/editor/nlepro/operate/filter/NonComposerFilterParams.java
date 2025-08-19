package com.ss.android.ugc.asve.editor.nlepro.operate.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NonComposerFilterParams {
    public final Type LIZ;
    public String LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public float LJFF;
    public float LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type COLOR_NO_COMPOSER;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type();
            COLOR_NO_COMPOSER = type;
            Type[] typeArr = {type};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int iFloatToIntBits = (((iHashCode2 + iHashCode) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        if (this.LIZLLL) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = (iFloatToIntBits + i) * 31;
        String str2 = this.LJ;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        }
        return ((((i2 + iHashCode3) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI);
    }

    public NonComposerFilterParams(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZJ = 1.0f;
        this.LJFF = 1.0f;
        this.LJI = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NonComposerFilterParams)) {
            return false;
        }
        NonComposerFilterParams nonComposerFilterParams = (NonComposerFilterParams) obj;
        if (this.LIZ == nonComposerFilterParams.LIZ && Intrinsics.areEqual(this.LIZIZ, nonComposerFilterParams.LIZIZ) && this.LIZJ == nonComposerFilterParams.LIZJ && this.LIZLLL == nonComposerFilterParams.LIZLLL && Intrinsics.areEqual(this.LJ, nonComposerFilterParams.LJ) && this.LJFF == nonComposerFilterParams.LJFF && this.LJI == nonComposerFilterParams.LJI) {
            return true;
        }
        return false;
    }
}
