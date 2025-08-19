package com.ss.android.ugc.aweme.compliance.protection.serviceimpl;

import android.graphics.drawable.Drawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeResourceService;

/* loaded from: classes12.dex */
public final class TeenModeResourceServiceImpl implements ITeenModeResourceService {
    public static volatile TeenModeResourceServiceImpl LIZ;

    public static TeenModeResourceServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenModeResourceServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenModeResourceServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeResourceService
    public final Drawable getAgeSelectPageBackgroundDrawable() {
        try {
            return AppContextManager.INSTANCE.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f081634);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ser3.tee80", "gageselpagbadra1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
