package com.ss.android.ugc.aweme.shortvideo.dylite.data;

import X.C01BL;
import X.C1795710wik;
import X.C1795720wil;
import X.C2301981Ewr;
import X.InterfaceC2307741FEr;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import java.util.Locale;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DyliteGoldGuideDialog extends AlertDialog implements ByteXGenericLifecycleObserver {
    public static final C2301981Ewr Companion = new Object() { // from class: X.1Ewr
    };
    public final String enterType;
    public boolean forceSkip;
    public final Video guideVideoInfo;
    public RemoteImageView imageCover;
    public boolean isPlayComplete;
    public final LifecycleOwner lifecycleOwner;
    public LineProgressBar loadingBar;
    public View loadingView;
    public boolean pausedInBackground;
    public long startPlayTime;
    public SurfaceView surfaceView;
    public final C1795720wil videoEngineListener;
    public ImageView videoFailImg;
    public InterfaceC2307741FEr videoPlayer;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResumed();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPaused();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroyed();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResumed() {
        InterfaceC2307741FEr interfaceC2307741FEr = this.videoPlayer;
        if (interfaceC2307741FEr != null) {
            interfaceC2307741FEr.resume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyed() {
        InterfaceC2307741FEr interfaceC2307741FEr = this.videoPlayer;
        if (interfaceC2307741FEr != null) {
            interfaceC2307741FEr.release();
        }
        this.pausedInBackground = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPaused() {
        InterfaceC2307741FEr interfaceC2307741FEr = this.videoPlayer;
        if (interfaceC2307741FEr != null) {
            interfaceC2307741FEr.pause();
        }
        this.pausedInBackground = true;
    }

    private final boolean deviceCompat() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        Intrinsics.checkNotNullExpressionValue(MODEL.toLowerCase(locale), "toLowerCase(...)");
        return !C01BL.LIZ(r1);
    }

    public final void onPlayComplete() {
        if (!this.isPlayComplete) {
            CreativeMonitorExperiment.LJII("tips_play_finish", new ALambdaS934S0100000_50(this, 201));
        }
        this.isPlayComplete = true;
    }

    public final void onPlayFail() {
        ImageView imageView = this.videoFailImg;
        RemoteImageView remoteImageView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoFailImg");
            imageView = null;
        }
        imageView.setVisibility(0);
        RemoteImageView remoteImageView2 = this.imageCover;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageCover");
        } else {
            remoteImageView = remoteImageView2;
        }
        remoteImageView.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        InterfaceC2307741FEr interfaceC2307741FEr = this.videoPlayer;
        if (interfaceC2307741FEr != null) {
            interfaceC2307741FEr.release();
        }
        CreativeMonitorExperiment.LJII("tips_close", new ALambdaS934S0100000_50(this, 203));
    }

    public final void onRenderFirstFrame() {
        CreativeMonitorExperiment.LJII("tips_play", new ALambdaS934S0100000_50(this, 202));
        ImageView imageView = this.videoFailImg;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoFailImg");
            imageView = null;
        }
        imageView.setVisibility(8);
        RemoteImageView remoteImageView = this.imageCover;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageCover");
            remoteImageView = null;
        }
        remoteImageView.setVisibility(8);
        View view2 = this.loadingView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        this.startPlayTime = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r6) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.dylite.data.DyliteGoldGuideDialog.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wil] */
    public DyliteGoldGuideDialog(Context ctx, Video guideVideoInfo, String enterType, LifecycleOwner lifecycleOwner) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(guideVideoInfo, "guideVideoInfo");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.guideVideoInfo = guideVideoInfo;
        this.enterType = enterType;
        this.lifecycleOwner = lifecycleOwner;
        this.videoEngineListener = new C1795710wik() { // from class: X.0wil
            @Override // X.C1795710wik, com.ss.ttvideoengine.VideoEngineListener
            public final void onCompletion(TTVideoEngine tTVideoEngine) {
                this.a.onPlayComplete();
            }

            @Override // X.C1795710wik, com.ss.ttvideoengine.VideoEngineListener
            public final void onError(Error error) {
                super.onError(error);
                this.a.onPlayFail();
            }

            @Override // X.C1795710wik, com.ss.ttvideoengine.VideoEngineListener
            public void onRenderStart(TTVideoEngine tTVideoEngine) {
                super.onRenderStart(tTVideoEngine);
                this.a.onRenderFirstFrame();
            }

            @Override // X.C1795710wik, com.ss.ttvideoengine.VideoEngineListener
            public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                super.onPlaybackStateChanged(tTVideoEngine, i);
                if (i == 3) {
                    this.a.onPlayFail();
                }
            }
        };
    }
}
