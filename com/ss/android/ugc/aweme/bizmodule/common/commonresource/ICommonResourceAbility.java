package com.ss.android.ugc.aweme.bizmodule.common.commonresource;

import X.C781300Ue5;
import X.C982360bYt;
import X.C994690bsm;
import X.C994830bt0;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public interface ICommonResourceAbility {
    void LIZ(C994830bt0 c994830bt0);

    C781300Ue5 LIZIZ(DialogVoidType dialogVoidType, String str, String str2);

    void LIZJ(C994830bt0 c994830bt0);

    void LIZLLL(C994690bsm c994690bsm);

    void LJ(List<Integer> list);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DialogVoidType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DialogVoidType[] $VALUES;
        public static final DialogVoidType COLD_START;
        public static final C982360bYt Companion;
        public static final DialogVoidType NONE;
        public static final DialogVoidType NORMAL;
        public final int code;

        public static EnumEntries<DialogVoidType> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static DialogVoidType[] values() {
            return (DialogVoidType[]) $VALUES.clone();
        }

        static {
            DialogVoidType dialogVoidType = new DialogVoidType("NORMAL", 0, 1);
            NORMAL = dialogVoidType;
            DialogVoidType dialogVoidType2 = new DialogVoidType("COLD_START", 1, 2);
            COLD_START = dialogVoidType2;
            DialogVoidType dialogVoidType3 = new DialogVoidType("NONE", 2, 3);
            NONE = dialogVoidType3;
            DialogVoidType[] dialogVoidTypeArr = {dialogVoidType, dialogVoidType2, dialogVoidType3};
            $VALUES = dialogVoidTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dialogVoidTypeArr);
            Companion = new C982360bYt();
        }

        public static DialogVoidType valueOf(String str) {
            return (DialogVoidType) Enum.valueOf(DialogVoidType.class, str);
        }

        public DialogVoidType(String str, int i, int i2) {
            this.code = i2;
        }
    }
}
