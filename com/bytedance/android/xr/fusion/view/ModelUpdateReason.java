package com.bytedance.android.xr.fusion.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class ModelUpdateReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModelUpdateReason[] $VALUES;
    public static final ModelUpdateReason LOCAL_FRAME;
    public static final ModelUpdateReason REMOTE_FRAME;
    public static final ModelUpdateReason STATE_CHANGE;
    public final int value;

    public static EnumEntries<ModelUpdateReason> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ModelUpdateReason[] values() {
        return (ModelUpdateReason[]) $VALUES.clone();
    }

    static {
        ModelUpdateReason modelUpdateReason = new ModelUpdateReason("STATE_CHANGE", 0, 1);
        STATE_CHANGE = modelUpdateReason;
        ModelUpdateReason modelUpdateReason2 = new ModelUpdateReason("LOCAL_FRAME", 1, 2);
        LOCAL_FRAME = modelUpdateReason2;
        ModelUpdateReason modelUpdateReason3 = new ModelUpdateReason("REMOTE_FRAME", 2, 3);
        REMOTE_FRAME = modelUpdateReason3;
        ModelUpdateReason[] modelUpdateReasonArr = {modelUpdateReason, modelUpdateReason2, modelUpdateReason3};
        $VALUES = modelUpdateReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modelUpdateReasonArr);
    }

    public static ModelUpdateReason valueOf(String str) {
        return (ModelUpdateReason) Enum.valueOf(ModelUpdateReason.class, str);
    }

    public ModelUpdateReason(String str, int i, int i2) {
        this.value = i2;
    }
}
