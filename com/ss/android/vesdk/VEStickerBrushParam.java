package com.ss.android.vesdk;

/* loaded from: classes30.dex */
public class VEStickerBrushParam {
    public TEBrushSavePngCallback savePngCallback;
    public TEBrushTouchParam[] touchBatchParams;
    public float[] touchParam;
    public String[] transformParams;
    public long brushOption = 0;
    public String brushResPath = "";
    public String brushParam = "";
    public String pngPath = "";
    public String resourceId = "";

    public interface TEBrushSavePngCallback {
        void onSaveResult(String str, boolean z);
    }

    public class TEBrushTouchParam {
        public float dx;
        public float dy;
        public float factor;
        public float x;
        public float y;

        public TEBrushTouchParam() {
        }
    }
}
