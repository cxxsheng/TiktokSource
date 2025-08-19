package com.bytedance.ies.xelement.video.base;

import X.C04EN;
import X.C0XNL;
import X.C2349441GrD;
import X.C2349461GrF;
import Y.ACListenerS87S0100000_51;
import Y.ARunnableS387S0100000_51;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate;
import com.bytedance.ies.xelement.LynxVideoManagerKt;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.videoshop.api.AttachListener;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.datasource.SimplePlayUrlConstructor;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS448S0000000_35;
import kotlin.jvm.internal.ALambdaS131S1200000_51;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS196S1200000_51;
import kotlin.jvm.internal.ALambdaS243S1100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class DeclarativeVideoPlayBoxViewBaseImpl extends DeclarativeVideoPlayBoxViewDelegate implements ByteXGenericLifecycleObserver {
    public static final C2349441GrD Companion = new Object() { // from class: X.1GrD
    };
    public Map<Integer, View> _$_findViewCache;
    public boolean mAutoLifecycle;
    public boolean mAutoPlay;
    public float[] mBorderRadius;
    public boolean mDeviceChangeAware;
    public boolean mEnableOffline;
    public boolean mEnablePlayListener;
    public int mInitTime;
    public String mLocalPath;
    public boolean mLoop;
    public boolean mMuted;
    public boolean mNeedReRender;
    public boolean mNeedVideoReRender;
    public boolean mNewPlay;
    public String mObjectFit;
    public int mPageStatus;
    public ImageView mPlayIcon;
    public final C2349461GrF mPlayListener;
    public String mPoster;
    public C04EN mPosterView;
    public boolean mPreload;
    public boolean mPropUpdated;
    public int mRate;
    public Function3<? super String, ? super Map<String, ? extends Object>, ? super DeclarativeVideoPlayBoxViewDelegate, Unit> mReporter;
    public IXResourceLoader<XResourceLoadInfo> mResourceLoader;
    public boolean mShouldContinuePlay;
    public int mTextureLayout;
    public Uri mUri;
    public String mVid;
    public final SimpleMediaView mVideoContainer;
    public String mVideoTag;
    public String mVideoUrl;
    public boolean mVisible;
    public float mVolume;

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = map.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return null;
            }
            map.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public boolean com_bytedance_ies_xelement_video_base_DeclarativeVideoPlayBoxViewBaseImpl__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onHostResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPause(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_xelement_video_base_DeclarativeVideoPlayBoxViewBaseImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setSinglePlayer(boolean z) {
    }

    public final void adjustAudio() {
        this.mVideoContainer.setMute(this.mMuted);
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public int getDuration() {
        return this.mVideoContainer.getDuration();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        this.mPageStatus = 3;
        destroy();
    }

    private final void initDetachListener() {
        this.mVideoContainer.setAttachListener(new AttachListener() { // from class: X.1GrC
            @Override // com.ss.android.videoshop.api.AttachListener
            public final void attachCurrent(SimpleMediaView simpleMediaView) {
            }

            @Override // com.ss.android.videoshop.api.AttachListener
            public final void detachCurrent(SimpleMediaView simpleMediaView) {
            }

            @Override // com.ss.android.videoshop.api.AttachListener
            public final void onScrollVisibilityChange(SimpleMediaView simpleMediaView, boolean z) {
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.LIZ;
                if (declarativeVideoPlayBoxViewBaseImpl.mVisible != z) {
                    declarativeVideoPlayBoxViewBaseImpl.mVisible = z;
                    if (z) {
                        declarativeVideoPlayBoxViewBaseImpl.notifyStateChange("onAppear", new HashMap());
                    } else {
                        declarativeVideoPlayBoxViewBaseImpl.notifyStateChange("onDisAppear", new HashMap());
                    }
                }
            }
        });
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void onPropsUpdateOnce() {
        this.mPropUpdated = true;
        this.mPageStatus = 1;
        if (this.mNeedReRender) {
            renderOnceWithParams();
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void pause() {
        if (this.mVideoContainer.isPlaying()) {
            this.mVideoContainer.pause();
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void performZoom() {
        if (!this.mVideoContainer.isFullScreen()) {
            this.mVideoContainer.enterFullScreen();
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void performZoomOut() {
        if (this.mVideoContainer.isFullScreen()) {
            this.mVideoContainer.exitFullScreen();
        }
    }

    public final void hidePoster() {
        C04EN c04en = this.mPosterView;
        if (c04en != null) {
            c04en.setVisibility(8);
        }
        ImageView imageView = this.mPlayIcon;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    private final void initLifecycle() {
        LifecycleOwner lifecycleOwner;
        ContextWrapper contextWrapper;
        Context context = getContext();
        Object baseContext = null;
        if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
            baseContext = contextWrapper.getBaseContext();
        }
        if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null) {
            lifecycleOwner.getLifecycle().addObserver(this);
        }
    }

    private final void loadVideoResource() {
        IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this.mResourceLoader;
        if (iXResourceLoader != null) {
            String string = Uri.parse(this.mVideoUrl).buildUpon().appendQueryParameter("dynamic", "2").build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "parse(url).buildUpon().a…, \"2\").build().toString()");
            iXResourceLoader.loadResource(string, new ALambdaS935S0100000_51(this, 163), AFLambdaS448S0000000_35.get$arr$(3));
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void destroy() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ContextWrapper contextWrapper;
        super.destroy();
        this.mVideoContainer.unregisterVideoPlayListener(this.mPlayListener);
        this.mVideoContainer.release();
        Context context = getContext();
        Object baseContext = null;
        if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
            baseContext = contextWrapper.getBaseContext();
        }
        if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.04EN, android.view.View, android.widget.ImageView] */
    private final void initPoster() {
        final Context context = getContext();
        ?? r2 = new SimpleDraweeView(context) { // from class: X.04EN
            @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                ImageStopLossLanect.clearImage(this);
            }

            @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.vi.ba.v.RemoteImageView", "com_bytedance_ies_xelement_video_base_view_RemoteImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        addView((View) r2, -1, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, new ACListenerS87S0100000_51(this, 1));
        r2.setVisibility(8);
        this.mPosterView = r2;
        ImageView imageView = new ImageView(getContext());
        addView(imageView, -2, -2);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS87S0100000_51(this, 2));
            imageView.setVisibility(8);
            this.mPlayIcon = imageView;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    public final void initVideoContainer() {
        int i;
        String str = this.mObjectFit;
        boolean z = false;
        if (Intrinsics.areEqual(str, "contain")) {
            i = 0;
        } else if (Intrinsics.areEqual(str, "cover")) {
            i = 2;
        } else {
            i = 1;
        }
        this.mTextureLayout = i;
        PlayEntity playEntity = new PlayEntity();
        if (LynxVideoManagerKt.isNotNullOrEmpty(this.mLocalPath)) {
            playEntity.setLocalUrl(this.mLocalPath);
        } else if (LynxVideoManagerKt.isNotNullOrEmpty(this.mVid)) {
            playEntity.setVideoId(this.mVid);
        } else if (LynxVideoManagerKt.isNotNullOrEmpty(this.mVideoUrl)) {
            playEntity.setVideoUrl(this.mVideoUrl);
        }
        String str2 = this.mVideoTag;
        if (str2 != null) {
            playEntity.setTag(str2);
        }
        playEntity.setStartPosition(this.mInitTime);
        PlaySettings.Builder builder = new PlaySettings.Builder();
        builder.textureLayout(this.mTextureLayout);
        builder.setAudioFocusFlags(14);
        if (this.mInitTime == 0) {
            z = true;
        }
        builder.keepPosition(z);
        builder.audioFocusDurationHint(2);
        playEntity.setPlaySettings(builder.build());
        SimpleMediaView simpleMediaView = this.mVideoContainer;
        simpleMediaView.registerVideoPlayListener(this.mPlayListener);
        simpleMediaView.setPlayUrlConstructor(new SimplePlayUrlConstructor());
        simpleMediaView.setPlayEntity(playEntity);
        simpleMediaView.setAsyncRelease(true);
    }

    public final void renderOnceWithParams() {
        boolean z;
        ImageView.ScaleType scaleType;
        if (!LynxVideoManagerKt.isNotNullOrEmpty(this.mVid) && !LynxVideoManagerKt.isNotNullOrEmpty(this.mVideoUrl) && !LynxVideoManagerKt.isNotNullOrEmpty(this.mLocalPath)) {
            z = false;
        } else {
            z = true;
        }
        if (this.mNeedVideoReRender && this.mPropUpdated && z) {
            this.mVideoContainer.release();
            requestLayout();
            initVideoContainer();
            String str = this.mPoster;
            C04EN c04en = this.mPosterView;
            if ((c04en == null || c04en.getTag() == null) && !TextUtils.isEmpty(this.mPoster) && str != null) {
                C04EN c04en2 = this.mPosterView;
                if (c04en2 != null) {
                    c04en2.setVisibility(0);
                    String str2 = this.mObjectFit;
                    if (Intrinsics.areEqual(str2, "contain")) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    } else if (Intrinsics.areEqual(str2, "cover")) {
                        scaleType = ImageView.ScaleType.CENTER_CROP;
                    } else {
                        scaleType = ImageView.ScaleType.FIT_XY;
                    }
                    c04en2.setScaleType(scaleType);
                    String str3 = this.mPoster;
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    if (!TextUtils.isEmpty(str3)) {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str3));
                        if (config != null) {
                            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                            imageDecodeOptionsBuilder.setBitmapConfig(config);
                            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
                        }
                        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(c04en2.getController());
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                        c04en2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    c04en2.setTag(this.mPoster);
                }
                ImageView imageView = this.mPlayIcon;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            }
            if (this.mAutoPlay) {
                hidePoster();
                DeclarativeVideoPlayBoxViewDelegate.playReal$default(this, null, 1, null);
            }
        } else {
            adjustAudio();
        }
        this.mNeedReRender = false;
        this.mNeedVideoReRender = false;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setAutoLifecycle(boolean z) {
        this.mAutoLifecycle = z;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setDeviceChangeAware(boolean z) {
        this.mDeviceChangeAware = z;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setEnablePlayListener(boolean z) {
        this.mEnablePlayListener = z;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setLoop(boolean z) {
        this.mLoop = z;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setPreload(boolean z) {
        this.mPreload = z;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setRate(int i) {
        this.mRate = i;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setStateChangeReporter(Function3<? super String, ? super Map<String, ? extends Object>, ? super DeclarativeVideoPlayBoxViewDelegate, Unit> function3) {
        this.mReporter = function3;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setVideoTag(String str) {
        this.mVideoTag = str;
    }

    public final boolean detect(boolean z) {
        if (z) {
            this.mNeedReRender = true;
        }
        return z;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.mObjectFit = objectFit;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setResourceLoader(IXResourceLoader<XResourceLoadInfo> loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.mResourceLoader = loader;
    }

    /* renamed from: seek$lambda-19, reason: not valid java name */
    public static final void m556seek$lambda19(DeclarativeVideoPlayBoxViewBaseImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.mVideoContainer.pause();
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setInitTime(int i) {
        boolean z;
        if (this.mInitTime != i) {
            z = true;
        } else {
            z = false;
        }
        detect(z);
        this.mInitTime = i;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setMuted(boolean z) {
        boolean z2;
        if (this.mMuted != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        detect(z2);
        this.mMuted = z;
    }

    public final void legacyPlay(Function0<Unit> function0) {
        if (this.mPageStatus == 1 && !this.mVideoContainer.isPlaying()) {
            adjustAudio();
            this.mVideoContainer.play();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHostPause(LifecycleOwner source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.mPageStatus = 2;
        SimpleMediaView simpleMediaView = this.mVideoContainer;
        if (simpleMediaView != null && simpleMediaView.isPlaying() && this.mAutoLifecycle) {
            this.mShouldContinuePlay = true;
            simpleMediaView.pause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onHostResume(LifecycleOwner source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.mPageStatus = 1;
        SimpleMediaView simpleMediaView = this.mVideoContainer;
        if (simpleMediaView.isPaused() && this.mAutoLifecycle && this.mShouldContinuePlay) {
            simpleMediaView.play();
            this.mShouldContinuePlay = false;
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setAutoPlay(boolean z) {
        boolean z2;
        if (this.mAutoPlay != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        detect(z2);
        if (z2) {
            this.mNeedVideoReRender = true;
        }
        this.mAutoPlay = z;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setBorderRadius(float[] fArr) {
        detect(!Intrinsics.areEqual(this.mBorderRadius, fArr));
        this.mBorderRadius = fArr;
        invalidate();
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        detect(!Intrinsics.areEqual(this.mPoster, poster));
        this.mPoster = poster;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setVolume(float f) {
        boolean z;
        if (this.mVolume == f) {
            z = true;
        } else {
            z = false;
        }
        detect(!z);
        this.mVolume = f;
    }

    private final Object parseSrc(String str) {
        Uri uri = null;
        if (str != null) {
            try {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "video://", false, 2, null)) {
                    return null;
                }
                uri = Uri.parse(str);
                return uri;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xe.vi.ba.dec13", "pasr", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    return objCreateFailure;
                }
            }
        }
        return uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1GrF] */
    public DeclarativeVideoPlayBoxViewBaseImpl(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.mVideoUrl = "";
        this.mVid = "";
        this.mVolume = -1.0f;
        this.mRate = 166;
        this.mEnablePlayListener = true;
        this.mPoster = "";
        this.mObjectFit = "contain";
        SimpleMediaView simpleMediaView = new SimpleMediaView(context);
        this.mVideoContainer = simpleMediaView;
        this.mLocalPath = "";
        this.mVisible = true;
        addView(simpleMediaView, -1, -1);
        initPoster();
        initLifecycle();
        initDetachListener();
        this.mPlayListener = new IVideoPlayListener.Stub() { // from class: X.1GrF
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPause(videoStateInquirer, playEntity);
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.a;
                if (!declarativeVideoPlayBoxViewBaseImpl.mEnablePlayListener) {
                    C2401421Isr.LIZ("abort notify onVideoPause due to playListener is disabled");
                } else {
                    declarativeVideoPlayBoxViewBaseImpl.notifyStateChange("onPause", new HashMap());
                    C2401421Isr.LIZ("onVideoPause");
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPlay(videoStateInquirer, playEntity);
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.a;
                if (!declarativeVideoPlayBoxViewBaseImpl.mEnablePlayListener) {
                    C2401421Isr.LIZ("abort notify onVideoPlay due to playListener is disabled");
                } else {
                    declarativeVideoPlayBoxViewBaseImpl.notifyStateChange("onPlay", new HashMap());
                    C2401421Isr.LIZ("onVideoPlay");
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onRenderStart(videoStateInquirer, playEntity);
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.a;
                if (!declarativeVideoPlayBoxViewBaseImpl.mEnablePlayListener) {
                    C2401421Isr.LIZ("abort notify onRenderStart due to playListener is disabled");
                    return;
                }
                declarativeVideoPlayBoxViewBaseImpl.hidePoster();
                this.a.notifyStateChange("onFirstFrame", new HashMap());
                C2401421Isr.LIZ("onRenderStart");
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.a;
                if (!declarativeVideoPlayBoxViewBaseImpl.mEnablePlayListener) {
                    C2401421Isr.LIZ("abort notify onVideoCompleted due to playListener is disabled");
                    return;
                }
                if (declarativeVideoPlayBoxViewBaseImpl.mLoop && declarativeVideoPlayBoxViewBaseImpl.mPageStatus == 1) {
                    declarativeVideoPlayBoxViewBaseImpl.adjustAudio();
                    this.a.mVideoContainer.play();
                }
                this.a.notifyStateChange("onCompleted", new HashMap());
                C2401421Isr.LIZ("onVideoCompleted");
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
                super.onBufferingUpdate(videoStateInquirer, playEntity, i);
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.a;
                if (!declarativeVideoPlayBoxViewBaseImpl.mEnablePlayListener) {
                    C2401421Isr.LIZ("abort notify onBufferingUpdate due to playListener is disabled");
                } else {
                    declarativeVideoPlayBoxViewBaseImpl.notifyStateChange("onBuffering", new HashMap());
                    C2401421Isr.LIZ("onBufferingUpdate");
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                Integer numValueOf;
                super.onError(videoStateInquirer, playEntity, error);
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.a;
                if (!declarativeVideoPlayBoxViewBaseImpl.mEnablePlayListener) {
                    C2401421Isr.LIZ("abort notify onError due to playListener is disabled");
                    return;
                }
                declarativeVideoPlayBoxViewBaseImpl.notifyStateChange("onError", new HashMap());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError: ");
                String str = null;
                if (error != null) {
                    numValueOf = Integer.valueOf(error.code);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("  ");
                if (error != null) {
                    str = error.description;
                }
                sb.append(str);
                C2401421Isr.LIZ(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.a;
                if (!declarativeVideoPlayBoxViewBaseImpl.mEnablePlayListener) {
                    C2401421Isr.LIZ("abort notify onProgressUpdate due to playListener is disabled");
                } else {
                    declarativeVideoPlayBoxViewBaseImpl.notifyStateChange("onProgressChange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("progress", Integer.valueOf(declarativeVideoPlayBoxViewBaseImpl.mVideoContainer.getCurrentPosition()))));
                    C2401421Isr.LIZ("onProgressUpdate");
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IFullScreenChangeListener
            public final void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
                super.onFullScreen(videoStateInquirer, playEntity, z, i, z2, z3);
                DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = this.a;
                if (!declarativeVideoPlayBoxViewBaseImpl.mEnablePlayListener) {
                    C2401421Isr.LIZ("abort notify onFullScreen due to playListener is disabled");
                } else {
                    declarativeVideoPlayBoxViewBaseImpl.notifyStateChange("onZoomChange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("fullscreen", Integer.valueOf(z ? 1 : 0))));
                    C2401421Isr.LIZ("onFullScreen");
                }
            }
        };
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float[] fArr;
        if (canvas != null && (fArr = this.mBorderRadius) != null) {
            canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), null, 31);
            Path path = new Path();
            path.addRoundRect(new RectF(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom()), fArr, Path.Direction.CW);
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void playReal(Function0<Unit> function0) {
        String queryParameter;
        if (this.mNewPlay) {
            if (!LynxVideoManagerKt.isNotNullOrEmpty(this.mLocalPath) && !LynxVideoManagerKt.isNotNullOrEmpty(this.mVid) && !LynxVideoManagerKt.isNotNullOrEmpty(this.mVideoUrl)) {
                IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this.mResourceLoader;
                if (iXResourceLoader != null) {
                    Uri uri = this.mUri;
                    if (uri == null || (queryParameter = uri.getQueryParameter("play_url")) == null) {
                        queryParameter = "";
                    }
                    iXResourceLoader.loadResource(queryParameter, new ALambdaS131S1200000_51(queryParameter, (String) this, (DeclarativeVideoPlayBoxViewBaseImpl) function0, (Function0<Unit>) 3), new ALambdaS196S1200000_51(this, (DeclarativeVideoPlayBoxViewBaseImpl) queryParameter, (String) function0, (Function0<Unit>) 1));
                    return;
                }
                return;
            }
            initVideoContainer();
            legacyPlay(function0);
            return;
        }
        legacyPlay(function0);
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setSrc(String src) {
        String str;
        Intrinsics.checkNotNullParameter(src, "src");
        Object src2 = parseSrc(src);
        if (src2 != null && (src2 instanceof Uri)) {
            boolean z = !Intrinsics.areEqual(this.mUri, src2);
            detect(z);
            if (z) {
                this.mNeedVideoReRender = true;
            }
            Uri uri = (Uri) src2;
            String queryParameter = uri.getQueryParameter("play_url");
            String str2 = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            boolean booleanQueryParameter = uri.getBooleanQueryParameter("enableOffline", false);
            this.mEnableOffline = booleanQueryParameter;
            this.mUri = uri;
            if (booleanQueryParameter) {
                str = "";
            } else {
                str = queryParameter;
            }
            this.mVideoUrl = str;
            String queryParameter2 = uri.getQueryParameter("video_id");
            if (queryParameter2 != null) {
                str2 = queryParameter2;
            }
            this.mVid = str2;
            this.mNewPlay = uri.getBooleanQueryParameter("newPlay", false);
            if (this.mEnableOffline) {
                IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this.mResourceLoader;
                if (iXResourceLoader != null) {
                    iXResourceLoader.loadResource(queryParameter, new ALambdaS175S1100000_51(queryParameter, this, 3), new ALambdaS243S1100000_51(this, queryParameter, 4));
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(this.mVideoUrl)) {
                return;
            }
            loadVideoResource();
        }
    }

    public final void notifyStateChange(String str, Map<String, ? extends Object> map) {
        Function3<? super String, ? super Map<String, ? extends Object>, ? super DeclarativeVideoPlayBoxViewDelegate, Unit> function3 = this.mReporter;
        if (function3 != null) {
            function3.invoke(str, map, this);
        }
    }

    /* renamed from: initPoster$lambda-5$lambda-4, reason: not valid java name */
    public static final void m551initPoster$lambda5$lambda4(DeclarativeVideoPlayBoxViewBaseImpl this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hidePoster();
        DeclarativeVideoPlayBoxViewDelegate.playReal$default(this$0, null, 1, null);
    }

    /* renamed from: initPoster$lambda-7$lambda-6, reason: not valid java name */
    public static final void m552initPoster$lambda7$lambda6(DeclarativeVideoPlayBoxViewBaseImpl this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hidePoster();
        DeclarativeVideoPlayBoxViewDelegate.playReal$default(this$0, null, 1, null);
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void seek(int i, boolean z) {
        this.mInitTime = i;
        this.mVideoContainer.seekTo(i);
        if (z) {
            DeclarativeVideoPlayBoxViewDelegate.playReal$default(this, null, 1, null);
        } else {
            TimonTransmit.android_view_View_postDelayed(this, new ARunnableS387S0100000_51(this, 10), 500L);
        }
    }

    public static boolean com_bytedance_ies_xelement_video_base_DeclarativeVideoPlayBoxViewBaseImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(declarativeVideoPlayBoxViewBaseImpl.com_bytedance_ies_xelement_video_base_DeclarativeVideoPlayBoxViewBaseImpl__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, declarativeVideoPlayBoxViewBaseImpl);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vi.ba.dec13", "com_bytedance_ies_xelement_video_base_DeclarativeVideoPlayBoxViewBaseImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
