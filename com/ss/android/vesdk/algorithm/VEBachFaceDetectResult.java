package com.ss.android.vesdk.algorithm;

import X.C1764190vtu;
import X.C699010RNg;
import com.ss.android.vesdk.VERectF;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class VEBachFaceDetectResult extends VEScanResult {
    public List<C699010RNg> points;
    public VERectF rect;
    public float score;

    public List<C699010RNg> getPoints() {
        return this.points;
    }

    public VERectF getRect() {
        return this.rect;
    }

    public float getScore() {
        return this.score;
    }

    public void setPoints(List<C699010RNg> list) {
        this.points = list;
    }

    public void setRect(VERectF vERectF) {
        this.rect = vERectF;
    }

    public void setScore(float f) {
        this.score = f;
    }

    public static VEBachFaceDetectResult fromCameraParcel(byte[] bArr) {
        C1764190vtu c1764190vtu = new C1764190vtu(bArr);
        VEBachFaceDetectResult vEBachFaceDetectResult = new VEBachFaceDetectResult();
        float fLIZIZ = c1764190vtu.LIZIZ();
        float fLIZIZ2 = c1764190vtu.LIZIZ();
        vEBachFaceDetectResult.setRect(new VERectF(fLIZIZ, fLIZIZ2, Math.abs(c1764190vtu.LIZIZ() - fLIZIZ), Math.abs(c1764190vtu.LIZIZ() - fLIZIZ2)));
        vEBachFaceDetectResult.setScore(c1764190vtu.LIZIZ());
        int iLIZJ = c1764190vtu.LIZJ();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iLIZJ; i++) {
            arrayList.add(new C699010RNg(c1764190vtu.LIZIZ(), c1764190vtu.LIZIZ()));
        }
        vEBachFaceDetectResult.setPoints(arrayList);
        return vEBachFaceDetectResult;
    }
}
