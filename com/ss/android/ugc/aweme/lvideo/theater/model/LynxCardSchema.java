package com.ss.android.ugc.aweme.lvideo.theater.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LynxCardSchema {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxCardSchema[] $VALUES;
    public static final LynxCardSchema ANNIEX;
    public static final LynxCardSchema HUNTER;
    public final int type;

    public static EnumEntries<LynxCardSchema> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LynxCardSchema[] values() {
        return (LynxCardSchema[]) $VALUES.clone();
    }

    static {
        LynxCardSchema lynxCardSchema = new LynxCardSchema("HUNTER", 0, 0);
        HUNTER = lynxCardSchema;
        LynxCardSchema lynxCardSchema2 = new LynxCardSchema("ANNIEX", 1, 1);
        ANNIEX = lynxCardSchema2;
        LynxCardSchema[] lynxCardSchemaArr = {lynxCardSchema, lynxCardSchema2};
        $VALUES = lynxCardSchemaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxCardSchemaArr);
    }

    public static LynxCardSchema valueOf(String str) {
        return (LynxCardSchema) Enum.valueOf(LynxCardSchema.class, str);
    }

    public LynxCardSchema(String str, int i, int i2) {
        this.type = i2;
    }
}
