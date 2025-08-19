package com.bytedance.ies.xelement.video.pro;

import X.C2349401Gr9;
import X.C2349411GrA;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.api.IXSyncResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.video.pro.LynxVideoUI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.behavior.ui.utils.LynxBackground;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import com.lynx.tasm.utils.ContextUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LynxVideoUI extends UISimpleView<C2349401Gr9> implements ByteXGenericLifecycleObserver {
    public final String TAG;
    public boolean mAutoLifeCycle;
    public boolean mAutoPlay;
    public int mCacheSize;
    public String mControl;
    public boolean mEnableCache;
    public boolean mEnableGenericResourceFetcher;
    public LynxGenericResourceFetcher mGenericResourceFetcher;
    public int mInitTime;
    public boolean mLoop;
    public boolean mManuallyPause;
    public boolean mMuted;
    public String mObjectFit;
    public String mPoster;
    public String mPreloadKey;
    public double mRate;
    public IXSyncResourceLoader<XResourceLoadInfo> mResourceLoader;
    public String mSrc;
    public LynxVideoState mState;
    public String mTag;
    public IPlayUrlConstructor mUrlConstructor;
    public boolean mVideoChanged;
    public float mVolume;
    public PlayEntity videoEntity;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onHostResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPause(lifecycleOwner);
        }
    }

    public final PlayEntity getVideoEntity() {
        return this.videoEntity;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeRemoved() {
        TraceEvent.beginSection("LynxVideoUI::onNodeRemoved");
        super.onNodeRemoved();
        handlePause(null);
        TraceEvent.endSection("LynxVideoUI::onNodeRemoved");
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.initialize();
        this.mState = LynxVideoState.INIT;
        Object baseContext = this.mContext.getBaseContext();
        if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.destroy();
        this.mState = LynxVideoState.DESTROY;
        C2349401Gr9 c2349401Gr9 = (C2349401Gr9) this.mView;
        c2349401Gr9.a.unregisterVideoPlayListener(c2349401Gr9.c);
        c2349401Gr9.a.release();
        try {
            VideoContext videoContext = VideoContext.getVideoContext(c2349401Gr9.getContext());
            if (videoContext != null) {
                videoContext.setLayerHostMediaLayout(null);
            }
            VideoContext videoContext2 = VideoContext.getVideoContext(c2349401Gr9.getContext());
            if (videoContext2 != null) {
                videoContext2.setSimpleMediaView(null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vi.pro95.LynxVideoView", "des", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("LynxVideoView", "Fail to set VideoContext's objects to null " + e);
        }
        Object baseContext = this.mContext.getBaseContext();
        if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @LynxProp(name = "autolifecycle")
    public final void setAutoLifeCycle(boolean z) {
        this.mAutoLifeCycle = z;
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
    }

    @LynxProp(name = "cache")
    public final void setCache(boolean z) {
        this.mEnableCache = z;
    }

    @LynxProp(name = "cache-size")
    public final void setCacheSize(int i) {
        this.mCacheSize = i;
    }

    @LynxProp(name = "__control")
    public final void setControl(String str) {
        this.mControl = str;
    }

    @LynxProp(name = "inittime")
    public final void setInitTime(int i) {
        this.mInitTime = i;
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        this.mLoop = z;
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        this.mMuted = z;
    }

    @LynxProp(name = "poster")
    public final void setPoster(String str) {
        this.mPoster = str;
    }

    @LynxProp(name = "rate")
    public final void setRate(double d) {
        this.mRate = d;
    }

    @LynxProp(name = "video-tag")
    public final void setVideoTag(String str) {
        this.mTag = str;
    }

    @LynxProp(name = "volume")
    public final void setVolume(float f) {
        this.mVolume = f;
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.mObjectFit = objectFit;
    }

    @LynxProp(name = "preload-key")
    public final void setPreloadKey(String preloadKey) {
        Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        this.mPreloadKey = preloadKey;
    }

    public final void setResourceLoader(IXSyncResourceLoader<XResourceLoadInfo> loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.mResourceLoader = loader;
    }

    public final void setState(LynxVideoState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.mState = state;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHostPause(LifecycleOwner host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.mAutoLifeCycle) {
            handlePause(null);
        }
    }

    public final void setEngineFactory(IVideoEngineFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        ((C2349401Gr9) this.mView).setEngineFactory(factory);
    }

    public final void setUrlConstructor(IPlayUrlConstructor urlConstructor) {
        Intrinsics.checkNotNullParameter(urlConstructor, "urlConstructor");
        this.mUrlConstructor = urlConstructor;
        ((C2349401Gr9) this.mView).setUrlConstructor(urlConstructor);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2349401Gr9 createView(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        LynxContext lynxContext = ContextUtils.toLynxContext(context);
        if (lynxContext != null) {
            LynxGenericResourceFetcher genericResourceFetcher = lynxContext.getGenericResourceFetcher();
            this.mGenericResourceFetcher = genericResourceFetcher;
            if (genericResourceFetcher != null) {
                z = true;
            } else {
                z = false;
            }
            this.mEnableGenericResourceFetcher = z;
        }
        return new C2349401Gr9(this, context);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onHostResume(LifecycleOwner host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.mAutoLifeCycle && !this.mManuallyPause) {
            handlePlay$default(this, null, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxVideoUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "LynxVideoUI";
        this.mState = LynxVideoState.INIT;
        this.mSrc = "";
        this.mRate = 166.66666666666666d;
        this.mObjectFit = "contain";
        this.mControl = "";
        this.mTag = "";
        this.mVolume = 1.0f;
        this.mPoster = "";
        this.mEnableCache = true;
        this.mPreloadKey = "";
    }

    @LynxProp(name = "src")
    public final void setSrc(String str) {
        if (str != null) {
            this.mVideoChanged = true ^ Intrinsics.areEqual(this.mSrc, str);
            this.mSrc = str;
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set Src: ");
            sb.append(str);
            LLog.i(str2, StringBuilderCache.release(sb));
            return;
        }
        LLog.e(this.TAG, "src is null");
        sendEvent("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("src is null", "msg")));
    }

    private final void handleEnterFullScreen(Callback callback) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (((C2349401Gr9) this.mView).a.isFullScreen()) {
            javaOnlyMap.putString("msg", "already fullscreen");
            if (callback != null) {
                callback.invoke(0, javaOnlyMap);
                return;
            }
            return;
        }
        C2349401Gr9 c2349401Gr9 = (C2349401Gr9) this.mView;
        c2349401Gr9.LIZIZ();
        c2349401Gr9.a.enterFullScreen();
        if (callback == null) {
            return;
        }
        callback.invoke(0, javaOnlyMap);
    }

    private final void handleExitFullScreen(Callback callback) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (((C2349401Gr9) this.mView).a.isFullScreen()) {
            C2349401Gr9 c2349401Gr9 = (C2349401Gr9) this.mView;
            VideoContext.getVideoContext(c2349401Gr9.getContext()).setScreenOrientation(-1);
            c2349401Gr9.a.exitFullScreen();
            if (callback != null) {
                callback.invoke(0, javaOnlyMap);
                return;
            }
            return;
        }
        javaOnlyMap.putString("msg", "not in fullscreen");
        if (callback == null) {
            return;
        }
        callback.invoke(0, javaOnlyMap);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        ReadableMap readableMap;
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator;
        super.afterPropsUpdated(stylesDiffMap);
        if (this.mVideoChanged) {
            this.mManuallyPause = false;
            createPlayEntity(new ALambdaS868S0100000_37(this, 150));
            this.mVideoChanged = false;
        } else {
            if (stylesDiffMap == null || (readableMap = stylesDiffMap.mBackingMap) == null || (readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator()) == null) {
                return;
            }
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                if (Intrinsics.areEqual(strNextKey, "muted")) {
                    ((C2349401Gr9) this.mView).setMuted(this.mMuted);
                } else if (Intrinsics.areEqual(strNextKey, "__control")) {
                    handleControl(this.mControl);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void handleControl(String str) {
        List listSplit$default;
        JSONObject jSONObject;
        boolean z;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null)) != null) {
            String str2 = (String) listSplit$default.get(0);
            switch (str2.hashCode()) {
                case -1879513255:
                    if (str2.equals("exitfullscreen")) {
                        handleExitFullScreen(null);
                        break;
                    }
                    break;
                case -619198582:
                    if (str2.equals("requestfullscreen")) {
                        handleEnterFullScreen(null);
                        break;
                    }
                    break;
                case 3443508:
                    if (str2.equals("play")) {
                        handlePlay$default(this, null, 1, null);
                        break;
                    }
                    break;
                case 3526264:
                    if (str2.equals("seek")) {
                        try {
                            jSONObject = new JSONObject((String) listSplit$default.get(1));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vi.pro95.lyn57", "hcon10", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        long jOptLong = jSONObject.optLong("position", 0L);
                        if (jSONObject.optInt("play") == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        handleSeek(jOptLong, z, null);
                        break;
                    }
                    break;
                case 106440182:
                    if (str2.equals("pause")) {
                        this.mManuallyPause = true;
                        handlePause(null);
                        break;
                    }
                    break;
            }
        }
    }

    private final void handlePause(Callback callback) {
        this.mState = ((C2349401Gr9) this.mView).LIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        int i = C2349411GrA.LIZ[this.mState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error state: ");
                    sb.append(this.mState);
                    javaOnlyMap.putString("error", StringBuilderCache.release(sb));
                    String str = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("invoke pause in wrong state: ");
                    sb2.append(this.mState);
                    LLog.e(str, StringBuilderCache.release(sb2));
                    if (callback != null) {
                        callback.invoke(1, javaOnlyMap);
                        return;
                    }
                    return;
                }
                ((C2349401Gr9) this.mView).a.pause();
                if (callback == null) {
                    return;
                }
                callback.invoke(0, javaOnlyMap);
                return;
            }
            javaOnlyMap.putString("msg", "already pause");
            if (callback == null) {
                return;
            }
            callback.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.putString("msg", "just ready");
        if (callback == null) {
            return;
        }
        callback.invoke(0, javaOnlyMap);
    }

    private final void handlePlay(Callback callback) {
        if (this.mState != LynxVideoState.READY) {
            this.mState = ((C2349401Gr9) this.mView).LIZ();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        int i = C2349411GrA.LIZ[this.mState.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error state: ");
                sb.append(this.mState);
                javaOnlyMap.putString("error", StringBuilderCache.release(sb));
                String str = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invoke play in wrong state: ");
                sb2.append(this.mState);
                LLog.e(str, StringBuilderCache.release(sb2));
                if (callback != null) {
                    callback.invoke(1, javaOnlyMap);
                    return;
                }
                return;
            }
            javaOnlyMap.putString("msg", "already play");
            if (callback == null) {
                return;
            }
            callback.invoke(0, javaOnlyMap);
            return;
        }
        C2349401Gr9 c2349401Gr9 = (C2349401Gr9) this.mView;
        c2349401Gr9.LIZIZ();
        c2349401Gr9.a.play();
        this.mManuallyPause = false;
        if (callback == null) {
            return;
        }
        callback.invoke(0, javaOnlyMap);
    }

    private final void handleStop(Callback callback) {
        this.mState = ((C2349401Gr9) this.mView).LIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        int i = C2349411GrA.LIZ[this.mState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error state: ");
                    sb.append(this.mState);
                    javaOnlyMap.putString("msg", StringBuilderCache.release(sb));
                    String str = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("invoke stop in wrong state: ");
                    sb2.append(this.mState);
                    LLog.e(str, StringBuilderCache.release(sb2));
                    if (callback != null) {
                        callback.invoke(1, javaOnlyMap);
                        return;
                    }
                    return;
                }
                C2349401Gr9 c2349401Gr9 = (C2349401Gr9) this.mView;
                c2349401Gr9.a.pause();
                c2349401Gr9.a.seekTo(0L);
                if (callback == null) {
                    return;
                }
                callback.invoke(0, javaOnlyMap);
                return;
            }
            ((C2349401Gr9) this.mView).LIZLLL(0L, false);
            if (callback == null) {
                return;
            }
            callback.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.putString("msg", "just ready");
        if (callback == null) {
            return;
        }
        callback.invoke(0, javaOnlyMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        BorderRadius borderRadius;
        boolean z;
        super.onBorderRadiusUpdated(i);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LynxBackground lynxBackground = getLynxBackground();
        if (lynxBackground != null && (borderRadius = lynxBackground.getBorderRadius()) != null) {
            int paddingLeft = this.mView.getPaddingLeft();
            int paddingRight = this.mView.getPaddingRight();
            int paddingTop = this.mView.getPaddingTop();
            int paddingBottom = this.mView.getPaddingBottom();
            borderRadius.updateSize(this.mView.getWidth() + paddingLeft + paddingRight, this.mView.getHeight() + paddingTop + paddingBottom);
            float[] array = borderRadius.getArray();
            T t2 = 0;
            t2 = 0;
            if (array != null) {
                int i2 = 0;
                if (array.length == 8) {
                    z = true;
                } else {
                    z = false;
                }
                if (Boolean.valueOf(z).booleanValue()) {
                    float f = paddingLeft;
                    float f2 = paddingTop;
                    float f3 = paddingRight;
                    float f4 = paddingBottom;
                    float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
                    do {
                        array[i2] = Math.max(0.0f, array[i2] - fArr[i2]);
                        i2++;
                    } while (i2 < 8);
                    t2 = array;
                }
            }
            objectRef.element = t2;
        }
        ((C2349401Gr9) this.mView).setBorderRadius((float[]) objectRef.element);
    }

    private final void createPlayEntity(Function0<Unit> function0) {
        String queryParameter;
        String str;
        int i;
        this.mState = LynxVideoState.CREATE;
        PlayEntity playEntity = new PlayEntity();
        String str2 = "";
        if (StringsKt__StringsJVMKt.startsWith$default(this.mSrc, "https://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(this.mSrc, "http://", false, 2, null)) {
            queryParameter = "";
            str2 = this.mSrc;
            str = queryParameter;
        } else if (StringsKt__StringsJVMKt.startsWith$default(this.mSrc, "video://", false, 2, null)) {
            Uri uri = Uri.parse(this.mSrc);
            String queryParameter2 = uri.getQueryParameter("play_url");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            queryParameter = uri.getQueryParameter("video_id");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter3 = uri.getQueryParameter("video_model");
            if (queryParameter3 != null) {
                str2 = queryParameter3;
            }
            str = str2;
            str2 = queryParameter2;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal source: ");
            sb.append(this.mSrc);
            sendEvent("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("errorCode", 1), TuplesKt.to("errorMsg", StringBuilderCache.release(sb)), TuplesKt.to("url", this.mSrc)));
            String str3 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("illegal source: ");
            sb2.append(this.mSrc);
            LLog.e(str3, StringBuilderCache.release(sb2));
            str = "";
            queryParameter = "";
        }
        String str4 = this.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("parse url: ");
        sb3.append(str2);
        sb3.append(", vid: ");
        sb3.append(queryParameter);
        LLog.d(str4, StringBuilderCache.release(sb3));
        playEntity.setId(System.currentTimeMillis());
        if (queryParameter.length() > 0) {
            if (this.mUrlConstructor == null) {
                sendEvent("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("errorCode", 4), TuplesKt.to("errorMsg", "No Url Constructor"), TuplesKt.to("url", this.mSrc)));
            } else {
                playEntity.setVideoId(queryParameter);
            }
        }
        if (str2.length() > 0 && this.mEnableCache) {
            playEntity.setDirectUrlUseDataLoader(str2);
            String strValueOf = this.mPreloadKey;
            if (strValueOf.length() == 0) {
                strValueOf = String.valueOf(str2.hashCode());
            }
            playEntity.setPreloadTaskKey(strValueOf);
        } else {
            playEntity.setVideoUrl(str2);
        }
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                VideoModel videoModel = new VideoModel();
                VideoRef videoRef = new VideoRef();
                videoRef.extractFields(jSONObject);
                videoModel.setVideoRef(videoRef);
                playEntity.setVideoModel(videoModel);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vi.pro95.lyn57", "cplent4", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("video_model JSON parse error: ");
                sb4.append(e.getMessage());
                sendEvent("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("errorCode", 1), TuplesKt.to("errorMsg", StringBuilderCache.release(sb4)), TuplesKt.to("url", this.mSrc)));
            }
        }
        playEntity.setTag(this.mTag);
        playEntity.setStartPosition(this.mInitTime);
        String str5 = this.mObjectFit;
        if (Intrinsics.areEqual(str5, "contain")) {
            i = 0;
        } else if (Intrinsics.areEqual(str5, "cover")) {
            i = 2;
        } else {
            i = 1;
        }
        PlaySettings.Builder builder = new PlaySettings.Builder();
        builder.textureLayout(i);
        builder.mute(this.mMuted);
        builder.loop(this.mLoop);
        builder.setAudioFocusFlags(14);
        builder.audioFocusDurationHint(2);
        playEntity.setPlaySettings(builder.build());
        this.videoEntity = playEntity;
        if (StringsKt__StringsKt.isBlank(str2)) {
            this.mState = LynxVideoState.READY;
            sendEvent("ready", new HashMap());
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        convertUrl(str2, new ALambdaS523S0200000_51(this, (LynxVideoUI) function0, (Function0<Unit>) 19));
    }

    private final void convertUrl(String str, Function1<? super String, Unit> function1) {
        if (this.mEnableGenericResourceFetcher) {
            genericConvertUrl(str, function1);
        } else {
            legacyConvertUrl(str, function1);
        }
    }

    @LynxUIMethod
    public final void exitFullScreen(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleExitFullScreen(callback);
    }

    @LynxUIMethod
    public final void play(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handlePlay(callback);
    }

    @LynxUIMethod
    public final void requestFullScreen(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleEnterFullScreen(callback);
    }

    @LynxUIMethod
    public final void stop(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleStop(callback);
    }

    private final void genericConvertUrl(final String str, final Function1<? super String, Unit> function1) {
        LynxGenericResourceFetcher lynxGenericResourceFetcher = this.mGenericResourceFetcher;
        if (lynxGenericResourceFetcher != null) {
            lynxGenericResourceFetcher.fetchResourcePath(new LynxResourceRequest(str, LynxResourceRequest.LynxResourceType.LynxResourceTypeVideo), new LynxResourceCallback() { // from class: X.1GrB
                @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
                public final void onResponse(LynxResourceResponse lynxResourceResponse) {
                    LynxVideoUI.m557genericConvertUrl$lambda7(function1, str, lynxResourceResponse);
                }
            });
        }
    }

    private final void legacyConvertUrl(String str, Function1<? super String, Unit> function1) {
        XResourceLoadInfo xResourceLoadInfoLoadResource;
        String resourcePath;
        IXSyncResourceLoader<XResourceLoadInfo> iXSyncResourceLoader = this.mResourceLoader;
        if (iXSyncResourceLoader != null) {
            xResourceLoadInfoLoadResource = iXSyncResourceLoader.loadResource(str);
        } else {
            xResourceLoadInfoLoadResource = null;
        }
        if (function1 != null) {
            if (xResourceLoadInfoLoadResource != null && (resourcePath = xResourceLoadInfoLoadResource.getResourcePath()) != null) {
                str = resourcePath;
            }
            function1.invoke(str);
        }
    }

    @LynxUIMethod
    public final void pause(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mManuallyPause = true;
        handlePause(callback);
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleSeek(params.getLong("position"), params.getBoolean("play"), callback);
    }

    @LynxUIMethod
    public final void getDuration(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(0, Integer.valueOf(((C2349401Gr9) this.mView).getDuration()));
    }

    public final void sendEvent(String eventName, Map<String, ? extends Object> data) {
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), eventName);
            for (Map.Entry<String, ? extends Object> entry : data.entrySet()) {
                lynxDetailEvent.addDetail(entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    /* renamed from: genericConvertUrl$lambda-7, reason: not valid java name */
    public static final void m557genericConvertUrl$lambda7(Function1 function1, String originUrl, LynxResourceResponse lynxResourceResponse) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(originUrl, "$originUrl");
        if (lynxResourceResponse.getState() == LynxResourceResponse.ResponseState.SUCCESS && (charSequence = (CharSequence) lynxResourceResponse.getData()) != null && !StringsKt__StringsKt.isBlank(charSequence)) {
            if (function1 != null) {
                Object data = lynxResourceResponse.getData();
                Intrinsics.checkNotNullExpressionValue(data, "it.data");
                function1.invoke(data);
                return;
            }
            return;
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(originUrl);
    }

    private final void handleSeek(long j, boolean z, Callback callback) {
        this.mState = ((C2349401Gr9) this.mView).LIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        int i = C2349411GrA.LIZ[this.mState.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error state: ");
            sb.append(this.mState);
            javaOnlyMap.putString("msg", StringBuilderCache.release(sb));
            String str = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invoke seek in wrong state: ");
            sb2.append(this.mState);
            LLog.e(str, StringBuilderCache.release(sb2));
            if (callback != null) {
                callback.invoke(1, javaOnlyMap);
                return;
            }
            return;
        }
        ((C2349401Gr9) this.mView).LIZLLL(j, z);
        if (callback == null) {
            return;
        }
        callback.invoke(0, javaOnlyMap);
    }

    public static /* synthetic */ void handlePlay$default(LynxVideoUI lynxVideoUI, Callback callback, int i, Object obj) {
        if ((i & 1) != 0) {
            callback = null;
        }
        lynxVideoUI.handlePlay(callback);
    }
}
