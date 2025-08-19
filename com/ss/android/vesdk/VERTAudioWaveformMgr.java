package com.ss.android.vesdk;

import X.C1765120vvP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import java.lang.reflect.Array;

/* loaded from: classes30.dex */
public class VERTAudioWaveformMgr {
    public final int mAudioFormat;
    public final int mChannelNum;
    public long mNative;

    public int destroy() {
        long j = this.mNative;
        if (j == 0) {
            C1765120vvP.LIZJ("VERTAudioWaveformMgr", "destroy, mNative == 0");
            return -112;
        }
        int iDeleteRTAudioWaveformMgr = TEVideoUtils.deleteRTAudioWaveformMgr(j);
        this.mNative = 0L;
        return iDeleteRTAudioWaveformMgr;
    }

    public int finish() {
        long j = this.mNative;
        if (j == 0) {
            C1765120vvP.LIZJ("VERTAudioWaveformMgr", "finish, mNative == 0");
            return -112;
        }
        return TEVideoUtils.rtAudioWaveformFinish(j);
    }

    public int reset() {
        long j = this.mNative;
        if (j == 0) {
            C1765120vvP.LIZJ("VERTAudioWaveformMgr", "reset, mNative == 0");
            return -112;
        }
        return TEVideoUtils.rtAudioWaveformReset(j);
    }

    public int getRemainedPoints(float[] fArr, int i, int i2) {
        long j = this.mNative;
        if (j == 0) {
            C1765120vvP.LIZJ("VERTAudioWaveformMgr", "getRemainedPoints, mNative == 0");
            return -112;
        }
        return TEVideoUtils.rtAudioWaveformGetPoints(j, fArr, i, i2);
    }

    public int process(float[] fArr, int i, int i2) {
        if (this.mNative == 0) {
            C1765120vvP.LIZJ("VERTAudioWaveformMgr", "process, mNative == 0");
            return -112;
        }
        int i3 = this.mChannelNum;
        if (i3 >= 0 && i2 >= 0 && i2 * i3 <= fArr.length - i && this.mAudioFormat == 4) {
            float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, i3, i2);
            int i4 = 0;
            while (true) {
                int i5 = this.mChannelNum;
                if (i4 < i5) {
                    for (int i6 = 0; i6 < i2; i6++) {
                        fArr2[i4][i6] = fArr[(this.mChannelNum * i6) + i4 + i];
                    }
                    i4++;
                } else {
                    return TEVideoUtils.rtAudioWaveformProcess(this.mNative, fArr2, i5, i2);
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("process param error mChannelNum ");
            sb.append(this.mChannelNum);
            sb.append(", bufSize ");
            sb.append(fArr.length);
            sb.append(", offset ");
            sb.append(i);
            sb.append(", frameNum ");
            sb.append(i2);
            sb.append(", mAudioFormat ");
            sb.append(this.mAudioFormat);
            C1765120vvP.LIZJ("VERTAudioWaveformMgr", StringBuilderCache.release(sb));
            return -100;
        }
    }

    public int process(short[] sArr, int i, int i2) {
        if (this.mNative == 0) {
            C1765120vvP.LIZJ("VERTAudioWaveformMgr", "process, mNative == 0");
            return -112;
        }
        int i3 = this.mChannelNum;
        if (i3 >= 0 && i2 >= 0 && i2 * i3 <= sArr.length - i && this.mAudioFormat == 2) {
            float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, i3, i2);
            int i4 = 0;
            while (true) {
                int i5 = this.mChannelNum;
                if (i4 < i5) {
                    for (int i6 = 0; i6 < i2; i6++) {
                        fArr[i4][i6] = sArr[((this.mChannelNum * i6) + i4) + i] / 32767.0f;
                    }
                    i4++;
                } else {
                    return TEVideoUtils.rtAudioWaveformProcess(this.mNative, fArr, i5, i2);
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("process param error mChannelNum ");
            sb.append(this.mChannelNum);
            sb.append(", bufSize ");
            sb.append(sArr.length);
            sb.append(", offset ");
            sb.append(i);
            sb.append(", frameNum ");
            sb.append(i2);
            sb.append(", mAudioFormat ");
            sb.append(this.mAudioFormat);
            C1765120vvP.LIZJ("VERTAudioWaveformMgr", StringBuilderCache.release(sb));
            return -100;
        }
    }

    public VERTAudioWaveformMgr(int i, int i2, int i3, float f, int i4) {
        this.mNative = TEVideoUtils.createRTAudioWaveformMgr(i2, i3, f, i4);
        this.mChannelNum = i2;
        this.mAudioFormat = i;
    }
}
