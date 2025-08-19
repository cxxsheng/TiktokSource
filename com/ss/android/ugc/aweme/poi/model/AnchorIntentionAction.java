package com.ss.android.ugc.aweme.poi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class AnchorIntentionAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorIntentionAction[] $VALUES;
    public static final AnchorIntentionAction CloseComment;
    public static final AnchorIntentionAction CollectItem;
    public static final AnchorIntentionAction FocusOnAuthor;
    public static final AnchorIntentionAction Like;
    public static final AnchorIntentionAction ShareItem;
    public static final AnchorIntentionAction Unknown;
    public final int value;

    public static EnumEntries<AnchorIntentionAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorIntentionAction[] values() {
        return (AnchorIntentionAction[]) $VALUES.clone();
    }

    static {
        AnchorIntentionAction anchorIntentionAction = new AnchorIntentionAction("Unknown", 0, 0);
        Unknown = anchorIntentionAction;
        AnchorIntentionAction anchorIntentionAction2 = new AnchorIntentionAction("Like", 1, 1);
        Like = anchorIntentionAction2;
        AnchorIntentionAction anchorIntentionAction3 = new AnchorIntentionAction("CloseComment", 2, 2);
        CloseComment = anchorIntentionAction3;
        AnchorIntentionAction anchorIntentionAction4 = new AnchorIntentionAction("CollectItem", 3, 3);
        CollectItem = anchorIntentionAction4;
        AnchorIntentionAction anchorIntentionAction5 = new AnchorIntentionAction("ShareItem", 4, 4);
        ShareItem = anchorIntentionAction5;
        AnchorIntentionAction anchorIntentionAction6 = new AnchorIntentionAction("FocusOnAuthor", 5, 5);
        FocusOnAuthor = anchorIntentionAction6;
        AnchorIntentionAction[] anchorIntentionActionArr = {anchorIntentionAction, anchorIntentionAction2, anchorIntentionAction3, anchorIntentionAction4, anchorIntentionAction5, anchorIntentionAction6};
        $VALUES = anchorIntentionActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorIntentionActionArr);
    }

    public static AnchorIntentionAction valueOf(String str) {
        return (AnchorIntentionAction) Enum.valueOf(AnchorIntentionAction.class, str);
    }

    public AnchorIntentionAction(String str, int i, int i2) {
        this.value = i2;
    }
}
