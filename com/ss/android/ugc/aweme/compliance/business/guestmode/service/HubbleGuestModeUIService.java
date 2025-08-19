package com.ss.android.ugc.aweme.compliance.business.guestmode.service;

/* loaded from: classes40.dex */
public final class HubbleGuestModeUIService implements IGuestModeUIService {
    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public String getAppProtocolLink() {
        return "https://api.amemv.com/draft/douyin_search_agreement/user_service_contract.html?hide_nav_bar=1";
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public String getPrivacyDialogLink() {
        return "https://api.amemv.com/draft/douyin_search_agreement/privacy_policy.html?hide_nav_bar=1";
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public boolean isDouyinos() {
        return false;
    }
}
