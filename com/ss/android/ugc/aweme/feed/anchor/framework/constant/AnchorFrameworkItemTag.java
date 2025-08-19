package com.ss.android.ugc.aweme.feed.anchor.framework.constant;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class AnchorFrameworkItemTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorFrameworkItemTag[] $VALUES;
    public static final AnchorFrameworkItemTag Desc;
    public static final AnchorFrameworkItemTag FuncDesc;
    public static final AnchorFrameworkItemTag Icon;
    public static final AnchorFrameworkItemTag SubDesc;
    public static final AnchorFrameworkItemTag Suffix;
    public static final AnchorFrameworkItemTag Title;
    public final String itemName;

    public static EnumEntries<AnchorFrameworkItemTag> getEntries() {
        return $ENTRIES;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public static AnchorFrameworkItemTag[] values() {
        return (AnchorFrameworkItemTag[]) $VALUES.clone();
    }

    static {
        AnchorFrameworkItemTag anchorFrameworkItemTag = new AnchorFrameworkItemTag("Icon", 0, "icon");
        Icon = anchorFrameworkItemTag;
        AnchorFrameworkItemTag anchorFrameworkItemTag2 = new AnchorFrameworkItemTag("Title", 1, MiPushMessage.KEY_TITLE);
        Title = anchorFrameworkItemTag2;
        AnchorFrameworkItemTag anchorFrameworkItemTag3 = new AnchorFrameworkItemTag("Desc", 2, "desc");
        Desc = anchorFrameworkItemTag3;
        AnchorFrameworkItemTag anchorFrameworkItemTag4 = new AnchorFrameworkItemTag("SubDesc", 3, "sub_desc");
        SubDesc = anchorFrameworkItemTag4;
        AnchorFrameworkItemTag anchorFrameworkItemTag5 = new AnchorFrameworkItemTag("Suffix", 4, "suffix");
        Suffix = anchorFrameworkItemTag5;
        AnchorFrameworkItemTag anchorFrameworkItemTag6 = new AnchorFrameworkItemTag("FuncDesc", 5, "fuc_desc");
        FuncDesc = anchorFrameworkItemTag6;
        AnchorFrameworkItemTag[] anchorFrameworkItemTagArr = {anchorFrameworkItemTag, anchorFrameworkItemTag2, anchorFrameworkItemTag3, anchorFrameworkItemTag4, anchorFrameworkItemTag5, anchorFrameworkItemTag6};
        $VALUES = anchorFrameworkItemTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorFrameworkItemTagArr);
    }

    public static AnchorFrameworkItemTag valueOf(String str) {
        return (AnchorFrameworkItemTag) Enum.valueOf(AnchorFrameworkItemTag.class, str);
    }

    public AnchorFrameworkItemTag(String str, int i, String str2) {
        this.itemName = str2;
    }
}
