package kotlinx.datetime.format;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Padding {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Padding[] $VALUES;
    public static final Padding NONE;
    public static final Padding SPACE;
    public static final Padding ZERO;

    public static EnumEntries<Padding> getEntries() {
        return $ENTRIES;
    }

    public static Padding[] values() {
        return (Padding[]) $VALUES.clone();
    }

    static {
        Padding padding = new Padding("NONE", 0);
        NONE = padding;
        Padding padding2 = new Padding("ZERO", 1);
        ZERO = padding2;
        Padding padding3 = new Padding("SPACE", 2);
        SPACE = padding3;
        Padding[] paddingArr = {padding, padding2, padding3};
        $VALUES = paddingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paddingArr);
    }

    public static Padding valueOf(String str) {
        return (Padding) Enum.valueOf(Padding.class, str);
    }

    public Padding(String str, int i) {
    }
}
