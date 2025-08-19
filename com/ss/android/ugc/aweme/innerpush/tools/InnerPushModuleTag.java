package com.ss.android.ugc.aweme.innerpush.tools;

import com.bytedance.im.core.utils.IIMModuleTag;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class InnerPushModuleTag implements IIMModuleTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InnerPushModuleTag[] $VALUES;
    public final String tag;
    public static final InnerPushModuleTag MILESTONE = new InnerPushModuleTag("MILESTONE", 0, "Push_Milestone");
    public static final InnerPushModuleTag PULL = new InnerPushModuleTag("PULL", 1, "Push_Pull");
    public static final InnerPushModuleTag EXIT = new InnerPushModuleTag("EXIT", 2, "Push_Exit");
    public static final InnerPushModuleTag SP = new InnerPushModuleTag("SP", 3, "Push_SP");
    public static final InnerPushModuleTag WINDOW = new InnerPushModuleTag("WINDOW", 4, "Push_Window");
    public static final InnerPushModuleTag GENERAL = new InnerPushModuleTag("GENERAL", 5, "Push_General");
    public static final InnerPushModuleTag TRIGGER = new InnerPushModuleTag("TRIGGER", 6, "Push_Trigger");
    public static final InnerPushModuleTag DURATION = new InnerPushModuleTag("DURATION", 7, "Push_Duration");
    public static final InnerPushModuleTag MOB = new InnerPushModuleTag("MOB", 8, "Push_Mob");
    public static final InnerPushModuleTag ERROR = new InnerPushModuleTag("ERROR", 9, "Push_Error");
    public static final InnerPushModuleTag DEFAULT = new InnerPushModuleTag("DEFAULT", 10, "Push");

    public static final /* synthetic */ InnerPushModuleTag[] $values() {
        return new InnerPushModuleTag[]{MILESTONE, PULL, EXIT, SP, WINDOW, GENERAL, TRIGGER, DURATION, MOB, ERROR, DEFAULT};
    }

    public static EnumEntries<InnerPushModuleTag> getEntries() {
        return $ENTRIES;
    }

    @Override // com.bytedance.im.core.utils.IIMModuleTag
    public String getTag() {
        return this.tag;
    }

    public static InnerPushModuleTag[] values() {
        return (InnerPushModuleTag[]) $VALUES.clone();
    }

    static {
        InnerPushModuleTag[] innerPushModuleTagArr$values = $values();
        $VALUES = innerPushModuleTagArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(innerPushModuleTagArr$values);
    }

    public static InnerPushModuleTag valueOf(String str) {
        return (InnerPushModuleTag) Enum.valueOf(InnerPushModuleTag.class, str);
    }

    public InnerPushModuleTag(String str, int i, String str2) {
        this.tag = str2;
    }
}
