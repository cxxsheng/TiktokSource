package com.ss.android.ugc.aweme.playable.feed.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

@SettingsKey("feed_playable_stuck_check_info")
/* loaded from: classes.dex */
public final class FeedPlayableStuckCheckInfo {
    public static final FeedPlayableStuckCheckInfo INSTANCE = new FeedPlayableStuckCheckInfo();

    @Group
    public static final PlayableStuckCheckInfo DEFAULT = new PlayableStuckCheckInfo(false, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);

    public final PlayableStuckCheckInfo getDEFAULT() {
        return DEFAULT;
    }

    public final PlayableStuckCheckInfo get() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            PlayableStuckCheckInfo playableStuckCheckInfo = DEFAULT;
            PlayableStuckCheckInfo playableStuckCheckInfo2 = (PlayableStuckCheckInfo) settingsManager.getValueSafely("feed_playable_stuck_check_info", PlayableStuckCheckInfo.class, playableStuckCheckInfo);
            if (playableStuckCheckInfo2 != null) {
                return playableStuckCheckInfo2;
            }
            return playableStuckCheckInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla5.f.set1.fee257", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
