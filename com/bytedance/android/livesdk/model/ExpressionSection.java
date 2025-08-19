package com.bytedance.android.livesdk.model;

import X.InterfaceC1584150rDW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class ExpressionSection {
    public boolean LIZ;
    public InterfaceC1584150rDW LIZIZ;

    public boolean LIZ() {
        return false;
    }

    public abstract int LIZIZ();

    public CharSequence LIZJ() {
        return null;
    }

    public void LIZLLL() {
    }

    public void LJ(EnterType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EnterType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EnterType[] $VALUES;
        public static final EnterType CLICK;
        public static final EnterType DRAW;

        public static EnumEntries<EnterType> getEntries() {
            return $ENTRIES;
        }

        public static EnterType[] values() {
            return (EnterType[]) $VALUES.clone();
        }

        static {
            EnterType enterType = new EnterType("CLICK", 0);
            CLICK = enterType;
            EnterType enterType2 = new EnterType("DRAW", 1);
            DRAW = enterType2;
            EnterType[] enterTypeArr = {enterType, enterType2};
            $VALUES = enterTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enterTypeArr);
        }

        public static EnterType valueOf(String str) {
            return (EnterType) Enum.valueOf(EnterType.class, str);
        }

        public EnterType(String str, int i) {
        }
    }

    public final void LJFF(boolean z) {
        this.LIZ = z;
        if (z) {
            InterfaceC1584150rDW interfaceC1584150rDW = this.LIZIZ;
            if (interfaceC1584150rDW != null) {
                interfaceC1584150rDW.show();
                return;
            }
            return;
        }
        InterfaceC1584150rDW interfaceC1584150rDW2 = this.LIZIZ;
        if (interfaceC1584150rDW2 == null) {
            return;
        }
        interfaceC1584150rDW2.hide();
    }
}
