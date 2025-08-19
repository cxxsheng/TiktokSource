package com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SlidePhase {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlidePhase[] $VALUES;
    public static final SlidePhase BIND_INNER;
    public static final SlidePhase CONFLICT;
    public static final SlidePhase MUST_BIND;
    public static final SlidePhase SELECT_ASYNC;
    public static final SlidePhase SELECT_SYNC;
    public static final SlidePhase TOTAL_BIND;
    public static final SlidePhase UNBIND;
    public static final SlidePhase UNSELECT_ASYNC;
    public static final SlidePhase UNSELECT_SYNC;
    public static final SlidePhase VISIBILITY;

    public static EnumEntries<SlidePhase> getEntries() {
        return $ENTRIES;
    }

    public static SlidePhase[] values() {
        return (SlidePhase[]) $VALUES.clone();
    }

    static {
        SlidePhase slidePhase = new SlidePhase("TOTAL_BIND", 0);
        TOTAL_BIND = slidePhase;
        SlidePhase slidePhase2 = new SlidePhase("BIND_INNER", 1);
        BIND_INNER = slidePhase2;
        SlidePhase slidePhase3 = new SlidePhase("MUST_BIND", 2);
        MUST_BIND = slidePhase3;
        SlidePhase slidePhase4 = new SlidePhase("SELECT_SYNC", 3);
        SELECT_SYNC = slidePhase4;
        SlidePhase slidePhase5 = new SlidePhase("SELECT_ASYNC", 4);
        SELECT_ASYNC = slidePhase5;
        SlidePhase slidePhase6 = new SlidePhase("UNSELECT_SYNC", 5);
        UNSELECT_SYNC = slidePhase6;
        SlidePhase slidePhase7 = new SlidePhase("UNSELECT_ASYNC", 6);
        UNSELECT_ASYNC = slidePhase7;
        SlidePhase slidePhase8 = new SlidePhase("UNBIND", 7);
        UNBIND = slidePhase8;
        SlidePhase slidePhase9 = new SlidePhase("CONFLICT", 8);
        CONFLICT = slidePhase9;
        SlidePhase slidePhase10 = new SlidePhase("VISIBILITY", 9);
        VISIBILITY = slidePhase10;
        SlidePhase[] slidePhaseArr = {slidePhase, slidePhase2, slidePhase3, slidePhase4, slidePhase5, slidePhase6, slidePhase7, slidePhase8, slidePhase9, slidePhase10};
        $VALUES = slidePhaseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slidePhaseArr);
    }

    public static SlidePhase valueOf(String str) {
        return (SlidePhase) Enum.valueOf(SlidePhase.class, str);
    }

    public SlidePhase(String str, int i) {
    }
}
