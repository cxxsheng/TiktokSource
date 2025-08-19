package com.ss.android.ugc.aweme.familiar;

import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class BtnAction implements Serializable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnAction[] $VALUES;
    public static final BtnAction GO_NEXT;
    public static final BtnAction PUBLISH_SCHOOL_CIRCLE;
    public static final BtnAction PUBLISH_STORY;
    public static final BtnAction PUBLISH_WITHOUT_GO_NEXT;
    public static final BtnAction SAVE_DRAFT;
    public static final BtnAction SAVE_LOCAL;
    public static final BtnAction SHARE;

    public static EnumEntries<BtnAction> getEntries() {
        return $ENTRIES;
    }

    public static BtnAction[] values() {
        return (BtnAction[]) $VALUES.clone();
    }

    static {
        BtnAction btnAction = new BtnAction("GO_NEXT", 0);
        GO_NEXT = btnAction;
        BtnAction btnAction2 = new BtnAction("PUBLISH_WITHOUT_GO_NEXT", 1);
        PUBLISH_WITHOUT_GO_NEXT = btnAction2;
        BtnAction btnAction3 = new BtnAction("PUBLISH_STORY", 2);
        PUBLISH_STORY = btnAction3;
        BtnAction btnAction4 = new BtnAction("SAVE_LOCAL", 3);
        SAVE_LOCAL = btnAction4;
        BtnAction btnAction5 = new BtnAction("SAVE_DRAFT", 4);
        SAVE_DRAFT = btnAction5;
        BtnAction btnAction6 = new BtnAction("SHARE", 5);
        SHARE = btnAction6;
        BtnAction btnAction7 = new BtnAction("PUBLISH_SCHOOL_CIRCLE", 6);
        PUBLISH_SCHOOL_CIRCLE = btnAction7;
        BtnAction[] btnActionArr = {btnAction, btnAction2, btnAction3, btnAction4, btnAction5, btnAction6, btnAction7};
        $VALUES = btnActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnActionArr);
    }

    public static BtnAction valueOf(String str) {
        return (BtnAction) Enum.valueOf(BtnAction.class, str);
    }

    public BtnAction(String str, int i) {
    }
}
