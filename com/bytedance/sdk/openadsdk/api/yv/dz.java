package com.bytedance.sdk.openadsdk.api.yv;

import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.ss.android.download.api.config.IDownloadButtonClickListener;

/* loaded from: classes35.dex */
public class dz extends com.bytedance.sdk.openadsdk.api.yv implements IDownloadButtonClickListener {
    public void handleMarketFailedComplianceDialog() {
        yv(223110);
    }

    public dz(EventListener eventListener) {
        this.yv = eventListener;
    }

    @Override // com.ss.android.download.api.config.IDownloadButtonClickListener
    public void handleComplianceDialog(boolean z) {
        Result resultFo;
        if (yv()) {
            resultFo = null;
        } else {
            com.bytedance.sdk.openadsdk.api.z zVarYv = com.bytedance.sdk.openadsdk.api.z.yv();
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            bVarYv.yv(223101, z);
            zVarYv.yv(bVarYv.fo());
            resultFo = zVarYv.fo();
        }
        yv(223100, resultFo);
    }
}
