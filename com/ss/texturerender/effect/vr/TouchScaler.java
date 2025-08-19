package com.ss.texturerender.effect.vr;

import android.graphics.Matrix;
import android.view.ScaleGestureDetector;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: classes30.dex */
public class TouchScaler implements ScaleGestureDetector.OnScaleGestureListener {
    public int mTexType;
    public float curMaxScale = 4.0f;
    public float curMinScale = 0.2f;
    public Matrix matrix = new Matrix();
    public float[] values = new float[9];
    public final String LOG_TAG = TextureRenderLog.getLogTag(this);

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    public void start() {
    }

    public void stop() {
        this.matrix = new Matrix();
    }

    public float getScale() {
        this.matrix.getValues(this.values);
        return this.values[0];
    }

    public void setMaxScale(float f) {
        this.curMaxScale = Math.min(4.0f, Math.max(1.0f, f));
    }

    public void setMinScale(float f) {
        this.curMinScale = Math.max(0.2f, Math.min(1.0f, f));
    }

    public TouchScaler(int i) {
        this.mTexType = -1;
        this.mTexType = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onScale(android.view.ScaleGestureDetector r7) {
        /*
            r6 = this;
            float r5 = r7.getScaleFactor()
            float r4 = r6.getScale()
            float r3 = r6.curMaxScale
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 <= 0) goto L14
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 < 0) goto L26
        L14:
            float r1 = r6.curMinScale
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1e
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 > 0) goto L26
        L1e:
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 >= 0) goto L33
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L33
        L26:
            android.graphics.Matrix r2 = r6.matrix
            float r1 = r7.getFocusX()
            float r0 = r7.getFocusY()
            r2.postScale(r5, r5, r1, r0)
        L33:
            int r3 = r6.mTexType
            java.lang.String r2 = r6.LOG_TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "scaleFactor:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ",curScale:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.texturerender.TextureRenderLog.i(r3, r2, r0)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.vr.TouchScaler.onScale(android.view.ScaleGestureDetector):boolean");
    }
}
