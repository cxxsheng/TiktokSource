package com.bytedance.im.core.customer_box;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class CSBSpKeys {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CSBSpKeys[] $VALUES;
    public static final CSBSpKeys CSB_BOX_CACHE;
    public static final CSBSpKeys CSB_INIT;
    public static final CSBSpKeys CSB_INIT_VERSION;
    public static final CSBSpKeys CSB_VERSION;
    public static final CSBSpKeys CSB_VERSION_RANGE;
    public final String key;

    public static EnumEntries<CSBSpKeys> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static CSBSpKeys[] values() {
        return (CSBSpKeys[]) $VALUES.clone();
    }

    static {
        CSBSpKeys cSBSpKeys = new CSBSpKeys("CSB_INIT", 0, "init");
        CSB_INIT = cSBSpKeys;
        CSBSpKeys cSBSpKeys2 = new CSBSpKeys("CSB_INIT_VERSION", 1, "init_version");
        CSB_INIT_VERSION = cSBSpKeys2;
        CSBSpKeys cSBSpKeys3 = new CSBSpKeys("CSB_VERSION", 2, "recent_version");
        CSB_VERSION = cSBSpKeys3;
        CSBSpKeys cSBSpKeys4 = new CSBSpKeys("CSB_BOX_CACHE", 3, "box_cache");
        CSB_BOX_CACHE = cSBSpKeys4;
        CSBSpKeys cSBSpKeys5 = new CSBSpKeys("CSB_VERSION_RANGE", 4, "version_range");
        CSB_VERSION_RANGE = cSBSpKeys5;
        CSBSpKeys[] cSBSpKeysArr = {cSBSpKeys, cSBSpKeys2, cSBSpKeys3, cSBSpKeys4, cSBSpKeys5};
        $VALUES = cSBSpKeysArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cSBSpKeysArr);
    }

    public static CSBSpKeys valueOf(String str) {
        return (CSBSpKeys) Enum.valueOf(CSBSpKeys.class, str);
    }

    public CSBSpKeys(String str, int i, String str2) {
        this.key = str2;
    }
}
