package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Payload {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Payload[] $VALUES;
    public static final Payload UPDATE_LAST_NEW_MSG;

    public static EnumEntries<Payload> getEntries() {
        return $ENTRIES;
    }

    public static Payload[] values() {
        return (Payload[]) $VALUES.clone();
    }

    static {
        Payload payload = new Payload();
        UPDATE_LAST_NEW_MSG = payload;
        Payload[] payloadArr = {payload};
        $VALUES = payloadArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payloadArr);
    }

    public static Payload valueOf(String str) {
        return (Payload) Enum.valueOf(Payload.class, str);
    }
}
