package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C1760890voa;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class EffectTextLayoutType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectTextLayoutType[] $VALUES;
    public static final C1760890voa Companion;
    public static final EffectTextLayoutType LINEAR;
    public final int type = 0;

    public static EnumEntries<EffectTextLayoutType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static EffectTextLayoutType[] values() {
        return (EffectTextLayoutType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0voa] */
    static {
        EffectTextLayoutType effectTextLayoutType = new EffectTextLayoutType();
        LINEAR = effectTextLayoutType;
        EffectTextLayoutType[] effectTextLayoutTypeArr = {effectTextLayoutType};
        $VALUES = effectTextLayoutTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectTextLayoutTypeArr);
        Companion = new Object() { // from class: X.0voa
        };
    }

    public static EffectTextLayoutType valueOf(String str) {
        return (EffectTextLayoutType) Enum.valueOf(EffectTextLayoutType.class, str);
    }
}
