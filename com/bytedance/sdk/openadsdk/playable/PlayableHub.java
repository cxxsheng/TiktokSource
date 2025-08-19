package com.bytedance.sdk.openadsdk.playable;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Calendar;

/* loaded from: classes30.dex */
public class PlayableHub {
    public static int HARDWARE_ACCELEROMETER = 8;
    public static int HARDWARE_CAMERA = 2;
    public static int HARDWARE_COMPASS = 16;
    public static int HARDWARE_FLAG = 0;
    public static int HARDWARE_GYROSCOPE = 4;
    public static int HARDWARE_MICROPHONE = 32;
    public static int HARDWARE_PHOTO = 1;
    public static String currentPhotoPath = null;
    public static String imagePath = "images";
    public static long video_size = 15360;
    public static int video_time_max = 30;
    public static int video_time_min = 1;

    public static void clearCurrentPhotoPath() {
        currentPhotoPath = null;
    }

    /* renamed from: com_bytedance_sdk_openadsdk_playable_PlayableHub_-1041313241_android_content_Context_checkSelfPermission, reason: not valid java name */
    public static int m631x977f2aa1(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1041313241));
        extraInfo.setHashTokenValue(-1041313241);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static int com_bytedance_sdk_openadsdk_playable_PlayableHub_161714224_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(161714224));
        extraInfo.setHashTokenValue(161714224);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static File createImageFile() {
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Environment.DIRECTORY_DCIM);
            sb.append(File.separator);
            sb.append(imagePath);
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory, StringBuilderCache.release(sb));
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "JPG_Playable_Photo.jpg");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            currentPhotoPath = file2.getAbsolutePath();
            return file2;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayableHub", "createImageFile", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[Catch: IOException -> 0x0087, TRY_LEAVE, TryCatch #1 {IOException -> 0x0087, blocks: (B:25:0x007b, B:27:0x0080), top: B:42:0x007b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String setPic2Base64() {
        /*
            java.lang.String r0 = com.bytedance.sdk.openadsdk.playable.PlayableHub.currentPhotoPath
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r8 = 0
            if (r0 == 0) goto La
            return r8
        La:
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            r0 = 1
            r2.inJustDecodeBounds = r0
            java.lang.String r0 = com.bytedance.sdk.openadsdk.playable.PlayableHub.currentPhotoPath
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r2)
            int r1 = r2.outWidth
            int r0 = r2.outHeight
            int r1 = r1 / 1080
            int r0 = r0 / 1920
            int r0 = java.lang.Math.min(r1, r0)
            r2.inSampleSize = r0
            r0 = 0
            r2.inJustDecodeBounds = r0
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            r2.inPreferredConfig = r0
            java.lang.String r0 = com.bytedance.sdk.openadsdk.playable.PlayableHub.currentPhotoPath
            android.graphics.Bitmap r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r2)
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "setPic2Base64"
            java.lang.String r3 = "c.b.sd.openadsdk.pla5.PlayableHub"
            if (r7 == 0) goto L8f
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L5b java.io.IOException -> L5d
            r2.<init>()     // Catch: java.lang.Throwable -> L5b java.io.IOException -> L5d
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.io.IOException -> L59 java.lang.Throwable -> L79
            r0 = 100
            r7.compress(r1, r0, r2)     // Catch: java.io.IOException -> L59 java.lang.Throwable -> L79
            r2.flush()     // Catch: java.io.IOException -> L59 java.lang.Throwable -> L79
            r2.close()     // Catch: java.io.IOException -> L59 java.lang.Throwable -> L79
            byte[] r1 = r2.toByteArray()     // Catch: java.io.IOException -> L59 java.lang.Throwable -> L79
            r0 = 2
            java.lang.String r1 = android.util.Base64.encodeToString(r1, r0)     // Catch: java.io.IOException -> L59 java.lang.Throwable -> L79
            r8 = r2
            goto L90
        L59:
            r0 = move-exception
            goto L5f
        L5b:
            r1 = move-exception
            goto L7b
        L5d:
            r0 = move-exception
            r2 = r8
        L5f:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L79
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L79
            clearCurrentPhotoPath()     // Catch: java.io.IOException -> L71
            if (r2 == 0) goto L78
            r2.flush()     // Catch: java.io.IOException -> L71
            r2.close()     // Catch: java.io.IOException -> L71
            return r8
        L71:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L78:
            return r8
        L79:
            r1 = move-exception
            r8 = r2
        L7b:
            clearCurrentPhotoPath()     // Catch: java.io.IOException -> L87
            if (r8 == 0) goto L8e
            r8.flush()     // Catch: java.io.IOException -> L87
            r8.close()     // Catch: java.io.IOException -> L87
            throw r1
        L87:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L8e:
            throw r1
        L8f:
            r1 = r8
        L90:
            clearCurrentPhotoPath()     // Catch: java.io.IOException -> L9c
            if (r8 == 0) goto La3
            r8.flush()     // Catch: java.io.IOException -> L9c
            r8.close()     // Catch: java.io.IOException -> L9c
            return r1
        L9c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.playable.PlayableHub.setPic2Base64():java.lang.String");
    }

    public static Bitmap base64ToBitmap(String str) {
        byte[] bArrDecode = Base64.decode(str, 2);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    public static float getDensity(Context context) {
        if (context == null) {
            return 0.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static boolean checkPhoto(Context context) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 33) {
            if (com_bytedance_sdk_openadsdk_playable_PlayableHub_161714224_android_content_Context_checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") != 0) {
                return false;
            }
        } else {
            if (com_bytedance_sdk_openadsdk_playable_PlayableHub_161714224_android_content_Context_checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (com_bytedance_sdk_openadsdk_playable_PlayableHub_161714224_android_content_Context_checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || !z) {
                return false;
            }
        }
        return true;
    }

    public static File createVideoFile(String str) throws IOException {
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Environment.DIRECTORY_DCIM);
            sb.append(File.separator);
            sb.append("Camera");
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory, StringBuilderCache.release(sb));
            if (!file.exists()) {
                file.mkdirs();
            }
            Calendar calendar = Calendar.getInstance();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(calendar.get(12));
            sb2.append("_");
            sb2.append(calendar.get(13));
            sb2.append("_");
            sb2.append(calendar.get(14));
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("_");
            sb3.append(str);
            File file2 = new File(file, StringBuilderCache.release(sb3));
            if (!file2.exists()) {
                file2.createNewFile();
            }
            return file2;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayableHub", "createVideoFile", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean checkPermission(Context context, String str) {
        if (m631x977f2aa1(context, str) == 0) {
            return true;
        }
        return false;
    }

    public static boolean checkCameraPermission(Context context, String str) {
        try {
            String[] strArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 4096).requestedPermissions;
            if (strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayableHub", "chcampe", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0043: MOVE (r9 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:33882179), block:B:23:0x0043 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File base64ToVideo(java.lang.String r10, java.lang.String r11) {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "base64ToVideo"
            java.lang.String r4 = "c.b.sd.openadsdk.pla5.PlayableHub"
            r9 = 0
            java.io.File r8 = createVideoFile(r10)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            if (r8 == 0) goto L39
            boolean r0 = r8.exists()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            if (r0 == 0) goto L39
            r0 = 2
            byte[] r3 = android.util.Base64.decode(r11, r0)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            int r1 = r3.length     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L42
            r0 = 0
            r2.write(r3, r0, r1)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L42
            r2.flush()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L42
            r2.close()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L42
            r2.close()     // Catch: java.io.IOException -> L2e
            goto L36
        L2e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r8
        L36:
            return r8
        L37:
            r0 = move-exception
            goto L3e
        L39:
            return r9
        L3a:
            r1 = move-exception
            goto L44
        L3c:
            r0 = move-exception
            r2 = r9
        L3e:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L42
            goto L52
        L42:
            r1 = move-exception
            r9 = r2
        L44:
            if (r9 == 0) goto L51
            r9.close()     // Catch: java.io.IOException -> L4a
            throw r1
        L4a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L51:
            throw r1
        L52:
            if (r2 == 0) goto L5f
            r2.close()     // Catch: java.io.IOException -> L58
            return r9
        L58:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L5f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.playable.PlayableHub.base64ToVideo(java.lang.String, java.lang.String):java.io.File");
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x005a: MOVE (r9 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:33882202), block:B:28:0x005a */
    public static String setVideo2Base64(Context context, String str) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                fileInputStream2 = new FileInputStream(str);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i >= 0) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            fileInputStream2.close();
                            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                            try {
                                fileInputStream2.close();
                                return strEncodeToString;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayableHub", "setVideo2Base64", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return strEncodeToString;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PlayableHub", "setVideo2Base64", "java/lang/Exception", ProfileManager.VERSION);
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                            return null;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.sd.openadsdk.pla5.PlayableHub", "setVideo2Base64", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            return null;
                        }
                    }
                    return null;
                }
            } catch (Exception e4) {
                e = e4;
                fileInputStream2 = null;
            } catch (Throwable th) {
                th = th;
                if (fileInputStream3 != null) {
                    try {
                        fileInputStream3.close();
                        throw th;
                    } catch (IOException e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.sd.openadsdk.pla5.PlayableHub", "setVideo2Base64", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream3 = fileInputStream;
        }
    }

    public static boolean checkHardware(Context context, int i) {
        boolean zCheckCameraPermission;
        boolean zCheckCameraPermission2;
        if (HARDWARE_FLAG == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                zCheckCameraPermission = checkCameraPermission(context, "android.permission.READ_MEDIA_IMAGES");
                zCheckCameraPermission2 = true;
            } else {
                zCheckCameraPermission = checkCameraPermission(context, "android.permission.READ_EXTERNAL_STORAGE");
                zCheckCameraPermission2 = checkCameraPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean zCheckCameraPermission3 = checkCameraPermission(context, "android.permission.CAMERA");
            boolean zCheckCameraPermission4 = checkCameraPermission(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (zCheckCameraPermission && zCheckCameraPermission2) {
                HARDWARE_FLAG |= HARDWARE_PHOTO;
            }
            if (zCheckCameraPermission3 && packageManager.hasSystemFeature("android.hardware.camera")) {
                HARDWARE_FLAG |= HARDWARE_CAMERA;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                HARDWARE_FLAG |= HARDWARE_GYROSCOPE;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                HARDWARE_FLAG |= HARDWARE_ACCELEROMETER;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                HARDWARE_FLAG |= HARDWARE_COMPASS;
            }
            if (zCheckCameraPermission4 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                HARDWARE_FLAG |= HARDWARE_MICROPHONE;
            }
        }
        if ((HARDWARE_FLAG & i) != 0) {
            return true;
        }
        return false;
    }
}
