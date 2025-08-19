package com.ss.avframework.livestreamv2.filter;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.effect.SEIPayloadProcessor;
import com.ss.avframework.utils.AVLog;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class AlgorithmProcessor {
    public int lastSwitchStatus;
    public int mixStream;
    public int roiTagSwitch;
    public SEIPayloadProcessor seiPayloadProcessor;
    public int switchChanged;
    public int tagsCount;
    public int vqscoreTagSwitch;
    public int[] switchList = new int[4];
    public int[] switchListTemp = new int[4];
    public final int version = 1;
    public int frameWidth = -1;
    public int frameHeight = -1;
    public int roiLeft = -1;
    public int roiRight = -1;
    public int roiTop = -1;
    public int roiBottom = -1;
    public float vqscoreLive = 0.1f;
    public float noiseLive = 0.1f;
    public float fakeResolution = 0.1f;
    public float fakeResolutionAvg = 0.1f;

    public ByteBuffer getSEIPayload() {
        SEIPayloadProcessor sEIPayloadProcessor = this.seiPayloadProcessor;
        if (sEIPayloadProcessor != null) {
            return sEIPayloadProcessor.DumpSEIPayload();
        }
        return null;
    }

    public void release() {
        if (this.seiPayloadProcessor != null) {
            AVLog.ioi("AlgorithmProcessor", "release AlgorithmProcessor()");
            this.seiPayloadProcessor.release();
            this.seiPayloadProcessor = null;
        }
    }

    public AlgorithmProcessor() {
        if (this.seiPayloadProcessor == null) {
            AVLog.ioi("AlgorithmProcessor", "create AlgorithmProcessor()");
            SEIPayloadProcessor sEIPayloadProcessor = new SEIPayloadProcessor();
            this.seiPayloadProcessor = sEIPayloadProcessor;
            sEIPayloadProcessor.writeHeaderSwitchChanged(0);
            this.seiPayloadProcessor.writeTagExtraType(8);
        }
    }

    public void setSwitchChanged(int i) {
        this.switchChanged = i;
        this.seiPayloadProcessor.writeHeaderSwitchChanged(i);
    }

    public boolean setMixStream(int i) {
        if (this.mixStream == i) {
            return false;
        }
        this.mixStream = i;
        this.seiPayloadProcessor.writeHeaderMixStream(i);
        return true;
    }

    private int getSwitchListCurrentStatus(int[] iArr) {
        int iPow = 0;
        for (int i = 0; i < iArr.length; i++) {
            iPow += ((int) Math.pow(10.0d, i)) * iArr[i];
        }
        return iPow;
    }

    public void setSEIPayload(ByteBuffer byteBuffer, int i) {
        SEIPayloadProcessor sEIPayloadProcessor = this.seiPayloadProcessor;
        if (sEIPayloadProcessor != null) {
            sEIPayloadProcessor.LoadSEIPayload(byteBuffer, i);
        }
    }

    public void setTagSwitch(int i, int i2) {
        if (i != 1) {
            if (i == 2) {
                this.vqscoreTagSwitch = i2;
                this.seiPayloadProcessor.writeTag2TagSwitch(i2);
            }
        } else {
            this.roiTagSwitch = i2;
            this.seiPayloadProcessor.writeTag1TagSwitch(i2);
        }
        int[] iArr = this.switchList;
        iArr[i - 1] = i2;
        int switchListCurrentStatus = getSwitchListCurrentStatus(iArr);
        if (this.lastSwitchStatus != switchListCurrentStatus) {
            this.lastSwitchStatus = switchListCurrentStatus;
        }
    }

    public boolean checkSwitchChanged(int i, int i2, int i3, int i4) {
        int[] iArr = this.switchListTemp;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i3;
        iArr[3] = i4;
        if (this.lastSwitchStatus == getSwitchListCurrentStatus(iArr)) {
            return false;
        }
        return true;
    }

    public void setVqscoreTagContent(float f, float f2, float f3, float f4) {
        this.vqscoreLive = f;
        this.noiseLive = f2;
        this.fakeResolution = f3;
        this.fakeResolutionAvg = f4;
        this.seiPayloadProcessor.writeTag2ContentVqscoreLive(f);
        this.seiPayloadProcessor.writeTag2ContentNoiseLive(this.noiseLive);
        this.seiPayloadProcessor.writeTag2ContentFakeResolution(this.fakeResolution);
        this.seiPayloadProcessor.writeTag2ContentFakeResolutionAvg(this.fakeResolutionAvg);
    }

    public void setRoiTagContent(int i, int i2, int i3, int i4, int i5, int i6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ROITagContent, width: ");
        sb.append(this.frameWidth);
        sb.append(", height:");
        sb.append(this.frameHeight);
        sb.append(", roiLeft:");
        sb.append(this.roiLeft);
        sb.append(", roiRight: ");
        sb.append(this.roiRight);
        sb.append(", roiTop: ");
        sb.append(i5);
        sb.append(" ,roiBottom:");
        sb.append(i6);
        AVLog.ioi("AlgorithmProcessor", StringBuilderCache.release(sb));
        this.frameWidth = i;
        this.frameHeight = i2;
        this.roiLeft = i3;
        this.roiRight = i4;
        this.roiTop = i5;
        this.roiBottom = i6;
        this.seiPayloadProcessor.writeTag1ContentFrameWidth(i);
        this.seiPayloadProcessor.writeTag1ContentFrameHeight(this.frameHeight);
        this.seiPayloadProcessor.writeTag1ContentRoiLeft(this.roiLeft);
        this.seiPayloadProcessor.writeTag1ContentRoiRight(this.roiRight);
        this.seiPayloadProcessor.writeTag1ContentRoiTop(this.roiTop);
        this.seiPayloadProcessor.writeTag1ContentRoiBottom(this.roiBottom);
    }
}
