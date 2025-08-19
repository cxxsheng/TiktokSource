package com.ss.android.ugc.aweme.miniluna.vip;

import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes35.dex */
public interface ILunaVipPopupTrigger {
    void ho(Type type, String str, String str2, Map<String, String> map);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type POP_UP;
        public static final Type SNACK_BAR;
        public final String type;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("POP_UP", 0, "pop_up");
            POP_UP = type;
            Type type2 = new Type("SNACK_BAR", 1, "snack_bar");
            SNACK_BAR = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2) {
            this.type = str2;
        }
    }
}
