package com.ss.android.ugc.aweme.commercialize.xigua.xgvideo;

import X.C0XNL;
import X.C21576619Pl;
import X.C21576719Pm;
import X.C21576819Pn;
import X.InterfaceC21576319Pi;
import X.InterfaceC21576419Pj;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.xigua.xgvideo.LynxXGVideoView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.datasource.SimplePlayUrlConstructor;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.utils.Error;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class LynxXGVideoView extends RelativeLayout implements InterfaceC21576319Pi, WeakHandler.IHandler, ByteXGenericLifecycleObserver {
    public boolean A;
    public String B;
    public boolean C;
    public final C21576719Pm D;
    public final C21576619Pl E;
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;
    public String f;
    public String g;
    public boolean h;
    public float[] i;
    public ReadableMapWrapper j;
    public ReadableMapWrapper k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9218m;
    public boolean n;
    public Function3<? super String, ? super Map<String, ? extends Object>, ? super InterfaceC21576319Pi, Unit> o;
    public final WeakHandler p;
    public long q;
    public final Lazy r;
    public VideoContext s;

    /* renamed from: t, reason: collision with root package name */
    public PlaySettings f9219t;
    public final Lifecycle u;
    public boolean v;
    public RemoteImageView w;
    public ImageView x;
    public View y;
    public ValueAnimator z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onHostResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPause(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        }
    }

    public void setOnVideoPlayCallback(InterfaceC21576419Pj videoPlayAction) {
        Intrinsics.checkNotNullParameter(videoPlayAction, "videoPlayAction");
    }

    public void setPosition(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
    }

    public final SimpleMediaView getMSimpleMediaView() {
        return (SimpleMediaView) this.r.getValue();
    }

    public PlayEntity getPlayEntity() {
        return getMSimpleMediaView().getPlayEntity();
    }

    public int getProgress() {
        return getMSimpleMediaView().getCurrentPosition();
    }

    public final boolean LIZIZ() {
        boolean z = true;
        if (this.b.length() == 0 && this.a.length() == 0) {
            if (Logger.debug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getContext(), "播放链接异常", 1));
            }
            z = false;
        }
        if (this.C) {
            return false;
        }
        return z;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        this.C = true;
        Lifecycle lifecycle = this.u;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
        getMSimpleMediaView().release();
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        getMSimpleMediaView().unregisterVideoPlayListener(this.D);
        QmiHandler.removeCallbacksAndMessages2(this.p, null);
    }

    public final void LIZJ() {
        QmiHandler.removeMessages2(this.p, 1);
        ValueAnimator valueAnimator = this.z;
        if ((valueAnimator == null || !valueAnimator.isRunning()) && UIUtils.isViewVisible(this.w) && UIUtils.isViewVisible(this.x)) {
            UIUtils.setViewVisibility(this.x, 8);
            if (this.z == null) {
                this.z = ValueAnimator.ofFloat(1.0f, 0.0f);
            }
            ValueAnimator valueAnimator2 = this.z;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(200L);
                valueAnimator2.setInterpolator(new LinearInterpolator());
                valueAnimator2.addUpdateListener(new AUListenerS213S0100000_29(this, 49));
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.19Pk
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJFF(false);
                    }
                });
                valueAnimator2.start();
            }
        }
    }

    public void setStateChangeReporter(Function3<? super String, ? super Map<String, ? extends Object>, ? super InterfaceC21576319Pi, Unit> function3) {
        this.o = function3;
    }

    public void setBorderRadius(float[] fArr) {
        this.i = fArr;
        invalidate();
    }

    public final boolean LIZLLL(PlayEntity playEntity) {
        VideoContext videoContext = this.s;
        if (videoContext != null && videoContext.isCurrentView(getMSimpleMediaView()) && Intrinsics.areEqual(playEntity, getMSimpleMediaView().getPlayEntity())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 1) {
            LIZJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHostPause(LifecycleOwner source) {
        Intrinsics.checkNotNullParameter(source, "source");
        SimpleMediaView mSimpleMediaView = getMSimpleMediaView();
        VideoContext videoContext = this.s;
        if (videoContext != null && videoContext.isPlaying()) {
            mSimpleMediaView.pause();
            this.v = true;
        }
    }

    public void setBizCustomMap(ReadableMapWrapper bizCustomMap) {
        Intrinsics.checkNotNullParameter(bizCustomMap, "bizCustomMap");
        if (bizCustomMap.hasKey("log_pb")) {
            this.j = bizCustomMap.getMap("log_pb");
        }
        this.k = bizCustomMap;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onHostResume(LifecycleOwner source) {
        Intrinsics.checkNotNullParameter(source, "source");
        getMSimpleMediaView();
        VideoContext videoContext = this.s;
        if (videoContext != null && videoContext.isPaused() && this.v) {
            VideoContext videoContext2 = this.s;
            if (videoContext2 != null) {
                videoContext2.play();
            }
            this.v = false;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.xi.xgv.LynxXGVideoView", "com_ss_android_ugc_aweme_commercialize_xigua_xgvideo_LynxXGVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCustomPlayerMap(ReadableMapWrapper customPlayerMap) {
        Intrinsics.checkNotNullParameter(customPlayerMap, "customPlayerMap");
        if (customPlayerMap.hasKey("hide_player_control")) {
            customPlayerMap.getBoolean("hide_player_control");
        }
        if (customPlayerMap.hasKey("disable_auto_full_screen")) {
            this.l = customPlayerMap.getBoolean("disable_auto_full_screen");
        }
        if (customPlayerMap.hasKey("disable_pan_gesture_half_screen")) {
            this.f9218m = customPlayerMap.getBoolean("disable_pan_gesture_half_screen");
        }
    }

    public final void LJFF(boolean z) {
        int i;
        int i2;
        ValueAnimator valueAnimator;
        if (z) {
            ValueAnimator valueAnimator2 = this.z;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.z) != null) {
                valueAnimator.cancel();
            }
            RemoteImageView remoteImageView = this.w;
            if (remoteImageView != null) {
                remoteImageView.setAlpha(1.0f);
            }
        }
        RemoteImageView remoteImageView2 = this.w;
        int i3 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(remoteImageView2, i);
        ImageView imageView = this.x;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        UIUtils.setViewVisibility(imageView, i2);
        View view = this.y;
        if (z && this.h) {
            i3 = 0;
        }
        UIUtils.setViewVisibility(view, i3);
        LJ("onPosterShow", MapsKt__MapsKt.hashMapOf(TuplesKt.to("poster_show", Integer.valueOf(z ? 1 : 0))));
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float[] fArr = this.i;
        if (fArr != null) {
            canvas.save();
            Path path = new Path();
            path.addRoundRect(new RectF(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom()), fArr, Path.Direction.CW);
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    public void setBasicPlayInfoMap(ReadableMapWrapper basicPlayInfoMap) {
        long jLongValue;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(basicPlayInfoMap, "basicPlayInfoMap");
        String str = "";
        if (basicPlayInfoMap.hasKey("video_id")) {
            String string = basicPlayInfoMap.getString("video_id");
            if (string == null) {
                string = "";
            }
            this.b = string;
        }
        if (basicPlayInfoMap.hasKey("video_play_info")) {
            basicPlayInfoMap.getString("video_play_info");
        }
        if (basicPlayInfoMap.hasKey("play_auth_token")) {
            String string2 = basicPlayInfoMap.getString("play_auth_token");
            if (string2 == null) {
                string2 = "";
            }
            this.c = string2;
        }
        if (basicPlayInfoMap.hasKey("play_biz_token")) {
            String string3 = basicPlayInfoMap.getString("play_biz_token");
            if (string3 == null) {
                string3 = "";
            }
            this.d = string3;
        }
        if (basicPlayInfoMap.hasKey("play_url")) {
            String string4 = basicPlayInfoMap.getString("play_url");
            if (string4 != null) {
                str = string4;
            }
            this.a = str;
        }
        if (basicPlayInfoMap.hasKey("start_position")) {
            String string5 = basicPlayInfoMap.getString("start_position");
            if (string5 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string5)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            this.e = jLongValue;
        }
        this.n = true;
    }

    @Override // X.InterfaceC21576319Pi
    public final void LIZ(Bundle bundle) {
        VideoContext videoContext;
        if (!LIZIZ()) {
            return;
        }
        PlayEntity playEntity = new PlayEntity();
        playEntity.setId(hashCode());
        if (this.b.length() == 0) {
            playEntity.setVideoUrl(this.a);
        } else {
            playEntity.setVideoId(this.b);
        }
        playEntity.setTitle(this.f);
        Bundle bundle2 = playEntity.getBundle();
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.putString("video_title", this.f);
        playEntity.setBundle(bundle2);
        playEntity.setAuthorization(this.c);
        playEntity.setPtoken(this.d);
        playEntity.setRotateToFullScreenEnable(!this.l);
        playEntity.setPlaySettings(this.f9219t);
        long j = -1;
        if (bundle != null) {
            j = bundle.getLong("start_position", -1L);
        }
        if (j >= 0) {
            playEntity.setStartPosition(j);
        } else {
            long j2 = this.e;
            if (j2 > 0) {
                playEntity.setStartPosition(j2);
            }
        }
        playEntity.setPortrait(this.A);
        playEntity.setSubTag(this.B);
        VideoContext videoContext2 = this.s;
        if (videoContext2 != null && !videoContext2.isCurrentSource(playEntity) && (videoContext = this.s) != null) {
            videoContext.pause();
        }
        SimpleMediaView mSimpleMediaView = getMSimpleMediaView();
        mSimpleMediaView.registerVideoPlayListener(this.D);
        mSimpleMediaView.setAttachListener(this.E);
        mSimpleMediaView.setPlayEntity(playEntity);
        mSimpleMediaView.setEnablePortraitFullScreen(false);
        mSimpleMediaView.setTryToInterceptPlay(true);
        mSimpleMediaView.setPlayUrlConstructor(new SimplePlayUrlConstructor());
        this.q = System.currentTimeMillis();
        mSimpleMediaView.play();
    }

    public void setOtherInfoMap(ReadableMapWrapper otherInfoMap) {
        Intrinsics.checkNotNullParameter(otherInfoMap, "otherInfoMap");
        String str = "";
        if (otherInfoMap.hasKey(MiPushMessage.KEY_TITLE)) {
            String string = otherInfoMap.getString(MiPushMessage.KEY_TITLE);
            if (string == null) {
                string = "";
            }
            this.f = string;
        }
        if (otherInfoMap.hasKey("poster")) {
            String string2 = otherInfoMap.getString("poster");
            if (string2 != null) {
                str = string2;
            }
            this.g = str;
        }
        if (otherInfoMap.hasKey("auto_play")) {
            otherInfoMap.getBoolean("auto_play");
        }
        if (otherInfoMap.hasKey("show_bottom_shade")) {
            this.h = otherInfoMap.getBoolean("show_bottom_shade");
        }
        if (otherInfoMap.hasKey("auto_scroll_to_current_position")) {
            otherInfoMap.getBoolean("auto_scroll_to_current_position");
        }
        if (otherInfoMap.hasKey("is_portrait")) {
            this.A = otherInfoMap.getBoolean("is_portrait");
        }
        if (otherInfoMap.hasKey("sub_tag")) {
            String string3 = otherInfoMap.getString("sub_tag");
            if (!TextUtils.isEmpty(string3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xg_player_lynx_");
                sb.append(string3);
                this.B = StringBuilderCache.release(sb);
            }
        }
        this.n = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.19Pl] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.19Pm] */
    public LynxXGVideoView(Context context) {
        Object obj;
        LifecycleOwner lifecycleOwner;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.f = "";
        this.g = "";
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LynxXGVideoView_<init>_mHandler");
        this.p = weakHandler;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(context, 270));
        Lifecycle lifecycle = null;
        if (context instanceof ContextWrapper) {
            obj = (ContextWrapper) context;
        } else {
            obj = null;
        }
        if ((obj instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) obj) != null) {
            lifecycle = lifecycleOwner.getLifecycle();
        }
        this.u = lifecycle;
        this.B = "xg_player_lynx";
        this.D = new IVideoPlayListener.Stub() { // from class: X.19Pm
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoPlayListener
            public final boolean onExecCommand(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoLayerCommand iVideoLayerCommand) {
                return false;
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onEngineInitPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onEngineInitPlay(videoStateInquirer, playEntity);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                if (this.a.LIZLLL(playEntity)) {
                    this.a.LJ("onPause", new HashMap());
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPreRelease(videoStateInquirer, playEntity);
                if (Intrinsics.areEqual(playEntity, this.a.getMSimpleMediaView().getPlayEntity())) {
                    this.a.getMSimpleMediaView().isPlayCompleted();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoReleased(videoStateInquirer, playEntity);
                if (Intrinsics.areEqual(playEntity, this.a.getMSimpleMediaView().getPlayEntity())) {
                    this.a.LJFF(true);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                LynxXGVideoView lynxXGVideoView;
                VideoContext videoContext;
                if (this.a.LIZLLL(playEntity) && (videoContext = (lynxXGVideoView = this.a).s) != null) {
                    videoContext.setRotateEnabled(!lynxXGVideoView.l);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onRenderStart(videoStateInquirer, playEntity);
                if (this.a.LIZLLL(playEntity)) {
                    this.a.getClass();
                    LynxXGVideoView lynxXGVideoView = this.a;
                    System.currentTimeMillis();
                    lynxXGVideoView.getClass();
                    this.a.LIZJ();
                    this.a.LJ("onFirstFrame", new HashMap());
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                VideoContext videoContext;
                super.onVideoCompleted(videoStateInquirer, playEntity);
                if (this.a.LIZLLL(playEntity)) {
                    this.a.LJ("onCompleted", MapsKt__MapsKt.hashMapOf(TuplesKt.to("play_finish", Boolean.TRUE)));
                    if (!this.a.getMSimpleMediaView().isLoop() && (videoContext = this.a.s) != null) {
                        videoContext.setRotateEnabled(false);
                    }
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPlay(videoStateInquirer, playEntity);
                if (this.a.LIZLLL(playEntity)) {
                    this.a.LJ("onPlay", new HashMap());
                    VideoContext videoContext = this.a.s;
                    if (videoContext != null) {
                        videoContext.setRotateEnabled(!r0.l);
                    }
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
                super.onVideoEngineInfos(videoStateInquirer, playEntity, videoEngineInfos);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
                if (this.a.LIZLLL(playEntity)) {
                    this.a.LJ("onBufferingUpdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("percent", Integer.valueOf(i))));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                String string;
                super.onError(videoStateInquirer, playEntity, error);
                if (this.a.LIZLLL(playEntity)) {
                    this.a.getClass();
                    this.a.getClass();
                    LynxXGVideoView lynxXGVideoView = this.a;
                    Pair[] pairArr = new Pair[1];
                    if (error == null || (string = error.toString()) == null) {
                        string = "";
                    }
                    pairArr[0] = TuplesKt.to("error", string);
                    lynxXGVideoView.LJ("onError", MapsKt__MapsKt.hashMapOf(pairArr));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                if (this.a.LIZLLL(playEntity)) {
                    this.a.LJ("onProgressUpdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("progress", Integer.valueOf(i))));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IFullScreenChangeListener
            public final void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
                super.onFullScreen(videoStateInquirer, playEntity, z, i, z2, z3);
                if (this.a.LIZLLL(playEntity)) {
                    this.a.LJ("onFullScreenChange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("fullscreen", Integer.valueOf(z ? 1 : 0))));
                }
                if (!z) {
                    this.a.getMSimpleMediaView().removeLayer(C21413018kH.LIZIZ);
                    this.a.getMSimpleMediaView().removeLayer(C21413018kH.LIZJ);
                }
            }
        };
        this.E = new C21576819Pn() { // from class: X.19Pl
            @Override // X.C21576819Pn, com.ss.android.videoshop.api.AttachListener
            public final void onScrollVisibilityChange(SimpleMediaView simpleMediaView, boolean z) {
                super.onScrollVisibilityChange(simpleMediaView, z);
                if (Intrinsics.areEqual(simpleMediaView, this.LIZ.getMSimpleMediaView()) && !z) {
                    this.LIZ.LJFF(true);
                }
            }
        };
        addView(getMSimpleMediaView(), -1, -1);
        RemoteImageView remoteImageView = new RemoteImageView(getContext());
        remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(remoteImageView, -1, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(this, 1706));
        remoteImageView.setVisibility(8);
        this.w = remoteImageView;
        ImageView imageView = new ImageView(getContext());
        addView(imageView, -2, -2);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(13);
        layoutParams2.width = (int) UIUtils.dip2Px(imageView.getContext(), 48.0f);
        layoutParams2.height = (int) UIUtils.dip2Px(imageView.getContext(), 48.0f);
        layoutParams2.topMargin = 0;
        int iDip2Px = (int) UIUtils.dip2Px(imageView.getContext(), 8.0f);
        imageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        imageView.setAlpha(0.9f);
        imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f0874dd));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1707));
        imageView.setVisibility(8);
        this.x = imageView;
        View view = new View(getContext());
        addView(view, -1, -2);
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.addRule(12);
        layoutParams4.height = (int) UIUtils.dip2Px(view.getContext(), 64.0f);
        view.setVisibility(8);
        this.y = view;
        this.s = VideoContext.Keeper.KEEPER.getVideoContext(getContext());
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
        PlaySettings.Builder builder = new PlaySettings.Builder();
        builder.keepPosition(false);
        this.f9219t = builder.build();
    }

    public final void LJ(String str, Map<String, ? extends Object> map) {
        Function3<? super String, ? super Map<String, ? extends Object>, ? super InterfaceC21576319Pi, Unit> function3 = this.o;
        if (function3 != null) {
            function3.invoke(str, map, this);
        }
    }
}
