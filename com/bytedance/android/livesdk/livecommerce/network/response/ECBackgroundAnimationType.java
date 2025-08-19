package com.bytedance.android.livesdk.livecommerce.network.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ECBackgroundAnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECBackgroundAnimationType[] $VALUES;
    public static final ECBackgroundAnimationType INFINITE;
    public static final ECBackgroundAnimationType NUMBER;
    public final int type;

    public static EnumEntries<ECBackgroundAnimationType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ECBackgroundAnimationType[] values() {
        return (ECBackgroundAnimationType[]) $VALUES.clone();
    }

    static {
        ECBackgroundAnimationType eCBackgroundAnimationType = new ECBackgroundAnimationType("NUMBER", 0, 1);
        NUMBER = eCBackgroundAnimationType;
        ECBackgroundAnimationType eCBackgroundAnimationType2 = new ECBackgroundAnimationType("INFINITE", 1, 2);
        INFINITE = eCBackgroundAnimationType2;
        ECBackgroundAnimationType[] eCBackgroundAnimationTypeArr = {eCBackgroundAnimationType, eCBackgroundAnimationType2};
        $VALUES = eCBackgroundAnimationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCBackgroundAnimationTypeArr);
    }

    public static ECBackgroundAnimationType valueOf(String str) {
        return (ECBackgroundAnimationType) Enum.valueOf(ECBackgroundAnimationType.class, str);
    }

    public ECBackgroundAnimationType(String str, int i, int i2) {
        this.type = i2;
    }
}
