package com.tt.miniapp.business.media;

import android.app.Activity;
import android.app.Application;
import android.content.ContentValues;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.media.BdpChooseMediaCallback;
import com.bytedance.bdp.appbase.media.BdpMediaService;
import com.bytedance.bdp.appbase.media.chooser.view.ChooseMediaMenuDialog;
import com.bytedance.bdp.appbase.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpMediaEntity;
import com.bytedance.bdp.appbase.service.protocol.media.entity.ImageInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.util.ToolUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class ImageServiceImpl extends ImageService {
    public static final Companion Companion = new Companion();
    public static final AtomicInteger fileIndex = new AtomicInteger(0);
    public final int DEFAULT_COMPRESS_QUALITY;
    public final String TAG;
    public final List<String> supportFormatList;

    private final String orientationToString(int i) {
        switch (i) {
            case 2:
                return "up-mirrored";
            case 3:
                return "down";
            case 4:
                return "down-mirrored";
            case 5:
                return "left-mirrored";
            case 6:
                return "right";
            case 7:
                return "right-mirrored";
            case 8:
                return "left";
            default:
                return "up";
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public static final class Result {
        public final String dst;
        public final String errMsg;
        public final int state;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.state), this.dst, this.errMsg};
        }

        public final Result copy(int i, String dst, String errMsg) {
            Intrinsics.checkNotNullParameter(dst, "dst");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            return new Result(i, dst, errMsg);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Result) {
                return CheckNpe.checkEqual(((Result) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ImageServiceImpl$Result:%s,%s,%s", getObjects());
        }

        public final String getDst() {
            return this.dst;
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final int getState() {
            return this.state;
        }

        public Result(int i, String dst, String errMsg) {
            Intrinsics.checkNotNullParameter(dst, "dst");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.state = i;
            this.dst = dst;
            this.errMsg = errMsg;
        }
    }

    public static final class Companion {
        public final int createFileIndex() {
            return ImageServiceImpl.fileIndex.incrementAndGet();
        }
    }

    private final String getSuffixName(String str) {
        String str2 = ".jpg";
        if (!StringsKt__StringsJVMKt.endsWith$default(str, ".jpg", false, 2, null)) {
            str2 = ".png";
            if (!StringsKt__StringsJVMKt.endsWith$default(str, ".png", false, 2, null)) {
                str2 = ".jpeg";
                if (!StringsKt__StringsJVMKt.endsWith$default(str, ".jpeg", false, 2, null)) {
                    return null;
                }
            }
        }
        return str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "media_ImageServiceImpl";
        this.DEFAULT_COMPRESS_QUALITY = 80;
        this.supportFormatList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"image/jpeg", "image/png", "image/bmp", "image/gif", "image/webp"});
    }

    private final String getMIMEType(String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            return options.outMimeType;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.med.ImageServiceImpl", "getMIMEType", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
            return null;
        }
    }

    public final void savePreviewImageInner(File file) throws Resources.NotFoundException {
        String string = getAppContext().getApplicationContext().getResources().getString(R.string.__res_0x7f115aa4);
        Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationCo…ing.microapp_m_save_fail)");
        Result resultSaveToAlbum = saveToAlbum(file);
        if (resultSaveToAlbum.getState() == 0) {
            String string2 = getAppContext().getApplicationContext().getResources().getString(R.string.__res_0x7f115aa7);
            Intrinsics.checkNotNullExpressionValue(string2, "appContext.applicationCo….microapp_m_save_success)");
            ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
            Application applicationContext = getAppContext().getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string2);
            sb.append(": ");
            sb.append(resultSaveToAlbum.getDst());
            globalInstance.showToast(applicationContext, StringBuilderCache.release(sb));
            return;
        }
        ToastManager.Companion.getGlobalInstance().showToast(getAppContext().getApplicationContext(), string);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService
    public ImageInfo getImageInfoSync(String src) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(src, "src");
        try {
            byte[] bArrSyncLoadPkgFileDao = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).syncLoadPkgFileDao(src);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            if (bArrSyncLoadPkgFileDao != null) {
                if (bArrSyncLoadPkgFileDao.length == 0) {
                    return null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrSyncLoadPkgFileDao, 0, bArrSyncLoadPkgFileDao.length, options);
            } else {
                PathService pathService = (PathService) getAppContext().getService(PathService.class);
                String realPath = pathService.toRealPath(src);
                File file = new File(realPath);
                if (!file.exists() || !pathService.isReadable(file)) {
                    return null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(realPath, options);
            }
            ImageInfo imageInfo = new ImageInfo(options.outWidth, options.outHeight, src, "", "");
            String str = options.outMimeType;
            if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 2 && ((String) listSplit$default.get(0)).equals("image")) {
                imageInfo.setType((String) listSplit$default.get(1));
                return imageInfo;
            }
            imageInfo.setType("not image");
            return imageInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.med.ImageServiceImpl", "getImageInfoSync", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
            return null;
        }
    }

    private final Result saveToAlbum(File file) {
        String name;
        String string;
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
        String mIMEType = getMIMEType(absolutePath);
        if (mIMEType != null && this.supportFormatList.contains(mIMEType)) {
            try {
                Application applicationContext = getAppContext().getApplicationContext();
                String name2 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) name2, new char[]{'.'}, false, 0, 6, (Object) null);
                if (!listSplit$default.isEmpty()) {
                    name = (String) listSplit$default.get(0);
                } else {
                    name = file.getName();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(MiPushMessage.KEY_TITLE, name);
                    contentValues.put("_display_name", file.getName());
                    contentValues.put("mime_type", mIMEType);
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
                    contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
                    contentValues.put("is_pending", (Integer) 1);
                    Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(applicationContext.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert == null) {
                        return new Result(1, "", "");
                    }
                    IOUtils.copyFile(new FileInputStream(file), applicationContext.getContentResolver().openOutputStream(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert, "w"));
                    contentValues.put("is_pending", (Integer) 0);
                    GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(applicationContext.getContentResolver(), uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert, contentValues, null, null);
                    string = String.valueOf(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert.getPath());
                } else {
                    String string2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "getExternalStoragePublic…TORY_PICTURES).toString()");
                    File file2 = new File(string2);
                    if (!file2.exists()) {
                        file2.mkdir();
                    }
                    String extensionFromMimeType = MimeTypeUtil.getExtensionFromMimeType(mIMEType);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(name);
                    sb.append('.');
                    sb.append(extensionFromMimeType);
                    File file3 = new File(file2, StringBuilderCache.release(sb));
                    IOUtils.copyFile(new FileInputStream(file), new FileOutputStream(file3));
                    applicationContext.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file3)));
                    string = file3.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "img.toString()");
                }
                return new Result(0, string, "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.bu.med.ImageServiceImpl", "satalb", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, e.getStackTrace());
                return new Result(8, "", "");
            }
        }
        return new Result(6, "", "");
    }

    private final void copyOtherImage(File file, File file2) {
        IOUtils.copyFile(file, file2, false);
    }

    public final void doSaveToAlbum(String str, ImageService.ResultLessCallback resultLessCallback) {
        if (TextUtils.isEmpty(str)) {
            resultLessCallback.onFailed(1, "File not exists", null);
            return;
        }
        PathService pathService = (PathService) getAppContext().getService(PathService.class);
        if (!pathService.isReadable(str)) {
            resultLessCallback.onFailed(2, "Can't read file.", null);
            return;
        }
        File file = new File(pathService.toRealPath(str));
        if (!file.exists()) {
            resultLessCallback.onFailed(1, "File not exists", null);
            return;
        }
        int state = saveToAlbum(file).getState();
        if (state != 0) {
            if (state != 1) {
                if (state != 6) {
                    if (state == 8) {
                        resultLessCallback.onFailed(8, "save file error", null);
                        return;
                    }
                    return;
                }
                resultLessCallback.onFailed(6, "Format not support", null);
                return;
            }
            resultLessCallback.onFailed(1, "uri is null", null);
            return;
        }
        resultLessCallback.onSucceed();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService
    public void saveImageToAlbum(final String filePath, final ImageService.ResultLessCallback callback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.ALBUM);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setMediaTypes(CollectionsKt__CollectionsJVMKt.listOf(MediaType.WRITE_MEDIA));
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(10));
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(listListOf, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.business.media.ImageServiceImpl.saveImageToAlbum.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ImageServiceImpl.this.doSaveToAlbum(filePath, callback);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "onDenied", result);
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    callback.onFailed(2, "user reject", ResultType.ERROR_USER_AUTH_DENY);
                } else {
                    callback.onFailed(2, "user reject", ResultType.ERROR_SYSTEM_AUTH_DENY);
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.e("AppAuthorizeCallback", "onFail");
                if (!result.isCustomerBizError()) {
                    callback.onFailed(2, result.getResultType().getDesc(), result.getResultType());
                    return;
                }
                ImageService.ResultLessCallback resultLessCallback = callback;
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "";
                }
                resultLessCallback.onFailed(2, errMsg, null);
            }
        }, "bpea-miniapp_previewImage_saveToAlbum");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void copyOtherImage(byte[] r13, java.io.File r14) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "copyOtherImage"
            java.lang.String r4 = "c.tt.m.bu.med.ImageServiceImpl"
            r11 = 0
            r3 = 1
            r10 = 0
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L44 java.lang.Throwable -> La1
            r8.<init>(r14)     // Catch: java.io.IOException -> L44 java.lang.Throwable -> La1
            java.io.BufferedOutputStream r0 = new java.io.BufferedOutputStream     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L79
            r0.<init>(r8)     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L79
            r0.write(r13)     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3f
            r0.close()     // Catch: java.io.IOException -> L1c
            goto L29
        L1c:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.TAG
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)
        L29:
            r8.close()     // Catch: java.io.IOException -> L2d
            goto L3b
        L2d:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.TAG
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)
            return
        L3b:
            return
        L3c:
            r9 = move-exception
            r10 = r0
            goto L7c
        L3f:
            r2 = move-exception
            r10 = r0
            goto L46
        L42:
            r2 = move-exception
            goto L46
        L44:
            r2 = move-exception
            r8 = r10
        L46:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L79
            java.lang.String r1 = r12.TAG     // Catch: java.lang.Throwable -> L79
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L79
            r0[r11] = r2     // Catch: java.lang.Throwable -> L79
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)     // Catch: java.lang.Throwable -> L79
            if (r10 == 0) goto L65
            r10.close()     // Catch: java.io.IOException -> L58
            goto L65
        L58:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.TAG
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)
        L65:
            if (r8 == 0) goto L78
            r8.close()     // Catch: java.io.IOException -> L6b
            return
        L6b:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.TAG
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)
        L78:
            return
        L79:
            r9 = move-exception
            if (r10 == 0) goto L8d
        L7c:
            r10.close()     // Catch: java.io.IOException -> L80
            goto L8d
        L80:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.TAG
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)
        L8d:
            if (r8 == 0) goto La2
            r8.close()     // Catch: java.io.IOException -> L93
            throw r9
        L93:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.TAG
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)
            throw r9
        La1:
            r9 = move-exception
        La2:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.media.ImageServiceImpl.copyOtherImage(byte[], java.io.File):void");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00d9: IGET (r1 I:java.lang.String) = (r4 I:com.tt.miniapp.business.media.ImageServiceImpl) (LINE:33947865) com.tt.miniapp.business.media.ImageServiceImpl.TAG java.lang.String, block:B:33:0x00ce */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.tt.miniapp.business.media.ImageServiceImpl] */
    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService
    public void getImageInfoAsync(String src, ImageService.ResultCallback<ImageInfo> callback) {
        ?? r4;
        int exifOrientation;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            byte[] bArrSyncLoadPkgFileDao = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).syncLoadPkgFileDao(src);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            if (bArrSyncLoadPkgFileDao != null) {
                if (bArrSyncLoadPkgFileDao.length == 0) {
                    callback.onFailed(1, "No such file.");
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrSyncLoadPkgFileDao, 0, bArrSyncLoadPkgFileDao.length, options);
                    exifOrientation = ImageUtil.getExifOrientation(bArrSyncLoadPkgFileDao, ((PathService) getAppContext().getService(PathService.class)).getCurrentContextTempDir());
                }
            } else {
                PathService pathService = (PathService) getAppContext().getService(PathService.class);
                String realPath = pathService.toRealPath(src);
                File file = new File(realPath);
                if (!file.exists()) {
                    callback.onFailed(1, "No such file.");
                    return;
                } else if (!pathService.isReadable(file)) {
                    callback.onFailed(2, "Permission denied.");
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(realPath, options);
                    exifOrientation = ImageUtil.getExifOrientation(file);
                }
            }
            ImageInfo imageInfo = new ImageInfo(options.outWidth, options.outHeight, src, "", orientationToString(exifOrientation));
            String str = options.outMimeType;
            if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 2 && ((String) listSplit$default.get(0)).equals("image")) {
                imageInfo.setType((String) listSplit$default.get(1));
            } else {
                callback.onFailed(4, "src is not image");
            }
            callback.onSucceed(imageInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.med.ImageServiceImpl", "getImageInfoAsync", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(r4.TAG, e);
            callback.onFailed(3, "Failed to get image info.");
        }
    }

    private final Result compress(String str, int i) throws Throwable {
        PathService pathService = (PathService) getAppContext().getService(PathService.class);
        String realPath = pathService.toRealPath(str);
        File file = new File(realPath);
        if (file.exists()) {
            if (pathService.isReadable(file)) {
                String suffixName = getSuffixName(str);
                if (suffixName != null) {
                    File currentContextTempDir = pathService.getCurrentContextTempDir();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append(suffixName);
                    File file2 = new File(currentContextTempDir, StringBuilderCache.release(sb));
                    String mIMEType = getMIMEType(realPath);
                    if (Intrinsics.areEqual(mIMEType, "image/jpeg") && i < 100) {
                        compressJpg(file, file2, i);
                    } else {
                        if (mIMEType == null) {
                            return new Result(4, "", "decode image fail");
                        }
                        copyOtherImage(file, file2);
                    }
                    if (file2.exists()) {
                        String absolutePath = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "toFile.absolutePath");
                        return new Result(0, pathService.toSchemePath(absolutePath), "");
                    }
                    return new Result(4, "", "decode image fail");
                }
                return new Result(4, "", "decode image fail");
            }
            return new Result(2, "", "Permission denied.");
        }
        byte[] bArrSyncLoadPkgFileDao = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).syncLoadPkgFileDao(str);
        if (bArrSyncLoadPkgFileDao == null) {
            return new Result(1, "", "No such file.");
        }
        String suffixName2 = getSuffixName(str);
        if (suffixName2 != null && suffixName2.length() != 0) {
            File currentContextTempDir2 = pathService.getCurrentContextTempDir();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(System.currentTimeMillis());
            sb2.append(suffixName2);
            File file3 = new File(currentContextTempDir2, StringBuilderCache.release(sb2));
            if (Intrinsics.areEqual(getMIMEType(realPath), "image/jpeg") && i < 100) {
                compressJpg(bArrSyncLoadPkgFileDao, file3, i);
            } else {
                copyOtherImage(bArrSyncLoadPkgFileDao, file3);
            }
            if (file3.exists()) {
                String absolutePath2 = file3.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "toFile.absolutePath");
                return new Result(0, pathService.toSchemePath(absolutePath2), "");
            }
            return new Result(4, "", "decode image fail");
        }
        return new Result(4, "", "decode image fail");
    }

    private final void compressJpg(File file, File file2, int i) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath());
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                    try {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.compress(Bitmap.CompressFormat.JPEG, i, fileOutputStream2);
                        try {
                            fileOutputStream2.flush();
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e(this.TAG, e);
                        }
                        try {
                            fileOutputStream2.close();
                            return;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e(this.TAG, e2);
                            return;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream2;
                        CatcherTrace.reportThrowable(e, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e(this.TAG, e);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.flush();
                            } catch (IOException e4) {
                                CatcherTrace.reportThrowable(e4, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                                BdpLogger.e(this.TAG, e4);
                            }
                            try {
                                fileOutputStream.close();
                            } catch (IOException e5) {
                                CatcherTrace.reportThrowable(e5, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                                BdpLogger.e(this.TAG, e5);
                            }
                        }
                        IOUtils.copyFile(file, file2, false);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        try {
                            fileOutputStream.flush();
                        } catch (IOException e6) {
                            CatcherTrace.reportThrowable(e6, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e(this.TAG, e6);
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            CatcherTrace.reportThrowable(e7, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e(this.TAG, e7);
                            throw th;
                        }
                    }
                }
            } catch (IOException e8) {
                e = e8;
            }
            IOUtils.copyFile(file, file2, false);
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService
    public void compressImage(List<String> sources, int i, ImageService.ResultCallback<List<String>> callback) throws Throwable {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i < 0 || i > 100) {
            i = this.DEFAULT_COMPRESS_QUALITY;
        }
        ArrayList arrayList = new ArrayList();
        if (sources.isEmpty()) {
            callback.onFailed(1, "sources is empty");
            return;
        }
        Iterator<String> it = sources.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Result resultCompress = compress(it.next(), i);
            if (!z && resultCompress.getState() != 0) {
                z = false;
            } else {
                z = true;
            }
            arrayList.add(resultCompress);
        }
        if (arrayList.size() == 1) {
            Object obj = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "results[0]");
            Result result = (Result) obj;
            if (result.getState() == 0) {
                callback.onSucceed(CollectionsKt__CollectionsJVMKt.listOf(result.getDst()));
                return;
            } else {
                callback.onFailed(result.getState(), result.getErrMsg());
                return;
            }
        }
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Result) it2.next()).getDst());
            }
            callback.onSucceed(arrayList2);
            return;
        }
        callback.onFailed(9, "批量压缩失败");
    }

    private final void compressJpg(byte[] bArr, File file, int i) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bArr != null && bArr.length != 0) {
            Bitmap bitmapDecodeByteArray = ToolUtils.decodeByteArray(bArr);
            if (bitmapDecodeByteArray != null) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream2 != null) {
                    }
                    throw th;
                }
                try {
                    bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, i, fileOutputStream);
                    try {
                        fileOutputStream.flush();
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e(this.TAG, e2);
                    }
                    try {
                        fileOutputStream.close();
                        return;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e(this.TAG, e3);
                        return;
                    }
                } catch (IOException e4) {
                    e = e4;
                    fileOutputStream2 = fileOutputStream;
                    CatcherTrace.reportThrowable(e, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e(this.TAG, e);
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.flush();
                        } catch (IOException e5) {
                            CatcherTrace.reportThrowable(e5, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e(this.TAG, e5);
                        }
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e6) {
                            CatcherTrace.reportThrowable(e6, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e(this.TAG, e6);
                        }
                    }
                    copyOtherImage(bArr, file);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    try {
                        fileOutputStream2.flush();
                    } catch (IOException e7) {
                        CatcherTrace.reportThrowable(e7, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e(this.TAG, e7);
                    }
                    try {
                        fileOutputStream2.close();
                        throw th;
                    } catch (IOException e8) {
                        CatcherTrace.reportThrowable(e8, "c.tt.m.bu.med.ImageServiceImpl", "compressJpg", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e(this.TAG, e8);
                        throw th;
                    }
                }
            }
            copyOtherImage(bArr, file);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void base64ToTempFilePath(java.lang.String r16, java.lang.String r17, com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback<java.lang.String> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.media.ImageServiceImpl.base64ToTempFilePath(java.lang.String, java.lang.String, com.bytedance.bdp.appbase.service.protocol.media.ImageService$ResultCallback):void");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService
    public void chooseImages(Activity activity, int i, BdpAlbumConfig config, final ImageService.ResultCallback<List<BdpMediaEntity>> callback) {
        boolean z;
        boolean z2;
        Activity currentActivity = activity;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (currentActivity == null) {
            currentActivity = getAppContext().getCurrentActivity();
        }
        if (currentActivity == null) {
            callback.onFailed(3, "Can't get current activity.");
            return;
        }
        if ((i & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 1) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        BdpChooseMediaCallback bdpChooseMediaCallback = new BdpChooseMediaCallback() { // from class: com.tt.miniapp.business.media.ImageServiceImpl$chooseImages$bdpChooseMediaCallback$1
            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public void onCancel() {
                callback.onFailed(7, "Canceled");
            }

            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public void onSuccess(List<com.bytedance.bdp.appbase.media.BdpMediaEntity> list) {
                if (list != null && (!list.isEmpty())) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (com.bytedance.bdp.appbase.media.BdpMediaEntity bdpMediaEntity : list) {
                        arrayList.add(new BdpMediaEntity(bdpMediaEntity.path, bdpMediaEntity.name, bdpMediaEntity.time, bdpMediaEntity.mediaType, bdpMediaEntity.size, bdpMediaEntity.id, bdpMediaEntity.parentDir, bdpMediaEntity.isOriginal));
                    }
                    callback.onSucceed(arrayList);
                    return;
                }
                callback.onFailed(7, "Canceled");
            }

            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public /* bridge */ /* synthetic */ void onFail(Integer num, String str) {
                onFail(num.intValue(), str);
            }

            public void onFail(int i2, String str) {
                if (i2 == 10) {
                    callback.onFailed(10, "");
                    return;
                }
                ImageService.ResultCallback<List<BdpMediaEntity>> resultCallback = callback;
                if (str == null) {
                    str = "Choose media unknown error";
                }
                resultCallback.onFailed(3, str);
            }
        };
        if (z2) {
            if (!z) {
                ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).openImageCapture(currentActivity, bdpChooseMediaCallback);
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseMediaMenuDialog(currentActivity, 100, config.getSelectMaxCount(), 0, z, z2, config.getMode(), bdpChooseMediaCallback));
                return;
            }
        }
        if (!z) {
            return;
        }
        BdpAlbumConfig.Builder builder = new BdpAlbumConfig.Builder(config);
        builder.setPickMediaType(100);
        ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).startMediaPickActivity(currentActivity, builder.build(), bdpChooseMediaCallback);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService
    public Bitmap compressImagePathToBitmap(String src, int i, int i2, int i3, int i4) {
        byte[] bArrSyncLoadPkgFileDao;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        Intrinsics.checkNotNullParameter(src, "src");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = ImageUtil.calculateInSampleSize(i, i2, i3, i4);
        if (StringsKt__StringsJVMKt.startsWith$default(src, "ttfile://", false, 2, null)) {
            PathService pathService = (PathService) getAppContext().getService(PathService.class);
            String realPath = pathService.toRealPath(src);
            if (new File(realPath).exists() && pathService.isReadable(realPath) && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(realPath, options)) != null) {
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
            }
        } else if (((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).syncLoadPkgFileDao(src) != null && (bArrSyncLoadPkgFileDao = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).syncLoadPkgFileDao(src)) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrSyncLoadPkgFileDao, 0, bArrSyncLoadPkgFileDao.length, options);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0144  */
    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void previewImage(java.lang.String r19, java.util.List<java.lang.String> r20, java.lang.Integer r21, java.lang.String r22, boolean r23, com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback<java.util.List<java.lang.Integer>> r24) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.media.ImageServiceImpl.previewImage(java.lang.String, java.util.List, java.lang.Integer, java.lang.String, boolean, com.bytedance.bdp.appbase.service.protocol.media.ImageService$ResultCallback):void");
    }
}
