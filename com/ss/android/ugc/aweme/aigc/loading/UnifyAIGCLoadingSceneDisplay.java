package com.ss.android.ugc.aweme.aigc.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class UnifyAIGCLoadingSceneDisplay {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnifyAIGCLoadingSceneDisplay[] $VALUES;
    public static final UnifyAIGCLoadingSceneDisplay PROP;
    public static final UnifyAIGCLoadingSceneDisplay TEMPLATE;
    public final String value;

    public static EnumEntries<UnifyAIGCLoadingSceneDisplay> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UnifyAIGCLoadingSceneDisplay[] values() {
        return (UnifyAIGCLoadingSceneDisplay[]) $VALUES.clone();
    }

    static {
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = new UnifyAIGCLoadingSceneDisplay("PROP", 0, "prop");
        PROP = unifyAIGCLoadingSceneDisplay;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay2 = new UnifyAIGCLoadingSceneDisplay("TEMPLATE", 1, "template");
        TEMPLATE = unifyAIGCLoadingSceneDisplay2;
        UnifyAIGCLoadingSceneDisplay[] unifyAIGCLoadingSceneDisplayArr = {unifyAIGCLoadingSceneDisplay, unifyAIGCLoadingSceneDisplay2};
        $VALUES = unifyAIGCLoadingSceneDisplayArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unifyAIGCLoadingSceneDisplayArr);
    }

    public static UnifyAIGCLoadingSceneDisplay valueOf(String str) {
        return (UnifyAIGCLoadingSceneDisplay) Enum.valueOf(UnifyAIGCLoadingSceneDisplay.class, str);
    }

    public UnifyAIGCLoadingSceneDisplay(String str, int i, String str2) {
        this.value = str2;
    }
}
