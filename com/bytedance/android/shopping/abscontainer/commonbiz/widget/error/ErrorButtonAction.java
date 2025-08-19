package com.bytedance.android.shopping.abscontainer.commonbiz.widget.error;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ErrorButtonAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorButtonAction[] $VALUES;
    public static final ErrorButtonAction REFRESH;
    public static final ErrorButtonAction RETURN;
    public final String value;

    public static EnumEntries<ErrorButtonAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ErrorButtonAction[] values() {
        return (ErrorButtonAction[]) $VALUES.clone();
    }

    static {
        ErrorButtonAction errorButtonAction = new ErrorButtonAction("REFRESH", 0, "refresh");
        REFRESH = errorButtonAction;
        ErrorButtonAction errorButtonAction2 = new ErrorButtonAction("RETURN", 1, "return");
        RETURN = errorButtonAction2;
        ErrorButtonAction[] errorButtonActionArr = {errorButtonAction, errorButtonAction2};
        $VALUES = errorButtonActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorButtonActionArr);
    }

    public static ErrorButtonAction valueOf(String str) {
        return (ErrorButtonAction) Enum.valueOf(ErrorButtonAction.class, str);
    }

    public ErrorButtonAction(String str, int i, String str2) {
        this.value = str2;
    }
}
