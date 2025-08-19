package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0UHU;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CreateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CreateType[] $VALUES;
    public static final CreateType AGAIN;
    public static final C0UHU Companion;
    public static final CreateType FIRST;
    public static final CreateType UNKNOWN;
    public final String value;

    public static EnumEntries<CreateType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CreateType[] values() {
        return (CreateType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0UHU] */
    static {
        CreateType createType = new CreateType("UNKNOWN", 0, "unknown");
        UNKNOWN = createType;
        CreateType createType2 = new CreateType("FIRST", 1, "begin");
        FIRST = createType2;
        CreateType createType3 = new CreateType("AGAIN", 2, "again");
        AGAIN = createType3;
        CreateType[] createTypeArr = {createType, createType2, createType3};
        $VALUES = createTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(createTypeArr);
        Companion = new Object() { // from class: X.0UHU
        };
    }

    public static CreateType valueOf(String str) {
        return (CreateType) Enum.valueOf(CreateType.class, str);
    }

    public CreateType(String str, int i, String str2) {
        this.value = str2;
    }
}
