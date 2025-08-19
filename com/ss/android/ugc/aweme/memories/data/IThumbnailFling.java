package com.ss.android.ugc.aweme.memories.data;

import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes24.dex */
public interface IThumbnailFling {
    void LJLJJL(Pair<Integer, Integer> pair, int i, FlingStatus flingStatus);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FlingStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FlingStatus[] $VALUES;
        public static final FlingStatus END;
        public static final FlingStatus FLINGING;

        public static EnumEntries<FlingStatus> getEntries() {
            return $ENTRIES;
        }

        public static FlingStatus[] values() {
            return (FlingStatus[]) $VALUES.clone();
        }

        static {
            FlingStatus flingStatus = new FlingStatus("FLINGING", 0);
            FLINGING = flingStatus;
            FlingStatus flingStatus2 = new FlingStatus("END", 1);
            END = flingStatus2;
            FlingStatus[] flingStatusArr = {flingStatus, flingStatus2};
            $VALUES = flingStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(flingStatusArr);
        }

        public static FlingStatus valueOf(String str) {
            return (FlingStatus) Enum.valueOf(FlingStatus.class, str);
        }

        public FlingStatus(String str, int i) {
        }
    }
}
