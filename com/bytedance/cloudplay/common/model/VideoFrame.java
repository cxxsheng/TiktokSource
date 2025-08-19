package com.bytedance.cloudplay.common.model;

import android.opengl.EGLContext;
import java.nio.ByteBuffer;

/* loaded from: classes50.dex */
public abstract class VideoFrame {
    public abstract String getColorSpace();

    public abstract EGLContext getEGLContext();

    public abstract ByteBuffer getExternalDataInfo();

    public abstract int getHeight();

    public abstract ByteBuffer getI420ByteBuffer();

    public abstract String getPixelFormat();

    public abstract ByteBuffer getPlaneData(int i);

    public abstract int getPlaneStride(int i);

    public abstract int getRotation();

    public abstract String getSEIInfo();

    public abstract int getTextureID();

    public abstract float[] getTextureMatrix();

    public abstract long getTimeStampUs();

    public abstract int getWidth();

    public abstract void release();

    public abstract void retain();
}
