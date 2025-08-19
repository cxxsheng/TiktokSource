package com.tt.miniapp.component.nativeview.camera;

import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class CameraUtil {
    public static Float getMaxZoom(CameraCharacteristics cameraCharacteristics) {
        try {
            return (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam22", "gmaxzo", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_CameraUtil", e);
            return null;
        }
    }

    public static Rect getZoomRect(float f, CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (f == 0.0f) {
            return rect;
        }
        int iWidth = (int) (rect.width() / f);
        int iHeight = (int) (rect.height() / f);
        int iWidth2 = (rect.width() - iWidth) / 2;
        int iHeight2 = (rect.height() - iHeight) / 2;
        return new Rect(iWidth2, iHeight2, iWidth + iWidth2, iHeight + iHeight2);
    }

    public static byte[] getBytesFromImageAsType(Image image, int i) {
        int width = image.getWidth();
        int height = image.getHeight();
        Image.Plane[] planes = image.getPlanes();
        int[] iArr = new int[planes.length];
        int[] iArr2 = new int[planes.length];
        byte[][] bArr = new byte[planes.length][];
        for (int i2 = 0; i2 < planes.length; i2++) {
            iArr[i2] = planes[i2].getPixelStride();
            iArr2[i2] = planes[i2].getRowStride();
            bArr[i2] = new byte[planes[i2].getBuffer().capacity()];
            planes[i2].getBuffer().get(bArr[i2]);
        }
        return getBytesFromPlaneBufferAsType(bArr, iArr, iArr2, width, height, i);
    }

    public static byte[] getBytesFromPlaneBufferAsType(byte[][] bArr, int[] iArr, int[] iArr2, int i, int i2, int i3) {
        int i4;
        byte[] bArr2;
        int i5;
        int i6 = i >> 1;
        int i7 = i2 >> 1;
        int i8 = i * i2;
        int i9 = i8 >> 2;
        byte[] bArr3 = new byte[(ImageFormat.getBitsPerPixel(35) * i8) / 8];
        byte[] bArr4 = new byte[i9];
        byte[] bArr5 = new byte[i9];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte[] bArr6 = bArr[i10];
            if (i10 != 0) {
                if (i10 != 1 && i10 != 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected num of planes: ");
                    sb.append(i10);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                int i11 = iArr[i10];
                int i12 = iArr2[i10];
                if (i10 == 1) {
                    bArr2 = bArr4;
                } else {
                    bArr2 = bArr5;
                }
                int i13 = 0;
                int i14 = 0;
                for (int i15 = 0; i15 < i7; i15++) {
                    int i16 = 0;
                    while (i16 < i6) {
                        bArr2[i13] = bArr6[i14];
                        i14 += i11;
                        i16++;
                        i13++;
                    }
                    if (i11 == 2) {
                        i5 = i12 - i;
                    } else if (i11 == 1) {
                        i5 = i12 - i6;
                    }
                    i14 += i5;
                }
            } else {
                int i17 = iArr[i10];
                int i18 = iArr2[i10];
                int i19 = 0;
                int i20 = 0;
                for (int i21 = 0; i21 < i2; i21++) {
                    int i22 = 0;
                    while (i22 < i) {
                        bArr3[i19] = bArr6[i20];
                        i20 += i17;
                        i22++;
                        i19++;
                    }
                    if (i17 == 2) {
                        i4 = i * 2;
                    } else if (i17 == 1) {
                        i4 = i6 * 2;
                    }
                    i20 += i18 - i4;
                }
            }
        }
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        System.arraycopy(bArr5, 0, bArr3, i8, i9);
                        System.arraycopy(bArr4, 0, bArr3, i8 + i9, i9);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Unexpected value: ");
                        sb2.append(i3);
                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                    }
                } else {
                    for (int i23 = 0; i23 < i9; i23++) {
                        int i24 = i8 + 1;
                        bArr3[i8] = bArr5[i23];
                        i8 = i24 + 1;
                        bArr3[i24] = bArr4[i23];
                    }
                }
            } else {
                for (int i25 = 0; i25 < i9; i25++) {
                    int i26 = i8 + 1;
                    bArr3[i8] = bArr4[i25];
                    i8 = i26 + 1;
                    bArr3[i26] = bArr5[i25];
                }
            }
            return bArr3;
        }
        System.arraycopy(bArr4, 0, bArr3, i8, i9);
        System.arraycopy(bArr5, 0, bArr3, i8 + i9, i9);
        return bArr3;
    }

    public static void copyOneTileYUV(ByteBuffer byteBuffer, Image image, int i, int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (rect.width() == rect2.width() && rect.height() == rect2.height()) {
            if (i % 2 == 0 && i2 % 2 == 0 && rect.left % 2 == 0 && rect.top % 2 == 0 && rect.right % 2 == 0 && rect.bottom % 2 == 0 && rect2.left % 2 == 0 && rect2.top % 2 == 0 && rect2.right % 2 == 0 && rect2.bottom % 2 == 0) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_CameraUtil", "copyOneTileYUV: image size ", Integer.valueOf(image.getWidth()), Integer.valueOf(image.getHeight()));
                }
                Image.Plane[] planes = image.getPlanes();
                for (int i5 = 0; i5 < planes.length; i5++) {
                    ByteBuffer buffer = planes[i5].getBuffer();
                    int pixelStride = planes[i5].getPixelStride();
                    int iMin = Math.min(rect.width(), i - rect.left);
                    int iMin2 = Math.min(rect.height(), i2 - rect.top);
                    if (i5 > 0) {
                        i3 = ((i * i2) * (i5 + 3)) / 4;
                        i4 = 2;
                    } else {
                        i3 = 0;
                        i4 = 1;
                    }
                    for (int i6 = 0; i6 < iMin2 / i4; i6++) {
                        byteBuffer.position(((((rect.top / i4) + i6) * i) / i4) + i3 + (rect.left / i4));
                        buffer.position((((rect2.top / i4) + i6) * planes[i5].getRowStride()) + ((rect2.left * pixelStride) / i4));
                        int i7 = 0;
                        while (true) {
                            int i8 = iMin / i4;
                            if (i7 < i8) {
                                buffer.put(byteBuffer.get());
                                if (pixelStride > 1 && i7 != i8 - 1) {
                                    buffer.position((buffer.position() + pixelStride) - 1);
                                }
                                i7++;
                            }
                        }
                    }
                }
                return;
            }
            throw new IllegalArgumentException("src or dst are not aligned!");
        }
        throw new IllegalArgumentException("src and dst rect size are different!");
    }
}
