package com.ss.android.videoshop.widget;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class CropStrategy {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;

    public void extractFields(String str) {
        JSONObject jSONObject = new JSONObject(str);
        float f = (float) JSONObjectProtectorUtils.getDouble(jSONObject, "min_x");
        float f2 = 0.0f;
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.LIZ = f;
        float f3 = (float) JSONObjectProtectorUtils.getDouble(jSONObject, "max_x");
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        this.LIZIZ = f3;
        float f4 = (float) JSONObjectProtectorUtils.getDouble(jSONObject, "min_y");
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        this.LIZJ = f4;
        float f5 = (float) JSONObjectProtectorUtils.getDouble(jSONObject, "max_y");
        if (f5 >= 0.0f) {
            if (f5 > 1.0f) {
                f2 = 1.0f;
                f5 = f2;
            }
        } else {
            f5 = f2;
        }
        this.LIZLLL = f5;
    }
}
