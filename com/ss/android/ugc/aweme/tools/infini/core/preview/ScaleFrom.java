package com.ss.android.ugc.aweme.tools.infini.core.preview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ScaleFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScaleFrom[] $VALUES;
    public static final ScaleFrom DEFAULT;
    public static final ScaleFrom GENERIC_EFFECT_PANEL;
    public static final ScaleFrom GENERIC_TEMPLATE;

    public static EnumEntries<ScaleFrom> getEntries() {
        return $ENTRIES;
    }

    public static ScaleFrom[] values() {
        return (ScaleFrom[]) $VALUES.clone();
    }

    static {
        ScaleFrom scaleFrom = new ScaleFrom("DEFAULT", 0);
        DEFAULT = scaleFrom;
        ScaleFrom scaleFrom2 = new ScaleFrom("GENERIC_TEMPLATE", 1);
        GENERIC_TEMPLATE = scaleFrom2;
        ScaleFrom scaleFrom3 = new ScaleFrom("GENERIC_EFFECT_PANEL", 2);
        GENERIC_EFFECT_PANEL = scaleFrom3;
        ScaleFrom[] scaleFromArr = {scaleFrom, scaleFrom2, scaleFrom3};
        $VALUES = scaleFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scaleFromArr);
    }

    public static ScaleFrom valueOf(String str) {
        return (ScaleFrom) Enum.valueOf(ScaleFrom.class, str);
    }

    public ScaleFrom(String str, int i) {
    }
}
