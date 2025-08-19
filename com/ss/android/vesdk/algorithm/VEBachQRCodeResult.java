package com.ss.android.vesdk.algorithm;

import X.C1764190vtu;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class VEBachQRCodeResult extends VEScanResult {
    public int bodyCount;
    public Bitmap currentFrame;
    public int currentFrameHeight;
    public int currentFrameWidth;
    public int faceCount;
    public int mCodeType;
    public String sourceImageKey;
    public float zoomRefactor;
    public String mResult = "";
    public float[][] mLocation = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 4, 2);
    public float cameraProcessFPS = -1.0f;
    public float avgTimeForQRCodeMs = -1.0f;
    public float avgTimeForNonQRCodeMs = -1.0f;
    public long algorithmInitCostTime = -1;
    public long totalSendFrameCostTime = -1;
    public long beforeAlgorithmDuring = -1;
    public long algorithmDuring = -1;
    public long afterAlgorithmDuring = -1;
    public List<Float> faceRectF = new ArrayList();
    public List<Float> bodyRectF = new ArrayList();
    public int left = 0;
    public int right = 0;
    public int top = 0;
    public int bottom = 0;
    public boolean isFromBach = true;

    public long getAfterAlgorithmDuring() {
        return this.afterAlgorithmDuring;
    }

    public long getAlgorithmDuring() {
        return this.algorithmDuring;
    }

    public long getAlgorithmInitCostTime() {
        return this.algorithmInitCostTime;
    }

    public float getAvgTimeForNonQRCodeMs() {
        return this.avgTimeForNonQRCodeMs;
    }

    public float getAvgTimeForQRCodeMs() {
        return this.avgTimeForQRCodeMs;
    }

    public long getBeforeAlgorithmDuring() {
        return this.beforeAlgorithmDuring;
    }

    public int getBodyCount() {
        return this.bodyCount;
    }

    public List<Float> getBodyRectF() {
        return this.bodyRectF;
    }

    public int getBottom() {
        return this.bottom;
    }

    public float getCameraProcessFPS() {
        return this.cameraProcessFPS;
    }

    public int getCodeType() {
        return this.mCodeType;
    }

    public Bitmap getCurrentFrame() {
        return this.currentFrame;
    }

    public int getCurrentFrameHeight() {
        return this.currentFrameHeight;
    }

    public int getCurrentFrameWidth() {
        return this.currentFrameWidth;
    }

    public int getFaceCount() {
        return this.faceCount;
    }

    public List<Float> getFaceRectF() {
        return this.faceRectF;
    }

    public boolean getIsFromBach() {
        return this.isFromBach;
    }

    public int getLeft() {
        return this.left;
    }

    public float[][] getLocation() {
        return this.mLocation;
    }

    public String getResult() {
        return this.mResult;
    }

    public int getRight() {
        return this.right;
    }

    public String getSourceImageKey() {
        return this.sourceImageKey;
    }

    public int getTop() {
        return this.top;
    }

    public long getTotalSendFrameCostTime() {
        return this.totalSendFrameCostTime;
    }

    public float getZoomRefactor() {
        return this.zoomRefactor;
    }

    public VEBachQRCodeResult() {
        this.type = 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBachQRCodeResult{mResult='");
        sb.append(this.mResult);
        sb.append('\'');
        sb.append(", mCodeType=");
        sb.append(this.mCodeType);
        sb.append(", zoomRefactor=");
        sb.append(this.zoomRefactor);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(", isFromBach=");
        sb.append(this.isFromBach);
        sb.append(", currentFrameWidth=");
        sb.append(this.currentFrameWidth);
        sb.append(", currentFrameHeight=");
        sb.append(this.currentFrameHeight);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAfterAlgorithmDuring(long j) {
        this.afterAlgorithmDuring = j;
    }

    public void setAlgorithmDuring(long j) {
        this.algorithmDuring = j;
    }

    public void setAlgorithmInitCostTime(long j) {
        this.algorithmInitCostTime = j;
    }

    public void setAvgTimeForNonQRCodeMs(float f) {
        this.avgTimeForNonQRCodeMs = f;
    }

    public void setAvgTimeForQRCodeMs(float f) {
        this.avgTimeForQRCodeMs = f;
    }

    public void setBeforeAlgorithmDuring(long j) {
        this.beforeAlgorithmDuring = j;
    }

    public void setBodyCount(int i) {
        this.bodyCount = i;
    }

    public void setBodyRectF(List<Float> list) {
        this.bodyRectF = list;
    }

    public void setBottom(int i) {
        this.bottom = i;
    }

    public void setCameraProcessFPS(float f) {
        this.cameraProcessFPS = f;
    }

    public void setCodeType(int i) {
        this.mCodeType = i;
    }

    public void setCurrentFrame(Bitmap bitmap) {
        this.currentFrame = bitmap;
    }

    public void setCurrentFrameHeight(int i) {
        this.currentFrameHeight = i;
    }

    public void setCurrentFrameWidth(int i) {
        this.currentFrameWidth = i;
    }

    public void setFaceCount(int i) {
        this.faceCount = i;
    }

    public void setFaceRectF(List<Float> list) {
        this.faceRectF = list;
    }

    public void setIsFromBach(boolean z) {
        this.isFromBach = z;
    }

    public void setLeft(int i) {
        this.left = i;
    }

    public void setLocation(float[][] fArr) {
        this.mLocation = fArr;
    }

    public void setResult(String str) {
        this.mResult = str;
    }

    public void setRight(int i) {
        this.right = i;
    }

    public void setSourceImageKey(String str) {
        this.sourceImageKey = str;
    }

    public void setTop(int i) {
        this.top = i;
    }

    public void setTotalSendFrameCostTime(long j) {
        this.totalSendFrameCostTime = j;
    }

    public void setZoomRefactor(float f) {
        this.zoomRefactor = f;
    }

    public static List<VEBachQRCodeResult> makeList(byte[] bArr) {
        C1764190vtu c1764190vtu = new C1764190vtu(bArr);
        int iLIZJ = c1764190vtu.LIZJ();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iLIZJ; i++) {
            arrayList.add(_fromTEParcel(c1764190vtu, true));
        }
        return arrayList;
    }

    public static VEBachQRCodeResult fromCameraParcel(byte[] bArr, ByteBuffer byteBuffer) {
        int i;
        int i2;
        VEBachQRCodeResult vEBachQRCodeResult_fromTEParcel = _fromTEParcel(new C1764190vtu(bArr), false);
        if (byteBuffer != null && (i = vEBachQRCodeResult_fromTEParcel.currentFrameHeight) > 0 && (i2 = vEBachQRCodeResult_fromTEParcel.currentFrameWidth) > 0) {
            vEBachQRCodeResult_fromTEParcel.setCurrentFrame(VEFrame.createByteBufferFrame(byteBuffer, i2, i, 0, 0L, VEFrame.ETEPixelFormat.TEPixFmt_RGBA8).toBitmap());
        }
        return vEBachQRCodeResult_fromTEParcel;
    }

    public static VEBachQRCodeResult _fromTEParcel(C1764190vtu c1764190vtu, boolean z) {
        String strLJFF;
        VEBachQRCodeResult vEBachQRCodeResult = new VEBachQRCodeResult();
        vEBachQRCodeResult.setRetCode(c1764190vtu.LIZJ());
        vEBachQRCodeResult.setCodeType(c1764190vtu.LIZJ());
        vEBachQRCodeResult.setZoomRefactor(c1764190vtu.LIZIZ());
        int iLIZJ = c1764190vtu.LIZJ();
        int iLIZJ2 = c1764190vtu.LIZJ();
        vEBachQRCodeResult.setCurrentFrameHeight(iLIZJ);
        vEBachQRCodeResult.setCurrentFrameWidth(iLIZJ2);
        float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 4, 2);
        boolean z2 = false;
        for (int i = 0; i < 4; i++) {
            fArr[i][0] = c1764190vtu.LIZIZ();
            fArr[i][1] = c1764190vtu.LIZIZ();
        }
        vEBachQRCodeResult.setCameraProcessFPS(c1764190vtu.LIZIZ());
        vEBachQRCodeResult.setAvgTimeForQRCodeMs(c1764190vtu.LIZIZ());
        vEBachQRCodeResult.setAvgTimeForNonQRCodeMs(c1764190vtu.LIZIZ());
        vEBachQRCodeResult.setAlgorithmInitCostTime(c1764190vtu.LJ().longValue());
        vEBachQRCodeResult.setTotalSendFrameCostTime(c1764190vtu.LJ().longValue());
        vEBachQRCodeResult.setBeforeAlgorithmDuring(c1764190vtu.LJ().longValue());
        vEBachQRCodeResult.setAlgorithmDuring(c1764190vtu.LJ().longValue());
        vEBachQRCodeResult.setAfterAlgorithmDuring(c1764190vtu.LJ().longValue());
        int iLIZJ3 = c1764190vtu.LIZJ();
        vEBachQRCodeResult.setFaceCount(iLIZJ3);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < iLIZJ3 * 4; i2++) {
            arrayList.add(Float.valueOf(c1764190vtu.LIZIZ()));
        }
        vEBachQRCodeResult.setFaceRectF(arrayList);
        int iLIZJ4 = c1764190vtu.LIZJ();
        vEBachQRCodeResult.setBodyCount(iLIZJ4);
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < iLIZJ4 * 4; i3++) {
            arrayList2.add(Float.valueOf(c1764190vtu.LIZIZ()));
        }
        vEBachQRCodeResult.setBodyRectF(arrayList2);
        if (z) {
            strLJFF = c1764190vtu.LJI(c1764190vtu.LIZJ());
            if (iLIZJ2 > 0 && iLIZJ > 0) {
                vEBachQRCodeResult.setSourceImageKey(c1764190vtu.LJI(c1764190vtu.LIZJ()));
            }
        } else {
            strLJFF = c1764190vtu.LJFF();
        }
        int iLIZJ5 = c1764190vtu.LIZJ();
        int iLIZJ6 = c1764190vtu.LIZJ();
        int iLIZJ7 = c1764190vtu.LIZJ();
        int iLIZJ8 = c1764190vtu.LIZJ();
        if (c1764190vtu.LIZJ() != 0) {
            z2 = true;
        }
        vEBachQRCodeResult.setIsFromBach(z2);
        if (!vEBachQRCodeResult.isFromBach) {
            vEBachQRCodeResult.setLeft(iLIZJ5);
            vEBachQRCodeResult.setRight(iLIZJ6);
            vEBachQRCodeResult.setTop(iLIZJ7);
            vEBachQRCodeResult.setBottom(iLIZJ8);
        }
        vEBachQRCodeResult.setResult(strLJFF);
        vEBachQRCodeResult.setLocation(fArr);
        return vEBachQRCodeResult;
    }

    public static VEBachQRCodeResult fromCameraParcelThirdParty(byte[] bArr, ByteBuffer byteBuffer, int i) {
        int i2;
        int i3;
        VEBachQRCodeResult vEBachQRCodeResult_fromTEParcelThird = _fromTEParcelThird(new C1764190vtu(bArr), false, 0);
        if (byteBuffer != null && (i2 = vEBachQRCodeResult_fromTEParcelThird.currentFrameHeight) > 0 && (i3 = vEBachQRCodeResult_fromTEParcelThird.currentFrameWidth) > 0) {
            vEBachQRCodeResult_fromTEParcelThird.setCurrentFrame(VEFrame.createByteBufferFrame(byteBuffer, i3, i2, 0, 0L, VEFrame.ETEPixelFormat.TEPixFmt_RGBA8).toBitmap());
        }
        return vEBachQRCodeResult_fromTEParcelThird;
    }

    public static VEBachQRCodeResult _fromTEParcelThird(C1764190vtu c1764190vtu, boolean z, int i) {
        String strLJFF;
        VEBachQRCodeResult vEBachQRCodeResult = new VEBachQRCodeResult();
        vEBachQRCodeResult.setRetCode(c1764190vtu.LIZJ());
        vEBachQRCodeResult.setCodeType(c1764190vtu.LIZJ());
        vEBachQRCodeResult.setZoomRefactor(c1764190vtu.LIZIZ());
        int iLIZJ = c1764190vtu.LIZJ();
        int iLIZJ2 = c1764190vtu.LIZJ();
        vEBachQRCodeResult.setCurrentFrameHeight(iLIZJ);
        vEBachQRCodeResult.setCurrentFrameWidth(iLIZJ2);
        if (z) {
            strLJFF = c1764190vtu.LJI(c1764190vtu.LIZJ());
            if (iLIZJ2 > 0 && iLIZJ > 0) {
                vEBachQRCodeResult.setSourceImageKey(c1764190vtu.LJI(c1764190vtu.LIZJ()));
            }
        } else {
            strLJFF = c1764190vtu.LJFF();
        }
        vEBachQRCodeResult.setResult(strLJFF);
        vEBachQRCodeResult.setLeft(c1764190vtu.LIZJ());
        vEBachQRCodeResult.setRight(c1764190vtu.LIZJ());
        vEBachQRCodeResult.setTop(c1764190vtu.LIZJ());
        vEBachQRCodeResult.setBottom(c1764190vtu.LIZJ());
        vEBachQRCodeResult.setIsFromBach(c1764190vtu.LIZ());
        return vEBachQRCodeResult;
    }
}
