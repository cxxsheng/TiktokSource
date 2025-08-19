package com.ss.android.ugc.aweme.im.sdk.abtest;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("user_active_status_all_config")
/* loaded from: classes29.dex */
public final class UserActiveStatusSceneSwitchSettings {

    @Group
    public static HashMap<String, Double> LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(606));

    public static boolean LIZ(UserActiveFetchScene userActiveFetchScene) {
        Double d;
        boolean z = false;
        if (userActiveFetchScene == null) {
            return false;
        }
        try {
            if (LIZ == null) {
                LIZ = (HashMap) SettingsManager.getInstance().getValue("user_active_status_all_config", HashMap.class);
            }
            HashMap<String, Double> map = LIZ;
            if (map != null && (d = map.get(userActiveFetchScene.getValue())) != null && ((int) d.doubleValue()) == 0) {
                z = true;
            }
            z = !z;
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.use82", "enasces", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("UserActiveStatusSceneSwitchSettings: ", th.getMessage()));
            return z;
        }
    }
}
