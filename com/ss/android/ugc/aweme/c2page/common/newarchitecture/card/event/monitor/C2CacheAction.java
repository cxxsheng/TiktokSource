package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class C2CacheAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2CacheAction[] $VALUES;
    public static final C2CacheAction LOAD_C1_CACHE_FAIL;
    public static final C2CacheAction LOAD_C1_CACHE_SUCCESS;
    public static final C2CacheAction LOAD_DISK_CACHE_FAIL;
    public static final C2CacheAction LOAD_DISK_CACHE_SUCCESS;
    public static final C2CacheAction STORE_CACHE_FAIL;
    public static final C2CacheAction STORE_CACHE_SUCCESS;
    public final String action;

    public static EnumEntries<C2CacheAction> getEntries() {
        return $ENTRIES;
    }

    public final String getAction() {
        return this.action;
    }

    public static C2CacheAction[] values() {
        return (C2CacheAction[]) $VALUES.clone();
    }

    static {
        C2CacheAction c2CacheAction = new C2CacheAction("LOAD_DISK_CACHE_SUCCESS", 0, "load_disk_cache_success");
        LOAD_DISK_CACHE_SUCCESS = c2CacheAction;
        C2CacheAction c2CacheAction2 = new C2CacheAction("LOAD_DISK_CACHE_FAIL", 1, "load_disk_cache_fail");
        LOAD_DISK_CACHE_FAIL = c2CacheAction2;
        C2CacheAction c2CacheAction3 = new C2CacheAction("LOAD_C1_CACHE_SUCCESS", 2, "load_c1_cache_success");
        LOAD_C1_CACHE_SUCCESS = c2CacheAction3;
        C2CacheAction c2CacheAction4 = new C2CacheAction("LOAD_C1_CACHE_FAIL", 3, "load_c1_cache_fail");
        LOAD_C1_CACHE_FAIL = c2CacheAction4;
        C2CacheAction c2CacheAction5 = new C2CacheAction("STORE_CACHE_SUCCESS", 4, "store_cache_success");
        STORE_CACHE_SUCCESS = c2CacheAction5;
        C2CacheAction c2CacheAction6 = new C2CacheAction("STORE_CACHE_FAIL", 5, "store_cache_fail");
        STORE_CACHE_FAIL = c2CacheAction6;
        C2CacheAction[] c2CacheActionArr = {c2CacheAction, c2CacheAction2, c2CacheAction3, c2CacheAction4, c2CacheAction5, c2CacheAction6};
        $VALUES = c2CacheActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2CacheActionArr);
    }

    public static C2CacheAction valueOf(String str) {
        return (C2CacheAction) Enum.valueOf(C2CacheAction.class, str);
    }

    public C2CacheAction(String str, int i, String str2) {
        this.action = str2;
    }
}
