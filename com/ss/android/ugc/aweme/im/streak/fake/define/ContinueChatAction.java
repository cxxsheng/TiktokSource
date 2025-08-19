package com.ss.android.ugc.aweme.im.streak.fake.define;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ContinueChatAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContinueChatAction[] $VALUES;
    public static final ContinueChatAction PLUS_DAYS;
    public final Integer value;

    public static EnumEntries<ContinueChatAction> getEntries() {
        return $ENTRIES;
    }

    public final Integer getValue() {
        return this.value;
    }

    public static ContinueChatAction[] values() {
        return (ContinueChatAction[]) $VALUES.clone();
    }

    static {
        ContinueChatAction continueChatAction = new ContinueChatAction(1);
        PLUS_DAYS = continueChatAction;
        ContinueChatAction[] continueChatActionArr = {continueChatAction};
        $VALUES = continueChatActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(continueChatActionArr);
    }

    public ContinueChatAction(Integer num) {
        this.value = num;
    }

    public static ContinueChatAction valueOf(String str) {
        return (ContinueChatAction) Enum.valueOf(ContinueChatAction.class, str);
    }
}
