package com.bytedance.sdk.openadsdk.api.yv;

import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class z implements Bridge {
    public DownloadModel yv;

    public void jd() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            downloadModel.forceHideToast();
        }
    }

    public void pj() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            downloadModel.forceWifi();
        }
    }

    public void xj() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            downloadModel.forceHideNotification();
        }
    }

    public String a() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getVersionName();
        }
        return null;
    }

    public int aj() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getModelType();
        }
        return 0;
    }

    public String aq() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getName();
        }
        return null;
    }

    public int ax() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getFunnelType();
        }
        return 0;
    }

    public long b() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getId();
        }
        return 0L;
    }

    public String c() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getMimeType();
        }
        return null;
    }

    public String cs() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getStartToast();
        }
        return null;
    }

    public boolean d() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.needIndependentProcess();
        }
        return false;
    }

    public long dz() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getExpectFileLength();
        }
        return 0L;
    }

    public DeepLink ea() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getDeepLink();
        }
        return null;
    }

    public List<String> fo() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getBackupUrls();
        }
        return null;
    }

    public boolean i() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.isShowToast();
        }
        return false;
    }

    public int kh() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getExecutorGroup();
        }
        return 0;
    }

    public String li() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getLogExtra();
        }
        return null;
    }

    public List<String> mu() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getClickTrackUrl();
        }
        return null;
    }

    public boolean n() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.isAutoInstall();
        }
        return false;
    }

    public String nl() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getPackageName();
        }
        return null;
    }

    public boolean np() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.enablePause();
        }
        return false;
    }

    public boolean o() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.isShowNotification();
        }
        return false;
    }

    public long q() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getExtraValue();
        }
        return 0L;
    }

    public QuickAppModel qf() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getQuickAppModel();
        }
        return null;
    }

    public String qp() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getFileName();
        }
        return null;
    }

    public boolean qu() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.isInExternalPublicDir();
        }
        return false;
    }

    public JSONObject qz() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getExtra();
        }
        return null;
    }

    public String rh() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getMd5();
        }
        return null;
    }

    public boolean rj() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.shouldDownloadWithPatchApply();
        }
        return false;
    }

    public boolean rr() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.isNeedWifi();
        }
        return false;
    }

    public boolean rw() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.isAd();
        }
        return false;
    }

    public int s() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getVersionCode();
        }
        return 0;
    }

    public JSONObject sm() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getDownloadSettings();
        }
        return null;
    }

    public boolean t() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.isVisibleInDownloadsUi();
        }
        return false;
    }

    public boolean th() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.autoInstallWithoutNotification();
        }
        return false;
    }

    public String v() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getAppIcon();
        }
        return null;
    }

    public IDownloadFileUriProvider vi() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getDownloadFileUriProvider();
        }
        return null;
    }

    public boolean wb() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.distinctDir();
        }
        return false;
    }

    public String x() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getSdkMonitorScene();
        }
        return null;
    }

    public Map<String, String> xu() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getHeaders();
        }
        return null;
    }

    public String yb() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getFilePath();
        }
        return null;
    }

    public String z() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getNotificationJumpUrl();
        }
        return null;
    }

    public String yv() {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.getDownloadUrl();
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
        bVarYv.yv(223400, yv());
        bVarYv.yv(223401, fo());
        bVarYv.yv(223402, z());
        bVarYv.yv(223403, b());
        bVarYv.yv(223404, rh());
        bVarYv.yv(223405, dz());
        bVarYv.yv(223406, q());
        bVarYv.yv(223407, aq());
        bVarYv.yv(223408, c());
        bVarYv.yv(223409, xu());
        bVarYv.yv(223410, i());
        bVarYv.yv(223411, o());
        bVarYv.yv(223412, rr());
        bVarYv.yv(223413, qu());
        bVarYv.yv(223414, t());
        bVarYv.yv(223415, yb());
        bVarYv.yv(223416, qp());
        bVarYv.yv(223418, sm());
        bVarYv.yv(223421, d());
        bVarYv.yv(223422, s());
        bVarYv.yv(223423, a());
        bVarYv.yv(223424, rw());
        bVarYv.yv(223425, li());
        bVarYv.yv(223426, nl());
        bVarYv.yv(223427, v());
        bVarYv.yv(223428, ea());
        bVarYv.yv(223429, mu());
        bVarYv.yv(223430, qz());
        bVarYv.yv(223431, aj());
        bVarYv.yv(223432, qf());
        bVarYv.yv(223433, th());
        bVarYv.yv(223434, vi());
        bVarYv.yv(223435, rj());
        bVarYv.yv(223436, kh());
        bVarYv.yv(223437, ax());
        bVarYv.yv(223438, cs());
        bVarYv.yv(223432, x());
        bVarYv.yv(223433, n());
        bVarYv.yv(223434, wb());
        bVarYv.yv(223435, np());
        return bVarYv.fo();
    }

    public z(DownloadModel downloadModel) {
        this.yv = downloadModel;
    }

    public DownloadModel yv(String str) {
        DownloadModel downloadModel = this.yv;
        if (downloadModel != null) {
            return downloadModel.setFilePath(str);
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        switch (i) {
            case 223417:
                pj();
                return null;
            case 223419:
                jd();
                return null;
            case 223420:
                xj();
                return null;
            case 223430:
                if (valueSet == null) {
                    return null;
                }
                return (T) yv((String) valueSet.objectValue(223431, String.class));
            default:
                return null;
        }
    }
}
