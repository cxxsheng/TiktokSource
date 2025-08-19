package com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService;

/* loaded from: classes37.dex */
public final class SocialNoticeFlavorServiceImpl implements ISocialNoticeFlavorService {
    public static volatile SocialNoticeFlavorServiceImpl LIZ;

    public static SocialNoticeFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SocialNoticeFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SocialNoticeFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService
    public final boolean couldMergeEntranceLocalIn2EntranceStyle() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService
    public final boolean shouldHideLeftMessageCountInNoticePage() {
        return !IMFlavorServiceImpl.LIZLLL().LIZ();
    }
}
