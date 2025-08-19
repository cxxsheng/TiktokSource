package com.ss.android.ugc.aweme.storage.constants;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class StorageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StorageType[] $VALUES;
    public static final StorageType CACHE;
    public static final StorageType DEEPCLEAN;
    public static final StorageType DRAFT;
    public static final StorageType OFFLINE;
    public static final StorageType RESOURCE;
    public final String type;

    public static EnumEntries<StorageType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static StorageType[] values() {
        return (StorageType[]) $VALUES.clone();
    }

    static {
        StorageType storageType = new StorageType("CACHE", 0, "cache");
        CACHE = storageType;
        StorageType storageType2 = new StorageType("RESOURCE", 1, "resource");
        RESOURCE = storageType2;
        StorageType storageType3 = new StorageType("DRAFT", 2, "draft");
        DRAFT = storageType3;
        StorageType storageType4 = new StorageType("DEEPCLEAN", 3, "deepClean");
        DEEPCLEAN = storageType4;
        StorageType storageType5 = new StorageType("OFFLINE", 4, BuiltinFetcher.BUILTIN_DIR);
        OFFLINE = storageType5;
        StorageType[] storageTypeArr = {storageType, storageType2, storageType3, storageType4, storageType5};
        $VALUES = storageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(storageTypeArr);
    }

    public static StorageType valueOf(String str) {
        return (StorageType) Enum.valueOf(StorageType.class, str);
    }

    public StorageType(String str, int i, String str2) {
        this.type = str2;
    }
}
