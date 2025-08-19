package com.ss.android.ugc.aweme.sticker.repository.params;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class MaterialFeatureSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MaterialFeatureSource[] $VALUES;
    public static final MaterialFeatureSource Preset;
    public static final MaterialFeatureSource Tarot;

    public static EnumEntries<MaterialFeatureSource> getEntries() {
        return $ENTRIES;
    }

    public static MaterialFeatureSource[] values() {
        return (MaterialFeatureSource[]) $VALUES.clone();
    }

    static {
        MaterialFeatureSource materialFeatureSource = new MaterialFeatureSource("Preset", 0);
        Preset = materialFeatureSource;
        MaterialFeatureSource materialFeatureSource2 = new MaterialFeatureSource("Tarot", 1);
        Tarot = materialFeatureSource2;
        MaterialFeatureSource[] materialFeatureSourceArr = {materialFeatureSource, materialFeatureSource2};
        $VALUES = materialFeatureSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(materialFeatureSourceArr);
    }

    public static MaterialFeatureSource valueOf(String str) {
        return (MaterialFeatureSource) Enum.valueOf(MaterialFeatureSource.class, str);
    }

    public MaterialFeatureSource(String str, int i) {
    }
}
