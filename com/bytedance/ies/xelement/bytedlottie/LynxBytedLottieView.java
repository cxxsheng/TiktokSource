package com.bytedance.ies.xelement.bytedlottie;

import X.C1559630qZy;
import X.C1903870zXC;
import X.C1904230zXm;
import X.C1904300zXt;
import X.C1904310zXu;
import X.C1904530zYG;
import X.InterfaceC1148280fsV;
import X.InterfaceC1903780zX3;
import X.InterfaceC1903800zX5;
import X.InterfaceC1903900zXF;
import X.InterfaceC1904290zXs;
import Y.ACallableS22S1100000_37;
import Y.ARunnableS373S0100000_37;
import Y.AUListenerS221S0100000_37;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.PerformanceTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceFrom;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.datasource.BaseBitmapReferenceDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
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
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.service.ILynxTrailService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes32.dex */
public final class LynxBytedLottieView extends LynxUI<LottieAnimationView> implements InterfaceC1148280fsV {
    public static final C1904300zXt Companion = new Object() { // from class: X.0zXt
    };
    public String bid;
    public InterfaceC1903800zX5 compositionReadyListener;
    public boolean filterImage;
    public C1904230zXm fpsMeter;
    public volatile boolean isDestroyed;
    public LottieComposition lottieComposition;
    public final C1904310zXu lottieMonitor;
    public String lottieUrl;
    public String mAnimationUUID;
    public boolean mAutoPlay;
    public boolean mCancelPlay;
    public int mCurrFrame;
    public int mCurrLoop;
    public int mEndFrame;
    public boolean mHasReportMotionEvent;
    public boolean mIsEnableAnimationUpdater;
    public boolean mIsFetchImagesSuccess;
    public boolean mIsOnlyLocal;
    public boolean mIsResourceFromLocal;
    public boolean mKeepLastFrame;
    public IXResourceLoader<XResourceLoadInfo> mResourceLoader;
    public boolean mSetPlay;
    public String mSrcDir;
    public int mStartFrame;
    public int mTotalFrame;
    public ReadableMap polyfillMap;
    public ArrayList<CloseableReference<?>> refList;
    public XResourceFrom resourceFrom;
    public Set<String> supportedEvents;
    public final List<Integer> trackedFramesArray;
    public final HashSet<Integer> trackedFramesSentSet;
    public boolean useResourceImg;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        UIThreadUtils.runOnUiThreadImmediately(new ARunnableS373S0100000_37(this, 16));
    }

    public final void playLottie() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.mView;
        if (lottieAnimationView != null) {
            this.trackedFramesSentSet.clear();
            lottieAnimationView.playAnimation();
        }
    }

    private final void clearLottieStatus() {
        if (this.mSrcDir != null) {
            this.mSrcDir = null;
            this.mIsFetchImagesSuccess = true;
            ((LottieAnimationView) this.mView).setImageDrawable(null);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.mView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageAssetDelegate(null);
                lottieAnimationView.cancelAnimation();
            }
        }
    }

    private final void closeRef() {
        Iterator<CloseableReference<?>> it = this.refList.iterator();
        while (it.hasNext()) {
            CloseableReference.closeSafely(it.next());
        }
        this.refList.clear();
    }

    private final boolean enableMotionEventReport() {
        String strStringValueForTrailKey;
        ILynxTrailService iLynxTrailService = (ILynxTrailService) LynxServiceCenter.inst().getService(ILynxTrailService.class);
        if (iLynxTrailService != null) {
            strStringValueForTrailKey = iLynxTrailService.stringValueForTrailKey("enable_motion_ui_report");
        } else {
            strStringValueForTrailKey = null;
        }
        return Intrinsics.areEqual(strStringValueForTrailKey, "true");
    }

    private final boolean isHuaweiAndroidNDevices() {
        if (Build.VERSION.SDK_INT == 24 && StringsKt__StringsJVMKt.equals("huawei", Build.MANUFACTURER, true)) {
            return true;
        }
        return false;
    }

    private final void polyfillComposition() {
        ReadableMap readableMap;
        LottieComposition lottieComposition = this.lottieComposition;
        if (lottieComposition != null && (readableMap = this.polyfillMap) != null) {
            fetchPolyfillBitmap(lottieComposition, readableMap, new InterfaceC1903780zX3<String>() { // from class: X.0zXk
                @Override // X.InterfaceC1903780zX3
                public final void onFailed() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch polyfill bitmap ");
                    sb.append(this.LIZ.polyfillMap);
                    sb.append(" failed");
                    String strRelease = StringBuilderCache.release(sb);
                    LynxBytedLottieView lynxBytedLottieView = this.LIZ;
                    lynxBytedLottieView.sendLottieEvent("error", lynxBytedLottieView.getLottieErrorEventParams(1, strRelease));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetch polyfill Bitmap mSrcUrl=");
                    sb2.append(this.LIZ.mSrcDir);
                    sb2.append(", filePath=");
                    sb2.append(this.LIZ.polyfillMap);
                    sb2.append(" not exists.");
                    LLog.e("byted-lottie", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1903780zX3
                public final void onSuccess(String t2) {
                    int frame;
                    float durationFrames;
                    LottieComposition composition;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    LynxBytedLottieView lynxBytedLottieView = this.LIZ;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) lynxBytedLottieView.mView;
                    if (lottieAnimationView != null) {
                        frame = lottieAnimationView.getFrame();
                    } else {
                        frame = 0;
                    }
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.LIZ.mView;
                    if (lottieAnimationView2 != null && (composition = lottieAnimationView2.getComposition()) != null) {
                        durationFrames = composition.getDurationFrames();
                    } else {
                        durationFrames = 0.0f;
                    }
                    int i = (int) durationFrames;
                    LynxBytedLottieView lynxBytedLottieView2 = this.LIZ;
                    lynxBytedLottieView.sendLottieEvent("ready", lynxBytedLottieView.getAnimationEventParams(frame, i, lynxBytedLottieView2.mCurrLoop, lynxBytedLottieView2.mAnimationUUID));
                    LynxBytedLottieView lynxBytedLottieView3 = this.LIZ;
                    lynxBytedLottieView3.lottieMonitor.LIZ(lynxBytedLottieView3.lottieUrl);
                    LynxBytedLottieView lynxBytedLottieView4 = this.LIZ;
                    if (lynxBytedLottieView4.mAutoPlay && lynxBytedLottieView4.mIsFetchImagesSuccess) {
                        lynxBytedLottieView4.playLottie();
                    }
                }
            });
        }
    }

    private final void stopLottie() {
        LottieDrawable lottieDrawable;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.mView;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            Drawable drawable = lottieAnimationView.getDrawable();
            if ((drawable instanceof LottieDrawable) && (lottieDrawable = (LottieDrawable) drawable) != null) {
                lottieDrawable.stop();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReload() {
        super.onNodeReload();
        if (!this.mIsFetchImagesSuccess) {
            return;
        }
        if (this.mAutoPlay) {
            playLottie();
        } else {
            stopLottie();
            ((LottieAnimationView) this.mView).setFrame(this.mStartFrame);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.mAutoPlay && !this.mCancelPlay && !this.mSetPlay && this.mIsFetchImagesSuccess) {
            playLottie();
        }
        this.mSetPlay = false;
    }

    @LynxProp(defaultBoolean = false, name = "filter-image")
    public final void setFilterImage(boolean z) {
        this.filterImage = z;
    }

    @LynxProp(defaultBoolean = true, name = "keeplastframe")
    public final void setKeepLastFrame(boolean z) {
        this.mKeepLastFrame = z;
    }

    @LynxProp(defaultBoolean = false, name = "only-local")
    public final void setOnlyLocal(boolean z) {
        this.mIsOnlyLocal = z;
    }

    @LynxProp(name = "bid")
    public final void setBID(String businessID) {
        Intrinsics.checkNotNullParameter(businessID, "businessID");
        this.bid = businessID;
    }

    public final void setResourceLoader(IXResourceLoader<XResourceLoadInfo> loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.mResourceLoader = loader;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxBytedLottieView(LynxContext context) {
        this(context, "");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void asyncLoadLottie(String str) {
        new C1904530zYG(new ACallableS22S1100000_37(this, str, 10));
    }

    private final boolean isTrackedFrameValid(int i) {
        int i2 = this.mStartFrame;
        if (i > this.mEndFrame || i2 > i) {
            return false;
        }
        return true;
    }

    @Override // com.airbnb.lottie.ImageAssetDelegate
    public Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
        LLog.e("byted-lottie", "fetch bitmap should not be called!!!");
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        Set<String> setKeySet;
        super.setEvents(map);
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        this.supportedEvents = setKeySet;
    }

    @LynxProp(defaultBoolean = false, name = "ignore-attach-status")
    public final void setIgnoreAttachStatus(boolean z) {
        LynxBytedLottieAnimationView lynxBytedLottieAnimationView;
        T t2 = this.mView;
        if ((t2 instanceof LynxBytedLottieAnimationView) && (lynxBytedLottieAnimationView = (LynxBytedLottieAnimationView) t2) != null) {
            lynxBytedLottieAnimationView.setIgnoreAttachStatus(z);
        }
    }

    @LynxProp(name = "src-format")
    public final void setSrcFormat(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            clearLottieStatus();
            asyncLoadLottie(str);
        }
    }

    @LynxProp(name = "src-polyfill")
    public final void setSrcPolyfill(ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(readableMap, "readableMap");
        this.polyfillMap = readableMap;
        polyfillComposition();
    }

    @LynxProp(defaultInt = 0, name = "start-frame")
    public final void setStartFrame(int i) {
        this.mStartFrame = i;
        ((LottieAnimationView) this.mView).setMinFrame(i);
    }

    private final boolean hasHttpPrefix(String str) {
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            return false;
        }
        return true;
    }

    /* renamed from: reportMotionEvent$lambda-7, reason: not valid java name */
    public static final Map m501reportMotionEvent$lambda7(String str) {
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.put("component_name", "lottie-view");
        mapCreateMapBuilder.put("src", str);
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public final void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
        T t2 = this.mView;
        if (t2 != 0) {
            ((LynxBytedLottieAnimationView) t2).setMAutoPlay(z);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieAnimationView");
    }

    @LynxProp(defaultInt = -1, name = "end-frame")
    public final void setEndFrame(int i) {
        if (i < 0) {
            LLog.i("byted-lottie", "use negative end-frame, switch to MaxValue by default!!");
            this.mEndFrame = UserPublishActiveness.INVALID_VALUE;
            ((LottieAnimationView) this.mView).setMaxFrame(UserPublishActiveness.INVALID_VALUE);
        } else {
            this.mEndFrame = i;
            ((LottieAnimationView) this.mView).setMaxFrame(i);
        }
    }

    @LynxProp(defaultBoolean = false, name = "loop")
    public final void setLoop(boolean z) {
        if (z) {
            ((LottieAnimationView) this.mView).setRepeatCount(-1);
        } else {
            ((LottieAnimationView) this.mView).setRepeatCount(0);
        }
    }

    @LynxProp(defaultInt = 1, name = "loop-count")
    public final void setLoopCount(int i) {
        if (i <= 0) {
            ((LottieAnimationView) this.mView).setRepeatCount(-1);
        } else {
            ((LottieAnimationView) this.mView).setRepeatCount(i - 1);
        }
    }

    @LynxProp(name = "progress")
    public final void setProgress(float f) {
        if (f >= 0.0f || f <= 1.0f) {
            ((LottieAnimationView) this.mView).setProgress(f);
        }
    }

    @LynxProp(name = "auto-reverse")
    public final void setReverseMode(boolean z) {
        if (z) {
            ((LottieAnimationView) this.mView).setRepeatMode(2);
        } else {
            ((LottieAnimationView) this.mView).setRepeatMode(1);
        }
    }

    @LynxProp(name = "speed")
    public final void setSpeed(float f) {
        boolean z;
        ((LottieAnimationView) this.mView).setSpeed(f);
        if (f >= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.mKeepLastFrame = z;
    }

    /* renamed from: destroy$lambda-26, reason: not valid java name */
    public static final void m491destroy$lambda26(LynxBytedLottieView this$0) {
        LynxBytedLottieAnimationView lynxBytedLottieAnimationView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((LottieAnimationView) this$0.mView).removeAllAnimatorListeners();
        ((LottieAnimationView) this$0.mView).removeAllUpdateListeners();
        ((LottieAnimationView) this$0.mView).removeAllLottieOnCompositionLoadedListener();
        ((LottieAnimationView) this$0.mView).cancelAnimation();
        synchronized (this$0) {
            this$0.closeRef();
            T t2 = this$0.mView;
            if (t2 instanceof LynxBytedLottieAnimationView) {
                lynxBytedLottieAnimationView = (LynxBytedLottieAnimationView) t2;
            } else {
                lynxBytedLottieAnimationView = null;
            }
            if (lynxBytedLottieAnimationView != null) {
                lynxBytedLottieAnimationView.setDestroyed(true);
            }
            this$0.isDestroyed = true;
        }
    }

    private final void reportMotionEvent(final String str) {
        if (str != null && str.length() != 0 && this.mContext != null && !this.mHasReportMotionEvent && enableMotionEventReport()) {
            this.mHasReportMotionEvent = true;
            LynxEventReporter.onEvent("lynxsdk_motion_ui_event", this.mContext.getInstanceId(), new LynxEventReporter.PropsBuilder() { // from class: X.0zXr
                @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                public final Map build() {
                    return LynxBytedLottieView.m501reportMotionEvent$lambda7(str);
                }
            });
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public LynxBytedLottieAnimationView createView(Context context) {
        boolean z;
        final LynxBytedLottieAnimationView lynxBytedLottieAnimationView = new LynxBytedLottieAnimationView(context);
        if (!isHuaweiAndroidNDevices()) {
            z = true;
        } else {
            z = false;
        }
        lynxBytedLottieAnimationView.useHardwareAcceleration(z);
        lynxBytedLottieAnimationView.enableMergePathsForKitKatAndAbove(true);
        lynxBytedLottieAnimationView.disableRecycleBitmap();
        lynxBytedLottieAnimationView.disableAsyncDraw();
        lynxBytedLottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0zXl
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                int frame;
                float durationFrames;
                LottieComposition composition;
                LynxBytedLottieView lynxBytedLottieView = this.a;
                LottieAnimationView view = lynxBytedLottieView.getView();
                if (view != null) {
                    frame = view.getFrame();
                } else {
                    frame = 0;
                }
                LottieAnimationView view2 = this.a.getView();
                if (view2 != null && (composition = view2.getComposition()) != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                int i = (int) durationFrames;
                LynxBytedLottieView lynxBytedLottieView2 = this.a;
                lynxBytedLottieView.sendLottieEvent("cancel", lynxBytedLottieView.getAnimationEventParams(frame, i, lynxBytedLottieView2.mCurrLoop, lynxBytedLottieView2.mAnimationUUID));
                this.a.trackedFramesSentSet.clear();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                float durationFrames;
                LottieComposition composition;
                LynxBytedLottieView lynxBytedLottieView = this.a;
                int frame = 0;
                lynxBytedLottieView.mCurrLoop = 0;
                LottieAnimationView view = lynxBytedLottieView.getView();
                if (view != null) {
                    frame = view.getFrame();
                }
                LottieAnimationView view2 = this.a.getView();
                if (view2 != null && (composition = view2.getComposition()) != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                int i = (int) durationFrames;
                LynxBytedLottieView lynxBytedLottieView2 = this.a;
                lynxBytedLottieView.sendLottieEvent("start", lynxBytedLottieView.getAnimationEventParams(frame, i, lynxBytedLottieView2.mCurrLoop, lynxBytedLottieView2.mAnimationUUID));
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) throws JSONException {
                int frame;
                float durationFrames;
                Float fValueOf;
                Float fValueOf2;
                float minFrame;
                LottieAnimationView view = this.a.getView();
                if (view != null) {
                    LynxBytedLottieView lynxBytedLottieView = this.a;
                    boolean z2 = lynxBytedLottieView.mKeepLastFrame;
                    LottieAnimationView view2 = lynxBytedLottieView.getView();
                    if (z2) {
                        minFrame = view2.getMaxFrame();
                    } else {
                        minFrame = view2.getMinFrame();
                    }
                    view.setFrame((int) minFrame);
                }
                LynxBytedLottieView lynxBytedLottieView2 = this.a;
                LottieAnimationView view3 = lynxBytedLottieView2.getView();
                if (view3 != null) {
                    frame = view3.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = this.a.getView().getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                int i = (int) durationFrames;
                LynxBytedLottieView lynxBytedLottieView3 = this.a;
                lynxBytedLottieView2.sendLottieEvent("completion", lynxBytedLottieView2.getAnimationEventParams(frame, i, lynxBytedLottieView3.mCurrLoop, lynxBytedLottieView3.mAnimationUUID));
                LynxBytedLottieView lynxBytedLottieView4 = this.a;
                C1904310zXu c1904310zXu = lynxBytedLottieView4.lottieMonitor;
                String str = lynxBytedLottieView4.lottieUrl;
                String str2 = lynxBytedLottieView4.bid;
                Float fValueOf3 = Float.valueOf(lynxBytedLottieView4.fpsMeter.LIZ());
                LottieComposition lottieComposition = this.a.lottieComposition;
                Float fValueOf4 = null;
                if (lottieComposition != null) {
                    fValueOf = Float.valueOf(lottieComposition.getFrameRate());
                } else {
                    fValueOf = null;
                }
                LottieComposition lottieComposition2 = this.a.lottieComposition;
                if (lottieComposition2 != null) {
                    fValueOf2 = Float.valueOf(lottieComposition2.getDurationFrames());
                } else {
                    fValueOf2 = null;
                }
                LottieComposition lottieComposition3 = this.a.lottieComposition;
                if (lottieComposition3 != null) {
                    fValueOf4 = Float.valueOf(lottieComposition3.getDuration());
                }
                c1904310zXu.LIZJ(str, str2, fValueOf3, fValueOf, fValueOf2, fValueOf4, Boolean.FALSE);
                this.a.trackedFramesSentSet.clear();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) throws JSONException {
                int frame;
                float durationFrames;
                Float fValueOf;
                Float fValueOf2;
                LynxBytedLottieView lynxBytedLottieView = this.a;
                lynxBytedLottieView.mCurrLoop++;
                LottieAnimationView view = lynxBytedLottieView.getView();
                if (view != null) {
                    frame = view.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = this.a.getView().getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                int i = (int) durationFrames;
                LynxBytedLottieView lynxBytedLottieView2 = this.a;
                lynxBytedLottieView.sendLottieEvent("repeat", lynxBytedLottieView.getAnimationEventParams(frame, i, lynxBytedLottieView2.mCurrLoop, lynxBytedLottieView2.mAnimationUUID));
                this.a.trackedFramesSentSet.clear();
                LynxBytedLottieView lynxBytedLottieView3 = this.a;
                C1904310zXu c1904310zXu = lynxBytedLottieView3.lottieMonitor;
                String str = lynxBytedLottieView3.lottieUrl;
                String str2 = lynxBytedLottieView3.bid;
                Float fValueOf3 = Float.valueOf(lynxBytedLottieView3.fpsMeter.LIZ());
                LottieComposition lottieComposition = this.a.lottieComposition;
                Float fValueOf4 = null;
                if (lottieComposition != null) {
                    fValueOf = Float.valueOf(lottieComposition.getFrameRate());
                } else {
                    fValueOf = null;
                }
                LottieComposition lottieComposition2 = this.a.lottieComposition;
                if (lottieComposition2 != null) {
                    fValueOf2 = Float.valueOf(lottieComposition2.getDurationFrames());
                } else {
                    fValueOf2 = null;
                }
                LottieComposition lottieComposition3 = this.a.lottieComposition;
                if (lottieComposition3 != null) {
                    fValueOf4 = Float.valueOf(lottieComposition3.getDuration());
                }
                c1904310zXu.LIZJ(str, str2, fValueOf3, fValueOf, fValueOf2, fValueOf4, Boolean.TRUE);
            }
        });
        lynxBytedLottieAnimationView.addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: X.0zXo
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                LynxBytedLottieView.m488createView$lambda1(this.LIZ, lynxBytedLottieAnimationView, lottieComposition);
            }
        });
        lynxBytedLottieAnimationView.addAnimatorUpdateListener(new AUListenerS221S0100000_37(this, 11));
        return lynxBytedLottieAnimationView;
    }

    @LynxProp(name = "json")
    public final void setJson(String str) {
        if (str != null && str.length() != 0) {
            this.lottieUrl = str;
            ((LottieAnimationView) this.mView).setImageAssetDelegate(this);
            this.compositionReadyListener = new C1903870zXC(this, str);
            LottieCompositionFactory.fromJsonStringAsync(str, null, this, this.compositionReadyListener);
            reportMotionEvent("json");
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        ImageView.ScaleType scaleType;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        if (Intrinsics.areEqual(objectFit, "cover")) {
            scaleType = ImageView.ScaleType.CENTER_CROP;
        } else if (Intrinsics.areEqual(objectFit, "contain")) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        } else {
            scaleType = ImageView.ScaleType.CENTER;
        }
        ((ImageView) this.mView).setScaleType(scaleType);
    }

    @LynxProp(name = "playstatus")
    public final void setPlayStatus(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual("play", status)) {
            playLottie();
            this.mSetPlay = true;
            this.mCancelPlay = false;
        } else {
            if (!Intrinsics.areEqual("pause", status)) {
                return;
            }
            ((LottieAnimationView) this.mView).cancelAnimation();
            this.mCancelPlay = true;
        }
    }

    public final void setSrcUrl(String str) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0) {
            String strSubstring = str.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            this.mSrcDir = strSubstring;
            ((LottieAnimationView) this.mView).setImageAssetDelegate(this);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uri is error:");
        sb.append(str);
        LLog.e("byted-lottie", StringBuilderCache.release(sb));
    }

    @LynxProp(name = "src")
    public final void setSrc(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load lottie: ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        TraceEvent.beginSection(strRelease);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            clearLottieStatus();
            ((LottieAnimationView) this.mView).setImageDrawable(null);
            synchronized (this) {
                closeRef();
            }
            ((LottieAnimationView) this.mView).setMinFrame(this.mStartFrame);
            ((LottieAnimationView) this.mView).setMaxFrame(this.mEndFrame);
            asyncLoadLottie(str);
            TraceEvent.endSection(strRelease);
            return;
        }
        TraceEvent.endSection(strRelease);
    }

    private final void loadLottie(final String str) {
        String strRedirectUrl;
        final String str2;
        String string;
        LynxBytedLottieAnimationView lynxBytedLottieAnimationView;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "./", false, 2, null)) {
            strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(getLynxContext(), str);
        } else {
            strRedirectUrl = str;
        }
        if (Intrinsics.areEqual(this.lottieUrl, strRedirectUrl)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start load lottie: ");
        sb.append(strRedirectUrl);
        LLog.i("byted-lottie", StringBuilderCache.release(sb));
        this.lottieUrl = strRedirectUrl;
        C1904310zXu c1904310zXu = this.lottieMonitor;
        if (strRedirectUrl != null) {
            c1904310zXu.LIZIZ.put(strRedirectUrl, Long.valueOf(System.currentTimeMillis()));
        } else {
            c1904310zXu.getClass();
        }
        String str3 = this.lottieUrl;
        this.compositionReadyListener = new C1903870zXC(this, str3);
        T t2 = this.mView;
        if ((t2 instanceof LynxBytedLottieAnimationView) && (lynxBytedLottieAnimationView = (LynxBytedLottieAnimationView) t2) != null) {
            lynxBytedLottieAnimationView.setSrcUrl(str3);
        }
        IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this.mResourceLoader;
        if (iXResourceLoader != null && (str2 = this.lottieUrl) != null) {
            this.resourceFrom = null;
            boolean zAreEqual = Intrinsics.areEqual(getProps().get("only-local"), Boolean.TRUE);
            this.mIsOnlyLocal = zAreEqual;
            if (zAreEqual) {
                string = Uri.parse(str2).buildUpon().appendQueryParameter("onlyLocal", ProfileManager.VERSION).build().toString();
            } else {
                string = str2;
            }
            Intrinsics.checkNotNullExpressionValue(string, "if (mIsOnlyLocal) Uri.pa…).toString() else safeSrc");
            iXResourceLoader.loadResource(string, new Function1<XResourceLoadInfo, Unit>(this, str2) { // from class: X.0zXj
                public final String a;
                public final WeakReference<LynxBytedLottieView> b;

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(XResourceLoadInfo xResourceLoadInfo) {
                    int i;
                    XResourceLoadInfo loadInfo = xResourceLoadInfo;
                    Intrinsics.checkNotNullParameter(loadInfo, "loadInfo");
                    LynxBytedLottieView lynxBytedLottieView = this.b.get();
                    if (lynxBytedLottieView != null) {
                        lynxBytedLottieView.setSrcUrl(this.a);
                        lynxBytedLottieView.useResourceImg = true;
                        lynxBytedLottieView.resourceFrom = loadInfo.getResourceFrom();
                        XResourceFrom resourceFrom = loadInfo.getResourceFrom();
                        if (resourceFrom == null) {
                            i = -1;
                        } else {
                            i = C1559660qa1.LIZ[resourceFrom.ordinal()];
                        }
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("load resource failed with unknown type: ");
                                    sb2.append(loadInfo.getResourceFrom());
                                    LLog.e("byted-lottie", StringBuilderCache.release(sb2));
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("load resource success from cdn: ");
                                    sb3.append(loadInfo.getResourcePath());
                                    LLog.i("byted-lottie", StringBuilderCache.release(sb3));
                                    String resourcePath = loadInfo.getResourcePath();
                                    if (resourcePath != null) {
                                        lynxBytedLottieView.mIsResourceFromLocal = false;
                                        LottieCompositionFactory.fromJsonFileAsync(resourcePath, null, lynxBytedLottieView, lynxBytedLottieView.compositionReadyListener);
                                    }
                                }
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("load resource success from gecko: ");
                                sb4.append(loadInfo.getResourcePath());
                                LLog.i("byted-lottie", StringBuilderCache.release(sb4));
                                String resourcePath2 = loadInfo.getResourcePath();
                                if (resourcePath2 != null) {
                                    lynxBytedLottieView.setSrcUrl(resourcePath2);
                                    lynxBytedLottieView.mIsResourceFromLocal = true;
                                    LottieCompositionFactory.fromJsonFileAsync(resourcePath2, null, lynxBytedLottieView, lynxBytedLottieView.compositionReadyListener);
                                }
                            }
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("load resource success from builtin: ");
                            sb5.append(loadInfo.getResourcePath());
                            LLog.i("byted-lottie", StringBuilderCache.release(sb5));
                            String resourcePath3 = loadInfo.getResourcePath();
                            if (resourcePath3 != null) {
                                lynxBytedLottieView.setSrcUrl(resourcePath3);
                                lynxBytedLottieView.mIsResourceFromLocal = true;
                                LottieCompositionFactory.fromJsonAssetAsync(lynxBytedLottieView.getLynxContext(), resourcePath3, null, lynxBytedLottieView, lynxBytedLottieView.compositionReadyListener);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }

                {
                    Intrinsics.checkNotNullParameter(this, "view");
                    Intrinsics.checkNotNullParameter(str2, "url");
                    this.a = str2;
                    this.b = new WeakReference<>(this);
                }
            }, new Function2<Throwable, Boolean, Unit>(this, str) { // from class: X.0wEA
                public final String a;
                public final WeakReference<LynxBytedLottieView> b;

                {
                    Intrinsics.checkNotNullParameter(this, "view");
                    Intrinsics.checkNotNullParameter(str, "url");
                    this.a = str;
                    this.b = new WeakReference<>(this);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(Throwable th, Boolean bool) {
                    Throwable throwable = th;
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    LynxBytedLottieView lynxBytedLottieView = this.b.get();
                    if (lynxBytedLottieView != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("request resource failed, errorMsg is \n ");
                        sb2.append(throwable.getMessage());
                        String strRelease = StringBuilderCache.release(sb2);
                        String str4 = "";
                        if (lynxBytedLottieView.mIsOnlyLocal) {
                            String str5 = lynxBytedLottieView.lottieUrl;
                            if (str5 != null) {
                                str4 = str5;
                            }
                            lynxBytedLottieView.handleErrorMsg(strRelease, str4, 4);
                        } else if (zBooleanValue) {
                            lynxBytedLottieView.legacySetSrc(this.a);
                        } else {
                            String str6 = lynxBytedLottieView.lottieUrl;
                            if (str6 != null) {
                                str4 = str6;
                            }
                            lynxBytedLottieView.handleErrorMsg(strRelease, str4, 1);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        legacySetSrc(str);
    }

    private final String redirectImage(String str) {
        String result;
        XResourceFrom xResourceFrom = this.resourceFrom;
        if (xResourceFrom != null) {
            int i = C1559630qZy.LIZ[xResourceFrom.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && !hasHttpPrefix(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.mSrcDir);
                        sb.append('/');
                        sb.append(str);
                        return StringBuilderCache.release(sb);
                    }
                    return str;
                }
                if (hasHttpPrefix(str)) {
                    result = ImageUrlRedirectUtils.redirectUrl(getLynxContext(), str);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.mSrcDir);
                    sb2.append('/');
                    sb2.append(str);
                    result = StringBuilderCache.release(sb2);
                }
                Intrinsics.checkNotNullExpressionValue(result, "result");
                if (hasHttpPrefix(result)) {
                    return result;
                }
                if (!StringsKt__StringsJVMKt.startsWith$default(result, "file:", false, 2, null)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("file:");
                    sb3.append(result);
                    result = StringBuilderCache.release(sb3);
                }
                Intrinsics.checkNotNullExpressionValue(result, "result");
                return result;
            }
            if (!hasHttpPrefix(str)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.mSrcDir);
                sb4.append('/');
                sb4.append(str);
                return StringBuilderCache.release(sb4);
            }
            return str;
        }
        return str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094 A[Catch: Exception -> 0x0138, TryCatch #0 {Exception -> 0x0138, blocks: (B:3:0x0003, B:5:0x0022, B:7:0x002c, B:11:0x003b, B:13:0x0043, B:14:0x0060, B:23:0x007b, B:25:0x0081, B:27:0x0087, B:28:0x008a, B:30:0x0094, B:32:0x00c0, B:33:0x00c4, B:17:0x0069, B:38:0x00eb, B:41:0x00f2, B:43:0x00fa, B:44:0x0103, B:46:0x0109, B:47:0x010c, B:20:0x0072, B:35:0x00e2), top: B:53:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f2 A[Catch: Exception -> 0x0138, TryCatch #0 {Exception -> 0x0138, blocks: (B:3:0x0003, B:5:0x0022, B:7:0x002c, B:11:0x003b, B:13:0x0043, B:14:0x0060, B:23:0x007b, B:25:0x0081, B:27:0x0087, B:28:0x008a, B:30:0x0094, B:32:0x00c0, B:33:0x00c4, B:17:0x0069, B:38:0x00eb, B:41:0x00f2, B:43:0x00fa, B:44:0x0103, B:46:0x0109, B:47:0x010c, B:20:0x0072, B:35:0x00e2), top: B:53:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void legacySetSrc(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.legacySetSrc(java.lang.String):void");
    }

    /* renamed from: asyncLoadLottie$lambda-5, reason: not valid java name */
    public static final LottieResult m487asyncLoadLottie$lambda5(LynxBytedLottieView this$0, String src) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(src, "$src");
        this$0.loadLottie(src);
        this$0.reportMotionEvent(src);
        return new LottieResult("");
    }

    private final void sendEvent(final String str, final Map<String, Object> map) {
        EventEmitter eventEmitter;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            final int sign = getSign();
            eventEmitter.sendCustomEvent(new LynxCustomEvent(str, sign) { // from class: X.0akB
                @Override // com.lynx.tasm.event.LynxCustomEvent
                public final String paramsName() {
                    return "detail";
                }

                @Override // com.lynx.tasm.event.LynxCustomEvent
                public final Map<String, Object> eventParams() {
                    return map;
                }
            });
        }
    }

    @LynxUIMethod
    public final void getCurrentFrame(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (callback != null) {
            callback.invoke(0, Integer.valueOf(this.mCurrFrame));
        }
    }

    public final Map<String, Object> getLottieErrorEventParams(int i, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", Integer.valueOf(i));
        linkedHashMap.put("msg", str);
        return linkedHashMap;
    }

    public final void sendLottieEvent(final String str, final Map<String, Object> map) {
        Set<String> set = this.supportedEvents;
        if (set != null && set.contains(str)) {
            if (UIThreadUtils.isOnUiThread()) {
                sendEvent(str, map);
            } else {
                UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.0zXp
                    @Override // java.lang.Runnable
                    public final void run() {
                        LynxBytedLottieView.m502sendLottieEvent$lambda21(this.a, str, map);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBytedLottieView(LynxContext context, String vid) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.mKeepLastFrame = true;
        this.mAutoPlay = true;
        this.mTotalFrame = -1;
        this.mIsEnableAnimationUpdater = true;
        this.mIsFetchImagesSuccess = true;
        this.mAnimationUUID = "";
        this.trackedFramesArray = new ArrayList();
        this.trackedFramesSentSet = new HashSet<>();
        this.lottieMonitor = new C1904310zXu(vid);
        this.fpsMeter = new C1904230zXm();
        this.bid = "";
        this.refList = new ArrayList<>();
        this.mEndFrame = UserPublishActiveness.INVALID_VALUE;
    }

    /* renamed from: createView$lambda-1$lambda-0, reason: not valid java name */
    public static final void m489createView$lambda1$lambda0(LynxBytedLottieView this$0, float f) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C1904230zXm c1904230zXm = this$0.fpsMeter;
        c1904230zXm.getClass();
        long jNanoTime = System.nanoTime();
        long j = c1904230zXm.LIZ;
        if (j != 0) {
            long[] jArr = c1904230zXm.LIZIZ;
            int i = c1904230zXm.LIZJ;
            jArr[i] = jNanoTime - j;
            c1904230zXm.LIZJ = i + 1;
            c1904230zXm.LIZLLL++;
        }
        c1904230zXm.LIZ = jNanoTime;
        int i2 = c1904230zXm.LIZJ;
        long[] jArr2 = c1904230zXm.LIZIZ;
        if (i2 == jArr2.length && jArr2.length != 0) {
            int length = jArr2.length;
            double d = 0.0d;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                d += jArr2[i3];
                c1904230zXm.LIZIZ[i4] = 0;
                i3++;
                i4++;
            }
            double d2 = c1904230zXm.LJ;
            c1904230zXm.LJ = ((d2 * (r2 - c1904230zXm.LIZJ)) + d) / c1904230zXm.LIZLLL;
            c1904230zXm.LIZJ = 0;
        }
    }

    @LynxUIMethod
    public final void getDuration(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            javaOnlyMap.putInt("data", (int) ((LottieAnimationView) t2).getDuration());
            callback.invoke(0, javaOnlyMap);
        } else {
            javaOnlyMap.putString("message", "view is not exist");
            callback.invoke(1, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void isAnimating(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        T t2 = this.mView;
        if (t2 != 0) {
            javaOnlyMap.putBoolean("data", ((LottieAnimationView) t2).isAnimating());
            callback.invoke(0, javaOnlyMap);
        } else {
            javaOnlyMap.putString("message", "view is not exist");
            callback.invoke(1, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void listenAnimationUpdate(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            javaOnlyMap.putBoolean("data", true);
            this.mIsEnableAnimationUpdater = params.getBoolean("isListen");
            callback.invoke(0, javaOnlyMap);
        } else {
            javaOnlyMap.putString("message", "view is not exist");
            callback.invoke(1, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void pause(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        T t2 = this.mView;
        if (t2 != 0) {
            try {
                ((LottieAnimationView) t2).pauseAnimation();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.lyn8", "pau", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void play(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.mAnimationUUID = string;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            try {
                playLottie();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.lyn8", "pl", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void resume(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.mAnimationUUID = string;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        T t2 = this.mView;
        if (t2 != 0) {
            try {
                ((LottieAnimationView) t2).resumeAnimation();
                callback.invoke(0, javaOnlyMap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.lyn8", "res3", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
            }
        } else {
            javaOnlyMap.putString("message", "view is not exist");
            callback.invoke(1, javaOnlyMap);
        }
        if (this.mView == 0) {
            javaOnlyMap.putString("message", "view is not exist");
            callback.invoke(1, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            stopLottie();
            ((LottieAnimationView) this.mView).setFrame(params.getInt("frame"));
            callback.invoke(0, javaOnlyMap);
        } else {
            javaOnlyMap.putString("message", "view is not exist");
            callback.invoke(1, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void stop(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            try {
                stopLottie();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.lyn8", "sto", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void subscribeUpdateEvent(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("frame");
        if (!this.trackedFramesArray.contains(Integer.valueOf(i))) {
            this.trackedFramesArray.add(Integer.valueOf(i));
            List<Integer> list = this.trackedFramesArray;
            if (list.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator() { // from class: X.02BW
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Number) t2).intValue()), Integer.valueOf(((Number) t3).intValue()));
                    }
                });
            }
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("already subscribeUpdateEvent with ");
        sb.append(i);
        sb.append(" frame");
        callback.invoke(1, StringBuilderCache.release(sb));
    }

    @LynxUIMethod
    public final void unsubscribeUpdateEvent(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("frame");
        if (this.trackedFramesArray.contains(Integer.valueOf(i))) {
            this.trackedFramesArray.remove(Integer.valueOf(i));
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" frame is not subscribed");
        callback.invoke(1, StringBuilderCache.release(sb));
    }

    /* renamed from: createView$lambda-2, reason: not valid java name */
    public static final void m490createView$lambda2(LynxBytedLottieView this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LottieComposition composition = this$0.getView().getComposition();
        if (composition != null && valueAnimator.getAnimatedValue() != null && this$0.mIsEnableAnimationUpdater) {
            try {
                float startFrame = composition.getStartFrame();
                float durationFrames = composition.getDurationFrames();
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    this$0.mCurrFrame = MathKt__MathJVMKt.roundToInt(startFrame + (durationFrames * ((Float) animatedValue).floatValue()));
                    this$0.mTotalFrame = (int) composition.getDurationFrames();
                    Iterator<Integer> it = this$0.trackedFramesArray.iterator();
                    while (it.hasNext()) {
                        int iIntValue = it.next().intValue();
                        if (iIntValue <= this$0.mCurrFrame && this$0.isTrackedFrameValid(iIntValue) && !this$0.trackedFramesSentSet.contains(Integer.valueOf(iIntValue))) {
                            this$0.trackedFramesSentSet.add(Integer.valueOf(iIntValue));
                            this$0.sendLottieEvent("update", this$0.getAnimationEventParams(iIntValue, this$0.mTotalFrame, this$0.mCurrLoop, this$0.mAnimationUUID));
                        }
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.lyn8", "cvie3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LLog.e("byted-lottie", e.toString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0165  */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.String] */
    @Override // X.InterfaceC1148280fsV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void fetchBitmapAsync(com.airbnb.lottie.LottieImageAsset r12, final X.InterfaceC1903780zX3<android.graphics.Bitmap> r13) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.fetchBitmapAsync(com.airbnb.lottie.LottieImageAsset, X.0zX3):void");
    }

    private final void fetchPolyfillBitmap(final LottieComposition lottieComposition, final ReadableMap readableMap, final InterfaceC1903780zX3<String> interfaceC1903780zX3) {
        new C1904530zYG(new Callable() { // from class: X.0zXn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LynxBytedLottieView.m492fetchPolyfillBitmap$lambda13(readableMap, interfaceC1903780zX3, lottieComposition, this);
            }
        });
    }

    /* renamed from: sendLottieEvent$lambda-21, reason: not valid java name */
    public static final void m502sendLottieEvent$lambda21(LynxBytedLottieView this$0, String event, Map params) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        Intrinsics.checkNotNullParameter(params, "$params");
        this$0.sendEvent(event, params);
    }

    public final void handleErrorMsg(String str, String str2, int i) {
        sendLottieEvent("error", getLottieErrorEventParams(i, str));
        this.lottieMonitor.LIZIZ(this.lottieUrl, str2, str);
        LLog.e("byted-lottie", str);
    }

    public final void requestBitmapSync(String url, LottieImageAsset asset, InterfaceC1903900zXF callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestBitmapSync(url, url, asset, callback);
    }

    /* renamed from: createView$lambda-1, reason: not valid java name */
    public static final void m488createView$lambda1(final LynxBytedLottieView this$0, LynxBytedLottieAnimationView animationView, LottieComposition lottieComposition) {
        LottieComposition composition;
        LottieComposition composition2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animationView, "$animationView");
        this$0.lottieComposition = lottieComposition;
        PerformanceTracker performanceTracker = animationView.getPerformanceTracker();
        if (performanceTracker != null) {
            performanceTracker.setOnlyEnabledRecord(true);
        }
        PerformanceTracker performanceTracker2 = animationView.getPerformanceTracker();
        if (performanceTracker2 != null) {
            performanceTracker2.addFrameListener(new InterfaceC1904290zXs() { // from class: X.0zXq
                @Override // X.InterfaceC1904290zXs
                public final void LIZ(float f) {
                    LynxBytedLottieView.m489createView$lambda1$lambda0(this.LIZ, f);
                }
            });
        }
        if (lottieComposition.isNeedPolyfill()) {
            this$0.polyfillComposition();
            return;
        }
        float durationFrames = 0.0f;
        int frame = 0;
        if (lottieComposition.isBitmapReady()) {
            LottieAnimationView view = this$0.getView();
            if (view != null) {
                frame = view.getFrame();
            }
            LottieAnimationView view2 = this$0.getView();
            if (view2 != null && (composition2 = view2.getComposition()) != null) {
                durationFrames = composition2.getDurationFrames();
            }
            this$0.sendLottieEvent("ready", this$0.getAnimationEventParams(frame, (int) durationFrames, this$0.mCurrLoop, this$0.mAnimationUUID));
            this$0.lottieMonitor.LIZ(this$0.lottieUrl);
            if (this$0.mAutoPlay && this$0.mIsFetchImagesSuccess) {
                this$0.playLottie();
                return;
            }
            return;
        }
        LottieAnimationView view3 = this$0.getView();
        if (view3 != null) {
            frame = view3.getFrame();
        }
        LottieAnimationView view4 = this$0.getView();
        if (view4 != null && (composition = view4.getComposition()) != null) {
            durationFrames = composition.getDurationFrames();
        }
        this$0.sendLottieEvent("error", this$0.getAnimationEventParams(frame, (int) durationFrames, this$0.mCurrLoop, this$0.mAnimationUUID));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottieComposition Loaded, but bitmap is not ready, lottieUrl is ");
        sb.append(this$0.lottieUrl);
        sb.append(", mSrcDir is ");
        sb.append(this$0.mSrcDir);
        LLog.e("byted-lottie", StringBuilderCache.release(sb));
    }

    public final Map<String, Object> getAnimationEventParams(int i, int i2, int i3, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("current", Integer.valueOf(i));
        linkedHashMap.put("total", Integer.valueOf(i2));
        linkedHashMap.put("loopIndex", Integer.valueOf(i3));
        linkedHashMap.put("animationID", str);
        return linkedHashMap;
    }

    public final CloseableReference<Bitmap> scaleBitmap(CloseableReference<Bitmap> closeableReference, int i, int i2, String str) {
        Bitmap bitmap = closeableReference.get();
        try {
            if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
                return closeableReference.cloneOrNull();
            }
            return CloseableReference.of(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, i, i2, this.filterImage), SimpleBitmapReleaser.getInstance());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.lyn8", "sca1bit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            handleErrorMsg("scale image failed, and detail is " + e, str, 2);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* renamed from: fetchPolyfillBitmap$lambda-13, reason: not valid java name */
    public static final LottieResult m492fetchPolyfillBitmap$lambda13(final ReadableMap map, final InterfaceC1903780zX3 callback, final LottieComposition composition, final LynxBytedLottieView this$0) {
        Intrinsics.checkNotNullParameter(map, "$map");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(composition, "$composition");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        final HashMap map2 = new HashMap();
        if (map.size() == 0) {
            callback.onSuccess("");
            return new LottieResult("");
        }
        final AtomicInteger atomicInteger = new AtomicInteger(map.size());
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String key = readableMapKeySetIteratorKeySetIterator.nextKey();
            String string = map.getString(key);
            LottieImageAsset lottieImageAsset = composition.getImages().get(key);
            if (lottieImageAsset != null) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(lottieImageAsset.getDirName());
                sb.append(string);
                ?? Release = StringBuilderCache.release(sb);
                objectRef.element = Release;
                String strRedirectImage = this$0.redirectImage(Release);
                Intrinsics.checkNotNullExpressionValue(key, "key");
                this$0.requestBitmapSync(strRedirectImage, key, lottieImageAsset, new InterfaceC1903900zXF() { // from class: X.0zXB
                    @Override // X.InterfaceC1903900zXF
                    public final void onFailed(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (!StringsKt__StringsKt.isBlank(msg)) {
                            LynxBytedLottieView lynxBytedLottieView = this$0;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("fetch polyfill bitmap failed, map: ");
                            sb2.append(map);
                            sb2.append(", path: ");
                            sb2.append(objectRef.element);
                            sb2.append(", msg: ");
                            sb2.append(msg);
                            lynxBytedLottieView.handleErrorMsg(StringBuilderCache.release(sb2), objectRef.element, 1);
                        }
                        callback.onFailed();
                    }

                    @Override // X.InterfaceC1903900zXF
                    public final void LIZ(final Bitmap bitmap, final String id) {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        Intrinsics.checkNotNullParameter(id, "id");
                        final HashMap<String, Bitmap> map3 = map2;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        final InterfaceC1903780zX3<String> interfaceC1903780zX3 = callback;
                        final LottieComposition lottieComposition = composition;
                        UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.0zXA
                            @Override // java.lang.Runnable
                            public final void run() {
                                HashMap result = map3;
                                String id2 = id;
                                Bitmap bitmap2 = bitmap;
                                AtomicInteger ai = atomicInteger2;
                                InterfaceC1903780zX3 callback2 = interfaceC1903780zX3;
                                LottieComposition composition2 = lottieComposition;
                                Intrinsics.checkNotNullParameter(result, "$result");
                                Intrinsics.checkNotNullParameter(id2, "$id");
                                Intrinsics.checkNotNullParameter(bitmap2, "$bitmap");
                                Intrinsics.checkNotNullParameter(ai, "$ai");
                                Intrinsics.checkNotNullParameter(callback2, "$callback");
                                Intrinsics.checkNotNullParameter(composition2, "$composition");
                                result.put(id2, bitmap2);
                                if (ai.decrementAndGet() == 0) {
                                    for (Map.Entry entry : result.entrySet()) {
                                        Object key2 = entry.getKey();
                                        Bitmap bitmap3 = (Bitmap) entry.getValue();
                                        LottieImageAsset lottieImageAsset2 = composition2.getImages().get(key2);
                                        if (lottieImageAsset2 != null) {
                                            lottieImageAsset2.setBitmap(bitmap3);
                                        }
                                    }
                                    callback2.onSuccess("");
                                }
                            }
                        });
                    }
                });
            }
        }
        return new LottieResult("");
    }

    public final void requestBitmapSync(String url, final String id, final LottieImageAsset asset, final InterfaceC1903900zXF callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(getLynxContext(), url);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestBitmap: ");
        sb.append(strRedirectUrl);
        LLog.i("byted-lottie", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(strRedirectUrl);
        if (uri != null && uri.getPath() != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
            ByteDanceFrescoUtils.fixAnimationBug(imageRequestBuilderNewBuilderWithSource);
            final String path = uri.getPath();
            if (path != null && !asset.isHasAlpha()) {
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(new BasePostprocessor() { // from class: X.0wDy
                    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0073: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:33882227), block:B:17:0x0073 */
                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) throws Throwable {
                        CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal;
                        CloseableReference closeableReference;
                        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                        LLog.i("byted-lottie", "some memory is wasted, recreate the bitmap with 565");
                        CloseableReference closeableReference2 = null;
                        try {
                            try {
                                closeableReferenceCreateBitmapInternal = bitmapFactory.createBitmapInternal(sourceBitmap.getWidth(), sourceBitmap.getHeight(), Bitmap.Config.RGB_565);
                                try {
                                    new Canvas(closeableReferenceCreateBitmapInternal.get()).drawBitmap(sourceBitmap, 0.0f, 0.0f, (Paint) null);
                                    CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmapInternal);
                                    CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                                    return closeableReferenceCloneOrNull;
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.LynxBytedLottieView$requestBitmapSync$1$1", "pr", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    LynxBytedLottieView lynxBytedLottieView = this.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("error happened when change bitmap from ARG_8888 to RGB_565, imagePath is ");
                                    sb2.append(path);
                                    String strRelease = StringBuilderCache.release(sb2);
                                    String it = path;
                                    Intrinsics.checkNotNullExpressionValue(it, "it");
                                    lynxBytedLottieView.handleErrorMsg(strRelease, it, 3);
                                    CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                                    return super.process(sourceBitmap, bitmapFactory);
                                }
                            } catch (Throwable th) {
                                th = th;
                                closeableReference2 = closeableReference;
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReference2);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            closeableReferenceCreateBitmapInternal = null;
                        } catch (Throwable th2) {
                            th = th2;
                            CloseableReference.closeSafely((CloseableReference<?>) closeableReference2);
                            throw th;
                        }
                    }
                });
            }
            final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), "byted-lottie");
            if (dataSourceFetchDecodedImage == null) {
                callback.onFailed(url);
                return;
            } else {
                dataSourceFetchDecodedImage.subscribe(new BaseBitmapReferenceDataSubscriber() { // from class: X.0zXE
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        String message;
                        Intrinsics.checkNotNull(dataSource);
                        Throwable failureCause = dataSource.getFailureCause();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("requestBitmap failed! url: ");
                        sb2.append(strRedirectUrl);
                        sb2.append(" Reason: ");
                        String message2 = null;
                        if (failureCause != null) {
                            message = failureCause.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        LLog.i("byted-lottie", StringBuilderCache.release(sb2));
                        InterfaceC1903900zXF interfaceC1903900zXF = callback;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" error msg is ");
                        if (failureCause != null) {
                            message2 = failureCause.getMessage();
                        }
                        sb3.append(message2);
                        sb3.append('}');
                        interfaceC1903900zXF.onFailed(StringBuilderCache.release(sb3));
                        dataSource.close();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[Catch: Exception -> 0x0061, all -> 0x008f, TRY_LEAVE, TryCatch #0 {Exception -> 0x0061, blocks: (B:14:0x0047, B:16:0x004f, B:18:0x0056), top: B:30:0x0047, outer: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0089 A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0024, B:8:0x0028, B:11:0x002f, B:13:0x0042, B:14:0x0047, B:16:0x004f, B:21:0x0085, B:18:0x0056, B:20:0x0062, B:23:0x0089), top: B:32:0x0024, inners: #0 }] */
                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapReferenceDataSubscriber
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onNewResultImpl(com.facebook.common.references.CloseableReference<android.graphics.Bitmap> r9) {
                        /*
                            r8 = this;
                            java.lang.String r2 = "byted-lottie"
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "requestBitmap success. url: "
                            r1.append(r0)
                            java.lang.String r0 = r1
                            r1.append(r0)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            com.lynx.tasm.base.LLog.i(r2, r0)
                            if (r9 == 0) goto L93
                            com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView r5 = r4
                            X.0zXF r6 = r2
                            com.airbnb.lottie.LottieImageAsset r1 = r5
                            java.lang.String r3 = r1
                            java.lang.String r7 = r6
                            monitor-enter(r5)
                            boolean r0 = r5.isDestroyed     // Catch: java.lang.Throwable -> L8f
                            if (r0 == 0) goto L2f
                            java.lang.String r0 = "the lottie-view is destroyed already."
                            r6.onFailed(r0)     // Catch: java.lang.Throwable -> L8f
                            monitor-exit(r5)
                            return
                        L2f:
                            int r2 = r1.getWidth()     // Catch: java.lang.Throwable -> L8f
                            int r1 = r1.getHeight()     // Catch: java.lang.Throwable -> L8f
                            java.lang.String r0 = "redirectUrl"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> L8f
                            com.facebook.common.references.CloseableReference r1 = r5.scaleBitmap(r9, r2, r1, r3)     // Catch: java.lang.Throwable -> L8f
                            if (r1 == 0) goto L89
                            java.util.ArrayList<com.facebook.common.references.CloseableReference<?>> r0 = r5.refList     // Catch: java.lang.Throwable -> L8f
                            r0.add(r1)     // Catch: java.lang.Throwable -> L8f
                            java.lang.Object r0 = r1.get()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L8f
                            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L8f
                            if (r0 == 0) goto L56
                            r6.LIZ(r0, r7)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L8f
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L8f
                            if (r0 != 0) goto L85
                        L56:
                            java.lang.String r1 = "byted-lottie"
                            java.lang.String r0 = "requestBitmapSync, onNewResultImpl"
                            com.lynx.tasm.base.LLog.e(r1, r0)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L8f
                            r6.onFailed(r7)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L8f
                            goto L85
                        L61:
                            r4 = move-exception
                            java.lang.String r3 = "c.b.ie.xe.byt7.LynxBytedLottieView$requestBitmapSync$cb$1"
                            java.lang.String r2 = "oneresimp"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L8f
                            java.lang.String r2 = "byted-lottie"
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8f
                            java.lang.String r0 = "requestBitmapSync, onNewResultImpl, error is "
                            r1.append(r0)     // Catch: java.lang.Throwable -> L8f
                            r1.append(r4)     // Catch: java.lang.Throwable -> L8f
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8f
                            com.lynx.tasm.base.LLog.e(r2, r0)     // Catch: java.lang.Throwable -> L8f
                            r6.onFailed(r7)     // Catch: java.lang.Throwable -> L8f
                        L85:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8f
                            if (r0 != 0) goto L92
                        L89:
                            java.lang.String r0 = "failed when scaleBitmap"
                            r6.onFailed(r0)     // Catch: java.lang.Throwable -> L8f
                            goto L92
                        L8f:
                            r0 = move-exception
                            monitor-exit(r5)
                            throw r0
                        L92:
                            monitor-exit(r5)
                        L93:
                            com.facebook.datasource.DataSource<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r3
                            r0.close()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1903890zXE.onNewResultImpl(com.facebook.common.references.CloseableReference):void");
                    }
                }, CallerThreadExecutor.getInstance());
                return;
            }
        }
        this.mIsFetchImagesSuccess = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uri.path is null and uri is ");
        sb2.append(uri);
        callback.onFailed(StringBuilderCache.release(sb2));
    }
}
