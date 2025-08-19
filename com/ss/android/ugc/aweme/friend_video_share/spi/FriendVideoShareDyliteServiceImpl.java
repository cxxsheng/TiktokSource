package com.ss.android.ugc.aweme.friend_video_share.spi;

import X.C995503o6;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friend_video_share.app_log.FriendVideoShareAppLog;
import com.ss.android.ugc.aweme.friend_video_share.vm.FriendVideoShareVM;
import com.ss.android.ugc.aweme.goldbooster_api.friend_video_share.IFriendVideoShareService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes12.dex */
public final class FriendVideoShareDyliteServiceImpl implements IFriendVideoShareService {
    public boolean isInFriendVideoShareFeed(String str) {
        return Intrinsics.areEqual("share_friend_inner_feed", str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.friend_video_share.IFriendVideoShareService
    public boolean isFriendVideoShareFeedSchema(String str) {
        if (str != null && str.length() != 0) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/lite_friend_video_share/", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://aweme/lite_friend_video_share/", false, 2, null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void openSharePanel(Activity activity, Aweme aweme) {
        if (activity == null && (activity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            activity = ActivityStack.getTopActivity();
        }
        FriendVideoShareVM friendVideoShareVMLIZ = C995503o6.LIZ(activity);
        if (friendVideoShareVMLIZ != null) {
            friendVideoShareVMLIZ.al1(aweme, FriendVideoShareAppLog.ShareButton.SHARE);
        }
    }
}
