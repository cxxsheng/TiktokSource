package com.ss.android.vesdk.utils;

import X.C1763350vsY;
import X.C1763380vsb;
import X.C1764060vth;
import X.C1764120vtn;
import X.C1764130vto;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.Build;
import android.util.Rational;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.medialib.camera.ImageFrame;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.vesdk.VECameraSettings;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.TimeZone;

/* loaded from: classes30.dex */
public class TEFrameUtils {
    public static int TEFormat2ImageFormat(TECameraFrame.ETEPixelFormat eTEPixelFormat) {
        int i = C1764130vto.LIZ[eTEPixelFormat.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i != 2) {
            if (i != 3) {
                return -1;
            }
            return -2;
        }
        return -3;
    }

    public static ImageFrame VEFrame2ImageFrame(VEFrame vEFrame) {
        if (vEFrame == null) {
            return null;
        }
        if (vEFrame.getFormat() == VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_YUV420) {
            return new ImageFrame(new C1763380vsb(((VEFrame.YUVPlansFrame) vEFrame.getFrame()).getPlanes()), -2, vEFrame.getWidth(), vEFrame.getHeight());
        }
        if (vEFrame.getFormat() == VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_JPEG) {
            if (!(vEFrame.getFrame() instanceof VEFrame.ByteArrayFrame)) {
                return null;
            }
            return new ImageFrame(((VEFrame.ByteArrayFrame) vEFrame.getFrame()).getByteArray(), 1, vEFrame.getWidth(), vEFrame.getHeight());
        }
        if (vEFrame.getFormat() != VEFrame.ETEPixelFormat.TEPixFmt_NV21 || !(vEFrame.getFrame() instanceof VEFrame.ByteArrayFrame)) {
            return null;
        }
        return new ImageFrame(((VEFrame.ByteArrayFrame) vEFrame.getFrame()).getByteArray(), -3, vEFrame.getWidth(), vEFrame.getHeight());
    }

    public static ImageFrame TEImageFrame2ImageFrame(TECameraFrame tECameraFrame) {
        ByteBuffer buffer = null;
        if (tECameraFrame == null) {
            return null;
        }
        TECameraFrame.ETEPixelFormat eTEPixelFormat = tECameraFrame.LJII.LIZIZ;
        if (eTEPixelFormat == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV420) {
            C1763380vsb c1763380vsbConvert = TEPlanUtils.convert(tECameraFrame.LIZJ());
            int iTEFormat2ImageFormat = TEFormat2ImageFormat(tECameraFrame.LJII.LIZIZ);
            TEFrameSizei tEFrameSizei = tECameraFrame.LJII.LIZ;
            return new ImageFrame(c1763380vsbConvert, iTEFormat2ImageFormat, tEFrameSizei.a, tEFrameSizei.b);
        }
        if (eTEPixelFormat == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_JPEG) {
            if (tECameraFrame.LIZ() != null) {
                byte[] bArrLIZ = tECameraFrame.LIZ();
                int iTEFormat2ImageFormat2 = TEFormat2ImageFormat(tECameraFrame.LJII.LIZIZ);
                TEFrameSizei tEFrameSizei2 = tECameraFrame.LJII.LIZ;
                return new ImageFrame(bArrLIZ, iTEFormat2ImageFormat2, tEFrameSizei2.a, tEFrameSizei2.b);
            }
            Image.Plane[] planeArr = tECameraFrame.LIZJ().LIZ;
            if (planeArr != null && planeArr.length > 0) {
                buffer = planeArr[0].getBuffer();
            }
            buffer.rewind();
            byte[] bArr = new byte[buffer.remaining()];
            buffer.get(bArr);
            int iTEFormat2ImageFormat3 = TEFormat2ImageFormat(tECameraFrame.LJII.LIZIZ);
            TEFrameSizei tEFrameSizei3 = tECameraFrame.LJII.LIZ;
            return new ImageFrame(bArr, iTEFormat2ImageFormat3, tEFrameSizei3.a, tEFrameSizei3.b);
        }
        if (eTEPixelFormat != TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21) {
            return null;
        }
        byte[] bArrLIZ2 = tECameraFrame.LIZ();
        int iTEFormat2ImageFormat4 = TEFormat2ImageFormat(tECameraFrame.LJII.LIZIZ);
        TEFrameSizei tEFrameSizei4 = tECameraFrame.LJII.LIZ;
        return new ImageFrame(bArrLIZ2, iTEFormat2ImageFormat4, tEFrameSizei4.a, tEFrameSizei4.b);
    }

    public static VEFrame TEImageFrame2VEFrame(TECameraFrame tECameraFrame) {
        boolean z;
        VEFrame vEFrameCreateTextureFrame = null;
        buffer = null;
        ByteBuffer buffer = null;
        if (tECameraFrame == null) {
            return null;
        }
        TECameraFrame.ETEPixelFormat eTEPixelFormat = tECameraFrame.LJII.LIZIZ;
        if (eTEPixelFormat == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV420) {
            C1763350vsY c1763350vsY = new C1763350vsY(tECameraFrame.LIZJ().LIZ);
            C1764060vth c1764060vth = tECameraFrame.LJII;
            TEFrameSizei tEFrameSizei = c1764060vth.LIZ;
            vEFrameCreateTextureFrame = VEFrame.createYUVPlanFrame(c1763350vsY, tEFrameSizei.a, tEFrameSizei.b, c1764060vth.LIZLLL, tECameraFrame.LIZJ, VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_YUV420);
        } else if (eTEPixelFormat == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_JPEG) {
            if (tECameraFrame.LIZ() != null) {
                byte[] bArrLIZ = tECameraFrame.LIZ();
                C1764060vth c1764060vth2 = tECameraFrame.LJII;
                TEFrameSizei tEFrameSizei2 = c1764060vth2.LIZ;
                vEFrameCreateTextureFrame = VEFrame.createByteArrayFrame(bArrLIZ, tEFrameSizei2.a, tEFrameSizei2.b, c1764060vth2.LIZLLL, tECameraFrame.LIZJ, VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_JPEG);
            } else {
                Image.Plane[] planeArr = tECameraFrame.LIZJ().LIZ;
                if (planeArr != null && planeArr.length > 0) {
                    buffer = planeArr[0].getBuffer();
                }
                buffer.rewind();
                byte[] bArr = new byte[buffer.remaining()];
                buffer.get(bArr);
                C1764060vth c1764060vth3 = tECameraFrame.LJII;
                TEFrameSizei tEFrameSizei3 = c1764060vth3.LIZ;
                vEFrameCreateTextureFrame = VEFrame.createByteArrayFrame(bArr, tEFrameSizei3.a, tEFrameSizei3.b, c1764060vth3.LIZLLL, tECameraFrame.LIZJ, VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_JPEG);
            }
        } else if (eTEPixelFormat == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21) {
            byte[] bArrLIZ2 = tECameraFrame.LIZ();
            C1764060vth c1764060vth4 = tECameraFrame.LJII;
            TEFrameSizei tEFrameSizei4 = c1764060vth4.LIZ;
            vEFrameCreateTextureFrame = VEFrame.createByteArrayFrame(bArrLIZ2, tEFrameSizei4.a, tEFrameSizei4.b, c1764060vth4.LIZLLL, tECameraFrame.LIZJ, VEFrame.ETEPixelFormat.TEPixFmt_NV21);
        } else {
            if (eTEPixelFormat == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES) {
                int iLIZLLL = tECameraFrame.LIZLLL();
                float[] fArrLIZIZ = tECameraFrame.LIZIZ();
                C1764060vth c1764060vth5 = tECameraFrame.LJII;
                TEFrameSizei tEFrameSizei5 = c1764060vth5.LIZ;
                vEFrameCreateTextureFrame = VEFrame.createTextureFrame(iLIZLLL, fArrLIZIZ, tEFrameSizei5.a, tEFrameSizei5.b, c1764060vth5.LIZLLL, tECameraFrame.LIZJ, VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_OES.ordinal());
            }
            return vEFrameCreateTextureFrame;
        }
        if (vEFrameCreateTextureFrame != null) {
            if (tECameraFrame.LJII.LJ == VECameraSettings.CAMERA_FACING_ID.FACING_FRONT.ordinal()) {
                z = true;
            } else {
                z = false;
            }
            vEFrameCreateTextureFrame.setFromFrontCamera(z);
            C1764120vtn c1764120vtn = tECameraFrame.LIZLLL;
            if (c1764120vtn != null) {
                HashMap<String, String> map = new HashMap<>();
                if (c1764120vtn.LIZ != -1) {
                    TimeZone timeZone = TimeZone.getDefault();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd kk:mm:ss");
                    simpleDateFormat.setTimeZone(timeZone);
                    String str = simpleDateFormat.format(Long.valueOf(c1764120vtn.LIZ));
                    if (str != null) {
                        map.put("DateTime", str);
                        int i = Build.VERSION.SDK_INT;
                        map.put("DateTimeDigitized", str);
                        if (i >= 24) {
                            map.put("DateTimeOriginal", str);
                        }
                    }
                }
                String str2 = Build.MANUFACTURER;
                if (str2 != null) {
                    map.put("Make", str2);
                }
                String str3 = Build.MODEL;
                if (str3 != null) {
                    map.put("Model", str3);
                }
                TotalCaptureResult totalCaptureResult = c1764120vtn.LIZIZ;
                if (totalCaptureResult != null) {
                    int i2 = Build.VERSION.SDK_INT;
                    Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                    if (l != null) {
                        map.put("ExposureTime", String.valueOf(new Rational((int) (l.longValue() / 1000000), 1000).floatValue()));
                    }
                    Integer num = (Integer) c1764120vtn.LIZIZ.get(CaptureResult.CONTROL_AWB_MODE);
                    if (num != null) {
                        if (num.intValue() == 1) {
                            map.put("WhiteBalance", String.valueOf(0));
                        } else {
                            map.put("WhiteBalance", String.valueOf(1));
                        }
                    }
                    Integer num2 = (Integer) c1764120vtn.LIZIZ.get(CaptureResult.FLASH_STATE);
                    if (num2 != null) {
                        if (num2.intValue() == 3) {
                            map.put("Flash", ProfileManager.VERSION);
                        } else {
                            map.put("Flash", "0");
                        }
                    }
                    if (i2 >= 24) {
                        Float f = (Float) c1764120vtn.LIZIZ.get(CaptureResult.LENS_FOCAL_LENGTH);
                        if (f != null) {
                            map.put("FocalLength", new Rational((int) (f.floatValue() * 1000.0f), 1000).toString());
                        }
                        Integer num3 = (Integer) c1764120vtn.LIZIZ.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
                        Integer num4 = (Integer) c1764120vtn.LIZIZ.get(CaptureResult.SENSOR_SENSITIVITY);
                        if (num4 != null && num3 != null) {
                            map.put(ExifInterface.TAG_ISO_SPEED_RATINGS, String.valueOf((num4.intValue() * num3.intValue()) / 100));
                        }
                        Object obj = c1764120vtn.LIZIZ.get(CaptureResult.LENS_APERTURE);
                        if (obj != null) {
                            map.put("FNumber", String.valueOf(obj));
                        }
                    }
                }
                map.put("afState", String.valueOf(c1764120vtn.LJI));
                vEFrameCreateTextureFrame.setMetaData(map);
            }
        }
        return vEFrameCreateTextureFrame;
    }
}
