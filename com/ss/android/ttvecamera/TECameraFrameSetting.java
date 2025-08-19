package com.ss.android.ttvecamera;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* loaded from: classes30.dex */
public class TECameraFrameSetting {
    public boolean isFromMockFixedFrameCapture;
    public boolean isMatchFrameHandleFps;
    public Bitmap mBitmap;
    public byte[] mBufferData;
    public int mBufferSize;
    public int mCameraFacing;
    public int mCameraFormat;
    public int mCameraFrameHeight;
    public int mCameraFrameWidth;
    public int mCameraOutputMode;
    public int mCameraRotation;
    public int mCameraTextureID;
    public Bitmap mDirectBitmap;
    public int mExposureTime;
    public int mExtRotate;
    public int[] mIntBufferData;
    public int mIso;
    public float[] mMVPMatrix;
    public int mMaxIso;
    public HashMap<String, Object> mMetadataMap;
    public int mMinIso;
    public String mTextureDesc;
    public ByteBuffer mUBuf;
    public int[] mUParams;
    public ByteBuffer mVBuf;
    public int[] mVParams;
    public ByteBuffer mYBuf;
    public int[] mYParams;
    public long timestampInNS;
    public int mAeState = -1;
    public int mAfState = -1;
    public int mFlashState = -1;
    public float mCurrentZoom = 1.0f;
    public float fovX = -1.0f;
    public float fovY = -1.0f;
    public boolean isDependSurfaceTimestamp = true;

    public int getAeState() {
        return this.mAeState;
    }

    public int getAfState() {
        return this.mAfState;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public byte[] getBufferData() {
        return this.mBufferData;
    }

    public int getBufferDataSize() {
        return this.mBufferSize;
    }

    public int getCameraFacing() {
        return this.mCameraFacing;
    }

    public int getCameraFormat() {
        return this.mCameraFormat;
    }

    public int getCameraFrameHeight() {
        return this.mCameraFrameHeight;
    }

    public int getCameraFrameWidth() {
        return this.mCameraFrameWidth;
    }

    public int getCameraOutPutMode() {
        return this.mCameraOutputMode;
    }

    public int getCameraRotation() {
        return this.mCameraRotation;
    }

    public int getCameraTextureID() {
        return this.mCameraTextureID;
    }

    public float getCurrentZoom() {
        return this.mCurrentZoom;
    }

    public Bitmap getDirectBitmap() {
        return this.mDirectBitmap;
    }

    public int getExposureTime() {
        return this.mExposureTime;
    }

    public int getExtRotate() {
        return this.mExtRotate;
    }

    public int getFlashState() {
        return this.mFlashState;
    }

    public int[] getIntBufferData() {
        return this.mIntBufferData;
    }

    public boolean getIsFromMockFixedFrameCapture() {
        return this.isFromMockFixedFrameCapture;
    }

    public int getIso() {
        return this.mIso;
    }

    public float[] getMVPMatrix() {
        return this.mMVPMatrix;
    }

    public int getMaxIso() {
        return this.mMaxIso;
    }

    public HashMap<String, Object> getMetadata() {
        return this.mMetadataMap;
    }

    public int getMinIso() {
        return this.mMinIso;
    }

    public String getTextureDesc() {
        return this.mTextureDesc;
    }

    public long getTimestampInNS() {
        return this.timestampInNS;
    }

    public ByteBuffer getUBuffer() {
        return this.mUBuf;
    }

    public int[] getUParams() {
        return this.mUParams;
    }

    public ByteBuffer getVBuffer() {
        return this.mVBuf;
    }

    public int[] getVParams() {
        return this.mVParams;
    }

    public ByteBuffer getYBuffer() {
        return this.mYBuf;
    }

    public int[] getYParams() {
        return this.mYParams;
    }

    public boolean isDependSurfaceTimestamp() {
        return this.isDependSurfaceTimestamp;
    }

    public boolean isMatchFrameHandleFps() {
        return this.isMatchFrameHandleFps;
    }

    public TECameraFrameSetting(int i, int i2, int i3, int i4, int i5, byte[] bArr, int i6, int i7) {
        this.mCameraOutputMode = i;
        this.mCameraFrameWidth = i2;
        this.mCameraFrameHeight = i3;
        this.mCameraRotation = i4;
        this.mCameraFacing = i5;
        this.mBufferData = bArr;
        this.mCameraFormat = i6;
        this.mBufferSize = i7;
    }

    public TECameraFrameSetting(int i, int i2, int i3, int i4, int i5, ByteBuffer byteBuffer, int[] iArr, ByteBuffer byteBuffer2, int[] iArr2, ByteBuffer byteBuffer3, int[] iArr3, int i6) {
        this.mCameraOutputMode = i;
        this.mCameraFrameWidth = i2;
        this.mCameraFrameHeight = i3;
        this.mCameraRotation = i4;
        this.mCameraFacing = i5;
        this.mYBuf = byteBuffer;
        this.mUBuf = byteBuffer2;
        this.mVBuf = byteBuffer3;
        this.mYParams = iArr;
        this.mUParams = iArr2;
        this.mVParams = iArr3;
        this.mCameraFormat = i6;
    }

    public TECameraFrameSetting(String str, int i, int i2, int i3, int i4) {
        this.mTextureDesc = str;
        this.mCameraFrameWidth = i;
        this.mCameraFrameHeight = i2;
        this.mCameraRotation = i3;
        this.mCameraFormat = i4;
    }

    public TECameraFrameSetting(Bitmap bitmap, int i, int i2, int i3, int i4) {
        this.mBitmap = bitmap;
        this.mBufferSize = bitmap.getByteCount();
        this.mCameraFrameWidth = i;
        this.mCameraFrameHeight = i2;
        this.mCameraRotation = i3;
        this.mCameraFormat = i4;
    }

    public float[] getFov() {
        return new float[]{this.fovX, this.fovY};
    }

    public void release() {
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mBitmap.recycle();
        }
    }

    public void setCameraFrameWidth(int i) {
        this.mCameraFrameWidth = i;
    }

    public void setCameraOutPutMode(int i) {
        this.mCameraOutputMode = i;
    }

    public void setCameraRotation(int i) {
        this.mCameraRotation = i;
    }

    public void setCameraTextureID(int i) {
        this.mCameraTextureID = i;
    }

    public void setDependSurfaceTimestamp(boolean z) {
        this.isDependSurfaceTimestamp = z;
    }

    public void setDirectBitmap(Bitmap bitmap) {
        this.mDirectBitmap = bitmap;
    }

    public void setEnableMatchFrameHandleFps(boolean z) {
        this.isMatchFrameHandleFps = z;
    }

    public void setIsFromMockFixedFrameCapture(boolean z) {
        this.isFromMockFixedFrameCapture = z;
    }

    public void setMVPMatrix(float[] fArr) {
        this.mMVPMatrix = fArr;
    }

    public void setTimestampInNS(long j) {
        this.timestampInNS = j;
    }

    public void setmCameraFacing(int i) {
        this.mCameraFacing = i;
    }

    public void setmCameraFrameHeight(int i) {
        this.mCameraFrameHeight = i;
    }

    public void setMetadata(HashMap<String, Object> map) {
        this.mMetadataMap = map;
        this.mAeState = ((Integer) map.get("aeState")).intValue();
        this.mAfState = ((Integer) map.get("afState")).intValue();
        this.mFlashState = ((Integer) map.get("flashState")).intValue();
        this.mCurrentZoom = ((Float) map.get("currentZoom")).floatValue();
        this.fovX = ((Float) map.get("fovX")).floatValue();
        this.fovY = ((Float) map.get("fovY")).floatValue();
    }

    public TECameraFrameSetting(int[] iArr, int i, int i2, int i3, int i4, int i5) {
        this.mIntBufferData = iArr;
        this.mBufferSize = i;
        this.mCameraFrameWidth = i2;
        this.mCameraFrameHeight = i3;
        this.mCameraRotation = i4;
        this.mCameraFormat = i5;
    }

    public TECameraFrameSetting(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        this.mBufferData = bArr;
        this.mBufferSize = i;
        this.mCameraFrameWidth = i2;
        this.mCameraFrameHeight = i3;
        this.mCameraRotation = i4;
        this.mCameraFormat = i5;
    }

    public TECameraFrameSetting(int i, int i2, int i3, int i4, int i5, float[] fArr, int i6, int i7, int i8) {
        this.mCameraTextureID = i;
        this.mCameraOutputMode = i2;
        this.mCameraFrameWidth = i3;
        this.mCameraFrameHeight = i4;
        this.mCameraRotation = i5;
        this.mMVPMatrix = fArr;
        this.mCameraFacing = i6;
        this.mCameraFormat = i7;
        this.mExtRotate = i8;
    }

    public TECameraFrameSetting(int i, int i2, int i3, int i4, int i5, float[] fArr, int i6, byte[] bArr, int i7) {
        this.mCameraTextureID = i;
        this.mCameraOutputMode = i2;
        this.mCameraFrameWidth = i3;
        this.mCameraFrameHeight = i4;
        this.mCameraRotation = i5;
        this.mMVPMatrix = fArr;
        this.mCameraFacing = i6;
        this.mBufferData = bArr;
        this.mCameraFormat = i7;
    }

    public TECameraFrameSetting(ByteBuffer byteBuffer, int[] iArr, ByteBuffer byteBuffer2, int[] iArr2, ByteBuffer byteBuffer3, int[] iArr3, int i, int i2, int i3, int i4) {
        this.mYBuf = byteBuffer;
        this.mUBuf = byteBuffer2;
        this.mVBuf = byteBuffer3;
        this.mYParams = iArr;
        this.mUParams = iArr2;
        this.mVParams = iArr3;
        this.mCameraFrameWidth = i;
        this.mCameraFrameHeight = i2;
        this.mCameraRotation = i3;
        this.mCameraFormat = i4;
    }

    public TECameraFrameSetting(int i, int i2, int i3, int i4, int i5, float[] fArr, int i6, ByteBuffer byteBuffer, int[] iArr, ByteBuffer byteBuffer2, int[] iArr2, ByteBuffer byteBuffer3, int[] iArr3, int i7) {
        this.mCameraTextureID = i;
        this.mCameraOutputMode = i2;
        this.mCameraFrameWidth = i3;
        this.mCameraFrameHeight = i4;
        this.mCameraRotation = i5;
        this.mMVPMatrix = fArr;
        this.mCameraFacing = i6;
        this.mYBuf = byteBuffer;
        this.mUBuf = byteBuffer2;
        this.mVBuf = byteBuffer3;
        this.mYParams = iArr;
        this.mUParams = iArr2;
        this.mVParams = iArr3;
        this.mCameraFormat = i7;
    }
}
