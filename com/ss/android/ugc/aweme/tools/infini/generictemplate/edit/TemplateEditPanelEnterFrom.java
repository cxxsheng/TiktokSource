package com.ss.android.ugc.aweme.tools.infini.generictemplate.edit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class TemplateEditPanelEnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TemplateEditPanelEnterFrom[] $VALUES;
    public static final TemplateEditPanelEnterFrom DEFAULT;
    public static final TemplateEditPanelEnterFrom ONE_CLICK_FILM_PANEL;
    public static final TemplateEditPanelEnterFrom ONE_CLICK_FILM_SLIDE;

    public static EnumEntries<TemplateEditPanelEnterFrom> getEntries() {
        return $ENTRIES;
    }

    public static TemplateEditPanelEnterFrom[] values() {
        return (TemplateEditPanelEnterFrom[]) $VALUES.clone();
    }

    static {
        TemplateEditPanelEnterFrom templateEditPanelEnterFrom = new TemplateEditPanelEnterFrom("ONE_CLICK_FILM_SLIDE", 0);
        ONE_CLICK_FILM_SLIDE = templateEditPanelEnterFrom;
        TemplateEditPanelEnterFrom templateEditPanelEnterFrom2 = new TemplateEditPanelEnterFrom("ONE_CLICK_FILM_PANEL", 1);
        ONE_CLICK_FILM_PANEL = templateEditPanelEnterFrom2;
        TemplateEditPanelEnterFrom templateEditPanelEnterFrom3 = new TemplateEditPanelEnterFrom("DEFAULT", 2);
        DEFAULT = templateEditPanelEnterFrom3;
        TemplateEditPanelEnterFrom[] templateEditPanelEnterFromArr = {templateEditPanelEnterFrom, templateEditPanelEnterFrom2, templateEditPanelEnterFrom3};
        $VALUES = templateEditPanelEnterFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(templateEditPanelEnterFromArr);
    }

    public static TemplateEditPanelEnterFrom valueOf(String str) {
        return (TemplateEditPanelEnterFrom) Enum.valueOf(TemplateEditPanelEnterFrom.class, str);
    }

    public TemplateEditPanelEnterFrom(String str, int i) {
    }
}
