package com.bytedance.sdk.openadsdk.api.yv;

import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;

/* loaded from: classes35.dex */
public class rh extends com.bytedance.sdk.openadsdk.api.yv implements DownloadStatusChangeListener {
    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onIdle() {
        yv(223600);
    }

    public rh(EventListener eventListener) {
        this.yv = eventListener;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        Result resultFo;
        if (yv()) {
            resultFo = null;
        } else {
            com.bytedance.sdk.openadsdk.api.z zVarYv = com.bytedance.sdk.openadsdk.api.z.yv();
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            bVarYv.yv(223607, new b(downloadShortInfo));
            zVarYv.yv(bVarYv.fo());
            resultFo = zVarYv.fo();
        }
        yv(223604, resultFo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        Result resultFo;
        if (yv()) {
            resultFo = null;
        } else {
            com.bytedance.sdk.openadsdk.api.z zVarYv = com.bytedance.sdk.openadsdk.api.z.yv();
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            bVarYv.yv(223607, new b(downloadShortInfo));
            zVarYv.yv(bVarYv.fo());
            resultFo = zVarYv.fo();
        }
        yv(223606, resultFo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onInstalled(DownloadShortInfo downloadShortInfo) {
        Result resultFo;
        if (yv()) {
            resultFo = null;
        } else {
            com.bytedance.sdk.openadsdk.api.z zVarYv = com.bytedance.sdk.openadsdk.api.z.yv();
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            bVarYv.yv(223607, new b(downloadShortInfo));
            zVarYv.yv(bVarYv.fo());
            resultFo = zVarYv.fo();
        }
        yv(223605, resultFo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        Result resultFo;
        if (yv()) {
            resultFo = null;
        } else {
            com.bytedance.sdk.openadsdk.api.z zVarYv = com.bytedance.sdk.openadsdk.api.z.yv();
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            bVarYv.yv(223607, new b(downloadShortInfo));
            bVarYv.yv(223608, i);
            zVarYv.yv(bVarYv.fo());
            resultFo = zVarYv.fo();
        }
        yv(223602, resultFo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        Result resultFo;
        if (yv()) {
            resultFo = null;
        } else {
            com.bytedance.sdk.openadsdk.api.z zVarYv = com.bytedance.sdk.openadsdk.api.z.yv();
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            bVarYv.yv(223607, new b(downloadShortInfo));
            bVarYv.yv(223608, i);
            zVarYv.yv(bVarYv.fo());
            resultFo = zVarYv.fo();
        }
        yv(223603, resultFo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Result resultFo;
        if (yv()) {
            resultFo = null;
        } else {
            com.bytedance.sdk.openadsdk.api.z zVarYv = com.bytedance.sdk.openadsdk.api.z.yv();
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            bVarYv.yv(223201, new z(downloadModel));
            bVarYv.yv(223203, new yv(downloadController));
            zVarYv.yv(bVarYv.fo());
            resultFo = zVarYv.fo();
        }
        yv(223601, resultFo);
    }
}
