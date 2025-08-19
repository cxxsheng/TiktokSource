package com.ss.android.ugc.aweme.aigc.model.monitor;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class EffectLokiBizExtraKeys {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectLokiBizExtraKeys[] $VALUES;

    @SerializedName("aigc_business_param")
    public static final EffectLokiBizExtraKeys AigcBusinessParam;

    @SerializedName("value")
    public final String value;

    public static EnumEntries<EffectLokiBizExtraKeys> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EffectLokiBizExtraKeys[] values() {
        return (EffectLokiBizExtraKeys[]) $VALUES.clone();
    }

    static {
        EffectLokiBizExtraKeys effectLokiBizExtraKeys = new EffectLokiBizExtraKeys("AigcBusinessParam", 0, "aigc_business_param");
        AigcBusinessParam = effectLokiBizExtraKeys;
        EffectLokiBizExtraKeys[] effectLokiBizExtraKeysArr = {effectLokiBizExtraKeys};
        $VALUES = effectLokiBizExtraKeysArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectLokiBizExtraKeysArr);
    }

    public static EffectLokiBizExtraKeys valueOf(String str) {
        return (EffectLokiBizExtraKeys) Enum.valueOf(EffectLokiBizExtraKeys.class, str);
    }

    public EffectLokiBizExtraKeys(String str, int i, String str2) {
        this.value = str2;
    }
}
