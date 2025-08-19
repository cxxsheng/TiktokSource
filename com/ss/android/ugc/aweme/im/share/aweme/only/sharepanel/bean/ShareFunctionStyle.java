package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ShareFunctionStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareFunctionStyle[] $VALUES;
    public static final ShareFunctionStyle COLORFUL;
    public static final ShareFunctionStyle COLORFUL_REVERSE;
    public static final ShareFunctionStyle FILLED;
    public static final ShareFunctionStyle LOCAL_ICON;
    public static final ShareFunctionStyle ONLINE_ICON;
    public static final ShareFunctionStyle OUTLINE;

    public static EnumEntries<ShareFunctionStyle> getEntries() {
        return $ENTRIES;
    }

    public static ShareFunctionStyle[] values() {
        return (ShareFunctionStyle[]) $VALUES.clone();
    }

    static {
        ShareFunctionStyle shareFunctionStyle = new ShareFunctionStyle("FILLED", 0);
        FILLED = shareFunctionStyle;
        ShareFunctionStyle shareFunctionStyle2 = new ShareFunctionStyle("OUTLINE", 1);
        OUTLINE = shareFunctionStyle2;
        ShareFunctionStyle shareFunctionStyle3 = new ShareFunctionStyle("COLORFUL", 2);
        COLORFUL = shareFunctionStyle3;
        ShareFunctionStyle shareFunctionStyle4 = new ShareFunctionStyle("COLORFUL_REVERSE", 3);
        COLORFUL_REVERSE = shareFunctionStyle4;
        ShareFunctionStyle shareFunctionStyle5 = new ShareFunctionStyle("LOCAL_ICON", 4);
        LOCAL_ICON = shareFunctionStyle5;
        ShareFunctionStyle shareFunctionStyle6 = new ShareFunctionStyle("ONLINE_ICON", 5);
        ONLINE_ICON = shareFunctionStyle6;
        ShareFunctionStyle[] shareFunctionStyleArr = {shareFunctionStyle, shareFunctionStyle2, shareFunctionStyle3, shareFunctionStyle4, shareFunctionStyle5, shareFunctionStyle6};
        $VALUES = shareFunctionStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareFunctionStyleArr);
    }

    public static ShareFunctionStyle valueOf(String str) {
        return (ShareFunctionStyle) Enum.valueOf(ShareFunctionStyle.class, str);
    }

    public ShareFunctionStyle(String str, int i) {
    }
}
