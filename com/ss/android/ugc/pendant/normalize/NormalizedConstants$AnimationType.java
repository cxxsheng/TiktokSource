package com.ss.android.ugc.pendant.normalize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NormalizedConstants$AnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NormalizedConstants$AnimationType[] $VALUES;
    public static final NormalizedConstants$AnimationType GUIDE;
    public static final NormalizedConstants$AnimationType NEW_USER;
    public final String type;

    public static EnumEntries<NormalizedConstants$AnimationType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static NormalizedConstants$AnimationType[] values() {
        return (NormalizedConstants$AnimationType[]) $VALUES.clone();
    }

    static {
        NormalizedConstants$AnimationType normalizedConstants$AnimationType = new NormalizedConstants$AnimationType("NEW_USER", 0, "update_newbie");
        NEW_USER = normalizedConstants$AnimationType;
        NormalizedConstants$AnimationType normalizedConstants$AnimationType2 = new NormalizedConstants$AnimationType("GUIDE", 1, "guide");
        GUIDE = normalizedConstants$AnimationType2;
        NormalizedConstants$AnimationType[] normalizedConstants$AnimationTypeArr = {normalizedConstants$AnimationType, normalizedConstants$AnimationType2};
        $VALUES = normalizedConstants$AnimationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(normalizedConstants$AnimationTypeArr);
    }

    public static NormalizedConstants$AnimationType valueOf(String str) {
        return (NormalizedConstants$AnimationType) Enum.valueOf(NormalizedConstants$AnimationType.class, str);
    }

    public NormalizedConstants$AnimationType(String str, int i, String str2) {
        this.type = str2;
    }
}
