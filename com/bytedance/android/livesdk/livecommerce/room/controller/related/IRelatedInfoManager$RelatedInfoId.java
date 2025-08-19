package com.bytedance.android.livesdk.livecommerce.room.controller.related;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class IRelatedInfoManager$RelatedInfoId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IRelatedInfoManager$RelatedInfoId[] $VALUES;
    public static final IRelatedInfoManager$RelatedInfoId SEARCH_HINT;
    public static final IRelatedInfoManager$RelatedInfoId SEARCH_PRODUCT_ID_LIST;
    public final String idStr;

    public static EnumEntries<IRelatedInfoManager$RelatedInfoId> getEntries() {
        return $ENTRIES;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public static IRelatedInfoManager$RelatedInfoId[] values() {
        return (IRelatedInfoManager$RelatedInfoId[]) $VALUES.clone();
    }

    static {
        IRelatedInfoManager$RelatedInfoId iRelatedInfoManager$RelatedInfoId = new IRelatedInfoManager$RelatedInfoId("SEARCH_PRODUCT_ID_LIST", 0, "search_product_id_list");
        SEARCH_PRODUCT_ID_LIST = iRelatedInfoManager$RelatedInfoId;
        IRelatedInfoManager$RelatedInfoId iRelatedInfoManager$RelatedInfoId2 = new IRelatedInfoManager$RelatedInfoId("SEARCH_HINT", 1, "search_hint");
        SEARCH_HINT = iRelatedInfoManager$RelatedInfoId2;
        IRelatedInfoManager$RelatedInfoId[] iRelatedInfoManager$RelatedInfoIdArr = {iRelatedInfoManager$RelatedInfoId, iRelatedInfoManager$RelatedInfoId2};
        $VALUES = iRelatedInfoManager$RelatedInfoIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iRelatedInfoManager$RelatedInfoIdArr);
    }

    public static IRelatedInfoManager$RelatedInfoId valueOf(String str) {
        return (IRelatedInfoManager$RelatedInfoId) Enum.valueOf(IRelatedInfoManager$RelatedInfoId.class, str);
    }

    public IRelatedInfoManager$RelatedInfoId(String str, int i, String str2) {
        this.idStr = str2;
    }
}
