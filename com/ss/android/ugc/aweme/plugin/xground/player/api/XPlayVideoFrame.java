package com.ss.android.ugc.aweme.plugin.xground.player.api;

import O.O;
import android.opengl.EGLContext;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class XPlayVideoFrame {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XPlayVideoFrame)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int getBufferType() {
        return 0;
    }

    public final int getContentType() {
        return 0;
    }

    public final EGLContext getEglContext() {
        return null;
    }

    public final int getHeight() {
        return 0;
    }

    public final Integer getNumberOfPlanes() {
        return null;
    }

    public final int getPixelFormat() {
        return 0;
    }

    public final ByteBuffer[] getPlaneData() {
        return null;
    }

    public final int[] getPlaneStride() {
        return null;
    }

    public final ByteBuffer getRoiData() {
        return null;
    }

    public final int getRotation() {
        return 0;
    }

    public final ByteBuffer getSeiData() {
        return null;
    }

    public final Integer getTextureId() {
        return null;
    }

    public final float[] getTextureMatrix() {
        return null;
    }

    public final long getTimestampUs() {
        return 0L;
    }

    public final int getWidth() {
        return 0;
    }

    public final int hashCode() {
        return ((int) 0) * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31;
    }

    public final String toString() {
        return O.C("XPlayVideoFrame(bufferType=0, pixelFormat=0, timestampUs=0, width=0, height=0, contentType=0, rotation=0, numberOfPlanes=null, planeData=", Arrays.toString((Object[]) null), ", planeStride=", Arrays.toString((int[]) null), ", seiData=null, roiData=null, textureId=null, textureMatrix=", Arrays.toString((float[]) null), ", eglContext=null)");
    }
}
