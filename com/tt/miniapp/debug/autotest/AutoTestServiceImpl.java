package com.tt.miniapp.debug.autotest;

import X.C0JWX;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.autotest.AutoTestService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.manager.SnapshotManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AutoTestServiceImpl extends AutoTestService {
    public final BdpAppContext context;

    public final BdpAppContext getContext() {
        return this.context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoTestServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.autotest.AutoTestService
    public void asyncGetScreenshot(final C0JWX<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpPool.execute(BdpTask.TaskType.IO, new Function0<Unit>() { // from class: com.tt.miniapp.debug.autotest.AutoTestServiceImpl.asyncGetScreenshot.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: com_tt_miniapp_debug_autotest_AutoTestServiceImpl$asyncGetScreenshot$1_-1148854122_android_view_PixelCopy_request, reason: not valid java name */
            public static void m1058x476ae2bb(Window window, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
                if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                    PixelCopy.request(window, bitmap, onPixelCopyFinishedListener, handler);
                    return;
                }
                Object[] objArr = {window, bitmap, onPixelCopyFinishedListener, handler};
                if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                    PixelCopy.request(window, bitmap, onPixelCopyFinishedListener, handler);
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                extraInfo.setHashTokenValue(-1148854122);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                PixelCopy.request(window, bitmap, onPixelCopyFinishedListener, handler);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Window window;
                Activity currentActivity = AutoTestServiceImpl.this.getContext().getCurrentActivity();
                if (currentActivity != null && (window = currentActivity.getWindow()) != null && Build.VERSION.SDK_INT >= 26) {
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(\n          …GB_8888\n                )");
                    final C0JWX<String> c0jwx = callback;
                    PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.tt.miniapp.debug.autotest.AutoTestServiceImpl.asyncGetScreenshot.1.1
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) throws Throwable {
                            if (i == 0) {
                                String snapshotBase64String = SnapshotManager.bitmapToBase64(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                C0JWX<String> c0jwx2 = c0jwx;
                                Intrinsics.checkNotNullExpressionValue(snapshotBase64String, "snapshotBase64String");
                                c0jwx2.onSucceed(snapshotBase64String);
                                return;
                            }
                            c0jwx.onFailed();
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(HandlerThreadUtil.getDefaultHandlerThread().getLooper());
                    QmiHandler.setName2(transmitHandler, "AutoTestServiceImpl$asyncGetScreenshot$1_invoke");
                    m1058x476ae2bb(window, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
                } else {
                    callback.onFailed();
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.autotest.AutoTestService
    public void reportReplayResult(JSONObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) this.context.getService(RemoteDebugManager.class);
        if (remoteDebugManager instanceof MiniAppRemoteDebugManager) {
            ((MiniAppRemoteDebugManager) remoteDebugManager).sendCommandReplayResultToIde(result);
        }
    }
}
