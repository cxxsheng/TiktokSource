package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class ADVEditorEffectSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ADVEditorEffectSourceType[] $VALUES;
    public static final ADVEditorEffectSourceType AMAZING_FEATURE;
    public static final ADVEditorEffectSourceType PREFAB_EFFECT;
    public static final ADVEditorEffectSourceType UNKNOWN;
    public final String source;

    public static EnumEntries<ADVEditorEffectSourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static ADVEditorEffectSourceType[] values() {
        return (ADVEditorEffectSourceType[]) $VALUES.clone();
    }

    static {
        ADVEditorEffectSourceType aDVEditorEffectSourceType = new ADVEditorEffectSourceType("PREFAB_EFFECT", 0, "prefab");
        PREFAB_EFFECT = aDVEditorEffectSourceType;
        ADVEditorEffectSourceType aDVEditorEffectSourceType2 = new ADVEditorEffectSourceType("AMAZING_FEATURE", 1, "amazingfeature");
        AMAZING_FEATURE = aDVEditorEffectSourceType2;
        ADVEditorEffectSourceType aDVEditorEffectSourceType3 = new ADVEditorEffectSourceType("UNKNOWN", 2, "unknown");
        UNKNOWN = aDVEditorEffectSourceType3;
        ADVEditorEffectSourceType[] aDVEditorEffectSourceTypeArr = {aDVEditorEffectSourceType, aDVEditorEffectSourceType2, aDVEditorEffectSourceType3};
        $VALUES = aDVEditorEffectSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aDVEditorEffectSourceTypeArr);
    }

    public static ADVEditorEffectSourceType valueOf(String str) {
        return (ADVEditorEffectSourceType) Enum.valueOf(ADVEditorEffectSourceType.class, str);
    }

    public ADVEditorEffectSourceType(String str, int i, String str2) {
        this.source = str2;
    }
}
