package com.ss.android.ugc.aweme.innerpush.manager.evade;

import android.app.Activity;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;

/* loaded from: classes44.dex */
public final class DefaultEvadeSceneMap extends EvadeSceneMap {
    @SceneKey("shake_a_shake")
    public final boolean iSShakeAShakePushShowing() {
        return PageUtil.INSTANCE.isShakeAShakePushShowing();
    }

    @SceneKey("chat_calling")
    public final boolean isInChatCalling() {
        return PageUtil.INSTANCE.isChatCalling();
    }

    @SceneKey("fans_detail")
    public final boolean isInFansDetail() {
        return PageUtil.INSTANCE.isInFansDetailActivity();
    }

    @SceneKey("notification_detail")
    public final boolean isInNotificationDetail() {
        return PageUtil.INSTANCE.isInNotificationDetailActivity();
    }

    @SceneKey("red_packet")
    public final boolean isInRedPacket() {
        return PageUtil.INSTANCE.isInRedPackActivity();
    }

    @SceneKey("shoot_publish")
    public final boolean isInShootPublish() {
        return PageUtil.INSTANCE.isInPublishPage();
    }

    @SceneKey("urge_update")
    public final boolean isInUrgeDetail() {
        return PageUtil.INSTANCE.isInUrgeDetailPage();
    }

    @SceneKey("im_room")
    public final boolean isInIMRoom() {
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (!iNotificationManagerLIZ.LJJJ(currentActivity, Boolean.FALSE) && !iNotificationManagerLIZ.LJJIIJZLJL()) {
            return false;
        }
        return true;
    }

    @SceneKey("im_tab")
    public final boolean isInIMTab() {
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        return NotificationManager.LIZ().LJII(currentActivity);
    }

    @SceneKey("live")
    public final boolean isInLive() {
        PageUtil pageUtil = PageUtil.INSTANCE;
        Activity currentActivity = pageUtil.getCurrentActivity();
        if (currentActivity == null || !pageUtil.isLivePlaying(currentActivity, false)) {
            return false;
        }
        return true;
    }

    @SceneKey("media_choose")
    public final boolean isInMediaChoose() {
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        if (currentActivity == null || !NotificationManager.LIZ().LJJIL(currentActivity)) {
            return false;
        }
        return true;
    }
}
