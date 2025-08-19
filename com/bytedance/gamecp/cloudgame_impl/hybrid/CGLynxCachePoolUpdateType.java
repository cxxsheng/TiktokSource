package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CGLynxCachePoolUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGLynxCachePoolUpdateType[] $VALUES;
    public static final CGLynxCachePoolUpdateType CACHE_POOL_ADD;
    public static final CGLynxCachePoolUpdateType CACHE_POOL_DELETE;
    public final int value;

    public static EnumEntries<CGLynxCachePoolUpdateType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGLynxCachePoolUpdateType[] values() {
        return (CGLynxCachePoolUpdateType[]) $VALUES.clone();
    }

    static {
        CGLynxCachePoolUpdateType cGLynxCachePoolUpdateType = new CGLynxCachePoolUpdateType("CACHE_POOL_ADD", 0, 0);
        CACHE_POOL_ADD = cGLynxCachePoolUpdateType;
        CGLynxCachePoolUpdateType cGLynxCachePoolUpdateType2 = new CGLynxCachePoolUpdateType("CACHE_POOL_DELETE", 1, 1);
        CACHE_POOL_DELETE = cGLynxCachePoolUpdateType2;
        CGLynxCachePoolUpdateType[] cGLynxCachePoolUpdateTypeArr = {cGLynxCachePoolUpdateType, cGLynxCachePoolUpdateType2};
        $VALUES = cGLynxCachePoolUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGLynxCachePoolUpdateTypeArr);
    }

    public static CGLynxCachePoolUpdateType valueOf(String str) {
        return (CGLynxCachePoolUpdateType) Enum.valueOf(CGLynxCachePoolUpdateType.class, str);
    }

    public CGLynxCachePoolUpdateType(String str, int i, int i2) {
        this.value = i2;
    }
}
