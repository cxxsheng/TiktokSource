package com.ss.android.ugc.aweme.lancet.privacy;

import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.HashMap;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class PermissionLancet {
    public void requestPermissionsActivity(String[] strArr, int i) {
        HashMap map = new HashMap(1);
        map.put(Scene.SCENE_SERVICE, "requestPermissions");
        ALog.d("PermissionLancet", "requestPermissionsActivity");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("1026220546", map, null);
        Origin.callVoid();
    }

    public void requestPermissionsFragment(String[] strArr, int i) {
        HashMap map = new HashMap(1);
        map.put(Scene.SCENE_SERVICE, "requestPermissions");
        ALog.d("PermissionLancet", "requestPermissionsFragment");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("1026220546", map, null);
        Origin.callVoid();
    }
}
