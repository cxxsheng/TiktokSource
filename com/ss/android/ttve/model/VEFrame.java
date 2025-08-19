package com.ss.android.ttve.model;

import X.C1762240vql;
import X.C1762370vqy;
import X.C1762760vrb;
import X.C1762780vrd;
import X.C1763350vsY;
import X.C1765120vvP;
import X.InterfaceC1763640vt1;
import android.graphics.Bitmap;
import android.media.Image;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.model.VERenderContext;
import com.ss.android.ttve.nativePort.TEUtils;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes30.dex */
public class VEFrame implements Parcelable {
    public static final Parcelable.Creator<VEFrame> CREATOR = new Parcelable.Creator<VEFrame>() { // from class: X.0vrC
        @Override // android.os.Parcelable.Creator
        public final VEFrame[] newArray(int i) {
            return new VEFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEFrame createFromParcel(Parcel parcel) {
            return new VEFrame(parcel);
        }
    };
    public ETEPixelFormat format;
    public boolean fromFrontCamera;
    public int height;
    public FrameBase mInternalFrame;
    public HashMap<String, String> mMetaDataMap;
    public int rotation;
    public long timeStamp;
    public int width;

    public static class CacheableByteBufferFrame extends ByteBufferFrame {
        @Override // com.ss.android.ttve.model.VEFrame.ByteBufferFrame, com.ss.android.ttve.model.VEFrame.FrameBase
        public final void recycle() {
        }
    }

    public enum ETEPixelFormat {
        TEPixFmt_YUV420P,
        TEPixFmt_YUYV422,
        TEPixFmt_YUV422P,
        TEPixFmt_UYVY422,
        TEPixFmt_NV12,
        TEPixFmt_NV21,
        TEPixFmt_GRAY8,
        TEPixFmt_RGB8,
        TEPixFmt_BGR8,
        TEPixFmt_RGB233,
        TEPixFmt_BGR233,
        TEPixFmt_ARGB8,
        TEPixFmt_RGBA8,
        TEPixFmt_BGRA8,
        TEPixFmt_OpenGL_RGB8,
        TEPixFmt_OpenGL_RGBA8,
        TEPixFmt_CVPixelBuffer,
        TEPixFmt_OpenGL_OES,
        TEPIXEL_FORMAT_JPEG,
        TEPIXEL_FORMAT_YUV420,
        TEPixFmt_OpenGL_RGB565,
        TEPixFmt_RGB565,
        TEPixFmt_Count
    }

    public enum Operation {
        OP_SCALE,
        OP_ROTATION,
        OP_CONVERT,
        OP_COPY
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class ByteArrayFrame extends FrameBase {
        public byte[] byteArray;

        public byte[] getByteArray() {
            return this.byteArray;
        }

        public ByteArrayFrame(byte[] bArr) {
            this.byteArray = bArr;
        }
    }

    public static class ByteBufferFrame extends FrameBase {
        public InterfaceC1763640vt1 allocator;
        public ByteBuffer byteBuffer;

        public ByteBuffer getByteBuffer() {
            return this.byteBuffer;
        }

        @Override // com.ss.android.ttve.model.VEFrame.FrameBase
        public void recycle() {
            InterfaceC1763640vt1 interfaceC1763640vt1 = this.allocator;
            if (interfaceC1763640vt1 != null) {
                ByteBuffer byteBuffer = this.byteBuffer;
                C1762780vrd c1762780vrd = (C1762780vrd) interfaceC1763640vt1;
                synchronized (c1762780vrd) {
                    if (byteBuffer != null) {
                        if (!((LinkedList) c1762780vrd.LIZ).contains(byteBuffer)) {
                            ((LinkedList) c1762780vrd.LIZ).add(byteBuffer);
                        }
                    }
                }
            }
        }

        public ByteBufferFrame(ByteBuffer byteBuffer) {
            this.byteBuffer = byteBuffer;
        }

        public ByteBufferFrame(ByteBuffer byteBuffer, InterfaceC1763640vt1 interfaceC1763640vt1) {
            this(byteBuffer);
            this.allocator = interfaceC1763640vt1;
        }
    }

    public static class FrameBase implements Parcelable {
        public static final Parcelable.Creator<FrameBase> CREATOR = new Parcelable.Creator<FrameBase>() { // from class: X.0viB
            @Override // android.os.Parcelable.Creator
            public final VEFrame.FrameBase[] newArray(int i) {
                return new VEFrame.FrameBase[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEFrame.FrameBase createFromParcel(Parcel parcel) {
                return new VEFrame.FrameBase(parcel);
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void recycle() {
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
        }

        public FrameBase() {
        }

        public FrameBase(Parcel parcel) {
        }
    }

    public static class IntArrayFrame extends FrameBase {
        public int[] intArray;

        public int[] getIntArray() {
            return this.intArray;
        }

        public IntArrayFrame(int[] iArr) {
            this.intArray = iArr;
        }
    }

    public ETEPixelFormat getFormat() {
        return this.format;
    }

    public FrameBase getFrame() {
        return this.mInternalFrame;
    }

    public int getHeight() {
        return this.height;
    }

    public HashMap<String, String> getMetaData() {
        return this.mMetaDataMap;
    }

    public int getRotation() {
        return this.rotation;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isFromFrontCamera() {
        return this.fromFrontCamera;
    }

    public static class YUVPlansFrame extends FrameBase {
        public C1763350vsY planes;

        public Image.Plane[] getPlanes() {
            return this.planes.LIZ;
        }

        public YUVPlansFrame(C1763350vsY c1763350vsY) {
            this.planes = c1763350vsY;
        }
    }

    public int getFormatOrdinal() {
        return this.format.ordinal();
    }

    public void recycle() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase != null) {
            frameBase.recycle();
        }
    }

    public static class BitmapFrame extends FrameBase {
        public Bitmap bitmap;

        @Override // com.ss.android.ttve.model.VEFrame.FrameBase
        public void recycle() {
            Bitmap bitmap = this.bitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.bitmap.recycle();
            }
        }

        public BitmapFrame(Bitmap bitmap) {
            this.bitmap = bitmap;
        }
    }

    /* loaded from: classes9.dex */
    public static class TextureDescFrame extends FrameBase {
        public final String a;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(super.toString());
            sb.append(", texDesc:");
            sb.append(this.a);
            return StringBuilderCache.release(sb);
        }

        public TextureDescFrame(String str) {
            this.a = str;
        }
    }

    public byte[] getByteData() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase == null) {
            C1765120vvP.LIZJ("VEFrame", "get yuv byte data failed, no internal frame!");
            return null;
        }
        if (!(frameBase instanceof ByteArrayFrame)) {
            return null;
        }
        return ((ByteArrayFrame) frameBase).getByteArray();
    }

    public int getTextureID() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase == null) {
            C1765120vvP.LIZJ("VEFrame", "get texture id failed, no internal frame!");
            return -1;
        }
        if (!(frameBase instanceof TextureFrame)) {
            return -1;
        }
        return ((TextureFrame) frameBase).b;
    }

    public float[] getTextureTransformMatrix() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase == null) {
            C1765120vvP.LIZJ("VEFrame", "get texture transform matrix failed, no internal frame!");
            return null;
        }
        if (!(frameBase instanceof TextureFrame)) {
            return null;
        }
        float[] fArr = ((TextureFrame) frameBase).c;
        if (fArr == null) {
            C1765120vvP.LJIIIIZZ("VEFrame", "transform matrix data is null!");
        }
        return fArr;
    }

    public Image.Plane[] getYUVPlanes() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase == null) {
            C1765120vvP.LIZJ("VEFrame", "get yuv data failed, no internal frame!");
            return null;
        }
        if (!(frameBase instanceof YUVPlansFrame)) {
            return null;
        }
        return ((YUVPlansFrame) frameBase).getPlanes();
    }

    public byte[] getJpegData() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase == null) {
            C1765120vvP.LIZJ("VEFrame", "get jpeg data failed, no internal frame!");
            return null;
        }
        if (this.format != ETEPixelFormat.TEPIXEL_FORMAT_JPEG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get jpeg data failed, internal frame format: ");
            sb.append(this.format);
            C1765120vvP.LIZJ("VEFrame", StringBuilderCache.release(sb));
            return null;
        }
        if (!(frameBase instanceof ByteArrayFrame)) {
            return null;
        }
        return ((ByteArrayFrame) frameBase).getByteArray();
    }

    public VERenderContext getRenderContext() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase == null) {
            C1765120vvP.LIZJ("VEFrame", "get render context failed, no internal frame!");
            return null;
        }
        if (!(frameBase instanceof TextureFrame)) {
            return null;
        }
        C1762760vrb c1762760vrb = new C1762760vrb();
        VERenderContext.RenderEnvType renderEnvType = VERenderContext.RenderEnvType.VE_RENDER_ENV_OPENGL;
        VERenderContext vERenderContext = c1762760vrb.LIZ;
        vERenderContext.envType = renderEnvType;
        vERenderContext.eglContext = ((TextureFrame) frameBase).a;
        return vERenderContext;
    }

    public ByteBuffer getByteBuffer() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase == null) {
            C1765120vvP.LIZJ("VEFrame", "get bytebuffer data failed, no internal frame!");
            return null;
        }
        if (frameBase instanceof ByteArrayFrame) {
            if (getFormat() == ETEPixelFormat.TEPIXEL_FORMAT_JPEG) {
                return null;
            }
            return ByteBuffer.wrap(((ByteArrayFrame) this.mInternalFrame).getByteArray());
        }
        if (frameBase instanceof ByteBufferFrame) {
            return ((ByteBufferFrame) frameBase).getByteBuffer();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get bytebuffer data failed, not support: ");
        sb.append(this.mInternalFrame.getClass().getName());
        C1765120vvP.LIZJ("VEFrame", StringBuilderCache.release(sb));
        return null;
    }

    public synchronized Bitmap toBitmap() {
        FrameBase frameBase = this.mInternalFrame;
        if (frameBase == null) {
            return null;
        }
        if (frameBase instanceof ByteBufferFrame) {
            ETEPixelFormat eTEPixelFormat = this.format;
            if (eTEPixelFormat == ETEPixelFormat.TEPixFmt_RGBA8 && this.rotation == 0) {
                ByteBuffer byteBuffer = ((ByteBufferFrame) frameBase).byteBuffer;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
                byteBuffer.rewind();
                byteBuffer.position(0);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            if (eTEPixelFormat == ETEPixelFormat.TEPixFmt_ARGB8 && this.rotation == 0) {
                ByteBuffer byteBuffer2 = ((ByteBufferFrame) frameBase).byteBuffer;
                byteBuffer2.rewind();
                int iCapacity = byteBuffer2.capacity();
                byte[] bArr = new byte[iCapacity];
                byteBuffer2.get(bArr, 0, iCapacity);
                TEUtils.nativeTransPixels2Bitmap(bArr, this.width, this.height);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
            }
        } else if (frameBase instanceof IntArrayFrame) {
            ETEPixelFormat eTEPixelFormat2 = this.format;
            if (eTEPixelFormat2 == ETEPixelFormat.TEPixFmt_RGBA8 && this.rotation == 0) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((IntArrayFrame) frameBase).intArray, this.width, this.height, Bitmap.Config.ARGB_8888);
            }
            if (eTEPixelFormat2 == ETEPixelFormat.TEPixFmt_ARGB8 && this.rotation == 0) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((IntArrayFrame) frameBase).intArray, this.width, this.height, Bitmap.Config.ARGB_8888);
            }
        } else if (frameBase instanceof ByteArrayFrame) {
            ETEPixelFormat eTEPixelFormat3 = this.format;
            if (eTEPixelFormat3 == ETEPixelFormat.TEPixFmt_RGBA8 && this.rotation == 0) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3.copyPixelsFromBuffer(ByteBuffer.wrap(((ByteArrayFrame) this.mInternalFrame).byteArray));
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3;
            }
            if (eTEPixelFormat3 == ETEPixelFormat.TEPIXEL_FORMAT_JPEG) {
                byte[] bArr2 = ((ByteArrayFrame) frameBase).byteArray;
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr2, 0, bArr2.length);
            }
        } else if (frameBase instanceof BitmapFrame) {
            return ((BitmapFrame) frameBase).bitmap;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toBitmap failed. Invalid mInternalFrame: ");
        sb.append(this.mInternalFrame.getClass().getName());
        C1765120vvP.LIZJ("VEFrame", StringBuilderCache.release(sb));
        return null;
    }

    public void setFromFrontCamera(boolean z) {
        this.fromFrontCamera = z;
    }

    public void setMetaData(HashMap<String, String> map) {
        this.mMetaDataMap = map;
    }

    public static ByteBuffer allocateFrame(int i) {
        return ByteBuffer.allocateDirect(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    public void setRotation(int i) {
        int i2;
        if (i < 0) {
            i2 = (i % 360) + 360;
        } else {
            i2 = i % 360;
        }
        if (i2 == 360) {
            i2 = 0;
        }
        this.rotation = i2;
    }

    public VEFrame(Parcel parcel) {
        ETEPixelFormat eTEPixelFormat;
        boolean z;
        this.format = ETEPixelFormat.TEPixFmt_Count;
        int i = parcel.readInt();
        if (i == -1) {
            eTEPixelFormat = null;
        } else {
            eTEPixelFormat = ETEPixelFormat.values()[i];
        }
        this.format = eTEPixelFormat;
        this.mInternalFrame = (FrameBase) parcel.readParcelable(FrameBase.class.getClassLoader());
        this.rotation = parcel.readInt();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.timeStamp = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.fromFrontCamera = z;
    }

    public void dumpImageToPath(String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (this.mInternalFrame == null) {
            C1765120vvP.LIZJ("VEFrame", "dump image failed! internal frame is null!");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_");
        sb.append(this.width);
        sb.append("x");
        sb.append(this.height);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("_");
        sb2.append(System.currentTimeMillis());
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("_VEFrame");
        sb3.append(strRelease);
        sb3.append(strRelease2);
        String strRelease3 = StringBuilderCache.release(sb3);
        int i = C1762370vqy.LIZ[this.format.ordinal()];
        if (i != 1) {
            FileOutputStream fileOutputStream3 = null;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            C1762240vql.LIZ(toBitmap(), 80, strRelease3);
                            return;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease3);
                        sb4.append("_JPEG.jpeg");
                        String strRelease4 = StringBuilderCache.release(sb4);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Start to dump VEFrame to ");
                        sb5.append(strRelease4);
                        C1765120vvP.LJI("VEFrame", StringBuilderCache.release(sb5));
                        byte[] jpegData = getJpegData();
                        try {
                            try {
                                if (jpegData == null) {
                                    C1765120vvP.LIZJ("VEImageUtils", "Input null data, failed to save jpeg!");
                                    return;
                                }
                                try {
                                    fileOutputStream2 = new FileOutputStream(strRelease4);
                                } catch (IOException e) {
                                    e = e;
                                }
                                try {
                                    fileOutputStream2.write(jpegData, 0, jpegData.length);
                                    fileOutputStream2.close();
                                    return;
                                } catch (IOException e2) {
                                    e = e2;
                                    fileOutputStream3 = fileOutputStream2;
                                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEImageUtils", "saveJPEGToPath", "java/io/IOException", ProfileManager.VERSION);
                                    C1765120vvP.LIZJ("VEImageUtils", "save jpeg failed！");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    if (fileOutputStream3 == null) {
                                        return;
                                    }
                                    fileOutputStream3.close();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        fileOutputStream2.close();
                                        throw th;
                                    } catch (IOException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.a.ve.VEImageUtils", "saveJPEGToPath", "java/io/IOException", ProfileManager.VERSION);
                                        C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                        throw th;
                                    }
                                }
                            } catch (IOException e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.ve.VEImageUtils", "saveJPEGToPath", "java/io/IOException", ProfileManager.VERSION);
                                C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream2 = fileOutputStream3;
                            if (fileOutputStream2 != null) {
                            }
                            throw th;
                        }
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease3);
                    sb6.append("_NV21.yuv");
                    String strRelease5 = StringBuilderCache.release(sb6);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Start to dump VEFrame to ");
                    sb7.append(strRelease5);
                    C1765120vvP.LJI("VEFrame", StringBuilderCache.release(sb7));
                    C1762240vql.LIZLLL(getYUVPlanes(), this.width, this.height, strRelease5);
                    C1762240vql.LIZIZ(strRelease5, getByteBuffer());
                    C1762240vql.LIZJ(getByteData(), strRelease5);
                    return;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(strRelease3);
                sb8.append("_NV12.yuv");
                String strRelease6 = StringBuilderCache.release(sb8);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("Start to dump VEFrame to ");
                sb9.append(strRelease6);
                C1765120vvP.LJI("VEFrame", StringBuilderCache.release(sb9));
                C1762240vql.LIZLLL(getYUVPlanes(), this.width, this.height, strRelease6);
                C1762240vql.LIZIZ(strRelease6, getByteBuffer());
                C1762240vql.LIZJ(getByteData(), strRelease6);
                return;
            }
            FrameBase frameBase = this.mInternalFrame;
            if (frameBase instanceof YUVByteBufferPlaneFrame) {
                ByteBuffer[] byteBufferArr = ((YUVByteBufferPlaneFrame) frameBase).a;
                try {
                    try {
                        if (byteBufferArr == null) {
                            C1765120vvP.LIZJ("VEImageUtils", "Input null plane, failed to save yuv!");
                            return;
                        }
                        try {
                            fileOutputStream = new FileOutputStream(strRelease3);
                        } catch (IOException e5) {
                            e = e5;
                        }
                        try {
                            for (ByteBuffer byteBuffer : byteBufferArr) {
                                byte[] bArr = new byte[byteBuffer.remaining()];
                                byteBuffer.get(bArr);
                                fileOutputStream.write(bArr);
                                byteBuffer.rewind();
                            }
                            fileOutputStream.close();
                            return;
                        } catch (IOException e6) {
                            e = e6;
                            fileOutputStream3 = fileOutputStream;
                            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                            C1765120vvP.LIZJ("VEImageUtils", "save yuv failed!");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (fileOutputStream3 == null) {
                                return;
                            }
                            fileOutputStream3.close();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                fileOutputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                CatcherTrace.reportThrowable(e7, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                                C1765120vvP.LIZJ("VEImageUtils", "saveYUVToPath, close FileOutputStream failed!");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                                throw th;
                            }
                        }
                    } catch (IOException e8) {
                        CatcherTrace.reportThrowable(e8, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                        C1765120vvP.LIZJ("VEImageUtils", "saveYUVToPath, close FileOutputStream failed!");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = fileOutputStream3;
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(strRelease3);
            sb10.append("_YUV420P.yuv");
            String strRelease7 = StringBuilderCache.release(sb10);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("Start to dump VEFrame to ");
            sb11.append(strRelease7);
            C1765120vvP.LJI("VEFrame", StringBuilderCache.release(sb11));
            C1762240vql.LIZLLL(getYUVPlanes(), this.width, this.height, strRelease7);
            C1762240vql.LIZIZ(strRelease7, getByteBuffer());
            C1762240vql.LIZJ(getByteData(), strRelease7);
            return;
        }
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(strRelease3);
        sb12.append("_YUV420.yuv");
        String strRelease8 = StringBuilderCache.release(sb12);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("Start to dump VEFrame to ");
        sb13.append(strRelease8);
        C1765120vvP.LJI("VEFrame", StringBuilderCache.release(sb13));
        C1762240vql.LIZLLL(getYUVPlanes(), this.width, this.height, strRelease8);
        C1762240vql.LIZIZ(strRelease8, getByteBuffer());
        C1762240vql.LIZJ(getByteData(), strRelease8);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iOrdinal;
        ETEPixelFormat eTEPixelFormat = this.format;
        if (eTEPixelFormat == null) {
            iOrdinal = -1;
        } else {
            iOrdinal = eTEPixelFormat.ordinal();
        }
        parcel.writeInt(iOrdinal);
        parcel.writeParcelable(this.mInternalFrame, i);
        parcel.writeInt(this.rotation);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeLong(this.timeStamp);
        parcel.writeByte(this.fromFrontCamera ? (byte) 1 : (byte) 0);
    }

    public static VEFrame createByteBufferFrame(Bitmap bitmap, long j) {
        if (bitmap != null && !bitmap.isRecycled()) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bitmap.getByteCount()).order(ByteOrder.LITTLE_ENDIAN);
            bitmap.copyPixelsToBuffer(byteBufferOrder);
            VEFrame vEFrame = new VEFrame(bitmap.getWidth(), bitmap.getHeight(), 0, j, ETEPixelFormat.TEPixFmt_RGBA8);
            vEFrame.mInternalFrame = new ByteBufferFrame(byteBufferOrder);
            return vEFrame;
        }
        return null;
    }

    public static class TextureFrame extends FrameBase {
        public final EGLContext a;
        public final int b;
        public final float[] c;

        public TextureFrame(EGLContext eGLContext, int i, float[] fArr) {
            this.a = eGLContext;
            this.b = i;
            this.c = fArr;
        }
    }

    public static class YUVByteBufferPlaneFrame extends FrameBase {
        public final ByteBuffer[] a;

        public YUVByteBufferPlaneFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3) {
            this.a = new ByteBuffer[]{byteBuffer, byteBuffer2, byteBuffer3};
        }
    }

    public static VEFrame createBitmapFrame(Bitmap bitmap, int i, long j) {
        if (bitmap != null && !bitmap.isRecycled()) {
            VEFrame vEFrame = new VEFrame(bitmap.getWidth(), bitmap.getHeight(), i, j, ETEPixelFormat.TEPixFmt_RGBA8);
            vEFrame.mInternalFrame = new BitmapFrame(bitmap);
            return vEFrame;
        }
        return null;
    }

    public VEFrame(int i, int i2, int i3, long j, ETEPixelFormat eTEPixelFormat) {
        this.width = i;
        this.height = i2;
        this.rotation = i3;
        this.timeStamp = j;
        this.format = eTEPixelFormat;
    }

    public static VEFrame createByteBufferFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, ETEPixelFormat eTEPixelFormat) {
        return createByteBufferFrame(byteBuffer, i, i2, i3, j, eTEPixelFormat, null);
    }

    public static VEFrame createByteArrayFrame(byte[] bArr, int i, int i2, int i3, long j, ETEPixelFormat eTEPixelFormat) {
        VEFrame vEFrame = new VEFrame(i, i2, i3, j, eTEPixelFormat);
        vEFrame.mInternalFrame = new ByteArrayFrame(bArr);
        return vEFrame;
    }

    public static VEFrame createIntArrayFrame(int[] iArr, int i, int i2, int i3, long j, ETEPixelFormat eTEPixelFormat) {
        VEFrame vEFrame = new VEFrame(i, i2, i3, j, eTEPixelFormat);
        vEFrame.mInternalFrame = new IntArrayFrame(iArr);
        return vEFrame;
    }

    public static VEFrame createYUVPlanFrame(C1763350vsY c1763350vsY, int i, int i2, int i3, long j, ETEPixelFormat eTEPixelFormat) {
        VEFrame vEFrame = new VEFrame(i, i2, i3, j, eTEPixelFormat);
        vEFrame.mInternalFrame = new YUVPlansFrame(c1763350vsY);
        return vEFrame;
    }

    public static VEFrame createByteBufferFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, int i4) {
        if (i4 >= 0 && i4 < ETEPixelFormat.values().length) {
            return createByteBufferFrame(byteBuffer, i, i2, i3, j, ETEPixelFormat.values()[i4]);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createByteBufferFrame failed. Invalid order: ");
        sb.append(i4);
        C1765120vvP.LIZJ("VEFrame", StringBuilderCache.release(sb));
        return null;
    }

    public static VEFrame createTextureFrame(String str, int i, int i2, int i3, long j, int i4) {
        VEFrame vEFrame = new VEFrame(i, i2, i3, j, ETEPixelFormat.values()[i4]);
        vEFrame.mInternalFrame = new TextureDescFrame(str);
        return vEFrame;
    }

    public static VEFrame createTextureFrame(int i, float[] fArr, int i2, int i3, int i4, long j, int i5) {
        return createTextureFrame(EGL14.eglGetCurrentContext(), i, fArr, i2, i3, i4, j, ETEPixelFormat.values()[i5]);
    }

    public static VEFrame createByteBufferFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, ETEPixelFormat eTEPixelFormat, InterfaceC1763640vt1 interfaceC1763640vt1) {
        VEFrame vEFrame = new VEFrame(i, i2, i3, j, eTEPixelFormat);
        vEFrame.mInternalFrame = new ByteBufferFrame(byteBuffer, interfaceC1763640vt1);
        return vEFrame;
    }

    public static VEFrame createTextureFrame(EGLContext eGLContext, int i, float[] fArr, int i2, int i3, int i4, long j, ETEPixelFormat eTEPixelFormat) {
        VEFrame vEFrame = new VEFrame(i2, i3, i4, j, eTEPixelFormat);
        vEFrame.mInternalFrame = new TextureFrame(eGLContext, i, fArr);
        return vEFrame;
    }

    public static VEFrame createYUVByteBufferPlaneFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, long j, int i4) {
        VEFrame vEFrame = new VEFrame(i, i2, i3, j, ETEPixelFormat.values()[i4]);
        vEFrame.mInternalFrame = new YUVByteBufferPlaneFrame(byteBuffer, byteBuffer2, byteBuffer3);
        return vEFrame;
    }
}
