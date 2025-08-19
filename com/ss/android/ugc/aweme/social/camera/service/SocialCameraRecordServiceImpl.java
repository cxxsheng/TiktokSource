package com.ss.android.ugc.aweme.social.camera.service;

import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraFilterSwipeSwitchSettings;

/* loaded from: classes12.dex */
public final class SocialCameraRecordServiceImpl implements ISocialCameraRecordService {
    public static volatile SocialCameraRecordServiceImpl LIZ;

    public static SocialCameraRecordServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SocialCameraRecordServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SocialCameraRecordServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRecordService
    public final boolean LIZ() {
        return ((Boolean) SocialCameraFilterSwipeSwitchSettings.LIZ.getValue()).booleanValue();
    }
}
