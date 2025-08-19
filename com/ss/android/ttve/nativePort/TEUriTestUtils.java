package com.ss.android.ttve.nativePort;

import android.media.ExifInterface;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes5.dex */
public class TEUriTestUtils {
    public static native int checkVideo(String str);

    public static int com_ss_android_ttve_nativePort_TEUriTestUtils_1315081264_android_media_ExifInterface_getAttributeInt(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(1315081264);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    public static native int decodeImageFile(String str);

    public static native int getColorGamut(String str);

    public static native int getImageInfo(String str);

    public static native boolean isFileExistCompat(String str);

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r6 == null) goto L50;
     */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0091: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:69:? (LINE:33947793), block:B:52:0x0091 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getRotation(android.content.ContentResolver r9, java.lang.String r10) throws java.io.IOException {
        /*
            boolean r0 = com.ss.android.vesdk.VEFileUtils.isAndroidUriPath(r10)
            r8 = -1
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "getRotation"
            java.lang.String r2 = "c.s.a.ttve.nativePort.TEUriTestUtils"
            r6 = 0
            if (r0 != 0) goto L16
            android.media.ExifInterface r6 = new android.media.ExifInterface     // Catch: java.io.IOException -> L88
            r6.<init>(r10)     // Catch: java.io.IOException -> L88
            goto L6c
        L16:
            if (r9 != 0) goto L20
            java.lang.String r1 = "TEUriTestUtils"
            java.lang.String r0 = "contentResolver should not be null after Android Q"
            X.C1765120vvP.LIZJ(r1, r0)
            return r8
        L20:
            android.net.Uri r1 = android.net.Uri.parse(r10)
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r7 = r9.openFileDescriptor(r1, r0)     // Catch: java.io.IOException -> L45 java.io.FileNotFoundException -> L53 java.lang.Throwable -> L9f
            if (r7 != 0) goto L2d
            return r8
        L2d:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.io.IOException -> L41 java.io.FileNotFoundException -> L43 java.lang.Throwable -> L90
            r0 = 24
            if (r1 < r0) goto L3d
            android.media.ExifInterface r1 = new android.media.ExifInterface     // Catch: java.io.IOException -> L41 java.io.FileNotFoundException -> L43 java.lang.Throwable -> L90
            java.io.FileDescriptor r0 = r7.getFileDescriptor()     // Catch: java.io.IOException -> L41 java.io.FileNotFoundException -> L43 java.lang.Throwable -> L90
            r1.<init>(r0)     // Catch: java.io.IOException -> L41 java.io.FileNotFoundException -> L43 java.lang.Throwable -> L90
            r6 = r1
        L3d:
            r7.close()     // Catch: java.io.IOException -> L63
            goto L6a
        L41:
            r0 = move-exception
            goto L47
        L43:
            r1 = move-exception
            goto L55
        L45:
            r0 = move-exception
            r7 = r6
        L47:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)     // Catch: java.lang.Throwable -> L90
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L90
            if (r7 == 0) goto L8f
            r7.close()     // Catch: java.io.IOException -> L63
            return r8
        L53:
            r1 = move-exception
            r7 = r6
        L55:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L90
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L90
            if (r7 == 0) goto L8f
            r7.close()     // Catch: java.io.IOException -> L63
            goto L87
        L63:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6a:
            if (r6 == 0) goto L8f
        L6c:
            java.lang.String r0 = "Orientation"
            r2 = 0
            int r1 = com_ss_android_ttve_nativePort_TEUriTestUtils_1315081264_android_media_ExifInterface_getAttributeInt(r6, r0, r2)
            r0 = 3
            if (r1 == r0) goto L84
            r0 = 6
            if (r1 == r0) goto L81
            r0 = 8
            if (r1 == r0) goto L7e
            return r2
        L7e:
            r0 = 270(0x10e, float:3.78E-43)
            return r0
        L81:
            r0 = 90
            return r0
        L84:
            r0 = 180(0xb4, float:2.52E-43)
            return r0
        L87:
            return r8
        L88:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L8f:
            return r8
        L90:
            r1 = move-exception
            if (r7 == 0) goto La0
            r7.close()     // Catch: java.io.IOException -> L97
            throw r1
        L97:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L9f:
            r1 = move-exception
        La0:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.nativePort.TEUriTestUtils.getRotation(android.content.ContentResolver, java.lang.String):int");
    }
}
