package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AutoPlayScheme {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoPlayScheme[] $VALUES;
    public static final AutoPlayScheme STYLE_1;
    public static final AutoPlayScheme STYLE_2;
    public static final AutoPlayScheme STYLE_3;
    public final int style;

    public static EnumEntries<AutoPlayScheme> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static AutoPlayScheme[] values() {
        return (AutoPlayScheme[]) $VALUES.clone();
    }

    static {
        AutoPlayScheme autoPlayScheme = new AutoPlayScheme("STYLE_1", 0, 1);
        STYLE_1 = autoPlayScheme;
        AutoPlayScheme autoPlayScheme2 = new AutoPlayScheme("STYLE_2", 1, 2);
        STYLE_2 = autoPlayScheme2;
        AutoPlayScheme autoPlayScheme3 = new AutoPlayScheme("STYLE_3", 2, 3);
        STYLE_3 = autoPlayScheme3;
        AutoPlayScheme[] autoPlaySchemeArr = {autoPlayScheme, autoPlayScheme2, autoPlayScheme3};
        $VALUES = autoPlaySchemeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoPlaySchemeArr);
    }

    public static AutoPlayScheme valueOf(String str) {
        return (AutoPlayScheme) Enum.valueOf(AutoPlayScheme.class, str);
    }

    public AutoPlayScheme(String str, int i, int i2) {
        this.style = i2;
    }
}
