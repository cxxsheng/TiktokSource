package com.ss.android.ugc.aweme.im.incentive_chat.api.p026private;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface IIncentiveChatPrizeDrawManager {
    boolean LIZ(String str);

    DrawStatus LIZIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DrawStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DrawStatus[] $VALUES;
        public static final DrawStatus DRAW_ALLOW;
        public static final DrawStatus DRAW_DISABLE;
        public static final DrawStatus DRAW_FINISHED;
        public final int value;

        public static EnumEntries<DrawStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static DrawStatus[] values() {
            return (DrawStatus[]) $VALUES.clone();
        }

        static {
            DrawStatus drawStatus = new DrawStatus("DRAW_DISABLE", 0, 0);
            DRAW_DISABLE = drawStatus;
            DrawStatus drawStatus2 = new DrawStatus("DRAW_FINISHED", 1, 1);
            DRAW_FINISHED = drawStatus2;
            DrawStatus drawStatus3 = new DrawStatus("DRAW_ALLOW", 2, 2);
            DRAW_ALLOW = drawStatus3;
            DrawStatus[] drawStatusArr = {drawStatus, drawStatus2, drawStatus3};
            $VALUES = drawStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(drawStatusArr);
        }

        public static DrawStatus valueOf(String str) {
            return (DrawStatus) Enum.valueOf(DrawStatus.class, str);
        }

        public DrawStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
