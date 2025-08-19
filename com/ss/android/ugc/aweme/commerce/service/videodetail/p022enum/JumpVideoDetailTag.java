package com.ss.android.ugc.aweme.commerce.service.videodetail.p022enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class JumpVideoDetailTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpVideoDetailTag[] $VALUES;
    public static final JumpVideoDetailTag EC_MALL_PIC;
    public static final JumpVideoDetailTag EC_SEARCH_PRODUCT;
    public final String tag;

    public static EnumEntries<JumpVideoDetailTag> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static JumpVideoDetailTag[] values() {
        return (JumpVideoDetailTag[]) $VALUES.clone();
    }

    static {
        JumpVideoDetailTag jumpVideoDetailTag = new JumpVideoDetailTag("EC_SEARCH_PRODUCT", 0, "ec_search_product");
        EC_SEARCH_PRODUCT = jumpVideoDetailTag;
        JumpVideoDetailTag jumpVideoDetailTag2 = new JumpVideoDetailTag("EC_MALL_PIC", 1, "ec_mall_pic");
        EC_MALL_PIC = jumpVideoDetailTag2;
        JumpVideoDetailTag[] jumpVideoDetailTagArr = {jumpVideoDetailTag, jumpVideoDetailTag2};
        $VALUES = jumpVideoDetailTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpVideoDetailTagArr);
    }

    public static JumpVideoDetailTag valueOf(String str) {
        return (JumpVideoDetailTag) Enum.valueOf(JumpVideoDetailTag.class, str);
    }

    public JumpVideoDetailTag(String str, int i, String str2) {
        this.tag = str2;
    }
}
