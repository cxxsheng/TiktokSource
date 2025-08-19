package com.ss.android.vesdk;

import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes30.dex */
public class VEPreloadNodeParam {
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final boolean LIZ = true;
    public String LJ = "";
    public String LJFF = "";

    public final TEBundle LIZ() {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("needReload", this.LIZ);
        tEBundleObtain.setLong("reqId", this.LIZIZ);
        tEBundleObtain.setLong("priority", this.LIZJ);
        tEBundleObtain.setLong("stickerId", this.LIZLLL);
        tEBundleObtain.setString("stickerPath", this.LJ);
        tEBundleObtain.setString("stickerTag", this.LJFF);
        return tEBundleObtain;
    }
}
