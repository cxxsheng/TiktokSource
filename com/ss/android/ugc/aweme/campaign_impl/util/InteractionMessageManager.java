package com.ss.android.ugc.aweme.campaign_impl.util;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.campaign_impl.settings.CampaignPostInteractionIntervalSettings;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class InteractionMessageManager {
    public static final /* synthetic */ InteractionMessageManager[] $VALUES;
    public static final InteractionMessageManager INSTANCE;
    public Map<String, Long> messageMap = new HashMap();

    static {
        InteractionMessageManager interactionMessageManager = new InteractionMessageManager();
        INSTANCE = interactionMessageManager;
        $VALUES = new InteractionMessageManager[]{interactionMessageManager};
    }

    public static InteractionMessageManager[] values() {
        return (InteractionMessageManager[]) $VALUES.clone();
    }

    public static InteractionMessageManager valueOf(String str) {
        return (InteractionMessageManager) Enum.valueOf(InteractionMessageManager.class, str);
    }

    public boolean canSendMessage(String str, String str2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.messageMap.containsKey(strRelease)) {
            Long l = this.messageMap.get(strRelease);
            Lazy lazy = CampaignPostInteractionIntervalSettings.LIZ;
            long jIntValue = ((Number) CampaignPostInteractionIntervalSettings.LIZ.getValue()).intValue();
            if (l != null && jElapsedRealtime - l.longValue() < jIntValue) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("send message time outuid");
                sb2.append(str);
                sb2.append("name");
                sb2.append(str2);
                sb2.append(jIntValue);
                campaignLogger.i("InteractionMessageManager", StringBuilderCache.release(sb2));
                return false;
            }
        }
        this.messageMap.put(strRelease, Long.valueOf(jElapsedRealtime));
        return true;
    }
}
