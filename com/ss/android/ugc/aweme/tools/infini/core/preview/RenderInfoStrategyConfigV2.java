package com.ss.android.ugc.aweme.tools.infini.core.preview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class RenderInfoStrategyConfigV2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderInfoStrategyConfigV2[] $VALUES;
    public static final RenderInfoStrategyConfigV2 COVER_EDIT_UPDATE;
    public static final RenderInfoStrategyConfigV2 DEFAULT;
    public static final RenderInfoStrategyConfigV2 IMAGE_PIXEL_TEMPLATE;
    public static final RenderInfoStrategyConfigV2 NOTE_3_4_4_3;
    public static final RenderInfoStrategyConfigV2 NOTE_STRUCT_UPDATE;
    public static final RenderInfoStrategyConfigV2 PREVIEW_SIZE;

    public static EnumEntries<RenderInfoStrategyConfigV2> getEntries() {
        return $ENTRIES;
    }

    public static RenderInfoStrategyConfigV2[] values() {
        return (RenderInfoStrategyConfigV2[]) $VALUES.clone();
    }

    static {
        RenderInfoStrategyConfigV2 renderInfoStrategyConfigV2 = new RenderInfoStrategyConfigV2("IMAGE_PIXEL_TEMPLATE", 0);
        IMAGE_PIXEL_TEMPLATE = renderInfoStrategyConfigV2;
        RenderInfoStrategyConfigV2 renderInfoStrategyConfigV22 = new RenderInfoStrategyConfigV2("COVER_EDIT_UPDATE", 1);
        COVER_EDIT_UPDATE = renderInfoStrategyConfigV22;
        RenderInfoStrategyConfigV2 renderInfoStrategyConfigV23 = new RenderInfoStrategyConfigV2("NOTE_STRUCT_UPDATE", 2);
        NOTE_STRUCT_UPDATE = renderInfoStrategyConfigV23;
        RenderInfoStrategyConfigV2 renderInfoStrategyConfigV24 = new RenderInfoStrategyConfigV2("NOTE_3_4_4_3", 3);
        NOTE_3_4_4_3 = renderInfoStrategyConfigV24;
        RenderInfoStrategyConfigV2 renderInfoStrategyConfigV25 = new RenderInfoStrategyConfigV2("PREVIEW_SIZE", 4);
        PREVIEW_SIZE = renderInfoStrategyConfigV25;
        RenderInfoStrategyConfigV2 renderInfoStrategyConfigV26 = new RenderInfoStrategyConfigV2("DEFAULT", 5);
        DEFAULT = renderInfoStrategyConfigV26;
        RenderInfoStrategyConfigV2[] renderInfoStrategyConfigV2Arr = {renderInfoStrategyConfigV2, renderInfoStrategyConfigV22, renderInfoStrategyConfigV23, renderInfoStrategyConfigV24, renderInfoStrategyConfigV25, renderInfoStrategyConfigV26};
        $VALUES = renderInfoStrategyConfigV2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderInfoStrategyConfigV2Arr);
    }

    public static RenderInfoStrategyConfigV2 valueOf(String str) {
        return (RenderInfoStrategyConfigV2) Enum.valueOf(RenderInfoStrategyConfigV2.class, str);
    }

    public RenderInfoStrategyConfigV2(String str, int i) {
    }
}
