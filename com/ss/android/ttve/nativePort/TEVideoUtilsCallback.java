package com.ss.android.ttve.nativePort;

import X.InterfaceC1760420vnp;
import com.ss.android.vesdk.VEFrameDataAvailableListerner;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes30.dex */
public class TEVideoUtilsCallback {
    public VEFrameDataAvailableListerner frameDataListener;
    public InterfaceC1760420vnp frameListener;

    public InterfaceC1760420vnp getFrameAvailableListener() {
        return this.frameListener;
    }

    public void setFrameDataListener(Object obj) {
        this.frameDataListener = (VEFrameDataAvailableListerner) obj;
    }

    public void setListener(Object obj) {
        this.frameListener = (InterfaceC1760420vnp) obj;
    }

    public static ByteBuffer allocateBuffer(int i) {
        return ByteBuffer.allocateDirect(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static ByteBuffer allocateFrame(int i, int i2) {
        return ByteBuffer.allocateDirect(i * i2 * 4).order(ByteOrder.LITTLE_ENDIAN);
    }

    public boolean onFrameAvailable(ByteBuffer byteBuffer, int i, int i2, int i3) {
        InterfaceC1760420vnp interfaceC1760420vnp = this.frameListener;
        if (interfaceC1760420vnp != null && interfaceC1760420vnp.processFrame(byteBuffer, i, i2, i3)) {
            return true;
        }
        return false;
    }

    public static boolean onFrameAvailable(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        TEVideoUtilsCallback tEVideoUtilsCallback;
        InterfaceC1760420vnp interfaceC1760420vnp;
        if (!(obj instanceof TEVideoUtilsCallback) || (tEVideoUtilsCallback = (TEVideoUtilsCallback) obj) == null || (interfaceC1760420vnp = tEVideoUtilsCallback.frameListener) == null || !interfaceC1760420vnp.processFrame(byteBuffer, i, i2, i3)) {
            return false;
        }
        return true;
    }

    public static boolean onFrameAvailable2(Object obj, byte[] bArr, int i, int i2, int i3) {
        TEVideoUtilsCallback tEVideoUtilsCallback;
        InterfaceC1760420vnp interfaceC1760420vnp;
        if (!(obj instanceof TEVideoUtilsCallback) || (tEVideoUtilsCallback = (TEVideoUtilsCallback) obj) == null || (interfaceC1760420vnp = tEVideoUtilsCallback.frameListener) == null || !interfaceC1760420vnp.processFrame(ByteBuffer.wrap(bArr), i, i2, i3)) {
            return false;
        }
        return true;
    }

    public static boolean onFrameDataAvailable(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3, int i4) {
        TEVideoUtilsCallback tEVideoUtilsCallback;
        VEFrameDataAvailableListerner vEFrameDataAvailableListerner;
        if (!(obj instanceof TEVideoUtilsCallback) || (tEVideoUtilsCallback = (TEVideoUtilsCallback) obj) == null || (vEFrameDataAvailableListerner = tEVideoUtilsCallback.frameDataListener) == null || !vEFrameDataAvailableListerner.processFrame(byteBuffer, i, i2, i3, i4)) {
            return false;
        }
        return true;
    }
}
