package com.ss.android.ugc.aweme.feed.util;

import com.ss.android.ugc.aweme.RefreshTrigger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface IFollowLoadStateHook {
    void LIZ(boolean z, RefreshTrigger refreshTrigger);

    void LIZIZ(boolean z, RefreshTrigger refreshTrigger);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AFTER_FRESH;
        public static final Type BEFORE_REFRESH;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("BEFORE_REFRESH", 0);
            BEFORE_REFRESH = type;
            Type type2 = new Type("AFTER_FRESH", 1);
            AFTER_FRESH = type2;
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
}
