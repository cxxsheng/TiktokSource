package com.ss.android.ugc.aweme.bizmodule.diamond.cache.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class CacheScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheScene[] $VALUES;
    public static final CacheScene DUAL;
    public static final CacheScene FULL;
    public static final CacheScene REMINDER_GUIDE;

    public static EnumEntries<CacheScene> getEntries() {
        return $ENTRIES;
    }

    public static CacheScene[] values() {
        return (CacheScene[]) $VALUES.clone();
    }

    static {
        CacheScene cacheScene = new CacheScene("FULL", 0);
        FULL = cacheScene;
        CacheScene cacheScene2 = new CacheScene("DUAL", 1);
        DUAL = cacheScene2;
        CacheScene cacheScene3 = new CacheScene("REMINDER_GUIDE", 2);
        REMINDER_GUIDE = cacheScene3;
        CacheScene[] cacheSceneArr = {cacheScene, cacheScene2, cacheScene3};
        $VALUES = cacheSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheSceneArr);
    }

    public static CacheScene valueOf(String str) {
        return (CacheScene) Enum.valueOf(CacheScene.class, str);
    }

    public CacheScene(String str, int i) {
    }
}
