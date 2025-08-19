package com.bytedance.common.ultra.danmaku.theme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes14.dex */
public interface IDanmakuTheme {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode Normal = new Mode("Normal", 0);
        public static final Mode Dark = new Mode("Dark", 1);
        public static final Mode Light = new Mode("Light", 2);

        public static final /* synthetic */ Mode[] $values() {
            return new Mode[]{Normal, Dark, Light};
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode[] modeArr$values = $values();
            $VALUES = modeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr$values);
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public Mode(String str, int i) {
        }
    }
}
