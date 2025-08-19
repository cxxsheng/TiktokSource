package com.ss.avframework.effect;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.utils.AVLog;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class SEIPayloadProcessor extends NativeObject {
    private native int nativeCreate();

    private native ByteBuffer nativeDumpSEIPayload();

    private native boolean nativeLoadSEIPayload(ByteBuffer byteBuffer, int i);

    private native void nativeWriteHeaderMixStream(int i);

    private native void nativeWriteHeaderSwitchChanged(int i);

    private native void nativeWriteTag1ContentFrameHeight(int i, int i2);

    private native void nativeWriteTag1ContentFrameWidth(int i, int i2);

    private native void nativeWriteTag1ContentRoiBottom(int i, int i2);

    private native void nativeWriteTag1ContentRoiLeft(int i, int i2);

    private native void nativeWriteTag1ContentRoiRight(int i, int i2);

    private native void nativeWriteTag1ContentRoiTop(int i, int i2);

    private native void nativeWriteTag1TagSwitch(int i, int i2);

    private native void nativeWriteTag2ContentFakeResolution(int i, float f);

    private native void nativeWriteTag2ContentFakeResolutionAvg(int i, float f);

    private native void nativeWriteTag2ContentNoiseLive(int i, float f);

    private native void nativeWriteTag2ContentVqscoreLive(int i, float f);

    private native void nativeWriteTag2TagSwitch(int i, int i2);

    private native void nativeWriteTagExtraLayout(int i);

    private native void nativeWriteTagExtraType(int i);

    public ByteBuffer DumpSEIPayload() {
        return nativeDumpSEIPayload();
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        AVLog.ioi("SEIPayloadProcessor", "release SEIPayloadProcessor()");
        super.release();
    }

    public SEIPayloadProcessor() {
        int iNativeCreate = nativeCreate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create SEIPayloadProcessor() ret: ");
        sb.append(iNativeCreate);
        AVLog.ioi("SEIPayloadProcessor", StringBuilderCache.release(sb));
    }

    public void writeHeaderMixStream(int i) {
        nativeWriteHeaderMixStream(i);
    }

    public void writeHeaderSwitchChanged(int i) {
        nativeWriteHeaderSwitchChanged(i);
    }

    public void writeTagExtraLayout(int i) {
        nativeWriteTagExtraLayout(i);
    }

    public void writeTagExtraType(int i) {
        nativeWriteTagExtraType(i);
    }

    public void writeTag1ContentFrameHeight(int i) {
        nativeWriteTag1ContentFrameHeight(1, i);
    }

    public void writeTag1ContentFrameWidth(int i) {
        nativeWriteTag1ContentFrameWidth(1, i);
    }

    public void writeTag1ContentRoiBottom(int i) {
        nativeWriteTag1ContentRoiBottom(1, i);
    }

    public void writeTag1ContentRoiLeft(int i) {
        nativeWriteTag1ContentRoiLeft(1, i);
    }

    public void writeTag1ContentRoiRight(int i) {
        nativeWriteTag1ContentRoiRight(1, i);
    }

    public void writeTag1ContentRoiTop(int i) {
        nativeWriteTag1ContentRoiTop(1, i);
    }

    public void writeTag1TagSwitch(int i) {
        nativeWriteTag1TagSwitch(1, i);
    }

    public void writeTag2ContentFakeResolution(float f) {
        nativeWriteTag2ContentFakeResolution(1, f);
    }

    public void writeTag2ContentFakeResolutionAvg(float f) {
        nativeWriteTag2ContentFakeResolutionAvg(1, f);
    }

    public void writeTag2ContentNoiseLive(float f) {
        nativeWriteTag2ContentNoiseLive(1, f);
    }

    public void writeTag2ContentVqscoreLive(float f) {
        nativeWriteTag2ContentVqscoreLive(1, f);
    }

    public void writeTag2TagSwitch(int i) {
        nativeWriteTag2TagSwitch(1, i);
    }

    public boolean LoadSEIPayload(ByteBuffer byteBuffer, int i) {
        return nativeLoadSEIPayload(byteBuffer, i);
    }
}
