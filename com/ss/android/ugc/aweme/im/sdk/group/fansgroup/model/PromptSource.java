package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class PromptSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromptSource[] $VALUES;
    public static final PromptSource OTHER_FANS_GROUP;
    public static final PromptSource PRIVATE_CHAT;
    public final int source;

    public static EnumEntries<PromptSource> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public static PromptSource[] values() {
        return (PromptSource[]) $VALUES.clone();
    }

    static {
        PromptSource promptSource = new PromptSource("OTHER_FANS_GROUP", 0, 0);
        OTHER_FANS_GROUP = promptSource;
        PromptSource promptSource2 = new PromptSource("PRIVATE_CHAT", 1, 1);
        PRIVATE_CHAT = promptSource2;
        PromptSource[] promptSourceArr = {promptSource, promptSource2};
        $VALUES = promptSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promptSourceArr);
    }

    public static PromptSource valueOf(String str) {
        return (PromptSource) Enum.valueOf(PromptSource.class, str);
    }

    public PromptSource(String str, int i, int i2) {
        this.source = i2;
    }
}
