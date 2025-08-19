package com.ss.android.ugc.aweme.experiment;

import X.C1339120kqJ;
import X.C1G59;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("shoot_page_tab_landing_by_shootway")
/* loaded from: classes9.dex */
public final class ShootLandingTabByShootWay {

    @Group(isDefault = true, value = "无")
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(209));
    public static final Map<String, String> LIZJ = new LinkedHashMap();

    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        Map<String, String> map = LIZJ;
        if (map.isEmpty()) {
            try {
                map.putAll((Map) LIZIZ.getValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.sho123", "glantabtag", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LIZJ(C1339120kqJ.LIZIZ, "parse getLandingTabTag error=" + e);
            }
        }
        Object obj = ((LinkedHashMap) LIZJ).get(str);
        if (obj == null) {
            return null;
        }
        return (String) ((Map) CameraBottomTabSortOrder.LIZLLL.getValue()).get(obj);
    }
}
