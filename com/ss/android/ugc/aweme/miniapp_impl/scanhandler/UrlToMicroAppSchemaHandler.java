package com.ss.android.ugc.aweme.miniapp_impl.scanhandler;

import X.C19856912fs;
import X.C19857012ft;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "普通url转特定小程序schema打开小程序的二维码处理器", owner = "lijiangtao.cherish@bytedance.com", priority = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, uri = {"https?://.*"})
/* loaded from: classes35.dex */
public final class UrlToMicroAppSchemaHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "mini_app";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        String result;
        IMiniAppService service;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19857012ft c19857012ft = C19856912fs.LIZ;
        C19857012ft c19857012ft2 = (C19857012ft) settingsManager.getValueSafely("ironman_scan_code_config_v1", C19857012ft.class, c19857012ft);
        if (c19857012ft2 != null) {
            c19857012ft = c19857012ft2;
        }
        if (!c19857012ft.LIZ() && (result = scanResult.getResult()) != null && (service = MiniAppServiceProxy.inst().getService()) != null && (boolValueOf = Boolean.valueOf(service.handleUrlToMicroApp(result))) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }
}
