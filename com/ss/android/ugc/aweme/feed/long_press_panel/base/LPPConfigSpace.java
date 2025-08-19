package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.InterfaceC841560Wt5;
import com.coremedia.iso.boxes.AuthorBox;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LPPConfigSpace implements InterfaceC841560Wt5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPConfigSpace[] $VALUES;
    public static final LPPConfigSpace PRIORITY_BLOCK_AUTHOR;
    public static final LPPConfigSpace PRIORITY_BLOCK_POST;
    public static final LPPConfigSpace PRIORITY_BUBBLE_SWITCH;
    public static final LPPConfigSpace PRIORITY_CANCEL_FOLLOW;
    public static final LPPConfigSpace PRIORITY_CONFIG_AUTHORITY;
    public static final LPPConfigSpace PRIORITY_DEBUG_CLEAR_CACHED;
    public static final LPPConfigSpace PRIORITY_DEBUG_TOOL;
    public static final LPPConfigSpace PRIORITY_FOLLOW_DISLIKELIFEGOODCARD;
    public static final LPPConfigSpace PRIORITY_FOLLOW_NOTSEELIFEGOODCARD;
    public static final LPPConfigSpace PRIORITY_IGNORE_COLLECT;
    public static final LPPConfigSpace PRIORITY_REMOVE_FRIEND;
    public static final LPPConfigSpace PRIORITY_SPECIAL_FOLLOW;
    public int priority;
    public final String token;

    public static EnumEntries<LPPConfigSpace> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getToken() {
        return this.token;
    }

    public static LPPConfigSpace[] values() {
        return (LPPConfigSpace[]) $VALUES.clone();
    }

    static {
        LPPConfigSpace lPPConfigSpace = new LPPConfigSpace("PRIORITY_SPECIAL_FOLLOW", 0, MessageConstant.MessageType.MESSAGE_ALARM, "special_follow");
        PRIORITY_SPECIAL_FOLLOW = lPPConfigSpace;
        LPPConfigSpace lPPConfigSpace2 = new LPPConfigSpace("PRIORITY_BLOCK_AUTHOR", 1, ReportExperiment.REPORT_RANDOM_MAX, "block");
        PRIORITY_BLOCK_AUTHOR = lPPConfigSpace2;
        LPPConfigSpace lPPConfigSpace3 = new LPPConfigSpace("PRIORITY_IGNORE_COLLECT", 2, 3800, "dislike_collect");
        PRIORITY_IGNORE_COLLECT = lPPConfigSpace3;
        LPPConfigSpace lPPConfigSpace4 = new LPPConfigSpace("PRIORITY_FOLLOW_DISLIKELIFEGOODCARD", 3, 3760, "follow_dislikelifegoodcard");
        PRIORITY_FOLLOW_DISLIKELIFEGOODCARD = lPPConfigSpace4;
        LPPConfigSpace lPPConfigSpace5 = new LPPConfigSpace("PRIORITY_FOLLOW_NOTSEELIFEGOODCARD", 4, 3750, "follow_notseelifegoodcard");
        PRIORITY_FOLLOW_NOTSEELIFEGOODCARD = lPPConfigSpace5;
        LPPConfigSpace lPPConfigSpace6 = new LPPConfigSpace("PRIORITY_CANCEL_FOLLOW", 5, 3700, "unfollow");
        PRIORITY_CANCEL_FOLLOW = lPPConfigSpace6;
        LPPConfigSpace lPPConfigSpace7 = new LPPConfigSpace("PRIORITY_REMOVE_FRIEND", 6, 3600, "sever");
        PRIORITY_REMOVE_FRIEND = lPPConfigSpace7;
        LPPConfigSpace lPPConfigSpace8 = new LPPConfigSpace("PRIORITY_CONFIG_AUTHORITY", 7, 3500, AuthorBox.TYPE);
        PRIORITY_CONFIG_AUTHORITY = lPPConfigSpace8;
        LPPConfigSpace lPPConfigSpace9 = new LPPConfigSpace("PRIORITY_BUBBLE_SWITCH", 8, 3350, "bubble");
        PRIORITY_BUBBLE_SWITCH = lPPConfigSpace9;
        LPPConfigSpace lPPConfigSpace10 = new LPPConfigSpace("PRIORITY_BLOCK_POST", 9, 3340, "block_post");
        PRIORITY_BLOCK_POST = lPPConfigSpace10;
        LPPConfigSpace lPPConfigSpace11 = new LPPConfigSpace("PRIORITY_DEBUG_TOOL", 10, Integer.MIN_VALUE, "debug_tool");
        PRIORITY_DEBUG_TOOL = lPPConfigSpace11;
        LPPConfigSpace lPPConfigSpace12 = new LPPConfigSpace("PRIORITY_DEBUG_CLEAR_CACHED", 11, Integer.MIN_VALUE, "debug_clear_cached");
        PRIORITY_DEBUG_CLEAR_CACHED = lPPConfigSpace12;
        LPPConfigSpace[] lPPConfigSpaceArr = {lPPConfigSpace, lPPConfigSpace2, lPPConfigSpace3, lPPConfigSpace4, lPPConfigSpace5, lPPConfigSpace6, lPPConfigSpace7, lPPConfigSpace8, lPPConfigSpace9, lPPConfigSpace10, lPPConfigSpace11, lPPConfigSpace12};
        $VALUES = lPPConfigSpaceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPConfigSpaceArr);
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public static LPPConfigSpace valueOf(String str) {
        return (LPPConfigSpace) Enum.valueOf(LPPConfigSpace.class, str);
    }

    public LPPConfigSpace(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.token = str2;
    }
}
