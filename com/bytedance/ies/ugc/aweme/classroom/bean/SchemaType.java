package com.bytedance.ies.ugc.aweme.classroom.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SchemaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SchemaType[] $VALUES;
    public static final SchemaType AWEME;
    public static final SchemaType EP;
    public final int type;

    public static EnumEntries<SchemaType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SchemaType[] values() {
        return (SchemaType[]) $VALUES.clone();
    }

    static {
        SchemaType schemaType = new SchemaType("AWEME", 0, 0);
        AWEME = schemaType;
        SchemaType schemaType2 = new SchemaType("EP", 1, 1);
        EP = schemaType2;
        SchemaType[] schemaTypeArr = {schemaType, schemaType2};
        $VALUES = schemaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(schemaTypeArr);
    }

    public static SchemaType valueOf(String str) {
        return (SchemaType) Enum.valueOf(SchemaType.class, str);
    }

    public SchemaType(String str, int i, int i2) {
        this.type = i2;
    }
}
