package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.h264.write.CAVLCWriter;
import java.io.IOException;

/* loaded from: classes41.dex */
public class ScalingList {
    public int[] scalingList;
    public boolean useDefaultScalingMatrixFlag;

    public String toString() {
        return "ScalingList{scalingList=" + this.scalingList + ", useDefaultScalingMatrixFlag=" + this.useDefaultScalingMatrixFlag + '}';
    }

    public void write(CAVLCWriter cAVLCWriter) throws IOException {
        int i = 0;
        if (this.useDefaultScalingMatrixFlag) {
            cAVLCWriter.writeSE(0, "SPS: ");
            return;
        }
        int i2 = 8;
        while (true) {
            if (i >= this.scalingList.length) {
                return;
            }
            cAVLCWriter.writeSE((r1[i] - i2) - 256, "SPS: ");
            i2 = this.scalingList[i];
            i++;
        }
    }

    public static ScalingList read(CAVLCReader cAVLCReader, int i) {
        boolean z;
        ScalingList scalingList = new ScalingList();
        scalingList.scalingList = new int[i];
        int se = 8;
        int i2 = 8;
        for (int i3 = 0; i3 < i; i3++) {
            if (se != 0) {
                se = ((cAVLCReader.readSE("deltaScale") + i2) + 256) % 256;
                if (i3 == 0 && se == 0) {
                    z = true;
                } else {
                    z = false;
                }
                scalingList.useDefaultScalingMatrixFlag = z;
            }
            int[] iArr = scalingList.scalingList;
            if (se != 0) {
                i2 = se;
            }
            iArr[i3] = i2;
        }
        return scalingList;
    }
}
