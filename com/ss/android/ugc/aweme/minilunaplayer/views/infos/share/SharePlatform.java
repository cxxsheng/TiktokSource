package com.ss.android.ugc.aweme.minilunaplayer.views.infos.share;

import X.C1087430eIM;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class SharePlatform {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePlatform[] $VALUES;
    public static final SharePlatform AddWechatFriend;
    public static final C1087430eIM Companion;
    public static final SharePlatform CreateGroup;
    public static final SharePlatform Dislike;
    public static final SharePlatform Feedback;
    public static final SharePlatform FriendAvatar;
    public static final SharePlatform MoreFriend;
    public static final SharePlatform PrivateMessage;
    public static final SharePlatform Report;
    public static final SharePlatform ShareDaily;
    public final String channelKey;
    public final String teaName;

    public static EnumEntries<SharePlatform> getEntries() {
        return $ENTRIES;
    }

    public final String getChannelKey() {
        return this.channelKey;
    }

    public final String getTeaName() {
        return this.teaName;
    }

    public static SharePlatform[] values() {
        return (SharePlatform[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0eIM] */
    static {
        SharePlatform sharePlatform = new SharePlatform("FriendAvatar", 0, "friend_avatar", "im_friend");
        FriendAvatar = sharePlatform;
        SharePlatform sharePlatform2 = new SharePlatform("ShareDaily", 1, "share_daily", "luna_share_to_daily");
        ShareDaily = sharePlatform2;
        SharePlatform sharePlatform3 = new SharePlatform("Report", 2, "report", "luna_report");
        Report = sharePlatform3;
        SharePlatform sharePlatform4 = new SharePlatform("PrivateMessage", 3, "private_message", "chat_merge");
        PrivateMessage = sharePlatform4;
        SharePlatform sharePlatform5 = new SharePlatform("CreateGroup", 4, "create_group", "luna_create_group");
        CreateGroup = sharePlatform5;
        SharePlatform sharePlatform6 = new SharePlatform("Dislike", 5, "dislike", "luna_dislike");
        Dislike = sharePlatform6;
        SharePlatform sharePlatform7 = new SharePlatform("Feedback", 6, "feedback", "luna_feedback");
        Feedback = sharePlatform7;
        SharePlatform sharePlatform8 = new SharePlatform("AddWechatFriend", 7, "add_wechat_friend", "add_wechat_friends");
        AddWechatFriend = sharePlatform8;
        SharePlatform sharePlatform9 = new SharePlatform("MoreFriend", 8, "more_friend", "im_friend_more");
        MoreFriend = sharePlatform9;
        SharePlatform[] sharePlatformArr = {sharePlatform, sharePlatform2, sharePlatform3, sharePlatform4, sharePlatform5, sharePlatform6, sharePlatform7, sharePlatform8, sharePlatform9};
        $VALUES = sharePlatformArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePlatformArr);
        Companion = new Object() { // from class: X.0eIM
        };
    }

    public static SharePlatform valueOf(String str) {
        return (SharePlatform) Enum.valueOf(SharePlatform.class, str);
    }

    public SharePlatform(String str, int i, String str2, String str3) {
        this.teaName = str2;
        this.channelKey = str3;
    }
}
