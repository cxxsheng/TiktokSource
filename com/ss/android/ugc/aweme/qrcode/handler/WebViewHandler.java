package com.ss.android.ugc.aweme.qrcode.handler;

import X.C1272640j75;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "WebView兜底", owner = "xieweibin@bytedance.com", priority = 2147482647, uri = {"https?://.*"})
/* loaded from: classes21.dex */
public final class WebViewHandler extends AbstractScanResultHandler {
    public String schemaType;

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        if (Intrinsics.areEqual(this.schemaType, "45")) {
            return "product";
        }
        return "others";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        this.schemaType = scanResult.LJFF;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        String result = scanResult.getResult();
        scanResult.getPageFrom();
        if (!TextUtils.isEmpty(result)) {
            String strLIZ = C1272640j75.LIZ(result, "qrcode");
            if (currentActivity != null) {
                Intent intent = new Intent();
                intent.putExtra("show_load_dialog", true);
                intent.putExtra("show_not_official_content_warning", false);
                intent.putExtra("hide_nav_bar", false);
                intent.putExtra("use_webview_title", true);
                intent.putExtra("hide_more", false);
                intent.putExtra("enter_from", "qr_code");
                intent.putExtra("need_sec_link", true);
                intent.putExtra("sec_link_scene", "qrcode");
                intent.putExtra("need_detect_2_jump", true);
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.ab.qrc8", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!SettingsManager.getInstance().getBooleanValue("qrcode_sec_link_downgrade", false)) {
                    intent.putExtra("safeTemplate", true);
                }
                intent.setData(Uri.parse(strLIZ));
                AppBaseUtils.LIZJ(currentActivity, intent);
            }
        }
        return true;
    }
}
