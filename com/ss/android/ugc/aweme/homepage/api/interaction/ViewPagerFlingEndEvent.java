package com.ss.android.ugc.aweme.homepage.api.interaction;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ViewPagerFlingEndEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewPagerFlingEndEvent[] $VALUES;
    public static final ViewPagerFlingEndEvent INSTANCE;

    public static EnumEntries<ViewPagerFlingEndEvent> getEntries() {
        return $ENTRIES;
    }

    public static ViewPagerFlingEndEvent[] values() {
        return (ViewPagerFlingEndEvent[]) $VALUES.clone();
    }

    static {
        ViewPagerFlingEndEvent viewPagerFlingEndEvent = new ViewPagerFlingEndEvent();
        INSTANCE = viewPagerFlingEndEvent;
        ViewPagerFlingEndEvent[] viewPagerFlingEndEventArr = {viewPagerFlingEndEvent};
        $VALUES = viewPagerFlingEndEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewPagerFlingEndEventArr);
    }

    public static ViewPagerFlingEndEvent valueOf(String str) {
        return (ViewPagerFlingEndEvent) Enum.valueOf(ViewPagerFlingEndEvent.class, str);
    }
}
