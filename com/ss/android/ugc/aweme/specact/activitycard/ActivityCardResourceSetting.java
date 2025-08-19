package com.ss.android.ugc.aweme.specact.activitycard;

import android.text.TextUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ActivityCardResource;
import com.ss.android.ugc.aweme.specact.legacy.IActivityCardResourceSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ActivityCardResourceSetting implements IActivityCardResourceSetting {
    public static volatile ActivityCardResourceSetting LIZ;

    public static ActivityCardResourceSetting LIZJ() {
        if (LIZ == null) {
            synchronized (ActivityCardResourceSetting.class) {
                if (LIZ == null) {
                    LIZ = new ActivityCardResourceSetting();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.IActivityCardResourceSetting
    public final ActivityCardResource[] LIZ() {
        boolean z = ActivityCardResourceStore.LIZ;
        if (!ActivityCardResourceStore.LIZ) {
            return (ActivityCardResource[]) ActivityCardResourceStore.LIZJ.getValue();
        }
        return ActivityCardResourceStore.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.IActivityCardResourceSetting
    public final ActivityCardResource LIZIZ(Aweme aweme) {
        IActivityCardResourceSetting iActivityCardResourceSettingLIZJ;
        ActivityCardResource[] activityCardResourceArrLIZ;
        String activityTag;
        String activityType;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IActivityCardResourceSetting.class, false);
        if (serviceFromMap != null) {
            iActivityCardResourceSettingLIZJ = (IActivityCardResourceSetting) serviceFromMap;
        } else {
            iActivityCardResourceSettingLIZJ = LIZJ();
        }
        ActivityCardResource activityCardResource = null;
        if (iActivityCardResourceSettingLIZJ != null && (activityCardResourceArrLIZ = iActivityCardResourceSettingLIZJ.LIZ()) != null) {
            int length = activityCardResourceArrLIZ.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ActivityCardResource activityCardResource2 = activityCardResourceArrLIZ[i];
                AwemeActivity awemeActivity = aweme.getAwemeActivity();
                if (awemeActivity != null) {
                    activityTag = awemeActivity.getActivityTag();
                } else {
                    activityTag = null;
                }
                if (TextUtils.equals(activityTag, activityCardResource2.getActivityTag())) {
                    AwemeActivity awemeActivity2 = aweme.getAwemeActivity();
                    if (awemeActivity2 != null) {
                        activityType = awemeActivity2.getActivityType();
                    } else {
                        activityType = null;
                    }
                    if (TextUtils.equals(activityType, activityCardResource2.getActivityType())) {
                        activityCardResource = activityCardResource2;
                        break;
                    }
                }
                i++;
            }
        }
        ALog.i("ActivityCardResourceSetting", "settings is null");
        return activityCardResource;
    }
}
