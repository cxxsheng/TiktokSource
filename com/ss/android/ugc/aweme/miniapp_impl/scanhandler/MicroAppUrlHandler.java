package com.ss.android.ugc.aweme.miniapp_impl.scanhandler;

import android.net.Uri;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "跳转小程序处理器", owner = "lijiangtao.cherish@bytedance.com", priority = 17000, uri = {".*://microapp.*", ".*://microgame.*", ".*://tmatest.*", ".*://mgltest.*"})
/* loaded from: classes35.dex */
public final class MicroAppUrlHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "mini_app";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        String host;
        String schema;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null) {
            Uri uri = Uri.parse(result);
            Boolean boolValueOf = null;
            if (uri != null) {
                host = uri.getHost();
            } else {
                host = null;
            }
            if (Intrinsics.areEqual(host, "microapp")) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(uri);
                builder.bdpLogField("qrcode_type", String.valueOf(scanResult.LIZIZ));
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null) {
                    schema = schemaInfoBuild.toSchema();
                } else {
                    schema = null;
                }
            } else {
                schema = result;
            }
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            if (service != null) {
                if (schema != null) {
                    result = schema;
                }
                boolValueOf = Boolean.valueOf(service.handleMicroAppUrl(result));
            }
            return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        return false;
    }
}
