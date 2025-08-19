package com.example.ug.explore.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DialogKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogKey[] $VALUES;
    public static final DialogKey DIALOG_CLIPBOARD_READ_PERMISSION;
    public static final DialogKey DIALOG_COVID_WIDGET_GUIDE;
    public static final DialogKey DIALOG_PUSH_NOTICE_FRIEND;
    public static final DialogKey DIALOG_PUSH_NOTICE_MESSAGE;
    public static final DialogKey DIALOG_TASK_PAGE_WIDGET_GUIDE;
    public static final DialogKey TEST_DIALOG;
    public final String value;

    public static EnumEntries<DialogKey> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DialogKey[] values() {
        return (DialogKey[]) $VALUES.clone();
    }

    static {
        DialogKey dialogKey = new DialogKey("DIALOG_COVID_WIDGET_GUIDE", 0, "dialog_covid_widget_guide");
        DIALOG_COVID_WIDGET_GUIDE = dialogKey;
        DialogKey dialogKey2 = new DialogKey("DIALOG_TASK_PAGE_WIDGET_GUIDE", 1, "dialog_task_page_widget_guide");
        DIALOG_TASK_PAGE_WIDGET_GUIDE = dialogKey2;
        DialogKey dialogKey3 = new DialogKey("DIALOG_CLIPBOARD_READ_PERMISSION", 2, "dialog_clipboard_auto_read_permission");
        DIALOG_CLIPBOARD_READ_PERMISSION = dialogKey3;
        DialogKey dialogKey4 = new DialogKey("DIALOG_PUSH_NOTICE_FRIEND", 3, "push_notice_friend");
        DIALOG_PUSH_NOTICE_FRIEND = dialogKey4;
        DialogKey dialogKey5 = new DialogKey("DIALOG_PUSH_NOTICE_MESSAGE", 4, "push_notice_message");
        DIALOG_PUSH_NOTICE_MESSAGE = dialogKey5;
        DialogKey dialogKey6 = new DialogKey("TEST_DIALOG", 5, "test_dialog");
        TEST_DIALOG = dialogKey6;
        DialogKey[] dialogKeyArr = {dialogKey, dialogKey2, dialogKey3, dialogKey4, dialogKey5, dialogKey6};
        $VALUES = dialogKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogKeyArr);
    }

    public static DialogKey valueOf(String str) {
        return (DialogKey) Enum.valueOf(DialogKey.class, str);
    }

    public DialogKey(String str, int i, String str2) {
        this.value = str2;
    }
}
