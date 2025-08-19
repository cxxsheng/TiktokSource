package com.tt.miniapphost.cardhost;

import X.C0XNL;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.card.CardCommandHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppCardPagerView extends FrameLayout {
    public final String appId;
    public final long blankDetectDelay;
    public IpcBaseCallback<Bundle> canvasSetupCallback;
    public int cardId;
    public int frameCounter;
    public final Runnable frameMonitorRunnable;
    public boolean isFirstFrame;
    public final int needFrameCount;
    public int renderHeight;
    public MiniAppTextureRenderView renderView;
    public int renderWidth;
    public Surface surface;
    public boolean textureAvailable;

    public boolean com_tt_miniapphost_cardhost_MiniAppCardPagerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapphost_cardhost_MiniAppCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final int getCardId() {
        return this.cardId;
    }

    public final int getRenderHeight() {
        return this.renderHeight;
    }

    public final int getRenderWidth() {
        return this.renderWidth;
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final void setCardId(int i) {
        this.cardId = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        sendTouchEvent(ev);
        return super.dispatchTouchEvent(ev);
    }

    private final void sendTouchEvent(MotionEvent motionEvent) {
        Bundle bundle = new Bundle();
        bundle.putInt("card_id", this.cardId);
        bundle.putParcelable("mini_app_card_touch_event", motionEvent);
        CardCommandHelper.INSTANCE.executeMethod("command_card_on_touch", this.appId, bundle, null);
    }

    public final void sendSurfaceDestroyed(Surface surface) {
        Bundle bundle = new Bundle();
        bundle.putInt("card_id", this.cardId);
        bundle.putParcelable("cast_surface", surface);
        CardCommandHelper.INSTANCE.executeMethod("command_card_surface_destroyed", this.appId, bundle, null);
    }

    public final void startBlankDetect(boolean z) {
        if (z) {
            this.frameCounter = 0;
            BdpPool.postMain(this.blankDetectDelay, this.frameMonitorRunnable);
        } else {
            BdpPool.cancelRunnable(this.frameMonitorRunnable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppCardPagerView(Context context, String appId) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        this.cardId = -1;
        this.blankDetectDelay = 2000L;
        this.needFrameCount = 10;
        this.frameMonitorRunnable = new Runnable() { // from class: com.tt.miniapphost.cardhost.MiniAppCardPagerView$frameMonitorRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppCardPagerView miniAppCardPagerView = this.this$0;
                if (miniAppCardPagerView.frameCounter > miniAppCardPagerView.needFrameCount) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiniAppCardPagerView is blank, frameCounter: ");
                sb.append(this.this$0.frameCounter);
                BdpLogger.e(StringBuilderCache.release(sb), new Object[0]);
            }
        };
    }

    public static boolean com_tt_miniapphost_cardhost_MiniAppCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MiniAppCardPagerView miniAppCardPagerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(miniAppCardPagerView.com_tt_miniapphost_cardhost_MiniAppCardPagerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, miniAppCardPagerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.car59.MiniAppCardPagerView", "com_tt_miniapphost_cardhost_MiniAppCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void sendSurfaceCreate(Surface surface, int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("card_id", this.cardId);
        bundle.putParcelable("cast_surface", surface);
        bundle.putInt("mini_app_card_surface_width", i);
        bundle.putInt("mini_app_card_surface_height", i2);
        CardCommandHelper.INSTANCE.executeMethod("command_card_bind_surface", this.appId, bundle, this.canvasSetupCallback);
    }

    public final void sendSurfaceSizeChanged(Surface surface, int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("card_id", this.cardId);
        bundle.putParcelable("cast_surface", surface);
        bundle.putInt("mini_app_card_surface_width", i);
        bundle.putInt("mini_app_card_surface_height", i2);
        CardCommandHelper.INSTANCE.executeMethod("command_card_surface_change", this.appId, bundle, null);
    }

    public final void initView(int i, int i2, int i3, IpcBaseCallback<Bundle> setupCallback) {
        Intrinsics.checkNotNullParameter(setupCallback, "setupCallback");
        this.cardId = i;
        this.canvasSetupCallback = setupCallback;
        setClickable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(i2, i3));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        MiniAppTextureRenderView miniAppTextureRenderView = new MiniAppTextureRenderView(context);
        this.renderView = miniAppTextureRenderView;
        MiniAppTextureRenderView miniAppTextureRenderView2 = null;
        miniAppTextureRenderView.setLayerType(2, null);
        MiniAppTextureRenderView miniAppTextureRenderView3 = this.renderView;
        if (miniAppTextureRenderView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderView");
            miniAppTextureRenderView3 = null;
        }
        miniAppTextureRenderView3.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.tt.miniapphost.cardhost.MiniAppCardPagerView.initView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                MiniAppCardPagerView miniAppCardPagerView = MiniAppCardPagerView.this;
                miniAppCardPagerView.textureAvailable = false;
                miniAppCardPagerView.sendSurfaceDestroyed(miniAppCardPagerView.getSurface());
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                MiniAppCardPagerView miniAppCardPagerView = MiniAppCardPagerView.this;
                if (!miniAppCardPagerView.isFirstFrame) {
                    miniAppCardPagerView.isFirstFrame = true;
                }
                int i4 = miniAppCardPagerView.frameCounter;
                if (i4 < 100) {
                    miniAppCardPagerView.frameCounter = i4 + 1;
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                MiniAppCardPagerView miniAppCardPagerView = MiniAppCardPagerView.this;
                miniAppCardPagerView.renderWidth = i4;
                miniAppCardPagerView.renderHeight = i5;
                miniAppCardPagerView.sendSurfaceSizeChanged(miniAppCardPagerView.getSurface(), i4, i5);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r5, int r6, int r7) {
                /*
                    r4 = this;
                    java.lang.String r0 = "surfaceTexture"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    com.tt.miniapphost.cardhost.MiniAppCardPagerView r0 = com.tt.miniapphost.cardhost.MiniAppCardPagerView.this
                    android.view.Surface r0 = r0.getSurface()
                    r3 = 0
                    java.lang.String r2 = "renderView"
                    if (r0 == 0) goto L3a
                    com.tt.miniapphost.cardhost.MiniAppCardPagerView r0 = com.tt.miniapphost.cardhost.MiniAppCardPagerView.this
                    com.tt.miniapphost.cardhost.MiniAppTextureRenderView r0 = r0.renderView
                    if (r0 != 0) goto L1a
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r0 = r3
                L1a:
                    android.view.Surface r0 = r0.getSurface()
                    if (r0 == 0) goto L52
                    com.tt.miniapphost.cardhost.MiniAppCardPagerView r0 = com.tt.miniapphost.cardhost.MiniAppCardPagerView.this
                    com.tt.miniapphost.cardhost.MiniAppTextureRenderView r0 = r0.renderView
                    if (r0 != 0) goto L2a
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r0 = r3
                L2a:
                    android.view.Surface r1 = r0.getSurface()
                    com.tt.miniapphost.cardhost.MiniAppCardPagerView r0 = com.tt.miniapphost.cardhost.MiniAppCardPagerView.this
                    android.view.Surface r0 = r0.getSurface()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L52
                L3a:
                    com.tt.miniapphost.cardhost.MiniAppCardPagerView r1 = com.tt.miniapphost.cardhost.MiniAppCardPagerView.this
                    com.tt.miniapphost.cardhost.MiniAppTextureRenderView r0 = r1.renderView
                    if (r0 != 0) goto L5c
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                L43:
                    android.view.Surface r0 = r3.getSurface()
                    r1.surface = r0
                    com.tt.miniapphost.cardhost.MiniAppCardPagerView r1 = com.tt.miniapphost.cardhost.MiniAppCardPagerView.this
                    android.view.Surface r0 = r1.getSurface()
                    r1.sendSurfaceCreate(r0, r6, r7)
                L52:
                    com.tt.miniapphost.cardhost.MiniAppCardPagerView r1 = com.tt.miniapphost.cardhost.MiniAppCardPagerView.this
                    r0 = 1
                    r1.textureAvailable = r0
                    r1.renderWidth = r6
                    r1.renderHeight = r7
                    return
                L5c:
                    r3 = r0
                    goto L43
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.cardhost.MiniAppCardPagerView.AnonymousClass1.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
            }
        });
        MiniAppTextureRenderView miniAppTextureRenderView4 = this.renderView;
        if (miniAppTextureRenderView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderView");
        } else {
            miniAppTextureRenderView2 = miniAppTextureRenderView4;
        }
        addView(miniAppTextureRenderView2, 0, new FrameLayout.LayoutParams(-1, -1));
    }
}
