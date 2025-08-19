package com.tt.miniapphost.ad.mannor.draw;

import X.C21502918ym;
import X.InterfaceC215114190j;
import X.InterfaceC2230271CAs;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.ad.manager.DrawAdManager;
import com.tt.miniapp.ad.model.DrawAdViewModel;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEEvents;
import com.tt.miniapp.component.nativeview.video.NativeVideoView;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoView;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import com.tt.miniapphost.ad.mannor.LivePlayerTimer;
import com.tt.miniapphost.ad.mannor.MicroAppMannorHelper;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import com.tt.miniapphost.ad.util.TimeLineHelper;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS356S0300000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class MicroAppDrawAdView {
    public static final Companion Companion = new Companion();
    public static final String adTag = AdTag.DRAW_AD.getValue();
    public static final AtomicInteger id = new AtomicInteger(0);
    public AdType adType;
    public Runnable backGroundPlayDetectRunnable;
    public boolean canDoDetectTask;
    public AtomicBoolean canReportAdBreak;
    public AtomicBoolean canReportAdShow;
    public boolean canReportPlayStart;
    public AtomicBoolean canReportStatePlay;
    public AtomicBoolean canReportStateStop;
    public BaseAppComponent component;
    public MannorComponentInfo componentInfo;
    public ParamsProvider componentParamsProvider;
    public NativeComponentService.NativeComponent componentType;
    public long current;
    public DrawAdManager drawAdManager;
    public DrawAdViewModel drawAdViewModel;
    public long duration;
    public DrawAdManager.Callback mCallback;
    public final FrameLayout mRootView;
    public InterfaceC2230271CAs mannorAdEventReportService;
    public View playComponent;
    public int playOrder;
    public long playStartTimeStamp;
    public final Lazy playTimer$delegate;
    public int webviewId;

    /* loaded from: classes30.dex */
    public enum OperateType {
        START,
        STOP,
        SEEK0PAUSE,
        SEEK0
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AdType.values().length];
            try {
                iArr[AdType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AdType.LIVE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NativeComponentService.NativeComponent.values().length];
            try {
                iArr2[NativeComponentService.NativeComponent.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[NativeComponentService.NativeComponent.LIVE_PLAYER.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* loaded from: classes40.dex */
    public enum AdTag {
        DRAW_AD("draw_ad"),
        LIVE_AD("live_ad");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        AdTag(String str) {
            this.value = str;
        }
    }

    /* loaded from: classes4.dex */
    public enum AdType {
        NONE("none"),
        VIDEO(UGCMonitor.TYPE_VIDEO),
        LIVE("live");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        AdType(String str) {
            this.value = str;
        }
    }

    /* loaded from: classes40.dex */
    public static final class Companion {
        public final String getAdTag() {
            return MicroAppDrawAdView.adTag;
        }

        public final AtomicInteger getId() {
            return MicroAppDrawAdView.id;
        }
    }

    /* loaded from: classes40.dex */
    public static final class MannorComponentInfo {
        public final BaseAppComponent baseAppComponent;
        public final InterfaceC215114190j manager;

        public final MannorComponentInfo copy(BaseAppComponent baseAppComponent, InterfaceC215114190j interfaceC215114190j) {
            return new MannorComponentInfo(baseAppComponent, interfaceC215114190j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MannorComponentInfo)) {
                return false;
            }
            MannorComponentInfo mannorComponentInfo = (MannorComponentInfo) obj;
            return Intrinsics.areEqual(this.baseAppComponent, mannorComponentInfo.baseAppComponent) && Intrinsics.areEqual(this.manager, mannorComponentInfo.manager);
        }

        public int hashCode() {
            BaseAppComponent baseAppComponent = this.baseAppComponent;
            int iHashCode = (baseAppComponent == null ? 0 : baseAppComponent.hashCode()) * 31;
            InterfaceC215114190j interfaceC215114190j = this.manager;
            return iHashCode + (interfaceC215114190j != null ? interfaceC215114190j.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MannorComponentInfo(baseAppComponent=");
            sb.append(this.baseAppComponent);
            sb.append(", manager=");
            sb.append(this.manager);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final BaseAppComponent getBaseAppComponent() {
            return this.baseAppComponent;
        }

        public final InterfaceC215114190j getManager() {
            return this.manager;
        }

        public MannorComponentInfo(BaseAppComponent baseAppComponent, InterfaceC215114190j interfaceC215114190j) {
            this.baseAppComponent = baseAppComponent;
            this.manager = interfaceC215114190j;
        }
    }

    public final DrawAdManager getDrawAdManager() {
        return this.drawAdManager;
    }

    public final DrawAdViewModel getDrawAdViewModel() {
        return this.drawAdViewModel;
    }

    public final DrawAdManager.Callback getMCallback() {
        return this.mCallback;
    }

    public final BdpAppContext getAppContext() {
        BdpAppContext appContext = this.mCallback.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "mCallback.appContext");
        return appContext;
    }

    public final LivePlayerTimer getPlayTimer() {
        return (LivePlayerTimer) this.playTimer$delegate.getValue();
    }

    public final void onPageResume() {
        BdpPool.cancelRunnable(this.backGroundPlayDetectRunnable);
        this.canDoDetectTask = true;
    }

    public final long getCurrentTime() {
        View view = this.playComponent;
        if (view instanceof NativeVideoView) {
            return this.current;
        }
        if (view instanceof CommonLivePlayer) {
            return getPlayTimer().getElapsedTime();
        }
        return 0L;
    }

    public final boolean isPlaying() {
        View view = this.playComponent;
        if (view instanceof NativeVideoView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.video.NativeVideoView");
            return ((VideoView) view).isPlaying();
        }
        if (view instanceof CommonLivePlayer) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer");
            return ((BaseLivePlayer) view).isPlaying();
        }
        return false;
    }

    public final void onDestroy() {
        int componentId;
        BaseAppComponent baseAppComponent;
        InterfaceC215114190j manager;
        try {
            reportEventOnComponentPauseDestroy();
            View view = this.playComponent;
            if (view instanceof NativeVideoView) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.video.NativeVideoView");
                final NativeVideoView nativeVideoView = (NativeVideoView) view;
                BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView$onDestroy$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            nativeVideoView.removeView();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$onDestroy$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("MicroAppDrawAdView", e);
                        }
                    }
                });
            } else if (view instanceof CommonLivePlayer) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer");
                final CommonLivePlayer commonLivePlayer = (CommonLivePlayer) view;
                BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView$onDestroy$2$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            commonLivePlayer.release();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$onDestroy$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("MicroAppDrawAdView", e);
                        }
                    }
                });
            }
            MannorComponentInfo mannorComponentInfo = this.componentInfo;
            if (mannorComponentInfo != null && (manager = mannorComponentInfo.getManager()) != null) {
                manager.release();
            }
            BdpMannorAdService bdpMannorAdService = (BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class);
            MannorComponentInfo mannorComponentInfo2 = this.componentInfo;
            if (mannorComponentInfo2 != null && (baseAppComponent = mannorComponentInfo2.getBaseAppComponent()) != null) {
                componentId = baseAppComponent.getComponentId();
            } else {
                componentId = 0;
            }
            bdpMannorAdService.clearReturnListener(componentId);
            getPlayTimer().destroyTimer();
            BdpPool.cancelRunnable(this.backGroundPlayDetectRunnable);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.mic22", "odes", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MicroAppDrawAdView", e);
        }
    }

    public final void onEnterScreen() {
        InterfaceC2230271CAs interfaceC2230271CAs;
        if (this.canReportPlayStart) {
            this.canReportPlayStart = false;
            AdEventServiceImpl.drawAdPlayStart(getAppContext(), this.drawAdViewModel.unitId, this.drawAdManager.getComponentId(), this.adType.getValue());
        }
        if (operateComponent(OperateType.START) && this.canReportAdShow.compareAndSet(true, false) && (interfaceC2230271CAs = this.mannorAdEventReportService) != null) {
            interfaceC2230271CAs.LIZIZ(adTag, new JSONObject(), new JSONObject());
        }
        BdpLogger.i("MicroAppDrawAdView", "onEnterScreen");
    }

    public final void onLeaveScreen() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.adType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unbelivable adType:");
                sb.append(this.adType);
                BdpLogger.e("MicroAppDrawAdView", StringBuilderCache.release(sb));
            } else {
                operateComponent(OperateType.STOP);
            }
        } else {
            operateComponent(OperateType.SEEK0PAUSE);
        }
        BdpLogger.i("MicroAppDrawAdView", "onLeaveScreen");
    }

    public final void reportEventOnComponentPauseDestroy() throws JSONException {
        InterfaceC2230271CAs interfaceC2230271CAs;
        if (this.canReportAdBreak.compareAndSet(true, false) && (interfaceC2230271CAs = this.mannorAdEventReportService) != null) {
            String str = adTag;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.playStartTimeStamp;
            JSONObject jSONObject = new JSONObject();
            if (this.adType == AdType.VIDEO) {
                jSONObject.put("play_order", this.playOrder);
                jSONObject.put("duration", this.current);
                jSONObject.put("percent", (int) ((this.current / this.duration) * 100));
                jSONObject.put("video_length", this.duration);
            }
            interfaceC2230271CAs.LIZLLL(str, jCurrentTimeMillis, jSONObject, new JSONObject());
        }
        if (this.canReportStateStop.compareAndSet(true, false)) {
            this.drawAdManager.getCallback().onDrawAdStateChange("stop", 0, "", "");
        }
    }

    public final void setDrawAdManager(DrawAdManager drawAdManager) {
        Intrinsics.checkNotNullParameter(drawAdManager, "<set-?>");
        this.drawAdManager = drawAdManager;
    }

    public final void setDrawAdViewModel(DrawAdViewModel drawAdViewModel) {
        Intrinsics.checkNotNullParameter(drawAdViewModel, "<set-?>");
        this.drawAdViewModel = drawAdViewModel;
    }

    public final void setMCallback(DrawAdManager.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.mCallback = callback;
    }

    public final int getTensDigit(int i) {
        String strValueOf = String.valueOf(i);
        if (strValueOf.length() >= 2) {
            return Integer.parseInt(String.valueOf(strValueOf.charAt(strValueOf.length() - 2)));
        }
        return 0;
    }

    public final boolean operateComponent(final OperateType operateType) {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        View view = this.playComponent;
        if (view instanceof NativeVideoView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.video.NativeVideoView");
            final NativeVideoView nativeVideoView = (NativeVideoView) view;
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView$operateComponent$1$1
                public CallbackRunnable _d_p;

                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[MicroAppDrawAdView.OperateType.values().length];
                        try {
                            iArr[MicroAppDrawAdView.OperateType.START.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$operateComponent$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[MicroAppDrawAdView.OperateType.SEEK0.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                            CatcherTrace.reportThrowable(e2, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$operateComponent$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[MicroAppDrawAdView.OperateType.SEEK0PAUSE.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                            CatcherTrace.reportThrowable(e3, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$operateComponent$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[MicroAppDrawAdView.OperateType.STOP.ordinal()] = 4;
                        } catch (NoSuchFieldError e4) {
                            CatcherTrace.reportThrowable(e4, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$operateComponent$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        int i = WhenMappings.$EnumSwitchMapping$0[operateType.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        nativeVideoView.stopVideo(VideoEvents.OnVideoLogicEvent.Action.STOP_BY_OPERATE_CONTEXT);
                                        return;
                                    }
                                    return;
                                } else {
                                    nativeVideoView.pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_OPERATE_CONTEXT);
                                    nativeVideoView.seek(0, Boolean.TRUE, VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_OPERATE_CONTEXT);
                                    return;
                                }
                            }
                            nativeVideoView.seek(0, Boolean.TRUE, VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_OPERATE_CONTEXT);
                            return;
                        }
                        nativeVideoView.startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_OPERATE_CONTEXT);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$operateComponent$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("MicroAppDrawAdView", e);
                    }
                }
            });
            return true;
        }
        if (view instanceof CommonLivePlayer) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer");
            final CommonLivePlayer commonLivePlayer = (CommonLivePlayer) view;
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView$operateComponent$2$1
                public CallbackRunnable _d_p;

                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[MicroAppDrawAdView.OperateType.values().length];
                        try {
                            iArr[MicroAppDrawAdView.OperateType.START.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$operateComponent$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[MicroAppDrawAdView.OperateType.STOP.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                            CatcherTrace.reportThrowable(e2, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$operateComponent$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        int i = WhenMappings.$EnumSwitchMapping$0[operateType.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                commonLivePlayer.stop(LivePlayerFEAction.STOP_BY_DRAW_AD);
                                return;
                            }
                            return;
                        }
                        commonLivePlayer.play(LivePlayerFEAction.PLAY_BY_DRAW_AD);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.MicroAppDrawAdView$operateComponent$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("MicroAppDrawAdView", e);
                    }
                }
            });
            return true;
        }
        return false;
    }

    public final void addComponentStatusListener(final AdInfoData adInfoData) {
        String componentName;
        final int iIncrementAndGet = id.incrementAndGet();
        BaseAppComponent baseAppComponent = this.component;
        if (baseAppComponent instanceof VideoComponent) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            BaseAppComponent baseAppComponent2 = this.component;
            Intrinsics.checkNotNull(baseAppComponent2, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.video.VideoComponent");
            ((VideoComponent) baseAppComponent2).addVideoStatusListener(new VideoComponent.IVideoStatusListener() { // from class: com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView.addComponentStatusListener.1
                @Override // com.tt.miniapp.component.nativeview.video.VideoComponent.IVideoStatusListener
                public void statusEvent(Event event) throws JSONException {
                    InterfaceC2230271CAs interfaceC2230271CAs;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event instanceof VideoEvents.OnVideoPlay) {
                        MicroAppDrawAdView.this.playStartTimeStamp = System.currentTimeMillis();
                        MicroAppDrawAdView microAppDrawAdView = MicroAppDrawAdView.this;
                        microAppDrawAdView.playOrder++;
                        if (microAppDrawAdView.canReportAdShow.compareAndSet(true, false) && (interfaceC2230271CAs = MicroAppDrawAdView.this.mannorAdEventReportService) != null) {
                            interfaceC2230271CAs.LIZIZ(MicroAppDrawAdView.Companion.getAdTag(), new JSONObject(), new JSONObject());
                        }
                        if (MicroAppDrawAdView.this.canReportStatePlay.compareAndSet(true, false)) {
                            MicroAppDrawAdView.this.getDrawAdManager().getCallback().onDrawAdStateChange("play", 0, "", "");
                        }
                        InterfaceC2230271CAs interfaceC2230271CAs2 = MicroAppDrawAdView.this.mannorAdEventReportService;
                        if (interfaceC2230271CAs2 != null) {
                            String adTag2 = MicroAppDrawAdView.Companion.getAdTag();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("play_order", MicroAppDrawAdView.this.playOrder);
                            interfaceC2230271CAs2.LIZ(adTag2, jSONObject, new JSONObject());
                        }
                        MicroAppDrawAdView.this.canReportAdBreak.set(true);
                        MicroAppDrawAdView.this.canReportStateStop.set(true);
                        MicroAppDrawAdView microAppDrawAdView2 = MicroAppDrawAdView.this;
                        if (microAppDrawAdView2.playOrder == 1) {
                            AdEventServiceImpl.drawAdPlaySuccess(microAppDrawAdView2.getAppContext(), MicroAppDrawAdView.this.getDrawAdViewModel().unitId, MicroAppDrawAdView.this.getDrawAdManager().getComponentId(), MicroAppDrawAdView.this.adType.getValue(), jElapsedRealtime);
                        }
                        ((AudioCrossServiceImpl) MicroAppDrawAdView.this.getAppContext().getService(AudioCrossServiceImpl.class)).onAdStateChange("draw-ad", iIncrementAndGet, AudioStatus.AudioStatusState.PLAYING);
                        return;
                    }
                    if (event instanceof VideoEvents.OnVideoPause) {
                        MicroAppDrawAdView.this.operateComponent(OperateType.SEEK0);
                        MicroAppDrawAdView.this.reportEventOnComponentPauseDestroy();
                        MicroAppDrawAdView.this.canReportAdShow.set(true);
                        MicroAppDrawAdView.this.canReportStatePlay.set(true);
                        ((AudioCrossServiceImpl) MicroAppDrawAdView.this.getAppContext().getService(AudioCrossServiceImpl.class)).onAdStateChange("draw-ad", iIncrementAndGet, AudioStatus.AudioStatusState.PAUSE);
                        return;
                    }
                    if (event instanceof VideoEvents.OnVideoTimeUpdate) {
                        VideoEvents.OnVideoTimeUpdate onVideoTimeUpdate = (VideoEvents.OnVideoTimeUpdate) event;
                        MicroAppDrawAdView.this.current = onVideoTimeUpdate.getCurrent();
                        MicroAppDrawAdView.this.duration = onVideoTimeUpdate.getDuration();
                        return;
                    }
                    if (event instanceof VideoEvents.OnVideoEnded) {
                        MicroAppDrawAdView microAppDrawAdView3 = MicroAppDrawAdView.this;
                        microAppDrawAdView3.current = microAppDrawAdView3.duration;
                        InterfaceC2230271CAs interfaceC2230271CAs3 = microAppDrawAdView3.mannorAdEventReportService;
                        if (interfaceC2230271CAs3 == null) {
                            return;
                        }
                        String adTag3 = MicroAppDrawAdView.Companion.getAdTag();
                        long j = MicroAppDrawAdView.this.current;
                        JSONObject jSONObject2 = new JSONObject();
                        MicroAppDrawAdView microAppDrawAdView4 = MicroAppDrawAdView.this;
                        jSONObject2.put("play_order", microAppDrawAdView4.playOrder);
                        jSONObject2.put("duration", microAppDrawAdView4.duration);
                        jSONObject2.put("percent", 1);
                        jSONObject2.put("video_length", microAppDrawAdView4.duration);
                        interfaceC2230271CAs3.LIZJ(adTag3, j, jSONObject2, new JSONObject());
                        return;
                    }
                    if (!(event instanceof VideoEvents.OnVideoError)) {
                        return;
                    }
                    DrawAdManager.Callback callback = MicroAppDrawAdView.this.getDrawAdManager().getCallback();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("errCode:");
                    VideoEvents.OnVideoError onVideoError = (VideoEvents.OnVideoError) event;
                    sb.append(onVideoError.getErrCode());
                    sb.append(", errMsg:");
                    sb.append(onVideoError.getErrMsg());
                    sb.append(", errType:");
                    sb.append(onVideoError.getErrType());
                    callback.onDrawAdStateChange("error", 91, StringBuilderCache.release(sb), "F");
                    InterfaceC2230271CAs interfaceC2230271CAs4 = MicroAppDrawAdView.this.mannorAdEventReportService;
                    if (interfaceC2230271CAs4 != null) {
                        String adTag4 = MicroAppDrawAdView.Companion.getAdTag();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("play_order", RangesKt___RangesKt.coerceAtLeast(MicroAppDrawAdView.this.playOrder, 1));
                        interfaceC2230271CAs4.LJ(adTag4, jSONObject3, new JSONObject());
                    }
                    AdEventServiceImpl.drawAdPlayFail(MicroAppDrawAdView.this.getAppContext(), MicroAppDrawAdView.this.getDrawAdViewModel().unitId, MicroAppDrawAdView.this.getDrawAdManager().getComponentId(), MicroAppDrawAdView.this.adType.getValue(), adInfoData.playAddr, onVideoError.getErrCode(), onVideoError.getErrMsg());
                }
            });
            return;
        }
        if (baseAppComponent instanceof LivePlayerComponent) {
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            BaseAppComponent baseAppComponent3 = this.component;
            Intrinsics.checkNotNull(baseAppComponent3, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent");
            ((LivePlayerComponent) baseAppComponent3).addLiveStatusListener(new LivePlayerComponent.ILiveStatusListener() { // from class: com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView.addComponentStatusListener.2
                @Override // com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent.ILiveStatusListener
                public void statusEvent(Event event) throws JSONException {
                    InterfaceC2230271CAs interfaceC2230271CAs;
                    Intrinsics.checkNotNullParameter(event, "event");
                    int iIntValue = 0;
                    if (event instanceof LivePlayerFEEvents.OnLivePlayerFirstFrame) {
                        MicroAppDrawAdView.this.getPlayTimer().startOrResumeTimer();
                        MicroAppDrawAdView.this.playStartTimeStamp = System.currentTimeMillis();
                        MicroAppDrawAdView microAppDrawAdView = MicroAppDrawAdView.this;
                        microAppDrawAdView.playOrder++;
                        if (microAppDrawAdView.canReportAdShow.compareAndSet(true, false) && (interfaceC2230271CAs = MicroAppDrawAdView.this.mannorAdEventReportService) != null) {
                            interfaceC2230271CAs.LIZIZ(MicroAppDrawAdView.Companion.getAdTag(), new JSONObject(), new JSONObject());
                        }
                        if (MicroAppDrawAdView.this.canReportStatePlay.compareAndSet(true, false)) {
                            MicroAppDrawAdView.this.getDrawAdManager().getCallback().onDrawAdStateChange("play", 0, "", "");
                        }
                        MicroAppDrawAdView.this.canReportAdBreak.set(true);
                        MicroAppDrawAdView.this.canReportStateStop.set(true);
                        InterfaceC2230271CAs interfaceC2230271CAs2 = MicroAppDrawAdView.this.mannorAdEventReportService;
                        if (interfaceC2230271CAs2 != null) {
                            interfaceC2230271CAs2.LIZ(MicroAppDrawAdView.Companion.getAdTag(), new JSONObject(), new JSONObject());
                        }
                        MicroAppDrawAdView microAppDrawAdView2 = MicroAppDrawAdView.this;
                        if (microAppDrawAdView2.playOrder == 1) {
                            AdEventServiceImpl.drawAdPlaySuccess(microAppDrawAdView2.getAppContext(), MicroAppDrawAdView.this.getDrawAdViewModel().unitId, MicroAppDrawAdView.this.getDrawAdManager().getComponentId(), MicroAppDrawAdView.this.adType.getValue(), jElapsedRealtime2);
                        }
                        ((AudioCrossServiceImpl) MicroAppDrawAdView.this.getAppContext().getService(AudioCrossServiceImpl.class)).onAdStateChange("draw-ad", iIncrementAndGet, AudioStatus.AudioStatusState.PLAYING);
                        return;
                    }
                    if (event instanceof LivePlayerFEEvents.OnLivePlayerPause) {
                        MicroAppDrawAdView.this.getPlayTimer().pauseTimer();
                        MicroAppDrawAdView.this.reportEventOnComponentPauseDestroy();
                        MicroAppDrawAdView.this.canReportAdShow.set(true);
                        MicroAppDrawAdView.this.canReportStatePlay.set(true);
                        ((AudioCrossServiceImpl) MicroAppDrawAdView.this.getAppContext().getService(AudioCrossServiceImpl.class)).onAdStateChange("draw-ad", iIncrementAndGet, AudioStatus.AudioStatusState.PAUSE);
                        return;
                    }
                    if (!(event instanceof LivePlayerFEEvents.OnLivePlayerError)) {
                        return;
                    }
                    DrawAdManager.Callback callback = MicroAppDrawAdView.this.getDrawAdManager().getCallback();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("errCode:");
                    LivePlayerFEEvents.OnLivePlayerError onLivePlayerError = (LivePlayerFEEvents.OnLivePlayerError) event;
                    sb.append(onLivePlayerError.getErrCode());
                    sb.append(", errorCode:");
                    sb.append(onLivePlayerError.getErrorCode());
                    sb.append(", errMsg:");
                    sb.append(onLivePlayerError.getErrMsg());
                    sb.append(", errType:");
                    sb.append(onLivePlayerError.getErrorType());
                    callback.onDrawAdStateChange("error", 91, StringBuilderCache.release(sb), "F");
                    InterfaceC2230271CAs interfaceC2230271CAs3 = MicroAppDrawAdView.this.mannorAdEventReportService;
                    if (interfaceC2230271CAs3 != null) {
                        interfaceC2230271CAs3.LJ(MicroAppDrawAdView.Companion.getAdTag(), new JSONObject(), new JSONObject());
                    }
                    BdpAppContext appContext = MicroAppDrawAdView.this.getAppContext();
                    String str = MicroAppDrawAdView.this.getDrawAdViewModel().unitId;
                    int componentId = MicroAppDrawAdView.this.getDrawAdManager().getComponentId();
                    String value = MicroAppDrawAdView.this.adType.getValue();
                    String str2 = adInfoData.playAddr;
                    Integer errCode = onLivePlayerError.getErrCode();
                    if (errCode != null) {
                        iIntValue = errCode.intValue();
                    }
                    AdEventServiceImpl.drawAdPlayFail(appContext, str, componentId, value, str2, iIntValue, onLivePlayerError.getErrMsg());
                }
            });
            return;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbelivable component:");
        BaseAppComponent baseAppComponent4 = this.component;
        if (baseAppComponent4 != null) {
            componentName = baseAppComponent4.getComponentName();
        } else {
            componentName = null;
        }
        sb.append(componentName);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.e("MicroAppDrawAdView", objArr);
    }

    public final void createDrawAdViewAsync(DrawAdManager.CreateDrawAdCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.d("MicroAppDrawAdView", "createDrawAdViewAsync");
        TimeLineHelper timeLineHelper = new TimeLineHelper(getAppContext(), adTag);
        timeLineHelper.startCreate();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        Chain<N> map = chainCreate.map(new ALambdaS356S0300000_47(this, callback, timeLineHelper, 11));
        map.runOnMain();
        map.map(new ALambdaS356S0300000_47(this, callback, timeLineHelper, 12)).start();
    }

    public final void setComponentInfo(MannorComponentInfo mannorComponentInfo) {
        C21502918ym c21502918ymYd;
        String string;
        InterfaceC215114190j manager;
        this.componentInfo = mannorComponentInfo;
        BaseAppComponent baseAppComponent = null;
        if (mannorComponentInfo != null && (manager = mannorComponentInfo.getManager()) != null) {
            c21502918ymYd = manager.Yd();
        } else {
            c21502918ymYd = null;
        }
        this.mannorAdEventReportService = c21502918ymYd;
        MannorComponentInfo mannorComponentInfo2 = this.componentInfo;
        if (mannorComponentInfo2 != null) {
            baseAppComponent = mannorComponentInfo2.getBaseAppComponent();
        }
        this.component = baseAppComponent;
        NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
        BaseAppComponent baseAppComponent2 = this.component;
        if (baseAppComponent2 == null || (string = Integer.valueOf(baseAppComponent2.getComponentId()).toString()) == null) {
            string = "";
        }
        this.playComponent = nativeComponentService.getComponentViewV1(string).getData();
    }

    public final MicroAppMannorHelper.Companion.InitResult initComponentAndParams(AdInfoData adInfoData) {
        int i;
        NativeComponentService.NativeComponent nativeComponent;
        String componentName;
        AdType adType = adInfoData.type;
        if (adType == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[adType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                nativeComponent = null;
            } else {
                nativeComponent = NativeComponentService.NativeComponent.LIVE_PLAYER;
            }
        } else {
            nativeComponent = NativeComponentService.NativeComponent.VIDEO;
        }
        AdType adType2 = adInfoData.type;
        Intrinsics.checkNotNullExpressionValue(adType2, "adInfo.type");
        this.adType = adType2;
        if (!TextUtils.isEmpty(adInfoData.playAddr) && nativeComponent != null) {
            this.componentType = nativeComponent;
            int i2 = WhenMappings.$EnumSwitchMapping$1[nativeComponent.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    NativeComponentService.NativeComponent nativeComponent2 = this.componentType;
                    if (nativeComponent2 == null || (componentName = nativeComponent2.getComponentName()) == null) {
                        componentName = "";
                    }
                    return new MicroAppMannorHelper.Companion.InitResult(false, componentName);
                }
                ParamsProvider.JsonParamsProvider jsonParamsProvider = new ParamsProvider.JsonParamsProvider(new JSONObject());
                jsonParamsProvider.put("renderType", "cover");
                jsonParamsProvider.put("webviewId", Integer.valueOf(this.webviewId));
                jsonParamsProvider.put("src", adInfoData.playAddr);
                Boolean bool = Boolean.FALSE;
                jsonParamsProvider.put("autoplay", bool);
                jsonParamsProvider.put("data", null);
                jsonParamsProvider.put("hidden", bool);
                jsonParamsProvider.put("isAdComponent", Boolean.TRUE);
                this.componentParamsProvider = jsonParamsProvider;
                return new MicroAppMannorHelper.Companion.InitResult(true, null);
            }
            ParamsProvider.JsonParamsProvider jsonParamsProvider2 = new ParamsProvider.JsonParamsProvider(new JSONObject());
            jsonParamsProvider2.put("renderType", "cover");
            jsonParamsProvider2.put("webviewId", Integer.valueOf(this.webviewId));
            jsonParamsProvider2.put("src", adInfoData.playAddr);
            Boolean bool2 = Boolean.FALSE;
            jsonParamsProvider2.put("autoplay", bool2);
            jsonParamsProvider2.put("showProgress", bool2);
            jsonParamsProvider2.put("showBottomProgress", bool2);
            jsonParamsProvider2.put("showMuteBtn", bool2);
            jsonParamsProvider2.put("controls", bool2);
            jsonParamsProvider2.put("showPlayBtn", bool2);
            Boolean bool3 = Boolean.TRUE;
            jsonParamsProvider2.put("loop", bool3);
            jsonParamsProvider2.put("hidden", bool2);
            jsonParamsProvider2.put("isAdComponent", bool3);
            this.componentParamsProvider = jsonParamsProvider2;
            return new MicroAppMannorHelper.Companion.InitResult(true, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playAddr:");
        sb.append(adInfoData.playAddr);
        sb.append(", component=");
        sb.append(nativeComponent);
        return new MicroAppMannorHelper.Companion.InitResult(false, StringBuilderCache.release(sb));
    }

    public final void onPagePause(final int i, final Boolean bool) {
        if (!this.canDoDetectTask && bool == null) {
            return;
        }
        this.canDoDetectTask = false;
        BdpPool.cancelRunnable(this.backGroundPlayDetectRunnable);
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView.onPagePause.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                if (i % 10 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool2 = bool;
                Boolean bool3 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool2, bool3) && this.getTensDigit(i) != 1) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playDetectStartTime:");
                sb.append(i);
                BdpLogger.i("MicroAppDrawAdView", StringBuilderCache.release(sb));
                if (this.isPlaying()) {
                    this.onLeaveScreen();
                    AdEventServiceImpl.drawAdCustomError(this.getAppContext(), this.adType.getValue(), i, "onPagePause, but component is playing!");
                    if (z) {
                        this.onPagePause(i - 1, Boolean.valueOf(z2));
                        return;
                    }
                    return;
                }
                if (!z || !z2) {
                    return;
                }
                this.onPagePause(i - 1, bool3);
            }
        };
        this.backGroundPlayDetectRunnable = runnable;
        Intrinsics.checkNotNull(runnable);
        BdpPool.postLogic(i, runnable);
    }

    public MicroAppDrawAdView(DrawAdManager drawAdManager, DrawAdViewModel drawAdViewModel, DrawAdManager.Callback mCallback) {
        Intrinsics.checkNotNullParameter(drawAdManager, "drawAdManager");
        Intrinsics.checkNotNullParameter(drawAdViewModel, "drawAdViewModel");
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.drawAdManager = drawAdManager;
        this.drawAdViewModel = drawAdViewModel;
        this.mCallback = mCallback;
        this.webviewId = drawAdViewModel.webviewId;
        this.mRootView = new FrameLayout(getAppContext().getApplicationContext());
        this.duration = 1L;
        this.playStartTimeStamp = -1L;
        this.canReportPlayStart = true;
        this.canReportAdShow = new AtomicBoolean(true);
        this.canReportStatePlay = new AtomicBoolean(true);
        this.canReportStateStop = new AtomicBoolean(true);
        this.canReportAdBreak = new AtomicBoolean(false);
        this.playTimer$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(158));
        this.adType = AdType.NONE;
    }
}
