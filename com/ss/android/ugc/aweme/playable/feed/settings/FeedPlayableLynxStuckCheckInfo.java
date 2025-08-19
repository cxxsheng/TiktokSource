package com.ss.android.ugc.aweme.playable.feed.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

@SettingsKey("feed_playable_lynx_stuck_blank_check_info")
/* loaded from: classes.dex */
public final class FeedPlayableLynxStuckCheckInfo {
    public static final FeedPlayableLynxStuckCheckInfo INSTANCE = new FeedPlayableLynxStuckCheckInfo();

    @Group
    public static final PlayableLynxStuckCheckInfo DEFAULT = new PlayableLynxStuckCheckInfo(true, 3000, false, true, 1000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);

    public final PlayableLynxStuckCheckInfo getDEFAULT() {
        return DEFAULT;
    }

    public final PlayableLynxStuckCheckInfo get() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            PlayableLynxStuckCheckInfo playableLynxStuckCheckInfo = DEFAULT;
            PlayableLynxStuckCheckInfo playableLynxStuckCheckInfo2 = (PlayableLynxStuckCheckInfo) settingsManager.getValueSafely("feed_playable_lynx_stuck_blank_check_info", PlayableLynxStuckCheckInfo.class, playableLynxStuckCheckInfo);
            if (playableLynxStuckCheckInfo2 != null) {
                return playableLynxStuckCheckInfo2;
            }
            return playableLynxStuckCheckInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla5.f.set1.fee329", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
