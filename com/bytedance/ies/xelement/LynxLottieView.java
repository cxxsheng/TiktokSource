package com.bytedance.ies.xelement;

import X.C1904440zY7;
import X.InterfaceC1904430zY6;
import X.InterfaceC1904450zY8;
import Y.AUListenerS221S0100000_37;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.util.JsonReader;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.LynxLottieView;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.api.XResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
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
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class LynxLottieView extends LynxUI<LottieAnimationView> implements ImageAssetDelegate {
    public static final C1904440zY7 Companion = new Object() { // from class: X.0zY7
    };
    public String mAnimationUUID;
    public boolean mAutoPlay;
    public boolean mCancelPlay;
    public int mCurrFrame;
    public int mCurrLoop;
    public boolean mEnableSrcPlaceHolder;
    public boolean mHasReportMotionEvent;
    public boolean mIsAsyncGetJSONSuccess;
    public boolean mIsEnableAnimationUpdater;
    public boolean mIsGetFileSuccess;
    public boolean mIsPlaceholderExisted;
    public String mJSONWithPlaceholder;
    public boolean mKeepLastFrame;
    public int mLastProgressInt;
    public long mLastProgressUpdateTime;
    public String mPlaceholder;
    public File mPlaceholderFile;
    public String mPlaceholderSchema;
    public IXResourceLoader<XResourceLoadInfo> mResourceLoader;
    public boolean mSetPlay;
    public String mSrcPlaceholderVal;
    public String mSrcUrl;
    public int mTotalFrame;
    public int mUpdateRate;
    public final InterfaceC1904450zY8 networkSupport;
    public List<String> polyfillArgs;
    public XResourceType resourceType;
    public Set<String> supportedEvents;
    public boolean useResourceImg;

    public final InterfaceC1904450zY8 getNetworkSupport() {
        return null;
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

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        ((LottieAnimationView) this.mView).removeAllAnimatorListeners();
        ((LottieAnimationView) this.mView).removeAllUpdateListeners();
        ((LottieAnimationView) this.mView).cancelAnimation();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.mAutoPlay && !this.mCancelPlay && !this.mSetPlay) {
            ((LottieAnimationView) this.mView).playAnimation();
        }
        this.mSetPlay = false;
    }

    private final void polyfillJSONAndStartAnimation() throws Throwable {
        if (this.mIsAsyncGetJSONSuccess && this.mIsPlaceholderExisted) {
            StringBuilder sb = new StringBuilder();
            File file = this.mPlaceholderFile;
            Throwable th = null;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlaceholderFile");
                file = null;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.xe.lyn24", "polyfillJSONAndStartAnimation", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th2;
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th;
                    }
                }
            }
            CloseableKt.closeFinally(bufferedReader, null);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "contentBuilder.toString()");
            this.mJSONWithPlaceholder = string;
            if (!this.polyfillArgs.isEmpty()) {
                Locale locale = Locale.ENGLISH;
                String str = this.mJSONWithPlaceholder;
                Object[] array = this.polyfillArgs.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
                    String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
                    ((LottieAnimationView) this.mView).setAnimation(new JsonReader(new StringReader(str2)), this.mSrcPlaceholderVal);
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "randomUUID().toString()");
                    this.mAnimationUUID = string2;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            LLog.e("x-lottie", "The content comes from 'src-polyfill' is empty, please check your usage");
            return;
        }
        if (this.mIsGetFileSuccess && this.mIsPlaceholderExisted) {
            Locale locale2 = Locale.ENGLISH;
            String str3 = this.mJSONWithPlaceholder;
            Object[] array2 = this.polyfillArgs.toArray(new String[0]);
            if (array2 != null) {
                String[] strArr2 = (String[]) array2;
                Object[] objArrCopyOf2 = Arrays.copyOf(strArr2, strArr2.length);
                String str4 = String.format(locale2, str3, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
                Intrinsics.checkNotNullExpressionValue(str4, "format(locale, format, *args)");
                ((LottieAnimationView) this.mView).setAnimation(new JsonReader(new StringReader(str4)), this.mSrcPlaceholderVal);
                String string3 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
                this.mAnimationUUID = string3;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
    }

    @LynxProp(defaultInt = -1, name = "end-frame")
    public final void setEndFrame2(int i) {
        setEndFrame(i);
    }

    @LynxProp(defaultBoolean = true, name = "keeplastframe")
    public final void setKeepLastFrame(boolean z) {
        this.mKeepLastFrame = z;
    }

    @LynxProp(defaultInt = 0, name = "repeat-count")
    public final void setRepeatCount(int i) {
        setRepeat(i);
    }

    @LynxProp(defaultInt = 0, name = "start-frame")
    public final void setStartFrame2(int i) {
        setStartFrame(i);
    }

    @LynxProp(defaultInt = 6, name = "update-rate")
    public final void setUpdateRate2(int i) {
        setUpdateRate(i);
    }

    @LynxProp(name = "progress")
    public final void setProgress(float f) {
        ((LottieAnimationView) this.mView).setProgress(f);
    }

    public final void setResourceLoader(IXResourceLoader<XResourceLoadInfo> loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.mResourceLoader = loader;
    }

    @LynxProp(name = "speed")
    public final void setSpeed(float f) {
        ((LottieAnimationView) this.mView).setSpeed(f);
    }

    @LynxProp(defaultInt = 0, name = "startframe")
    public final void setStartFrame(int i) {
        ((LottieAnimationView) this.mView).setMinFrame(i);
    }

    @LynxProp(defaultInt = 6, name = "rate")
    public final void setUpdateRate(int i) {
        if (i <= 0) {
            return;
        }
        this.mUpdateRate = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxLottieView(LynxContext context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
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

    @LynxProp(defaultInt = -1, name = "repetcount")
    public final void setRepeat(int i) {
        if (i < 0) {
            i = -1;
        }
        ((LottieAnimationView) this.mView).setRepeatCount(i);
    }

    /* renamed from: reportMotionEvent$lambda-5, reason: not valid java name */
    public static final Map m442reportMotionEvent$lambda5(String str) {
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.put("component_name", "x-lottie");
        mapCreateMapBuilder.put("src", str);
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public LynxLottieAnimationView createView(Context context) {
        LynxLottieAnimationView lynxLottieAnimationView = new LynxLottieAnimationView(context);
        lynxLottieAnimationView.useHardwareAcceleration(true);
        lynxLottieAnimationView.enableMergePathsForKitKatAndAbove(true);
        lynxLottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0zXz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                int frame;
                float durationFrames;
                LynxLottieView lynxLottieView = this.a;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) lynxLottieView.mView;
                if (lottieAnimationView != null) {
                    frame = lottieAnimationView.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = ((LottieAnimationView) this.a.mView).getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                int i = (int) durationFrames;
                LynxLottieView lynxLottieView2 = this.a;
                lynxLottieView.sendLottieEvent("cancel", frame, i, lynxLottieView2.mCurrLoop, lynxLottieView2.mAnimationUUID);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                int frame;
                float durationFrames;
                LynxLottieView lynxLottieView = this.a;
                lynxLottieView.mCurrLoop++;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) lynxLottieView.mView;
                if (lottieAnimationView != null) {
                    frame = lottieAnimationView.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = ((LottieAnimationView) this.a.mView).getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                int i = (int) durationFrames;
                LynxLottieView lynxLottieView2 = this.a;
                lynxLottieView.sendLottieEvent("repeat", frame, i, lynxLottieView2.mCurrLoop, lynxLottieView2.mAnimationUUID);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                int frame;
                float durationFrames;
                float minFrame;
                LynxLottieView lynxLottieView = this.a;
                T t2 = lynxLottieView.mView;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) t2;
                if (lottieAnimationView != null) {
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) t2;
                    if (lynxLottieView.mKeepLastFrame) {
                        minFrame = lottieAnimationView2.getMaxFrame();
                    } else {
                        minFrame = lottieAnimationView2.getMinFrame();
                    }
                    lottieAnimationView.setFrame((int) minFrame);
                }
                LynxLottieView lynxLottieView2 = this.a;
                LottieAnimationView lottieAnimationView3 = (LottieAnimationView) lynxLottieView2.mView;
                if (lottieAnimationView3 != null) {
                    frame = lottieAnimationView3.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = ((LottieAnimationView) this.a.mView).getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                int i = (int) durationFrames;
                LynxLottieView lynxLottieView3 = this.a;
                lynxLottieView2.sendLottieEvent("completion", frame, i, lynxLottieView3.mCurrLoop, lynxLottieView3.mAnimationUUID);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                int frame;
                float durationFrames;
                LynxLottieView lynxLottieView = this.a;
                int frame2 = 0;
                lynxLottieView.mCurrLoop = 0;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) lynxLottieView.mView;
                if (lottieAnimationView != null) {
                    frame = lottieAnimationView.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = ((LottieAnimationView) this.a.mView).getComposition();
                float durationFrames2 = 0.0f;
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                int i = (int) durationFrames;
                LynxLottieView lynxLottieView2 = this.a;
                lynxLottieView.sendLottieEvent("ready", frame, i, lynxLottieView2.mCurrLoop, lynxLottieView2.mAnimationUUID);
                LynxLottieView lynxLottieView3 = this.a;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) lynxLottieView3.mView;
                if (lottieAnimationView2 != null) {
                    frame2 = lottieAnimationView2.getFrame();
                }
                LottieComposition composition2 = ((LottieAnimationView) this.a.mView).getComposition();
                if (composition2 != null) {
                    durationFrames2 = composition2.getDurationFrames();
                }
                LynxLottieView lynxLottieView4 = this.a;
                lynxLottieView3.sendLottieEvent("start", frame2, (int) durationFrames2, lynxLottieView4.mCurrLoop, lynxLottieView4.mAnimationUUID);
            }
        });
        lynxLottieAnimationView.addAnimatorUpdateListener(new AUListenerS221S0100000_37(this, 8));
        return lynxLottieAnimationView;
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public final void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
        T t2 = this.mView;
        if (t2 != 0) {
            ((LynxLottieAnimationView) t2).setMAutoPlay(z);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.LynxLottieAnimationView");
    }

    @LynxProp(defaultInt = -1, name = "endframe")
    public final void setEndFrame(int i) {
        if (i < 0) {
            ((LottieAnimationView) this.mView).setMaxFrame(UserPublishActiveness.INVALID_VALUE);
        } else {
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

    @LynxProp(name = "auto-reverse")
    public final void setReverseMode(boolean z) {
        if (z) {
            ((LottieAnimationView) this.mView).setRepeatMode(2);
        } else {
            ((LottieAnimationView) this.mView).setRepeatMode(1);
        }
    }

    private final void reportMotionEvent(final String str) {
        if (str != null && str.length() != 0 && this.mContext != null && !this.mHasReportMotionEvent && enableMotionEventReport()) {
            this.mHasReportMotionEvent = true;
            LynxEventReporter.onEvent("lynxsdk_motion_ui_event", this.mContext.getInstanceId(), new LynxEventReporter.PropsBuilder() { // from class: X.0zY5
                @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                public final Map build() {
                    return LynxLottieView.m442reportMotionEvent$lambda5(str);
                }
            });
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
            ((LottieAnimationView) this.mView).playAnimation();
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    @com.lynx.tasm.behavior.LynxProp(name = "src")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSrc(final java.lang.String r4) {
        /*
            r3 = this;
            r1 = 0
            r3.mSrcUrl = r1
            T extends android.view.View r0 = r3.mView
            com.airbnb.lottie.LottieAnimationView r0 = (com.airbnb.lottie.LottieAnimationView) r0
            r0.setImageAssetDelegate(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L11
            return
        L11:
            com.bytedance.ies.xelement.api.IXResourceLoader<com.bytedance.ies.xelement.api.XResourceLoadInfo> r2 = r3.mResourceLoader
            if (r2 == 0) goto L2b
            if (r4 == 0) goto L2b
            r3.resourceType = r1
            kotlin.jvm.internal.ALambdaS51S2100000_37 r1 = new kotlin.jvm.internal.ALambdaS51S2100000_37
            r0 = 3
            r1.<init>(r3, r4, r4, r0)
            com.bytedance.ies.xelement.LynxLottieView$setSrc$1$1$2 r0 = new com.bytedance.ies.xelement.LynxLottieView$setSrc$1$1$2
            r0.<init>()
            r2.loadResource(r4, r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L2e
        L2b:
            r3.legacySetSrc(r4)
        L2e:
            r3.reportMotionEvent(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxLottieView.setSrc(java.lang.String):void");
    }

    public final void setSrcUrl(String str) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0) {
            String strSubstring = str.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            this.mSrcUrl = strSubstring;
            ((LottieAnimationView) this.mView).setImageAssetDelegate(this);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uri is error:");
        sb.append(str);
        LLog.e("x-lottie", StringBuilderCache.release(sb));
    }

    @LynxProp(name = "json")
    public final void setJson(String str) {
        if (str != null && str.length() != 0) {
            try {
                ((LottieAnimationView) this.mView).setAnimationFromJson(str, null);
                reportMotionEvent("json");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.lyn24", "setJson", "java/lang/Exception", ProfileManager.VERSION);
                LLog.e("x-lottie", "error");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!this.mCancelPlay && this.mAutoPlay) {
                ((LottieAnimationView) this.mView).playAnimation();
            } else {
                ((LottieAnimationView) this.mView).cancelAnimation();
            }
            this.mCancelPlay = false;
            this.mAutoPlay = true;
        }
    }

    @LynxProp(name = "src-polyfill")
    public final void setSrcPolyfill(String placeholder) throws Throwable {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        this.polyfillArgs.clear();
        if (placeholder.length() != 0 && !Intrinsics.areEqual(this.mPlaceholder, placeholder)) {
            this.mPlaceholder = placeholder;
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^'.*'$");
            Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(\"^'.*'$\")");
            Object[] array = StringsKt__StringsKt.split$default((CharSequence) placeholder, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (array != null) {
                for (Object obj : array) {
                    String strReplace$default = (String) obj;
                    if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(strReplace$default).matches()) {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, '\'', '\"', false, 4, (Object) null);
                    }
                    this.polyfillArgs.add(strReplace$default);
                }
                this.mIsPlaceholderExisted = true;
                String str = this.mPlaceholderSchema;
                int iHashCode = str.hashCode();
                if (iHashCode != 3143036) {
                    if (iHashCode != 3213448) {
                        this.mIsPlaceholderExisted = true;
                        polyfillJSONAndStartAnimation();
                        return;
                    } else {
                        this.mIsPlaceholderExisted = true;
                        polyfillJSONAndStartAnimation();
                        return;
                    }
                }
                if (str.equals("file")) {
                    polyfillJSONAndStartAnimation();
                    return;
                }
                LLog.e("x-lottie", "lynx-lottie: src-polyfill only valid when schema of srcWithPlaceHolder 'file'(come from Gecko), 'https', 'http' ");
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0154  */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v55, types: [T, android.graphics.Bitmap] */
    @Override // com.airbnb.lottie.ImageAssetDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap fetchBitmap(com.airbnb.lottie.LottieImageAsset r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxLottieView.fetchBitmap(com.airbnb.lottie.LottieImageAsset):android.graphics.Bitmap");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[Catch: Exception -> 0x0110, TryCatch #0 {Exception -> 0x0110, blocks: (B:3:0x0001, B:5:0x000d, B:7:0x0017, B:11:0x0025, B:13:0x002d, B:14:0x0054, B:23:0x006f, B:25:0x0075, B:27:0x0082, B:28:0x0085, B:17:0x005d, B:33:0x00a7, B:36:0x00ae, B:38:0x00b7, B:39:0x00c0, B:41:0x00c9, B:42:0x00f2, B:20:0x0066, B:30:0x009e, B:45:0x0108), top: B:50:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae A[Catch: Exception -> 0x0110, TryCatch #0 {Exception -> 0x0110, blocks: (B:3:0x0001, B:5:0x000d, B:7:0x0017, B:11:0x0025, B:13:0x002d, B:14:0x0054, B:23:0x006f, B:25:0x0075, B:27:0x0082, B:28:0x0085, B:17:0x005d, B:33:0x00a7, B:36:0x00ae, B:38:0x00b7, B:39:0x00c0, B:41:0x00c9, B:42:0x00f2, B:20:0x0066, B:30:0x009e, B:45:0x0108), top: B:50:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void legacySetSrc(final java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxLottieView.legacySetSrc(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad A[Catch: Exception -> 0x00ed, TryCatch #1 {Exception -> 0x00ed, blocks: (B:5:0x0022, B:7:0x0032, B:9:0x003c, B:34:0x00b3, B:36:0x00b9, B:38:0x00c2, B:39:0x00c5, B:31:0x00a5, B:16:0x0052, B:18:0x0058, B:22:0x0081, B:29:0x00a1, B:30:0x00a4, B:33:0x00ad, B:40:0x00e5, B:19:0x0072, B:21:0x0078), top: B:47:0x0022, inners: #2 }] */
    @com.lynx.tasm.behavior.LynxProp(name = "src-format")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSrcFormat(java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxLottieView.setSrcFormat(java.lang.String):void");
    }

    /* renamed from: setSrcFormat$lambda-10, reason: not valid java name */
    public static final void m443setSrcFormat$lambda10(LynxLottieView this$0, File file) throws Throwable {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.mIsAsyncGetJSONSuccess = true;
        Intrinsics.checkNotNullExpressionValue(file, "file");
        this$0.mPlaceholderFile = file;
        this$0.polyfillJSONAndStartAnimation();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxLottieView(LynxContext context, InterfaceC1904450zY8 interfaceC1904450zY8) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mKeepLastFrame = true;
        this.mAutoPlay = true;
        this.mUpdateRate = 6;
        this.mTotalFrame = -1;
        this.mLastProgressInt = -1;
        this.mLastProgressUpdateTime = -1L;
        this.mIsEnableAnimationUpdater = true;
        this.mPlaceholderSchema = "";
        this.mAnimationUUID = "";
        this.mSrcPlaceholderVal = "";
        this.mJSONWithPlaceholder = "";
        this.polyfillArgs = new ArrayList();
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.lyn24", "pau", "java/lang/Exception", ProfileManager.VERSION);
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
        T t2 = this.mView;
        if (t2 != 0) {
            try {
                ((LottieAnimationView) t2).playAnimation();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.lyn24", "pl", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    public final void requestBitmapSync(String url, final InterfaceC1904430zY6 callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(getLynxContext(), url);
        Intrinsics.checkNotNullExpressionValue(strRedirectUrl, "redirectUrl(lynxContext, url)");
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(strRedirectUrl));
        ByteDanceFrescoUtils.fixAnimationBug(imageRequestBuilderNewBuilderWithSource);
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), "x-lottie");
        if (dataSourceFetchDecodedImage == null) {
            callback.onFailed();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        BaseBitmapDataSubscriber baseBitmapDataSubscriber = new BaseBitmapDataSubscriber() { // from class: X.0zY0
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                callback.onFailed();
                if (dataSource != null) {
                    dataSource.close();
                }
                countDownLatch.countDown();
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                    callback.onSuccess(bitmap);
                    DataSource<CloseableReference<CloseableImage>> dataSource = dataSourceFetchDecodedImage;
                    if (dataSource != null) {
                        dataSource.close();
                    }
                }
                countDownLatch.countDown();
            }
        };
        dataSourceFetchDecodedImage.subscribe(baseBitmapDataSubscriber, CallerThreadExecutor.getInstance());
        try {
            if (!countDownLatch.await(3L, TimeUnit.SECONDS)) {
                baseBitmapDataSubscriber.onFailure(dataSourceFetchDecodedImage);
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.lyn24", "rebitsy", "java/lang/InterruptedException", ProfileManager.VERSION);
            baseBitmapDataSubscriber.onFailure(dataSourceFetchDecodedImage);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.lyn24", "res3", "java/lang/Exception", ProfileManager.VERSION);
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
    public final void stop(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        T t2 = this.mView;
        if (t2 != 0) {
            try {
                ((LottieAnimationView) t2).cancelAnimation();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.lyn24", "sto", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    /* renamed from: createView$lambda-0, reason: not valid java name */
    public static final void m433createView$lambda0(LynxLottieView this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LottieComposition composition = ((LottieAnimationView) this$0.mView).getComposition();
        if (composition != null && valueAnimator.getAnimatedValue() != null && this$0.mIsEnableAnimationUpdater) {
            try {
                float durationFrames = composition.getDurationFrames();
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    this$0.mCurrFrame = (int) (durationFrames * ((Float) animatedValue).floatValue());
                    int durationFrames2 = (int) composition.getDurationFrames();
                    this$0.mTotalFrame = durationFrames2;
                    int i = this$0.mCurrFrame;
                    int i2 = (int) ((i / durationFrames2) * 100);
                    if (i == 0 || i == durationFrames2 || (this$0.mLastProgressInt != i2 && SystemClock.uptimeMillis() - this$0.mLastProgressUpdateTime >= 1000 / this$0.mUpdateRate)) {
                        this$0.sendLottieEvent("update", this$0.mCurrFrame, this$0.mTotalFrame, this$0.mCurrLoop, this$0.mAnimationUUID);
                        this$0.mLastProgressInt = i2;
                        this$0.mLastProgressUpdateTime = SystemClock.uptimeMillis();
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.lyn24", "createView$lambda-0", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LLog.e("x-lottie", e.toString());
            }
        }
    }

    /* renamed from: legacySetSrc$lambda-7, reason: not valid java name */
    public static final void m440legacySetSrc$lambda7(LynxLottieView this$0, String str, File file) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this$0.mAnimationUUID = string;
        ((LottieAnimationView) this$0.mView).setAnimation(new JsonReader(new FileReader(file)), str);
    }

    /* renamed from: legacySetSrc$lambda-8, reason: not valid java name */
    public static final void m441legacySetSrc$lambda8(LynxLottieView this$0, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LynxContext lynxContext = this$0.getLynxContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x-lottie setSrc Failed: ");
        sb.append(th.getMessage());
        lynxContext.reportResourceError(str, "lottie", StringBuilderCache.release(sb));
    }

    /* renamed from: setSrcFormat$lambda-11, reason: not valid java name */
    public static final void m444setSrcFormat$lambda11(LynxLottieView this$0, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LynxContext lynxContext = this$0.getLynxContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x-lottie setSrcFormat Failed: ");
        sb.append(th.getMessage());
        lynxContext.reportResourceError(str, "lottie", StringBuilderCache.release(sb));
    }

    public final void sendLottieEvent(final String str, final int i, final int i2, final int i3, final String str2) {
        LynxContext lynxContext;
        EventEmitter eventEmitter;
        Set<String> set = this.supportedEvents;
        if (set != null && set.contains(str) && (lynxContext = getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            final int sign = getSign();
            eventEmitter.sendCustomEvent(new LynxCustomEvent(str, sign) { // from class: X.0amB
                @Override // com.lynx.tasm.event.LynxCustomEvent
                public final Map<String, Object> eventParams() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i4 = i;
                    int i5 = i2;
                    int i6 = i3;
                    String str3 = str2;
                    linkedHashMap.put("current", Integer.valueOf(i4));
                    linkedHashMap.put("total", Integer.valueOf(i5));
                    linkedHashMap.put("loopIndex", Integer.valueOf(i6));
                    linkedHashMap.put("animationID", str3);
                    return linkedHashMap;
                }
            });
        }
    }
}
