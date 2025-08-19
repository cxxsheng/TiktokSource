package kotlin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RequiresOptIn$Level {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequiresOptIn$Level[] $VALUES;
    public static final RequiresOptIn$Level WARNING = new RequiresOptIn$Level("WARNING", 0);
    public static final RequiresOptIn$Level ERROR = new RequiresOptIn$Level("ERROR", 1);

    public static final /* synthetic */ RequiresOptIn$Level[] $values() {
        return new RequiresOptIn$Level[]{WARNING, ERROR};
    }

    public static EnumEntries<RequiresOptIn$Level> getEntries() {
        return $ENTRIES;
    }

    public static RequiresOptIn$Level valueOf(String str) {
        return (RequiresOptIn$Level) Enum.valueOf(RequiresOptIn$Level.class, str);
    }

    public static RequiresOptIn$Level[] values() {
        return (RequiresOptIn$Level[]) $VALUES.clone();
    }

    static {
        RequiresOptIn$Level[] requiresOptIn$LevelArr$values = $values();
        $VALUES = requiresOptIn$LevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(requiresOptIn$LevelArr$values);
    }

    public RequiresOptIn$Level(String str, int i) {
    }
}
