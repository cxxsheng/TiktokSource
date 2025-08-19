package com.ss.android.ugc.aweme.services.composer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class FlowPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlowPage[] $VALUES;
    public static final FlowPage ALBUM = new FlowPage("ALBUM", 0);
    public static final FlowPage CAMERA = new FlowPage("CAMERA", 1);
    public static final FlowPage EDITOR = new FlowPage("EDITOR", 2);

    public static final /* synthetic */ FlowPage[] $values() {
        return new FlowPage[]{ALBUM, CAMERA, EDITOR};
    }

    public static EnumEntries<FlowPage> getEntries() {
        return $ENTRIES;
    }

    public static FlowPage[] values() {
        return (FlowPage[]) $VALUES.clone();
    }

    static {
        FlowPage[] flowPageArr$values = $values();
        $VALUES = flowPageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(flowPageArr$values);
    }

    public static FlowPage valueOf(String str) {
        return (FlowPage) Enum.valueOf(FlowPage.class, str);
    }

    public FlowPage(String str, int i) {
    }
}
