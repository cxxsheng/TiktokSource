package com.ss.android.ugc.aweme.friend_video_share.app_log;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FriendVideoShareAppLog {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ShareButton {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareButton[] $VALUES;
        public static final ShareButton MAIN_BUTTON;
        public static final ShareButton SHARE;
        public final String btnName;

        public static EnumEntries<ShareButton> getEntries() {
            return $ENTRIES;
        }

        public final String getBtnName() {
            return this.btnName;
        }

        public static ShareButton[] values() {
            return (ShareButton[]) $VALUES.clone();
        }

        static {
            ShareButton shareButton = new ShareButton("MAIN_BUTTON", 0, "main_button");
            MAIN_BUTTON = shareButton;
            ShareButton shareButton2 = new ShareButton("SHARE", 1, "share");
            SHARE = shareButton2;
            ShareButton[] shareButtonArr = {shareButton, shareButton2};
            $VALUES = shareButtonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareButtonArr);
        }

        public static ShareButton valueOf(String str) {
            return (ShareButton) Enum.valueOf(ShareButton.class, str);
        }

        public ShareButton(String str, int i, String str2) {
            this.btnName = str2;
        }
    }

    public static void LIZ(ShareButton btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_name", "friend_video_share");
        eventMapBuilderNewBuilder.appendParam("button_name", btn.getBtnName());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_invite_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friend_video_share.app_log.FriendVideoShareAppLog", "com.ss.android.ugc.aweme.friend_video_share.app_log.FriendVideoShareAppLog", "mobFeedEntranceClick", "(Lcom/ss/android/ugc/aweme/friend_video_share/app_log/FriendVideoShareAppLog$ShareButton;)V", "0");
    }
}
