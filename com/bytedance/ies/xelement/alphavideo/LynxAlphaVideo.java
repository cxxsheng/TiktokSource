package com.bytedance.ies.xelement.alphavideo;

import X.C0HPO;
import X.C1123250fE8;
import X.C1904600zYN;
import X.C1904620zYP;
import X.C1904960zYx;
import X.C1905100zZB;
import X.C1FRC;
import X.C1GO3;
import X.C212630182v;
import X.C2338671GZq;
import X.C2339031GaQ;
import X.C2354571GzU;
import X.C2401211IsW;
import X.InterfaceC1898690zOq;
import X.InterfaceC1904630zYQ;
import X.InterfaceC212633182y;
import X.InterfaceC21398518hw;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC21407218jL;
import X.InterfaceC2335641GNz;
import Y.ACallableS13S2100000_51;
import Y.ACallableS28S1100000_51;
import Y.ARunnableS387S0100000_51;
import Y.ARunnableS48S1200000_51;
import Y.ARunnableS57S1100000_51;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceFrom;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.JsonSyntaxException;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.service.ILynxTrailService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class LynxAlphaVideo extends UISimpleView<C1904960zYx> {
    public static final C1GO3 Companion = new Object() { // from class: X.1GO3
    };
    public long currentPosition;
    public boolean mAutoPlay;
    public DataSource mDataSource;
    public boolean mFrameHold;
    public boolean mHasReportMotionEvent;
    public boolean mIgnoreAttachStatus;
    public boolean mIntercept;
    public boolean mIsLoop;
    public boolean mKeepLastFrame;
    public Bitmap mLastFrame;
    public InterfaceC21407218jL mPlayerController;
    public C212630182v mPlayerImpl;
    public IXResourceLoader<XResourceLoadInfo> mResourceLoader;
    public String mResourceURL;
    public int mTotalMilliseconds;
    public final C1905100zZB monitor;
    public XResourceFrom resourceFrom;
    public Set<String> supportedEvents;
    public final List<Integer> trackedMSArray;
    public final List<Integer> trackedMSSentArray;
    public boolean useResourceImg;

    private final void clearAlphaVideoStatus() {
        this.mDataSource = null;
        this.mResourceURL = "";
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        releasePlayer();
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

    private final JavaOnlyMap getCommonSuccessRes() {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putBoolean("success", true);
        javaOnlyMap.putMap("data", new JavaOnlyMap());
        return javaOnlyMap;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        InterfaceC21407218jL interfaceC21407218jL;
        super.onAttach();
        if (!this.mIgnoreAttachStatus && (interfaceC21407218jL = this.mPlayerController) != null && this.mAutoPlay) {
            Intrinsics.checkNotNull(interfaceC21407218jL);
            interfaceC21407218jL.LIZ((ViewGroup) this.mView);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        InterfaceC21407218jL interfaceC21407218jL;
        super.onDetach();
        if (!this.mIgnoreAttachStatus && (interfaceC21407218jL = this.mPlayerController) != null) {
            Intrinsics.checkNotNull(interfaceC21407218jL);
            interfaceC21407218jL.LIZJ((ViewGroup) this.mView);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        Intrinsics.checkNotNull(interfaceC21407218jL);
        interfaceC21407218jL.getView().layout(0, 0, getWidth(), getHeight());
    }

    public final void releasePlayer() {
        C2354571GzU c2354571GzU;
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        Intrinsics.checkNotNull(interfaceC21407218jL);
        interfaceC21407218jL.release();
        InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
        Intrinsics.checkNotNull(interfaceC21407218jL2);
        interfaceC21407218jL2.LIZJ((ViewGroup) this.mView);
        ((C1904960zYx) this.mView).setMPoster(null);
        this.mLastFrame = null;
        ((C1904960zYx) this.mView).setMLastFrame(null);
        InterfaceC21407218jL interfaceC21407218jL3 = this.mPlayerController;
        if ((interfaceC21407218jL3 instanceof C2354571GzU) && (c2354571GzU = (C2354571GzU) interfaceC21407218jL3) != null) {
            c2354571GzU.LJIIZILJ(null);
        }
        InterfaceC21407218jL interfaceC21407218jL4 = this.mPlayerController;
        if (interfaceC21407218jL4 != null) {
            interfaceC21407218jL4.LJIIIIZZ(null);
        }
        InterfaceC21407218jL interfaceC21407218jL5 = this.mPlayerController;
        if (interfaceC21407218jL5 != null) {
            interfaceC21407218jL5.LIZIZ(null);
        }
    }

    @LynxProp(defaultBoolean = false, name = "frame-hold")
    public final void setFrameHold(boolean z) {
        this.mFrameHold = z;
    }

    public final void setIntercept(boolean z) {
        this.mIntercept = z;
    }

    public final void setResourceLoader(IXResourceLoader<XResourceLoadInfo> loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.mResourceLoader = loader;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxAlphaVideo(LynxContext context) {
        this(context, "x-alpha_video-flower");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: createView$lambda-1$lambda-0, reason: not valid java name */
    public static final void m454createView$lambda1$lambda0(LynxAlphaVideo this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.invalidate();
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

    @LynxProp(defaultBoolean = false, name = "keep-last-frame")
    public final void setKeepLastFrame(boolean z) {
        if (this.mKeepLastFrame != z) {
            DataSource dataSource = this.mDataSource;
            if (dataSource != null) {
                dataSource.setAutoRelease(!z);
            }
            this.mKeepLastFrame = z;
        }
    }

    @LynxProp(defaultBoolean = false, name = "loop")
    public final void setLoop(boolean z) {
        this.mIsLoop = z;
        DataSource dataSource = this.mDataSource;
        if (dataSource != null) {
            dataSource.setLoop(z);
        }
    }

    public final void setSettingProvider(InterfaceC212633182y provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        C212630182v c212630182v = this.mPlayerImpl;
        if (c212630182v != null) {
            c212630182v.i = provider;
        }
    }

    /* renamed from: createView$lambda-1, reason: not valid java name */
    public static final void m453createView$lambda1(LynxAlphaVideo this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TimonTransmit.android_view_View_post(this$0.mView, new ARunnableS387S0100000_51(this$0, 3));
        this$0.sendEventAsync("firstframe", this$0.getVideoEventParams(1, "first frame begin", null));
    }

    /* renamed from: reportMotionEvent$lambda-7, reason: not valid java name */
    public static final Map m472reportMotionEvent$lambda7(String str) {
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.put("component_name", "x-alpha-video");
        mapCreateMapBuilder.put("src", str);
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    @LynxProp(defaultBoolean = false, name = "android-ignore-attach-status")
    public final void setAndroidIgnoreAttachStatus(boolean z) {
        this.mIgnoreAttachStatus = z;
        T t2 = this.mView;
        if (t2 != 0) {
            ((C1904960zYx) t2).setMIgnoreAttachStatus(z);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.alphavideo.LynxAlphaVideoView");
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public final void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
        T t2 = this.mView;
        if (t2 != 0) {
            ((C1904960zYx) t2).setMAutoPlay(z);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.alphavideo.LynxAlphaVideoView");
    }

    @LynxProp(name = "last-frame")
    public final void setLastFrame(final String str) {
        if (str == null) {
            return;
        }
        C1904600zYN c1904600zYN = new C1904600zYN(new ACallableS28S1100000_51(this, str, 1));
        c1904600zYN.LIZIZ(new InterfaceC1904630zYQ() { // from class: X.1GNp
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                LynxAlphaVideo.m478setLastFrame$lambda20(this.LIZ, (Bitmap) obj);
            }
        });
        c1904600zYN.LIZ(new InterfaceC1904630zYQ() { // from class: X.1GNq
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                LynxAlphaVideo.m479setLastFrame$lambda21(this.LIZ, str, (Throwable) obj);
            }
        });
    }

    @LynxProp(name = "poster")
    public final void setPoster(final String str) {
        if (str == null) {
            return;
        }
        C1904600zYN c1904600zYN = new C1904600zYN(new ACallableS28S1100000_51(this, str, 0));
        c1904600zYN.LIZIZ(new InterfaceC1904630zYQ() { // from class: X.1GNm
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                LynxAlphaVideo.m481setPoster$lambda16(this.LIZ, (Bitmap) obj);
            }
        });
        c1904600zYN.LIZ(new InterfaceC1904630zYQ() { // from class: X.1GNn
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                LynxAlphaVideo.m482setPoster$lambda17(this.LIZ, str, (Throwable) obj);
            }
        });
    }

    @LynxProp(name = "src")
    public final void setSrc(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LynxThreadPool.getBriefIOExecutor().execute(new ARunnableS57S1100000_51(this, str, 0));
    }

    private final String createHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('0');
                sb2.append(hexString);
                hexString = StringBuilderCache.release(sb2);
            }
            sb.append(hexString);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }

    private final String getMD5(String str) throws NoSuchAlgorithmException {
        byte[] bytes;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes2 = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes2);
            bytes = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(bytes, "{\n            val digest…digest.digest()\n        }");
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "gmd5", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        }
        return createHexString(bytes);
    }

    private final void reportMotionEvent(final String str) {
        if (str != null && str.length() != 0 && this.mContext != null && !this.mHasReportMotionEvent && enableMotionEventReport()) {
            this.mHasReportMotionEvent = true;
            LynxEventReporter.onEvent("lynxsdk_motion_ui_event", this.mContext.getInstanceId(), new LynxEventReporter.PropsBuilder() { // from class: X.1GZp
                @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                public final Map build() {
                    return LynxAlphaVideo.m472reportMotionEvent$lambda7(str);
                }
            });
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1904960zYx createView(Context context) {
        Context applicationContext;
        C1904960zYx c1904960zYx = new C1904960zYx(context);
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        Context applicationContext2 = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        c2339031GaQ.LIZ = applicationContext;
        c2339031GaQ.LIZIZ = c1904960zYx;
        c2339031GaQ.LIZJ = 1;
        InterfaceC21407118jK interfaceC21407118jK = new InterfaceC21407118jK() { // from class: X.1GNs
            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("endAction action, url is ");
                sb.append(this.LIZ.mResourceURL);
                LLog.i("x-alpha-video", StringBuilderCache.release(sb));
                ((C1904960zYx) this.LIZ.mView).setMIsShowPoster(false);
                ((C1904960zYx) this.LIZ.mView).setMIsShowLastFrame(true);
                LynxAlphaVideo lynxAlphaVideo = this.LIZ;
                ((C1904960zYx) lynxAlphaVideo.mView).setMLastFrame(lynxAlphaVideo.mLastFrame);
                T t2 = this.LIZ.mView;
                ((C1904960zYx) t2).d = null;
                t2.invalidate();
                LynxAlphaVideo lynxAlphaVideo2 = this.LIZ;
                lynxAlphaVideo2.sendEventAsync("completion", lynxAlphaVideo2.getVideoEventParams(2, "play video success", null));
                InterfaceC21407218jL interfaceC21407218jL = this.LIZ.mPlayerController;
                Intrinsics.checkNotNull(interfaceC21407218jL);
                interfaceC21407218jL.stop();
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start action, url is ");
                sb.append(this.LIZ.mResourceURL);
                LLog.i("x-alpha-video", StringBuilderCache.release(sb));
                ((C1904960zYx) this.LIZ.mView).setMIsShowPoster(false);
                ((C1904960zYx) this.LIZ.mView).setMIsShowLastFrame(false);
                LynxAlphaVideo lynxAlphaVideo = this.LIZ;
                ((C1904960zYx) lynxAlphaVideo.mView).e = null;
                lynxAlphaVideo.sendEventAsync("start", lynxAlphaVideo.getVideoEventParams(1, "start video", null));
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoSizeChange: videoWidth = ");
                sb.append(i);
                sb.append(" videoHeight = ");
                sb.append(i2);
                sb.append(" scaleType = ");
                sb.append(scaleType.name());
                LLog.i("x-alpha-video", StringBuilderCache.release(sb));
            }
        };
        InterfaceC21406918jI interfaceC21406918jI = new InterfaceC21406918jI() { // from class: X.1GNx
            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception e, String player) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(e, "e");
                LynxAlphaVideo lynxAlphaVideo = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed when init media player, and player is ");
                sb.append(player);
                sb.append(", error msg is ");
                sb.append(e);
                sb.append(' ');
                lynxAlphaVideo.handleErrorMsg(StringBuilderCache.release(sb), this.LIZ.mResourceURL, -8);
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String playerType, String errorInfo, boolean z) {
                Intrinsics.checkNotNullParameter(playerType, "playerType");
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                if (!z) {
                    LynxAlphaVideo lynxAlphaVideo = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed when monitor: state = ");
                    sb.append(z);
                    sb.append(", playerType = ");
                    sb.append(playerType);
                    sb.append(", what = ");
                    sb.append(i);
                    sb.append(", extra = ");
                    sb.append(i2);
                    sb.append(", errorInfo = ");
                    sb.append(errorInfo);
                    lynxAlphaVideo.handleErrorMsg(StringBuilderCache.release(sb), this.LIZ.mResourceURL, -9);
                }
            }
        };
        try {
            if (context != null) {
                applicationContext2 = context.getApplicationContext();
            }
            C212630182v c212630182v = new C212630182v(applicationContext2);
            this.mPlayerImpl = c212630182v;
            this.mPlayerController = new C2354571GzU(c2339031GaQ, c212630182v);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "cv", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init CustomPlayerImpl failed and try to use DefaultSystemPlayer, the exception is ");
            sb.append(e);
            handleErrorMsg(StringBuilderCache.release(sb), this.mResourceURL, -10);
            this.mPlayerController = new C2354571GzU(c2339031GaQ, new C1FRC());
        }
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.LJIIIIZZ(interfaceC21407118jK);
        }
        InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
        if (interfaceC21407218jL2 != null) {
            interfaceC21407218jL2.LIZIZ(interfaceC21406918jI);
        }
        InterfaceC21407218jL interfaceC21407218jL3 = this.mPlayerController;
        if (interfaceC21407218jL3 instanceof C2354571GzU) {
            if (interfaceC21407218jL3 != null) {
                ((C2354571GzU) interfaceC21407218jL3).LJIIZILJ(new InterfaceC21398518hw() { // from class: X.1GZr
                    @Override // X.InterfaceC21398518hw
                    public final void LIZJ() {
                        LynxAlphaVideo.m453createView$lambda1(this.LIZ);
                    }
                });
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController");
            }
        }
        InterfaceC21407218jL interfaceC21407218jL4 = this.mPlayerController;
        if (interfaceC21407218jL4 != null) {
            interfaceC21407218jL4.LJFF(new InterfaceC2335641GNz() { // from class: X.1GZs
                @Override // X.InterfaceC2335641GNz
                public final void onProgress(long j) {
                    LynxAlphaVideo.m455createView$lambda2(this.a, j);
                }
            }, 5L);
        }
        return c1904960zYx;
    }

    private final DataSource applyConfig(String str) throws Throwable {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("config.json");
        BufferedReader bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb2)));
        while (true) {
            Throwable th = null;
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append("\n");
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.xe.alp1.lyn", "app1con", "java/lang/Throwable", ProfileManager.VERSION);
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
        try {
            C2338671GZq c2338671GZq = (C2338671GZq) GsonProtectorUtils.fromJson(C1123250fE8.LIZ, sb.toString(), C2338671GZq.class);
            if (c2338671GZq != null) {
                DataSource dataSource = new DataSource();
                if (c2338671GZq.LIZ != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append(c2338671GZq.LIZ.LIZ);
                    DataSource.DataInfo dataInfo = new DataSource.DataInfo(StringBuilderCache.release(sb3));
                    dataInfo.setScaleType(c2338671GZq.LIZ.LIZIZ);
                    dataInfo.setVersion(c2338671GZq.LIZ.LIZJ);
                    dataInfo.setTotalFrame(c2338671GZq.LIZ.LIZLLL);
                    dataInfo.setVideoWidth(c2338671GZq.LIZ.LJI);
                    dataInfo.setVideoHeight(c2338671GZq.LIZ.LJII);
                    dataInfo.setActualWidth(c2338671GZq.LIZ.LJ);
                    dataInfo.setActualHeight(c2338671GZq.LIZ.LJFF);
                    dataInfo.setAlphaArea(c2338671GZq.LIZ.LJIIIIZZ);
                    dataInfo.setRgbArea(c2338671GZq.LIZ.LJIIIZ);
                    dataInfo.setMasks(c2338671GZq.LIZ.LJIIJ);
                    dataSource.setPortraitDataInfo(dataInfo);
                }
                if (c2338671GZq.LIZIZ != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append(c2338671GZq.LIZIZ.LIZ);
                    DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(StringBuilderCache.release(sb4));
                    dataInfo2.setScaleType(c2338671GZq.LIZIZ.LIZIZ);
                    dataInfo2.setVersion(c2338671GZq.LIZIZ.LIZJ);
                    dataInfo2.setTotalFrame(c2338671GZq.LIZIZ.LIZLLL);
                    dataInfo2.setVideoWidth(c2338671GZq.LIZIZ.LJI);
                    dataInfo2.setVideoHeight(c2338671GZq.LIZIZ.LJII);
                    dataInfo2.setActualWidth(c2338671GZq.LIZIZ.LJ);
                    dataInfo2.setActualHeight(c2338671GZq.LIZIZ.LJFF);
                    dataInfo2.setAlphaArea(c2338671GZq.LIZIZ.LJIIIIZZ);
                    dataInfo2.setRgbArea(c2338671GZq.LIZIZ.LJIIIZ);
                    dataInfo2.setMasks(c2338671GZq.LIZIZ.LJIIJ);
                    dataSource.setLandscapeDataInfo(dataInfo2);
                }
                Object obj = getProps().get("keep-last-frame");
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(obj, bool)) {
                    dataSource.setAutoRelease(false);
                }
                if (Intrinsics.areEqual(getProps().get("loop"), bool)) {
                    dataSource.setLoop(true);
                }
                return dataSource;
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "app1con", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("parse config.json failed, error msg is ");
            sb5.append(e);
            handleErrorMsg(StringBuilderCache.release(sb5), this.mResourceURL, -3);
        }
        handleErrorMsg("fileModel is null", this.mResourceURL, -14);
        return null;
    }

    public final void legacySetSrc(final String str) {
        try {
            this.useResourceImg = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("legacySetSrc, directUrl is ");
            sb.append(str);
            LLog.i("x-alpha-video", StringBuilderCache.release(sb));
            if (str != null) {
                final Uri uri = Uri.parse(str);
                this.mDataSource = null;
                String scheme = uri.getScheme();
                if (scheme != null) {
                    int iHashCode = scheme.hashCode();
                    if (iHashCode != 3143036) {
                        if (iHashCode == 3213448 ? scheme.equals("http") : iHashCode == 99617003 && scheme.equals("https")) {
                            if (StringsKt__StringsJVMKt.endsWith$default((String) StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'?'}, false, 0, 6, (Object) null).get(0), ".zip", false, 2, null)) {
                                DownloadTask downloadTaskWith = BaseDownloader.with(getLynxContext());
                                downloadTaskWith.url(str);
                                downloadTaskWith.name(uri.getLastPathSegment());
                                downloadTaskWith.savePath(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(getLynxContext().getApplicationContext()).getAbsolutePath());
                                downloadTaskWith.mainThreadListener(new AbsDownloadListener(this, uri, str) { // from class: X.0qa4
                                    public final Uri a;
                                    public final String b;
                                    public final WeakReference<LynxAlphaVideo> c;

                                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onSuccessed(DownloadInfo downloadInfo) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("download resource success, and directUrl is ");
                                        sb2.append(this.b);
                                        LLog.i("x-alpha-video", StringBuilderCache.release(sb2));
                                        LynxAlphaVideo lynxAlphaVideo = this.c.get();
                                        if (lynxAlphaVideo != null) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(lynxAlphaVideo.getLynxContext().getApplicationContext()).getAbsolutePath());
                                            sb3.append('/');
                                            sb3.append(this.a.getLastPathSegment());
                                            lynxAlphaVideo.resolveResAndTryPlay(StringBuilderCache.release(sb3), this.b);
                                        }
                                    }

                                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("download resource failed, error msg is ");
                                        sb2.append(baseException);
                                        String strRelease = StringBuilderCache.release(sb2);
                                        LLog.i("x-alpha-video", strRelease);
                                        LynxAlphaVideo lynxAlphaVideo = this.c.get();
                                        if (lynxAlphaVideo != null) {
                                            lynxAlphaVideo.handleErrorMsg(strRelease, lynxAlphaVideo.mResourceURL, -12);
                                            lynxAlphaVideo.getLynxContext().reportResourceError(this.b, UGCMonitor.TYPE_VIDEO, strRelease);
                                        }
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(this, "view");
                                        Intrinsics.checkNotNullParameter(uri, "uri");
                                        Intrinsics.checkNotNullParameter(str, "directUrl");
                                        this.a = uri;
                                        this.b = str;
                                        this.c = new WeakReference<>(this);
                                    }
                                });
                                downloadTaskWith.monitorScene("legacy_lynx_alphavideo");
                                downloadTaskWith.download();
                                return;
                            }
                            handleErrorMsg("resource type is not support", this.mResourceURL, -13);
                            return;
                        }
                    } else if (scheme.equals("file")) {
                        try {
                            if (StringsKt__StringsJVMKt.endsWith$default(str, ".zip", false, 2, null)) {
                                String path = uri.getPath();
                                Intrinsics.checkNotNull(path);
                                String path2 = uri.getPath();
                                Intrinsics.checkNotNull(path2);
                                resolveResAndTryPlay(path, path2);
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(uri.getPath());
                            sb2.append('/');
                            this.mDataSource = applyConfig(StringBuilderCache.release(sb2));
                            sendEventAsync("ready", getVideoEventParams(1, "load resource success", null));
                            if (this.mDataSource != null && this.mAutoPlay) {
                                InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
                                Intrinsics.checkNotNull(interfaceC21407218jL);
                                interfaceC21407218jL.LIZ((ViewGroup) this.mView);
                                InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
                                Intrinsics.checkNotNull(interfaceC21407218jL2);
                                interfaceC21407218jL2.LJII(this.mDataSource, this.mFrameHold);
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "lesesr", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("parse config.json failed, resource is ");
                            sb3.append(str);
                            sb3.append(", error msg is ");
                            sb3.append(e);
                            handleErrorMsg(StringBuilderCache.release(sb3), this.mResourceURL, -3);
                            return;
                        }
                    }
                }
                resolveResAndTryPlay(str, str);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xe.alp1.lyn", "lesesr", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("x-alpha-video", e2.toString());
        }
    }

    public final void sendEventAsync(String str, Map<String, Object> map) {
        LynxThreadPool.getBriefIOExecutor().execute(new ARunnableS48S1200000_51(this, str, map, 0));
    }

    /* renamed from: resolveResAndTryPlay$lambda-11, reason: not valid java name */
    public static final void m474resolveResAndTryPlay$lambda11(LynxAlphaVideo this$0, Throwable th) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown exception, ");
        sb.append(th);
        this$0.handleErrorMsg(StringBuilderCache.release(sb), this$0.mResourceURL, -6);
    }

    /* renamed from: setLastFrame$lambda-18, reason: not valid java name */
    public static final C1904620zYP m477setLastFrame$lambda18(final LynxAlphaVideo this$0, final String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this$0.requestBitmapSync(str, new InterfaceC1898690zOq() { // from class: X.1GNc
            @Override // X.InterfaceC1898690zOq
            public final void onFailed() {
                DataSource dataSource = this$0.mDataSource;
                if (dataSource != null) {
                    dataSource.setAutoRelease(true);
                }
                LynxAlphaVideo lynxAlphaVideo = this$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set video lastFrame failed, lastFrame is ");
                sb.append(str);
                lynxAlphaVideo.handleErrorMsg(StringBuilderCache.release(sb), this$0.mResourceURL, -16);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1898690zOq
            public final void onSuccess(Bitmap bitmap) {
                if (bitmap != 0) {
                    objectRef.element = bitmap;
                }
            }
        });
        return new C1904620zYP(objectRef.element);
    }

    /* renamed from: setLastFrame$lambda-20, reason: not valid java name */
    public static final void m478setLastFrame$lambda20(LynxAlphaVideo this$0, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bitmap != null) {
            LLog.i("x-alpha-video", "non-null last-frame and set done ");
            DataSource dataSource = this$0.mDataSource;
            if (dataSource != null) {
                dataSource.setAutoRelease(true);
            }
            this$0.mLastFrame = bitmap;
            ((C1904960zYx) this$0.mView).setMLastFrame(bitmap);
        }
    }

    /* renamed from: setPoster$lambda-14, reason: not valid java name */
    public static final C1904620zYP m480setPoster$lambda14(final LynxAlphaVideo this$0, final String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this$0.requestBitmapSync(str, new InterfaceC1898690zOq() { // from class: X.1GNb
            @Override // X.InterfaceC1898690zOq
            public final void onFailed() {
                LynxAlphaVideo lynxAlphaVideo = this$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set video poster failed, poster is ");
                sb.append(str);
                lynxAlphaVideo.handleErrorMsg(StringBuilderCache.release(sb), this$0.mResourceURL, -15);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1898690zOq
            public final void onSuccess(Bitmap bitmap) {
                if (bitmap != 0) {
                    objectRef.element = bitmap;
                }
            }
        });
        return new C1904620zYP(objectRef.element);
    }

    public final void resolveResAndTryPlay(String str, String str2) {
        C1904600zYN c1904600zYN = new C1904600zYN(new ACallableS13S2100000_51(str, str2, this, 0));
        c1904600zYN.LIZIZ(new InterfaceC1904630zYQ() { // from class: X.1GZt
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                LynxAlphaVideo.m473resolveResAndTryPlay$lambda10(this.LIZ, (String) obj);
            }
        });
        c1904600zYN.LIZ(new InterfaceC1904630zYQ() { // from class: X.1GNo
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                LynxAlphaVideo.m474resolveResAndTryPlay$lambda11(this.LIZ, (Throwable) obj);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxAlphaVideo(LynxContext context, String businessID) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(businessID, "businessID");
        this.mAutoPlay = true;
        this.mIntercept = true;
        this.mResourceURL = "";
        this.trackedMSArray = new ArrayList();
        this.trackedMSSentArray = new ArrayList();
        this.mTotalMilliseconds = -1;
        this.monitor = new C1905100zZB(businessID);
    }

    /* renamed from: setPoster$lambda-16, reason: not valid java name */
    public static final void m481setPoster$lambda16(LynxAlphaVideo this$0, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bitmap != null) {
            LLog.i("x-alpha-video", "non-null poster and set done ");
            ((C1904960zYx) this$0.mView).setMPoster(bitmap);
            ((C1904960zYx) this$0.mView).setMIsShowPoster(true);
            this$0.mView.invalidate();
        }
    }

    /* renamed from: setSrc$lambda-5, reason: not valid java name */
    public static final void m483setSrc$lambda5(LynxAlphaVideo this$0, String str) {
        String strRedirectUrl;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.clearAlphaVideoStatus();
        if (this$0.mIntercept) {
            strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(this$0.getLynxContext(), str);
        } else {
            strRedirectUrl = str;
        }
        UIThreadUtils.runOnUiThread(new ARunnableS57S1100000_51(this$0, URLDecoder.decode(strRedirectUrl, "UTF-8"), 1));
        this$0.reportMotionEvent(str);
    }

    /* renamed from: setSrc$lambda-5$lambda-4, reason: not valid java name */
    public static final void m484setSrc$lambda5$lambda4(final LynxAlphaVideo this$0, final String directUrl) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(directUrl, "directUrl");
        this$0.mResourceURL = directUrl;
        IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this$0.mResourceLoader;
        if (iXResourceLoader != null) {
            this$0.resourceFrom = null;
            iXResourceLoader.loadResource(directUrl, new Function1<XResourceLoadInfo, Unit>(this$0, directUrl) { // from class: X.0qa2
                public final String a;
                public final WeakReference<LynxAlphaVideo> b;

                /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final kotlin.Unit invoke(com.bytedance.ies.xelement.api.XResourceLoadInfo r4) {
                    /*
                        r3 = this;
                        com.bytedance.ies.xelement.api.XResourceLoadInfo r4 = (com.bytedance.ies.xelement.api.XResourceLoadInfo) r4
                        java.lang.ref.WeakReference<com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo> r0 = r3.b
                        java.lang.Object r0 = r0.get()
                        com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo r0 = (com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo) r0
                        r2 = 1
                        if (r0 == 0) goto Lf
                        r0.useResourceImg = r2
                    Lf:
                        java.lang.ref.WeakReference<com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo> r0 = r3.b
                        java.lang.Object r1 = r0.get()
                        com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo r1 = (com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo) r1
                        r0 = 0
                        if (r1 == 0) goto L22
                        if (r4 == 0) goto L20
                        com.bytedance.ies.xelement.api.XResourceFrom r0 = r4.getResourceFrom()
                    L20:
                        r1.resourceFrom = r0
                    L22:
                        if (r4 == 0) goto L8b
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "load resource success: "
                        r1.append(r0)
                        java.lang.String r0 = r4.getResourcePath()
                        r1.append(r0)
                        java.lang.String r0 = ", "
                        r1.append(r0)
                        com.bytedance.ies.xelement.api.XResourceType r0 = r4.getResourceType()
                        r1.append(r0)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "x-alpha-video"
                        com.lynx.tasm.base.LLog.i(r0, r1)
                        com.bytedance.ies.xelement.api.XResourceFrom r0 = r4.getResourceFrom()
                        if (r0 == 0) goto L8b
                        int[] r1 = X.C1559650qa0.LIZ
                        int r0 = r0.ordinal()
                        r1 = r1[r0]
                    L57:
                        if (r1 == r2) goto L75
                        r0 = 2
                        if (r1 == r0) goto L75
                        r0 = 3
                        if (r1 != r0) goto L72
                        java.lang.String r1 = r4.getResourcePath()
                        if (r1 == 0) goto L72
                        java.lang.ref.WeakReference<com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo> r0 = r3.b
                        java.lang.Object r0 = r0.get()
                        com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo r0 = (com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo) r0
                        if (r0 == 0) goto L72
                        r0.legacySetSrc(r1)
                    L72:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L75:
                        java.lang.String r2 = r4.getResourcePath()
                        if (r2 == 0) goto L72
                        java.lang.ref.WeakReference<com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo> r0 = r3.b
                        java.lang.Object r1 = r0.get()
                        com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo r1 = (com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo) r1
                        if (r1 == 0) goto L72
                        java.lang.String r0 = r3.a
                        r1.resolveResAndTryPlay(r2, r0)
                        goto L72
                    L8b:
                        r1 = -1
                        goto L57
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1559670qa2.invoke(java.lang.Object):java.lang.Object");
                }

                {
                    Intrinsics.checkNotNullParameter(directUrl, "directUrl");
                    Intrinsics.checkNotNullParameter(this$0, "view");
                    this.a = directUrl;
                    this.b = new WeakReference<>(this$0);
                }
            }, new Function2<Throwable, Boolean, Unit>(this$0, directUrl) { // from class: X.0qa3
                public final String a;
                public final WeakReference<LynxAlphaVideo> b;

                {
                    Intrinsics.checkNotNullParameter(directUrl, "directUrl");
                    Intrinsics.checkNotNullParameter(this$0, "view");
                    this.a = directUrl;
                    this.b = new WeakReference<>(this$0);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(Throwable th, Boolean bool) {
                    String message;
                    Throwable th2 = th;
                    boolean zBooleanValue = bool.booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed when use resource loader to load ");
                    sb.append(this.a);
                    sb.append(", and error msg ");
                    if (th2 != null) {
                        message = th2.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    String strRelease = StringBuilderCache.release(sb);
                    if (zBooleanValue) {
                        LLog.i("x-alpha-video", strRelease);
                        LynxAlphaVideo lynxAlphaVideo = this.b.get();
                        if (lynxAlphaVideo != null) {
                            lynxAlphaVideo.legacySetSrc(this.a);
                        }
                    }
                    LynxAlphaVideo lynxAlphaVideo2 = this.b.get();
                    if (lynxAlphaVideo2 != null) {
                        lynxAlphaVideo2.handleErrorMsg(strRelease, this.a, -11);
                    }
                    return Unit.INSTANCE;
                }
            });
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        this$0.legacySetSrc(directUrl);
    }

    /* renamed from: resolveResAndTryPlay$lambda-10, reason: not valid java name */
    public static final void m473resolveResAndTryPlay$lambda10(LynxAlphaVideo this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (str == "success") {
            this$0.sendEventAsync("ready", this$0.getVideoEventParams(1, "load resource success", null));
            if (this$0.mDataSource != null && this$0.mAutoPlay) {
                InterfaceC21407218jL interfaceC21407218jL = this$0.mPlayerController;
                Intrinsics.checkNotNull(interfaceC21407218jL);
                interfaceC21407218jL.LIZ((ViewGroup) this$0.mView);
                InterfaceC21407218jL interfaceC21407218jL2 = this$0.mPlayerController;
                Intrinsics.checkNotNull(interfaceC21407218jL2);
                interfaceC21407218jL2.LJII(this$0.mDataSource, this$0.mFrameHold);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown exception, ");
        sb.append(str);
        this$0.handleErrorMsg(StringBuilderCache.release(sb), this$0.mResourceURL, -6);
    }

    private final void sendEvent(String str, Map<String, Object> map) {
        LynxContext lynxContext;
        EventEmitter eventEmitter;
        Set<String> set = this.supportedEvents;
        if (set != null && set.contains(str) && (lynxContext = getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), str);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                lynxDetailEvent.addDetail(entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxUIMethod
    public final void getDuration(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && this.mPlayerController != null) {
            try {
                javaOnlyMap.putBoolean("success", true);
                InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
                Intrinsics.checkNotNull(interfaceC21407218jL);
                int duration = interfaceC21407218jL.getDuration();
                JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                javaOnlyMap2.putInt("duration", duration);
                javaOnlyMap.putMap("data", javaOnlyMap2);
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "gdu", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void isPlaying(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && this.mPlayerController != null) {
            try {
                javaOnlyMap.putBoolean("success", true);
                InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
                Intrinsics.checkNotNull(interfaceC21407218jL);
                boolean zIsPlaying = interfaceC21407218jL.isPlaying();
                JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                javaOnlyMap2.putBoolean("isPlaying", zIsPlaying);
                javaOnlyMap.putMap("data", javaOnlyMap2);
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "ispla2", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void pause(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null) {
            try {
                Intrinsics.checkNotNull(interfaceC21407218jL);
                interfaceC21407218jL.pause();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "pau", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void release(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap commonSuccessRes = getCommonSuccessRes();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null) {
            try {
                Intrinsics.checkNotNull(interfaceC21407218jL);
                interfaceC21407218jL.release();
                callback.invoke(0, commonSuccessRes);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "rel", "java/lang/Exception", ProfileManager.VERSION);
                commonSuccessRes.putString("message:", e.getMessage());
                callback.invoke(1, commonSuccessRes);
                return;
            }
        }
        commonSuccessRes.putString("message", "view is not exist");
        callback.invoke(1, commonSuccessRes);
    }

    public final void requestBitmapSync(String url, final InterfaceC1898690zOq callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(getLynxContext(), url);
        Intrinsics.checkNotNullExpressionValue(strRedirectUrl, "redirectUrl(lynxContext, URL)");
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(strRedirectUrl));
        ByteDanceFrescoUtils.fixAnimationBug(imageRequestBuilderNewBuilderWithSource);
        final com.facebook.datasource.DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), "x-alpha-video");
        if (dataSourceFetchDecodedImage == null) {
            callback.onFailed();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        BaseBitmapDataSubscriber baseBitmapDataSubscriber = new BaseBitmapDataSubscriber() { // from class: X.0zOp
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(com.facebook.datasource.DataSource<CloseableReference<CloseableImage>> dataSource) {
                callback.onFailed();
                if (dataSource != null) {
                    dataSource.close();
                }
                countDownLatch.countDown();
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                    callback.onSuccess(bitmap.copy(bitmap.getConfig(), true));
                    dataSourceFetchDecodedImage.close();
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
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "rebitsy", "java/lang/InterruptedException", ProfileManager.VERSION);
            baseBitmapDataSubscriber.onFailure(dataSourceFetchDecodedImage);
        }
    }

    @LynxUIMethod
    public final void resume(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap commonSuccessRes = getCommonSuccessRes();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null) {
            Intrinsics.checkNotNull(interfaceC21407218jL);
            if (!interfaceC21407218jL.isPlaying()) {
                try {
                    InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
                    Intrinsics.checkNotNull(interfaceC21407218jL2);
                    interfaceC21407218jL2.LIZ((ViewGroup) this.mView);
                    InterfaceC21407218jL interfaceC21407218jL3 = this.mPlayerController;
                    Intrinsics.checkNotNull(interfaceC21407218jL3);
                    interfaceC21407218jL3.resume();
                    callback.invoke(0, commonSuccessRes);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "res3", "java/lang/Exception", ProfileManager.VERSION);
                    commonSuccessRes.putString("message:", e.getMessage());
                    callback.invoke(1, commonSuccessRes);
                    return;
                }
            }
        }
        commonSuccessRes.putString("message", "view is not exist");
        callback.invoke(1, commonSuccessRes);
    }

    @LynxUIMethod
    public final void stop(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null) {
            try {
                Intrinsics.checkNotNull(interfaceC21407218jL);
                interfaceC21407218jL.stop();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "sto", "java/lang/Exception", ProfileManager.VERSION);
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
        int i = params.getInt("ms");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeUpdateEvent: ");
        sb.append(i);
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        if (!this.trackedMSArray.contains(Integer.valueOf(i))) {
            this.trackedMSArray.add(Integer.valueOf(i));
            List<Integer> list = this.trackedMSArray;
            if (list.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator() { // from class: X.02BV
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
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("already subscribeUpdateEvent with ");
        sb2.append(i);
        sb2.append(" milliseconds");
        callback.invoke(1, StringBuilderCache.release(sb2));
    }

    @LynxUIMethod
    public final void unsubscribeUpdateEvent(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("ms");
        if (this.trackedMSArray.contains(Integer.valueOf(i))) {
            this.trackedMSArray.remove(Integer.valueOf(i));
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
        sb.append(" milliseconds is not subscribed");
        callback.invoke(1, StringBuilderCache.release(sb));
    }

    /* renamed from: createView$lambda-2, reason: not valid java name */
    public static final void m455createView$lambda2(LynxAlphaVideo this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            InterfaceC21407218jL interfaceC21407218jL = this$0.mPlayerController;
            Intrinsics.checkNotNull(interfaceC21407218jL);
            this$0.mTotalMilliseconds = interfaceC21407218jL.getDuration();
            if (j < this$0.currentPosition) {
                this$0.trackedMSSentArray.clear();
            }
            this$0.currentPosition = j;
            int size = this$0.trackedMSSentArray.size();
            if (size < this$0.trackedMSArray.size()) {
                int iIntValue = this$0.trackedMSArray.get(this$0.trackedMSSentArray.size()).intValue();
                if (iIntValue <= j) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send trackedMSCount is ");
                    sb.append(size);
                    sb.append(", trackedMS is ");
                    sb.append(iIntValue);
                    sb.append(", progress is ");
                    sb.append(j);
                    LLog.i("x-alpha-video", StringBuilderCache.release(sb));
                    JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                    javaOnlyMap.putInt("subscribedMillisecond", iIntValue);
                    this$0.sendEventAsync("update", this$0.getVideoEventParams(1, "", javaOnlyMap));
                    this$0.trackedMSSentArray.add(Integer.valueOf(iIntValue));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "cvie3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LLog.e("x-alpha-video", e.toString());
        }
    }

    @LynxUIMethod
    public final void play(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null) {
            try {
                Intrinsics.checkNotNull(interfaceC21407218jL);
                if (!interfaceC21407218jL.isPlaying() && this.mDataSource != null) {
                    InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
                    Intrinsics.checkNotNull(interfaceC21407218jL2);
                    interfaceC21407218jL2.LIZ((ViewGroup) this.mView);
                    InterfaceC21407218jL interfaceC21407218jL3 = this.mPlayerController;
                    Intrinsics.checkNotNull(interfaceC21407218jL3);
                    interfaceC21407218jL3.LJII(this.mDataSource, this.mFrameHold);
                    callback.invoke(0, javaOnlyMap);
                    return;
                }
                callback.invoke(1, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "pl", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void seek(ReadableMap readableMap, Callback callback) {
        Integer numValueOf;
        C2401211IsW c2401211IsW;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && this.mPlayerController != null) {
            if (readableMap != null && (numValueOf = Integer.valueOf(readableMap.getInt("ms"))) != null) {
                try {
                    C212630182v c212630182v = this.mPlayerImpl;
                    if (c212630182v != null && (c2401211IsW = c212630182v.h) != null) {
                        c2401211IsW.setIntOption(515, 1);
                        c212630182v.h.setIntOption(143, 1);
                        c212630182v.h.setIntOption(110, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                    }
                    InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
                    if (interfaceC21407218jL != null) {
                        interfaceC21407218jL.seekTo(numValueOf.intValue());
                    }
                    if (callback != null) {
                        callback.invoke(0, javaOnlyMap);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "see", "java/lang/Exception", ProfileManager.VERSION);
                    javaOnlyMap.putString("message", e.getMessage());
                    if (callback != null) {
                        callback.invoke(1, javaOnlyMap);
                        return;
                    }
                    return;
                }
            }
            javaOnlyMap.putString("message", "Invalid 'ms' parameter");
            if (callback != null) {
                callback.invoke(4, javaOnlyMap);
                return;
            }
            return;
        }
        javaOnlyMap.putString("message", "View or player controller is not available");
        if (callback != null) {
            callback.invoke(1, javaOnlyMap);
        }
    }

    /* renamed from: sendEventAsync$lambda-25, reason: not valid java name */
    public static final void m476sendEventAsync$lambda25(LynxAlphaVideo this$0, String event, Map params) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        Intrinsics.checkNotNullParameter(params, "$params");
        this$0.sendEvent(event, params);
    }

    public final void handleErrorMsg(String str, String str2, int i) {
        sendEventAsync("error", getVideoEventParams(i, str, null));
        this.monitor.LIZ(i, str2, str);
        LLog.e("x-alpha-video", str);
    }

    /* renamed from: setLastFrame$lambda-21, reason: not valid java name */
    public static final void m479setLastFrame$lambda21(LynxAlphaVideo this$0, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DataSource dataSource = this$0.mDataSource;
        if (dataSource != null) {
            dataSource.setAutoRelease(true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set video lastFrame failed, lastFrame is ");
        sb.append(str);
        sb.append(", error msg is ");
        sb.append(th);
        this$0.handleErrorMsg(StringBuilderCache.release(sb), this$0.mResourceURL, -16);
    }

    /* renamed from: setPoster$lambda-17, reason: not valid java name */
    public static final void m482setPoster$lambda17(LynxAlphaVideo this$0, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set video poster failed, poster is ");
        sb.append(str);
        sb.append(", error msg is ");
        sb.append(th);
        this$0.handleErrorMsg(StringBuilderCache.release(sb), this$0.mResourceURL, -15);
    }

    public final Map<String, Object> getVideoEventParams(int i, String str, JavaOnlyMap javaOnlyMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", Integer.valueOf(i));
        linkedHashMap.put("message", str);
        if (javaOnlyMap != null) {
            for (Map.Entry<String, Object> entry : javaOnlyMap.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "it.key");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "it.value");
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    /* renamed from: resolveResAndTryPlay$lambda-8, reason: not valid java name */
    public static final C1904620zYP m475resolveResAndTryPlay$lambda8(String resourcePath, String directUrl, LynxAlphaVideo this$0) {
        String strRelease;
        Intrinsics.checkNotNullParameter(resourcePath, "$resourcePath");
        Intrinsics.checkNotNullParameter(directUrl, "$directUrl");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            File file = new File(resourcePath);
            if (file.isDirectory()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try to load resource which is already unzip, directUrl is ");
                sb.append(directUrl);
                LLog.i("x-alpha-video", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(file.getAbsolutePath());
                sb2.append(File.separator);
                this$0.mDataSource = this$0.applyConfig(StringBuilderCache.release(sb2));
                return new C1904620zYP("success");
            }
            if (StringsKt__StringsJVMKt.endsWith$default(resourcePath, ".zip", false, 2, null)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("try to load .zip resource, directUrl is ");
                sb3.append(directUrl);
                LLog.i("x-alpha-video", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this$0.getLynxContext()).getAbsolutePath());
                String str = File.separator;
                sb4.append(str);
                sb4.append("x_alpha-video");
                String strRelease2 = StringBuilderCache.release(sb4);
                File file2 = new File(strRelease2);
                if (!file2.exists()) {
                    file2.mkdir();
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease2);
                sb5.append(str);
                sb5.append(this$0.getMD5(directUrl));
                String strRelease3 = StringBuilderCache.release(sb5);
                try {
                    String strLIZ = C0HPO.LIZ(file, strRelease3);
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "unZipper.unzip(resource, cacheDir)");
                    if (Intrinsics.areEqual(strLIZ, "")) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strRelease3);
                        sb6.append(str);
                        strRelease = StringBuilderCache.release(sb6);
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(strRelease3);
                        sb7.append(str);
                        sb7.append(strLIZ);
                        strRelease = StringBuilderCache.release(sb7);
                    }
                    this$0.mDataSource = this$0.applyConfig(strRelease);
                    return new C1904620zYP("success");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.lyn", "resolveResAndTryPlay$lambda-8", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("unzip resource failed, error msg is ");
                    sb8.append(e.getMessage());
                    return new C1904620zYP(StringBuilderCache.release(sb8));
                }
            }
            return new C1904620zYP("fail, resource type is not support");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xe.alp1.lyn", "resolveResAndTryPlay$lambda-8", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("fail, error msg is ");
            sb9.append(e2);
            return new C1904620zYP(StringBuilderCache.release(sb9));
        }
    }
}
