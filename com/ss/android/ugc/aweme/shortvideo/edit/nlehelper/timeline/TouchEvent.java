package com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public final class TouchEvent {
    public TouchBlock LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TouchBlock {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TouchBlock[] $VALUES;
        public static final TouchBlock Center;
        public static final TouchBlock Left;
        public static final TouchBlock Null;
        public static final TouchBlock Right;
        public static final TouchBlock Sort;

        public static EnumEntries<TouchBlock> getEntries() {
            return $ENTRIES;
        }

        public static TouchBlock[] values() {
            return (TouchBlock[]) $VALUES.clone();
        }

        static {
            TouchBlock touchBlock = new TouchBlock("Sort", 0);
            Sort = touchBlock;
            TouchBlock touchBlock2 = new TouchBlock("Left", 1);
            Left = touchBlock2;
            TouchBlock touchBlock3 = new TouchBlock("Right", 2);
            Right = touchBlock3;
            TouchBlock touchBlock4 = new TouchBlock("Center", 3);
            Center = touchBlock4;
            TouchBlock touchBlock5 = new TouchBlock("Null", 4);
            Null = touchBlock5;
            TouchBlock[] touchBlockArr = {touchBlock, touchBlock2, touchBlock3, touchBlock4, touchBlock5};
            $VALUES = touchBlockArr;
            $ENTRIES = EnumEntriesKt.enumEntries(touchBlockArr);
        }

        public static TouchBlock valueOf(String str) {
            return (TouchBlock) Enum.valueOf(TouchBlock.class, str);
        }

        public TouchBlock(String str, int i) {
        }
    }

    public TouchEvent(TouchBlock touchBlock) {
        this.LIZ = touchBlock;
    }
}
