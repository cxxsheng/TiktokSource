package com.tt.miniapp.share;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.DigestUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.msg.onUserCaptureScreen.TakeScreenshotManager;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.PictureService;
import com.tt.miniapphost.EventHelper;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class ScreenShotShareManager {
    public static File curScreenShotBitmapFile;
    public static String curShareId;
    public static boolean isSharing;
    public static final ScreenShotShareManager INSTANCE = new ScreenShotShareManager();
    public static String preloadId = "";
    public static long initStartRt = -1;
    public static long initEndRt = -1;
    public static final AtomicBoolean inited = new AtomicBoolean(false);

    public final String getCurShareId() {
        return curShareId;
    }

    public final File getScreenShotFile() {
        return curScreenShotBitmapFile;
    }

    public final boolean isSharing() {
        return isSharing;
    }

    public final void setCurShareId(String str) {
        curShareId = str;
    }

    public final void setSharing(boolean z) {
        isSharing = z;
    }

    public final long getScreenShotShareDuration(String preloadId2) {
        Intrinsics.checkNotNullParameter(preloadId2, "preloadId");
        if (initStartRt == -1 || initEndRt == -1 || preloadId2.length() == 0 || !Intrinsics.areEqual(preloadId2, preloadId)) {
            return -1L;
        }
        return Math.max(-1L, initEndRt - initStartRt);
    }

    public final void init(String preloadId2) {
        Intrinsics.checkNotNullParameter(preloadId2, "preloadId");
        if (!inited.compareAndSet(false, true)) {
            return;
        }
        BdpLogger.d("ScreenShotShareManager", "init ...");
        initStartRt = SystemClock.elapsedRealtime();
        new TakeScreenshotManager(new TakeScreenshotManager.TakeScreenshotObserver() { // from class: com.tt.miniapp.share.ScreenShotShareManager.init.1
            @Override // com.tt.miniapp.msg.onUserCaptureScreen.TakeScreenshotManager.TakeScreenshotObserver
            public final void onUserCaptureScreen(String str, long j) {
                AppbrandSinglePage currentPage;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onScreenShot capture, file = ");
                sb.append(str);
                BdpLogger.i("ScreenShotShareManager", StringBuilderCache.release(sb));
                for (BdpAppContext bdpAppContext : AppContextManager.getAllAppContext()) {
                    if (!((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).isBackground()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("current app is foreground, appid = ");
                        sb2.append(bdpAppContext.getAppInfo().getAppId());
                        BdpLogger.i("ScreenShotShareManager", StringBuilderCache.release(sb2));
                        EventHelper.mpScreenShotRequest(bdpAppContext);
                        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
                            if (!ScreenShotShareManager.INSTANCE.isScreenShotEnable(bdpAppContext, currentPage)) {
                                BdpLogger.i("ScreenShotShareManager", "config screen shot share not enable");
                            } else {
                                Chain<Object> chainCreate = Chain.Companion.create();
                                chainCreate.runOnIO();
                                Chain<N> map = chainCreate.map(new ALambdaS109S1300000_11(topNormalViewWindow, bdpAppContext, currentPage, str, 16));
                                map.runOnMain();
                                map.map(new ALambdaS948S0100000_11(bdpAppContext, 614)).start();
                            }
                        } else {
                            BdpLogger.e("ScreenShotShareManager", "getCurrentPage failed");
                        }
                    }
                }
            }
        }).registerTakeScreenshotObserver();
        preloadId = preloadId2;
        initEndRt = SystemClock.elapsedRealtime();
    }

    public final String generateScreenShotShareId(BdpAppContext bdpAppContext) {
        IAppInfo appInfo;
        String appId;
        String str = "";
        String deviceId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId("");
        String appId2 = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (appId = appInfo.getAppId()) != null) {
            str = appId;
        }
        String strValueOf = String.valueOf(System.nanoTime());
        DigestUtil digestUtil = DigestUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(deviceId);
        sb.append(appId2);
        sb.append(str);
        sb.append(strValueOf);
        byte[] bytes = StringBuilderCache.release(sb).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strMd5Hex = digestUtil.md5Hex(bytes);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("genScreenShotShareId, shareId = ");
        sb2.append(strMd5Hex);
        BdpLogger.i("ScreenShotShareManager", StringBuilderCache.release(sb2));
        return strMd5Hex;
    }

    public final boolean isScreenShotEnable(BdpAppContext bdpAppContext, AppbrandSinglePage appbrandSinglePage) {
        String pageUrl;
        if (isSharing) {
            BdpLogger.i("ScreenShotShareManager", "current screen shot sharing,not enable screen shot");
            return false;
        }
        if (appbrandSinglePage == null || (pageUrl = appbrandSinglePage.getPageUrl()) == null) {
            return false;
        }
        PageCustomModel pageModal = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getPageModal(pageUrl);
        if (pageModal == null) {
            return true;
        }
        return pageModal.LIZLLL;
    }

    public final void triggerScreenShotShare(BdpAppContext bdpAppContext, String str) {
        String strGenerateScreenShotShareId = generateScreenShotShareId(bdpAppContext);
        curShareId = strGenerateScreenShotShareId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerScreenShotShare, shareId = ");
        sb.append(strGenerateScreenShotShareId);
        sb.append(",channel = ");
        sb.append(str);
        BdpLogger.i("ScreenShotShareManager", StringBuilderCache.release(sb));
        String currentWebViewUrl = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getCurrentWebViewUrl();
        if (currentWebViewUrl == null) {
            currentWebViewUrl = "";
        }
        MiniAppShareContextService miniAppShareContextService = (MiniAppShareContextService) bdpAppContext.getService(MiniAppShareContextService.class);
        OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
        onShareAppMessageApiInvokeParamBuilderCreate.channel(str);
        onShareAppMessageApiInvokeParamBuilderCreate.from("screenshot");
        onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(currentWebViewUrl);
        miniAppShareContextService.sendOnAppShareMessageEvent(onShareAppMessageApiInvokeParamBuilderCreate);
        InnerEventHelper.mpShareClickEvent(bdpAppContext, str, "screenshot", currentWebViewUrl, curShareId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.io.File bitmapToTempFile(android.graphics.Bitmap r13, com.bytedance.bdp.appbase.context.BdpAppContext r14) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r4 = "ScreenShotShareManager"
            java.lang.String r6 = "1"
            java.lang.String r5 = "bitttem1fi"
            java.lang.String r3 = "c.tt.m.sha.scr12"
            r11 = 0
            if (r13 != 0) goto Le
            return r11
        Le:
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.path.PathService> r0 = com.bytedance.bdp.appbase.service.protocol.path.PathService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r14.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.path.PathService r0 = (com.bytedance.bdp.appbase.service.protocol.path.PathService) r0
            java.io.File r9 = r0.getCurrentContextTempDir()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r0 = ".png"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r10 = 0
            r8 = 1
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5a
            r2.<init>(r9, r0)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5a
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5a
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5a
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7a
            r0 = 100
            r13.compress(r1, r0, r9)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7a
            r9.flush()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7a
            r9.close()     // Catch: java.io.IOException -> L49
            goto L55
        L49:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r0[r10] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r0)
            return r2
        L55:
            return r2
        L56:
            r1 = move-exception
            goto L5c
        L58:
            r2 = move-exception
            goto L7c
        L5a:
            r1 = move-exception
            r9 = r11
        L5c:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r0, r6)     // Catch: java.lang.Throwable -> L7a
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L7a
            r0[r10] = r1     // Catch: java.lang.Throwable -> L7a
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r0)     // Catch: java.lang.Throwable -> L7a
            if (r9 == 0) goto L79
            r9.close()     // Catch: java.io.IOException -> L6e
            return r11
        L6e:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r0[r10] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r0)
        L79:
            return r11
        L7a:
            r2 = move-exception
            r11 = r9
        L7c:
            if (r11 == 0) goto L8d
            r11.close()     // Catch: java.io.IOException -> L82
            throw r2
        L82:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r0[r10] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r0)
        L8d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.share.ScreenShotShareManager.bitmapToTempFile(android.graphics.Bitmap, com.bytedance.bdp.appbase.context.BdpAppContext):java.io.File");
    }

    public final Bitmap generateScreenShotBitmap(BdpAppContext bdpAppContext, AppbrandSinglePage appbrandSinglePage, String str, Rect rect) {
        Bitmap pageSnapshotByPixelCopyNoCache;
        int paddingMin0;
        if (bdpAppContext == null || appbrandSinglePage == null) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            try {
                pageSnapshotByPixelCopyNoCache = ((PictureService) bdpAppContext.getService(PictureService.class)).getPageSnapshotByPixelCopyNoCache(appbrandSinglePage, 480.0f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.sha.scr12", "gescrsho6bit", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ScreenShotShareManager", "deal with screen shot exception: ", e);
                pageSnapshotByPixelCopyNoCache = null;
            }
            paddingMin0 = 0;
        } else {
            if (new File(str).exists()) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 4;
                pageSnapshotByPixelCopyNoCache = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                paddingMin0 = WindowAdapterUtil.getPaddingMin0(bdpAppContext.getCurrentActivity());
            } else {
                pageSnapshotByPixelCopyNoCache = null;
                paddingMin0 = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current system version not support pixelCopy, version = ");
            sb.append(i);
            BdpLogger.i("ScreenShotShareManager", StringBuilderCache.release(sb));
        }
        if (pageSnapshotByPixelCopyNoCache == null) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(pageSnapshotByPixelCopyNoCache, paddingMin0, 0, pageSnapshotByPixelCopyNoCache.getWidth() - paddingMin0, (int) (rect.height() * (480.0f / WindowAdapterUtil.getScreenAvailableWidth(bdpAppContext.getCurrentActivity()))));
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(\n          …ght.toInt()\n            )");
        curScreenShotBitmapFile = INSTANCE.bitmapToTempFile(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bdpAppContext);
        StringBuilder sb2 = new StringBuilder("capture miniapp view save to file = ");
        File file = curScreenShotBitmapFile;
        Intrinsics.checkNotNull(file);
        sb2.append(file.getPath());
        BdpLogger.i("ScreenShotShareManager", sb2.toString());
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
