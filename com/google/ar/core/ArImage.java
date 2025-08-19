package com.google.ar.core;

import X.AbstractC1780360wJz;
import X.AbstractC1780370wK0;
import X.C1780350wJy;
import android.graphics.Rect;
import android.media.Image;
import com.google.ar.core.ArImage;
import com.google.ar.core.exceptions.FatalException;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class ArImage extends AbstractC1780370wK0 {
    public long nativeHandle;
    public final long nativeSymbolTableHandle;
    public final Session session;

    private native void nativeClose(long j, long j2);

    private native int nativeGetFormat(long j, long j2);

    private native int nativeGetHeight(long j, long j2);

    private native int nativeGetNumberOfPlanes(long j, long j2);

    private native long nativeGetTimestamp(long j, long j2);

    private native int nativeGetWidth(long j, long j2);

    public static native void nativeLoadSymbols();

    public native ByteBuffer nativeGetBuffer(long j, long j2, int i);

    public native int nativeGetPixelStride(long j, long j2, int i);

    public native int nativeGetRowStride(long j, long j2, int i);

    @Override // android.media.Image
    public Rect getCropRect() {
        throw new UnsupportedOperationException("Crop rect is unknown in this image.");
    }

    @Override // android.media.Image, java.lang.AutoCloseable
    public void close() {
        nativeClose(this.nativeSymbolTableHandle, this.nativeHandle);
        this.nativeHandle = 0L;
    }

    @Override // android.media.Image
    public int getFormat() {
        int iNativeGetFormat = nativeGetFormat(this.session.nativeWrapperHandle, this.nativeHandle);
        if (iNativeGetFormat != -1) {
            return iNativeGetFormat;
        }
        throw new FatalException("Unknown error in ArImage.getFormat().");
    }

    @Override // android.media.Image
    public int getHeight() {
        int iNativeGetHeight = nativeGetHeight(this.session.nativeWrapperHandle, this.nativeHandle);
        if (iNativeGetHeight != -1) {
            return iNativeGetHeight;
        }
        throw new FatalException("Unknown error in ArImage.getHeight().");
    }

    @Override // android.media.Image
    public long getTimestamp() {
        long jNativeGetTimestamp = nativeGetTimestamp(this.session.nativeWrapperHandle, this.nativeHandle);
        if (jNativeGetTimestamp != -1) {
            return jNativeGetTimestamp;
        }
        throw new FatalException("Unknown error in ArImage.getTimestamp().");
    }

    @Override // android.media.Image
    public int getWidth() {
        int iNativeGetWidth = nativeGetWidth(this.session.nativeWrapperHandle, this.nativeHandle);
        if (iNativeGetWidth != -1) {
            return iNativeGetWidth;
        }
        throw new FatalException("Unknown error in ArImage.getWidth().");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.media.Image
    public Image.Plane[] getPlanes() {
        int iNativeGetNumberOfPlanes = nativeGetNumberOfPlanes(this.session.nativeWrapperHandle, this.nativeHandle);
        if (iNativeGetNumberOfPlanes != -1) {
            C1780350wJy[] c1780350wJyArr = new C1780350wJy[iNativeGetNumberOfPlanes];
            for (final int i = 0; i < iNativeGetNumberOfPlanes; i++) {
                final long j = this.nativeHandle;
                c1780350wJyArr[i] = new AbstractC1780360wJz(j, i) { // from class: X.0wJy
                    public final long LIZ;
                    public final int LIZIZ;

                    @Override // android.media.Image.Plane
                    public final ByteBuffer getBuffer() {
                        ArImage arImage = this.LIZJ;
                        return arImage.nativeGetBuffer(arImage.session.nativeWrapperHandle, this.LIZ, this.LIZIZ).asReadOnlyBuffer();
                    }

                    @Override // android.media.Image.Plane
                    public final int getPixelStride() {
                        ArImage arImage = this.LIZJ;
                        int iNativeGetPixelStride = arImage.nativeGetPixelStride(arImage.session.nativeWrapperHandle, this.LIZ, this.LIZIZ);
                        if (iNativeGetPixelStride != -1) {
                            return iNativeGetPixelStride;
                        }
                        throw new FatalException("Unknown error in ArImage.Plane.getPixelStride().");
                    }

                    @Override // android.media.Image.Plane
                    public final int getRowStride() {
                        ArImage arImage = this.LIZJ;
                        int iNativeGetRowStride = arImage.nativeGetRowStride(arImage.session.nativeWrapperHandle, this.LIZ, this.LIZIZ);
                        if (iNativeGetRowStride != -1) {
                            return iNativeGetRowStride;
                        }
                        throw new FatalException("Unknown error in ArImage.Plane.getRowStride().");
                    }

                    {
                        this.LIZ = j;
                        this.LIZIZ = i;
                    }
                };
            }
            return c1780350wJyArr;
        }
        throw new FatalException("Unknown error in ArImage.getPlanes().");
    }

    @Override // android.media.Image
    public void setCropRect(Rect rect) {
        throw new UnsupportedOperationException("This is a read-only image.");
    }

    @Override // android.media.Image
    public void setTimestamp(long j) {
        throw new UnsupportedOperationException("This is a read-only image.");
    }

    public ArImage(Session session, long j) {
        this.session = session;
        this.nativeHandle = j;
        this.nativeSymbolTableHandle = session.nativeSymbolTableHandle;
    }
}
