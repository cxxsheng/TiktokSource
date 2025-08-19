package com.bytedance.bmf_mods_lite;

import X.C1FEE;
import X.C2304801F3j;
import X.C461620Hwj;
import X.InterfaceC2304791F3i;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bmf_mods_lite.downloader.custom.ModelPathCache;
import java.io.File;
import java.util.Map;

/* loaded from: classes47.dex */
public class VqscoreLive {
    public final StringBuilder LIZ = new StringBuilder();
    public com.bytedance.bmf_mods_lite.downloader.custom.b LIZIZ;

    public void SetDownloadCallback(InterfaceC2304791F3i interfaceC2304791F3i) {
    }

    public VqscoreLive() {
        C461620Hwj.LIZ("New VqscoreLive");
    }

    public String GetDownloadedModelPath() {
        String strLIZ = ModelPathCache.LIZIZ.LIZ("vqscore");
        if (!TextUtils.isEmpty(strLIZ) && new File(strLIZ).exists()) {
            this.LIZ.setLength(0);
            this.LIZ.append(strLIZ);
            return this.LIZ.toString();
        }
        return "";
    }

    public void DownloadModel(Context context, Map<String, String> map) {
        if (map.containsKey("accessKey") && map.containsKey("host")) {
            C2304801F3j.LIZJ.LIZ = context.getApplicationContext();
            String strLIZ = ModelPathCache.LIZIZ.LIZ("vqscore");
            if (!TextUtils.isEmpty(strLIZ) && new File(strLIZ).exists()) {
                this.LIZ.setLength(0);
                this.LIZ.append(strLIZ);
                this.LIZ.getClass();
                throw null;
            }
            if (this.LIZIZ == null) {
                this.LIZIZ = new com.bytedance.bmf_mods_lite.downloader.custom.b();
            }
            this.LIZIZ.LIZ("vqscore", "VqscoreModelDir", this.LIZ, map, null, new C1FEE() { // from class: com.bytedance.bmf_mods_lite.b
                @Override // X.C1FEE
                public final void callback(int i) {
                    this.LIZ.getClass();
                }
            });
            return;
        }
        C461620Hwj.LIZIZ("host or accessKey not provided");
    }
}
