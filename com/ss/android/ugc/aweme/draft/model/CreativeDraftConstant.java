package com.ss.android.ugc.aweme.draft.model;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes2.dex */
public final class CreativeDraftConstant {
    public static final List<Integer> DRAFT_TO_EDIT_FROM_UNVISIBLE_DRAFT_LIST;

    @JvmStatic
    public static final String getEnterEditMethod(int i) {
        if (i == 0) {
            return "click_draft_entrance";
        }
        if (i == 1) {
            return "poi_continue_rate";
        }
        if (i == 2) {
            return "click_popup";
        }
        if (i == 3 || i == 4) {
            return "click_draft_entrance";
        }
        if (i == 5) {
            return "re_edit";
        }
        if (i == 14) {
            return "click_aigc_inner_push";
        }
        if (i == 15) {
            return "click_aigc_feed_restore";
        }
        if (i == 22) {
            return "click_social_text_restore";
        }
        switch (i) {
            case 7:
                return "click_draft_remind";
            case 8:
                return "save_edit";
            case 9:
                return "re_edit_after_delete";
            case 10:
                return "click_draft_push";
            default:
                return "";
        }
    }

    static {
        new CreativeDraftConstant();
        DRAFT_TO_EDIT_FROM_UNVISIBLE_DRAFT_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 8, 9, 19});
    }
}
