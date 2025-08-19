package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class NearbyUndertakeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyUndertakeState[] $VALUES;
    public static final NearbyUndertakeState NEARBY_CLOSE = new NearbyUndertakeState("NEARBY_CLOSE", 0, 0);
    public static final NearbyUndertakeState NEARBY_IN = new NearbyUndertakeState("NEARBY_IN", 1, 1);
    public static final NearbyUndertakeState NEARBY_RESPONSE_GET = new NearbyUndertakeState("NEARBY_RESPONSE_GET", 2, 2);
    public final int value;

    public static final /* synthetic */ NearbyUndertakeState[] $values() {
        return new NearbyUndertakeState[]{NEARBY_CLOSE, NEARBY_IN, NEARBY_RESPONSE_GET};
    }

    public static EnumEntries<NearbyUndertakeState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyUndertakeState[] values() {
        return (NearbyUndertakeState[]) $VALUES.clone();
    }

    static {
        NearbyUndertakeState[] nearbyUndertakeStateArr$values = $values();
        $VALUES = nearbyUndertakeStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyUndertakeStateArr$values);
    }

    public static NearbyUndertakeState valueOf(String str) {
        return (NearbyUndertakeState) Enum.valueOf(NearbyUndertakeState.class, str);
    }

    public NearbyUndertakeState(String str, int i, int i2) {
        this.value = i2;
    }
}
