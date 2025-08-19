package com.bytedance.minigame.directplay;

import X.C0J5K;
import X.C0JNS;
import X.C484670Iso;
import X.InterfaceC484260Is9;
import android.app.Application;
import android.os.Bundle;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.minigame.nativegame.UnityNativeEngine;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.directplay.FeedMiniGameEngineService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.ss.android.ugc.aweme.R;
import com.unity3d.player.UnityPlayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FeedUnityEngineService implements InterfaceC484260Is9 {
    public final String TAG;
    public final C484670Iso context;
    public boolean isNative;

    public final C484670Iso getContext() {
        return this.context;
    }

    @Override // X.InterfaceC484260Is9
    public void notifyEnterFromFeedDirectPlay() {
        ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).notifyEnterFromFeedDirectPlay();
    }

    @Override // X.InterfaceC484260Is9
    public void notifyExitToFeedFeedDirectPlay() {
        ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).notifyExitToFeedFeedDirectPlay();
    }

    @Override // X.InterfaceC484260Is9
    public void realShowGame() {
        BdpLogger.i(this.TAG, "realShowGame ");
        if (!this.isNative) {
            ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).realShowGame();
        }
    }

    @Override // X.InterfaceC484260Is9
    public void startLaunch() {
        BdpLogger.i(this.TAG, "startLaunch");
        ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).startLaunch();
    }

    @Override // X.InterfaceC484260Is9
    public void preBootGame() {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preBootGame isWebGLGame-->");
        sb.append(this.isNative);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (!this.isNative) {
            ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).preBootGame();
        }
    }

    @Override // X.InterfaceC484260Is9
    public void unbindSurface() {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbindSurface isWebGLGame-->");
        sb.append(this.isNative);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (this.isNative) {
            UnityNativeEngine.INSTANCE.unbindSurface();
        } else {
            ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).unbindSurface();
        }
    }

    @Override // X.InterfaceC484260Is9
    public SurfaceView getGameSurfaceView() {
        SurfaceView surfaceView;
        if (this.isNative) {
            try {
                UnityPlayer unityPlayer = UnityNativeEngine.INSTANCE.getUnityPlayer();
                if (unityPlayer != null) {
                    surfaceView = (SurfaceView) unityPlayer.findViewById(R.id.unitySurfaceView);
                } else {
                    surfaceView = null;
                }
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get Unity mGLView-->");
                sb.append(surfaceView);
                BdpLogger.d(str, StringBuilderCache.release(sb));
                return surfaceView;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.dir.fee259", "ggasurv", "java/lang/Exception", ProfileManager.VERSION);
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get Unity mGLView exception-->");
                sb2.append(e.getMessage());
                sb2.append('}');
                BdpLogger.d(str2, StringBuilderCache.release(sb2));
                return null;
            }
        }
        return ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).getGameSurfaceView();
    }

    @Override // X.InterfaceC484260Is9
    public void setMetaReady() {
        this.isNative = ((IUnityGameManagerService) this.context.getService(IUnityGameManagerService.class)).isNativeGame();
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUnityEngine ");
        sb.append(this.isNative);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        MiniGameEventBridge miniGameEventBridge = MiniGameEventBridge.INSTANCE;
        String appId = this.context.e.getAppId();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_native_game", this.isNative);
        miniGameEventBridge.dispatchEvent(appId, "on_set_unity_game_type", bundle);
    }

    public FeedUnityEngineService(C484670Iso context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.TAG = "FeedUnityEngineService";
    }

    @Override // X.InterfaceC484260Is9
    public void changeEngineState(boolean z) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeEngineState ");
        sb.append(z);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (this.isNative) {
            if (z) {
                UnityNativeEngine.INSTANCE.resume(this.context);
                return;
            } else {
                UnityNativeEngine.INSTANCE.pause();
                return;
            }
        }
        ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).changeEngineState(z);
    }

    @Override // X.InterfaceC484260Is9
    public void muteAudio(boolean z) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteAudio ");
        sb.append(z);
        sb.append(" isWebGLGame-->");
        sb.append(this.isNative);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (this.isNative) {
            UnityNativeEngine.INSTANCE.muteAudio(z);
        } else {
            ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).muteAudio(z);
        }
    }

    @Override // X.InterfaceC484260Is9
    public void onCreateContainerActivity(boolean z) {
        ViewParent parent;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateContainerActivity isWebGLGame-->");
        sb.append(this.isNative);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (this.isNative) {
            if (z) {
                return;
            }
            C0J5K rootLayout = ((MiniGameViewService) this.context.getService(MiniGameViewService.class)).getMiniGameView().getRootLayout();
            UnityNativeEngine unityNativeEngine = UnityNativeEngine.INSTANCE;
            Application application = this.context.a;
            Intrinsics.checkNotNullExpressionValue(application, "context.applicationContext");
            Application application2 = this.context.a;
            Intrinsics.checkNotNullExpressionValue(application2, "context.applicationContext");
            if (unityNativeEngine.initUnityPlayer(application, application2).isSuccess()) {
                View unityPlayer = unityNativeEngine.getUnityPlayer();
                FragmentActivity currentActivity = this.context.getCurrentActivity();
                if (currentActivity != null) {
                    ReflectUtil.setFieldOrThrow(unityPlayer, "mContext", currentActivity);
                    C0JNS.LIZ = currentActivity;
                }
                if (unityPlayer != null && (parent = unityPlayer.getParent()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, unityPlayer);
                }
                if (rootLayout != null) {
                    rootLayout.addView(unityPlayer, 0);
                }
                Intrinsics.checkNotNull(unityPlayer);
                unityPlayer.requestFocus();
                unityNativeEngine.muteAudio(false);
                ((TitleBarService) this.context.getService(TitleBarService.class)).setRestartMenuVisibility(false);
                return;
            }
            return;
        }
        ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).onCreateContainerActivity(z);
    }

    @Override // X.InterfaceC484260Is9
    public void bindSurface(Surface surface, Integer num, Integer num2, Integer num3, Integer num4) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindSurface isWebGLGame-->");
        sb.append(this.isNative);
        int iIntValue4 = 0;
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (this.isNative) {
            UnityNativeEngine unityNativeEngine = UnityNativeEngine.INSTANCE;
            Intrinsics.checkNotNull(surface);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = 0;
            }
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            }
            unityNativeEngine.bindSurface(surface, iIntValue, iIntValue2, iIntValue3, iIntValue4);
            return;
        }
        ((FeedMiniGameEngineService) this.context.getService(FeedMiniGameEngineService.class)).bindSurface(surface, num, num2, num3, num4);
    }
}
