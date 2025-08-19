package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

/* loaded from: classes24.dex */
public final class ConstantsExtKt {
    public static final String subtitleToSceneTitle(Integer num) {
        int subtype = FlashbackSubtype.ACTIVITY.getSubtype();
        if (num != null && num.intValue() == subtype) {
            return "activity";
        }
        int subtype2 = FlashbackSubtype.FLASHBACK.getSubtype();
        if (num != null && num.intValue() == subtype2) {
            return "flashback";
        }
        int subtype3 = FlashbackSubtype.LOCAL.getSubtype();
        if (num != null && num.intValue() == subtype3) {
            return "flashback";
        }
        int subtype4 = FlashbackSubtype.MONTH_RECALL.getSubtype();
        if (num != null && num.intValue() == subtype4) {
            return "last_month_recall";
        }
        int subtype5 = FlashbackSubtype.RANDOM_DAY.getSubtype();
        if (num != null && num.intValue() == subtype5) {
            return "random_day_recall";
        }
        int subtype6 = FlashbackSubtype.SPECIFIC_MEMORY.getSubtype();
        if (num == null || num.intValue() != subtype6) {
            return "flashback";
        }
        return "memories_recall";
    }
}
