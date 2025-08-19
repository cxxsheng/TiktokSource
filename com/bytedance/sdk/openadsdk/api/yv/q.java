package com.bytedance.sdk.openadsdk.api.yv;

import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.ss.android.download.api.config.OnItemClickListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;

/* loaded from: classes35.dex */
public class q extends com.bytedance.sdk.openadsdk.api.yv implements OnItemClickListener {
    public q(EventListener eventListener) {
        this.yv = eventListener;
    }

    @Override // com.ss.android.download.api.config.OnItemClickListener
    public void onItemClick(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        Result resultFo;
        if (yv()) {
            resultFo = null;
        } else {
            com.bytedance.sdk.openadsdk.api.z zVarYv = com.bytedance.sdk.openadsdk.api.z.yv();
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            bVarYv.yv(223201, new z(downloadModel));
            bVarYv.yv(223202, new fo(downloadEventConfig));
            bVarYv.yv(223203, new yv(downloadController));
            zVarYv.yv(bVarYv.fo());
            resultFo = zVarYv.fo();
        }
        yv(223200, resultFo);
    }
}
