package com.ss.android.ugc.aweme.services;

import X.C1276130jCi;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.notice.api.ab.NoticeABService;
import com.ss.android.ugc.aweme.setting.AbTestManager;

/* loaded from: classes21.dex */
public final class NoticeABServiceImpl implements NoticeABService {
    public static volatile NoticeABServiceImpl singletonServiceImplInstanceOfSPI;

    public static NoticeABServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (NoticeABServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new NoticeABServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public int getShowRemarkIconStyle() {
        return 3;
    }

    public boolean isFanFollowingListRecommand() {
        return true;
    }

    /* renamed from: getOppoRedPointAppearAgainTimeInterval, reason: collision with other method in class */
    public Integer m953getOppoRedPointAppearAgainTimeInterval() {
        return AbTestManager.getInstance().getOppoRedPointAppearAgainTimeInterval();
    }

    /* renamed from: getOppoRedPointAppearMode, reason: collision with other method in class */
    public Integer m954getOppoRedPointAppearMode() {
        return AbTestManager.getInstance().getOppoRedPointAppearMode();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ab.NoticeABService
    public boolean isChallengeToHashTag() {
        return AbTestManager.getInstance().isChallengeToHashTag();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ab.NoticeABService
    public boolean isDefaultFollowTab() {
        C1276130jCi.LIZ().getClass();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ab.NoticeABService
    public /* bridge */ /* synthetic */ int getOppoRedPointAppearAgainTimeInterval() {
        return m953getOppoRedPointAppearAgainTimeInterval().intValue();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ab.NoticeABService
    public /* bridge */ /* synthetic */ int getOppoRedPointAppearMode() {
        return m954getOppoRedPointAppearMode().intValue();
    }

    public boolean shouldUseNewFansVsStyle() {
        if (ABManager.getInstance().getIntValue(true, "im_fans_vc_style", 31744, 1) == 1) {
            return true;
        }
        return false;
    }

    public static NoticeABService createNoticeABServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(NoticeABService.class, z);
        if (serviceFromMap != null) {
            return (NoticeABService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
