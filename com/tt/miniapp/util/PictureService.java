package com.tt.miniapp.util;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS2S0300001_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class PictureService extends ContextService<MiniAppContext> {
    public static final Companion Companion = new Companion();
    public static final Bitmap.Config DEF_QUALITY = Bitmap.Config.ARGB_8888;
    public final SimpleLruCache<String, Bitmap> bitmapsCache;
    public Bitmap mCacheBitmap;
    public final Object mPixelCopyCacheLock;
    public final Object mSnapshotLock;

    public static void com_tt_miniapp_util_PictureService_531990067_android_view_PixelCopy_request(Window window, Rect rect, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(window, rect, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        Object[] objArr = {window, rect, bitmap, onPixelCopyFinishedListener, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(window, rect, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(531990067);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(window, rect, bitmap, onPixelCopyFinishedListener, handler);
    }

    public final boolean isEnableSnapshotWithPixelCpy() {
        if (!((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle() && Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PictureService(MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPixelCopyCacheLock = new Object();
        this.mSnapshotLock = new Object();
        this.bitmapsCache = new SimpleLruCache<>(3, true);
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean getTitleBarAndBottomBarHeight(com.bytedance.bdp.appbase.context.BdpAppContext r6, int[] r7) {
            /*
                r5 = this;
                java.lang.String r0 = "appContext"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                r4 = 0
                if (r7 == 0) goto L53
                int r1 = r7.length
                r0 = 2
                if (r1 < r0) goto L53
                java.lang.Class<com.tt.miniapp.business.ui.BdpTitleBarService> r0 = com.tt.miniapp.business.ui.BdpTitleBarService.class
                com.bytedance.bdp.appbase.context.service.ContextService r0 = r6.getService(r0)
                com.tt.miniapp.business.ui.BdpTitleBarService r0 = (com.tt.miniapp.business.ui.BdpTitleBarService) r0
                com.tt.miniapp.business.ui.BdpTitleBarState r0 = r0.getState()
                boolean r1 = r0.isShowRightView()
                android.app.Application r0 = r6.getApplicationContext()
                int r3 = com.bytedance.bdp.bdpbase.util.UIUtils.getTitleBarHeight(r0)
                if (r1 == 0) goto L56
                if (r3 <= 0) goto L56
            L28:
                java.lang.Class<com.tt.miniapp.page.MiniAppViewService> r0 = com.tt.miniapp.page.MiniAppViewService.class
                com.bytedance.bdp.appbase.context.service.ContextService r0 = r6.getService(r0)
                com.tt.miniapp.page.MiniAppViewService r0 = (com.tt.miniapp.page.MiniAppViewService) r0
                com.tt.miniapp.page.AppbrandViewWindowRoot r0 = r0.getViewWindowRoot()
                com.tt.miniapp.base.ui.viewwindow.ViewWindow r2 = r0.getTopNormalViewWindow()
                com.tt.miniapp.page.AppbrandViewWindowBase r2 = (com.tt.miniapp.page.AppbrandViewWindowBase) r2
                boolean r0 = r2 instanceof com.tt.miniapp.page.AppbrandHomePageViewWindow
                if (r0 == 0) goto L54
                com.tt.miniapp.page.AppbrandHomePageViewWindow r2 = (com.tt.miniapp.page.AppbrandHomePageViewWindow) r2
                if (r2 == 0) goto L54
                boolean r1 = r2.isTabBarVisible()
                int r0 = r2.getMTabHeightPx()
                if (r1 == 0) goto L54
                if (r0 <= 0) goto L54
            L4e:
                r7[r4] = r3
                r4 = 1
                r7[r4] = r0
            L53:
                return r4
            L54:
                r0 = 0
                goto L4e
            L56:
                r3 = 0
                goto L28
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.util.PictureService.Companion.getTitleBarAndBottomBarHeight(com.bytedance.bdp.appbase.context.BdpAppContext, int[]):boolean");
        }
    }

    public final Bitmap getPageSnapshot(AppbrandSinglePage page, float f) {
        Bitmap bitmapTryShotView;
        Intrinsics.checkNotNullParameter(page, "page");
        synchronized (this.mSnapshotLock) {
            String cacheKey = getCacheKey(getAppContext().getAppInfo().getAppId(), page.getPageUrl(), f, false);
            bitmapTryShotView = this.bitmapsCache.get(cacheKey);
            if (bitmapTryShotView != null && !bitmapTryShotView.isRecycled()) {
                BdpLogger.i("PictureService", "获取当前小程序页面截图，使用缓存 bitmap");
            } else {
                bitmapTryShotView = tryShotView(getAppContext().getCurrentActivity(), page, f);
                this.bitmapsCache.put(cacheKey, bitmapTryShotView);
                BdpLogger.i("PictureService", "获取当前小程序页面截图，重新截图");
            }
        }
        return bitmapTryShotView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap getPageSnapshotByPixelCopyNoCache(AppbrandSinglePage page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        Activity activity = page.getActivity();
        if (activity == null) {
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        captureWindow(activity, f, new ValueCallback() { // from class: com.tt.miniapp.util.PictureService.getPageSnapshotByPixelCopyNoCache.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Bitmap bitmap) {
                objectRef.element = bitmap;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.pic11", "gpagsnbpixcopnoca", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPageSnapshotByPixelCopy error: ");
            sb.append(e.getMessage());
            BdpLogger.e("PictureService", StringBuilderCache.release(sb));
        }
        return (Bitmap) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap getPageSnapshotByPixelCopy(AppbrandSinglePage page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        Activity activity = page.getActivity();
        if (activity == null) {
            return null;
        }
        synchronized (this.mPixelCopyCacheLock) {
            String cacheKey = getCacheKey(getAppContext().getAppInfo().getAppId(), page.getPageUrl(), f, true);
            Bitmap bitmap = this.bitmapsCache.get(cacheKey);
            if (bitmap != null && !bitmap.isRecycled()) {
                BdpLogger.i("PictureService", "获取当前小程序页面截图(PixelCopy)，使用缓存 bitmap");
                return bitmap;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                captureWindow(activity, f, new ValueCallback() { // from class: com.tt.miniapp.util.PictureService$getPageSnapshotByPixelCopy$1$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Bitmap bitmap2) {
                        objectRef.element = bitmap2;
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await(5L, TimeUnit.SECONDS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.uti.pic11", "gpagsnbpixcop", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPageSnapshotByPixelCopy error: ");
                sb.append(e.getMessage());
                BdpLogger.e("PictureService", StringBuilderCache.release(sb));
            }
            this.bitmapsCache.put(cacheKey, objectRef.element);
            return (Bitmap) objectRef.element;
        }
    }

    private final Bitmap newBitmap(View view, int i, int i2) {
        if (i > 0 && i2 > 0) {
            return Bitmap.createBitmap(view.getContext().getResources().getDisplayMetrics(), i, i2, DEF_QUALITY);
        }
        return null;
    }

    public final void getPageSnapshotByPixelCopyUIThread(Activity activity, final AbsentValue<Bitmap> absentValue, float f) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(absentValue, "absentValue");
        captureWindow(activity, f, new ValueCallback() { // from class: com.tt.miniapp.util.PictureService.getPageSnapshotByPixelCopyUIThread.1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Bitmap bitmap) {
                absentValue.setValueIfAbsent(bitmap);
            }
        });
    }

    public final Bitmap tryShotView(Activity activity, AppbrandSinglePage currentPage, float f) {
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        BaseRenderView renderView = currentPage.getRenderView();
        if (renderView == null || renderView.isDestroyed) {
            return null;
        }
        return tryShotView(activity, renderView, renderView.getShotViews(), f);
    }

    public final void getPageSnapshot(AppbrandSinglePage page, float f, ValueCallback<Bitmap> callback) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isEnableSnapshotWithPixelCpy()) {
            BdpPool.runOnAsyncIfMain(new ALambdaS2S0300001_11(callback, this, page, f, 0));
        } else {
            BdpPool.runOnMain(new ALambdaS2S0300001_11(callback, this, page, f, 1));
        }
    }

    private final void captureWindow(Activity activity, float f, final ValueCallback<Bitmap> valueCallback) {
        Window window = activity.getWindow();
        int paddingMin0 = WindowAdapterUtil.getPaddingMin0(activity);
        float scale = PictureServiceUtil.INSTANCE.getScale(f, activity);
        int width = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getWidth();
        int height = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getHeight();
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) ((width - (paddingMin0 * 2)) * scale), (int) (height * scale), DEF_QUALITY);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap((windowWidt…le).toInt(), DEF_QUALITY)");
        Rect rect = new Rect(paddingMin0, 0, width - paddingMin0, height);
        PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.tt.miniapp.util.PictureService.captureWindow.1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("captureWindow() pixelCopy resultCode = ");
                sb.append(i);
                BdpLogger.d("PictureService", StringBuilderCache.release(sb));
                if (i == 0) {
                    valueCallback.onReceiveValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                } else {
                    valueCallback.onReceiveValue(null);
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PictureService_captureWindow");
        com_tt_miniapp_util_PictureService_531990067_android_view_PixelCopy_request(window, rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
    }

    private final String getCacheKey(String str, String str2, float f, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        sb.append('-');
        sb.append(f);
        sb.append('-');
        sb.append(z);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[PHI: r3 r6
      0x0061: PHI (r3v0 android.graphics.Bitmap) = (r3v2 android.graphics.Bitmap), (r3v3 android.graphics.Bitmap) binds: [B:20:0x005f, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0061: PHI (r6v1 boolean) = (r6v2 boolean), (r6v3 boolean) binds: [B:20:0x005f, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap tryShotView(android.app.Activity r8, android.view.View r9, java.util.List<android.view.View> r10, float r11) {
        /*
            r7 = this;
            java.lang.String r0 = "targetView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "views"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r1 = r10.isEmpty()
            r0 = 0
            if (r1 == 0) goto L13
            return r0
        L13:
            com.tt.miniapp.util.PictureServiceUtil r0 = com.tt.miniapp.util.PictureServiceUtil.INSTANCE
            float r2 = r0.getScale(r11, r8)
            int r0 = r9.getWidth()
            float r0 = (float) r0
            float r0 = r0 * r2
            int r4 = (int) r0
            int r0 = r9.getHeight()
            float r0 = (float) r0
            float r0 = r0 * r2
            int r1 = (int) r0
            if (r4 <= 0) goto L2b
            if (r1 > 0) goto L33
        L2b:
            int r4 = r9.getWidth()
            int r1 = r9.getHeight()
        L33:
            android.graphics.Bitmap r0 = r7.mCacheBitmap
            if (r0 == 0) goto L94
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isRecycled()
            if (r0 != 0) goto L94
            android.graphics.Bitmap r0 = r7.mCacheBitmap
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getWidth()
            if (r0 != r4) goto L94
            android.graphics.Bitmap r0 = r7.mCacheBitmap
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getHeight()
            if (r0 != r1) goto L94
            android.graphics.Bitmap r3 = r7.mCacheBitmap
            r6 = 0
            if (r3 != 0) goto L61
        L5b:
            android.graphics.Bitmap r3 = r7.newBitmap(r9, r4, r1)
            if (r3 == 0) goto Lae
        L61:
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r3)
            r5.scale(r2, r2)
            java.util.Iterator r4 = r10.iterator()
        L6d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r2 = r4.next()
            android.view.View r2 = (android.view.View) r2
            r2.computeScroll()
            int r0 = r2.getScrollX()
            float r0 = (float) r0
            float r1 = -r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r2)
            float r0 = (float) r0
            float r0 = -r0
            r5.translate(r1, r0)
            r2.draw(r5)
            float r1 = -r1
            float r0 = -r0
            r5.translate(r1, r0)
            goto L6d
        L94:
            r6 = 1
            goto L5b
        L96:
            if (r6 == 0) goto Lac
            android.graphics.Bitmap r0 = r7.mCacheBitmap
            if (r0 == 0) goto Lac
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isRecycled()
            if (r0 != 0) goto Lac
            android.graphics.Bitmap r0 = r7.mCacheBitmap
            if (r0 == 0) goto Lac
            r0.recycle()
        Lac:
            r7.mCacheBitmap = r3
        Lae:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.util.PictureService.tryShotView(android.app.Activity, android.view.View, java.util.List, float):android.graphics.Bitmap");
    }
}
