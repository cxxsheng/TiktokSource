package com.bytedance.lynx.media;

import X.C14J4;
import X.C1GZW;
import X.InterfaceC2343931GiK;
import X.InterfaceC961070b0Y;
import android.media.AudioManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.media.AbsMediaEngineView;
import com.bytedance.lynx.media.LynxMediaEngineBaseView;
import com.bytedance.lynx.media.playable.IVideoEnginePlayable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ForegroundListener;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import com.lynx.tasm.service.ILynxResourceService;
import com.lynx.tasm.service.ILynxResourceServiceResponse;
import com.lynx.tasm.service.LynxResourceServiceCallback;
import com.lynx.tasm.service.LynxResourceServiceRequestParams;
import com.lynx.tasm.service.LynxServiceCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public abstract class AbsMediaEngineView<T extends LynxMediaEngineBaseView> extends UISimpleView<T> implements ForegroundListener, InterfaceC961070b0Y {
    public final String TAG;
    public AudioManager.OnAudioFocusChangeListener mAudioFocusChangeListener;
    public boolean mAutoPrepare;
    public int mCacheSize;
    public Map<String, Object> mCachedPlayParams;
    public String mDomain;
    public boolean mEnableGenericFetcher;
    public LynxGenericResourceFetcher mGenericResourceFetcher;
    public ReadableMap mHeaders;
    public int mInitTime;
    public boolean mLoop;
    public boolean mMuted;
    public String mObjectFit;
    public boolean mPauseOnHide;
    public String mPlayUrl;
    public HashMap<Integer, Pair<Object, IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType>> mPlayerOptions;
    public String mPlayerType;
    public String mPreloadKey;
    public int mRate;
    public volatile boolean mRedirected;
    public volatile int mRequestID;
    public String mResolution;
    public final Lazy mResourceService$delegate;
    public float mSpeed;
    public String mSubTag;
    public String mTag;
    public String mToken;
    public String mVid;
    public boolean mVideoChanged;
    public String mVideoModel;
    public float mVolume;
    public MediaSrcType mediaSrcType;

    public enum MediaSrcType {
        VIDEO_MODEL,
        VIDEO_ID,
        PLAY_URL,
        UNSUPPORTED
    }

    @Override // com.lynx.tasm.behavior.ForegroundListener
    public void onLynxViewEnterForeground() {
    }

    public final LynxGenericResourceFetcher getMGenericResourceFetcher() {
        return this.mGenericResourceFetcher;
    }

    private final ILynxResourceService getMResourceService() {
        return (ILynxResourceService) this.mResourceService$delegate.getValue();
    }

    public final void onAsyncFetchResourceFailure() {
        updateViewParams(null, new Function0<Unit>(this) { // from class: com.bytedance.lynx.media.AbsMediaEngineView.onAsyncFetchResourceFailure.1
            public final /* synthetic */ AbsMediaEngineView<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.sendEvent("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("errorMsg", "success convert resource url error"), TuplesKt.to("errorCode", -1)));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ForegroundListener
    public void onLynxViewEnterBackground() {
        if (this.mPauseOnHide) {
            ((LynxMediaEngineBaseView) this.mView).LIZIZ(null);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeRemoved() {
        super.onNodeRemoved();
        ((LynxMediaEngineBaseView) this.mView).LIZIZ(null);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        LynxMediaEngineBaseView lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this.mView;
        lynxMediaEngineBaseView.getClass();
        LLog.i("LynxMediaEngineBaseView", "trigger release");
        IVideoEnginePlayable iVideoEnginePlayable = lynxMediaEngineBaseView.a;
        if (iVideoEnginePlayable != null) {
            iVideoEnginePlayable.destroy();
        }
    }

    @Override // X.InterfaceC961070b0Y
    public int getMediaDuration() {
        LynxMediaEngineBaseView lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this.mView;
        lynxMediaEngineBaseView.getClass();
        LLog.i("LynxMediaEngineBaseView", "invoke getDuration");
        IVideoEnginePlayable iVideoEnginePlayable = lynxMediaEngineBaseView.a;
        if (iVideoEnginePlayable != null) {
            return iVideoEnginePlayable.LIZJ(null);
        }
        return 0;
    }

    @LynxProp(name = "inittime")
    public final void setDeprecatedInitTime(int i) {
        this.mInitTime = i;
    }

    public final void setMEnableGenericFetcher(boolean z) {
        this.mEnableGenericFetcher = z;
    }

    public final void setMGenericResourceFetcher(LynxGenericResourceFetcher lynxGenericResourceFetcher) {
        this.mGenericResourceFetcher = lynxGenericResourceFetcher;
    }

    public final void setMTag(String str) {
        this.mTag = str;
    }

    @LynxProp(name = "objectfit")
    public final void setDeprecatedObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.mObjectFit = objectFit;
    }

    private final void asyncFetchResource(String str) {
        if (!this.mEnableGenericFetcher) {
            legacyAsyncFetchResource(str);
        } else {
            genericAsyncFetchResource(str);
        }
    }

    public final InterfaceC2343931GiK generateInvocationCallback(final Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new InterfaceC2343931GiK() { // from class: X.1GZV
            @Override // X.InterfaceC2343931GiK
            public final void LIZ(int i, C2350451Gsq c2350451Gsq, int i2, String str) {
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                if (i != 0) {
                    javaOnlyMap.put("errorCode", Integer.valueOf(i2));
                    javaOnlyMap.put("errorMsg", str);
                }
                callback.invoke(Integer.valueOf(i), javaOnlyMap);
            }
        };
    }

    public final void onAsyncFetchResourceSuccess(final String str) {
        updateViewParams(new Function0<Unit>(this) { // from class: com.bytedance.lynx.media.AbsMediaEngineView.onAsyncFetchResourceSuccess.1
            public final /* synthetic */ AbsMediaEngineView<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Map<String, Object> map = this.this$0.mCachedPlayParams;
                if (map != null) {
                    map.put("play_url", str);
                }
                return Unit.INSTANCE;
            }
        }, null);
    }

    private final boolean checkPrepareInvoked(Callback callback) {
        if (((LynxMediaEngineBaseView) this.mView).LIZLLL()) {
            return true;
        }
        callback.invoke(7, "The player is not prepared! Please invoke prepare operation first");
        return false;
    }

    private final boolean checkRedirected(Callback callback) {
        if (this.mRedirected) {
            return true;
        }
        callback.invoke(7, "The url is not redirected! Please try again after redirecting.");
        return false;
    }

    @LynxProp(name = "auto-prepare")
    public final void setAutoPrepare(boolean z) {
        this.mAutoPrepare = z;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set autoPrepare ");
        sb.append(z);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "cache-size")
    public final void setCacheSize(int i) {
        this.mCacheSize = i;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set CacheSize ");
        sb.append(i);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "initial-time")
    public final void setInitTime(int i) {
        this.mInitTime = i;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set inittime ");
        sb.append(i);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        this.mLoop = z;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set loop ");
        sb.append(z);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        this.mMuted = z;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set muted ");
        sb.append(z);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "pause-on-hide")
    public final void setPauseOnHide(boolean z) {
        this.mPauseOnHide = z;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set pauseOnHide ");
        sb.append(z);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "rate")
    public final void setRate(int i) {
        this.mRate = i;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set rate ");
        sb.append(i);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "speed")
    public final void setSpeed(float f) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set speed ");
        sb.append(f);
        LLog.i(str, StringBuilderCache.release(sb));
        this.mSpeed = f;
    }

    private final void genericAsyncFetchResource(String str) {
        if (this.mGenericResourceFetcher == null) {
            getLynxContext().handleLynxError(new LynxError(30301, "AbsMediaEngineView can't get generic resource fetcher.", "An error occurred while attempting to get LynxGenericResourceFetcher. You can request Hybrid Container team to register such instance to fix this. If you are unable to resolve this issue, you can seek help from the client RD.", "error"));
            return;
        }
        TraceEvent.beginSection("AbsMediaEngineView.genericAsyncFetchResource");
        this.mRequestID = str.hashCode();
        final int i = this.mRequestID;
        LynxGenericResourceFetcher lynxGenericResourceFetcher = this.mGenericResourceFetcher;
        if (lynxGenericResourceFetcher != null) {
            lynxGenericResourceFetcher.fetchResourcePath(new LynxResourceRequest(str, LynxResourceRequest.LynxResourceType.LynxResourceTypeVideo), new LynxResourceCallback<String>(this) { // from class: X.0quB
                public final /* synthetic */ AbsMediaEngineView<T> LIZIZ;

                @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
                public final void onResponse(LynxResourceResponse<String> response) {
                    String data;
                    Intrinsics.checkNotNullParameter(response, "response");
                    TraceEvent.beginSection("AbsMediaEngineView.genericResourceResponseCallback");
                    if (i != this.LIZIZ.mRequestID) {
                        return;
                    }
                    this.LIZIZ.mRedirected = true;
                    if (response.getState() == LynxResourceResponse.ResponseState.SUCCESS && (data = response.getData()) != null && !StringsKt__StringsKt.isBlank(data)) {
                        AbsMediaEngineView<T> absMediaEngineView = this.LIZIZ;
                        String data2 = response.getData();
                        Intrinsics.checkNotNull(data2);
                        absMediaEngineView.onAsyncFetchResourceSuccess(data2);
                    } else {
                        this.LIZIZ.onAsyncFetchResourceFailure();
                    }
                    this.LIZIZ.sendEvent("redirect", new HashMap<>());
                    TraceEvent.endSection("AbsMediaEngineView.genericResourceResponseCallback");
                }

                {
                    this.LIZIZ = this;
                }
            });
        }
        TraceEvent.endSection("AbsMediaEngineView.genericAsyncFetchResource");
    }

    @LynxUIMethod
    public final void releaseFocus(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" invoke releaseFocus");
        LLog.i(str, StringBuilderCache.release(sb));
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ((LynxMediaEngineBaseView) this.mView).LIZ(this.mAudioFocusChangeListener);
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void requestFocus(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" invoke requestFocus");
        LLog.i(str, StringBuilderCache.release(sb));
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ((LynxMediaEngineBaseView) this.mView).LJ(this.mAudioFocusChangeListener);
        callback.invoke(0, javaOnlyMap);
    }

    @LynxProp(name = "domain")
    public final void setDomain(String str) {
        if (str != null) {
            this.mVideoChanged = !Intrinsics.areEqual(this.mDomain, str);
            this.mDomain = str;
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" set domain ");
            sb.append(str);
            LLog.i(str2, StringBuilderCache.release(sb));
        }
    }

    @LynxProp(name = "headers")
    public final void setHeaders(ReadableMap headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.mHeaders = headers;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set headers");
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "object-fit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.mObjectFit = objectFit;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set objectFit ");
        sb.append(objectFit);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "play-url")
    public final void setPlayUrl(String str) {
        if (str != null) {
            this.mVideoChanged = !Intrinsics.areEqual(this.mPlayUrl, str);
            this.mPlayUrl = str;
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" set playUrl ");
            sb.append(str);
            LLog.i(str2, StringBuilderCache.release(sb));
        }
    }

    @LynxProp(name = "player-type")
    public final void setPlayerType(String playerType) {
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        if (playerType.length() > 0) {
            this.mPlayerType = playerType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" set playerType ");
            sb.append(playerType);
            LLog.i(str, StringBuilderCache.release(sb));
        }
    }

    @LynxProp(name = "preload-key")
    public final void setPreloadKey(String preloadKey) {
        Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        this.mPreloadKey = preloadKey;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set preloadKey ");
        sb.append(preloadKey);
        LLog.i(str, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "resolution")
    public final void setResolution(String str) {
        if (str != null) {
            this.mResolution = str;
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" set resolution ");
            sb.append(str);
            LLog.i(str2, StringBuilderCache.release(sb));
        }
    }

    @LynxProp(name = "token")
    public final void setToken(String str) {
        if (str != null) {
            this.mToken = str;
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" set token ");
            sb.append(str);
            LLog.i(str2, StringBuilderCache.release(sb));
        }
    }

    @LynxProp(name = "vid")
    public final void setVid(String str) {
        if (str != null) {
            this.mVideoChanged = !Intrinsics.areEqual(this.mVid, str);
            this.mVid = str;
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" set vid ");
            sb.append(str);
            LLog.i(str2, StringBuilderCache.release(sb));
        }
    }

    @LynxProp(name = "video-model")
    public final void setVideoModel(String str) {
        if (str != null) {
            this.mVideoChanged = !Intrinsics.areEqual(this.mVideoModel, str);
            this.mVideoModel = str;
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" set media model ");
            sb.append(str);
            LLog.i(str2, StringBuilderCache.release(sb));
        }
    }

    @LynxProp(name = "sub-tag")
    public final void setVideoSubTag(String str) {
        this.mSubTag = str;
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set subTag ");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        LLog.i(str2, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "tag")
    public final void setVideoTag(String str) {
        this.mTag = str;
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set tag ");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        LLog.i(str2, StringBuilderCache.release(sb));
    }

    @LynxProp(name = "volume")
    public final void setVolume(float f) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" set volume ");
        sb.append(f);
        LLog.i(str, StringBuilderCache.release(sb));
        if (f >= 0.0f && f < 1.0f) {
            this.mVolume = f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsMediaEngineView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "AbsMediaEngineView";
        this.mVid = "";
        this.mToken = "";
        this.mDomain = "";
        this.mVideoModel = "";
        this.mPlayUrl = "";
        this.mObjectFit = "contain";
        this.mTag = "x-media-engine";
        this.mSubTag = "";
        this.mAutoPrepare = true;
        this.mPreloadKey = "";
        this.mVolume = 1.0f;
        this.mSpeed = 1.0f;
        this.mRate = 167;
        this.mPlayerType = "default";
        this.mResolution = "auto";
        this.mResourceService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<ILynxResourceService>() { // from class: com.bytedance.lynx.media.AbsMediaEngineView$mResourceService$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ILynxResourceService invoke() {
                return (ILynxResourceService) LynxServiceCenter.inst().getService(ILynxResourceService.class);
            }
        });
        this.mAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: X.1Gqv
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                AbsMediaEngineView.m597mAudioFocusChangeListener$lambda0(this.a, i);
            }
        };
        this.mediaSrcType = MediaSrcType.UNSUPPORTED;
    }

    private final void legacyAsyncFetchResource(String str) {
        if (getMResourceService() == null) {
            getLynxContext().handleLynxError(new LynxError(32103, "AbsMediaEngineView can't get resource service.", "An error occurred while attempting to get ILynxResourceService. You can call LynxServiceCenter.register(ILynxResourceService::class.java, YourResourceServiceClass) to fix this. If you are unable to resolve this issue, you can seek help from the client RD.", "error"));
            return;
        }
        TraceEvent.beginSection("AbsMediaEngineView.legacyAsyncFetchResource");
        LynxResourceServiceRequestParams lynxResourceServiceRequestParams = new LynxResourceServiceRequestParams();
        Boolean bool = Boolean.TRUE;
        lynxResourceServiceRequestParams.setEnableMemoryCache(bool);
        lynxResourceServiceRequestParams.setEnableRequestReuse(bool);
        lynxResourceServiceRequestParams.setResourceScene(LynxResourceServiceRequestParams.LynxServiceScene.LYNX_VIDEO);
        this.mRequestID = str.hashCode();
        final int i = this.mRequestID;
        ILynxResourceService mResourceService = getMResourceService();
        Intrinsics.checkNotNull(mResourceService);
        mResourceService.fetchResourceAsync(str, lynxResourceServiceRequestParams, new LynxResourceServiceCallback(this) { // from class: X.0qsM
            public final /* synthetic */ AbsMediaEngineView<T> LIZIZ;

            @Override // com.lynx.tasm.service.LynxResourceServiceCallback
            public final void onResponse(ILynxResourceServiceResponse response) {
                String filePath;
                Intrinsics.checkNotNullParameter(response, "response");
                super.onResponse(response);
                TraceEvent.beginSection("AbsMediaEngineView.ResourceResponseCallback");
                if (i != this.LIZIZ.mRequestID) {
                    return;
                }
                this.LIZIZ.mRedirected = true;
                Boolean boolIsSucceed = response.isSucceed();
                Intrinsics.checkNotNullExpressionValue(boolIsSucceed, "response.isSucceed");
                if (boolIsSucceed.booleanValue() && (filePath = response.getFilePath()) != null && !StringsKt__StringsKt.isBlank(filePath)) {
                    AbsMediaEngineView<T> absMediaEngineView = this.LIZIZ;
                    String filePath2 = response.getFilePath();
                    Intrinsics.checkNotNull(filePath2);
                    absMediaEngineView.onAsyncFetchResourceSuccess(filePath2);
                } else {
                    this.LIZIZ.onAsyncFetchResourceFailure();
                }
                this.LIZIZ.sendEvent("redirect", new HashMap<>());
                TraceEvent.endSection("AbsMediaEngineView.ResourceResponseCallback");
            }

            {
                this.LIZIZ = this;
            }
        });
        TraceEvent.endSection("AbsMediaEngineView.legacyAsyncFetchResource");
    }

    private final void parseVideoSrc(Map<String, Object> map) {
        if (this.mVideoModel.length() > 0) {
            map.put("video_model", this.mVideoModel);
            this.mediaSrcType = MediaSrcType.VIDEO_MODEL;
            return;
        }
        if (this.mVid.length() > 0) {
            map.put("video_id", this.mVid);
            if (this.mDomain.length() > 0) {
                map.put("domain", this.mDomain);
            }
            if (this.mToken.length() > 0) {
                map.put("token", this.mToken);
            }
            this.mediaSrcType = MediaSrcType.VIDEO_ID;
            return;
        }
        if (this.mPlayUrl.length() <= 0) {
            return;
        }
        map.put("play_url", this.mPlayUrl);
        this.mediaSrcType = MediaSrcType.PLAY_URL;
    }

    private final void extendPlayParams(Map<String, Object> map) {
        map.put("muted", Boolean.valueOf(this.mMuted));
        map.put("loop", Boolean.valueOf(this.mLoop));
        map.put("inittime", Integer.valueOf(this.mInitTime));
        map.put("objectfit", this.mObjectFit);
        String str = this.mTag;
        if (str != null) {
            map.put("tag", str);
        }
        String str2 = this.mSubTag;
        if (str2 != null) {
            map.put("sub_tag", str2);
        }
        map.put("preload-key", this.mPreloadKey);
        map.put("cache-size", Integer.valueOf(this.mCacheSize));
        map.put("auto_prepare", Boolean.valueOf(this.mAutoPrepare));
        map.put("volume", Float.valueOf(this.mVolume));
        map.put("speed", Float.valueOf(this.mSpeed));
        ReadableMap readableMap = this.mHeaders;
        if (readableMap != null) {
            map.put("headers", readableMap);
        }
        map.put("progress_update_interval", Integer.valueOf(this.mRate));
        map.put("player-type", this.mPlayerType);
        map.put("resolution", this.mResolution);
    }

    private final Pair<Object, IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType> parseEncodedString(String str) throws NumberFormatException {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "@encode(", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, ")", false, 2, null)) {
            String strRemoveSuffix = StringsKt__StringsKt.removeSuffix(StringsKt__StringsKt.removePrefix(str, (CharSequence) "@encode("), (CharSequence) ")");
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strRemoveSuffix, Constants.ACCEPT_TIME_SEPARATOR_SP, 0, false, 6, (Object) null);
            if (iLastIndexOf$default != -1) {
                String strSubstring = strRemoveSuffix.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = strRemoveSuffix.substring(iLastIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                String string = StringsKt__StringsKt.trim((CharSequence) strSubstring2).toString();
                int iHashCode = string.hashCode();
                if (iHashCode != 102) {
                    if (iHashCode != 105) {
                        if (iHashCode != 108) {
                            if (iHashCode == 90613 && string.equals("[c]")) {
                                return new Pair<>(strSubstring, IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType.TYPE_STRING);
                            }
                        } else if (string.equals("l")) {
                            return new Pair<>(Long.valueOf(Long.parseLong(strSubstring)), IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType.TYPE_LONG);
                        }
                    } else if (string.equals("i")) {
                        return new Pair<>(Integer.valueOf(Integer.parseInt(strSubstring)), IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType.TYPE_INT);
                    }
                } else if (string.equals("f")) {
                    return new Pair<>(Float.valueOf(Float.parseFloat(strSubstring)), IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType.TYPE_FLOAT);
                }
            }
        }
        return null;
    }

    @LynxProp(name = "player-option")
    public final void setPlayerOption(ReadableMap readableMap) throws NumberFormatException {
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator;
        this.mPlayerOptions = new HashMap<>();
        if (readableMap != null && (readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator()) != null) {
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String key = readableMapKeySetIteratorKeySetIterator.nextKey();
                try {
                    String string = readableMap.getString(key);
                    Intrinsics.checkNotNullExpressionValue(string, "options.getString(key)");
                    Pair<Object, IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType> encodedString = parseEncodedString(string);
                    if (encodedString != null) {
                        HashMap<Integer, Pair<Object, IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType>> map = this.mPlayerOptions;
                        Intrinsics.checkNotNull(map);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        map.put(Integer.valueOf(Integer.parseInt(key)), encodedString);
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.med.abs60", "seplaopt2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    LynxContext lynxContext = getLynxContext();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to parse the ");
                    sb.append(key);
                    sb.append(" field in player-option during the attempt. ");
                    lynxContext.handleLynxError(new LynxError(990100, StringBuilderCache.release(sb), "Please check if the types match.", "error"));
                }
            }
        }
        String str = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getSign());
        sb2.append(" set playerOptions");
        LLog.i(str, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        ReadableMap readableMap;
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator;
        TraceEvent.beginSection("AbsMediaEngineView.afterPropsUpdated");
        super.afterPropsUpdated(stylesDiffMap);
        if (this.mVideoChanged) {
            ((LynxMediaEngineBaseView) this.mView).LJFF();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            parseVideoSrc(linkedHashMap);
            if (this.mediaSrcType == MediaSrcType.UNSUPPORTED) {
                sendEvent("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("errorMsg", "unsupported src type"), TuplesKt.to("errorCode", -1)));
                this.mVideoChanged = false;
                return;
            }
            extendPlayParams(linkedHashMap);
            this.mCachedPlayParams = linkedHashMap;
            if (!getSkipRedirection() && this.mediaSrcType == MediaSrcType.PLAY_URL) {
                this.mRedirected = false;
                Object obj = linkedHashMap.get("play_url");
                if (obj != null) {
                    asyncFetchResource((String) obj);
                    this.mVideoChanged = false;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.mRedirected = true;
            updateViewParams$default(this, null, null, 3, null);
            this.mVideoChanged = false;
            sendEvent("redirect", new HashMap<>());
        } else if (stylesDiffMap != null && (readableMap = stylesDiffMap.mBackingMap) != null && (readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator()) != null) {
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                if (strNextKey != null) {
                    switch (strNextKey.hashCode()) {
                        case -1600030548:
                            if (!strNextKey.equals("resolution")) {
                                break;
                            } else if (!this.mRedirected) {
                                Map<String, Object> map = this.mCachedPlayParams;
                                if (map == null) {
                                    break;
                                } else {
                                    map.put("resolution", this.mResolution);
                                    break;
                                }
                            } else {
                                ((LynxMediaEngineBaseView) this.mView).setResolution(this.mResolution);
                                break;
                            }
                        case 3327652:
                            if (!strNextKey.equals("loop")) {
                                break;
                            } else if (!this.mRedirected) {
                                Map<String, Object> map2 = this.mCachedPlayParams;
                                if (map2 == null) {
                                    break;
                                } else {
                                    map2.put("loop", Boolean.valueOf(this.mLoop));
                                    break;
                                }
                            } else {
                                ((LynxMediaEngineBaseView) this.mView).setLoop(this.mLoop);
                                break;
                            }
                        case 104264043:
                            if (!strNextKey.equals("muted")) {
                                break;
                            } else if (!this.mRedirected) {
                                Map<String, Object> map3 = this.mCachedPlayParams;
                                if (map3 == null) {
                                    break;
                                } else {
                                    map3.put("muted", Boolean.valueOf(this.mMuted));
                                    break;
                                }
                            } else {
                                ((LynxMediaEngineBaseView) this.mView).setMuted(this.mMuted);
                                break;
                            }
                        case 109641799:
                            if (!strNextKey.equals("speed")) {
                                break;
                            } else if (!this.mRedirected) {
                                Map<String, Object> map4 = this.mCachedPlayParams;
                                if (map4 == null) {
                                    break;
                                } else {
                                    map4.put("speed", Float.valueOf(this.mSpeed));
                                    break;
                                }
                            } else {
                                ((LynxMediaEngineBaseView) this.mView).setSpeed(this.mSpeed);
                                break;
                            }
                    }
                }
            }
        }
        TraceEvent.endSection("AbsMediaEngineView.afterPropsUpdated");
    }

    private final void updateViewParams(Function0<Unit> function0, Function0<Unit> function02) {
        if (function0 != null) {
            function0.invoke();
        }
        Map<String, Object> map = this.mCachedPlayParams;
        if (map != null) {
            ((LynxMediaEngineBaseView) this.mView).setPlayParams(MapsKt__MapsKt.toMap(map));
        }
        C14J4 c14j4 = new C14J4(this);
        ((LynxMediaEngineBaseView) this.mView).setVideoEngineCallback(c14j4);
        ((LynxMediaEngineBaseView) this.mView).setVideoEngineInfoListener(c14j4);
        ((LynxMediaEngineBaseView) this.mView).setMediaVideoEngineCallback(c14j4);
        HashMap<Integer, Pair<Object, IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType>> map2 = this.mPlayerOptions;
        if (map2 != null) {
            ((LynxMediaEngineBaseView) this.mView).setPlayOptions(map2);
        }
        if (function02 != null) {
            function02.invoke();
        }
    }

    @LynxUIMethod
    public final void pause(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" invoke pause");
        LLog.i(str, StringBuilderCache.release(sb));
        ((LynxMediaEngineBaseView) this.mView).LIZIZ(generateInvocationCallback(callback));
    }

    @LynxUIMethod
    public final void prepare(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!checkRedirected(callback)) {
            return;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" invoke prepare");
        LLog.i(str, StringBuilderCache.release(sb));
        ((LynxMediaEngineBaseView) this.mView).LIZJ(generateInvocationCallback(callback));
    }

    @LynxUIMethod
    public final void stop(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" invoke stop");
        LLog.i(str, StringBuilderCache.release(sb));
        LynxMediaEngineBaseView lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this.mView;
        InterfaceC2343931GiK interfaceC2343931GiKGenerateInvocationCallback = generateInvocationCallback(callback);
        IVideoEnginePlayable iVideoEnginePlayable = lynxMediaEngineBaseView.a;
        if (iVideoEnginePlayable != null) {
            LLog.i("LynxMediaEngineBaseView", "invoke stop");
            iVideoEnginePlayable.LIZIZ(interfaceC2343931GiKGenerateInvocationCallback);
        }
    }

    /* renamed from: mAudioFocusChangeListener$lambda-0, reason: not valid java name */
    public static final void m597mAudioFocusChangeListener$lambda0(AbsMediaEngineView this$0, int i) {
        IVideoEnginePlayable iVideoEnginePlayable;
        LynxMediaEngineBaseView lynxMediaEngineBaseView;
        IVideoEnginePlayable iVideoEnginePlayable2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != -2) {
            if (i != -1) {
                if (i == 1 && (lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this$0.mView) != null && (iVideoEnginePlayable2 = lynxMediaEngineBaseView.a) != null) {
                    LLog.i("LynxMediaEngineBaseView", "invoke play");
                    iVideoEnginePlayable2.LJIIIZ(null);
                    return;
                }
                return;
            }
            LynxMediaEngineBaseView lynxMediaEngineBaseView2 = (LynxMediaEngineBaseView) this$0.mView;
            if (lynxMediaEngineBaseView2 == null || (iVideoEnginePlayable = lynxMediaEngineBaseView2.a) == null) {
                return;
            }
            LLog.i("LynxMediaEngineBaseView", "invoke stop");
            iVideoEnginePlayable.LIZIZ(null);
            return;
        }
        LynxMediaEngineBaseView lynxMediaEngineBaseView3 = (LynxMediaEngineBaseView) this$0.mView;
        if (lynxMediaEngineBaseView3 == null) {
            return;
        }
        lynxMediaEngineBaseView3.LIZIZ(null);
    }

    @LynxUIMethod
    public final void getDuration(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (checkRedirected(callback) && checkPrepareInvoked(callback)) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" invoke getDuration");
            LLog.i(str, StringBuilderCache.release(sb));
            LynxMediaEngineBaseView lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this.mView;
            C1GZW c1gzw = new C1GZW(callback);
            lynxMediaEngineBaseView.getClass();
            LLog.i("LynxMediaEngineBaseView", "invoke getDuration");
            IVideoEnginePlayable iVideoEnginePlayable = lynxMediaEngineBaseView.a;
            if (iVideoEnginePlayable != null) {
                iVideoEnginePlayable.LIZJ(c1gzw);
            }
        }
    }

    @LynxUIMethod
    public final void play(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (checkRedirected(callback) && checkPrepareInvoked(callback)) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" invoke play");
            LLog.i(str, StringBuilderCache.release(sb));
            LynxMediaEngineBaseView lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this.mView;
            InterfaceC2343931GiK interfaceC2343931GiKGenerateInvocationCallback = generateInvocationCallback(callback);
            IVideoEnginePlayable iVideoEnginePlayable = lynxMediaEngineBaseView.a;
            if (iVideoEnginePlayable != null) {
                LLog.i("LynxMediaEngineBaseView", "invoke play");
                iVideoEnginePlayable.LJIIIZ(interfaceC2343931GiKGenerateInvocationCallback);
            }
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (checkRedirected(callback) && checkPrepareInvoked(callback)) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSign());
            sb.append(" invoke seek");
            LLog.i(str, StringBuilderCache.release(sb));
            long j = params.getLong("position");
            if (params.hasKey("play")) {
                z = params.getBoolean("play");
            } else {
                z = false;
            }
            LynxMediaEngineBaseView lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this.mView;
            InterfaceC2343931GiK interfaceC2343931GiKGenerateInvocationCallback = generateInvocationCallback(callback);
            IVideoEnginePlayable iVideoEnginePlayable = lynxMediaEngineBaseView.a;
            if (iVideoEnginePlayable != null) {
                LLog.i("LynxMediaEngineBaseView", "invoke seek");
                iVideoEnginePlayable.LJI(j, z, interfaceC2343931GiKGenerateInvocationCallback);
            }
        }
    }

    @Override // X.InterfaceC961070b0Y
    public void sendEvent(String eventName, Map<String, ? extends Object> data) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateViewParams$default(AbsMediaEngineView absMediaEngineView, Function0 function0, Function0 function02, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            if ((i & 2) != 0) {
                function02 = null;
            }
            absMediaEngineView.updateViewParams(function0, function02);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateViewParams");
    }
}
