package com.bytedance.ttcjpaysdk.code.common.securitylock.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class CJSecurityLockScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CJSecurityLockScene[] $VALUES;
    public static final CJSecurityLockScene DEFAULT;
    public static final CJSecurityLockScene ENTER;
    public static final CJSecurityLockScene FOREGROUND;
    public static final CJSecurityLockScene PAGE_RE_START;
    public final String value;

    public static EnumEntries<CJSecurityLockScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CJSecurityLockScene[] values() {
        return (CJSecurityLockScene[]) $VALUES.clone();
    }

    static {
        CJSecurityLockScene cJSecurityLockScene = new CJSecurityLockScene("DEFAULT", 0, "default");
        DEFAULT = cJSecurityLockScene;
        CJSecurityLockScene cJSecurityLockScene2 = new CJSecurityLockScene("ENTER", 1, "enter");
        ENTER = cJSecurityLockScene2;
        CJSecurityLockScene cJSecurityLockScene3 = new CJSecurityLockScene("FOREGROUND", 2, "foreground");
        FOREGROUND = cJSecurityLockScene3;
        CJSecurityLockScene cJSecurityLockScene4 = new CJSecurityLockScene("PAGE_RE_START", 3, "page_appear");
        PAGE_RE_START = cJSecurityLockScene4;
        CJSecurityLockScene[] cJSecurityLockSceneArr = {cJSecurityLockScene, cJSecurityLockScene2, cJSecurityLockScene3, cJSecurityLockScene4};
        $VALUES = cJSecurityLockSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cJSecurityLockSceneArr);
    }

    public static CJSecurityLockScene valueOf(String str) {
        return (CJSecurityLockScene) Enum.valueOf(CJSecurityLockScene.class, str);
    }

    public CJSecurityLockScene(String str, int i, String str2) {
        this.value = str2;
    }
}
