package com.ss.android.ugc.aweme.compliance.business.guestmode.service;

/* loaded from: classes23.dex */
public final class DefaultGuestModeUIService implements IGuestModeUIService {
    public static volatile DefaultGuestModeUIService LIZ;

    public static DefaultGuestModeUIService LIZ() {
        if (LIZ == null) {
            synchronized (DefaultGuestModeUIService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultGuestModeUIService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public final String getAppProtocolLink() {
        return "https://www.douyin.com/falcon/douyin_falcon/user_agreement/";
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public final String getPrivacyDialogLink() {
        return "https://www.douyin.com/falcon/douyin_falcon/privacy_agreement/";
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService
    public final boolean isDouyinos() {
        return false;
    }
}
