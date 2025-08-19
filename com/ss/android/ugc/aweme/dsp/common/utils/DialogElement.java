package com.ss.android.ugc.aweme.dsp.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DialogElement {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogElement[] $VALUES;
    public static final DialogElement SocialInfo;
    public final String value = "social_info";

    public static EnumEntries<DialogElement> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DialogElement[] values() {
        return (DialogElement[]) $VALUES.clone();
    }

    static {
        DialogElement dialogElement = new DialogElement();
        SocialInfo = dialogElement;
        DialogElement[] dialogElementArr = {dialogElement};
        $VALUES = dialogElementArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogElementArr);
    }

    public static DialogElement valueOf(String str) {
        return (DialogElement) Enum.valueOf(DialogElement.class, str);
    }
}
