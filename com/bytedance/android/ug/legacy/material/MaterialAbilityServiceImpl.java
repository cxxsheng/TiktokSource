package com.bytedance.android.ug.legacy.material;

import X.C1251150iYQ;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.ug.legacy.api.IMaterialAbilityService;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class MaterialAbilityServiceImpl implements IMaterialAbilityService {
    public static volatile MaterialAbilityServiceImpl LIZ;

    public static MaterialAbilityServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (MaterialAbilityServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MaterialAbilityServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ug.legacy.api.IMaterialAbilityService
    public final MaterialHalScreenComponent LIZJ() {
        return new MaterialHalScreenComponent();
    }

    @Override // com.bytedance.android.ug.legacy.api.IMaterialAbilityService
    public final void LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        MaterialHalScreenComponent.a.getClass();
        MaterialHalScreenComponent.b = schema;
        if (C1251150iYQ.LIZJ) {
            RouteMonitorManager.LJIIJJI.getClass();
            MaterialHalScreenComponent.c = RouteMonitorManager.LJ;
        } else {
            MaterialHalScreenComponent.c = SystemClock.uptimeMillis();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coldBootTimestamp is ");
        RouteMonitorManager.LJIIJJI.getClass();
        sb.append(RouteMonitorManager.LJ);
        sb.append(", startTime is ");
        sb.append(MaterialHalScreenComponent.c);
        sb.append(", isColdBoot is ");
        sb.append(C1251150iYQ.LIZJ);
        ALog.i("MaterialHalScreenComponent", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ug.legacy.api.IMaterialAbilityService
    public final void LIZIZ(Uri uri) {
        JSONObject jSONObject;
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("scene_name");
        String queryParameter2 = uri.getQueryParameter("enter_from");
        if (queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter) || queryParameter2 == null || StringsKt__StringsKt.isBlank(queryParameter2) || !Intrinsics.areEqual(uri.getQueryParameter(Scene.SCENE_SERVICE), "ug_auction_ads")) {
            return;
        }
        String queryParameter3 = uri.getQueryParameter("extra_params");
        if (queryParameter3 != null) {
            jSONObject = new JSONObject(queryParameter3);
        } else {
            jSONObject = null;
        }
        String queryParameter4 = uri.getQueryParameter("guide_style_type");
        if (queryParameter4 == null) {
            queryParameter4 = "none_guide";
        }
        String queryParameter5 = uri.getQueryParameter("pass_control_level");
        if (queryParameter5 == null) {
            queryParameter5 = "passAll";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(queryParameter, queryParameter2, queryParameter4, queryParameter5, "0", StringBuilderCache.release(sb), jSONObject);
        MaterialHalScreenComponent.a.getClass();
        MaterialHalScreenComponent.e = desktopRequestData;
    }
}
