package com.minigame.merge.miniapp.business.media;

import X.C0JVJ;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.byted.mgl.merge.base.service.protocol.media.entity.BdpMediaEntity;
import com.byted.mgl.merge.base.service.protocol.media.entity.ImageInfo;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback;
import com.bytedance.minigame.merge.appbase.media.BdpMediaService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.media.ImageServiceImpl;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class ImageServiceImpl extends ImageService {
    public static final C0JVJ Companion = new Object() { // from class: X.0JVJ
    };
    public static final AtomicInteger fileIndex = new AtomicInteger(0);
    public final String a;
    public final int b;
    public final List<String> c;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public static String LIZ(String str) {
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
        this.a = "ImageServiceImpl";
        this.b = 80;
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{".jpg", ".png", ".bmp", ".gif", ".jpeg", ".webp"});
    }

    public final String getMIMEType(String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            return options.outMimeType;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.med.ImageServiceImpl", "getMIMEType", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.a, e);
            return null;
        }
    }

    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService
    public ImageInfo getImageInfoSync(String src) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(src, "src");
        try {
            byte[] bArrSyncLoadPkgFileDao = ((PkgSources) getAppContext().getService(PkgSources.class)).syncLoadPkgFileDao(src);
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.med.ImageServiceImpl", "getImageInfoSync", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.a, e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void copyOtherImage(byte[] r13, java.io.File r14) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "copyOtherImage"
            java.lang.String r4 = "c.mi.me.m.bu.med.ImageServiceImpl"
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
            java.lang.String r1 = r12.a
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.tt.miniapphost.AppBrandLogger.e(r1, r0)
        L29:
            r8.close()     // Catch: java.io.IOException -> L2d
            goto L3b
        L2d:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.a
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.tt.miniapphost.AppBrandLogger.e(r1, r0)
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
            java.lang.String r1 = r12.a     // Catch: java.lang.Throwable -> L79
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L79
            r0[r11] = r2     // Catch: java.lang.Throwable -> L79
            com.tt.miniapphost.AppBrandLogger.e(r1, r0)     // Catch: java.lang.Throwable -> L79
            if (r10 == 0) goto L65
            r10.close()     // Catch: java.io.IOException -> L58
            goto L65
        L58:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.a
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.tt.miniapphost.AppBrandLogger.e(r1, r0)
        L65:
            if (r8 == 0) goto L78
            r8.close()     // Catch: java.io.IOException -> L6b
            return
        L6b:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.a
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.tt.miniapphost.AppBrandLogger.e(r1, r0)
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
            java.lang.String r1 = r12.a
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.tt.miniapphost.AppBrandLogger.e(r1, r0)
        L8d:
            if (r8 == 0) goto La2
            r8.close()     // Catch: java.io.IOException -> L93
            throw r9
        L93:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
            java.lang.String r1 = r12.a
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r11] = r2
            com.tt.miniapphost.AppBrandLogger.e(r1, r0)
            throw r9
        La1:
            r9 = move-exception
        La2:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.media.ImageServiceImpl.copyOtherImage(byte[], java.io.File):void");
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0124: IGET (r2 I:java.lang.String) = (r2 I:com.minigame.merge.miniapp.business.media.ImageServiceImpl) (LINE:34013476) com.minigame.merge.miniapp.business.media.ImageServiceImpl.a java.lang.String, block:B:51:0x0119 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.minigame.merge.miniapp.business.media.ImageServiceImpl] */
    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService
    public void getImageInfo(String src, ImageService.ResultCallback<ImageInfo> callback) {
        ?? r2;
        int exifOrientation;
        String str;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            byte[] bArrSyncLoadPkgFileDao = ((PkgSources) getAppContext().getService(PkgSources.class)).syncLoadPkgFileDao(src);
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
            int i = options.outWidth;
            int i2 = options.outHeight;
            switch (exifOrientation) {
                case 2:
                    str = "up-mirrored";
                    break;
                case 3:
                    str = "down";
                    break;
                case 4:
                    str = "down-mirrored";
                    break;
                case 5:
                    str = "left-mirrored";
                    break;
                case 6:
                    str = "right";
                    break;
                case 7:
                    str = "right-mirrored";
                    break;
                case 8:
                    str = "left";
                    break;
                default:
                    str = "up";
                    break;
            }
            ImageInfo imageInfo = new ImageInfo(i, i2, src, "", str);
            if (getAppContext().getAppInfo().isInteractGame()) {
                String str2 = options.outMimeType;
                if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"/"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 2 && ((String) listSplit$default.get(0)).equals("image")) {
                    imageInfo.setType((String) listSplit$default.get(1));
                } else {
                    callback.onFailed(4, "src is not image");
                }
            } else {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) src, '.', 0, false, 6, (Object) null);
                if (iLastIndexOf$default > -1 && iLastIndexOf$default < src.length() - 1) {
                    String strSubstring = src.substring(iLastIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    imageInfo.setType(strSubstring);
                }
            }
            callback.onSucceed(imageInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.med.ImageServiceImpl", "getImageInfo", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(r2.a, e);
            callback.onFailed(3, "Failed to get image info.");
        }
    }

    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService
    public void saveImageToAlbum(final String filePath, final boolean z, final ImageService.ResultLessCallback callback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Build.VERSION.SDK_INT < 29) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(MiniGamePermissions.ALBUM);
            AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
            builder.setAutoSystemAuth(true);
            new AppPermissionSerialRequester(getAppContext(), new AppPermissionRequest(arrayList, builder.build()), true, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.any.game.inner")).request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JVH
                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onDenied(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    callback.onFailed(2, "user reject.");
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    ImageService.ResultLessCallback resultLessCallback = callback;
                    String errMsg = result.getErrMsg();
                    if (errMsg == null) {
                        errMsg = "";
                    }
                    resultLessCallback.onFailed(3, errMsg);
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onGranted(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.doSaveImageToAlbum(filePath, z, callback);
                }
            });
            return;
        }
        doSaveImageToAlbum(filePath, z, callback);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f8  */
    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void base64ToTempFilePath(java.lang.String r16, java.lang.String r17, com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback<java.lang.String> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.media.ImageServiceImpl.base64ToTempFilePath(java.lang.String, java.lang.String, com.byted.mgl.merge.base.service.protocol.media.ImageService$ResultCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doSaveImageToAlbum(java.lang.String r16, boolean r17, com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultLessCallback r18) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.media.ImageServiceImpl.doSaveImageToAlbum(java.lang.String, boolean, com.byted.mgl.merge.base.service.protocol.media.ImageService$ResultLessCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0142  */
    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void compressImage(java.lang.String r22, int r23, com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback<java.lang.String> r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.media.ImageServiceImpl.compressImage(java.lang.String, int, com.byted.mgl.merge.base.service.protocol.media.ImageService$ResultCallback):void");
    }

    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService
    public void chooseImages(int i, int i2, int i3, final ImageService.ResultCallback<List<BdpMediaEntity>> callback) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onFailed(3, "Can't get current activity.");
            return;
        }
        BdpMediaService bdpMediaService = (BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class);
        BdpAppContext appContext = getAppContext();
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
        bdpMediaService.chooseImage(currentActivity, appContext, i3, z, z2, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.any.game.inner"), new BdpChooseImageCallback() { // from class: X.0JUf
            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
            public final /* synthetic */ void onDenied(List list) {
                BdpChooseImageCallback.CC.$default$onDenied(this, list);
            }

            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
            public final /* synthetic */ void onGranted() {
                BdpChooseImageCallback.CC.$default$onGranted(this);
            }

            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
            public final void onCancel() {
                callback.onFailed(7, "Canceled");
            }

            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
            public final void onFail(String str) {
                callback.onFailed(3, "Choose failed");
            }

            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                List<AppPermissionResult.ResultEntity> list = result.authResult;
                ImageServiceImpl imageServiceImpl = this;
                for (AppPermissionResult.ResultEntity resultEntity : list) {
                    if (resultEntity.appAuthResult.isFirstAuth) {
                        ((AuthorizationService) imageServiceImpl.getAppContext().getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionSuccess(resultEntity.permission.getPermissionId());
                    }
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                List<AppPermissionResult.ResultEntity> list = result.authResult;
                if (!list.isEmpty()) {
                    AppPermissionResult.ResultEntity resultEntity = list.get(list.size() - 1);
                    AppPermissionResult.AppAuthResult appAuthResult = resultEntity.appAuthResult;
                    boolean z3 = appAuthResult.isFirstAuth;
                    if (!appAuthResult.isGranted) {
                        callback.onFailed(9, "");
                        if (z3) {
                            ((AuthorizationService) this.getAppContext().getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                            return;
                        }
                        return;
                    }
                    callback.onFailed(16, "");
                    if (!z3) {
                        return;
                    }
                    ((AuthorizationService) this.getAppContext().getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionSystemAuthDeny(resultEntity.permission.getPermissionId());
                    return;
                }
                callback.onFailed(3, "internal auth error");
            }

            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
            public final void onSuccess(List<com.bytedance.minigame.merge.appbase.media.BdpMediaEntity> list) {
                if (list != null && (!list.isEmpty())) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (com.bytedance.minigame.merge.appbase.media.BdpMediaEntity bdpMediaEntity : list) {
                        arrayList.add(new BdpMediaEntity(bdpMediaEntity.path, bdpMediaEntity.name, bdpMediaEntity.time, bdpMediaEntity.mediaType, bdpMediaEntity.size, bdpMediaEntity.id, bdpMediaEntity.parentDir));
                    }
                    callback.onSucceed(arrayList);
                    return;
                }
                callback.onFailed(7, "Canceled");
            }
        });
    }

    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService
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
        } else if (((PkgSources) getAppContext().getService(PkgSources.class)).syncLoadPkgFileDao(src) != null && (bArrSyncLoadPkgFileDao = ((PkgSources) getAppContext().getService(PkgSources.class)).syncLoadPkgFileDao(src)) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrSyncLoadPkgFileDao, 0, bArrSyncLoadPkgFileDao.length, options);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void previewImage(java.lang.String r14, java.util.List<java.lang.String> r15, java.lang.Integer r16, java.lang.String r17, com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultLessCallback r18) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.media.ImageServiceImpl.previewImage(java.lang.String, java.util.List, java.lang.Integer, java.lang.String, com.byted.mgl.merge.base.service.protocol.media.ImageService$ResultLessCallback):void");
    }
}
