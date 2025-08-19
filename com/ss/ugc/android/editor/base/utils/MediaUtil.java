package com.ss.ugc.android.editor.base.utils;

import X.C548520LWl;
import X.C568510MBi;
import X.C568520MBj;
import X.C721270SAw;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.util.LruCache;
import android.util.Size;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.vesdk.VEUtils;
import java.io.FileInputStream;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class MediaUtil {
    public static final MediaUtil LIZ = new MediaUtil();
    public static final LruCache<String, C548520LWl> LIZIZ = new LruCache<>(LivePhotoEditExperiments.DEFAULT);
    public static final byte[] LIZJ;
    public static final byte[] LIZLLL;
    public static final byte[][] LJ;

    static {
        new LruCache(LivePhotoEditExperiments.DEFAULT);
        LIZJ = new byte[]{82, 73, 70, 70};
        LIZLLL = new byte[]{87, 69, 66, 80};
        LJ = new byte[][]{new byte[]{-1, -40}, new byte[]{-119, 80, 78, 71, 13, 10, 26, 10}, new byte[]{71, 73, 70, 56, 55, 97}, new byte[]{71, 73, 70, 56, 57, 97}, new byte[]{66, 77}, new byte[]{0, 0, 0, 24, 102, 116, 121, 112, 104, 101, 105, 99}};
    }

    public static boolean LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!C568520MBj.LIZ(path)) {
            return false;
        }
        try {
            byte[] bArr = new byte[12];
            FileInputStream fileInputStream = new FileInputStream(path);
            Throwable th = null;
            try {
                fileInputStream.read(bArr);
                CloseableKt.closeFinally(fileInputStream, null);
                if (Arrays.equals(LIZJ, ArraysKt___ArraysKt.sliceArray(bArr, RangesKt___RangesKt.until(0, 4))) && Arrays.equals(LIZLLL, ArraysKt___ArraysKt.sliceArray(bArr, RangesKt___RangesKt.until(8, 12)))) {
                    return true;
                }
                for (byte[] bArr2 : LJ) {
                    if (Arrays.equals(bArr2, ArraysKt___ArraysKt.sliceArray(bArr, ArraysKt___ArraysKt.getIndices(bArr2)))) {
                        return true;
                    }
                }
                C721270SAw.LIZIZ("MediaUtil", "file header: " + ArraysKt___ArraysKt.joinToString$default(bArr, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS381S0000000_23.get$arr$(270), 30, (Object) null));
                return false;
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.ut.med5", "isim", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isImage ");
            sb.append(path);
            sb.append(" error ");
            sb.append(e);
            C721270SAw.LIZLLL("MediaUtil", StringBuilderCache.release(sb));
            return false;
        }
    }

    public final synchronized C548520LWl LIZ(String path) {
        C548520LWl c548520LWl;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(path, "path");
        c548520LWl = LIZIZ.get(path);
        if (c548520LWl == null) {
            if (LIZIZ(path)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
                int iLIZ = C568510MBi.LIZ(path);
                Size size = new Size(options.outWidth, options.outHeight);
                c548520LWl = new C548520LWl(path, size.getWidth(), size.getHeight(), iLIZ, 60000, 0, 0, "image", 6112);
            } else {
                int[] iArr = new int[11];
                int videoFileInfo = VEUtils.getVideoFileInfo(path, iArr);
                if (videoFileInfo == 0 && iArr[0] > 0 && iArr[1] > 0 && iArr[10] > 0) {
                    int i7 = iArr[0];
                    int i8 = iArr[1];
                    int i9 = iArr[2];
                    int i10 = iArr[10];
                    int i11 = iArr[4];
                    int i12 = iArr[5];
                    int i13 = iArr[6];
                    int i14 = iArr[7];
                    int i15 = iArr[8];
                    int i16 = iArr[3];
                    String videoEncodeTypeByID = VEUtils.getVideoEncodeTypeByID(i15);
                    Intrinsics.checkNotNullExpressionValue(videoEncodeTypeByID, "getVideoEncodeTypeByID(...)");
                    c548520LWl = new C548520LWl(path, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, videoEncodeTypeByID, iArr[9]);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VEUtils.getVideoFileInfo ");
                    sb.append(path);
                    sb.append(": ");
                    sb.append(videoFileInfo);
                    C721270SAw.LIZLLL("MediaUtil", StringBuilderCache.release(sb));
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(path);
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                                i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                            } else {
                                i = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
                                i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                            } else {
                                i2 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 != null) {
                                i3 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
                            } else {
                                i3 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 != null) {
                                i4 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                            } else {
                                i4 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 20);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 != null) {
                                i5 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
                            } else {
                                i5 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 25);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 != null) {
                                i6 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6);
                            } else {
                                i6 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 12);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 == null) {
                                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = "unknown";
                            }
                            c548520LWl = new C548520LWl(path, i, i2, i3, i4, i5, i6, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7, 5728);
                            mediaMetadataRetriever.release();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.ut.med5", "grea1vimet1di", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MediaMetadataRetriever ");
                            sb2.append(path);
                            sb2.append("   ");
                            sb2.append(e);
                            C721270SAw.LIZLLL("MediaUtil", StringBuilderCache.release(sb2));
                            c548520LWl = new C548520LWl(path, 0, 0, 0, 0, 0, 0, null, 8160);
                            mediaMetadataRetriever.release();
                        }
                    } catch (Throwable th) {
                        mediaMetadataRetriever.release();
                        throw th;
                    }
                }
            }
            LIZIZ.put(path, c548520LWl);
        }
        return c548520LWl;
    }
}
