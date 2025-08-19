package kotlinx.serialization;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EncodeDefault$Mode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EncodeDefault$Mode[] $VALUES;
    public static final EncodeDefault$Mode ALWAYS = new EncodeDefault$Mode("ALWAYS", 0);
    public static final EncodeDefault$Mode NEVER = new EncodeDefault$Mode("NEVER", 1);

    public static final /* synthetic */ EncodeDefault$Mode[] $values() {
        return new EncodeDefault$Mode[]{ALWAYS, NEVER};
    }

    public static EnumEntries<EncodeDefault$Mode> getEntries() {
        return $ENTRIES;
    }

    public static EncodeDefault$Mode[] values() {
        return (EncodeDefault$Mode[]) $VALUES.clone();
    }

    static {
        EncodeDefault$Mode[] encodeDefault$ModeArr$values = $values();
        $VALUES = encodeDefault$ModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(encodeDefault$ModeArr$values);
    }

    public static EncodeDefault$Mode valueOf(String str) {
        return (EncodeDefault$Mode) Enum.valueOf(EncodeDefault$Mode.class, str);
    }

    public EncodeDefault$Mode(String str, int i) {
    }
}
