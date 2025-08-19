package com.ss.android.ugc.aweme.social.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ComposerTarget {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComposerTarget[] $VALUES;
    public static final ComposerTarget EDIT_PAGE;
    public static final ComposerTarget PUBLISH_PAGE;
    public final String uniqueName;

    public static EnumEntries<ComposerTarget> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public static ComposerTarget[] values() {
        return (ComposerTarget[]) $VALUES.clone();
    }

    static {
        ComposerTarget composerTarget = new ComposerTarget("EDIT_PAGE", 0, "edit_page");
        EDIT_PAGE = composerTarget;
        ComposerTarget composerTarget2 = new ComposerTarget("PUBLISH_PAGE", 1, "publish_page");
        PUBLISH_PAGE = composerTarget2;
        ComposerTarget[] composerTargetArr = {composerTarget, composerTarget2};
        $VALUES = composerTargetArr;
        $ENTRIES = EnumEntriesKt.enumEntries(composerTargetArr);
    }

    public static ComposerTarget valueOf(String str) {
        return (ComposerTarget) Enum.valueOf(ComposerTarget.class, str);
    }

    public ComposerTarget(String str, int i, String str2) {
        this.uniqueName = str2;
    }
}
