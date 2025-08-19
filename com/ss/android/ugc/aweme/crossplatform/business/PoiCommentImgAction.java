package com.ss.android.ugc.aweme.crossplatform.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class PoiCommentImgAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiCommentImgAction[] $VALUES;
    public static final PoiCommentImgAction ACTION_EDIT_COMMENT_POST_CARD;
    public static final PoiCommentImgAction ACTION_IMAGE_PREVIEW;
    public static final PoiCommentImgAction ACTION_UPLOAD_FILE;

    public static EnumEntries<PoiCommentImgAction> getEntries() {
        return $ENTRIES;
    }

    public static PoiCommentImgAction[] values() {
        return (PoiCommentImgAction[]) $VALUES.clone();
    }

    static {
        PoiCommentImgAction poiCommentImgAction = new PoiCommentImgAction("ACTION_IMAGE_PREVIEW", 0);
        ACTION_IMAGE_PREVIEW = poiCommentImgAction;
        PoiCommentImgAction poiCommentImgAction2 = new PoiCommentImgAction("ACTION_EDIT_COMMENT_POST_CARD", 1);
        ACTION_EDIT_COMMENT_POST_CARD = poiCommentImgAction2;
        PoiCommentImgAction poiCommentImgAction3 = new PoiCommentImgAction("ACTION_UPLOAD_FILE", 2);
        ACTION_UPLOAD_FILE = poiCommentImgAction3;
        PoiCommentImgAction[] poiCommentImgActionArr = {poiCommentImgAction, poiCommentImgAction2, poiCommentImgAction3};
        $VALUES = poiCommentImgActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiCommentImgActionArr);
    }

    public static PoiCommentImgAction valueOf(String str) {
        return (PoiCommentImgAction) Enum.valueOf(PoiCommentImgAction.class, str);
    }

    public PoiCommentImgAction(String str, int i) {
    }
}
