package com.tt.miniapphost.cardhost;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService;
import com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.card.CardCommandHelper;
import com.tt.miniapp.util.BlankViewUtil;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppCardHost implements IBdpCard {
    public final String appId;
    public BdpMiniAppCardService.BdpCanvasSetupCallback callback;
    public Long mCanvasId;
    public final Context mContext;
    public int mHeight;
    public Integer mPendingTaskId;
    public final MiniAppCardPagerView mView;
    public int mWidth;
    public static final Companion Companion = new Companion();
    public static final String TAG = "MiniAppCardHost";
    public static final AtomicInteger NEXT_CARD_ID = new AtomicInteger(1);
    public final AtomicInteger mState = new AtomicInteger(1);
    public final int mCardId = NEXT_CARD_ID.getAndIncrement();
    public IpcBaseCallback<Bundle> canvasSetupCallback = new IpcBaseCallback<Bundle>() { // from class: com.tt.miniapphost.cardhost.MiniAppCardHost$canvasSetupCallback$1
        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
        public void onResponse(int i, String str, Bundle bundle) {
            if (i == 100 && bundle != null && bundle.containsKey("canvasId")) {
                long j = bundle.getLong("canvasId");
                this.this$0.setMCanvasId(Long.valueOf(j));
                ((BdpMiniAppCardService) BdpManager.getInst().getService(BdpMiniAppCardService.class)).addCard(this.this$0);
                MiniAppCardHost miniAppCardHost = this.this$0;
                miniAppCardHost.callback.onSuccess(j, miniAppCardHost);
                this.this$0.periodicScreenshot();
                return;
            }
            this.this$0.callback.onFail(str);
        }
    };
    public final Lazy detectorConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(651));

    public final String getAppId() {
        return this.appId;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public Long getCanvasId() {
        return this.mCanvasId;
    }

    public final IpcBaseCallback<Bundle> getCanvasSetupCallback() {
        return this.canvasSetupCallback;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public int getCardHeight() {
        return this.mHeight;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public int getCardId() {
        return this.mCardId;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public View getCardView() {
        return this.mView;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public int getCardWidth() {
        return this.mWidth;
    }

    public final Long getMCanvasId() {
        return this.mCanvasId;
    }

    public final int getMCardId() {
        return this.mCardId;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void pauseCast() {
        sendCommand("command_card_cast_pause", null, null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void resumeCast() {
        sendCommand("command_card_cast_resume", null, null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void stopCast() {
        sendCommand("command_card_cast_stop", null, null);
    }

    private final void cancelPeriodicScreenshot() {
        Integer num = this.mPendingTaskId;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
        }
    }

    public final BlankViewUtil.DetectorConfig getDetectorConfig() {
        return (BlankViewUtil.DetectorConfig) this.detectorConfig$delegate.getValue();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void close() {
        closeView();
        ((BdpMiniAppCardService) BdpManager.getInst().getService(BdpMiniAppCardService.class)).removeCard(this.mCardId);
        sendCommand("command_close_card", null, null);
    }

    public final void closeView() {
        this.mState.set(4);
        cancelPeriodicScreenshot();
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 704));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void hide() {
        this.mState.set(3);
        cancelPeriodicScreenshot();
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 705));
        sendCommand("command_hide_card", null, null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void show() {
        this.mState.set(2);
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 706));
        sendCommand("command_show_card", null, null);
    }

    public final void periodicScreenshot() {
        if (Build.VERSION.SDK_INT < 24 || !getDetectorConfig().getInteractiveDetectionEnabled()) {
            return;
        }
        BdpLogger.d(TAG, "periodicScreenshot");
        this.mPendingTaskId = Integer.valueOf(BdpPool.postMain(getDetectorConfig().getInteractivePageStayDuration() * 1000, new Runnable() { // from class: com.tt.miniapphost.cardhost.MiniAppCardHost.periodicScreenshot.1
            public CallbackRunnable _d_p;

            public static void com_tt_miniapphost_cardhost_MiniAppCardHost$periodicScreenshot$1_1907160233_android_view_PixelCopy_request(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
                if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                    PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
                    return;
                }
                Object[] objArr = {surface, bitmap, onPixelCopyFinishedListener, handler};
                if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                    PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                extraInfo.setHashTokenValue(1907160233);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            }

            @Override // java.lang.Runnable
            public final void run() {
                Surface surface = MiniAppCardHost.this.mView.getSurface();
                if (surface != null && surface.isValid()) {
                    final MiniAppCardHost miniAppCardHost = MiniAppCardHost.this;
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(miniAppCardHost.mWidth, miniAppCardHost.mHeight, Bitmap.Config.ARGB_4444);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(mWidth, mHe… Bitmap.Config.ARGB_4444)");
                    PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.tt.miniapphost.cardhost.MiniAppCardHost$periodicScreenshot$1$2$1
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            if (i == 0) {
                                BlankViewUtil.DetectResult detectResult = new BlankViewUtil.DetectResult(false, false, false, false, "", null, null, null, null, null, "", -1L, -1L, -1L, -1L, -1L, false, -1, null);
                                BlankViewUtil blankViewUtil = BlankViewUtil.INSTANCE;
                                MiniAppCardHost miniAppCardHost2 = miniAppCardHost;
                                blankViewUtil.detectCanvasBlankException(miniAppCardHost2.appId, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, miniAppCardHost2.getDetectorConfig(), detectResult).certain(new ALambdaS632S0200000_11(detectResult, miniAppCardHost, 17)).start();
                            }
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "MiniAppCardHost$periodicScreenshot$1_run");
                    com_tt_miniapphost_cardhost_MiniAppCardHost$periodicScreenshot$1_1907160233_android_view_PixelCopy_request(surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
                }
            }
        }));
    }

    public final void initView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardHost init, in Thread(");
        sb.append(ThreadMethodProxy.currentThread().getName());
        BdpLogger.i("TAG", StringBuilderCache.release(sb));
        this.mView.initView(this.mCardId, this.mWidth, this.mHeight, this.canvasSetupCallback);
        Bundle bundle = new Bundle();
        bundle.putInt("width", this.mWidth);
        bundle.putInt("height", this.mHeight);
        sendCommand("command_create_card", bundle, this.canvasSetupCallback);
    }

    public final void setMCanvasId(Long l) {
        this.mCanvasId = l;
    }

    public final void setCanvasSetupCallback(IpcBaseCallback<Bundle> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(ipcBaseCallback, "<set-?>");
        this.canvasSetupCallback = ipcBaseCallback;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void updateCastConfig(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("fps", i);
        sendCommand("command_card_cast_update", bundle, null);
    }

    public final void eventReport(BlankViewUtil.DetectResult detectResult) {
        Object obj;
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_blank", detectResult.isFullBlank() ? 1 : 0);
        jSONObject.put("is_partial_blank", detectResult.isPartialBlank() ? 1 : 0);
        jSONObject.put("render_type", "canvas");
        jSONObject.put("screen_pic", detectResult.getImageUri());
        jSONObject.put("detect_duration", detectResult.getDetectDuration());
        jSONObject.put("upload_duration", detectResult.getUploadDuration());
        jSONObject.put("total_duration", detectResult.getTotalDuration());
        jSONObject.put("blank_detect_error", detectResult.getErrMsg());
        jSONObject.put("page_path", "");
        jSONObject.put("snapshot_fun_type", 1);
        jSONObject.put("screenshot_duration", detectResult.getScreenshotDuration());
        jSONObject.put("stay_duration", getDetectorConfig().getInteractivePageStayDuration() * 1000);
        jSONObject.put("blank_scene", "stay");
        String str = "success";
        if (detectResult.isFullBlankSuccess()) {
            obj = "success";
        } else {
            obj = "fail";
        }
        jSONObject.put("result_type", obj);
        if (!detectResult.isPartialBlankSuccess()) {
            str = "fail";
        }
        jSONObject.put("partial_result_type", str);
        bundle.putString("mini_app_card_blank_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        CardCommandHelper.INSTANCE.executeMethod("command_card_blank_event", this.appId, bundle, null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void startCast(Surface surface, int i) {
        if (surface == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("cast_surface", surface);
        bundle.putInt("fps", i);
        sendCommand("command_card_cast_start", bundle, null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void updateSize(final int i, final int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        BdpPool.runOnMain(new Function0<Unit>() { // from class: com.tt.miniapphost.cardhost.MiniAppCardHost.updateSize.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(MiniAppCardHost.this.mView, new FrameLayout.LayoutParams(i, i2));
                return Unit.INSTANCE;
            }
        });
        Bundle bundle = new Bundle();
        bundle.putInt("width", i);
        bundle.putInt("height", i2);
        sendCommand("command_update_card", bundle, null);
    }

    private final void sendCommand(String str, Bundle bundle, @Callback IpcBaseCallback<Bundle> ipcBaseCallback) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("card_id", this.mCardId);
        CardCommandHelper.INSTANCE.executeMethod(str, this.appId, bundle, ipcBaseCallback);
    }

    public static final class Companion {
        public final void createMiniAppCard(Context context, String appId, int i, int i2, BdpMiniAppCardService.BdpCanvasSetupCallback setupCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(setupCallback, "setupCallback");
            new MiniAppCardHost(context, appId, new MiniAppCardPagerView(context, appId), i, i2, setupCallback).initView();
        }
    }

    public MiniAppCardHost(Context context, String str, MiniAppCardPagerView miniAppCardPagerView, int i, int i2, BdpMiniAppCardService.BdpCanvasSetupCallback bdpCanvasSetupCallback) {
        this.mContext = context;
        this.appId = str;
        this.mView = miniAppCardPagerView;
        this.mWidth = i;
        this.mHeight = i2;
        this.callback = bdpCanvasSetupCallback;
    }
}
