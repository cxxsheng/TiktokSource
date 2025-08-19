package com.minigame.merge.miniapp.livecast;

import X.C0J5V;
import X.C0JA2;
import X.C0JA3;
import X.C1774210wA4;
import X.C1774220wA5;
import X.C483860IrV;
import X.C488370Iym;
import X.C496360JRv;
import X.InterfaceC484260Is9;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.livecast.core.LiveCastStatus;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.livecast.view.CastFloatMessageDialog;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS145S1000000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS244S1100000_11;
import kotlin.jvm.internal.ALambdaS42S1201000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes4.dex */
public final class MiniGameLiveCastService extends ContextService<BdpAppContext> {
    public static final C0JA2 Companion = new C0JA2();
    public final Lazy a;
    public boolean b;
    public int c;
    public C0J5V cameraDisplayView;
    public CastFloatMessageDialog castDialog;
    public int d;

    @JvmStatic
    public static final void toastText(Context context, String str) {
        Companion.getClass();
        C0JA2.LIZ(context, str);
    }

    public final SurfaceView getUnityNativeGameSurface() {
        return ((InterfaceC484260Is9) this.a.getValue()).getGameSurfaceView();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        C1774210wA4 c1774210wA4 = C1774220wA5.LIZ;
        C1774220wA5.LIZIZ.evictAll();
    }

    public final void unbindLiveSurface() {
        ((InterfaceC484260Is9) this.a.getValue()).unbindSurface();
    }

    public final void createCastWidget() {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            CastFloatMessageDialog castFloatMessageDialog = new CastFloatMessageDialog(currentActivity, getAppContext(), 8388659);
            this.castDialog = castFloatMessageDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(castFloatMessageDialog);
            createCameraPreviewWidget();
        }
    }

    public final boolean enableCameraPreview() {
        Bundle bundleDispatchEvent = MiniGameEventBridge.INSTANCE.dispatchEvent(getAppContext().getAppInfo().getAppId(), "on_live_biz_camera_status", null);
        if (bundleDispatchEvent != null) {
            return bundleDispatchEvent.getBoolean("camera_capture_status");
        }
        return false;
    }

    public final boolean isLiveLaunch() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return false;
        }
        return TextUtils.equals(schemeInfo.getLaunchFrom(), "live");
    }

    public final void resumeCastFloatDialog() {
        if (!this.b) {
            return;
        }
        this.b = false;
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 426));
    }

    public final boolean isLiveAnchor() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || !TextUtils.equals(schemeInfo.getScene(), "023009") || !TextUtils.equals(schemeInfo.getLocation(), "anchor")) {
            return false;
        }
        return true;
    }

    public final void hideCastFloatDialog() {
        int i;
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        WindowManager.LayoutParams attributes2;
        if (this.b) {
            return;
        }
        this.b = true;
        C0JA3 c0ja3 = CastFloatMessageDialog.Companion;
        CastFloatMessageDialog castFloatMessageDialog = this.castDialog;
        int i2 = 0;
        if (castFloatMessageDialog != null && (window2 = castFloatMessageDialog.getWindow()) != null && (attributes2 = window2.getAttributes()) != null) {
            i = attributes2.x;
        } else {
            i = 0;
        }
        c0ja3.getClass();
        CastFloatMessageDialog.dialogX = i;
        CastFloatMessageDialog castFloatMessageDialog2 = this.castDialog;
        if (castFloatMessageDialog2 != null && (window = castFloatMessageDialog2.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            i2 = attributes.y;
        }
        c0ja3.getClass();
        CastFloatMessageDialog.dialogY = i2;
        CastFloatMessageDialog castFloatMessageDialog3 = this.castDialog;
        if (castFloatMessageDialog3 != null) {
            castFloatMessageDialog3.dismiss();
        }
        C0J5V c0j5v = this.cameraDisplayView;
        if (c0j5v != null) {
            this.c = (int) c0j5v.getX();
            this.d = (int) c0j5v.getY();
            ViewParent parent = c0j5v.getParent();
            if ((parent instanceof ViewGroup) && parent != null) {
                ViewParent parent2 = c0j5v.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent2, c0j5v);
            }
        }
        this.cameraDisplayView = null;
    }

    public final boolean isAuthorCasting() {
        MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        synchronized (miniGameLiveCastController) {
            MiniGameLiveCastWrapper miniGameLiveCastWrapper = MiniGameLiveCastController.LIZIZ.get(appId);
            boolean z = false;
            if (miniGameLiveCastWrapper == null) {
                return false;
            }
            if (Intrinsics.areEqual(miniGameLiveCastWrapper.LIZ, appId)) {
                C483860IrV c483860IrV = miniGameLiveCastWrapper.LIZJ;
                c483860IrV.getClass();
                Bundle bundleDispatchEvent = MiniGameEventBridge.INSTANCE.dispatchEvent(c483860IrV.LIZ, "is_live_casting", null);
                if (bundleDispatchEvent != null) {
                    if (bundleDispatchEvent.getBoolean("is_live_casting")) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    public final void createCameraPreviewWidget() {
        if (enableCameraPreview() && this.cameraDisplayView == null) {
            this.cameraDisplayView = new C0J5V(getAppContext(), new ALambdaS895S0100000_11(this, 70));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C496360JRv.LIZJ(80.0f), (int) C496360JRv.LIZJ(142.0f));
            layoutParams.gravity = 8388659;
            layoutParams.leftMargin = this.c;
            layoutParams.topMargin = this.d;
            ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView().getRootLayout().addView(this.cameraDisplayView, layoutParams);
            final C0J5V c0j5v = this.cameraDisplayView;
            if (c0j5v != null) {
                SurfaceView surfaceView = new SurfaceView(c0j5v.getContext());
                surfaceView.setId(R.id.qu1);
                SceneContextHookUtil.setViewInvokePoint(surfaceView, "com.minigame.merge.miniapp.livecast.view.CastFloatCameraDisplayView.initCameraPreview()");
                surfaceView.setBackgroundColor(0);
                surfaceView.setZOrderOnTop(true);
                SurfaceHolder holder = surfaceView.getHolder();
                SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0J5X
                    public AsyncContext _async_context;

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(surfaceHolder);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceDestroyed(SurfaceHolder holder2) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        BdpLogger.i("CastFloatCameraDisplayView", "on surfaceDestroyed");
                    }

                    public final void LIZ(SurfaceHolder holder2) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on surfaceCreated，surface: ");
                        sb.append(holder2.getSurface());
                        BdpLogger.i("CastFloatCameraDisplayView", StringBuilderCache.release(sb));
                        C0J5V c0j5v2 = c0j5v;
                        Surface surface = c0j5v2.g;
                        if (surface != null) {
                            surface.release();
                            c0j5v2.g = null;
                        }
                        holder2.setFormat(-2);
                        c0j5v.g = holder2.getSurface();
                        Function1<Surface, Unit> onCallback = c0j5v.getOnCallback();
                        Surface surface2 = holder2.getSurface();
                        Intrinsics.checkNotNullExpressionValue(surface2, "holder.surface");
                        onCallback.invoke(surface2);
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on surfaceChanged: width=");
                        sb.append(i2);
                        sb.append("; height=");
                        sb.append(i3);
                        BdpLogger.i("CastFloatCameraDisplayView", StringBuilderCache.release(sb));
                    }
                };
                CallbackContextCarrier.captureAndSet(callback);
                holder.addCallback(callback);
                c0j5v.addView(surfaceView, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    public final void tryStartCast() {
        int i;
        int statusBarHeight;
        Chain chainCertain;
        if (!isLiveAnchor()) {
            BdpLogger.d("MiniGameLiveCastService", "not live anchor, cannot start cast");
            return;
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing()) {
            String appId = getAppContext().getAppInfo().getAppId();
            if (getAppContext().getAppInfo().isSCGame() && ((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).isNativeGame()) {
                i = 2;
            } else {
                i = 1;
            }
            this.c = (int) ((DevicesUtil.getScreenWidth(getAppContext().getApplicationContext()) / 2) - (C496360JRv.LIZJ(80.0f) / 2));
            if (getAppContext().getAppInfo().isLandScape()) {
                statusBarHeight = (int) C496360JRv.LIZJ(14.0f);
            } else {
                statusBarHeight = DevicesUtil.getStatusBarHeight(getAppContext().getApplicationContext());
            }
            this.d = statusBarHeight;
            int i2 = this.c;
            Rect rect = new Rect(i2, this.d, ((int) C496360JRv.LIZJ(80.0f)) + i2, this.d + ((int) C496360JRv.LIZJ(142.0f)));
            MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
            BdpAppContext appContext = getAppContext();
            synchronized (miniGameLiveCastController) {
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Activity currentActivity2 = appContext.getCurrentActivity();
                if (currentActivity2 == null) {
                    chainCertain = Chain.Companion.simple(new IllegalStateException("current activity is null"));
                } else if (currentActivity2.isFinishing()) {
                    chainCertain = Chain.Companion.simple(new IllegalStateException("activity is finishing"));
                } else {
                    String appId2 = appContext.getAppInfo().getAppId();
                    if (TextUtils.isEmpty(appId2)) {
                        Chain.Companion companion = Chain.Companion;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invalidate appId:");
                        sb.append(appId2);
                        chainCertain = companion.simple(new IllegalArgumentException(StringBuilderCache.release(sb)));
                    } else {
                        ConcurrentHashMap<String, MiniGameLiveCastWrapper> concurrentHashMap = MiniGameLiveCastController.LIZIZ;
                        MiniGameLiveCastWrapper miniGameLiveCastWrapper = concurrentHashMap.get(appId2);
                        if (miniGameLiveCastWrapper != null) {
                            LiveCastStatus liveCastStatusLIZJ = miniGameLiveCastWrapper.LIZJ();
                            if (miniGameLiveCastWrapper.LJIIJJI != null && liveCastStatusLIZJ.compareTo(LiveCastStatus.PREPARING) >= 0 && liveCastStatusLIZJ.compareTo(LiveCastStatus.STOPPING) < 0) {
                                if (DebugUtil.DEBUG) {
                                    BdpPool.runOnMain(new ALambdaS536S0200000_11(appContext, liveCastStatusLIZJ, 89));
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("appId:");
                                sb2.append(appId2);
                                sb2.append(" is preparing or liveCasting status");
                                sb2.append(liveCastStatusLIZJ.getValue());
                                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb2));
                                Chain.Companion companion2 = Chain.Companion;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("appId:");
                                sb3.append(appId2);
                                sb3.append(" is preparing or liveCasting status");
                                sb3.append(liveCastStatusLIZJ.getValue());
                                chainCertain = companion2.simple(new IllegalStateException(StringBuilderCache.release(sb3)));
                            } else {
                                if (miniGameLiveCastWrapper.LJIIJJI == null || liveCastStatusLIZJ == LiveCastStatus.STOPPED) {
                                    TypeIntrinsics.asMutableMap(concurrentHashMap).remove(appId2);
                                    miniGameLiveCastWrapper.LJI(true, "invalidate liveCaster").start();
                                }
                                Chain<Object> chainCreate = Chain.Companion.create();
                                chainCreate.runOnAsync();
                                chainCertain = chainCreate.join(new ALambdaS42S1201000_11(appContext, i, appId2, rect, 2)).certain(new ALambdaS244S1100000_11(appContext, appId2, 2));
                            }
                        } else {
                            Chain<Object> chainCreate2 = Chain.Companion.create();
                            chainCreate2.runOnAsync();
                            chainCertain = chainCreate2.join(new ALambdaS42S1201000_11(appContext, i, appId2, rect, 2)).certain(new ALambdaS244S1100000_11(appContext, appId2, 2));
                        }
                    }
                }
            }
            chainCertain.runOnMain();
            chainCertain.map(new ALambdaS230S1100000_11(this, appId, 73)).start();
            return;
        }
        BdpLogger.e("MiniGameLiveCastService", "activity is finishing");
        C0JA2 c0ja2 = Companion;
        BdpAppContext appContext2 = getAppContext();
        c0ja2.getClass();
        Intrinsics.checkNotNullParameter(appContext2, "appContext");
        String string = appContext2.getApplicationContext().getString(R.string.__res_0x7f1159ee);
        Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationContext.getString(resId)");
        C0JA2.LIZ(appContext2.getApplicationContext(), string);
    }

    public final void recordExitReason(ExitReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        isLiveAnchor();
    }

    public final void updateCameraCaptureStatus(boolean z) {
        BdpPool.runOnMainQuickly(new ALambdaS124S0110000_11(this, z, 4));
    }

    public final void updateLiveAudienceMessage(String displayAudienceNum) {
        Intrinsics.checkNotNullParameter(displayAudienceNum, "displayAudienceNum");
        BdpPool.runOnMain(new ALambdaS187S1100000_11(this, displayAudienceNum, 10));
    }

    public final void updateLiveMessages(List<C488370Iym> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        BdpPool.runOnMain(new ALambdaS536S0200000_11(this, (MiniGameLiveCastService) msgList, (List<C488370Iym>) 90));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameLiveCastService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS842S0100000_11(appContext, 425));
    }

    @JvmStatic
    public static final void toastText(BdpAppContext appContext, String errMsg) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        C0JA2.LIZ(appContext.getApplicationContext(), errMsg);
    }

    @JvmStatic
    public static final void toastText(BdpAppContext appContext, int i) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String string = appContext.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationContext.getString(resId)");
        C0JA2.LIZ(appContext.getApplicationContext(), string);
    }

    public final void tryStopCast(Dialog dialog, Runnable runnable) {
        Chain chainCertain;
        if (!isLiveAnchor()) {
            return;
        }
        MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
        BdpAppContext appContext = getAppContext();
        synchronized (miniGameLiveCastController) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            String appId = appContext.getAppInfo().getAppId();
            if (TextUtils.isEmpty(appId)) {
                Chain.Companion companion = Chain.Companion;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalidate appId:");
                sb.append(appId);
                chainCertain = companion.simple(new IllegalArgumentException(StringBuilderCache.release(sb)));
            } else {
                MiniGameLiveCastWrapper miniGameLiveCastWrapper = MiniGameLiveCastController.LIZIZ.get(appId);
                if (miniGameLiveCastWrapper == null) {
                    chainCertain = Chain.Companion.simple(new IllegalStateException("liveCaster is null"));
                } else {
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.runOnAsync();
                    chainCertain = chainCreate.join(new ALambdaS230S1100000_11(miniGameLiveCastWrapper, "user trigger", 72)).certain(new ALambdaS145S1000000_11(appId, 1));
                }
            }
        }
        chainCertain.runOnMain();
        chainCertain.map(new ALambdaS587S0200000_11(dialog, runnable, 188)).start();
    }

    public final void bindLiveSurface(Surface surface, Integer num, Integer num2) {
        ((InterfaceC484260Is9) this.a.getValue()).setMetaReady();
        ((InterfaceC484260Is9) this.a.getValue()).startLaunch();
        ((InterfaceC484260Is9) this.a.getValue()).bindSurface(surface, num, num2, 0, 0);
    }
}
