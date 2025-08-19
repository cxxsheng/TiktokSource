package com.bytedance.minigame.merge.appbase.media.chooser.data;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS43S0300100_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpMediaHandleHelper {
    public static final Companion Companion = new Companion();
    public static final List<String> imageSupportFormatList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jpg", "jpeg", "png", "bmp", "gif", LiveAudienceAvatarConfig.V2, LiveAudienceAvatarConfig.V1});

    public static final class Companion {
        public final int handleSelectMaxCount(int i) {
            if (i <= 0) {
                return 9;
            }
            if (i > 20) {
                return 20;
            }
            return i;
        }

        public final String getFileType(String file) {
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
            int source_camera;
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            if (sourceType.length() > 0) {
                int length = sourceType.length();
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = sourceType.get(i2);
                    if (Intrinsics.areEqual(obj, "album")) {
                        source_camera = VideoService.Companion.getSOURCE_GALLERY();
                    } else if (Intrinsics.areEqual(obj, "camera")) {
                        source_camera = VideoService.Companion.getSOURCE_CAMERA();
                    }
                    i |= source_camera;
                }
                if (i != 0) {
                    return i;
                }
            }
            return 3;
        }

        public final void handleVideoFile(String videoPath, File tempDir, Function3<? super File, ? super Bitmap, ? super Integer, Unit> accept) throws IOException {
            Intrinsics.checkNotNullParameter(videoPath, "videoPath");
            Intrinsics.checkNotNullParameter(tempDir, "tempDir");
            Intrinsics.checkNotNullParameter(accept, "accept");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tempDir.getPath());
            sb.append(File.separator);
            sb.append(System.currentTimeMillis());
            sb.append('.');
            sb.append(getFileType(videoPath));
            File finalCanonicalFile = IOUtils.getFinalCanonicalFile(StringBuilderCache.release(sb));
            IOUtils.copyFile(IOUtils.getFinalCanonicalFile(videoPath), finalCanonicalFile, false);
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(videoPath);
                        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata == null) {
                            strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = "0";
                        }
                        accept.invoke(finalCanonicalFile, mediaMetadataRetriever.getFrameAtTime(), Integer.valueOf(Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata) / 1000));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.dat.BdpMediaHandleHelper$Companion", "hvifi", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("BdpMediaHandleHelper", "handleVideoFile", e);
                    }
                } catch (NumberFormatException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.med.cho3.dat.BdpMediaHandleHelper$Companion", "hvifi", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }

        public final File handleImageFile(File file, File tempDir, boolean z) throws Throwable {
            boolean z2;
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(tempDir, "tempDir");
            if (!z) {
                String extension = FilesKt__UtilsKt.getExtension(file);
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = extension.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase, LiveAudienceAvatarConfig.V1)) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
                    String str = options.outMimeType;
                    String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(tempDir.getPath());
                    sb.append(File.separator);
                    sb.append(System.currentTimeMillis());
                    sb.append('.');
                    sb.append(extensionFromMimeType);
                    File finalCanonicalFile = IOUtils.getFinalCanonicalFile(StringBuilderCache.release(sb));
                    if (finalCanonicalFile != null) {
                        try {
                            if (Intrinsics.areEqual(str, "image/png")) {
                                ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.PNG, 75, finalCanonicalFile.getPath());
                            } else if (Intrinsics.areEqual(str, "image/webp")) {
                                ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.WEBP, 75, finalCanonicalFile.getPath());
                            } else {
                                ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.JPEG, 75, finalCanonicalFile.getPath());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.dat.BdpMediaHandleHelper$Companion", "handleImageFile", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("compressImage err, ");
                            sb2.append(e.getMessage());
                            BdpLogger.i("BdpMediaHandleHelper", StringBuilderCache.release(sb2));
                        }
                    }
                    if (finalCanonicalFile != null && finalCanonicalFile.exists()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || !finalCanonicalFile.canRead()) {
                        int iCopyFile = IOUtils.copyFile(file, finalCanonicalFile, false);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("compress failed, copy directly, copy result = ");
                        sb3.append(iCopyFile);
                        BdpLogger.i("BdpMediaHandleHelper", StringBuilderCache.release(sb3));
                    }
                    return finalCanonicalFile;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(tempDir.getPath());
            sb4.append(File.separator);
            sb4.append(System.currentTimeMillis());
            sb4.append('.');
            sb4.append(FilesKt__UtilsKt.getExtension(file));
            File finalCanonicalFile2 = IOUtils.getFinalCanonicalFile(StringBuilderCache.release(sb4));
            int iCopyFile2 = IOUtils.copyFile(file, finalCanonicalFile2, false);
            if (iCopyFile2 != 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("need original file, copy directly, copy result = ");
                sb5.append(iCopyFile2);
                BdpLogger.i("BdpMediaHandleHelper", StringBuilderCache.release(sb5));
            }
            return finalCanonicalFile2;
        }

        public final void handleChooseMediaResultSync(BdpAppContext context, boolean z, List<String> mediaPaths, long j, boolean z2, BdpMediaHandleCallback callback) throws Throwable {
            boolean z3;
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mediaPaths, "mediaPaths");
            Intrinsics.checkNotNullParameter(callback, "callback");
            JSONArray jSONArray = new JSONArray();
            PathService pathService = (PathService) context.getService(PathService.class);
            File currentContextTempDir = pathService.getCurrentContextTempDir();
            for (String str : mediaPaths) {
                File finalCanonicalFile = IOUtils.getFinalCanonicalFile(str);
                if (finalCanonicalFile != null && finalCanonicalFile.exists()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mediaFile is not exists ");
                        sb.append(str);
                        BdpLogger.d("BdpMediaHandleHelper", StringBuilderCache.release(sb));
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("BdpMediaHandleHelper", "mediaPath ", str);
                    }
                    String fileType = getFileType(str);
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("BdpMediaHandleHelper", "fileType ", fileType);
                    }
                    List<String> list = BdpMediaHandleHelper.imageSupportFormatList;
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = fileType.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (list.contains(lowerCase)) {
                        File fileHandleImageFile = handleImageFile(finalCanonicalFile, currentContextTempDir, z2);
                        if (fileHandleImageFile != null) {
                            String path = fileHandleImageFile.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "toFile.path");
                            jSONObject2.put("tempFilePath", pathService.toSchemePath(path));
                            jSONObject2.put("size", IOUtils.getFileSize(fileHandleImageFile));
                            jSONObject2.put("mediaType", "image");
                            jSONObject = jSONObject2;
                        }
                    } else {
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        jSONObject = jSONObject2;
                        handleVideoFile(str, currentContextTempDir, new ALambdaS43S0300100_11(jSONObject2, pathService, j, booleanRef, 0));
                        if (booleanRef.element && z) {
                            callback.onFail(21101, "over the max duration");
                            BdpLogger.e("BdpMediaHandleHelper", "exceed max duration durationTime");
                            return;
                        }
                    }
                    if (jSONObject.has("tempFilePath")) {
                        jSONArray.put(jSONObject);
                    }
                }
            }
            if (jSONArray.length() <= 0) {
                callback.onFail(10401, "no supported media files chosen");
            } else {
                callback.onSuccess(jSONArray);
            }
        }
    }
}
