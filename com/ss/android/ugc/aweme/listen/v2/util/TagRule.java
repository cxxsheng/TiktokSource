package com.ss.android.ugc.aweme.listen.v2.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TagRule {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagRule[] $VALUES;
    public static final TagRule COLLECTED;
    public static final TagRule FOLLOWED;
    public static final TagRule PLAYED;

    public static EnumEntries<TagRule> getEntries() {
        return $ENTRIES;
    }

    public static TagRule[] values() {
        return (TagRule[]) $VALUES.clone();
    }

    static {
        TagRule tagRule = new TagRule("PLAYED", 0);
        PLAYED = tagRule;
        TagRule tagRule2 = new TagRule("COLLECTED", 1);
        COLLECTED = tagRule2;
        TagRule tagRule3 = new TagRule("FOLLOWED", 2);
        FOLLOWED = tagRule3;
        TagRule[] tagRuleArr = {tagRule, tagRule2, tagRule3};
        $VALUES = tagRuleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagRuleArr);
    }

    public static TagRule valueOf(String str) {
        return (TagRule) Enum.valueOf(TagRule.class, str);
    }

    public TagRule(String str, int i) {
    }
}
