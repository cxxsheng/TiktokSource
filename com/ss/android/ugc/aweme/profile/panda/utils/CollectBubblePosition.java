package com.ss.android.ugc.aweme.profile.panda.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CollectBubblePosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectBubblePosition[] $VALUES;
    public static final CollectBubblePosition ALL_FUNCTION_COLLECT;
    public static final CollectBubblePosition PROFILE_COLLECT;
    public static final CollectBubblePosition PROFILE_MORE;

    public static EnumEntries<CollectBubblePosition> getEntries() {
        return $ENTRIES;
    }

    public static CollectBubblePosition[] values() {
        return (CollectBubblePosition[]) $VALUES.clone();
    }

    static {
        CollectBubblePosition collectBubblePosition = new CollectBubblePosition("PROFILE_COLLECT", 0);
        PROFILE_COLLECT = collectBubblePosition;
        CollectBubblePosition collectBubblePosition2 = new CollectBubblePosition("PROFILE_MORE", 1);
        PROFILE_MORE = collectBubblePosition2;
        CollectBubblePosition collectBubblePosition3 = new CollectBubblePosition("ALL_FUNCTION_COLLECT", 2);
        ALL_FUNCTION_COLLECT = collectBubblePosition3;
        CollectBubblePosition[] collectBubblePositionArr = {collectBubblePosition, collectBubblePosition2, collectBubblePosition3};
        $VALUES = collectBubblePositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectBubblePositionArr);
    }

    public static CollectBubblePosition valueOf(String str) {
        return (CollectBubblePosition) Enum.valueOf(CollectBubblePosition.class, str);
    }

    public CollectBubblePosition(String str, int i) {
    }
}
