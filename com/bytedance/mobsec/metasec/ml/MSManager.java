package com.bytedance.mobsec.metasec.ml;

import X.C0WN9;
import X.C442320HFz;
import android.text.TextUtils;
import com.bytedance.mobsec.metasec.core.e;
import java.util.Map;
import ms.bd.c.z0;

/* loaded from: classes14.dex */
public final class MSManager implements C0WN9 {
    public final C0WN9 a;

    public MSManager(e eVar) {
        this.a = eVar;
    }

    @Override // X.C0WN9
    public Map<String, String> frameSign(String str, int i) {
        return this.a.frameSign(str, i);
    }

    @Override // X.C0WN9
    public Map<String, String> getFeatureHash(String str, byte[] bArr) {
        return this.a.getFeatureHash(str, bArr);
    }

    @Override // X.C0WN9
    public Map<String, String> getReportRaw(String str, int i, Map<String, String> map) {
        return this.a.getReportRaw(str, i, map);
    }

    @Override // X.C0WN9
    public String getToken() {
        return this.a.getToken();
    }

    @Override // X.C0WN9
    public void postEventMessage(C442320HFz c442320HFz) {
        this.a.postEventMessage(c442320HFz);
    }

    public void report(String str) {
        report(str, "");
    }

    @Override // X.C0WN9
    public void report(String str, String str2) {
        String strB = z0.a().b();
        if (!TextUtils.isEmpty(strB)) {
            this.a.setMsSettingConfig(strB);
        }
        this.a.report(str, str2);
    }

    @Override // X.C0WN9
    public void setBDDeviceID(String str) {
        this.a.setBDDeviceID(str);
    }

    @Override // X.C0WN9
    public void setCollectMode(int i) {
        this.a.setCollectMode(i);
    }

    @Override // X.C0WN9
    public void setCustomInfo(Map<String, String> map, boolean z) {
        this.a.setCustomInfo(map, z);
    }

    @Override // X.C0WN9
    public void setDeviceID(String str) {
        this.a.setDeviceID(str);
    }

    @Override // X.C0WN9
    public void setInstallID(String str) {
        this.a.setInstallID(str);
    }

    @Override // X.C0WN9
    public void setMsSettingConfig(String str) {
        this.a.setMsSettingConfig(str);
    }

    @Override // X.C0WN9
    public void setSessionID(String str) {
        this.a.setSessionID(str);
    }
}
