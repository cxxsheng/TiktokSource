package kotlinx.datetime.format;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AmPmMarker {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AmPmMarker[] $VALUES;
    public static final AmPmMarker AM;
    public static final AmPmMarker PM;

    public static EnumEntries<AmPmMarker> getEntries() {
        return $ENTRIES;
    }

    public static AmPmMarker[] values() {
        return (AmPmMarker[]) $VALUES.clone();
    }

    static {
        AmPmMarker amPmMarker = new AmPmMarker("AM", 0);
        AM = amPmMarker;
        AmPmMarker amPmMarker2 = new AmPmMarker("PM", 1);
        PM = amPmMarker2;
        AmPmMarker[] amPmMarkerArr = {amPmMarker, amPmMarker2};
        $VALUES = amPmMarkerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(amPmMarkerArr);
    }

    public static AmPmMarker valueOf(String str) {
        return (AmPmMarker) Enum.valueOf(AmPmMarker.class, str);
    }

    public AmPmMarker(String str, int i) {
    }
}
