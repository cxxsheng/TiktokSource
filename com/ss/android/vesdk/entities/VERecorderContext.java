package com.ss.android.vesdk.entities;

import O.O;
import android.content.Context;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.vesdk.VEConfigCenter;
import java.io.File;

/* loaded from: classes30.dex */
public class VERecorderContext {
    public int LIZIZ;
    public long LIZJ;
    public boolean LJ;
    public boolean LJI;
    public boolean LJIIIIZZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public String LIZ = "";
    public final int LIZLLL = UserPublishActiveness.INVALID_VALUE;
    public VERecordGraphType LJFF = VERecordGraphType.LV_GRAPH_TYPE;
    public int LJII = 5;
    public boolean LJIIIZ = true;

    public enum VERecordGraphType {
        LV_GRAPH_TYPE,
        AWESOME_GRAPH_TYPE,
        QR_CODE_GRAPH
    }

    public static class Builder {
        public final VERecorderContext LIZ = new VERecorderContext();

        public VERecorderContext build() {
            return this.LIZ;
        }

        public Builder setContext(Context context) {
            this.LIZ.getClass();
            return this;
        }

        public Builder setWorkSpace(String str) {
            String str2 = File.separator;
            if (!str.endsWith(str2)) {
                new StringBuilder();
                str = O.C(str, str2);
            }
            this.LIZ.LIZ = str;
            return this;
        }
    }

    public final TEBundle LIZ() {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setString("RecordDir", this.LIZ);
        tEBundleObtain.setInt("stopTimeoutInMS", this.LIZIZ);
        tEBundleObtain.setLong("effectAlgorithmRequirement", this.LIZJ);
        tEBundleObtain.setBool("sharedTextureStatus", false);
        tEBundleObtain.setBool("enableMakeUpBackground", false);
        tEBundleObtain.setInt("captureRenderMaxWidth", this.LIZLLL);
        tEBundleObtain.setInt("captureRenderFinalWidth", 0);
        if (VEConfigCenter.getInstance().getValue("ve_new_effect_algorithm_async", false).booleanValue()) {
            this.LJ = true;
        }
        tEBundleObtain.setBool("enableNewEffectAlgorithmAsync", this.LJ);
        tEBundleObtain.setInt("graphType", this.LJFF.ordinal());
        tEBundleObtain.setBool("disEnableEffectWhenNoUsed", this.LJI);
        tEBundleObtain.setInt("firstNFrameIntervalsAverageCnt", this.LJII);
        tEBundleObtain.setBool("CheckStatusWhenStopPreview", this.LJIIIIZZ);
        tEBundleObtain.setBool("detectionMode", this.LJIIJ);
        tEBundleObtain.setBool("OptFirstFrame", this.LJIIJJI);
        tEBundleObtain.setBool("enable3buffer", this.LJIIL);
        tEBundleObtain.setBool("enablePreloadEffectRes", this.LJIILIIL);
        tEBundleObtain.setBool("isNeedEffect", this.LJIIIZ);
        tEBundleObtain.setLong("renderWidth", this.LJIILJJIL);
        tEBundleObtain.setLong("renderHeight", this.LJIILL);
        return tEBundleObtain;
    }
}
