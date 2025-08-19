package com.ss.android.ugc.aweme.qrcode.handler;

import O.O;
import X.C1527150pja;
import X.C1565250qj2;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "SmartRouter跳转,Setting下发的Host配置", owner = "wangxiaobo.hfly@bytedance.com", priority = 26000, uri = {".*://tc2021.*", ".*://webcast_official_channel_live.*", ".*://mayday.8"})
/* loaded from: classes26.dex */
public final class SmartRouterHandler extends AbstractScanResultHandler {
    public static final C1527150pja Companion = new Object() { // from class: X.0pja
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "SmartRouterHandler";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        String[] strArrLIZ = C1565250qj2.LIZ();
        try {
            String authority = Uri.parse(result).getAuthority();
            Iterator it = ArrayIteratorKt.iterator(strArrLIZ);
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (authority != null && Intrinsics.areEqual(authority, next)) {
                    if (SmartRouter.canOpen(result)) {
                        Uri uri = Uri.parse(result);
                        if (!Intrinsics.areEqual(uri.getAuthority(), "lynxview_popup")) {
                            Intrinsics.checkNotNull(uri);
                            if (!Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uri, "page_type_opt"), "lite_page")) {
                                SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), result).open();
                                return true;
                            }
                        }
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        new StringBuilder();
                        SmartRouter.buildRoute(applicationContext, O.C(result, "&scan_open=1")).open();
                        return true;
                    }
                }
            }
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ha.sma76", "doh", "java/lang/Error", ProfileManager.VERSION);
            String msg = O.C("SmartRouterHandler ", e.getMessage());
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.e("scan_", msg);
        }
        return false;
    }
}
