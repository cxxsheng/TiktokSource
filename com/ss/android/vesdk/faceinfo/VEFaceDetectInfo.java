package com.ss.android.vesdk.faceinfo;

import X.C1763950vtW;
import X.C1764190vtu;
import X.C1764200vtv;
import X.C1765120vvP;
import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class VEFaceDetectInfo {
    public int faceCount;
    public C1763950vtW[] info;
    public C1764190vtu parcelWrapper;

    public C1763950vtW[] getInfo() {
        return this.info;
    }

    public void readFromParcel() {
        this.faceCount = this.parcelWrapper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("face count = ");
        sb.append(this.faceCount);
        C1765120vvP.LIZ("VEFaceDetectInfo", StringBuilderCache.release(sb));
        this.info = new C1763950vtW[this.faceCount];
        for (int i = 0; i < this.faceCount; i++) {
            C1763950vtW c1763950vtW = new C1763950vtW();
            C1764190vtu c1764190vtu = this.parcelWrapper;
            c1763950vtW.LIZJ = c1764190vtu;
            if (c1764190vtu != null) {
                c1763950vtW.LIZ = new Rect(c1764190vtu.LIZJ(), c1764190vtu.LIZJ(), c1764190vtu.LIZJ(), c1764190vtu.LIZJ());
                c1763950vtW.LIZIZ = c1763950vtW.LIZJ.LIZIZ();
                c1763950vtW.LIZJ.LJII(106);
                C1764190vtu c1764190vtu2 = c1763950vtW.LIZJ;
                c1764190vtu2.getClass();
                int i2 = 0;
                do {
                    c1764190vtu2.LIZIZ();
                    i2++;
                } while (i2 < 106);
                c1763950vtW.LIZJ.LIZIZ();
                c1763950vtW.LIZJ.LIZIZ();
                c1763950vtW.LIZJ.LIZIZ();
                c1763950vtW.LIZJ.LIZIZ();
                c1763950vtW.LIZJ.LIZJ();
                c1763950vtW.LIZJ.LIZJ();
                c1763950vtW.LIZJ.LIZJ();
            }
            this.info[i] = c1763950vtW;
        }
        int iLIZJ = this.parcelWrapper.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("faceExtFlag = ");
        sb2.append(iLIZJ);
        C1765120vvP.LIZ("VEFaceDetectInfo", StringBuilderCache.release(sb2));
        if (iLIZJ == 0) {
            return;
        }
        for (int i3 = 0; i3 < this.faceCount; i3++) {
            C1764200vtv c1764200vtv = new C1764200vtv();
            C1764190vtu c1764190vtu3 = this.parcelWrapper;
            c1764200vtv.LJ = c1764190vtu3;
            c1764200vtv.LJFF = iLIZJ;
            if (c1764190vtu3 != null) {
                if ((iLIZJ & 1) != 0) {
                    c1764190vtu3.LIZJ();
                    c1764200vtv.LIZ = c1764200vtv.LJ.LJII(22);
                    c1764200vtv.LJ.LJII(22);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("first left eye point = ");
                    sb3.append(c1764200vtv.LIZ[0].x);
                    sb3.append(" X ");
                    sb3.append(c1764200vtv.LIZ[0].y);
                    C1765120vvP.LIZ("FaceExtInfo", StringBuilderCache.release(sb3));
                }
                if ((c1764200vtv.LJFF & 2) != 0) {
                    c1764200vtv.LJ.LIZJ();
                    c1764200vtv.LIZIZ = c1764200vtv.LJ.LJII(13);
                    c1764200vtv.LJ.LJII(13);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("first left eyebrow point = ");
                    sb4.append(c1764200vtv.LIZIZ[0].x);
                    sb4.append(" X ");
                    sb4.append(c1764200vtv.LIZIZ[0].y);
                    C1765120vvP.LIZ("FaceExtInfo", StringBuilderCache.release(sb4));
                }
                if ((c1764200vtv.LJFF & 4) != 0) {
                    c1764200vtv.LJ.LIZJ();
                    c1764200vtv.LIZJ = c1764200vtv.LJ.LJII(64);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("first lip point = ");
                    sb5.append(c1764200vtv.LIZJ[0].x);
                    sb5.append(" X ");
                    sb5.append(c1764200vtv.LIZJ[0].y);
                    C1765120vvP.LIZ("FaceExtInfo", StringBuilderCache.release(sb5));
                }
                if ((c1764200vtv.LJFF & 8) != 0) {
                    c1764200vtv.LJ.LIZJ();
                    c1764200vtv.LIZLLL = c1764200vtv.LJ.LJII(20);
                    c1764200vtv.LJ.LJII(20);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("first left iris point = ");
                    sb6.append(c1764200vtv.LIZLLL[0].x);
                    sb6.append(" X ");
                    sb6.append(c1764200vtv.LIZLLL[0].y);
                    C1765120vvP.LIZ("FaceExtInfo", StringBuilderCache.release(sb6));
                }
            }
            this.info[i3].getClass();
        }
    }

    public void setInfo(C1763950vtW[] c1763950vtWArr) {
        this.info = c1763950vtWArr;
    }

    public void setParcelWrapper(C1764190vtu c1764190vtu) {
        this.parcelWrapper = c1764190vtu;
    }

    public static VEFaceDetectInfo covert(FaceDetectInfo faceDetectInfo) {
        if (faceDetectInfo != null && faceDetectInfo.getInfo() != null) {
            VEFaceDetectInfo vEFaceDetectInfo = new VEFaceDetectInfo();
            C1763950vtW[] c1763950vtWArr = new C1763950vtW[faceDetectInfo.getInfo().length];
            FaceDetect[] info = faceDetectInfo.getInfo();
            int length = info.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                FaceDetect faceDetect = info[i];
                C1763950vtW c1763950vtW = new C1763950vtW();
                c1763950vtW.LIZ = faceDetect.getRect();
                faceDetect.getPoints();
                faceDetect.getAction();
                faceDetect.getEyeDistance();
                if (faceDetect.getFaceExtInfo() != null) {
                    new C1764200vtv();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                    faceDetect.getFaceExtInfo();
                }
                faceDetect.getFaceID();
                faceDetect.getPitch();
                faceDetect.getPointVisibility();
                faceDetect.getRoll();
                faceDetect.getYaw();
                c1763950vtW.LIZIZ = faceDetect.getScore();
                faceDetect.getTrackCount();
                c1763950vtWArr[i2] = c1763950vtW;
                i++;
                i2++;
            }
            vEFaceDetectInfo.setInfo(c1763950vtWArr);
            return vEFaceDetectInfo;
        }
        return null;
    }
}
