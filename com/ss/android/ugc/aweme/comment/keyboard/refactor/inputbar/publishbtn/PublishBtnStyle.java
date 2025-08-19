package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class PublishBtnStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishBtnStyle[] $VALUES;
    public static final PublishBtnStyle BELOW_EDITOR_STYLE;
    public static final PublishBtnStyle EVALUATION_TOP_RIGHT_STYLE;
    public static final PublishBtnStyle EVALUATION_WIDER_STYLE;
    public static final PublishBtnStyle INITIAL_STYLE;
    public static final PublishBtnStyle LANDSCAPE_STYLE;
    public static final PublishBtnStyle RIGHT_STYLE;

    public static EnumEntries<PublishBtnStyle> getEntries() {
        return $ENTRIES;
    }

    public static PublishBtnStyle[] values() {
        return (PublishBtnStyle[]) $VALUES.clone();
    }

    static {
        PublishBtnStyle publishBtnStyle = new PublishBtnStyle("INITIAL_STYLE", 0);
        INITIAL_STYLE = publishBtnStyle;
        PublishBtnStyle publishBtnStyle2 = new PublishBtnStyle("LANDSCAPE_STYLE", 1);
        LANDSCAPE_STYLE = publishBtnStyle2;
        PublishBtnStyle publishBtnStyle3 = new PublishBtnStyle("BELOW_EDITOR_STYLE", 2);
        BELOW_EDITOR_STYLE = publishBtnStyle3;
        PublishBtnStyle publishBtnStyle4 = new PublishBtnStyle("RIGHT_STYLE", 3);
        RIGHT_STYLE = publishBtnStyle4;
        PublishBtnStyle publishBtnStyle5 = new PublishBtnStyle("EVALUATION_WIDER_STYLE", 4);
        EVALUATION_WIDER_STYLE = publishBtnStyle5;
        PublishBtnStyle publishBtnStyle6 = new PublishBtnStyle("EVALUATION_TOP_RIGHT_STYLE", 5);
        EVALUATION_TOP_RIGHT_STYLE = publishBtnStyle6;
        PublishBtnStyle[] publishBtnStyleArr = {publishBtnStyle, publishBtnStyle2, publishBtnStyle3, publishBtnStyle4, publishBtnStyle5, publishBtnStyle6};
        $VALUES = publishBtnStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishBtnStyleArr);
    }

    public static PublishBtnStyle valueOf(String str) {
        return (PublishBtnStyle) Enum.valueOf(PublishBtnStyle.class, str);
    }

    public PublishBtnStyle(String str, int i) {
    }
}
