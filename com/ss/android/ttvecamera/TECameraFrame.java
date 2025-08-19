package com.ss.android.ttvecamera;

import X.C1764060vth;
import X.C1764070vti;
import X.C1764080vtj;
import X.C1764090vtk;
import X.C1764120vtn;
import X.C1764160vtr;
import X.C1764690vui;

/* loaded from: classes30.dex */
public final class TECameraFrame {
    public final int LIZ;
    public final int LIZIZ;
    public long LIZJ;
    public C1764120vtn LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public C1764060vth LJII;

    public enum ETEPixelFormat {
        PIXEL_FORMAT_YUV420,
        PIXEL_FORMAT_YUV420P,
        PIXEL_FORMAT_NV12,
        PIXEL_FORMAT_NV21,
        PIXEL_FORMAT_YUYV422,
        PIXEL_FORMAT_YUV422P,
        PIXEL_FORMAT_UYVY422,
        PIXEL_FORMAT_GRAY8,
        PIXEL_FORMAT_RGB8,
        PIXEL_FORMAT_BGR8,
        PIXEL_FORMAT_ARGB8,
        PIXEL_FORMAT_RGBA8,
        PIXEL_FORMAT_BGRA8,
        PIXEL_FORMAT_OpenGL_GRAY,
        PIXEL_FORMAT_OpenGL_RGB8,
        PIXEL_FORMAT_OpenGL_RGBA8,
        PIXEL_FORMAT_OpenGL_OES,
        PIXEL_FORMAT_JPEG,
        PIXEL_FORMAT_BUFFER,
        PIXEL_FORMAT_Count,
        PIXEL_FORMAT_Recorder,
        PIXEL_FORMAT_RAW_SENSOR
    }

    public final byte[] LIZ() {
        C1764060vth c1764060vth = this.LJII;
        if (c1764060vth instanceof C1764080vtj) {
            return ((C1764080vtj) c1764060vth).LJFF;
        }
        return null;
    }

    public final float[] LIZIZ() {
        C1764060vth c1764060vth = this.LJII;
        if (c1764060vth instanceof C1764070vti) {
            return ((C1764070vti) c1764060vth).LJI;
        }
        return null;
    }

    public final C1764160vtr LIZJ() {
        C1764060vth c1764060vth = this.LJII;
        if (c1764060vth instanceof C1764090vtk) {
            return ((C1764090vtk) c1764060vth).LJFF;
        }
        return null;
    }

    public final int LIZLLL() {
        C1764060vth c1764060vth = this.LJII;
        if (c1764060vth instanceof C1764070vti) {
            return ((C1764070vti) c1764060vth).LJFF;
        }
        return 0;
    }

    public static int LJII(ETEPixelFormat eTEPixelFormat) {
        switch (C1764690vui.LIZ[eTEPixelFormat.ordinal()]) {
            case 1:
                return 35;
            case 2:
                return 842094169;
            case 3:
                return 17;
            case 4:
                return 16;
            case 5:
            case 6:
                return 39;
            case 7:
                return 41;
            case 8:
                return 42;
            case 9:
                return 256;
            default:
                return 0;
        }
    }

    public TECameraFrame(int i, int i2, long j) {
        this.LJ = true;
        this.LJII = new C1764060vth(0, 0, 0);
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }

    public final void LJ(byte[] bArr, int i, ETEPixelFormat eTEPixelFormat, int i2) {
        this.LJII = new C1764080vtj(this.LIZ, this.LIZIZ, this.LIZJ, bArr, i, eTEPixelFormat, i2);
    }

    public final void LJI(C1764160vtr c1764160vtr, int i, ETEPixelFormat eTEPixelFormat, int i2) {
        this.LJII = new C1764090vtk(this.LIZ, this.LIZIZ, this.LIZJ, c1764160vtr, i, eTEPixelFormat, i2);
    }

    public final void LJFF(int i, int i2, float[] fArr, ETEPixelFormat eTEPixelFormat, int i3) {
        this.LJII = new C1764070vti(this.LIZ, this.LIZIZ, this.LIZJ, i, i2, fArr, eTEPixelFormat, i3);
    }

    public TECameraFrame(byte[] bArr, ETEPixelFormat eTEPixelFormat, int i, int i2, int i3, int i4) {
        this(i, i2, 0L);
        LJ(bArr, i3, eTEPixelFormat, i4);
    }

    public TECameraFrame(C1764160vtr c1764160vtr, ETEPixelFormat eTEPixelFormat, int i, int i2, int i3, int i4) {
        this(i, i2, 0L);
        LJI(c1764160vtr, i3, eTEPixelFormat, i4);
    }
}
