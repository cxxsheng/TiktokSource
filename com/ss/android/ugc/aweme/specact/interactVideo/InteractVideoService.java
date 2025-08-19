package com.ss.android.ugc.aweme.specact.interactVideo;

import X.C1140990fgk;
import X.C1FOT;
import android.text.TextUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class InteractVideoService implements IInteractVideoService {
    public static volatile InteractVideoService LIZ;

    public static InteractVideoService LJ() {
        if (LIZ == null) {
            synchronized (InteractVideoService.class) {
                if (LIZ == null) {
                    LIZ = new InteractVideoService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.IInteractVideoService
    public final C1FOT LIZJ() {
        return new C1FOT();
    }

    public static IInteractVideoService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInteractVideoService.class, false);
        if (serviceFromMap != null) {
            return (IInteractVideoService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.IInteractVideoService
    public final C1140990fgk LIZ(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        FeedRedPacketManager.LIZ.getClass();
        if (TextUtils.isEmpty(activityId)) {
            return null;
        }
        return (C1140990fgk) ((LinkedHashMap) FeedRedPacketManager.LJ).get(activityId);
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.IInteractVideoService
    public final boolean LIZIZ(Aweme aweme) {
        AwemeActivity awemeActivity;
        AwemeActivity awemeActivity2;
        String activityId;
        C1140990fgk c1140990fgkLIZ;
        String activityId2 = null;
        if (aweme != null) {
            awemeActivity = aweme.getAwemeActivity();
        } else {
            awemeActivity = null;
        }
        if (awemeActivity == null) {
            return false;
        }
        AwemeActivity awemeActivity3 = aweme.getAwemeActivity();
        if (awemeActivity3 != null) {
            activityId2 = awemeActivity3.getActivityId();
        }
        if (TextUtils.isEmpty(activityId2) || (awemeActivity2 = aweme.getAwemeActivity()) == null || (activityId = awemeActivity2.getActivityId()) == null || (c1140990fgkLIZ = LIZLLL().LIZ(activityId)) == null || !StringUtilsKt.isNonNullOrEmpty(c1140990fgkLIZ.LIZ()) || !StringUtilsKt.isNonNullOrEmpty(c1140990fgkLIZ.LJ()) || !StringUtilsKt.isNonNullOrEmpty(c1140990fgkLIZ.LIZLLL()) || !SpecActUtilImpl.LIZIZ().LIZ(c1140990fgkLIZ.LJI(), c1140990fgkLIZ.LIZIZ(), "互动视频")) {
            return false;
        }
        return true;
    }
}
