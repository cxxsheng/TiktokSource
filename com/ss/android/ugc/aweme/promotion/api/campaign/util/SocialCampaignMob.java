package com.ss.android.ugc.aweme.promotion.api.campaign.util;

import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialCampaignMob {
    public static final SocialCampaignMob INSTANCE = new SocialCampaignMob();

    public final EventMapBuilder appendParamIfSocialCampaignTaskActive(EventMapBuilder eventMapBuilder, String topic, String key, String str) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(key, "key");
        ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TOPIC, topic);
        if (socialCampaignManager.isTaskActive(bundle)) {
            eventMapBuilder.appendParam(key, str);
        }
        return eventMapBuilder;
    }
}
