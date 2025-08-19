package com.ss.android.ugc.aweme.detail.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CompilationState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CompilationState[] $VALUES;
    public static final CompilationState ONPREDRAW;
    public static final CompilationState ONSHOW;
    public static final CompilationState ON_PAGE_FRAGMENT_VIEW_CREATED;
    public final String state;

    public static EnumEntries<CompilationState> getEntries() {
        return $ENTRIES;
    }

    public final String getState() {
        return this.state;
    }

    public static CompilationState[] values() {
        return (CompilationState[]) $VALUES.clone();
    }

    static {
        CompilationState compilationState = new CompilationState("ON_PAGE_FRAGMENT_VIEW_CREATED", 0, "on_page_fragment_view_created");
        ON_PAGE_FRAGMENT_VIEW_CREATED = compilationState;
        CompilationState compilationState2 = new CompilationState("ONSHOW", 1, "onshow");
        ONSHOW = compilationState2;
        CompilationState compilationState3 = new CompilationState("ONPREDRAW", 2, "onpredraw");
        ONPREDRAW = compilationState3;
        CompilationState[] compilationStateArr = {compilationState, compilationState2, compilationState3};
        $VALUES = compilationStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(compilationStateArr);
    }

    public static CompilationState valueOf(String str) {
        return (CompilationState) Enum.valueOf(CompilationState.class, str);
    }

    public CompilationState(String str, int i, String str2) {
        this.state = str2;
    }
}
