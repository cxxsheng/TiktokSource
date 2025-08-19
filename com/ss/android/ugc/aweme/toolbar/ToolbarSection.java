package com.ss.android.ugc.aweme.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ToolbarSection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToolbarSection[] $VALUES;
    public static final ToolbarSection SECTION_DOWN_LEFT;
    public static final ToolbarSection SECTION_DOWN_RIGHT;
    public static final ToolbarSection SECTION_MORE;
    public static final ToolbarSection SECTION_NORMAL;
    public static final ToolbarSection SECTION_PERMANENT;
    public static final ToolbarSection SECTION_TOOLBAR_RIGHT_DOWN;
    public final int holderType;

    public static EnumEntries<ToolbarSection> getEntries() {
        return $ENTRIES;
    }

    public final int getHolderType() {
        return this.holderType;
    }

    public static ToolbarSection[] values() {
        return (ToolbarSection[]) $VALUES.clone();
    }

    static {
        ToolbarSection toolbarSection = new ToolbarSection("SECTION_PERMANENT", 0, 0);
        SECTION_PERMANENT = toolbarSection;
        ToolbarSection toolbarSection2 = new ToolbarSection("SECTION_NORMAL", 1, 1);
        SECTION_NORMAL = toolbarSection2;
        ToolbarSection toolbarSection3 = new ToolbarSection("SECTION_MORE", 2, 0);
        SECTION_MORE = toolbarSection3;
        ToolbarSection toolbarSection4 = new ToolbarSection("SECTION_DOWN_LEFT", 3, 0);
        SECTION_DOWN_LEFT = toolbarSection4;
        ToolbarSection toolbarSection5 = new ToolbarSection("SECTION_DOWN_RIGHT", 4, 0);
        SECTION_DOWN_RIGHT = toolbarSection5;
        ToolbarSection toolbarSection6 = new ToolbarSection("SECTION_TOOLBAR_RIGHT_DOWN", 5, 0);
        SECTION_TOOLBAR_RIGHT_DOWN = toolbarSection6;
        ToolbarSection[] toolbarSectionArr = {toolbarSection, toolbarSection2, toolbarSection3, toolbarSection4, toolbarSection5, toolbarSection6};
        $VALUES = toolbarSectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toolbarSectionArr);
    }

    public static ToolbarSection valueOf(String str) {
        return (ToolbarSection) Enum.valueOf(ToolbarSection.class, str);
    }

    public ToolbarSection(String str, int i, int i2) {
        this.holderType = i2;
    }
}
