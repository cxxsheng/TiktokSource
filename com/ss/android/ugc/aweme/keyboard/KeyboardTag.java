package com.ss.android.ugc.aweme.keyboard;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class KeyboardTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyboardTag[] $VALUES;
    public static final KeyboardTag COMMENT;

    @Deprecated(message = "禁用！非业务场景，仅用于框架内部的非空实现")
    public static final KeyboardTag DEFAULT;
    public static final KeyboardTag EVALUATE;
    public final String tag;

    public static EnumEntries<KeyboardTag> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static KeyboardTag[] values() {
        return (KeyboardTag[]) $VALUES.clone();
    }

    static {
        KeyboardTag keyboardTag = new KeyboardTag("COMMENT", 0, UGCMonitor.EVENT_COMMENT);
        COMMENT = keyboardTag;
        KeyboardTag keyboardTag2 = new KeyboardTag("EVALUATE", 1, "evaluate");
        EVALUATE = keyboardTag2;
        KeyboardTag keyboardTag3 = new KeyboardTag("DEFAULT", 2, "default");
        DEFAULT = keyboardTag3;
        KeyboardTag[] keyboardTagArr = {keyboardTag, keyboardTag2, keyboardTag3};
        $VALUES = keyboardTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyboardTagArr);
    }

    public static KeyboardTag valueOf(String str) {
        return (KeyboardTag) Enum.valueOf(KeyboardTag.class, str);
    }

    public KeyboardTag(String str, int i, String str2) {
        this.tag = str2;
    }
}
