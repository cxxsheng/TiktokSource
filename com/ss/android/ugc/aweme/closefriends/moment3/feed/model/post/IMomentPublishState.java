package com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes24.dex */
public interface IMomentPublishState {
    String LIZIZ();

    SCOPE LJIIL();

    long LJIJJLI();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes47.dex */
    public static final class SCOPE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SCOPE[] $VALUES;
        public static final SCOPE MOMENT_CLOSE_FRIEND;
        public static final SCOPE MOMENT_FRIEND_SEE;
        public static final SCOPE MOMENT_MATE_SEE;
        public static final SCOPE MOMENT_PART_SEE;
        public static final SCOPE MOMENT_PRIVATE;
        public static final SCOPE MOMENT_PUBLIC;
        public static final SCOPE UNKNOWN;

        public static EnumEntries<SCOPE> getEntries() {
            return $ENTRIES;
        }

        public static SCOPE[] values() {
            return (SCOPE[]) $VALUES.clone();
        }

        static {
            SCOPE scope = new SCOPE("MOMENT_FRIEND_SEE", 0);
            MOMENT_FRIEND_SEE = scope;
            SCOPE scope2 = new SCOPE("MOMENT_PART_SEE", 1);
            MOMENT_PART_SEE = scope2;
            SCOPE scope3 = new SCOPE("MOMENT_CLOSE_FRIEND", 2);
            MOMENT_CLOSE_FRIEND = scope3;
            SCOPE scope4 = new SCOPE("MOMENT_PUBLIC", 3);
            MOMENT_PUBLIC = scope4;
            SCOPE scope5 = new SCOPE("MOMENT_MATE_SEE", 4);
            MOMENT_MATE_SEE = scope5;
            SCOPE scope6 = new SCOPE("MOMENT_PRIVATE", 5);
            MOMENT_PRIVATE = scope6;
            SCOPE scope7 = new SCOPE("UNKNOWN", 6);
            UNKNOWN = scope7;
            SCOPE[] scopeArr = {scope, scope2, scope3, scope4, scope5, scope6, scope7};
            $VALUES = scopeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scopeArr);
        }

        public static SCOPE valueOf(String str) {
            return (SCOPE) Enum.valueOf(SCOPE.class, str);
        }

        public SCOPE(String str, int i) {
        }
    }
}
