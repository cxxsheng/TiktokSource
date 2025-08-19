package com.ss.android.ugc.aweme.common.ability;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.IAppMonitorAbility;

/* loaded from: classes14.dex */
public final class AppMonitorAbility implements IAppMonitorAbility {
    public static volatile AppMonitorAbility LIZ;

    public static AppMonitorAbility LIZLLL() {
        if (LIZ == null) {
            synchronized (AppMonitorAbility.class) {
                if (LIZ == null) {
                    LIZ = new AppMonitorAbility();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppMonitorAbility
    public final Activity getCurrentActivity() {
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppMonitorAbility
    public final boolean isAppBackground() {
        return AppMonitor.INSTANCE.isAppBackground();
    }

    public static IAppMonitorAbility LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAppMonitorAbility.class, false);
        if (serviceFromMap != null) {
            return (IAppMonitorAbility) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppMonitorAbility
    public final boolean LIZ(Activity activity) {
        if (activity != null) {
            return activity instanceof AppMonitor.IHomeActivity;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppMonitorAbility
    public final void LIZIZ(Activity activity) {
        AppMonitor.INSTANCE.setCurrentActivity(activity);
    }
}
