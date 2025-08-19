package com.bytedance.ies.ugc.nunki.impl.decision;

import X.InterfaceC20171613pX;
import android.text.TextUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class NunkiOperatorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NunkiOperatorType[] $VALUES;
    public static final NunkiOperatorType EQ;
    public static final NunkiOperatorType GE;
    public static final NunkiOperatorType GT;
    public static final NunkiOperatorType LE;
    public static final NunkiOperatorType LT;
    public static final NunkiOperatorType NE;
    public final InterfaceC20171613pX operator;
    public final String type;

    public static EnumEntries<NunkiOperatorType> getEntries() {
        return $ENTRIES;
    }

    public final InterfaceC20171613pX getOperator() {
        return this.operator;
    }

    public final String getType() {
        return this.type;
    }

    public static NunkiOperatorType[] values() {
        return (NunkiOperatorType[]) $VALUES.clone();
    }

    static {
        NunkiOperatorType nunkiOperatorType = new NunkiOperatorType("LT", 0, "<", new InterfaceC20171613pX() { // from class: X.0lCA
            @Override // X.InterfaceC20171613pX
            public final boolean LIZ(String a, String b) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                return false;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZIZ(int i, int i2) {
                return i < i2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZJ(float f, float f2) {
                return f < f2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZLLL(boolean z, boolean z2) {
                return false;
            }
        });
        LT = nunkiOperatorType;
        NunkiOperatorType nunkiOperatorType2 = new NunkiOperatorType("LE", 1, "<=", new InterfaceC20171613pX() { // from class: X.0lC9
            @Override // X.InterfaceC20171613pX
            public final boolean LIZ(String a, String b) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                return false;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZIZ(int i, int i2) {
                return i <= i2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZJ(float f, float f2) {
                return f <= f2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZLLL(boolean z, boolean z2) {
                return false;
            }
        });
        LE = nunkiOperatorType2;
        NunkiOperatorType nunkiOperatorType3 = new NunkiOperatorType("EQ", 2, "=", new InterfaceC20171613pX() { // from class: X.0lC5
            @Override // X.InterfaceC20171613pX
            public final boolean LIZIZ(int i, int i2) {
                return i == i2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZJ(float f, float f2) {
                return f == f2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZLLL(boolean z, boolean z2) {
                return z == z2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZ(String a, String b) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                return TextUtils.equals(a, b);
            }
        });
        EQ = nunkiOperatorType3;
        NunkiOperatorType nunkiOperatorType4 = new NunkiOperatorType("NE", 3, "!=", new InterfaceC20171613pX() { // from class: X.0lC6
            @Override // X.InterfaceC20171613pX
            public final boolean LIZIZ(int i, int i2) {
                return i != i2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZJ(float f, float f2) {
                return !(f == f2);
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZLLL(boolean z, boolean z2) {
                return z != z2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZ(String a, String b) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                return !TextUtils.equals(a, b);
            }
        });
        NE = nunkiOperatorType4;
        NunkiOperatorType nunkiOperatorType5 = new NunkiOperatorType("GT", 4, ">", new InterfaceC20171613pX() { // from class: X.0lC8
            @Override // X.InterfaceC20171613pX
            public final boolean LIZ(String a, String b) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                return false;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZIZ(int i, int i2) {
                return i > i2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZJ(float f, float f2) {
                return f > f2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZLLL(boolean z, boolean z2) {
                return false;
            }
        });
        GT = nunkiOperatorType5;
        NunkiOperatorType nunkiOperatorType6 = new NunkiOperatorType("GE", 5, ">=", new InterfaceC20171613pX() { // from class: X.0lC7
            @Override // X.InterfaceC20171613pX
            public final boolean LIZ(String a, String b) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                return false;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZIZ(int i, int i2) {
                return i >= i2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZJ(float f, float f2) {
                return f >= f2;
            }

            @Override // X.InterfaceC20171613pX
            public final boolean LIZLLL(boolean z, boolean z2) {
                return false;
            }
        });
        GE = nunkiOperatorType6;
        NunkiOperatorType[] nunkiOperatorTypeArr = {nunkiOperatorType, nunkiOperatorType2, nunkiOperatorType3, nunkiOperatorType4, nunkiOperatorType5, nunkiOperatorType6};
        $VALUES = nunkiOperatorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nunkiOperatorTypeArr);
    }

    public static NunkiOperatorType valueOf(String str) {
        return (NunkiOperatorType) Enum.valueOf(NunkiOperatorType.class, str);
    }

    public NunkiOperatorType(String str, int i, String str2, InterfaceC20171613pX interfaceC20171613pX) {
        this.type = str2;
        this.operator = interfaceC20171613pX;
    }
}
