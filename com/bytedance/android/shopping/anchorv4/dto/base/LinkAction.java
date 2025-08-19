package com.bytedance.android.shopping.anchorv4.dto.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LinkAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkAction[] $VALUES;
    public static final LinkAction ACTION_SCHEMA;
    public static final LinkAction ACTION_SPECIAL;
    public final Integer action;

    public static EnumEntries<LinkAction> getEntries() {
        return $ENTRIES;
    }

    public final Integer getAction() {
        return this.action;
    }

    public static LinkAction[] values() {
        return (LinkAction[]) $VALUES.clone();
    }

    static {
        LinkAction linkAction = new LinkAction(0, 0, "ACTION_SCHEMA");
        ACTION_SCHEMA = linkAction;
        LinkAction linkAction2 = new LinkAction(1, 1, "ACTION_SPECIAL");
        ACTION_SPECIAL = linkAction2;
        LinkAction[] linkActionArr = {linkAction, linkAction2};
        $VALUES = linkActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkActionArr);
    }

    public static LinkAction valueOf(String str) {
        return (LinkAction) Enum.valueOf(LinkAction.class, str);
    }

    public LinkAction(int i, Integer num, String str) {
        this.action = num;
    }
}
