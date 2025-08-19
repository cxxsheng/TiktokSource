package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;

@SettingsKey("ad_anchor_channel_preload_list")
/* loaded from: classes12.dex */
public final class AdAnchorChannelPreloadList {
    public static final AdAnchorChannelPreloadList INSTANCE = new AdAnchorChannelPreloadList();

    @Group
    public static final ChannelNameList DEFAULT = new ChannelNameList(new LinkedHashMap());

    public final ChannelNameList getDEFAULT() {
        return DEFAULT;
    }

    public final ChannelNameList get() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ChannelNameList channelNameList = DEFAULT;
            ChannelNameList channelNameList2 = (ChannelNameList) settingsManager.getValueSafely("ad_anchor_channel_preload_list", ChannelNameList.class, channelNameList);
            if (channelNameList2 != null) {
                return channelNameList2;
            }
            return channelNameList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ada8", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
