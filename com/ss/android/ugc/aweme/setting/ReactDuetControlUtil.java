package com.ss.android.ugc.aweme.setting;

import X.C1FEY;
import X.C2317371Fga;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;

/* loaded from: classes9.dex */
public class ReactDuetControlUtil {
    public static int CLOSE = 3;
    public static int EVERYONE = 0;
    public static int FOLLOWED = 2;
    public static int FRIENDS = 1;
    public static int NON_DEFAULT_STATUS = 2;
    public static int SWITCH_OFF = 0;
    public static int SWITCH_ON = 1;

    public static void getDefaultReactDuetSetting() {
        C2317371Fga.LJIJI.isChildrenMode();
    }

    public static boolean showDuetReactSetting(BaseShortVideoContext baseShortVideoContext) {
        if (!canDuet(baseShortVideoContext) && !canReact(baseShortVideoContext)) {
            return false;
        }
        return true;
    }

    public static boolean canReact(BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext != null && baseShortVideoContext.getVideoLength() > 0 && baseShortVideoContext.getVideoLength() <= C1FEY.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean canDuet(BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            if ((baseShortVideoContext == null || baseShortVideoContext.getVideoLength() <= 0 || baseShortVideoContext.getVideoLength() > C1FEY.LIZIZ()) && baseShortVideoContext.getEditContextModel().getRecordMode() != 1) {
                return false;
            }
            return true;
        }
        if (baseShortVideoContext == null || baseShortVideoContext.getVideoLength() <= 0 || baseShortVideoContext.getVideoLength() > C1FEY.LIZIZ()) {
            return false;
        }
        return true;
    }
}
