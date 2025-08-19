package com.ss.android.ugc.aweme.promotion.api.campaign.service;

import X.InterfaceC1105610elg;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.promotion.campaign.impl.SocialCampaignServiceImpl;

/* loaded from: classes19.dex */
public final class SocialCampaignServiceObj implements ISocialCampaignService {
    public static final SocialCampaignServiceObj INSTANCE = new SocialCampaignServiceObj();
    public final /* synthetic */ ISocialCampaignService LIZ;

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignService
    public final InterfaceC1105610elg LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignService
    public ISocialCampaignManager getSocialCampaignManager() {
        return this.LIZ.getSocialCampaignManager();
    }

    public SocialCampaignServiceObj() {
        ISocialCampaignService iSocialCampaignServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialCampaignService.class, false);
        if (serviceFromMap != null) {
            iSocialCampaignServiceLIZJ = (ISocialCampaignService) serviceFromMap;
        } else {
            iSocialCampaignServiceLIZJ = SocialCampaignServiceImpl.LIZJ();
        }
        this.LIZ = iSocialCampaignServiceLIZJ;
    }
}
