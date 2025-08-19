package com.bytedance.android.xr.event;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrBizType[] $VALUES;
    public static final XrBizType KEFU;
    public static final XrBizType KEFU_2;
    public static final XrBizType NORMAL;
    public static final XrBizType XIAOAN;
    public final String value;

    public static EnumEntries<XrBizType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrBizType[] values() {
        return (XrBizType[]) $VALUES.clone();
    }

    static {
        XrBizType xrBizType = new XrBizType("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = xrBizType;
        XrBizType xrBizType2 = new XrBizType("KEFU", 1, "kefu");
        KEFU = xrBizType2;
        XrBizType xrBizType3 = new XrBizType("KEFU_2", 2, "kefu_2");
        KEFU_2 = xrBizType3;
        XrBizType xrBizType4 = new XrBizType("XIAOAN", 3, "xiaoan");
        XIAOAN = xrBizType4;
        XrBizType[] xrBizTypeArr = {xrBizType, xrBizType2, xrBizType3, xrBizType4};
        $VALUES = xrBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrBizTypeArr);
    }

    public static XrBizType valueOf(String str) {
        return (XrBizType) Enum.valueOf(XrBizType.class, str);
    }

    public XrBizType(String str, int i, String str2) {
        this.value = str2;
    }
}
