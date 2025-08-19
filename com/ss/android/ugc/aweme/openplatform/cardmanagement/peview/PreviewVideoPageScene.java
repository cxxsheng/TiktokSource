package com.ss.android.ugc.aweme.openplatform.cardmanagement.peview;

import X.AbstractC2201941Azt;
import X.C05YL;
import X.C0BOG;
import X.C1EJJ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.peview.PreviewVideoPageScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PreviewVideoPageScene extends AbstractC2201941Azt implements C1EJJ {
    public final C0BOG a;
    public final String b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public TTVideoEngine f;
    public boolean g;
    public boolean h;
    public Activity i;
    public C05YL j;
    public FrameLayout k;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        TTVideoEngine tTVideoEngine = this.f;
        if (tTVideoEngine != null) {
            tTVideoEngine.release();
        }
    }

    @Override // X.C1EJJ
    public final void LJIIL() {
        TTVideoEngine tTVideoEngine = this.f;
        if (tTVideoEngine == null) {
            return;
        }
        TTVideoEngine tTVideoEngine2 = null;
        if (tTVideoEngine.getPlaybackState() == 2) {
            TTVideoEngine tTVideoEngine3 = this.f;
            if (tTVideoEngine3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            } else {
                tTVideoEngine2 = tTVideoEngine3;
            }
            tTVideoEngine2.play();
        }
    }

    @Override // X.C1EJJ
    public final void LJIJI() {
        TTVideoEngine tTVideoEngine = this.f;
        if (tTVideoEngine == null) {
            return;
        }
        TTVideoEngine tTVideoEngine2 = null;
        if (tTVideoEngine.getPlaybackState() == 1) {
            TTVideoEngine tTVideoEngine3 = this.f;
            if (tTVideoEngine3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            } else {
                tTVideoEngine2 = tTVideoEngine3;
            }
            tTVideoEngine2.pause();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        if (getUserVisibleHint() && this.g) {
            TTVideoEngine tTVideoEngine = this.f;
            if (tTVideoEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                tTVideoEngine = null;
            }
            tTVideoEngine.pause();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint() && this.g) {
            TTVideoEngine tTVideoEngine = this.f;
            if (tTVideoEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                tTVideoEngine = null;
            }
            tTVideoEngine.play();
        }
    }

    public PreviewVideoPageScene(C0BOG openVideo) {
        Intrinsics.checkNotNullParameter(openVideo, "openVideo");
        this.a = openVideo;
        this.b = "preview";
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 601));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 350));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 602));
    }

    @Override // X.AbstractC2201941Azt
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        TTVideoEngine tTVideoEngine = this.f;
        if (tTVideoEngine != null) {
            if (this.g) {
                if (z) {
                    tTVideoEngine.play();
                    return;
                }
                tTVideoEngine.pause();
                TTVideoEngine tTVideoEngine2 = this.f;
                if (tTVideoEngine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                    tTVideoEngine2 = null;
                }
                tTVideoEngine2.seekTo(0, null);
                return;
            }
            if (this.h || !z) {
                return;
            }
            tTVideoEngine.play();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        String str;
        List<String> listLIZIZ;
        String str2;
        super.onActivityCreated(bundle);
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        this.i = activityRequireActivity;
        List<String> listLIZIZ2 = this.a.LIZIZ();
        if (listLIZIZ2 != null && !listLIZIZ2.isEmpty() && (listLIZIZ = this.a.LIZIZ()) != null && (str2 = (String) CollectionsKt___CollectionsKt.first((List) listLIZIZ)) != null) {
            FrescoHelper.bindImage((SimpleDraweeView) this.e.getValue(), str2);
            ((ImageView) this.e.getValue()).setVisibility(0);
        }
        HashMap map = new HashMap();
        map.put("enable_looper", Boolean.TRUE);
        TTVideoEngine tTVideoEngine = new TTVideoEngine(requireActivity().getApplicationContext(), 0, map);
        this.f = tTVideoEngine;
        tTVideoEngine.setSurfaceHolder(((SurfaceView) this.c.getValue()).getHolder());
        TTVideoEngine tTVideoEngine2 = this.f;
        TTVideoEngine tTVideoEngine3 = null;
        if (tTVideoEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            tTVideoEngine2 = null;
        }
        tTVideoEngine2.setLooping(true);
        TTVideoEngine tTVideoEngine4 = this.f;
        if (tTVideoEngine4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            tTVideoEngine4 = null;
        }
        tTVideoEngine4.setSubTag(this.b);
        TTVideoEngine tTVideoEngine5 = this.f;
        if (tTVideoEngine5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            tTVideoEngine5 = null;
        }
        tTVideoEngine5.setIntOption(7, 1);
        List<String> listLJ = this.a.LJ();
        if (listLJ == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJ)) == null) {
            str = "";
        }
        TTVideoEngine tTVideoEngine6 = this.f;
        if (tTVideoEngine6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            tTVideoEngine6 = null;
        }
        tTVideoEngine6.setDirectURL(str);
        TTVideoEngine tTVideoEngine7 = this.f;
        if (tTVideoEngine7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
        } else {
            tTVideoEngine3 = tTVideoEngine7;
        }
        tTVideoEngine3.setListener(new VideoEngineListener() { // from class: X.1AZc
            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onBufferingUpdate(TTVideoEngine tTVideoEngine8, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onCompletion(TTVideoEngine tTVideoEngine8) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine8) {
                VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine8);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine8, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onPrepare(TTVideoEngine tTVideoEngine8) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine8) {
                VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine8);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine8, VideoSurface videoSurface, Surface surface) {
                return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine8, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onStreamChanged(TTVideoEngine tTVideoEngine8, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine8) {
                VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine8);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine8, int i, int i2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onVideoStatusException(int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onError(Error error) {
                this.a.getClass();
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onRenderStart(TTVideoEngine tTVideoEngine8) {
                ((ImageView) this.a.e.getValue()).setVisibility(8);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onPrepared(TTVideoEngine tTVideoEngine8) {
                ((View) this.a.d.getValue()).setVisibility(8);
                PreviewVideoPageScene previewVideoPageScene = this.a;
                previewVideoPageScene.g = true;
                Activity activity = null;
                if (!previewVideoPageScene.getUserVisibleHint()) {
                    TTVideoEngine tTVideoEngine9 = this.a.f;
                    if (tTVideoEngine9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                        tTVideoEngine9 = null;
                    }
                    tTVideoEngine9.pause();
                }
                PreviewVideoPageScene previewVideoPageScene2 = this.a;
                TTVideoEngine tTVideoEngine10 = previewVideoPageScene2.f;
                if (tTVideoEngine10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                    tTVideoEngine10 = null;
                }
                int videoWidth = tTVideoEngine10.getVideoWidth();
                TTVideoEngine tTVideoEngine11 = this.a.f;
                if (tTVideoEngine11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                    tTVideoEngine11 = null;
                }
                int videoHeight = tTVideoEngine11.getVideoHeight();
                if (videoWidth > 0 && videoHeight > 0) {
                    Activity activity2 = previewVideoPageScene2.i;
                    if (activity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        activity2 = null;
                    }
                    if (!activity2.isFinishing()) {
                        if (previewVideoPageScene2.i == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        }
                        Activity activity3 = previewVideoPageScene2.i;
                        if (activity3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                            activity3 = null;
                        }
                        int screenHeight = UIUtils.getScreenHeight(activity3);
                        Activity activity4 = previewVideoPageScene2.i;
                        if (activity4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                            activity4 = null;
                        }
                        int screenWidth = UIUtils.getScreenWidth(activity4);
                        Activity activity5 = previewVideoPageScene2.i;
                        if (activity5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        } else {
                            activity = activity5;
                        }
                        float screenWidth2 = UIUtils.getScreenWidth(activity);
                        float f = videoHeight;
                        float f2 = videoWidth;
                        float f3 = (screenWidth2 * f) / f2;
                        float f4 = screenHeight;
                        if (f3 >= f4) {
                            screenWidth = (int) ((f4 * f2) / f);
                        } else {
                            screenHeight = (int) f3;
                        }
                        UIUtils.updateLayout((View) previewVideoPageScene2.c.getValue(), screenWidth, screenHeight);
                    }
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onLoadStateChanged(TTVideoEngine tTVideoEngine8, int i) {
                if (i != 1) {
                    if (i == 2) {
                        ((DmtStatusView) this.a.d.getValue()).showLoading();
                        return;
                    }
                    return;
                }
                ((View) this.a.d.getValue()).setVisibility(8);
            }
        });
        ((SurfaceView) this.c.getValue()).setVisibility(0);
        SurfaceHolder holder = ((SurfaceView) this.c.getValue()).getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.1AZd
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder2) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    PreviewVideoPageScene previewVideoPageScene = this.a;
                    if (previewVideoPageScene.f != null && previewVideoPageScene.getUserVisibleHint()) {
                        PreviewVideoPageScene previewVideoPageScene2 = this.a;
                        previewVideoPageScene2.h = true;
                        TTVideoEngine tTVideoEngine8 = previewVideoPageScene2.f;
                        if (tTVideoEngine8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                            tTVideoEngine8 = null;
                        }
                        tTVideoEngine8.play();
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
        ((DmtStatusView) this.d.getValue()).showLoading();
        FrameLayout frameLayout = (FrameLayout) requireViewById(R.id.ulq);
        this.k = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 3292));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d274e, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
