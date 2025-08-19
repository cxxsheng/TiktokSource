package com.google.ar.core;

import X.C1780030wJS;
import android.util.Rational;
import com.google.ar.core.exceptions.FatalException;

/* loaded from: classes30.dex */
public class ImageMetadata {
    public final long nativeHandle;
    public final long nativeSymbolTableHandle;
    public final Session session;
    public final C1780030wJS sketchEntry;

    public ImageMetadata() {
    }

    private native void nativeDestroyMetadataEntry(long j, long j2);

    private native long[] nativeGetAllKeys(long j, long j2);

    private native byte[] nativeGetByteArrayFromMetadataEntry(long j, long j2);

    private native byte nativeGetByteFromMetadataEntry(long j, long j2);

    private native double[] nativeGetDoubleArrayFromMetadataEntry(long j, long j2);

    private native double nativeGetDoubleFromMetadataEntry(long j, long j2);

    private native float[] nativeGetFloatArrayFromMetadataEntry(long j, long j2);

    private native float nativeGetFloatFromMetadataEntry(long j, long j2);

    private native int[] nativeGetIntArrayFromMetadataEntry(long j, long j2);

    private native int nativeGetIntFromMetadataEntry(long j, long j2);

    private native long[] nativeGetLongArrayFromMetadataEntry(long j, long j2);

    private native long nativeGetLongFromMetadataEntry(long j, long j2);

    private native long nativeGetMetadataEntry(long j, long j2, int i);

    private native int nativeGetMetadataEntryValueCount(long j, long j2);

    private native int nativeGetMetadataEntryValueType(long j, long j2);

    private native Rational[] nativeGetRationalArrayFromMetadataEntry(long j, long j2);

    private native Rational nativeGetRationalFromMetadataEntry(long j, long j2);

    public static native void nativeLoadSymbols();

    public static native void nativeReleaseImageMetadata(long j, long j2);

    public void finalize() throws Throwable {
        long j = this.nativeHandle;
        if (j != 0) {
            nativeReleaseImageMetadata(this.nativeSymbolTableHandle, j);
        }
        super.finalize();
    }

    public long[] getKeys() {
        long[] jArrNativeGetAllKeys = nativeGetAllKeys(this.session.nativeWrapperHandle, this.nativeHandle);
        if (jArrNativeGetAllKeys != null) {
            return jArrNativeGetAllKeys;
        }
        throw new FatalException("Unknown error in ImageMetadata.getKeys().");
    }

    public byte getByte(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 0 && c1780030wJS.LIZJ == 1) {
            byte bNativeGetByteFromMetadataEntry = nativeGetByteFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return bNativeGetByteFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public byte[] getByteArray(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 0) {
            byte[] bArrNativeGetByteArrayFromMetadataEntry = nativeGetByteArrayFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return bArrNativeGetByteArrayFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public double getDouble(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 4 && c1780030wJS.LIZJ == 1) {
            double dNativeGetDoubleFromMetadataEntry = nativeGetDoubleFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return dNativeGetDoubleFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public double[] getDoubleArray(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 4) {
            double[] dArrNativeGetDoubleArrayFromMetadataEntry = nativeGetDoubleArrayFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return dArrNativeGetDoubleArrayFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public float getFloat(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 2 && c1780030wJS.LIZJ == 1) {
            float fNativeGetFloatFromMetadataEntry = nativeGetFloatFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return fNativeGetFloatFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public float[] getFloatArray(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 2) {
            float[] fArrNativeGetFloatArrayFromMetadataEntry = nativeGetFloatArrayFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return fArrNativeGetFloatArrayFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public int getInt(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 1 && c1780030wJS.LIZJ == 1) {
            int iNativeGetIntFromMetadataEntry = nativeGetIntFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return iNativeGetIntFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public int[] getIntArray(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 1) {
            int[] iArrNativeGetIntArrayFromMetadataEntry = nativeGetIntArrayFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return iArrNativeGetIntArrayFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public long[] getLongArray(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 3) {
            long[] jArrNativeGetLongArrayFromMetadataEntry = nativeGetLongArrayFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return jArrNativeGetLongArrayFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public Rational getRational(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 5 && c1780030wJS.LIZJ == 1) {
            Rational rationalNativeGetRationalFromMetadataEntry = nativeGetRationalFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return rationalNativeGetRationalFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public Rational[] getRationalArray(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 5) {
            Rational[] rationalArrNativeGetRationalArrayFromMetadataEntry = nativeGetRationalArrayFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return rationalArrNativeGetRationalArrayFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", Integer.valueOf(i)));
    }

    public long getLong(int i) {
        getMetdataEntry(i, this.sketchEntry);
        C1780030wJS c1780030wJS = this.sketchEntry;
        if (c1780030wJS.LIZIZ == 3 && c1780030wJS.LIZJ == 1) {
            long jNativeGetLongFromMetadataEntry = nativeGetLongFromMetadataEntry(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.LIZ);
            return jNativeGetLongFromMetadataEntry;
        }
        throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d, type: %2$d, count: %3$d.", Integer.valueOf(i), Integer.valueOf(this.sketchEntry.LIZIZ), Integer.valueOf(this.sketchEntry.LIZJ)));
    }

    public ImageMetadata(long j, Session session) {
        this.session = session;
        this.nativeHandle = j;
        this.nativeSymbolTableHandle = session.nativeSymbolTableHandle;
        this.sketchEntry = new C1780030wJS();
    }

    private void getMetdataEntry(int i, C1780030wJS c1780030wJS) {
        long jNativeGetMetadataEntry = nativeGetMetadataEntry(this.session.nativeWrapperHandle, this.nativeHandle, i);
        c1780030wJS.LIZ = jNativeGetMetadataEntry;
        if (jNativeGetMetadataEntry != 0) {
            c1780030wJS.LIZIZ = nativeGetMetadataEntryValueType(this.session.nativeWrapperHandle, jNativeGetMetadataEntry);
            c1780030wJS.LIZJ = nativeGetMetadataEntryValueCount(this.session.nativeWrapperHandle, c1780030wJS.LIZ);
            return;
        }
        throw new IllegalArgumentException(String.format("Invalid ImageMetadata key: %1$d", Integer.valueOf(i)));
    }
}
