package com.bytedance.bdp.cpapi.impl.helper;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.JsonBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class HandleMediaApiHelper {
    public static final Companion Companion = new Companion();
    public static final String LIZ = "HandleMediaApiHelper";

    public static final class Companion {
        public final int handleSourceType(boolean z, boolean z2) {
            int i = z ? 2 : 0;
            if (z2) {
                i |= 1;
            }
            if (i == 0) {
                return 3;
            }
            return i;
        }

        public static String LIZ(String file) {
            int iLastIndexOf$default;
            Intrinsics.checkNotNullParameter(file, "file");
            if (!TextUtils.isEmpty(file) && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) file, ".", 0, false, 6, (Object) null)) > 0 && iLastIndexOf$default < file.length() - 1) {
                String strSubstring = file.substring(iLastIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return "";
        }

        public final int handleSourceType(JSONArray sourceType) throws JSONException {
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            if (sourceType.length() > 0) {
                int length = sourceType.length();
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = sourceType.get(i2);
                    if (Intrinsics.areEqual(obj, "album")) {
                        i |= 2;
                    } else if (Intrinsics.areEqual(obj, "camera")) {
                        i |= 1;
                    }
                }
                if (i != 0) {
                    return i;
                }
            }
            return 3;
        }

        public static void LIZLLL(String videoPath, File tempDir, Function3 accept) {
            Intrinsics.checkNotNullParameter(videoPath, "videoPath");
            Intrinsics.checkNotNullParameter(tempDir, "tempDir");
            Intrinsics.checkNotNullParameter(accept, "accept");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append('.');
            sb.append(LIZ(videoPath));
            File file = new File(tempDir, StringBuilderCache.release(sb));
            IOUtils.copyFile(new File(videoPath), file, false);
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(videoPath);
                        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata == null) {
                            strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = "0";
                        }
                        accept.invoke(file, mediaMetadataRetriever.getFrameAtTime(), Integer.valueOf(Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata) / 1000));
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.h.han11", "hvifi", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bd.cp.im.h.han11", "hvifi", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(HandleMediaApiHelper.LIZ, "handleVideoFile", e2);
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }

        public static File LIZIZ(BdpAppContext context, File file, File tempDir, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(tempDir, "tempDir");
            String extension = "jpg";
            if (!z) {
                String extension2 = FilesKt__UtilsKt.getExtension(file);
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = extension2.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase, LiveAudienceAvatarConfig.V1)) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
                    String str = options.outMimeType;
                    String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
                    if (extensionFromMimeType != null && !StringsKt__StringsKt.isBlank(extensionFromMimeType)) {
                        extension = extensionFromMimeType;
                    } else if (!StringsKt__StringsKt.isBlank(FilesKt__UtilsKt.getExtension(file))) {
                        String str2 = HandleMediaApiHelper.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mime type ");
                        sb.append(str);
                        sb.append(" cast is null or blank, use file extension");
                        BdpLogger.i(str2, StringBuilderCache.release(sb));
                        JsonBuilder jsonBuilder = new JsonBuilder();
                        jsonBuilder.put("status", 1);
                        jsonBuilder.put("filePath", file.getPath());
                        jsonBuilder.put("fileExtension", FilesKt__UtilsKt.getExtension(file));
                        jsonBuilder.put("mimeType", str);
                        AppBrandMonitor.event(context, null, null, "mp_choose_image_error", jsonBuilder.build(), null, null);
                        extension = FilesKt__UtilsKt.getExtension(file);
                    } else {
                        JsonBuilder jsonBuilder2 = new JsonBuilder();
                        jsonBuilder2.put("status", 2);
                        jsonBuilder2.put("filePath", file.getPath());
                        jsonBuilder2.put("fileExtension", FilesKt__UtilsKt.getExtension(file));
                        jsonBuilder2.put("mimeType", str);
                        AppBrandMonitor.event(context, null, null, "mp_choose_image_error", jsonBuilder2.build(), null, null);
                        BdpLogger.i(HandleMediaApiHelper.LIZ, "mime type cast and file extension both null or blank, use default jpg extension");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(System.currentTimeMillis());
                    sb2.append('.');
                    sb2.append(extension);
                    File file2 = new File(tempDir, StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(str, "image/png")) {
                        i = 1;
                        ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.PNG, 75, file2.getPath());
                    } else {
                        i = 1;
                        if (Intrinsics.areEqual(str, "image/webp")) {
                            ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.WEBP, 75, file2.getPath());
                        } else {
                            ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.JPEG, 75, file2.getPath());
                        }
                    }
                    if (!file2.exists() || !file2.canRead() || file2.length() == 0) {
                        int iCopyFile = IOUtils.copyFile(file, file2, false);
                        String str3 = HandleMediaApiHelper.LIZ;
                        Object[] objArr = new Object[i];
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("compress failed, copy directly, copy result = ");
                        sb3.append(iCopyFile);
                        objArr[0] = StringBuilderCache.release(sb3);
                        BdpLogger.i(str3, objArr);
                        Object[] objArr2 = new Object[i];
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Path = ");
                        sb4.append(file.getPath());
                        sb4.append(", isOriginal = ");
                        sb4.append(z);
                        sb4.append(", canRead = ");
                        sb4.append(file.canRead());
                        sb4.append(", exists = ");
                        sb4.append(file.exists());
                        sb4.append(", mime = ");
                        sb4.append(str);
                        sb4.append(", toFile = ");
                        sb4.append(file2.getPath());
                        sb4.append(", toFile.exists = ");
                        sb4.append(file2.exists());
                        sb4.append(", toFile.canRead = ");
                        sb4.append(file2.canRead());
                        objArr2[0] = StringBuilderCache.release(sb4);
                        BdpLogger.i(str3, objArr2);
                    }
                    return file2;
                }
            }
            if (!StringsKt__StringsKt.isBlank(FilesKt__UtilsKt.getExtension(file))) {
                extension = FilesKt__UtilsKt.getExtension(file);
            } else {
                BdpLogger.i(HandleMediaApiHelper.LIZ, "file extension is null or blank, use default jpg extension");
                JsonBuilder jsonBuilder3 = new JsonBuilder();
                jsonBuilder3.put("status", 3);
                jsonBuilder3.put("filePath", file.getPath());
                jsonBuilder3.put("fileExtension", FilesKt__UtilsKt.getExtension(file));
                AppBrandMonitor.event(context, null, null, "mp_choose_image_error", jsonBuilder3.build(), null, null);
            }
            File file3 = new File(tempDir, System.currentTimeMillis() + '.' + extension);
            int iCopyFile2 = IOUtils.copyFile(file, file3, false);
            if (iCopyFile2 != 0) {
                String str4 = HandleMediaApiHelper.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("need original file, copy directly, copy result = ");
                sb5.append(iCopyFile2);
                BdpLogger.i(str4, StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Path = ");
                sb6.append(file.getPath());
                sb6.append(", isOriginal = ");
                sb6.append(z);
                sb6.append(", canRead = ");
                sb6.append(file.canRead());
                sb6.append(", exists = ");
                sb6.append(file.exists());
                sb6.append(", toFile = ");
                sb6.append(file3.getPath());
                sb6.append(", toFile.exists = ");
                sb6.append(file3.exists());
                sb6.append(", toFile.canRead = ");
                sb6.append(file3.canRead());
                BdpLogger.i(str4, StringBuilderCache.release(sb6));
            }
            return file3;
        }

        public static void LIZJ(int i, String apiName, List mediaTypes, BdpAppContext context, AppPermissionSerialRequester.SerialAuthCallback serialAuthCallback) {
            Intrinsics.checkNotNullParameter(apiName, "apiName");
            Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(serialAuthCallback, "serialAuthCallback");
            ArrayList arrayList = new ArrayList(2);
            ArrayList arrayList2 = new ArrayList();
            if ((i & 1) > 0) {
                arrayList.add(MiniAppPermissions.CAMERA);
                arrayList2.add(9);
            }
            if ((i & 2) > 0) {
                arrayList.add(MiniAppPermissions.ALBUM);
                arrayList2.add(10);
            }
            AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
            builder.setApiName(apiName);
            builder.setAutoSystemAuth(true);
            builder.setMediaTypes(mediaTypes);
            builder.setNeedAuthPrivacyScopes(arrayList2);
            new AppPermissionSerialRequester(context, new AppPermissionRequest(arrayList, builder.build()), true, "bpea-miniapp_AppPermissionSerialRequester_permission").request(serialAuthCallback);
        }
    }
}
