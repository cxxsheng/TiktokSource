package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class ShareFunctionFontStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareFunctionFontStyle[] $VALUES;
    public static final ShareFunctionFontStyle NORMAL;
    public static final ShareFunctionFontStyle THREE_LINE;

    public static EnumEntries<ShareFunctionFontStyle> getEntries() {
        return $ENTRIES;
    }

    public static ShareFunctionFontStyle[] values() {
        return (ShareFunctionFontStyle[]) $VALUES.clone();
    }

    static {
        ShareFunctionFontStyle shareFunctionFontStyle = new ShareFunctionFontStyle("NORMAL", 0);
        NORMAL = shareFunctionFontStyle;
        ShareFunctionFontStyle shareFunctionFontStyle2 = new ShareFunctionFontStyle("THREE_LINE", 1);
        THREE_LINE = shareFunctionFontStyle2;
        ShareFunctionFontStyle[] shareFunctionFontStyleArr = {shareFunctionFontStyle, shareFunctionFontStyle2};
        $VALUES = shareFunctionFontStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareFunctionFontStyleArr);
    }

    public static ShareFunctionFontStyle valueOf(String str) {
        return (ShareFunctionFontStyle) Enum.valueOf(ShareFunctionFontStyle.class, str);
    }

    public ShareFunctionFontStyle(String str, int i) {
    }
}
