package com.ss.android.vesdk.faceinfo;

import X.C1764190vtu;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes30.dex */
public class VESkeletonInfo {
    public VESkeleton[] info;
    public int orient;

    public VESkeleton[] getInfo() {
        return this.info;
    }

    public int getOrient() {
        return this.orient;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VESkeletonInfo{orient=");
        sb.append(this.orient);
        sb.append(", info=");
        sb.append(Arrays.toString(this.info));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setInfo(VESkeleton[] vESkeletonArr) {
        this.info = vESkeletonArr;
    }

    public void setOrient(int i) {
        this.orient = i;
    }

    public static VESkeletonInfo convert(byte[] bArr) {
        VESkeleton[] vESkeletonArr = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        C1764190vtu c1764190vtu = new C1764190vtu(bArr);
        VESkeletonInfo vESkeletonInfo = new VESkeletonInfo();
        vESkeletonInfo.setOrient(c1764190vtu.LIZJ());
        int iLIZJ = c1764190vtu.LIZJ();
        if (iLIZJ > 0) {
            vESkeletonArr = new VESkeleton[iLIZJ];
            for (int i = 0; i < iLIZJ; i++) {
                VESkeleton vESkeleton = new VESkeleton();
                vESkeleton.setID(c1764190vtu.LIZJ());
                vESkeleton.setRect(new RectF(c1764190vtu.LIZIZ(), c1764190vtu.LIZIZ(), c1764190vtu.LIZIZ(), c1764190vtu.LIZIZ()));
                int iLIZJ2 = c1764190vtu.LIZJ();
                if (iLIZJ2 > 0) {
                    PointF[] pointFArr = new PointF[iLIZJ2];
                    int i2 = 0;
                    do {
                        pointFArr[i2] = new PointF(c1764190vtu.LIZIZ(), c1764190vtu.LIZIZ());
                        c1764190vtu.LIZJ();
                        c1764190vtu.LIZIZ();
                        i2++;
                    } while (i2 < iLIZJ2);
                    vESkeleton.setPoints(pointFArr);
                }
                vESkeletonArr[i] = vESkeleton;
            }
        }
        vESkeletonInfo.setInfo(vESkeletonArr);
        return vESkeletonInfo;
    }

    public static VESkeletonInfo convert(byte[][] bArr) {
        VESkeleton[] vESkeletonArr = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        C1764190vtu c1764190vtu = new C1764190vtu(bArr[0]);
        VESkeletonInfo vESkeletonInfo = new VESkeletonInfo();
        vESkeletonInfo.setOrient(c1764190vtu.LIZJ());
        int iLIZJ = c1764190vtu.LIZJ();
        if (iLIZJ > 0) {
            vESkeletonArr = new VESkeleton[iLIZJ];
            for (int i = 0; i < iLIZJ; i++) {
                VESkeleton vESkeleton = new VESkeleton();
                vESkeleton.setID(c1764190vtu.LIZJ());
                vESkeleton.setRect(new RectF(c1764190vtu.LIZIZ(), c1764190vtu.LIZIZ(), c1764190vtu.LIZIZ(), c1764190vtu.LIZIZ()));
                int iLIZJ2 = c1764190vtu.LIZJ();
                if (iLIZJ2 > 0) {
                    PointF[] pointFArr = new PointF[iLIZJ2];
                    int i2 = 0;
                    do {
                        pointFArr[i2] = new PointF(c1764190vtu.LIZJ(), c1764190vtu.LIZJ());
                        c1764190vtu.LIZ();
                        c1764190vtu.LIZIZ();
                        i2++;
                    } while (i2 < iLIZJ2);
                    vESkeleton.setPoints(pointFArr);
                }
                vESkeletonArr[i] = vESkeleton;
            }
        }
        vESkeletonInfo.setInfo(vESkeletonArr);
        return vESkeletonInfo;
    }

    public static VESkeletonInfo convert(SkeletonInfo skeletonInfo) {
        if (skeletonInfo == null) {
            return null;
        }
        VESkeletonInfo vESkeletonInfo = new VESkeletonInfo();
        VESkeleton[] vESkeletonArr = new VESkeleton[skeletonInfo.getInfo().length];
        Skeleton[] info = skeletonInfo.getInfo();
        int length = info.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Skeleton skeleton = info[i];
            VESkeleton vESkeleton = new VESkeleton();
            vESkeleton.setID(skeleton.getID());
            vESkeleton.setRect(skeleton.getRect());
            vESkeleton.setPoints(skeleton.getPoints());
            vESkeletonArr[i2] = vESkeleton;
            i++;
            i2++;
        }
        vESkeletonInfo.setInfo(vESkeletonArr);
        return vESkeletonInfo;
    }
}
