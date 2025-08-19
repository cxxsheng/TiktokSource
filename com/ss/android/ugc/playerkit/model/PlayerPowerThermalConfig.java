package com.ss.android.ugc.playerkit.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes36.dex */
public class PlayerPowerThermalConfig {
    public CurveParamFactor curveParamFactor;
    public boolean enableAdjustBrSelect;
    public boolean enableAdjustPreRender;
    public boolean enableAdjustSr;
    public boolean enableAdjustTextureRender;
    public SrFactor srFactor;

    public static class SrFactor {
        public float lightThermalSrFactor;
        public float lowPowerSrFactor;
        public float moderateThermalSrFactor;
        public float severeThermalSrFactor;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SrFactor{lowPowerSrFactor=");
            sb.append(this.lowPowerSrFactor);
            sb.append(", lightThermalSrFactor=");
            sb.append(this.lightThermalSrFactor);
            sb.append(", moderateThermalSrFactor=");
            sb.append(this.moderateThermalSrFactor);
            sb.append(", severeThermalSrFactor=");
            sb.append(this.severeThermalSrFactor);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class CurveParamFactor {
        public List<Float> lightThermalParamFactor;
        public List<Float> lowPowerParamFactor;
        public List<Float> moderateThermalParamFactor;
        public List<Float> severeThermalParamFactor;

        public String toString() {
            String string;
            String string2;
            String string3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CurveParamFactor{lowPowerParamFactor=");
            List<Float> list = this.lowPowerParamFactor;
            String string4 = "null";
            if (list == null) {
                string = "null";
            } else {
                string = Arrays.toString(list.toArray());
            }
            sb.append(string);
            sb.append(", lightThermalParamFactor=");
            List<Float> list2 = this.lightThermalParamFactor;
            if (list2 == null) {
                string2 = "null";
            } else {
                string2 = Arrays.toString(list2.toArray());
            }
            sb.append(string2);
            sb.append(", moderateThermalParamFactor=");
            List<Float> list3 = this.moderateThermalParamFactor;
            if (list3 == null) {
                string3 = "null";
            } else {
                string3 = Arrays.toString(list3.toArray());
            }
            sb.append(string3);
            sb.append(", severeThermalParamFactor=");
            List<Float> list4 = this.severeThermalParamFactor;
            if (list4 != null) {
                string4 = Arrays.toString(list4.toArray());
            }
            sb.append(string4);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerPowerThermalConfig{enableAdjustSr=");
        sb.append(this.enableAdjustSr);
        sb.append(", srFactor=");
        sb.append(this.srFactor);
        sb.append(", enableAdjustBrSelect=");
        sb.append(this.enableAdjustBrSelect);
        sb.append(", curveParamFactor=");
        sb.append(this.curveParamFactor);
        sb.append(", enableAdjustTextureRender=");
        sb.append(this.enableAdjustTextureRender);
        sb.append(", enableAdjustPreRender=");
        sb.append(this.enableAdjustPreRender);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static boolean isCurveParamFactorValid(CurveParamFactor curveParamFactor) {
        List<Float> list;
        List<Float> list2;
        List<Float> list3;
        List<Float> list4;
        if (curveParamFactor != null && (list = curveParamFactor.lowPowerParamFactor) != null && list.size() == 5 && (list2 = curveParamFactor.lightThermalParamFactor) != null && list2.size() == 5 && (list3 = curveParamFactor.moderateThermalParamFactor) != null && list3.size() == 5 && (list4 = curveParamFactor.severeThermalParamFactor) != null && list4.size() == 5) {
            return true;
        }
        return false;
    }
}
