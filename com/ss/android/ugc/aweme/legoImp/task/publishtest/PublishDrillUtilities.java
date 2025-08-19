package com.ss.android.ugc.aweme.legoImp.task.publishtest;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.drill.IPublishDrillService;

/* loaded from: classes17.dex */
public class PublishDrillUtilities {
    public static volatile PublishDrillUtilities instance;
    public static boolean isDrillVpass;
    public IPublishDrillService drillService;

    public static PublishDrillUtilities getInstance() {
        if (instance == null) {
            synchronized (PublishDrillUtilities.class) {
                if (instance == null) {
                    instance = new PublishDrillUtilities();
                    instance.init();
                }
            }
        }
        return instance;
    }

    private void init() {
        try {
            this.drillService = PublishDrillServiceImpl.LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.pub1.pub33", "in", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void drillForVpass(Context context, String str) {
        if (!isDrillVpass) {
            isDrillVpass = getInstance().publishDrill(context, str);
        }
    }

    public boolean publishDrill(Context context, String str) {
        IPublishDrillService iPublishDrillService = this.drillService;
        if (iPublishDrillService != null) {
            iPublishDrillService.LIZ(context, str);
            return true;
        }
        return false;
    }
}
