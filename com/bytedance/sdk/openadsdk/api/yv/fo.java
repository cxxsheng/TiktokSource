package com.bytedance.sdk.openadsdk.api.yv;

import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.ss.android.download.api.download.DownloadEventConfig;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class fo implements Bridge {
    public DownloadEventConfig yv;

    public String aq() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getClickInstallLabel();
        }
        return null;
    }

    public String b() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getClickLabel();
        }
        return null;
    }

    public String c() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getStorageDenyLabel();
        }
        return null;
    }

    public String dz() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getClickPauseLabel();
        }
        return null;
    }

    public String fo() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getClickButtonTag();
        }
        return null;
    }

    public int i() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getDownloadScene();
        }
        return 0;
    }

    public boolean o() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.isEnableClickEvent();
        }
        return false;
    }

    public String q() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getClickContinueLabel();
        }
        return null;
    }

    public JSONObject qu() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getExtraJson();
        }
        return null;
    }

    public String rh() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getClickStartLabel();
        }
        return null;
    }

    public boolean rr() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.isEnableV3Event();
        }
        return false;
    }

    public JSONObject t() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getParamsJson();
        }
        return null;
    }

    public Object xu() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getExtraEventObject();
        }
        return null;
    }

    public String z() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getClickItemTag();
        }
        return null;
    }

    public String yv() {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            return downloadEventConfig.getRefer();
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
        bVarYv.yv(223500, yv());
        bVarYv.yv(223501, fo());
        bVarYv.yv(223502, z());
        bVarYv.yv(223503, b());
        bVarYv.yv(223504, rh());
        bVarYv.yv(223505, dz());
        bVarYv.yv(223506, q());
        bVarYv.yv(223507, aq());
        bVarYv.yv(223508, c());
        bVarYv.yv(223509, xu());
        bVarYv.yv(223510, i());
        bVarYv.yv(223511, o());
        bVarYv.yv(223512, rr());
        bVarYv.yv(223513, qu());
        bVarYv.yv(223514, t());
        return bVarYv.fo();
    }

    public fo(DownloadEventConfig downloadEventConfig) {
        this.yv = downloadEventConfig;
    }

    public void yv(String str) {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            downloadEventConfig.setRefer(str);
        }
    }

    public void yv(int i) {
        DownloadEventConfig downloadEventConfig = this.yv;
        if (downloadEventConfig != null) {
            downloadEventConfig.setDownloadScene(i);
        }
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (i != 223515) {
            if (i == 223517 && valueSet != null) {
                yv((String) valueSet.objectValue(223518, String.class));
                return null;
            }
            return null;
        }
        if (valueSet == null) {
            return null;
        }
        yv(((Integer) valueSet.objectValue(223516, Integer.class)).intValue());
        return null;
    }
}
