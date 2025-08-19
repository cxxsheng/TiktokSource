package com.ss.android.ugc.aweme.campaign.impl;

import com.ss.android.ugc.campaign.api.CampaignService;

/* loaded from: classes12.dex */
public final class CampaignServiceImpl implements CampaignService {
    public static volatile CampaignServiceImpl LIZ;

    public static CampaignServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (CampaignServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CampaignServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
