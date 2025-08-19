package com.tt.miniapp.component.nativeview.liveplayer.scheme.embed;

import X.C0XNL;
import X.C1CCK;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmbedLivePlayer extends CommonLivePlayer {
    public static final Companion Companion = new Companion();
    public int mLivePlayerHeight;
    public int mLivePlayerWidth;
    public int mSurfaceHeight;
    public SurfaceTexture mSurfaceTexture;
    public int mSurfaceWidth;
    public IBdpTTWebComponentPluginManager pluginManager;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_component_nativeview_liveplayer_scheme_embed_EmbedLivePlayer__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer, com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_liveplayer_scheme_embed_EmbedLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer
    public PluginLivePlayerController createLivePlayerController() {
        return new EmbedLivePlayerController(getMMiniAppContext(), this);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer
    public String getLivePlayerId() {
        String str = getMModel().livePlayerId;
        Intrinsics.checkNotNullExpressionValue(str, "mModel.livePlayerId");
        return str;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer
    public void onViewResume() {
        super.onViewResume();
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            getMLivePlayerController().onSurfaceTextureAvailable(surfaceTexture, this.mSurfaceWidth, this.mSurfaceHeight);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer
    public void initView() {
        IBdpTTWebComponentPluginManager pluginManager;
        BaseWebView webView;
        super.initView();
        WebViewManager.IRender webViewRuntime = getMComponent().getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
            pluginManager = webView.getPluginManager();
        } else {
            pluginManager = null;
        }
        this.pluginManager = pluginManager;
        if (pluginManager != null) {
            String str = getMModel().livePlayerId;
            Intrinsics.checkNotNullExpressionValue(str, "mModel.livePlayerId");
            pluginManager.LJFF(str, new C1CCK() { // from class: com.tt.miniapp.component.nativeview.liveplayer.scheme.embed.EmbedLivePlayer.initView.1
                @Override // X.C1CCK
                public boolean onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return false;
                }

                @Override // X.C1CCK
                public void onSurfaceDestroyed() {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("EmbedLivePlayer", "onSurfaceDestroyed");
                    }
                    EmbedLivePlayer embedLivePlayer = EmbedLivePlayer.this;
                    SurfaceTexture surfaceTexture = embedLivePlayer.mSurfaceTexture;
                    if (surfaceTexture != null) {
                        embedLivePlayer.getMLivePlayerController().onSurfaceTextureDestroyed(surfaceTexture);
                    }
                    EmbedLivePlayer.this.mSurfaceTexture = null;
                }

                @Override // X.C1CCK
                public void onBindSurface(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) {
                    Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                    Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("EmbedLivePlayer", "onBindSurface");
                    }
                    EmbedLivePlayer embedLivePlayer = EmbedLivePlayer.this;
                    if (embedLivePlayer.mSurfaceTexture == null) {
                        embedLivePlayer.getMLivePlayerController().onSurfaceTextureAvailable(surfaceTexture, 0, 0);
                    }
                    EmbedLivePlayer embedLivePlayer2 = EmbedLivePlayer.this;
                    embedLivePlayer2.mSurfaceTexture = surfaceTexture;
                    embedLivePlayer2.applyFitType();
                }

                @Override // X.C1CCK
                public void onSurfaceSizeChanged(int i, int i2, int i3, int i4) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("EmbedLivePlayer", "onSurfaceSizeChanged");
                    }
                    if (EmbedLivePlayer.this.checkAndUpdateSize(i3, i4)) {
                        EmbedLivePlayer embedLivePlayer = EmbedLivePlayer.this;
                        if (embedLivePlayer.mSurfaceTexture != null) {
                            embedLivePlayer.applyFitType();
                            PluginLivePlayerController mLivePlayerController = EmbedLivePlayer.this.getMLivePlayerController();
                            SurfaceTexture surfaceTexture = EmbedLivePlayer.this.mSurfaceTexture;
                            Intrinsics.checkNotNull(surfaceTexture);
                            mLivePlayerController.onSurfaceTextureSizeChanged(surfaceTexture, i3, i4);
                        }
                    }
                }
            }, null);
        }
        IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager = this.pluginManager;
        if (iBdpTTWebComponentPluginManager != null) {
            String str2 = getMModel().livePlayerControlId;
            Intrinsics.checkNotNullExpressionValue(str2, "mModel.livePlayerControlId");
            iBdpTTWebComponentPluginManager.LJ(str2, getMLivePlayerController().getPluginMainContainer(), null);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer
    public void onViewDestroy() {
        BaseWebView webView;
        IBdpTTWebComponentPluginManager pluginManager;
        WebViewManager.IRender webViewRuntime = getMComponent().getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null && (pluginManager = webView.getPluginManager()) != null) {
            String str = getMModel().livePlayerId;
            Intrinsics.checkNotNullExpressionValue(str, "mModel.livePlayerId");
            pluginManager.unbindSurfaceView(str);
            String str2 = getMModel().livePlayerControlId;
            Intrinsics.checkNotNullExpressionValue(str2, "mModel.livePlayerControlId");
            pluginManager.unbindComponent(str2, getMLivePlayerController().getPluginMainContainer());
        }
        this.mSurfaceTexture = null;
        super.onViewDestroy();
    }

    public final void applyFitType() {
        boolean z;
        IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager = this.pluginManager;
        float f = this.mSurfaceWidth;
        float f2 = this.mSurfaceHeight;
        float f3 = this.mLivePlayerWidth;
        float f4 = this.mLivePlayerHeight;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyFitType viewWidth:");
        sb.append(f);
        sb.append(" viewHeight:");
        sb.append(f2);
        sb.append(" videoWidth:");
        sb.append(f3);
        sb.append(" videoHeight:");
        sb.append(f4);
        sb.append(" recentVideoModelWrap:");
        sb.append(getMModel().livePlayerId);
        sb.append(" pluginManager:");
        if (iBdpTTWebComponentPluginManager != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("EmbedLivePlayer", objArr);
        if (f != 0.0f && f2 != 0.0f && f3 != 0.0f && f4 != 0.0f && iBdpTTWebComponentPluginManager != null) {
            Matrix matrix = new Matrix();
            matrix.preTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
            matrix.preScale(f3 / f, f4 / f2);
            if (Intrinsics.areEqual(getMModel().orientation, "horizontal")) {
                float f5 = 2;
                matrix.postRotate(90.0f, f / f5, f2 / f5);
                f4 = f3;
                f3 = f4;
            }
            float f6 = f / f3;
            float f7 = f2 / f4;
            if (Intrinsics.areEqual(getMModel().objectFit, ITTLivePlayer.ObjectFit.FILLCROP.getValue())) {
                float fMax = Math.max(f6, f7);
                float f8 = 2;
                matrix.postScale(fMax, fMax, f / f8, f2 / f8);
            } else {
                float fMin = Math.min(f6, f7);
                float f9 = 2;
                matrix.postScale(fMin, fMin, f / f9, f2 / f9);
            }
            String str = getMModel().livePlayerId;
            Intrinsics.checkNotNullExpressionValue(str, "mModel.livePlayerId");
            iBdpTTWebComponentPluginManager.setTransformMatrix(str, matrix);
        }
    }

    public final void onVideoSizeChanged(int i, int i2) {
        this.mLivePlayerWidth = i;
        this.mLivePlayerHeight = i2;
        applyFitType();
    }

    public static boolean com_tt_miniapp_component_nativeview_liveplayer_scheme_embed_EmbedLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(EmbedLivePlayer embedLivePlayer, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(embedLivePlayer.com_tt_miniapp_component_nativeview_liveplayer_scheme_embed_EmbedLivePlayer__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, embedLivePlayer);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.sch6.emb.EmbedLivePlayer", "com_tt_miniapp_component_nativeview_liveplayer_scheme_embed_EmbedLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final synchronized boolean checkAndUpdateSize(int i, int i2) {
        if (i == this.mSurfaceWidth && i2 == this.mSurfaceHeight) {
            return false;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(", height: ");
            sb.append(i2);
            BdpLogger.d("EmbedLivePlayer", StringBuilderCache.release(sb));
        }
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbedLivePlayer(AbsoluteLayout parent, LivePlayerComponent component, LivePlayerModel model) {
        super(parent, component, model);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(model, "model");
    }
}
