package com.ss.android.ugc.aweme.popview.pizza;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class PopViewCloseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopViewCloseType[] $VALUES;
    public static final PopViewCloseType BE_CLOSED;
    public static final PopViewCloseType CLICK_OUTSIDE_CLOSE;

    @Deprecated(message = "已废弃，产品不需要消费该参数，新增业务无需上报")
    public static final PopViewCloseType CLOSE_AFTER_CLICK_BTN;
    public static final PopViewCloseType CLOSE_BY_AUTO_DISMISS;
    public static final PopViewCloseType CLOSE_BY_CHANGE_PAGE;
    public static final PopViewCloseType CLOSE_BY_SYSTEM_BACK;

    @Deprecated(message = "已废弃，产品不需要消费该时机，新增业务无需上报")
    public static final PopViewCloseType CLOSE_BY_X_BTN;
    public static final PopViewCloseType KILL_APP;
    public static final PopViewCloseType PULL_DOWN;
    public final String type;

    public static EnumEntries<PopViewCloseType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PopViewCloseType[] values() {
        return (PopViewCloseType[]) $VALUES.clone();
    }

    static {
        PopViewCloseType popViewCloseType = new PopViewCloseType("CLOSE_BY_X_BTN", 0, ProfileManager.VERSION);
        CLOSE_BY_X_BTN = popViewCloseType;
        PopViewCloseType popViewCloseType2 = new PopViewCloseType("CLOSE_AFTER_CLICK_BTN", 1, "2");
        CLOSE_AFTER_CLICK_BTN = popViewCloseType2;
        PopViewCloseType popViewCloseType3 = new PopViewCloseType("CLICK_OUTSIDE_CLOSE", 2, "3");
        CLICK_OUTSIDE_CLOSE = popViewCloseType3;
        PopViewCloseType popViewCloseType4 = new PopViewCloseType("CLOSE_BY_SYSTEM_BACK", 3, "5");
        CLOSE_BY_SYSTEM_BACK = popViewCloseType4;
        PopViewCloseType popViewCloseType5 = new PopViewCloseType("CLOSE_BY_CHANGE_PAGE", 4, "6");
        CLOSE_BY_CHANGE_PAGE = popViewCloseType5;
        PopViewCloseType popViewCloseType6 = new PopViewCloseType("CLOSE_BY_AUTO_DISMISS", 5, "8");
        CLOSE_BY_AUTO_DISMISS = popViewCloseType6;
        PopViewCloseType popViewCloseType7 = new PopViewCloseType("KILL_APP", 6, GeckoXAdapter.DEFAULT_BUCKET_ID);
        KILL_APP = popViewCloseType7;
        PopViewCloseType popViewCloseType8 = new PopViewCloseType("PULL_DOWN", 7, "10");
        PULL_DOWN = popViewCloseType8;
        PopViewCloseType popViewCloseType9 = new PopViewCloseType("BE_CLOSED", 8, "11");
        BE_CLOSED = popViewCloseType9;
        PopViewCloseType[] popViewCloseTypeArr = {popViewCloseType, popViewCloseType2, popViewCloseType3, popViewCloseType4, popViewCloseType5, popViewCloseType6, popViewCloseType7, popViewCloseType8, popViewCloseType9};
        $VALUES = popViewCloseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popViewCloseTypeArr);
    }

    public static PopViewCloseType valueOf(String str) {
        return (PopViewCloseType) Enum.valueOf(PopViewCloseType.class, str);
    }

    public PopViewCloseType(String str, int i, String str2) {
        this.type = str2;
    }
}
