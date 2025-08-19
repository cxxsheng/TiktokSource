package com.ss.android.ugc.aweme.feed.bottombtn.framework.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomBtnLog {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StageTag {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StageTag[] $VALUES;
        public static final StageTag INIT;
        public static final StageTag STABLE;
        public static final StageTag STRATEGY;
        public static final StageTag UPDATE_BTN_STATE;
        public final int value;

        public static EnumEntries<StageTag> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static StageTag[] values() {
            return (StageTag[]) $VALUES.clone();
        }

        static {
            StageTag stageTag = new StageTag("INIT", 0, 1);
            INIT = stageTag;
            StageTag stageTag2 = new StageTag("STRATEGY", 1, 2);
            STRATEGY = stageTag2;
            StageTag stageTag3 = new StageTag("UPDATE_BTN_STATE", 2, 3);
            UPDATE_BTN_STATE = stageTag3;
            StageTag stageTag4 = new StageTag("STABLE", 3, 4);
            STABLE = stageTag4;
            StageTag[] stageTagArr = {stageTag, stageTag2, stageTag3, stageTag4};
            $VALUES = stageTagArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stageTagArr);
        }

        public static StageTag valueOf(String str) {
            return (StageTag) Enum.valueOf(StageTag.class, str);
        }

        public StageTag(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static void LIZ(StageTag stageTag, String message) {
        Intrinsics.checkNotNullParameter(stageTag, "stageTag");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(stageTag.getValue());
        sb.append(']');
        sb.append(message);
        FeedCommonLogger.LIZ.d("FeedBottomBtnLog", StringBuilderCache.release(sb));
    }
}
