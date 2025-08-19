package kotlinx.android.extensions;

import X.C03AJ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CacheImplementation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheImplementation[] $VALUES;
    public static final C03AJ Companion;
    public static final CacheImplementation DEFAULT;
    public static final CacheImplementation HASH_MAP;
    public static final CacheImplementation NO_CACHE;
    public static final CacheImplementation SPARSE_ARRAY;

    public static EnumEntries<CacheImplementation> getEntries() {
        return $ENTRIES;
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.03AJ] */
    static {
        CacheImplementation cacheImplementation = new CacheImplementation("SPARSE_ARRAY", 0);
        SPARSE_ARRAY = cacheImplementation;
        CacheImplementation cacheImplementation2 = new CacheImplementation("HASH_MAP", 1);
        HASH_MAP = cacheImplementation2;
        CacheImplementation cacheImplementation3 = new CacheImplementation("NO_CACHE", 2);
        NO_CACHE = cacheImplementation3;
        CacheImplementation[] cacheImplementationArr = {cacheImplementation, cacheImplementation2, cacheImplementation3};
        $VALUES = cacheImplementationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheImplementationArr);
        Companion = new Object() { // from class: X.03AJ
        };
        DEFAULT = cacheImplementation2;
    }

    public static CacheImplementation valueOf(String str) {
        return (CacheImplementation) Enum.valueOf(CacheImplementation.class, str);
    }

    public CacheImplementation(String str, int i) {
    }
}
