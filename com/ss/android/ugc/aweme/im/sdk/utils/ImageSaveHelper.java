package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C0M7K;
import X.C1740710vI2;
import X.C1746130vQm;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1893240zG3;
import X.C1893270zG6;
import X.C1900090zR6;
import X.C470940ISb;
import X.C526500Ke5;
import X.C532670Ko2;
import X.InterfaceC1877440yqZ;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.DtfsUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.fresco.heif.HeifBitmapFactoryImpl;
import com.bytedance.fresco.heif.HeifDecoder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imageformat.ImageFormatChecker;
import com.facebook.imagepipeline.cache.ImageDiskEncryptUtils;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes32.dex */
public class ImageSaveHelper {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    public interface SaveImageListener {
        void onSaveFailed();

        void onSaveSuccess();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory());
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11b7bc));
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1740710vI2.LIZJ()).getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("im_pic_download_temp");
        sb2.append(str);
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
        sb3.append("/");
        sb3.append(C1740710vI2.LIZJ().getString(R.string.app_name));
        sb3.append("/");
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(Environment.DIRECTORY_PICTURES);
        sb4.append("/抖音图片/");
        LIZLLL = StringBuilderCache.release(sb4);
    }

    public static void LIZJ(C1893270zG6 c1893270zG6) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(c1893270zG6.LIZ, "save_from_local_success");
        c1849320y7D.LJIL(c1893270zG6.LIZIZ, "save_from_disk_success");
        c1849320y7D.LJIL(c1893270zG6.LIZJ, "bitmap_from_datasource_notnull");
        c1849320y7D.LJIL(c1893270zG6.LIZLLL, "save_from_bitmap_success");
        C1866710yZG.LJFF("im_save_image", c1849320y7D.builder());
    }

    public static void LJIIIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file));
        C1740710vI2.LIZJ().sendBroadcast(intent);
    }

    public static boolean LIZ(String str) throws Throwable {
        Pair pairLIZIZ = C526500Ke5.LIZIZ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(pairLIZIZ);
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb));
        if (pairLIZIZ != null && !TextUtils.isEmpty((CharSequence) pairLIZIZ.getFirst()) && !TextUtils.isEmpty((CharSequence) pairLIZIZ.getSecond())) {
            if (!"image/heif".equals(pairLIZIZ.getSecond()) && !"image/heic".equals(pairLIZIZ.getSecond())) {
                return false;
            }
            return true;
        }
        ImageFormat imageFormat = ImageFormatChecker.getImageFormat(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("type: ");
        sb2.append(pairLIZIZ);
        sb2.append(" format name = ");
        sb2.append(imageFormat.getName());
        sb2.append(" format ex = ");
        sb2.append(imageFormat.getFileExtension());
        sb2.append(" format = ");
        sb2.append(imageFormat);
        sb2.append(" HeifDecoder.HEIF_FORMAT = ");
        ImageFormat imageFormat2 = HeifDecoder.HEIF_FORMAT;
        sb2.append(imageFormat2);
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb2));
        return imageFormat.equals(imageFormat2);
    }

    public static boolean LJIIIIZZ(C0M7K c0m7k) throws Throwable {
        String str;
        String str2;
        if (c0m7k.isVideo().booleanValue()) {
            IMLog.i("ImageSaveHelper", "saveModelToGalleryQ video");
            String path = c0m7k.getPath();
            String mimeType = c0m7k.getMimeType();
            if (TextUtils.isEmpty(mimeType)) {
                mimeType = "video/mp4";
            }
            Uri uriLJ = BdMediaFileSystem.LJ(C1740710vI2.LIZJ(), C532670Ko2.LIZ(".mp4"), mimeType, LIZLLL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveVideoToGalleryQ path = ");
            sb.append(path);
            sb.append(", mimeType = ");
            sb.append(mimeType);
            sb.append(", uri = ");
            sb.append(uriLJ);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb));
            if (uriLJ == null || TextUtils.isEmpty(uriLJ.toString())) {
                return false;
            }
            if (!BdFileSystem.isUriExists(C1740710vI2.LIZJ(), uriLJ)) {
                boolean zLIZLLL = C1900090zR6.LIZLLL(uriLJ, path);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveVideoToGalleryQ copy file result = ");
                sb2.append(zLIZLLL);
                IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("saveVideoToGalleryQ res = ");
                sb3.append(zLIZLLL);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
                return zLIZLLL;
            }
            IMLog.i("ImageSaveHelper", "saveVideoToGalleryQ uri not exist");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("saveVideoToGalleryQ isUriExists  res = ");
            sb4.append(false);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb4));
            return false;
        }
        IMLog.i("ImageSaveHelper", "saveModelToGalleryQ image");
        String path2 = c0m7k.getPath();
        Pair pairLIZIZ = C526500Ke5.LIZIZ(path2);
        if (pairLIZIZ != null && pairLIZIZ.getFirst() != null && pairLIZIZ.getSecond() != null) {
            str = (String) pairLIZIZ.getFirst();
            str2 = (String) pairLIZIZ.getSecond();
        } else {
            str = ".jpg";
            str2 = "image/jpeg";
        }
        Uri uriCreateImageUri = BdMediaFileSystem.createImageUri(C1740710vI2.LIZJ(), C532670Ko2.LIZ(str), str2, LIZLLL);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("saveImageToGalleryQ path = ");
        sb5.append(path2);
        sb5.append(", mimeType = ");
        sb5.append(str2);
        sb5.append(", uri = ");
        sb5.append(uriCreateImageUri);
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb5));
        if (uriCreateImageUri == null || TextUtils.isEmpty(uriCreateImageUri.toString())) {
            return false;
        }
        if (!BdFileSystem.isUriExists(C1740710vI2.LIZJ(), uriCreateImageUri)) {
            boolean zLIZLLL2 = C1900090zR6.LIZLLL(uriCreateImageUri, path2);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("saveImageToGalleryQ copy file result = ");
            sb6.append(zLIZLLL2);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("saveImageToGalleryQ res = ");
            sb7.append(zLIZLLL2);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb7));
            return zLIZLLL2;
        }
        IMLog.i("ImageSaveHelper", "saveImageToGalleryQ uri not exist");
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("saveImageToGalleryQ isUriExists  res = ");
        sb8.append(false);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb8));
        return false;
    }

    public static void LIZIZ(String str, boolean z) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(z ? 1 : 0, "is_success");
        c1849320y7D.LJJIFFI(MiPushCommandMessage.KEY_REASON, str);
        C1866710yZG.LJFF("im_save_heif_image", c1849320y7D.builder());
    }

    public static boolean LJII(Boolean bool, String str, String str2) throws Throwable {
        String strSubstring;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filePath: ");
        sb.append(str);
        sb.append(", useEncrypt: ");
        sb.append(bool);
        sb.append(", saveDir: ");
        sb.append(str2);
        sb.append(" ，isHeif :");
        sb.append(LIZ(str));
        sb.append("， isMainThread = ");
        sb.append(C470940ISb.LIZ());
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb));
        String str4 = ".jpg";
        if (DtfsUtils.isAndroidQOrLater()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("filePath: ");
            sb2.append(str);
            sb2.append(", useEncrypt: ");
            sb2.append(bool);
            sb2.append(", saveDir: ");
            sb2.append(str2);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb2));
            Pair pairLIZIZ = C526500Ke5.LIZIZ(str);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("type: ");
            sb3.append(pairLIZIZ);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb3));
            if (pairLIZIZ != null && pairLIZIZ.getFirst() != null && pairLIZIZ.getSecond() != null) {
                str4 = (String) pairLIZIZ.getFirst();
                str3 = (String) pairLIZIZ.getSecond();
            } else {
                str3 = "image/jpeg";
            }
            String strLIZ = C532670Ko2.LIZ(str4);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("resName: ");
            sb4.append(strLIZ);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb4));
            if (str2 == null) {
                str2 = LIZLLL;
            }
            if (LIZ(str)) {
                String str5 = LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str5);
                sb5.append(strLIZ);
                String strRelease = StringBuilderCache.release(sb5);
                boolean zLJ = LJ(strRelease, str2, strLIZ, LJFF(bool, str, str5, strLIZ, strRelease));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("isHeif file res = ");
                sb6.append(zLJ);
                IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb6));
                if (!zLJ) {
                    return LJI(bool, str, str3, strLIZ, str2);
                }
                return zLJ;
            }
            boolean zLJI = LJI(bool, str, str3, strLIZ, str2);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("not Heif file res = ");
            sb7.append(zLJI);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb7));
            return zLJI;
        }
        if ("vivo".equalsIgnoreCase(Build.BRAND)) {
            boolean zBooleanValue = bool.booleanValue();
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("useEncrypt: ");
            sb8.append(zBooleanValue);
            sb8.append(", filePath: ");
            sb8.append(str);
            sb8.append(", saveDir: ");
            sb8.append(str2);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb8));
            int iLastIndexOf = str.lastIndexOf("/");
            int iLastIndexOf2 = str.lastIndexOf(".");
            if (iLastIndexOf2 != -1 && iLastIndexOf <= iLastIndexOf2) {
                strSubstring = str.substring(iLastIndexOf2);
            } else {
                strSubstring = "";
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                str4 = strSubstring;
            }
            String strLIZ2 = C532670Ko2.LIZ(str4);
            if (str2 == null) {
                str2 = LIZ;
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(str2);
            sb9.append(strLIZ2);
            String strRelease2 = StringBuilderCache.release(sb9);
            if (LIZ(str)) {
                String str6 = LIZIZ;
                boolean zLJFF = LJFF(Boolean.valueOf(zBooleanValue), str, str6, strLIZ2, strRelease2);
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(str6);
                sb10.append(strLIZ2);
                boolean zLJ2 = LJ(StringBuilderCache.release(sb10), str2, strLIZ2, zLJFF);
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("isHeif file res = ");
                sb11.append(zLJ2);
                IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb11));
                if (!zLJ2) {
                    return LJFF(Boolean.valueOf(zBooleanValue), str, str2, strLIZ2, strRelease2);
                }
                return zLJ2;
            }
            boolean zLJFF2 = LJFF(Boolean.valueOf(zBooleanValue), str, str2, strLIZ2, strRelease2);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("not heif file res = ");
            sb12.append(zLJFF2);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb12));
            if (!zLJFF2) {
                return zLJFF2;
            }
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("vivo: ");
            sb13.append(strRelease2);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb13));
            LJIIIZ(strRelease2);
            return zLJFF2;
        }
        Pair pairLIZIZ2 = C526500Ke5.LIZIZ(str);
        if (pairLIZIZ2 != null && pairLIZIZ2.getFirst() != null && pairLIZIZ2.getSecond() != null) {
            str4 = (String) pairLIZIZ2.getFirst();
        }
        if (str2 == null) {
            str2 = LIZJ;
        }
        String strLIZ3 = C532670Ko2.LIZ(str4);
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append(str2);
        sb14.append(strLIZ3);
        String strRelease3 = StringBuilderCache.release(sb14);
        if (LIZ(str)) {
            String str7 = LIZIZ;
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append(str7);
            sb15.append(strLIZ3);
            boolean zLJ3 = LJ(StringBuilderCache.release(sb15), str2, strLIZ3, LJFF(bool, str, str7, strLIZ3, strRelease3));
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("isHeif file res = ");
            sb16.append(zLJ3);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb16));
            if (!zLJ3) {
                return LJFF(bool, str, str2, strLIZ3, strRelease3);
            }
            return zLJ3;
        }
        boolean zLJFF3 = LJFF(bool, str, str2, strLIZ3, strRelease3);
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append("not heif file res = ");
        sb17.append(zLJFF3);
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb17));
        if (!zLJFF3) {
            return zLJFF3;
        }
        LJIIIZ(strRelease3);
        return zLJFF3;
    }

    public static boolean LJ(String str, String str2, String str3, boolean z) {
        boolean zLIZLLL;
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
        boolean z2;
        if (!z) {
            return false;
        }
        IMLog.i("ImageSaveHelper", "filePath: " + str + ", \n saveDir: " + str2 + ", isMainThread = " + C470940ISb.LIZ());
        File file = new File(str);
        if (file.exists() && file.canRead()) {
            try {
                Bitmap bitmapDecodeStream = new HeifBitmapFactoryImpl().decodeStream(new FileInputStream(file), null, null);
                IMLog.i(" ImageSaveHelper get bitmap = " + bitmapDecodeStream);
                if (bitmapDecodeStream == null) {
                    zLIZLLL = false;
                    zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = false;
                } else {
                    zLIZLLL = LIZLLL(bitmapDecodeStream, ".jpg", str2, str3);
                    zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    bitmapDecodeStream.recycle();
                }
                StringBuilder sb = new StringBuilder("bitmap is null:");
                if (bitmapDecodeStream == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                LIZIZ(sb.toString(), zLIZLLL);
                IMLog.i("ImageSaveHelper delete handle result = " + zLIZLLL + " deleteFileResult = " + zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                return zLIZLLL;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ima7", "sahei2tgal", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.LIZJ("ImageSaveHelper saveHeifToGallery throwbale =  " + Log.getStackTraceString(th));
                LIZIZ("throw error", false);
                return false;
            }
        }
        IMLog.LIZJ("oldFile not operate");
        return false;
    }

    public static void saveImageToGallery(final Boolean bool, final Boolean bool2, final UrlModel urlModel, SaveImageListener saveImageListener) {
        final C1893240zG3 c1893240zG3 = new C1893240zG3(bool2, saveImageListener);
        if (!ImFrescoHelper.LJJIIJZLJL(urlModel)) {
            c1893240zG3.LIZ(null, null);
            return;
        }
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null && urlList.size() > 0) {
            String str = urlList.get(0);
            if (!TextUtils.isEmpty(str)) {
                Uri uri = Uri.parse(str);
                if (!TextUtils.isEmpty(uri.getPath()) && FileUtils.exists(uri.getPath())) {
                    IMLog iMLog = IMLog.LIZ;
                    c1893240zG3.LIZ(uri.getPath(), null);
                    return;
                }
            }
        }
        C1746130vQm c1746130vQmLJIJJLI = ImFrescoHelper.LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expValue: { 'enable': ");
        sb.append(c1746130vQmLJIJJLI.LIZ);
        sb.append(",'firstCacheSize': ");
        sb.append(c1746130vQmLJIJJLI.LIZIZ);
        sb.append(",'secondCacheSize': ");
        sb.append(c1746130vQmLJIJJLI.LIZJ);
        sb.append(",'thirdCacheSize': ");
        sb.append(c1746130vQmLJIJJLI.LIZLLL);
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb));
        ImFrescoHelper.LJJJIL(urlModel, new InterfaceC1877440yqZ() { // from class: X.0zG2
            @Override // X.InterfaceC1877440yqZ
            public final void onFailure(RuntimeException runtimeException) {
                ((C1893240zG3) c1893240zG3).LIZ(null, null);
                IMLog.LIZLLL("ImageSaveHelper", "requestImage callback onFailure:", runtimeException);
            }

            @Override // X.InterfaceC1877440yqZ
            public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                IMLog.i("ImageSaveHelper", "requestImage callback onSuccess");
                String strLJJII = ImFrescoHelper.LJJII(urlModel, bool.booleanValue(), bool2.booleanValue());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("imageUrl: ");
                sb2.append(strLJJII);
                IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb2));
                if (!StringUtils.isEmpty(strLJJII)) {
                    String strLJIL = ImFrescoHelper.LJIL(C1740710vI2.LIZJ(), strLJJII, bool.booleanValue(), bool2.booleanValue());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("imageAbsolutePath: ");
                    sb3.append(strLJIL);
                    IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb3));
                    ((C1893240zG3) c1893240zG3).LIZ(strLJIL, dataSource);
                    return;
                }
                ((C1893240zG3) c1893240zG3).LIZ(null, dataSource);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static boolean LIZLLL(Bitmap bitmap, String str, String str2, String str3) throws IOException {
        boolean z;
        boolean z2;
        String str4 = str2;
        String strLIZ = str3;
        String extensionName = str;
        String str5 = ".jpg";
        String str6 = "saveBitmapToGallery:";
        if (DtfsUtils.isAndroidQOrLater()) {
            Intrinsics.checkNotNullParameter(extensionName, "extensionName");
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = extensionName.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str7 = null;
            if (StringsKt__StringsJVMKt.endsWith$default(lowerCase, "jpeg", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(lowerCase, "jpg", false, 2, null)) {
                str7 = "image/jpeg";
            } else if (StringsKt__StringsJVMKt.endsWith$default(lowerCase, "png", false, 2, null)) {
                str7 = "image/png";
            } else if (StringsKt__StringsJVMKt.endsWith$default(lowerCase, "gif", false, 2, null)) {
                str7 = "image/gif";
            } else if (StringsKt__StringsJVMKt.endsWith$default(lowerCase, "bmp", false, 2, null)) {
                str7 = "image/bmp";
            } else if (StringsKt__StringsJVMKt.endsWith$default(lowerCase, LiveAudienceAvatarConfig.V2, false, 2, null)) {
                str7 = "image/webp";
            }
            if (TextUtils.isEmpty(extensionName) || TextUtils.isEmpty(str7)) {
                extensionName = ".jpg";
                str7 = "image/jpeg";
            }
            if (TextUtils.isEmpty(strLIZ)) {
                strLIZ = C532670Ko2.LIZ(extensionName);
            }
            if (str4 == null) {
                str4 = LIZLLL;
            }
            Uri uriCreateImageUri = BdMediaFileSystem.createImageUri(C1740710vI2.LIZJ(), strLIZ, str7, str4);
            if (uriCreateImageUri != null && !TextUtils.isEmpty(uriCreateImageUri.toString())) {
                try {
                    OutputStream outputStreamOpenOutputStream = C1740710vI2.LIZJ().getContentResolver().openOutputStream(uriCreateImageUri);
                    if (outputStreamOpenOutputStream != null) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStreamOpenOutputStream);
                        outputStreamOpenOutputStream.flush();
                        outputStreamOpenOutputStream.close();
                        return true;
                    }
                    IMLog.e("ImageSaveHelper", "saveBitmapToGallery outputStream is null");
                    return false;
                } catch (FileNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima7", "sabittgalq", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    IMLog.LIZLLL("ImageSaveHelper", "saveBitmapToGallery:", e);
                    return false;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.ima7", "sabittgalq", "java/io/IOException", ProfileManager.VERSION);
                    IMLog.LIZLLL("ImageSaveHelper", "saveBitmapToGallery:", e2);
                    return false;
                }
            }
            return false;
        }
        if (str4 == null) {
            str4 = LIZJ;
        }
        File file = new File(str4);
        if (!file.exists() && !file.mkdir()) {
            IMLog.i("ImageSaveHelper", "saveBitmapToGallery, create folder failed.");
            return false;
        }
        if (TextUtils.isEmpty(extensionName)) {
            extensionName = ".jpg";
        }
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = C532670Ko2.LIZ(extensionName);
        }
        String str8 = str4 + strLIZ;
        File file2 = new File(str8);
        if ("vivo".equalsIgnoreCase(Build.BRAND)) {
            if (LIZJ.equals(str4)) {
                str4 = LIZ;
            }
            if (!TextUtils.isEmpty(extensionName)) {
                str5 = extensionName;
            }
            if (str4 == null) {
                str4 = LIZ;
            }
            if (TextUtils.isEmpty(strLIZ)) {
                strLIZ = C532670Ko2.LIZ(str5);
            }
            String str9 = str4 + strLIZ;
            File file3 = new File(str9);
            IMLog.LIZIZ("ImageSaveHelper", "saveBitmapToGallery: vivoSaveFile " + file3);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                z2 = true;
                str6 = 1;
                str6 = 1;
                str6 = 1;
            } catch (FileNotFoundException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.ut.ima7", "sabittvivgal", "java/io/FileNotFoundException", ProfileManager.VERSION);
                IMLog.LIZLLL("ImageSaveHelper", str6, e3);
                z2 = false;
                CrashlyticsWrapper.log("vivo: " + str9);
                IMLog.LIZIZ("ImageSaveHelper", "saveBitmapToGallery: vivoSaveFile " + file3 + ", result = " + z2);
                LJIIIZ(str9);
                return z2;
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.ut.ima7", "sabittvivgal", "java/io/IOException", ProfileManager.VERSION);
                IMLog.LIZLLL("ImageSaveHelper", str6, e4);
                z2 = false;
                CrashlyticsWrapper.log("vivo: " + str9);
                IMLog.LIZIZ("ImageSaveHelper", "saveBitmapToGallery: vivoSaveFile " + file3 + ", result = " + z2);
                LJIIIZ(str9);
                return z2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ima7", "sabittvivgal", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.LIZLLL("ImageSaveHelper", str6, th);
                z2 = false;
                CrashlyticsWrapper.log("vivo: " + str9);
                IMLog.LIZIZ("ImageSaveHelper", "saveBitmapToGallery: vivoSaveFile " + file3 + ", result = " + z2);
                LJIIIZ(str9);
                return z2;
            }
            CrashlyticsWrapper.log("vivo: " + str9);
            IMLog.LIZIZ("ImageSaveHelper", "saveBitmapToGallery: vivoSaveFile " + file3 + ", result = " + z2);
            LJIIIZ(str9);
            return z2;
        }
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream2);
            fileOutputStream2.flush();
            fileOutputStream2.close();
            z = true;
        } catch (IOException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.sd.ut.ima7", "sabittgal", "java/io/IOException", ProfileManager.VERSION);
            IMLog.LIZLLL("ImageSaveHelper", "saveBitmapToGallery:", e5);
            z = false;
        }
        LJIIIZ(str8);
        return z;
    }

    public static boolean LJFF(Boolean bool, String str, String str2, String str3, String str4) {
        boolean zCopyFile;
        if (!FileUtils.exists(str4)) {
            if (bool.booleanValue()) {
                zCopyFile = C1900090zR6.LJIJJ(str, str2, str3);
            } else {
                zCopyFile = FileUtils.copyFile(str, str2, str3);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveImageToGallery useEncrypt = ");
            sb.append(bool);
            sb.append(" res = ");
            sb.append(zCopyFile);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb));
            return zCopyFile;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveImageToGallery file exists useEncrypt = ");
        sb2.append(bool);
        sb2.append(" res = ");
        sb2.append(false);
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb2));
        return false;
    }

    public static boolean LJI(Boolean bool, String str, String str2, String str3, String str4) throws Throwable {
        FileInputStream fileInputStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filePath: ");
        sb.append(str);
        sb.append(", useEncrypt: ");
        sb.append(bool);
        sb.append(", mimeType: ");
        sb.append(str2);
        sb.append("， saveCacheDir = ");
        sb.append(str4);
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb));
        Uri uriCreateImageUri = BdMediaFileSystem.createImageUri(C1740710vI2.LIZJ(), str3, str2, str4);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uri: ");
        sb2.append(uriCreateImageUri);
        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb2));
        boolean zLIZLLL = false;
        if (uriCreateImageUri != null && !TextUtils.isEmpty(uriCreateImageUri.toString())) {
            if (!BdFileSystem.isUriExists(C1740710vI2.LIZJ(), uriCreateImageUri)) {
                if (bool.booleanValue()) {
                    FileInputStream fileInputStream2 = null;
                    try {
                        try {
                            try {
                                fileInputStream = new FileInputStream(new File(str));
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveEncryptImageByUri", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog.e(e2);
                    }
                    try {
                        zLIZLLL = C1900090zR6.LJIJI(uriCreateImageUri, ImageDiskEncryptUtils.decryptBytes(fileInputStream));
                        fileInputStream.close();
                    } catch (Exception e3) {
                        e = e3;
                        fileInputStream2 = fileInputStream;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveEncryptImageByUri", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog.e(e);
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("res: ");
                        sb3.append(zLIZLLL);
                        IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb3));
                        return zLIZLLL;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveEncryptImageByUri", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e(e4);
                            throw th;
                        }
                    }
                } else {
                    zLIZLLL = C1900090zR6.LIZLLL(uriCreateImageUri, str);
                }
                StringBuilder sb32 = StringBuilderCache.get();
                sb32.append("res: ");
                sb32.append(zLIZLLL);
                IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb32));
            } else {
                IMLog.i("ImageSaveHelper", "uri already exists");
                return false;
            }
        }
        return zLIZLLL;
    }
}
