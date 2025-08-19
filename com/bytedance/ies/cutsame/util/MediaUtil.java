package com.bytedance.ies.cutsame.util;

import X.C1097210eY8;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEUtils;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class MediaUtil {
    public static final MediaUtil LIZ = new MediaUtil();
    public static final LruCache<String, C1097210eY8> LIZIZ = new LruCache<>(100);
    public static final LruCache<String, String> LIZJ;
    public static final byte[] LIZLLL;
    public static final byte[] LJ;
    public static final byte[] LJFF;
    public static final byte[][] LJI;

    static {
        new LruCache(100);
        LIZJ = new LruCache<>(100);
        LIZLLL = new byte[]{82, 73, 70, 70};
        LJ = new byte[]{87, 69, 66, 80};
        LJFF = new byte[]{104, 101, 105, 99};
        LJI = new byte[][]{new byte[]{-1, -40}, new byte[]{-119, 80, 78, 71, 13, 10, 26, 10}, new byte[]{71, 73, 70, 56, 55, 97}, new byte[]{71, 73, 70, 56, 57, 97}, new byte[]{66, 77}};
    }

    public final Size getVideoSize(Context context, String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        C1097210eY8 c1097210eY8LIZ = LIZ(context, videoPath);
        int i = c1097210eY8LIZ.LIZIZ;
        int i2 = c1097210eY8LIZ.LIZJ;
        int i3 = c1097210eY8LIZ.LIZLLL;
        if (i3 == 90 || i3 == 270) {
            i2 = i;
            i = i2;
        }
        return new Size(i, i2);
    }

    public static boolean LIZIZ(Context context, String path) {
        ContentResolver contentResolver;
        String type;
        Intrinsics.checkNotNullParameter(path, "path");
        FileUtils.LIZ.getClass();
        if (!FileUtils.LJFF(context, path)) {
            return false;
        }
        try {
            final byte[] bArr = new byte[12];
            Throwable th = null;
            if (FileUtils.LJI(path)) {
                Uri uri = Uri.parse(path);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(path)");
                FileUtils.LIZLLL(context, uri, new Function1<FileDescriptor, Unit>() { // from class: com.bytedance.ies.cutsame.util.MediaUtil$isImage$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FileDescriptor fileDescriptor) throws Throwable {
                        FileDescriptor fileDescriptor2 = fileDescriptor;
                        if (fileDescriptor2 != null) {
                            byte[] bArr2 = bArr;
                            FileInputStream fileInputStream = new FileInputStream(fileDescriptor2);
                            try {
                                fileInputStream.read(bArr2);
                                CloseableKt.closeFinally(fileInputStream, null);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.cut1.uti.MediaUtil$isImage$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        CloseableKt.closeFinally(fileInputStream, th);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    th = null;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                FileInputStream fileInputStream = new FileInputStream(path);
                try {
                    fileInputStream.read(bArr);
                    CloseableKt.closeFinally(fileInputStream, null);
                } finally {
                }
            }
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
            FileUtils.LIZ.getClass();
            if (FileUtils.LJI(path)) {
                LruCache<String, String> lruCache = LIZJ;
                String str = lruCache.get(path);
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                if (str.length() <= 0) {
                    if (context != null && (contentResolver = context.getContentResolver()) != null && (type = contentResolver.getType(Uri.parse(path))) != null) {
                        str2 = type;
                    }
                    lruCache.put(path, str2);
                    str = str2;
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "image", false, 2, (Object) null)) {
                    return true;
                }
            }
            ArraysKt___ArraysKt.joinToString$default(bArr, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS381S0000000_23.get$arr$(15), 30, (Object) null);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.med5", "isim", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final synchronized C1097210eY8 LIZ(Context context, String path) {
        C1097210eY8 c1097210eY8;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(path, "path");
        c1097210eY8 = LIZIZ.get(path);
        if (c1097210eY8 == null) {
            int i7 = 0;
            if (LIZIZ(context, path)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                FileUtils.LIZ.getClass();
                FileUtils.LIZIZ(context, options, path);
                VEUtils.VEVideoFileInfo videoFileInfo = com.ss.android.vesdk.VEUtils.getVideoFileInfo(path);
                if (videoFileInfo != null) {
                    i7 = videoFileInfo.rotation;
                }
                Size size = new Size(options.outWidth, options.outHeight);
                c1097210eY8 = new C1097210eY8(path, size.width, size.height, i7, 60000, 0, 0, 0, 0, "image", 2016);
            } else {
                VEUtils.VEVideoFileInfo videoFileInfo2 = com.ss.android.vesdk.VEUtils.getVideoFileInfo(path);
                if (videoFileInfo2 != null && videoFileInfo2.width > 0 && videoFileInfo2.height > 0 && videoFileInfo2.maxDuration > 0) {
                    int i8 = videoFileInfo2.width;
                    int i9 = videoFileInfo2.height;
                    int i10 = videoFileInfo2.rotation;
                    int i11 = videoFileInfo2.maxDuration;
                    int i12 = videoFileInfo2.bitrate;
                    int i13 = videoFileInfo2.fps;
                    int i14 = videoFileInfo2.codec;
                    int i15 = videoFileInfo2.duration;
                    String videoEncodeTypeByID = com.ss.android.vesdk.VEUtils.getVideoEncodeTypeByID(i14);
                    Intrinsics.checkNotNullExpressionValue(videoEncodeTypeByID, "getVideoEncodeTypeByID(veInfo.codec)");
                    c1097210eY8 = new C1097210eY8(path, i8, i9, i10, i11, i12, i13, i14, i15, videoEncodeTypeByID, 96);
                } else {
                    FileUtils.LIZ.getClass();
                    MediaMetadataRetriever mediaMetadataRetrieverLJ = FileUtils.LJ(context, path);
                    try {
                        try {
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJ, 18);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata == null) {
                                i = 0;
                            } else {
                                i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJ, 19);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 == null) {
                                i2 = 0;
                            } else {
                                i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJ, 24);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 == null) {
                                i3 = 0;
                            } else {
                                i3 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJ, 9);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 == null) {
                                i4 = 0;
                            } else {
                                i4 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJ, 20);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 == null) {
                                i5 = 0;
                            } else {
                                i5 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJ, 25);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 == null) {
                                i6 = 0;
                            } else {
                                i6 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJ, 12);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 == null) {
                                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = "unknown";
                            }
                            c1097210eY8 = new C1097210eY8(path, i, i2, i3, i4, i5, i6, 0, 0, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7, 1632);
                            try {
                                mediaMetadataRetrieverLJ.release();
                            } catch (Exception e) {
                                e = e;
                                str = "c.b.ie.cut1.uti.med5";
                                str2 = "grea1vimet1di";
                                str3 = "java/lang/Exception";
                                str4 = ProfileManager.VERSION;
                                CatcherTrace.reportThrowable(e, str, str2, str3, str4);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                LIZIZ.put(path, c1097210eY8);
                                return c1097210eY8;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.cut1.uti.med5", "grea1vimet1di", "java/lang/Exception", ProfileManager.VERSION);
                            c1097210eY8 = new C1097210eY8(path, 0, 0, 0, 0, 0, 0, 0, 0, null, 4064);
                            try {
                                mediaMetadataRetrieverLJ.release();
                            } catch (Exception e3) {
                                e = e3;
                                str = "c.b.ie.cut1.uti.med5";
                                str2 = "grea1vimet1di";
                                str3 = "java/lang/Exception";
                                str4 = ProfileManager.VERSION;
                                CatcherTrace.reportThrowable(e, str, str2, str3, str4);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                LIZIZ.put(path, c1097210eY8);
                                return c1097210eY8;
                            }
                        }
                    } finally {
                    }
                }
            }
            LIZIZ.put(path, c1097210eY8);
        }
        return c1097210eY8;
    }
}
