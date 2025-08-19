package com.ss.android.ugc.aweme.tools.infini.binding;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BizBindingKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizBindingKey[] $VALUES;
    public static final BizBindingKey ADV_TRACK;
    public final String key = "adv_track_data";

    public static EnumEntries<BizBindingKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static BizBindingKey[] values() {
        return (BizBindingKey[]) $VALUES.clone();
    }

    static {
        BizBindingKey bizBindingKey = new BizBindingKey();
        ADV_TRACK = bizBindingKey;
        BizBindingKey[] bizBindingKeyArr = {bizBindingKey};
        $VALUES = bizBindingKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizBindingKeyArr);
    }

    public static BizBindingKey valueOf(String str) {
        return (BizBindingKey) Enum.valueOf(BizBindingKey.class, str);
    }
}
