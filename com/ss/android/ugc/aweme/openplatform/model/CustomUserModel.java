package com.ss.android.ugc.aweme.openplatform.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes38.dex */
public final class CustomUserModel {
    public String LIZ = new String();
    public IsOwnState LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes32.dex */
    public static final class IsOwnState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IsOwnState[] $VALUES;
        public final int value;
        public static final IsOwnState YES = new IsOwnState("YES", 0, 1);
        public static final IsOwnState NO = new IsOwnState("NO", 1, 2);

        public static final /* synthetic */ IsOwnState[] $values() {
            return new IsOwnState[]{YES, NO};
        }

        public static EnumEntries<IsOwnState> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static IsOwnState[] values() {
            return (IsOwnState[]) $VALUES.clone();
        }

        static {
            IsOwnState[] isOwnStateArr$values = $values();
            $VALUES = isOwnStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(isOwnStateArr$values);
        }

        public static IsOwnState valueOf(String str) {
            return (IsOwnState) Enum.valueOf(IsOwnState.class, str);
        }

        public IsOwnState(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public CustomUserModel() {
        new String();
        new String();
    }
}
