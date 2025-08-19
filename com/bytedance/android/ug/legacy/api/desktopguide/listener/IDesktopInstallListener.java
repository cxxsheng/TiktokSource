package com.bytedance.android.ug.legacy.api.desktopguide.listener;

import android.os.Bundle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes19.dex */
public interface IDesktopInstallListener {
    void LIZ(Bundle bundle, String str);

    void LIZIZ(Bundle bundle);

    void onFailed();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    public static final class ShortcutClickType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShortcutClickType[] $VALUES;
        public static final ShortcutClickType CLICK_CANCEL_TYPE;
        public static final ShortcutClickType CLICK_ENTER_TYPE;
        public static final ShortcutClickType CLICK_SET_TYPE;
        public final String type;

        public static EnumEntries<ShortcutClickType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static ShortcutClickType[] values() {
            return (ShortcutClickType[]) $VALUES.clone();
        }

        static {
            ShortcutClickType shortcutClickType = new ShortcutClickType("CLICK_SET_TYPE", 0, "set");
            CLICK_SET_TYPE = shortcutClickType;
            ShortcutClickType shortcutClickType2 = new ShortcutClickType("CLICK_ENTER_TYPE", 1, "enter");
            CLICK_ENTER_TYPE = shortcutClickType2;
            ShortcutClickType shortcutClickType3 = new ShortcutClickType("CLICK_CANCEL_TYPE", 2, "cancel");
            CLICK_CANCEL_TYPE = shortcutClickType3;
            ShortcutClickType[] shortcutClickTypeArr = {shortcutClickType, shortcutClickType2, shortcutClickType3};
            $VALUES = shortcutClickTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shortcutClickTypeArr);
        }

        public static ShortcutClickType valueOf(String str) {
            return (ShortcutClickType) Enum.valueOf(ShortcutClickType.class, str);
        }

        public ShortcutClickType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WidgetAuthClickType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WidgetAuthClickType[] $VALUES;
        public static final WidgetAuthClickType CLICK_CANCEL_TYPE;
        public static final WidgetAuthClickType CLICK_CLOSE_TYPE;
        public static final WidgetAuthClickType CLICK_INSTALL_TYPE;
        public final String type;

        public static EnumEntries<WidgetAuthClickType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static WidgetAuthClickType[] values() {
            return (WidgetAuthClickType[]) $VALUES.clone();
        }

        static {
            WidgetAuthClickType widgetAuthClickType = new WidgetAuthClickType("CLICK_INSTALL_TYPE", 0, "confirm");
            CLICK_INSTALL_TYPE = widgetAuthClickType;
            WidgetAuthClickType widgetAuthClickType2 = new WidgetAuthClickType("CLICK_CLOSE_TYPE", 1, "close");
            CLICK_CLOSE_TYPE = widgetAuthClickType2;
            WidgetAuthClickType widgetAuthClickType3 = new WidgetAuthClickType("CLICK_CANCEL_TYPE", 2, "cancel");
            CLICK_CANCEL_TYPE = widgetAuthClickType3;
            WidgetAuthClickType[] widgetAuthClickTypeArr = {widgetAuthClickType, widgetAuthClickType2, widgetAuthClickType3};
            $VALUES = widgetAuthClickTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(widgetAuthClickTypeArr);
        }

        public static WidgetAuthClickType valueOf(String str) {
            return (WidgetAuthClickType) Enum.valueOf(WidgetAuthClickType.class, str);
        }

        public WidgetAuthClickType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WidgetGuideClickType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WidgetGuideClickType[] $VALUES;
        public static final WidgetGuideClickType CLICK_CANCEL_TYPE;
        public static final WidgetGuideClickType CLICK_CLOSE_TYPE;
        public static final WidgetGuideClickType CLICK_FINISH_TYPE;
        public static final WidgetGuideClickType CLICK_LESSON_TYPE;
        public static final WidgetGuideClickType CLICK_NEXT_TYPE;
        public static final WidgetGuideClickType CLICK_SAVE_TYPE;
        public final String type;

        public static EnumEntries<WidgetGuideClickType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static WidgetGuideClickType[] values() {
            return (WidgetGuideClickType[]) $VALUES.clone();
        }

        static {
            WidgetGuideClickType widgetGuideClickType = new WidgetGuideClickType("CLICK_NEXT_TYPE", 0, "next");
            CLICK_NEXT_TYPE = widgetGuideClickType;
            WidgetGuideClickType widgetGuideClickType2 = new WidgetGuideClickType("CLICK_CLOSE_TYPE", 1, "close");
            CLICK_CLOSE_TYPE = widgetGuideClickType2;
            WidgetGuideClickType widgetGuideClickType3 = new WidgetGuideClickType("CLICK_CANCEL_TYPE", 2, "cancel");
            CLICK_CANCEL_TYPE = widgetGuideClickType3;
            WidgetGuideClickType widgetGuideClickType4 = new WidgetGuideClickType("CLICK_FINISH_TYPE", 3, "finish");
            CLICK_FINISH_TYPE = widgetGuideClickType4;
            WidgetGuideClickType widgetGuideClickType5 = new WidgetGuideClickType("CLICK_SAVE_TYPE", 4, "save_photo");
            CLICK_SAVE_TYPE = widgetGuideClickType5;
            WidgetGuideClickType widgetGuideClickType6 = new WidgetGuideClickType("CLICK_LESSON_TYPE", 5, "lesson");
            CLICK_LESSON_TYPE = widgetGuideClickType6;
            WidgetGuideClickType[] widgetGuideClickTypeArr = {widgetGuideClickType, widgetGuideClickType2, widgetGuideClickType3, widgetGuideClickType4, widgetGuideClickType5, widgetGuideClickType6};
            $VALUES = widgetGuideClickTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(widgetGuideClickTypeArr);
        }

        public static WidgetGuideClickType valueOf(String str) {
            return (WidgetGuideClickType) Enum.valueOf(WidgetGuideClickType.class, str);
        }

        public WidgetGuideClickType(String str, int i, String str2) {
            this.type = str2;
        }
    }
}
