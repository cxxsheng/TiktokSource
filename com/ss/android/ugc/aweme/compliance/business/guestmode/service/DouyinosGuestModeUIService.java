package com.ss.android.ugc.aweme.compliance.business.guestmode.service;

/* loaded from: classes40.dex */
public final class DouyinosGuestModeUIService implements IGuestModeUIService {
    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public String getAppProtocolLink() {
        return "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/26cc76ba-c2e5-4213-b59e-d0231b7ff602.html";
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public String getPrivacyDialogLink() {
        return "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/380006f8-6557-4965-b545-33a97625d9f5.html";
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public boolean isDouyinos() {
        return true;
    }
}
