package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class ADVEditorEffectApplyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ADVEditorEffectApplyType[] $VALUES;
    public static final ADVEditorEffectApplyType GRAPHIC_EFFECT;
    public static final ADVEditorEffectApplyType PERSONAL_EFFECT;
    public static final ADVEditorEffectApplyType UNKNOWN;
    public final int type;

    public static EnumEntries<ADVEditorEffectApplyType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ADVEditorEffectApplyType[] values() {
        return (ADVEditorEffectApplyType[]) $VALUES.clone();
    }

    static {
        ADVEditorEffectApplyType aDVEditorEffectApplyType = new ADVEditorEffectApplyType("PERSONAL_EFFECT", 0, 1);
        PERSONAL_EFFECT = aDVEditorEffectApplyType;
        ADVEditorEffectApplyType aDVEditorEffectApplyType2 = new ADVEditorEffectApplyType("GRAPHIC_EFFECT", 1, 2);
        GRAPHIC_EFFECT = aDVEditorEffectApplyType2;
        ADVEditorEffectApplyType aDVEditorEffectApplyType3 = new ADVEditorEffectApplyType("UNKNOWN", 2, -1);
        UNKNOWN = aDVEditorEffectApplyType3;
        ADVEditorEffectApplyType[] aDVEditorEffectApplyTypeArr = {aDVEditorEffectApplyType, aDVEditorEffectApplyType2, aDVEditorEffectApplyType3};
        $VALUES = aDVEditorEffectApplyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aDVEditorEffectApplyTypeArr);
    }

    public static ADVEditorEffectApplyType valueOf(String str) {
        return (ADVEditorEffectApplyType) Enum.valueOf(ADVEditorEffectApplyType.class, str);
    }

    public ADVEditorEffectApplyType(String str, int i, int i2) {
        this.type = i2;
    }
}
