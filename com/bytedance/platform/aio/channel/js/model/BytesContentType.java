package com.bytedance.platform.aio.channel.js.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class BytesContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BytesContentType[] $VALUES;
    public static final BytesContentType JSON;
    public static final BytesContentType JS_OBJECT;
    public static final BytesContentType PROTOBUF;
    public final int type;

    public static EnumEntries<BytesContentType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BytesContentType[] values() {
        return (BytesContentType[]) $VALUES.clone();
    }

    static {
        BytesContentType bytesContentType = new BytesContentType("JS_OBJECT", 0, -1);
        JS_OBJECT = bytesContentType;
        BytesContentType bytesContentType2 = new BytesContentType("JSON", 1, 0);
        JSON = bytesContentType2;
        BytesContentType bytesContentType3 = new BytesContentType("PROTOBUF", 2, 1);
        PROTOBUF = bytesContentType3;
        BytesContentType[] bytesContentTypeArr = {bytesContentType, bytesContentType2, bytesContentType3};
        $VALUES = bytesContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bytesContentTypeArr);
    }

    public static BytesContentType valueOf(String str) {
        return (BytesContentType) Enum.valueOf(BytesContentType.class, str);
    }

    public BytesContentType(String str, int i, int i2) {
        this.type = i2;
    }
}
