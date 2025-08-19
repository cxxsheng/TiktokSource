package com.bytedance.ies.cutsame.veadapter;

import X.C333001Av;
import androidx.core.view.ViewCompat;
import com.google.gson.annotations.SerializedName;
import com.ss.android.vesdk.filterparam.VECanvasFilterParam;

/* loaded from: classes19.dex */
public class CanvasParam {
    public float blur;
    public String color;
    public int height;
    public String imagePath;

    @SerializedName("ratio")
    public String ratio;
    public String type;
    public int width;

    public VECanvasFilterParam toVECanvasFilterParam() {
        VECanvasFilterParam vECanvasFilterParam = new VECanvasFilterParam();
        if ("canvas_color".equals(this.type)) {
            vECanvasFilterParam.sourceType = VECanvasFilterParam.SourceType.COLOR.ordinal();
            vECanvasFilterParam.color = C333001Av.LIZ(this.color, ViewCompat.MEASURED_STATE_MASK);
            vECanvasFilterParam.radius = 0;
        } else {
            if ("canvas_image".equals(this.type)) {
                vECanvasFilterParam.sourceType = VECanvasFilterParam.SourceType.IMAGE.ordinal();
                vECanvasFilterParam.imagePath = this.imagePath;
                return vECanvasFilterParam;
            }
            if ("canvas_blur".equals(this.type)) {
                vECanvasFilterParam.sourceType = VECanvasFilterParam.SourceType.VIDEOFRAME.ordinal();
                vECanvasFilterParam.radius = (int) (this.blur * 14.0f);
                return vECanvasFilterParam;
            }
        }
        return vECanvasFilterParam;
    }
}
