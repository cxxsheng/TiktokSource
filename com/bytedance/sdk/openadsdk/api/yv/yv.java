package com.bytedance.sdk.openadsdk.api.yv;

import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.ss.android.download.api.download.DownloadController;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class yv implements Bridge {
    public DownloadController yv;

    public boolean aq() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.shouldUseNewWebView();
        }
        return false;
    }

    public boolean b() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.isAddToDownloadManage();
        }
        return false;
    }

    public int c() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.getInterceptFlag();
        }
        return 0;
    }

    public int dz() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.getDowloadChunkCount();
        }
        return 0;
    }

    public Object i() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.getExtraObject();
        }
        return null;
    }

    public boolean o() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.enableShowComplianceDialog();
        }
        return false;
    }

    public Object q() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.getExtraClickOperation();
        }
        return null;
    }

    public boolean qu() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.enableNewActivity();
        }
        return false;
    }

    public boolean rh() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.isEnableMultipleDownload();
        }
        return false;
    }

    public boolean rr() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.isAutoDownloadOnCardShow();
        }
        return false;
    }

    public boolean t() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.enableAH();
        }
        return false;
    }

    public JSONObject xu() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.getExtraJson();
        }
        return null;
    }

    public boolean yb() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.enableAM();
        }
        return false;
    }

    public boolean z() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.isEnableBackDialog();
        }
        return false;
    }

    public int fo() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.getDownloadMode();
        }
        return 0;
    }

    public int yv() {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            return downloadController.getLinkMode();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
        bVarYv.yv(223300, yv());
        bVarYv.yv(223301, fo());
        bVarYv.yv(223302, z());
        bVarYv.yv(223303, b());
        bVarYv.yv(223304, rh());
        bVarYv.yv(223305, dz());
        bVarYv.yv(223306, q());
        bVarYv.yv(223307, aq());
        bVarYv.yv(223308, c());
        bVarYv.yv(223309, xu());
        bVarYv.yv(2233010, i());
        bVarYv.yv(223309, xu());
        bVarYv.yv(223314, o());
        bVarYv.yv(223315, rr());
        bVarYv.yv(223316, qu());
        bVarYv.yv(223318, t());
        bVarYv.yv(223319, yb());
        return bVarYv.fo();
    }

    public yv(DownloadController downloadController) {
        this.yv = downloadController;
    }

    public void fo(boolean z) {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            downloadController.setEnableNewActivity(z);
        }
    }

    public void yv(int i) {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            downloadController.setDownloadMode(i);
        }
    }

    public void fo(int i) {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            downloadController.setLinkMode(i);
        }
    }

    public void yv(boolean z) {
        DownloadController downloadController = this.yv;
        if (downloadController != null) {
            downloadController.setEnableShowComplianceDialog(z);
        }
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (i != 223317) {
            switch (i) {
                case 223311:
                    if (valueSet != null) {
                        yv(((Integer) valueSet.objectValue(223320, Integer.class)).intValue());
                        break;
                    }
                    break;
                case 223312:
                    if (valueSet != null) {
                        fo(((Integer) valueSet.objectValue(223321, Integer.class)).intValue());
                        break;
                    }
                    break;
                case 223313:
                    if (valueSet != null) {
                        yv(((Boolean) valueSet.objectValue(223322, Boolean.class)).booleanValue());
                        break;
                    }
                    break;
            }
            return null;
        }
        if (valueSet == null) {
            return null;
        }
        fo(((Boolean) valueSet.objectValue(223323, Boolean.class)).booleanValue());
        return null;
    }
}
