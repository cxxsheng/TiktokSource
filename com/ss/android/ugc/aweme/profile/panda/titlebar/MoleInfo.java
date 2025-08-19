package com.ss.android.ugc.aweme.profile.panda.titlebar;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class MoleInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MoleInfo[] $VALUES;
    public static final MoleInfo ADD_FRIEND;
    public static final MoleInfo BACK_BTN;
    public static final MoleInfo CLOSE_BTN;
    public static final MoleInfo EDIT_PROFILE;
    public static final MoleInfo ENTER_PROFILE_BTN;
    public static final MoleInfo FANS_SHAKE;
    public static final MoleInfo FOLLOW_CHAT;
    public static final MoleInfo MORE_BTN;
    public static final MoleInfo QUICK_TOP;
    public static final MoleInfo SEARCH_BTN;
    public static final MoleInfo SET_COVER;
    public static final MoleInfo SWITCH_ACCOUNT;
    public static final MoleInfo TEEN_MODE;
    public static final MoleInfo TITLE;
    public static final MoleInfo VISITOR_ENTRANCE;
    public final MoleArea area;
    public final MoleFloor floor;
    public final int priorityX;
    public final int priorityY;
    public final String tag;

    public static EnumEntries<MoleInfo> getEntries() {
        return $ENTRIES;
    }

    public final MoleArea getArea() {
        return this.area;
    }

    public final MoleFloor getFloor() {
        return this.floor;
    }

    public final int getPriorityX() {
        return this.priorityX;
    }

    public final int getPriorityY() {
        return this.priorityY;
    }

    public final String getTag() {
        return this.tag;
    }

    public static MoleInfo[] values() {
        return (MoleInfo[]) $VALUES.clone();
    }

    static {
        MoleArea moleArea = MoleArea.LEFT;
        MoleFloor moleFloor = MoleFloor.STABLE_FLOOR;
        MoleInfo moleInfo = new MoleInfo("BACK_BTN", 0, moleArea, moleFloor, 100, 100, "back_btn");
        BACK_BTN = moleInfo;
        MoleInfo moleInfo2 = new MoleInfo("ENTER_PROFILE_BTN", 1, moleArea, moleFloor, 300, CameraPositionSearchWaitTime.DEFAULT, "enter_profile_btn");
        ENTER_PROFILE_BTN = moleInfo2;
        MoleFloor moleFloor2 = MoleFloor.FIRST_FLOOR;
        MoleInfo moleInfo3 = new MoleInfo("ADD_FRIEND", 2, moleArea, moleFloor2, CameraPositionSearchWaitTime.DEFAULT, 300, "add_friend");
        ADD_FRIEND = moleInfo3;
        MoleInfo moleInfo4 = new MoleInfo("EDIT_PROFILE", 3, moleArea, moleFloor2, CameraPositionSearchWaitTime.DEFAULT, 300, "edit_profile");
        EDIT_PROFILE = moleInfo4;
        MoleInfo moleInfo5 = new MoleInfo("SET_COVER", 4, moleArea, moleFloor2, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, "set_cover");
        SET_COVER = moleInfo5;
        MoleInfo moleInfo6 = new MoleInfo("SWITCH_ACCOUNT", 5, moleArea, moleFloor2, CameraPositionSearchWaitTime.DEFAULT, 100, "switch_account");
        SWITCH_ACCOUNT = moleInfo6;
        MoleInfo moleInfo7 = new MoleInfo("TEEN_MODE", 6, moleArea, moleFloor2, 300, 100, "teen_mode");
        TEEN_MODE = moleInfo7;
        MoleFloor moleFloor3 = MoleFloor.SECOND_FLOOR;
        MoleInfo moleInfo8 = new MoleInfo("FOLLOW_CHAT", 7, moleArea, moleFloor3, 100, 100, "follow_chat");
        FOLLOW_CHAT = moleInfo8;
        MoleInfo moleInfo9 = new MoleInfo("TITLE", 8, MoleArea.MIDDLE, moleFloor3, 100, 100, MiPushMessage.KEY_TITLE);
        TITLE = moleInfo9;
        MoleArea moleArea2 = MoleArea.RIGHT;
        MoleInfo moleInfo10 = new MoleInfo("CLOSE_BTN", 9, moleArea2, moleFloor, 90, 100, "close_btn");
        CLOSE_BTN = moleInfo10;
        MoleInfo moleInfo11 = new MoleInfo("MORE_BTN", 10, moleArea2, moleFloor, 100, 100, "more_btn");
        MORE_BTN = moleInfo11;
        MoleInfo moleInfo12 = new MoleInfo("SEARCH_BTN", 11, moleArea2, moleFloor, CameraPositionSearchWaitTime.DEFAULT, 100, "search_btn");
        SEARCH_BTN = moleInfo12;
        MoleInfo moleInfo13 = new MoleInfo("VISITOR_ENTRANCE", 12, moleArea2, moleFloor2, 300, 100, "visitor_entrance");
        VISITOR_ENTRANCE = moleInfo13;
        MoleInfo moleInfo14 = new MoleInfo("FANS_SHAKE", 13, moleArea2, moleFloor2, 400, 100, "fans_shake");
        FANS_SHAKE = moleInfo14;
        MoleInfo moleInfo15 = new MoleInfo("QUICK_TOP", 14, moleArea2, moleFloor3, 100, 100, "quick_top");
        QUICK_TOP = moleInfo15;
        MoleInfo[] moleInfoArr = {moleInfo, moleInfo2, moleInfo3, moleInfo4, moleInfo5, moleInfo6, moleInfo7, moleInfo8, moleInfo9, moleInfo10, moleInfo11, moleInfo12, moleInfo13, moleInfo14, moleInfo15};
        $VALUES = moleInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(moleInfoArr);
    }

    public static MoleInfo valueOf(String str) {
        return (MoleInfo) Enum.valueOf(MoleInfo.class, str);
    }

    public MoleInfo(String str, int i, MoleArea moleArea, MoleFloor moleFloor, int i2, int i3, String str2) {
        this.area = moleArea;
        this.floor = moleFloor;
        this.priorityX = i2;
        this.priorityY = i3;
        this.tag = str2;
    }
}
