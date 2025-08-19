package com.bytedance.ies.nlemediajava.utils;

import X.C0IR4;
import X.C0LX7;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class MediaUtil {
    public static final MediaUtil LIZ = new MediaUtil();
    public static final LruCache<String, C0LX7> LIZIZ = new LruCache<>(100);
    public static final LruCache<String, C0IR4> LIZJ = new LruCache<>(100);
    public static final byte[] LIZLLL = {82, 73, 70, 70};
    public static final byte[] LJ = {87, 69, 66, 80};
    public static final byte[] LJFF = {104, 101, 105, 99};
    public static final byte[][] LJI = {new byte[]{-1, -40}, new byte[]{-119, 80, 78, 71, 13, 10, 26, 10}, new byte[]{71, 73, 70, 56, 55, 97}, new byte[]{71, 73, 70, 56, 57, 97}, new byte[]{66, 77}};

    public static C0IR4 LIZ(final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Function0<C0IR4> function0 = new Function0<C0IR4>() { // from class: com.bytedance.ies.nlemediajava.utils.MediaUtil$getAudioMetaDataInfo$getAudioInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C0IR4 invoke() throws JSONException, IOException, IllegalArgumentException {
                C0IR4 c0ir4;
                int i;
                int[] iArr = new int[10];
                int audioFileInfo = VEUtils.getAudioFileInfo(path, iArr);
                int i2 = 0;
                if (path.length() != 0 && new File(path).exists()) {
                    if (audioFileInfo == 0 && (i = iArr[3]) > 0) {
                        c0ir4 = new C0IR4(i);
                    } else {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            mediaMetadataRetriever.setDataSource(path);
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                                i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.nlemediajava.ut.MediaUtil$getAudioMetaDataInfo$getAudioInfo$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        c0ir4 = new C0IR4(i2);
                    }
                } else {
                    c0ir4 = new C0IR4(0);
                }
                MediaUtil.LIZJ.put(path, c0ir4);
                return c0ir4;
            }
        };
        C0IR4 c0ir4 = LIZJ.get(path);
        if (c0ir4 == null) {
            return (C0IR4) function0.invoke();
        }
        return c0ir4;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(java.lang.String r13) {
        /*
            java.lang.String r0 = "filepath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            r5 = 0
            if (r0 == 0) goto Ld
            return r5
        Ld:
            java.io.File r0 = new java.io.File
            r0.<init>(r13)
            boolean r0 = r0.exists()
            if (r0 != 0) goto L19
            return r5
        L19:
            android.media.ExifInterface r10 = new android.media.ExifInterface     // Catch: java.io.IOException -> L87
            r10.<init>(r13)     // Catch: java.io.IOException -> L87
            r3 = -1
            if (r10 == 0) goto L93
            r4 = 100022(0x186b6, float:1.4016E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10)
            java.lang.String r2 = "Orientation"
            if (r0 != 0) goto L7c
            r0 = 2
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r5] = r2
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r11[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10, r11)
            if (r0 != 0) goto L7c
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;I)I"
            r13.<init>(r5, r0)
            r0 = -880547010(0xffffffffcb83eb3e, float:-1.7290876E7)
            r13.setHashTokenValue(r0)
            r13.psm = r5
            r7 = 100022(0x186b6, float:1.4016E-40)
            java.lang.String r8 = "android/media/ExifInterface"
            java.lang.String r9 = "getAttributeInt"
            java.lang.String r12 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
        L6f:
            r0 = 3
            if (r1 == r0) goto L84
            r0 = 6
            if (r1 == r0) goto L81
            r0 = 8
            if (r1 != r0) goto L93
            r5 = 270(0x10e, float:3.78E-43)
            return r5
        L7c:
            int r1 = r10.getAttributeInt(r2, r3)
            goto L6f
        L81:
            r5 = 90
            return r5
        L84:
            r5 = 180(0xb4, float:2.52E-43)
            return r5
        L87:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.nlemediajava.ut.med5"
            java.lang.String r2 = "gexi3ori2"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L93:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.nlemediajava.utils.MediaUtil.LIZIZ(java.lang.String):int");
    }

    public static boolean LIZLLL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!new File(path).exists()) {
            return false;
        }
        try {
            byte[] bArr = new byte[12];
            FileInputStream fileInputStream = new FileInputStream(path);
            Throwable th = null;
            try {
                fileInputStream.read(bArr);
                CloseableKt.closeFinally(fileInputStream, null);
                if (Arrays.equals(LIZLLL, ArraysKt___ArraysKt.sliceArray(bArr, RangesKt___RangesKt.until(0, 4))) && Arrays.equals(LJ, ArraysKt___ArraysKt.sliceArray(bArr, RangesKt___RangesKt.until(8, 12)))) {
                    return true;
                }
                byte[][] bArr2 = LJI;
                int length = bArr2.length;
                int i = 0;
                while (i < length) {
                    byte[] bArr3 = bArr2[i];
                    i++;
                    if (Arrays.equals(bArr3, ArraysKt___ArraysKt.sliceArray(bArr, RangesKt___RangesKt.until(0, bArr3.length)))) {
                        return true;
                    }
                }
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                String upperCase = path.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
                if (StringsKt__StringsJVMKt.endsWith$default(upperCase, ".HEIC", false, 2, null) || Arrays.equals(LJFF, ArraysKt___ArraysKt.sliceArray(bArr, RangesKt___RangesKt.until(8, 12)))) {
                    return true;
                }
                ArraysKt___ArraysKt.joinToString$default(bArr, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS381S0000000_23.get$arr$(17), 30, (Object) null);
                return false;
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.nlemediajava.ut.med5", "isim", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final synchronized C0LX7 LIZJ(String path, boolean z) {
        C0LX7 c0lx7;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(path, "path");
        c0lx7 = LIZIZ.get(path);
        if (c0lx7 == null || z) {
            if (LIZLLL(path)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
                c0lx7 = new C0LX7(path, options.outWidth, options.outHeight, LIZIZ(path), 60000, 0, 0, "image", 480);
            } else {
                VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(path);
                if (videoFileInfo != null && videoFileInfo.width > 0 && videoFileInfo.height > 0 && videoFileInfo.maxDuration > 0) {
                    int i7 = videoFileInfo.width;
                    int i8 = videoFileInfo.height;
                    int i9 = videoFileInfo.rotation;
                    int i10 = videoFileInfo.maxDuration;
                    int i11 = videoFileInfo.bitrate;
                    int i12 = videoFileInfo.fps;
                    int i13 = videoFileInfo.codec;
                    int i14 = videoFileInfo.duration;
                    String videoEncodeTypeByID = VEUtils.getVideoEncodeTypeByID(i13);
                    Intrinsics.checkNotNullExpressionValue(videoEncodeTypeByID, "getVideoEncodeTypeByID(veInfo.codec)");
                    c0lx7 = new C0LX7(path, i7, i8, i9, i10, i11, i12, i13, i14, videoEncodeTypeByID);
                } else {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(path);
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata == null) {
                                i = 0;
                            } else {
                                i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 == null) {
                                i2 = 0;
                            } else {
                                i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 == null) {
                                i3 = 0;
                            } else {
                                i3 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 == null) {
                                i4 = 0;
                            } else {
                                i4 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 20);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 == null) {
                                i5 = 0;
                            } else {
                                i5 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 25);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 == null) {
                                i6 = 0;
                            } else {
                                i6 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 12);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 == null) {
                                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = "unknown";
                            }
                            c0lx7 = new C0LX7(path, i, i2, i3, i4, i5, i6, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7, 384);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.nlemediajava.ut.med5", "grea1vimet1di", "java/lang/Exception", ProfileManager.VERSION);
                            c0lx7 = new C0LX7(path, 0, 0, 0, 0, 0, 0, null, 992);
                        }
                        mediaMetadataRetriever.release();
                    } catch (Throwable th) {
                        mediaMetadataRetriever.release();
                        throw th;
                    }
                }
            }
            LIZIZ.put(path, c0lx7);
        }
        return c0lx7;
    }
}
