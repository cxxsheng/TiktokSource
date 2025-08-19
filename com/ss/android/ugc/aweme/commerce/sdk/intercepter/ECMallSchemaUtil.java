package com.ss.android.ugc.aweme.commerce.sdk.intercepter;

import X.C1251250iYa;
import X.C1252660iar;
import X.C1252820ib7;
import X.C784300Uiv;
import X.InterfaceC1253050ibU;
import android.os.Bundle;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ECMallSchemaUtil {
    public static void LIZ(Bundle bundle, String url) {
        C1251250iYa<InterfaceC1253050ibU> c1251250iYa;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!SettingsManager.getInstance().getBooleanValue("mall_add_landing_listener", true)) {
            return;
        }
        C784300Uiv c784300Uiv = new C784300Uiv(url);
        c784300Uiv.b = new ALambdaS552S0200000_27(bundle, c784300Uiv, 29);
        RouteMonitorManager.LJIIJJI.getClass();
        String string = bundle.getString("___route_in_monitor_session___");
        if (string == null) {
            string = "";
        }
        C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(string);
        if ((c1252820ib7LIZJ instanceof C1252820ib7) && c1252820ib7LIZJ != null && (c1251250iYa = c1252820ib7LIZJ.LJJ) != null) {
            c1251250iYa.LIZ(c784300Uiv);
        }
    }
}
