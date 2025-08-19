package com.ss.android.ugc.aweme.qrcode.handler;

import X.C022H;
import X.C1027220cjF;
import X.C1571110qsU;
import X.C2249061Cth;
import X.InterfaceC20666515nA;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ScanHandler(desc = "打开webview,- 跨端lynxview_popup协议的弹窗组件，展示依赖于当前的act，但是扫码页会关闭自身导致弹窗也被销毁，所以在抖音扫码入口增加参数、保证延时在下一个act打开弹窗", owner = "liushaocong@bytedance.com", priority = 19000, uri = {"aweme://webview.*", "aweme://reactnative.*", "aweme://webview_popup.*"})
/* loaded from: classes26.dex */
public final class SchemaParseHandler extends AbstractScanResultHandler {
    public static final C1571110qsU Companion = new Object() { // from class: X.0qsU
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "SchemaParseHandler";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        boolean z;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        String strLIZIZ = C022H.LIZIZ(result, "schema_type");
        if (!TextUtils.isEmpty(strLIZIZ) && result != null) {
            try {
                InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                Intrinsics.checkNotNull(strLIZIZ);
                result = shareService.LJJII(Integer.parseInt(strLIZIZ), result);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ha.sch10", "doh", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SchemaParseHandler ");
                sb.append(e.getMessage());
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.e("scan_", msg);
            }
        }
        HashMap map = new HashMap();
        map.put("sec_link_scene", "deeplink");
        if (!TextUtils.isEmpty(result) && (result.startsWith("aweme://webview/") || result.startsWith("aweme://reactnative/"))) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (result == null || !StringsKt__StringsJVMKt.startsWith$default(result, "aweme://webview?", false, 2, null))) {
            if (TextUtils.isEmpty(result) || !result.startsWith("aweme://webview_popup/")) {
                return false;
            }
            map.put("scan_open", ProfileManager.VERSION);
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJFF(result, map);
            return true;
        }
        try {
            Uri uri = Uri.parse(result);
            IPoiOpenPageService iPoiOpenPageServiceLJIIJJI = PoiOpenPageServiceImpl.LJIIJJI();
            Intrinsics.checkNotNull(uri);
            if (iPoiOpenPageServiceLJIIJJI.LIZJ(uri)) {
                map.put("scan_open", ProfileManager.VERSION);
            }
            if (Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uri, "page_type_opt"), "lite_page")) {
                map.put("scan_open", ProfileManager.VERSION);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.qr.ha.sch10", "doh", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SchemaParseHandler ");
            sb2.append(e2.getMessage());
            String msg2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(msg2, "msg");
            ALog.e("scan_", msg2);
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJFF(result, map);
        return true;
    }
}
