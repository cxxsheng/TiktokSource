package com.bytedance.android.xr.business.newlivecore;

import X.AbstractC1814050xCK;
import X.AbstractC1823840xS7;
import X.AbstractC1824160xSd;
import X.C0P0B;
import X.C0P0C;
import X.C0P0D;
import X.C1815620xEr;
import X.C1817110xHG;
import X.C1817500xHt;
import X.C1817510xHu;
import X.C1817880xIV;
import X.C1818020xIj;
import X.C1818070xIo;
import X.C1818670xJm;
import X.C1819530xLA;
import X.C1819650xLM;
import X.C1819720xLT;
import X.C1820350xMU;
import X.C1820520xMl;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1822660xQD;
import X.C1823820xS5;
import X.C1823860xS9;
import X.C1823870xSA;
import X.C1823880xSB;
import X.C1823890xSC;
import X.C1823900xSD;
import X.C1823960xSJ;
import X.C1824000xSN;
import X.C1824030xSQ;
import X.C1824040xSR;
import X.C1824050xSS;
import X.C1824060xST;
import X.C1824140xSb;
import X.C1824170xSe;
import X.C1824180xSf;
import X.C1824330xSu;
import X.C1828450xZY;
import X.C1I5H;
import X.C303200zj;
import X.C500380Jd3;
import X.C629750OgE;
import X.C643380P5h;
import X.InterfaceC1814810xDY;
import X.InterfaceC1815630xEs;
import X.InterfaceC1816770xGi;
import X.InterfaceC1823600xRj;
import X.InterfaceC1824010xSO;
import X.InterfaceC1824020xSP;
import X.InterfaceC1824100xSX;
import X.InterfaceC1824200xSh;
import X.TextureViewSurfaceTextureListenerC2362791HUk;
import android.content.Context;
import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.livecore.api.v2.StreamOptType;
import com.bytedance.android.xferrari.livecore.config.CommonParams;
import com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings;
import com.bytedance.android.xferrari.livecore.log.ILiveCoreLogger;
import com.bytedance.android.xr.ab.XrRTCSuperResolutionExp;
import com.bytedance.android.xr.ab.XrRetryOptExp;
import com.bytedance.android.xr.business.ab.SettingsXrBluetoothUsageReport;
import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.ab.XrEnableDumpDebugExp;
import com.bytedance.android.xr.business.ab.XrFloatWindowDowngradeExp;
import com.bytedance.android.xr.business.ab.XrKefuMediaModeExp;
import com.bytedance.android.xr.business.ab.XrMirrorCameraTypeExp;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.livecore.config.XRLiveCoreConfigHelper;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.business.pull.ScreenLockUtils;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.Action;
import com.bytedance.android.xr.group.room.StateResult;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.monitor.XrtcInvalidException;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable;
import com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility;
import com.bytedance.android.xr.xrsdk_api.business.livecore.DisplayViewSwitchType;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptContent;
import com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptType;
import com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionRemoteVideoParams;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.android.xrsdk.api.ApiServiceProxy;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.ShortVideoAudioPushManager;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCStream;
import com.ss.bytertc.engine.SubscribeConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.VideoStreamDescription;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.AudioPropertiesInfo;
import com.ss.bytertc.engine.data.AudioRenderType;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.AudioSourceType;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.MirrorType;
import com.ss.bytertc.engine.data.MuteState;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.SubscribeState;
import com.ss.bytertc.engine.data.SubscribeStateChangeReason;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.data.VideoSourceType;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.ss.bytertc.engine.type.VideoDeviceType;
import com.ss.bytertc.engine.video.IVideoEffect;
import com.ss.bytertc.engine.video.IVideoSink;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS15S0220000_36;
import kotlin.jvm.internal.ALambdaS20S0120000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS26S2300000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS44S1400000_36;
import kotlin.jvm.internal.ALambdaS47S0310000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrCallingCoreImpl extends IRTCEngineEventHandler implements IXRLiveCore, IXrMsgObservable, InterfaceC1816770xGi, InterfaceC1824010xSO {
    public float A;
    public String B;
    public C1I5H C;
    public final long D;
    public int E;
    public volatile AudioRoute F;
    public String G;
    public int H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final C1823890xSC f7372J;
    public final C1823900xSD K;
    public final Lazy L;
    public String M;
    public C1818070xIo N;

    /* renamed from: O, reason: collision with root package name */
    public String f7373O;
    public String P;
    public String Q;
    public final XrCallingCoreImpl$rtcIRTCRoomEventHandler$1 R;
    public long S;
    public boolean T;
    public volatile boolean U;
    public AudioRoute V;
    public final Context a;
    public final C1820520xMl b;
    public final InterfaceC1824020xSP c;
    public final C1824170xSe d;
    public C1824030xSQ e;
    public C1824000xSN f;
    public C1824040xSR g;
    public C1824050xSS h;
    public C1824060xST i;
    public final C1823860xS9 j;
    public volatile IRTCEngineEventHandler k;
    public IRTCRoomEventHandler l;

    /* renamed from: m, reason: collision with root package name */
    public volatile C1824140xSb f7374m;
    public TransmitHandler n;
    public PthreadHandlerThreadV2 o;
    public TransmitHandler p;
    public PthreadHandlerThreadV2 q;
    public volatile NeptuneCoreSettings r;
    public C1818070xIo s;

    /* renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC1823600xRj> f7375t;
    public final C1823960xSJ u;
    public volatile C629750OgE v;
    public final Object w;
    public final CopyOnWriteArrayList<InterfaceC1824200xSh> x;
    public volatile C1823870xSA y;
    public boolean z;

    @Override // X.InterfaceC1816770xGi
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJII(long j, String str, boolean z) {
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJIIIZ(BizInfo bizInfo) {
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, X.InterfaceC1824010xSO
    public final StateFlow<List<AbstractC1814050xCK>> getAvailableDevices() {
        return this.c.getAvailableDevices();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, X.InterfaceC1824010xSO
    public final StateFlow<AbstractC1814050xCK> getCurrentDevice() {
        return this.c.getCurrentDevice();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    public final void onRTMMsgSendResult(long j, int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    public final void onReceiveSEISyncInfo(VoipSEISyncInfo voipSEISyncInfo, boolean z) {
        Intrinsics.checkNotNullParameter(voipSEISyncInfo, "voipSEISyncInfo");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, X.InterfaceC1824010xSO
    public final void switchOutputDevice(AbstractC1814050xCK device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.c.switchOutputDevice(device);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final int getCameraDevice() {
        return this.H;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final int getCurrentAudioState() {
        return this.E;
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final String getCurrentSticker() {
        return this.G;
    }

    public final XrRoomInfo LJIJ() {
        XRLiveCoreController.a.getClass();
        return XRLiveCoreController.e;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final IXrRTCMsgAbility getMessageAbility() {
        return LJIJI();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final Float getRealCaptureFps() {
        return Float.valueOf(this.A);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean isFrontCamera() {
        if (this.H == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void onForeground() {
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            c1823860xS9.onForeground();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void onScreenOff() {
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            c1823860xS9.onScreenOff();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void onScreenOn() {
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            c1823860xS9.onScreenOn();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void reJoinRoom() {
        LJJIFFI("rejoin");
    }

    public final C1815620xEr LJIJI() {
        return (C1815620xEr) this.L.getValue();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void disableGenderDetect() {
        LJJIII(this, "disableGenderDetect", new ALambdaS867S0100000_36(this, 60), 2);
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final IXrAudioPlayerAbility getAudioPlayerAbility() {
        return (C1824330xSu) this.I.getValue();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean isRtcEngineReady() {
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb != null && c1824140xSb.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean isVideoRatioMode() {
        if (this.H == 5) {
            return true;
        }
        return false;
    }

    public final void LJJI() {
        final C629750OgE c629750OgE = this.v;
        if (c629750OgE != null && c629750OgE.LIZLLL != null) {
            c629750OgE.LIZIZ.post(new Runnable() { // from class: X.0OgF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "AudioDeviceModuleHelper", "mAudioDeviceModule release start", 1);
                    AudioDeviceModule audioDeviceModule = c629750OgE.LIZLLL;
                    if (audioDeviceModule != null) {
                        audioDeviceModule.release();
                    }
                    c629750OgE.LIZLLL = null;
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "AudioDeviceModuleHelper", "mAudioDeviceModule release end", 1);
                }
            });
            C1822620xQ9.LIZLLL(new ALambdaS846S0100000_15(c629750OgE, 495));
        }
        this.v = null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final IXrtcHostFeedShareComponent.XrVoiceTraitListener getVoiceTrait() {
        C0P0B c0p0b;
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
            if (this.C == null) {
                this.C = new C1I5H(c0p0b);
            }
            return this.C;
        }
        return null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean isUsingBluetooth() {
        AudioRoute audioRouteLIZIZ;
        C0P0B c0p0b;
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
            audioRouteLIZIZ = c0p0b.LIZIZ();
        } else {
            audioRouteLIZIZ = null;
        }
        if (audioRouteLIZIZ == AudioRoute.AUDIO_ROUTE_HEADSET_BLUETOOTH) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void startAudioCapture() {
        LJJIIJZLJL(this, "XrCallingCoreImpl", "enableLocalAudio", "enable = true", 17);
        LJJIII(this, null, new ALambdaS867S0100000_36(this, 68), 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void stopAudioCapture() {
        LJJIIJZLJL(this, "XrCallingCoreImpl", "enableLocalAudio", "enable = false", 17);
        LJJIII(this, null, new ALambdaS867S0100000_36(this, 70), 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void blockDestroyRtc() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livelinksdk.livertc.RTCEngineProxy").getMethod("interruptedByOther", String.class), null, new Object[]{"im"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.xrc1", "bldesrt", "java/lang/Exception", ProfileManager.VERSION);
        }
        RTCEngine.destroyRTCEngine();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final long getAudioLongAddress() {
        long audioLongAddress;
        AudioDeviceModule.AudioRenderSink audioRenderSinkLIZ;
        C629750OgE c629750OgE = this.v;
        if (c629750OgE != null && (audioRenderSinkLIZ = c629750OgE.LIZ()) != null) {
            audioLongAddress = ShortVideoAudioPushManager.getAudioLongAddress(audioRenderSinkLIZ, 44100, 2);
        } else {
            audioLongAddress = 0;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAudioLongAddress ");
        sb.append(audioLongAddress);
        sb.append(" thread=");
        sb.append(ThreadMethodProxy.currentThread());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrCallingCoreImpl", StringBuilderCache.release(sb), 1);
        return audioLongAddress;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean isBluetoothHeadSetOn() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioRoute = ");
        sb.append(this.F);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "isBluetoothHeadSetOn", StringBuilderCache.release(sb), 17);
        if (this.F == AudioRoute.AUDIO_ROUTE_HEADSET_BLUETOOTH) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean isHeadSetOn() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioRoute = ");
        sb.append(this.F);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "isHeadSetOn", StringBuilderCache.release(sb), 17);
        if (this.F != AudioRoute.AUDIO_ROUTE_HEADSET && this.F != AudioRoute.AUDIO_ROUTE_HEADSET_USB) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean isSpeakerPhoneOn() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioRoute = ");
        sb.append(this.F);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "isSpeakerPhoneOn", StringBuilderCache.release(sb), 17);
        if (this.F == AudioRoute.AUDIO_ROUTE_SPEAKERPHONE) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean isUsingWiredHeadset() {
        AudioRoute audioRouteLIZIZ;
        C0P0B c0p0b;
        C0P0B c0p0b2;
        C1824140xSb c1824140xSb = this.f7374m;
        AudioRoute audioRouteLIZIZ2 = null;
        if (c1824140xSb != null && (c0p0b2 = c1824140xSb.LIZ) != null) {
            audioRouteLIZIZ = c0p0b2.LIZIZ();
        } else {
            audioRouteLIZIZ = null;
        }
        if (audioRouteLIZIZ != AudioRoute.AUDIO_ROUTE_HEADSET) {
            C1824140xSb c1824140xSb2 = this.f7374m;
            if (c1824140xSb2 != null && (c0p0b = c1824140xSb2.LIZ) != null) {
                audioRouteLIZIZ2 = c0p0b.LIZIZ();
            }
            if (audioRouteLIZIZ2 != AudioRoute.AUDIO_ROUTE_HEADSET_USB) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void leaveRoom() {
        C1824180xSf c1824180xSf;
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb != null && (c1824180xSf = c1824140xSb.LIZIZ) != null) {
            c1824180xSf.LIZ.leaveRoom();
            C1818020xIj c1818020xIj = C1818020xIj.LIZIZ;
            String roomId = c1824180xSf.LIZ.getRoomId();
            c1818020xIj.LIZ.getClass();
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
            if (xrRoomInfoLIZJ != null) {
                xrRoomInfoLIZJ.LJ = false;
            }
        }
        this.R.LIZ = true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final synchronized void stopInteract() {
        LJJIIJZLJL(this, "XrCallingCoreImpl", "stopInteract", "", 17);
        this.e = null;
        this.f = null;
        LJJIII(this, "stopInteract", new ALambdaS867S0100000_36(this, 72), 2);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final int switchCamera() {
        boolean z;
        int i = 1;
        if (this.H == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2;
        }
        this.H = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCamera, dest = ");
        sb.append(this);
        sb.append(".currentVideoCapture");
        LJJIII(this, StringBuilderCache.release(sb), new ALambdaS147S0110000_36(this, z, 5), 2);
        return this.H;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[PHI: r0
      0x0016: PHI (r0v1 com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings) = 
      (r0v0 com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings)
      (r0v11 com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings)
     binds: [B:3:0x0002, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1823980xSL LJIILLIIL() {
        /*
            r4 = this;
            com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings r0 = r4.r
            if (r0 != 0) goto L16
            X.0xHu r0 = X.C1817510xHu.LIZ
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = X.C1817510xHu.LIZJ()
            if (r0 == 0) goto L2e
            kotlin.Lazy r0 = r0.LJJIII
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings r0 = (com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings) r0
            if (r0 == 0) goto L2e
        L16:
            int r3 = r0.getVideoEffectWidth()
            int r2 = r0.getVideoEffectHeight()
            com.bytedance.android.xferrari.livecore.config.CommonParams r0 = r0.getRtcBase()
            if (r0 == 0) goto L42
            int r1 = r0.getFps()
        L28:
            X.0xSL r0 = new X.0xSL
            r0.<init>(r3, r2, r1)
            return r0
        L2e:
            X.0xMl r1 = r4.b
            X.0xMw r0 = r1.LJIIJJI
            if (r0 == 0) goto L50
            int r3 = r0.LIZJ()
        L38:
            X.0xMl r1 = r4.b
            X.0xMw r0 = r1.LJIIJJI
            if (r0 == 0) goto L4d
            int r2 = r0.LIZIZ()
        L42:
            X.0xMl r1 = r4.b
            X.0xMw r0 = r1.LJIIJJI
            if (r0 == 0) goto L53
            int r1 = r0.LIZ()
            goto L28
        L4d:
            int r2 = r1.LIZIZ
            goto L42
        L50:
            int r3 = r1.LIZ
            goto L38
        L53:
            int r1 = r1.LIZLLL
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl.LJIILLIIL():X.0xSL");
    }

    public final void LJJII() {
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb != null) {
            IRTCEngineEventHandler iRTCEngineEventHandler = this.k;
            IRTCRoomEventHandler iRTCRoomEventHandler = this.l;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            xrRtcLogger.LIZJ("BaseRtcEngineHelper", "release engine");
            C1824180xSf c1824180xSf = c1824140xSb.LIZIZ;
            if (c1824180xSf != null) {
                if (iRTCRoomEventHandler != null) {
                    c1824180xSf.LIZ.setRTCRoomEventHandler(iRTCRoomEventHandler);
                }
                c1824180xSf.LIZ.destroy();
                c1824140xSb.LIZIZ = null;
            }
            C0P0B c0p0b = c1824140xSb.LIZ;
            if (c0p0b != null) {
                c0p0b.LJIILL(iRTCEngineEventHandler);
                c0p0b.LJ.LIZ();
                c0p0b.LIZJ = 0;
                c0p0b.LIZLLL = C0P0D.LIZ;
                c0p0b.LJ.LIZ();
                c0p0b.LJFF.shutdown();
                c0p0b.LJIIIZ = null;
                RTCEngine.destroyRTCEngine();
                xrRtcLogger.LJI("RTCVideoProxy", "RTCEngine.destroyRTCEngine()");
                c0p0b.LIZ = null;
                c1824140xSb.LIZ = null;
            }
        }
        XrCallingCoreImpl$rtcIRTCRoomEventHandler$1 xrCallingCoreImpl$rtcIRTCRoomEventHandler$1 = this.R;
        if (xrCallingCoreImpl$rtcIRTCRoomEventHandler$1.LIZ) {
            xrCallingCoreImpl$rtcIRTCRoomEventHandler$1.onLeaveRoom(new RTCRoomStats() { // from class: X.0xSj
            });
        }
        this.f7374m = null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void initAudioDeviceModuleHelper() {
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAudioDeviceModuleHelper mAudioDeviceModuleHelper is null? ");
        boolean z2 = false;
        if (this.v == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", workHandler is null? ");
        if (this.p != null) {
            z2 = true;
        }
        sb.append(z2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrCallingCoreImpl", StringBuilderCache.release(sb), 1);
        TransmitHandler transmitHandler = this.p;
        if (this.v == null && transmitHandler != null) {
            this.v = new C629750OgE(this.a, transmitHandler);
            C629750OgE c629750OgE = this.v;
            if (c629750OgE != null) {
                C1820520xMl c1820520xMl = this.b;
                c629750OgE.LIZIZ(c1820520xMl.LJFF, c1820520xMl.LJ);
            }
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final synchronized void release() {
        this.c.LJIILIIL();
        LJIJI().LIZJ.clear();
        LJJIII(this, BuildConfig.BUILD_TYPE, new ALambdaS867S0100000_36(this, 63), 2);
        synchronized (this.w) {
            this.w.wait(PageSessionHandleDelay.DEFAULT);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release 2 <-----, thread=");
            sb.append(ThreadMethodProxy.currentThread());
            LJJIIJZLJL(this, "XrCallingCoreImpl", "main_process", StringBuilderCache.release(sb), 17);
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.q;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quitSafely();
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.o;
            if (pthreadHandlerThreadV22 != null) {
                pthreadHandlerThreadV22.quitSafely();
            }
            this.o = null;
            this.n = null;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("release 2 <-----, thread=");
            sb2.append(ThreadMethodProxy.currentThread());
            LJJIIJZLJL(this, "XrCallingCoreImpl", "main_process", StringBuilderCache.release(sb2), 17);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void toOnTheCall() {
        boolean z;
        boolean z2;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        List<ServerRoomParticipant> participantList;
        List<? extends VideoStreamDescription> list;
        VideoStreamDescription videoStreamDescription;
        Pair<Integer, Integer> pair;
        C1824000xSN c1824000xSN = this.f;
        boolean z3 = false;
        if (c1824000xSN != null) {
            DynamicResolutionOptType dynamicResolutionOptType = DynamicResolutionOptType.FIND_LOWER_COMPARE_WITH_REMOTE;
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(c1824000xSN.LIZJ);
            if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && (participantList = serverRoom.getParticipantList()) != null && participantList.size() == 2 && (list = c1824000xSN.LIZLLL.LIZ) != null && (videoStreamDescription = (VideoStreamDescription) CollectionsKt___CollectionsKt.first((List) list)) != null && (pair = videoStreamDescription.videoSize) != null) {
                Integer num = (Integer) pair.first;
                Integer num2 = (Integer) pair.second;
                Intrinsics.checkNotNull(num);
                int iIntValue = num.intValue();
                Intrinsics.checkNotNull(num2);
                String json = GsonUtil.toJson(new DynamicResolutionRemoteVideoParams(iIntValue, num2.intValue()));
                int optInt = dynamicResolutionOptType.getOptInt();
                Intrinsics.checkNotNull(json);
                XrMsgModel xrMsgModel = new XrMsgModel(C500380Jd3.LIZ(), Integer.valueOf(XrMsgType.DYNAMIC_RESOLUTION_OPT.getValue()), GsonUtil.toJson(new DynamicResolutionOptContent(optInt, json)), null);
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ResolutionOptType2 sendRTMMsg  content->");
                sb.append(json);
                xrRtcLogger.LJI("xr_economy_opt_strategy", StringBuilderCache.release(sb));
                c1824000xSN.LIZ.getMessageAbility().sendRTMMessage(c1824000xSN.LIZIZ, c1824000xSN.LIZJ, null, xrMsgModel);
            }
        }
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            XRLiveCoreController.a.getClass();
            XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
            if (xrRoomInfo != null && xrRoomInfo.LJIILJJIL() > 2) {
                z = true;
            } else {
                z = false;
            }
            c1823860xS9.h = z;
            c1823860xS9.c = !(!C1818670xJm.LIZIZ);
            c1823860xS9.d = !ScreenLockUtils.LIZ();
            XrRoomInfo xrRoomInfo2 = XRLiveCoreController.e;
            if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null && xrEvnModel.isFloatWindow()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1823860xS9.e = z2;
            if (xrRoomInfo2 != null && xrRoomInfo2.LJJIIJ()) {
                z3 = true;
            }
            c1823860xS9.g = z3;
            c1823860xS9.b = true;
            c1823860xS9.LJIILL("toOnTheCall");
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void setCameraDevice(int i) {
        this.H = i;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void onBackground(boolean z) {
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            c1823860xS9.onBackground(z);
        }
    }

    public static boolean LJIJJLI(AudioRoute audioRoute) {
        if (audioRoute != AudioRoute.AUDIO_ROUTE_HEADSET && audioRoute != AudioRoute.AUDIO_ROUTE_HEADSET_BLUETOOTH && audioRoute != AudioRoute.AUDIO_ROUTE_HEADSET_USB) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void setExpressionDetectListener(InterfaceC1814810xDY interfaceC1814810xDY) {
        LJJIII(this, "setExpressionDetectListener", new ALambdaS561S0200000_36(interfaceC1814810xDY, this, 25), 2);
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void setFilter(String str) {
        LJJIII(this, null, new ALambdaS212S1100000_36(this, str, 3), 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean unregisterBackgroundMusicVolumeListener(InterfaceC1824200xSh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.x.remove(listener);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean unregisterLiveCoreListener(InterfaceC1823600xRj xrLiveCoreListener) {
        Intrinsics.checkNotNullParameter(xrLiveCoreListener, "xrLiveCoreListener");
        return this.f7375t.remove(xrLiveCoreListener);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void getEffectHandler(Function1<? super Long, Unit> handlerCallback) {
        Intrinsics.checkNotNullParameter(handlerCallback, "handlerCallback");
        LJJIII(this, "XrCallingCoreImpl getEffectHandler", new ALambdaS561S0200000_36((Function1) handlerCallback, (Function1<? super Long, Unit>) this, (XrCallingCoreImpl) 20), 2);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean registerBackgroundMusicVolumeListener(InterfaceC1824200xSh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.x.contains(listener) && this.x.add(listener)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean registerLiveCoreListener(InterfaceC1823600xRj xrLiveCoreListener) {
        Intrinsics.checkNotNullParameter(xrLiveCoreListener, "xrLiveCoreListener");
        if (!this.f7375t.contains(xrLiveCoreListener) && this.f7375t.add(xrLiveCoreListener)) {
            return true;
        }
        return false;
    }

    public static List LJIILL(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof C1828450xZY) {
            arrayList.add(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                arrayList.addAll(LJIILL(viewGroup.getChildAt(i)));
            }
        }
        return arrayList;
    }

    public final void LJJ(AudioRoute audioRoute) throws JSONException {
        String str;
        if (SettingsXrBluetoothUsageReport.LIZ() && !XrAudioOutputSwitch.LIZ()) {
            if (this.V != audioRoute && audioRoute != null) {
                int i = C1820350xMU.LIZIZ[audioRoute.ordinal()];
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        str = "call_wired_headphone_connect";
                    }
                } else {
                    str = "call_bluetooth_connect";
                }
                String str2 = C1817500xHt.LIZ;
                C1817500xHt.LJIILIIL(LJIJ(), str);
            }
            this.V = audioRoute;
        }
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void composerAppendNodes(String[] var1) {
        Intrinsics.checkNotNullParameter(var1, "var1");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("composerAppendNodes # var1 = ");
        sb.append(ArraysKt___ArraysKt.toList(var1));
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrCallingCoreImpl", strRelease);
        LJJIII(this, null, new ALambdaS561S0200000_36(this, var1, 16), 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final int enableAudioRender(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioRender enable->");
        sb.append(z);
        sb.append(" ret = ");
        sb.append(-1);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "enableAudioRender", StringBuilderCache.release(sb), 17);
        return -1;
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void enableEffect(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable = ");
        sb.append(z);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "enableEffect", StringBuilderCache.release(sb), 17);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enableEffect, enable = ");
        sb2.append(z);
        LJJIII(this, StringBuilderCache.release(sb2), new ALambdaS147S0110000_36(this, z, 3), 2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstLocalAudioFrame, streamIndex = ");
        sb.append(streamIndex);
        xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onFirstLocalAudioFrame(streamIndex);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onWarning(int i) {
        if (-5002 == i || -5003 == i || -5005 == i) {
            Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().LLILL(2, i, i, String.valueOf(i), new Exception(String.valueOf(i)));
            }
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void setBackgroundMusicVolume(float f) {
        AudioDeviceModule.AudioRenderSink audioRenderSinkLIZ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBackgroundMusicVolume ");
        sb.append(f);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrCallingCoreImpl", StringBuilderCache.release(sb), 1);
        C629750OgE c629750OgE = this.v;
        if (c629750OgE != null && (audioRenderSinkLIZ = c629750OgE.LIZ()) != null) {
            audioRenderSinkLIZ.setVolume(f);
        }
        Iterator<InterfaceC1824200xSh> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().LIZ(f);
        }
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void setSticker(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filterPath = ");
        sb.append(str);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "setSticker", StringBuilderCache.release(sb), 17);
        LJJIII(this, null, new ALambdaS212S1100000_36(str, this, 4), 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void startVideoCapture(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/innerpush/camera, startVideoCapture from = ");
        sb.append(from);
        IMLog.i(StringBuilderCache.release(sb));
        LJJIII(this, "startVideoCapture", new ALambdaS867S0100000_36(this, 69), 2);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void stopVideoCapture(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/innerpush/camera, stopVideoCapture from = ");
        sb.append(from);
        IMLog.i(StringBuilderCache.release(sb));
        LJJIIJZLJL(this, "XrCallingCoreImpl", "Capture", "stopVideoCapture", 17);
        LJJIII(this, "stopVideoCapture", new ALambdaS867S0100000_36(this, 73), 2);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void changeLiveCorePreview(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseLiveCorePreview, isPreviewPause = ");
        sb.append(this.T);
        sb.append(", pause = ");
        sb.append(z);
        sb.append(", isEnableVideoCapture=");
        sb.append(this.U);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "Capture", StringBuilderCache.release(sb), 17);
        if (!this.U || this.T == z) {
            return;
        }
        this.T = z;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pauseLiveCorePreview, isPreviewPause = ");
        sb2.append(this.T);
        sb2.append(", isEnableVideoCapture = ");
        sb2.append(this.U);
        LJJIII(this, StringBuilderCache.release(sb2), new ALambdaS147S0110000_36(this, z, 2), 2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioRouteChanged(AudioRoute audioRoute) throws JSONException {
        LJJIIJZLJL(this, "XrCallingCoreImpl", "onAudioRouteChanged", null, 25);
        LJJ(audioRoute);
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJZI();
        }
        this.c.LJIIJ(audioRoute);
        if (!LJIJJLI(this.F) && !LJIJJLI(audioRoute)) {
            this.F = audioRoute;
            return;
        }
        this.F = audioRoute;
        boolean zLJIJJLI = LJIJJLI(audioRoute);
        Iterator<InterfaceC1823600xRj> it2 = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            it2.next().LLF(zLJIJJLI);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onError(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError, code: ");
        sb.append(i);
        Exception exc = new Exception(StringBuilderCache.release(sb));
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("code= ");
            sb2.append(i);
            sb2.append(",ex=");
            sb2.append(exc.getMessage());
            it.next().LLILL(0, -3, i, StringBuilderCache.release(sb2), exc);
        }
        new LinkedHashMap().put("code2", String.valueOf(i));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
        String str;
        C1823820xS5 c1823820xS5;
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onFirstRemoteAudioFrame(remoteStreamKey);
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRemoteAudioFrame, remoteStreamKey = ");
        sb.append(remoteStreamKey);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        if (remoteStreamKey != null && (str = remoteStreamKey.userId) != null) {
            C1822660xQD c1822660xQDLIZ = this.u.LIZ(str);
            if (!c1822660xQDLIZ.LIZLLL) {
                c1822660xQDLIZ.LIZLLL = true;
                Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LLIIL(str, c1822660xQDLIZ);
                }
            }
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) throws JSONException {
        LocalAudioPropertiesInfo localAudioPropertiesInfo;
        AudioPropertiesInfo audioPropertiesInfo;
        super.onLocalAudioPropertiesReport(localAudioPropertiesInfoArr);
        if (localAudioPropertiesInfoArr != null && (localAudioPropertiesInfo = (LocalAudioPropertiesInfo) ArraysKt___ArraysKt.firstOrNull(localAudioPropertiesInfoArr)) != null && (audioPropertiesInfo = localAudioPropertiesInfo.audioPropertiesInfo) != null) {
            XRLiveCoreController.a.getClass();
            XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
            if (xrRoomInfo != null && xrRoomInfo.LJIIJ != null) {
                C1817880xIV.LJI(audioPropertiesInfo.linearVolume, audioPropertiesInfo.nonlinearVolume, audioPropertiesInfo.vad, true);
            }
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIILII(localAudioPropertiesInfoArr);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void setEnableSpeakerphone(boolean z) {
        C0P0B c0p0b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable = ");
        sb.append(z);
        sb.append(",mProcessThreadHandler=");
        sb.append(this.n);
        sb.append(", mRtcEngineHelper?.rtcEngine=");
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb != null) {
            c0p0b = c1824140xSb.LIZ;
        } else {
            c0p0b = null;
        }
        sb.append(c0p0b);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "setEnableSpeakerphone", StringBuilderCache.release(sb), 17);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setEnableSpeakerphone, enable = ");
        sb2.append(z);
        LJJIII(this, StringBuilderCache.release(sb2), new ALambdaS147S0110000_36(z, this, 4), 2);
    }

    public final void LJJIFFI(String str) {
        try {
            C1824140xSb c1824140xSb = this.f7374m;
            if (c1824140xSb != null) {
                C1824180xSf c1824180xSf = c1824140xSb.LIZIZ;
                if (c1824180xSf != null) {
                    String str2 = this.f7373O;
                    if (str2 != null && str2.length() != 0) {
                        c1824180xSf.LIZ.setUserVisibility(true);
                        RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.COMMUNICATION, false, false, false, false);
                        String str3 = this.P;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("voip_session_id", this.Q);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        int iJoinRoom = c1824180xSf.LIZ.joinRoom(str2, new UserInfo(str3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), true, rTCRoomConfig);
                        if (iJoinRoom == 0) {
                            C1818020xIj c1818020xIj = C1818020xIj.LIZIZ;
                            String roomId = c1824180xSf.LIZ.getRoomId();
                            c1818020xIj.LIZ.getClass();
                            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
                            if (xrRoomInfoLIZJ != null) {
                                xrRoomInfoLIZJ.LJ = true;
                                return;
                            }
                            return;
                        }
                        if (iJoinRoom < 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("joinRoom error->");
                            sb.append(iJoinRoom);
                            throw new XrtcInvalidException(StringBuilderCache.release(sb));
                        }
                        return;
                    }
                    throw new XrtcInvalidException("rtcToken is null or empty");
                }
                throw new XrtcInvalidException("rtcRoomWrapper is null");
            }
            throw new XrtcInvalidException("rtcEngineHelper is null");
        } catch (XrtcInvalidException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.xrc1", "rea1joro", "com/bytedance/android/xr/monitor/XrtcInvalidException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(e.getMessage());
            sb2.append("   uid->");
            sb2.append(this.P);
            sb2.append("  rtcToken->");
            sb2.append(this.f7373O);
            sb2.append(" from->");
            sb2.append(str);
            C1819650xLM.LIZ("join_room_error", StringBuilderCache.release(sb2), true);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, X.InterfaceC1818900xK9
    public final void setRuntimeParameters(String sceneId) throws JSONException {
        C0P0B c0p0b;
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sceneId = ");
        sb.append(sceneId);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "setRuntimeParameters", StringBuilderCache.release(sb), 17);
        JSONObject jSONObject = new JSONObject();
        if (((Boolean) XrEnableDumpDebugExp.LIZ.getValue()).booleanValue()) {
            JSONObject jSONObjectPut = new JSONObject().put("enable", true).put("mode", "all");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
            sb2.append('/');
            jSONObject.put("rtc.audio_dump", jSONObjectPut.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringBuilderCache.release(sb2)));
        }
        if (Intrinsics.areEqual(ApiServiceProxy.LIZ().LJIJJLI(), Boolean.TRUE)) {
            jSONObject.put("rtc.cellular_enhancement", new JSONObject().put("screen_audio", false).put("audio", true).put(UGCMonitor.TYPE_VIDEO, false).put("screen_video", false));
        }
        jSONObject.put("rtc.enable_skip_bluetooth_connect_permission", true);
        if (sceneId.length() > 0) {
            jSONObject.put("rtc.audio_scene_id", sceneId);
        }
        if (C303200zj.LIZ()) {
            LJJIII(this, "setRuntimeParameters", new ALambdaS561S0200000_36(this, jSONObject, 26), 2);
            return;
        }
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb == null || (c0p0b = c1824140xSb.LIZ) == null) {
            return;
        }
        c0p0b.LJIIIIZZ(jSONObject);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void setGlobalGuardWrapper(IRTCEngineEventHandler iRTCEngineEventHandler, IRTCRoomEventHandler iRTCRoomEventHandler) {
        this.k = iRTCEngineEventHandler;
        this.l = iRTCRoomEventHandler;
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void composerReloadNodes(String[] var1, int i) {
        Intrinsics.checkNotNullParameter(var1, "var1");
        LJJIII(this, null, new ALambdaS561S0200000_36(this, var1, 17), 3);
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void composerRemoveNodes(String[] var1, int i) {
        Intrinsics.checkNotNullParameter(var1, "var1");
        LJJIII(this, null, new ALambdaS561S0200000_36(this, var1, 18), 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void switchStreamSize(boolean z, String str) {
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        while (it.hasNext()) {
            it.next().LLFFF(str, z);
        }
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void composerSetMode(int i, int i2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("composerSetMode # var1 = ");
        sb.append(i);
        sb.append(", var2 = ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrCallingCoreImpl", strRelease);
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void composerSetNodes(String[] var1, int i) {
        Intrinsics.checkNotNullParameter(var1, "var1");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("composerSetNodes # var1 = ");
        sb.append(ArraysKt___ArraysKt.toList(var1));
        sb.append(", var2 = ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrCallingCoreImpl", strRelease);
        LJJIII(this, null, new ALambdaS561S0200000_36(this, var1, 19), 3);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameRendered(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        super.onFirstRemoteVideoFrameRendered(remoteStreamKey, videoFrameInfo);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRemoteVideoFrameRendered, remoteStreamKey =");
        sb.append(remoteStreamKey);
        sb.append(", frameInfo = ");
        sb.append(videoFrameInfo);
        xrRtcLogger.LJI("XrCallingCoreImplcallback", StringBuilderCache.release(sb));
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLILLIZIL(remoteStreamKey, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartAudioCapture(String str, String str2) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStartAudioCapture, uid = ");
        sb.append(str2);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onUserStartAudioCapture(str, str2);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIIIZ(str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartVideoCapture(String str, String str2) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStartVideoCapture, uid = ");
        sb.append(str2);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onUserStartVideoCapture(str, str2);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJZ(str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopAudioCapture(String str, String str2) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStopAudioCapture, uid = ");
        sb.append(str2);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onUserStopAudioCapture(str, str2);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIIII(str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopVideoCapture(String str, String str2) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStopVideoCapture, uid = ");
        sb.append(str2);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onUserStopVideoCapture(str, str2);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLI(str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onConnectionStateChanged(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConnectionStateChanged state-");
        sb.append(i);
        sb.append(" reason -");
        sb.append(i2);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "rtcEventCallback", StringBuilderCache.release(sb), 17);
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onConnectionStateChanged(i, i2);
        }
        if (i != 1) {
            if (i == 6) {
                Iterator<InterfaceC1823600xRj> it2 = this.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    it2.next().onConnectionLost();
                }
                return;
            }
            return;
        }
        Iterator<InterfaceC1823600xRj> it3 = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            it3.next().onConnectionInterrupted();
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalVideoFrameCaptured(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstLocalVideoFrameCaptured, streamIndex = ");
        sb.append(streamIndex);
        sb.append(", frameInfo = ");
        sb.append(videoFrameInfo);
        xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onFirstLocalVideoFrameCaptured(streamIndex, videoFrameInfo);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLILII(streamIndex, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioStateChanged(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLocalAudioStateChanged, curUid->");
        sb.append(this.D);
        sb.append(", state = ");
        sb.append(localAudioStreamState);
        sb.append(", error = ");
        sb.append(localAudioStreamError);
        xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onLocalAudioStateChanged(localAudioStreamState, localAudioStreamError);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJLLL(localAudioStreamState, localAudioStreamError);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] audioPropertiesInfos, int i) throws JSONException {
        AudioPropertiesInfo audioPropertiesInfo;
        Intrinsics.checkNotNullParameter(audioPropertiesInfos, "audioPropertiesInfos");
        RemoteAudioPropertiesInfo remoteAudioPropertiesInfo = (RemoteAudioPropertiesInfo) ArraysKt___ArraysKt.firstOrNull(audioPropertiesInfos);
        if (remoteAudioPropertiesInfo != null && (audioPropertiesInfo = remoteAudioPropertiesInfo.audioPropertiesInfo) != null) {
            XRLiveCoreController.a.getClass();
            XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
            if (xrRoomInfo != null && xrRoomInfo.LJIIJ != null) {
                C1817880xIV.LJI(audioPropertiesInfo.linearVolume, audioPropertiesInfo.nonlinearVolume, audioPropertiesInfo.vad, false);
            }
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIIIJ(audioPropertiesInfos, i);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, X.InterfaceC1818900xK9
    public final void setAudioScenario(int i, boolean z) {
        AudioScenarioType audioScenarioType;
        C0P0B c0p0b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model = ");
        sb.append(i);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "setAudioScenario", StringBuilderCache.release(sb), 17);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    audioScenarioType = AudioScenarioType.GAMESTREAMING;
                } else {
                    audioScenarioType = AudioScenarioType.GAMESTREAMING;
                }
            } else {
                audioScenarioType = AudioScenarioType.CHATROOM;
            }
        } else {
            audioScenarioType = AudioScenarioType.DEFAULT;
        }
        if (C303200zj.LIZ()) {
            LJJIII(this, "setAudioScenario", new ALambdaS561S0200000_36(this, audioScenarioType, 22), 2);
            return;
        }
        if (z) {
            C1824140xSb c1824140xSb = this.f7374m;
            if (c1824140xSb == null || (c0p0b = c1824140xSb.LIZ) == null) {
                return;
            }
            c0p0b.LJ(audioScenarioType);
            return;
        }
        LJJIII(this, "setAudioScenario", new ALambdaS561S0200000_36(this, audioScenarioType, 23), 2);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void setRemoteAudioPlaybackVolume(String uid, int i) {
        C1824140xSb c1824140xSb;
        C0P0B c0p0b;
        Intrinsics.checkNotNullParameter(uid, "uid");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVolume uid = ");
        sb.append(uid);
        sb.append(", volume = ");
        sb.append(i);
        sb.append(", mRoomID = ");
        sb.append(this.B);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrCallingCoreImpl", StringBuilderCache.release(sb), 1);
        if (this.B != null && (c1824140xSb = this.f7374m) != null && (c0p0b = c1824140xSb.LIZ) != null) {
            String str = this.B;
            if (c0p0b.LIZ != null) {
                c0p0b.LIZ.setRemoteAudioPlaybackVolume(new RemoteStreamKey(str, uid, StreamIndex.STREAM_INDEX_MAIN), i);
            }
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void switchFeedShare(boolean z, String str) {
        StateResult stateResultLJJIL;
        C1824040xSR c1824040xSR = this.g;
        if (c1824040xSR != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSwitchFeedShare - ");
            sb.append(z);
            xrRtcLogger.LJI("xr_economy_opt_strategy", StringBuilderCache.release(sb));
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(c1824040xSR.LIZJ);
            if (xrRoomInfoLIZJ != null) {
                if (z) {
                    stateResultLJJIL = xrRoomInfoLIZJ.LJJIL(Action.VIDEO_2_FEED);
                } else {
                    stateResultLJJIL = xrRoomInfoLIZJ.LJJIL(Action.FEED_2_VIDEO);
                }
                C1819720xLT.LIZ(c1824040xSR.LIZ, c1824040xSR.LIZIZ, c1824040xSR.LIZJ, stateResultLJJIL);
            }
        }
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSwitchFeedShare, feedShare = ");
            sb2.append(z);
            xrRtcLogger2.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb2));
            c1823860xS9.g = z;
            c1823860xS9.LJIILL("onSwitchFeedShare");
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void switchFloatWindow(boolean z, String str) {
        StateResult stateResultLJJIL;
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        while (it.hasNext()) {
            it.next().LLILLJJLI(str, z);
        }
        C1824030xSQ c1824030xSQ = this.e;
        if (c1824030xSQ != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSwitchFloatWindow - ");
            sb.append(z);
            xrRtcLogger.LJI("xr_economy_opt_strategy", StringBuilderCache.release(sb));
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(c1824030xSQ.LIZJ);
            if (xrRoomInfoLIZJ != null) {
                if (z) {
                    stateResultLJJIL = xrRoomInfoLIZJ.LJJIL(Action.SCREEN_2_POP_UP);
                } else {
                    stateResultLJJIL = xrRoomInfoLIZJ.LJJIL(Action.POP_UP_2_SCREEN);
                }
                C1819720xLT.LIZ(c1824030xSQ.LIZ, c1824030xSQ.LIZIZ, c1824030xSQ.LIZJ, stateResultLJJIL);
            }
        }
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSwitchFloatWindow, floatWindow = ");
            sb2.append(z);
            xrRtcLogger2.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb2));
            c1823860xS9.e = z;
            c1823860xS9.LJIILL("onSwitchFloatWindow");
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void switchMultiPlayer(boolean z, String str) {
        StateResult stateResultLJJIL;
        C1824050xSS c1824050xSS = this.h;
        if (c1824050xSS != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSwitchMultiPlayer - ");
            sb.append(z);
            xrRtcLogger.LJI("xr_economy_opt_strategy", StringBuilderCache.release(sb));
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(c1824050xSS.LIZJ);
            if (xrRoomInfoLIZJ != null) {
                if (z) {
                    stateResultLJJIL = xrRoomInfoLIZJ.LJJIL(Action.DOUBLE_2_MULTI);
                } else {
                    stateResultLJJIL = xrRoomInfoLIZJ.LJJIL(Action.MULTI_2_DOUBLE);
                }
                C1819720xLT.LIZ(c1824050xSS.LIZ, c1824050xSS.LIZIZ, c1824050xSS.LIZJ, stateResultLJJIL);
            }
        }
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSwitchMultiPlayer, multiPlayer = ");
            sb2.append(z);
            xrRtcLogger2.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb2));
            c1823860xS9.h = z;
            c1823860xS9.LJIILL("onSwitchMultiPlayer");
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void switchSmallScreen(boolean z, String str) {
        StateResult stateResultLJJIL;
        C1824060xST c1824060xST = this.i;
        if (c1824060xST != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSwitchScreen - ");
            sb.append(z);
            xrRtcLogger.LJI("xr_economy_opt_strategy", StringBuilderCache.release(sb));
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(c1824060xST.LIZJ);
            if (xrRoomInfoLIZJ != null) {
                if (z) {
                    stateResultLJJIL = xrRoomInfoLIZJ.LJJIL(Action.BIG_2_SMALL);
                } else {
                    stateResultLJJIL = xrRoomInfoLIZJ.LJJIL(Action.SMALL_2_BIG);
                }
                C1819720xLT.LIZ(c1824060xST.LIZ, c1824060xST.LIZIZ, c1824060xST.LIZJ, stateResultLJJIL);
            }
        }
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSwitchSmallScreen, smallScreen = ");
            sb2.append(z);
            xrRtcLogger2.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb2));
            c1823860xS9.f = z;
            c1823860xS9.LJIILL("onSwitchSmallScreen");
        }
    }

    public final void LJJIIJ(String str, boolean z) {
        C0P0B c0p0b;
        MirrorType mirrorType;
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
            boolean z2 = false;
            if (!z) {
                mirrorType = MirrorType.MIRROR_TYPE_NONE;
            } else if (!((Boolean) XrMirrorCameraTypeExp.LIZ.getValue()).booleanValue()) {
                mirrorType = MirrorType.MIRROR_TYPE_RENDER_AND_ENCODER;
            } else {
                String str2 = this.G;
                if (str2 != null && str2.length() != 0) {
                    mirrorType = MirrorType.MIRROR_TYPE_RENDER_AND_ENCODER;
                } else {
                    mirrorType = MirrorType.MIRROR_TYPE_RENDER;
                }
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = new StringBuilder("trySetMirrorCameraType, isFront->");
            sb.append(z);
            sb.append(", currentStikerIsNull->");
            String str3 = this.G;
            if (str3 == null || str3.length() == 0) {
                z2 = true;
            }
            sb.append(z2);
            xrRtcLogger.LJI("XrCallingCoreImpl", sb.toString());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trySetMirrorCameraType, targetMirrorType = ");
            sb2.append(mirrorType);
            sb2.append(", from = ");
            sb2.append(str);
            xrRtcLogger.LJI("XrCallingCoreImpl", StringBuilderCache.release(sb2));
            if (c0p0b.LIZ != null) {
                c0p0b.LIZ.setLocalVideoMirrorType(mirrorType);
                return;
            }
            return;
        }
        XrRtcLogger.LIZ.LJI("XrCallingCoreImpl", "trySetMirrorCameraType failed,cause rtcEngine is Null");
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameDecoded(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) throws Exception {
        String str;
        String str2;
        TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk;
        TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk2;
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRemoteVideoFrameDecoded, remoteUid = ");
        C1828450xZY c1828450xZY = null;
        if (remoteStreamKey != null) {
            str = remoteStreamKey.userId;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", frameInfo = ");
        sb.append(videoFrameInfo);
        xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onFirstRemoteVideoFrameDecoded(remoteStreamKey, videoFrameInfo);
        }
        C1823860xS9 c1823860xS9 = this.j;
        if (c1823860xS9 != null) {
            c1823860xS9.onFirstRemoteVideoFrameDecoded(remoteStreamKey, videoFrameInfo);
        }
        if (remoteStreamKey == null || (str2 = remoteStreamKey.userId) == null || this.y == null || this.f7374m == null) {
            return;
        }
        C1822660xQD c1822660xQDLIZ = this.u.LIZ(str2);
        try {
            C1823870xSA c1823870xSA = this.y;
            Intrinsics.checkNotNull(c1823870xSA);
            C1824140xSb c1824140xSb = this.f7374m;
            Intrinsics.checkNotNull(c1824140xSb);
            C0P0B c0p0b = c1824140xSb.LIZ;
            Intrinsics.checkNotNull(c0p0b);
            C0P0C c0p0c = c0p0b.LJ;
            Intrinsics.checkNotNullExpressionValue(c0p0c, "getRtcExtInfo(...)");
            C1823880xSB c1823880xSBLIZ = c1823870xSA.LIZ(str2, c0p0c);
            if (c1823880xSBLIZ != null && (textureViewSurfaceTextureListenerC2362791HUk2 = c1823880xSBLIZ.LIZJ) != null) {
                textureViewSurfaceTextureListenerC2362791HUk2.LIZ();
                C1824140xSb c1824140xSb2 = this.f7374m;
                if (c1824140xSb2 != null) {
                    c1824140xSb2.LIZJ(textureViewSurfaceTextureListenerC2362791HUk2, str2);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFirstRemoteVideoFrameDecoded, tag2, userId=");
            sb2.append(str2);
            sb2.append(", sink=");
            if (c1823880xSBLIZ == null) {
                textureViewSurfaceTextureListenerC2362791HUk = null;
            } else {
                textureViewSurfaceTextureListenerC2362791HUk = c1823880xSBLIZ.LIZJ;
            }
            sb2.append(textureViewSurfaceTextureListenerC2362791HUk);
            sb2.append(", xrUser=");
            sb2.append(c1822660xQDLIZ);
            sb2.append(", xsLiveCoreListeners=");
            sb2.append(this.f7375t.size());
            xrRtcLogger.LJI("XrCallingCoreImpl", StringBuilderCache.release(sb2));
            if (c1823880xSBLIZ != null) {
                c1828450xZY = c1823880xSBLIZ.LIZIZ;
            }
            c1822660xQDLIZ.LIZIZ = c1828450xZY;
            if (!c1822660xQDLIZ.LIZJ) {
                c1822660xQDLIZ.LIZJ = true;
                Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LJLLI(str2, c1822660xQDLIZ, remoteStreamKey, videoFrameInfo);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.xrc1", "ofirrem1vifradec5", "java/lang/Exception", ProfileManager.VERSION);
            C1819650xLM.LIZ("onFirstRemoteVideoFrameDecoded", "no_fix", true);
            throw e;
        }
    }

    @Override // X.InterfaceC1816770xGi
    public final void LIZJ(String str, long j, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC1816770xGi
    public final void LIZLLL(String str, long j, RecordState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void enableAudioVolumeIndication(final int i, int i2, final boolean z) {
        LJJIII(this, "enableAudioVolumeIndication", new Function0<Unit>() { // from class: com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl.enableAudioVolumeIndication.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C0P0B c0p0b;
                C1824140xSb c1824140xSb = XrCallingCoreImpl.this.f7374m;
                if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
                    AudioPropertiesConfig audioPropertiesConfig = new AudioPropertiesConfig(i, false, z);
                    if (c0p0b.LIZ != null) {
                        c0p0b.LIZ.enableAudioPropertiesReport(audioPropertiesConfig);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 2);
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void appendComposerNodesWithTag(String[] nodePaths, int i, String[] strArr) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendComposerNodesWithTag # nodePaths = ");
        sb.append(ArraysKt___ArraysKt.toList(nodePaths));
        sb.append(", nodeNum=");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrCallingCoreImpl", strRelease);
        LJJIII(this, null, new ALambdaS561S0200000_36(this, nodePaths, 15), 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void muteAllRemoteStreamOpt(boolean z, StreamOptType streamOptType, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(streamOptType, "streamOptType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteAllRemoteStreamOpt, mute = ");
        sb.append(z);
        sb.append(", type = ");
        sb.append(streamOptType.name());
        LJJIII(this, StringBuilderCache.release(sb), new ALambdaS47S0310000_36(this, (XrCallingCoreImpl) streamOptType, (StreamOptType) z, (boolean) function1, (Function1<? super Integer, Unit>) 0), 2);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, X.InterfaceC1818390xJK
    public final void muteLocalStreamOpt(boolean z, StreamOptType streamOptType, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(streamOptType, "streamOptType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLocalStreamOpt, mute = ");
        sb.append(z);
        sb.append(", type = ");
        sb.append(streamOptType.name());
        LJJIII(this, StringBuilderCache.release(sb), new ALambdaS47S0310000_36(z, (boolean) streamOptType, (StreamOptType) this, (XrCallingCoreImpl) function1, (Function1<? super Integer, Unit>) 1), 2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioFramePlayStateChanged(String str, RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioFramePlayStateChanged, user = ");
        sb.append(rtcUser);
        sb.append(", state = ");
        sb.append(firstFramePlayState);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        super.onAudioFramePlayStateChanged(str, rtcUser, firstFramePlayState);
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIIJI(rtcUser, firstFramePlayState);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoFramePlayStateChanged(String str, RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
        super.onVideoFramePlayStateChanged(str, rtcUser, firstFramePlayState);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoFramePlayStateChanged, user =");
        sb.append(rtcUser);
        sb.append(", state = ");
        sb.append(firstFramePlayState);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLFF(rtcUser, firstFramePlayState);
        }
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void setComposerNodesWithTag(String[] nodePaths, int i, String[] strArr) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setComposerNodesWithTag # nodePaths = ");
        sb.append(ArraysKt___ArraysKt.toList(nodePaths));
        sb.append(", nodeNum=");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrCallingCoreImpl", strRelease);
        LJJIII(this, null, new ALambdaS561S0200000_36(this, nodePaths, 24), 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, X.InterfaceC1818390xJK
    public final void updateCaptureParams(Integer num, Integer num2, Integer num3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCaptureParams, width = ");
        sb.append(num);
        sb.append(", height = ");
        sb.append(num2);
        sb.append(", fps = ");
        sb.append(num3);
        LJJIII(this, StringBuilderCache.release(sb), new ALambdaS155S0400000_36(this, num, num2, num3, 1), 2);
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void composerUpdateNode(final String var1, final String var2, final float f) {
        Intrinsics.checkNotNullParameter(var1, "var1");
        Intrinsics.checkNotNullParameter(var2, "var2");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("composerUpdateNode # var1 = ");
        sb.append(var1);
        sb.append(", var2 = ");
        sb.append(var2);
        sb.append(", var3=");
        sb.append(f);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrCallingCoreImpl", strRelease);
        LJJIII(this, null, new Function0<Unit>() { // from class: com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl.composerUpdateNode.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C0P0B c0p0b;
                IVideoEffect iVideoEffectLIZJ;
                C1824140xSb c1824140xSb = XrCallingCoreImpl.this.f7374m;
                if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null && (iVideoEffectLIZJ = c0p0b.LIZJ()) != null) {
                    iVideoEffectLIZJ.updateEffectNode(var1, var2, f);
                }
                return Unit.INSTANCE;
            }
        }, 3);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void downGrade(boolean z, int i, Function0<Unit> function0) {
        boolean z2;
        if (this.z == z) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Boolean bool = this.b.LJII;
        Boolean bool2 = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(bool, bool2);
        if (Intrinsics.areEqual(this.b.LJIIIIZZ, bool2) && i > 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downGrade enable = ");
        sb.append(z);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "downGrade", StringBuilderCache.release(sb), 17);
        this.z = z;
        if (z) {
            LJJIII(this, "downGrade release", new ALambdaS20S0120000_36(this, z2, zAreEqual, 0), 2);
        } else {
            LJJIII(this, "downGrade rebuild", new ALambdaS15S0220000_36(this, (XrCallingCoreImpl) z2, zAreEqual, (boolean) function0, (Function0<Unit>) 0), 2);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, X.InterfaceC1818570xJc
    public final void initLocalPreview(C1828450xZY textureView, boolean z, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPreview, uid = ");
        sb.append(this.P);
        sb.append(", textureView ");
        sb.append(textureView);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "Capture", StringBuilderCache.release(sb), 17);
        long jLIZJ = XrUserManager.LIZJ();
        C1823870xSA c1823870xSA = this.y;
        if (c1823870xSA != null) {
            String uid = String.valueOf(jLIZJ);
            synchronized (c1823870xSA) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                C1823880xSB c1823880xSB = c1823870xSA.LIZJ.get(uid);
                if (c1823880xSB == null) {
                    c1823870xSA.LIZJ.put(uid, new C1823880xSB(c1823870xSA, uid, textureView, null));
                } else if (!Intrinsics.areEqual(c1823880xSB.LIZIZ, textureView)) {
                    c1823880xSB.LIZ(true);
                    c1823870xSA.LIZJ.put(uid, new C1823880xSB(c1823870xSA, uid, textureView, null));
                }
            }
        }
        LJJIII(this, "startPreview", new ALambdaS310S0300000_36(this, (XrCallingCoreImpl) textureView, (C1828450xZY) callback, (Function0<Unit>) 4), 2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioFrameSendStateChanged(String str, RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioFrameSendStateChanged, curUid->");
        sb.append(this.D);
        sb.append(", user = ");
        sb.append(rtcUser);
        sb.append(", state = ");
        sb.append(firstFrameSendState);
        xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onAudioFrameSendStateChanged(str, rtcUser, firstFrameSendState);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJLLLLLL(rtcUser, firstFrameSendState);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalVideoStateChanged(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLocalVideoStateChanged, curUid->");
        sb.append(this.D);
        sb.append(", streamIndex = ");
        sb.append(streamIndex);
        sb.append(", state = ");
        sb.append(localVideoStreamState);
        sb.append(", error = ");
        sb.append(localVideoStreamError);
        xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onLocalVideoStateChanged(streamIndex, localVideoStreamState, localVideoStreamError);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIIIILZ(streamIndex, localVideoStreamState, localVideoStreamError);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioStateChanged(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteAudioStateChanged, key = ");
        sb.append(remoteStreamKey);
        sb.append(", state = ");
        sb.append(remoteAudioState);
        sb.append(", reason = ");
        sb.append(remoteAudioStateChangeReason);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        super.onRemoteAudioStateChanged(remoteStreamKey, remoteAudioState, remoteAudioStateChangeReason);
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJLZ(remoteStreamKey, remoteAudioState, remoteAudioStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoStateChanged(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteVideoStateChanged, streamKey = ");
        sb.append(remoteStreamKey);
        sb.append(", videoState = ");
        sb.append(remoteVideoState);
        sb.append(", videoStateReason = ");
        sb.append(remoteVideoStateChangeReason);
        xrRtcLogger.LJI("XrCallingCoreImpl_xrcallback", StringBuilderCache.release(sb));
        super.onRemoteVideoStateChanged(remoteStreamKey, remoteVideoState, remoteVideoStateChangeReason);
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIFFJFJJ(remoteStreamKey, remoteVideoState, remoteVideoStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoFrameSendStateChanged(String str, RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        C1823820xS5 c1823820xS5;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoFrameSendStateChanged, curUid->");
        sb.append(this.D);
        sb.append(", user = ");
        sb.append(rtcUser);
        sb.append(", state = ");
        sb.append(firstFrameSendState);
        xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfoLJIJ = LJIJ();
        if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
            c1823820xS5.onVideoFrameSendStateChanged(str, rtcUser, firstFrameSendState);
        }
        Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIILZL(rtcUser, firstFrameSendState);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0xSC] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0xSD] */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl$rtcIRTCRoomEventHandler$1] */
    public XrCallingCoreImpl(Context context, C1820520xMl liveCoreConfig, InterfaceC1824020xSP xrOutputOperator) {
        C1823860xS9 c1823860xS9;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveCoreConfig, "liveCoreConfig");
        Intrinsics.checkNotNullParameter(xrOutputOperator, "xrOutputOperator");
        this.a = context;
        this.b = liveCoreConfig;
        this.c = xrOutputOperator;
        this.d = new C1824170xSe();
        if (((Number) XrRTCSuperResolutionExp.LIZ.getValue()).intValue() > 0) {
            c1823860xS9 = new C1823860xS9(this);
        } else {
            c1823860xS9 = null;
        }
        this.j = c1823860xS9;
        this.f7375t = new CopyOnWriteArrayList<>();
        this.u = new C1823960xSJ();
        this.w = new Object();
        this.x = new CopyOnWriteArrayList<>();
        this.D = XrUserManager.LIZJ();
        this.E = 2;
        this.F = AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;
        this.H = 1;
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 59));
        this.f7372J = new InterfaceC1824100xSX() { // from class: X.0xSC
            @Override // X.InterfaceC1824100xSX
            public final C0P0C getExtraInfo() {
                C0P0B c0p0b;
                C1824140xSb c1824140xSb = this.LIZ.f7374m;
                if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
                    return c0p0b.LJ;
                }
                return null;
            }

            @Override // X.InterfaceC1824100xSX
            public final void LIZ(String uid) {
                C0P0B c0p0b;
                Intrinsics.checkNotNullParameter(uid, "uid");
                XrCallingCoreImpl xrCallingCoreImpl = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeRemoteVideoRender, uid = ");
                sb.append(uid);
                XrCallingCoreImpl.LJJIIJZLJL(xrCallingCoreImpl, "XrCallingCoreImpl", "mRenderViewRebuildInterface", StringBuilderCache.release(sb), 17);
                RemoteStreamKey remoteStreamKey = new RemoteStreamKey(this.LIZ.B, uid, StreamIndex.STREAM_INDEX_MAIN);
                C1824140xSb c1824140xSb = this.LIZ.f7374m;
                if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
                    c0p0b.LJII(remoteStreamKey, null, VideoPixelFormat.I420);
                }
            }

            @Override // X.InterfaceC1824100xSX
            public final void LIZIZ(TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk, String uid) {
                C0P0B c0p0b;
                Intrinsics.checkNotNullParameter(uid, "uid");
                XrCallingCoreImpl xrCallingCoreImpl = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setupRemoteVideoRender, uid = ");
                sb.append(uid);
                sb.append(", onerVideoSink = ");
                sb.append(textureViewSurfaceTextureListenerC2362791HUk);
                XrCallingCoreImpl.LJJIIJZLJL(xrCallingCoreImpl, "XrCallingCoreImpl", "mRenderViewRebuildInterface", StringBuilderCache.release(sb), 17);
                RemoteStreamKey remoteStreamKey = new RemoteStreamKey(this.LIZ.B, uid, StreamIndex.STREAM_INDEX_MAIN);
                C1824140xSb c1824140xSb = this.LIZ.f7374m;
                if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
                    c0p0b.LJII(remoteStreamKey, textureViewSurfaceTextureListenerC2362791HUk, VideoPixelFormat.I420);
                }
            }
        };
        this.K = new InterfaceC1815630xEs() { // from class: X.0xSD
            @Override // X.InterfaceC1815630xEs
            public final void LIZIZ(String seiJsonStr) {
                Intrinsics.checkNotNullParameter(seiJsonStr, "seiJsonStr");
            }

            @Override // X.InterfaceC1815630xEs
            public final Long LIZ(String msg) {
                boolean z;
                C1824180xSf c1824180xSf;
                Intrinsics.checkNotNullParameter(msg, "msg");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendRoomMessage-> engine ready = ");
                C1824140xSb c1824140xSb = this.LIZ.f7374m;
                if (c1824140xSb != null && c1824140xSb.LIZIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", msg = ");
                sb.append(msg);
                xrRtcLogger.LJI("XrCallingCoreImpl", StringBuilderCache.release(sb));
                C1824140xSb c1824140xSb2 = this.LIZ.f7374m;
                if (c1824140xSb2 == null || (c1824180xSf = c1824140xSb2.LIZIZ) == null) {
                    return null;
                }
                return Long.valueOf(c1824180xSf.LIZ.sendRoomMessage(msg));
            }

            @Override // X.InterfaceC1815630xEs
            public final Long LLIIJLIL(String uid, String msg) {
                boolean z;
                C1824180xSf c1824180xSf;
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(msg, "msg");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendUserMessage-> engine ready = ");
                C1824140xSb c1824140xSb = this.LIZ.f7374m;
                if (c1824140xSb != null && c1824140xSb.LIZIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", uid = ");
                sb.append(uid);
                sb.append(" msg = ");
                sb.append(msg);
                xrRtcLogger.LJI("XrCallingCoreImpl", StringBuilderCache.release(sb));
                C1824140xSb c1824140xSb2 = this.LIZ.f7374m;
                if (c1824140xSb2 == null || (c1824180xSf = c1824140xSb2.LIZIZ) == null) {
                    return null;
                }
                return Long.valueOf(c1824180xSf.LIZ.sendUserMessage(uid, msg, MessageConfig.RELIABLE_ORDERED));
            }
        };
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 62));
        this.R = new AbstractC1824160xSd() { // from class: com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl$rtcIRTCRoomEventHandler$1
            public int LIZIZ;

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamAdd(RTCStream rTCStream) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamAdd,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", stream = ");
                sb.append(rTCStream);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC1824160xSd, com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onLeaveRoom(RTCRoomStats rTCRoomStats) {
                boolean zLJJIIZ;
                XrRoomInfo xrRoomInfoLIZJ;
                this.LIZ = false;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLeaveRoom, curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", stats = ");
                sb.append(rTCRoomStats);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                Iterator<InterfaceC1823600xRj> it = this.LIZJ.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC1823600xRj next = it.next();
                    String str = this.LIZJ.B;
                    ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                    if (str != null && (xrRoomInfoLIZJ = C1817110xHG.LIZJ(str)) != null) {
                        zLJJIIZ = xrRoomInfoLIZJ.LJJIIZ();
                    } else {
                        zLJJIIZ = false;
                    }
                    next.LLFII(str, zLJJIIZ);
                }
                C1818020xIj c1818020xIj = C1818020xIj.LIZIZ;
                new ALambdaS867S0100000_36(this.LIZJ, 65);
                c1818020xIj.getClass();
                c1818020xIj.LIZ.getClass();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onLocalStreamStats(LocalStreamStats localStreamStats) {
                if (localStreamStats != null) {
                    XrCallingCoreImpl xrCallingCoreImpl = this.LIZJ;
                    long jLIZJ = XrUserManager.LIZJ();
                    Iterator<InterfaceC1823600xRj> it = xrCallingCoreImpl.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LLIIZ(localStreamStats.txQuality, localStreamStats.rxQuality, String.valueOf(jLIZJ), true);
                    }
                    Iterator<InterfaceC1823600xRj> it2 = xrCallingCoreImpl.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().LLIIJLIL(localStreamStats);
                    }
                    xrCallingCoreImpl.A = localStreamStats.videoStats.inputFrameRate;
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRemoteStreamStats(RemoteStreamStats remoteStreamStats) {
                if (remoteStreamStats != null) {
                    XrCallingCoreImpl xrCallingCoreImpl = this.LIZJ;
                    String str = remoteStreamStats.uid;
                    if (str == null) {
                        return;
                    }
                    Iterator<InterfaceC1823600xRj> it = xrCallingCoreImpl.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LLIIZ(remoteStreamStats.txQuality, remoteStreamStats.rxQuality, str, false);
                    }
                    Iterator<InterfaceC1823600xRj> it2 = xrCallingCoreImpl.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().LJZL(remoteStreamStats);
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStats(RTCRoomStats rTCRoomStats) {
                boolean z;
                boolean z2;
                XrCallingCoreImpl xrCallingCoreImpl = this.LIZJ;
                xrCallingCoreImpl.getClass();
                boolean zLJIJJ = ApiServiceProxy.LIZ().LJIJJ();
                if (System.currentTimeMillis() - xrCallingCoreImpl.S > 1800000) {
                    z = true;
                } else {
                    z = false;
                }
                if (rTCRoomStats != null && (rTCRoomStats.txCellularKBitrate > 50 || rTCRoomStats.rxCellularKBitrate > 50)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2 && zLJIJJ) {
                    xrCallingCoreImpl.S = System.currentTimeMillis();
                    XrToast xrToast = XrToast.a;
                    ToastType toastType = ToastType.TYPE_NORMAL;
                    xrToast.getClass();
                    XrToast.LIZJ("", "已自动使用移动网络改善通话质量", toastType, 3000);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserJoined(UserInfo userInfo) {
                C1823820xS5 c1823820xS5;
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserJoined, curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", userInfo = ");
                sb.append(userInfo.uid);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                String str = userInfo.uid;
                if (str == null) {
                    return;
                }
                C1822660xQD c1822660xQDLIZ = this.LIZJ.u.LIZ(str);
                XrRoomInfo xrRoomInfoLJIJ = this.LIZJ.LJIJ();
                if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
                    String str2 = userInfo.uid;
                    xrRtcLogger.LJI("XrFrameMonitorV2", "onUserJoined, uid = " + str2);
                    if (str2 != null) {
                        c1823820xS5.z.add(str2);
                        if (!Intrinsics.areEqual(str2, c1823820xS5.f3769O)) {
                            c1823820xS5.B = true;
                        }
                        c1823820xS5.A = RangesKt___RangesKt.coerceAtLeast(c1823820xS5.A, c1823820xS5.z.size());
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("user_id", str2);
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_voip_other_join_rtc_room", c1823820xS5.LJIILLIIL(eventMapBuilderNewBuilder), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "onUserJoined", "(Lcom/ss/bytertc/engine/UserInfo;)V", "0");
                    }
                }
                Iterator<InterfaceC1823600xRj> it = this.LIZJ.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LJLL(str, c1822660xQDLIZ, this.LIZJ.B);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomMessageReceived(String str, String str2) {
                this.LIZJ.LJIJI().onRoomMessageReceived(str, str2);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomMessageSendResult(long j, int i) {
                this.LIZJ.LJIJI().onRoomMessageSendResult(j, i);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserMessageReceived(String str, String str2) {
                this.LIZJ.LJIJI().onUserMessageReceived(str, str2);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserMessageSendResult(long j, int i) {
                this.LIZJ.LJIJI().onUserMessageSendResult(j, i);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamRemove(RTCStream rTCStream, StreamRemoveReason streamRemoveReason) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamRemove,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", stream = ");
                sb.append(rTCStream);
                sb.append(", reason = ");
                sb.append(streamRemoveReason);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserPublishStream(String str, MediaStreamType mediaStreamType) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserPublishStream,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str);
                sb.append(", type = ");
                sb.append(mediaStreamType);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onNetworkQuality(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) throws JSONException {
                C1817880xIV c1817880xIV;
                if (networkQualityStats != null) {
                    XRLiveCoreController.a.getClass();
                    XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
                    if (xrRoomInfo != null && (c1817880xIV = xrRoomInfo.LJIIJ) != null) {
                        String uid = networkQualityStats.uid;
                        Intrinsics.checkNotNullExpressionValue(uid, "uid");
                        xrRoomInfo.LJIIZILJ();
                        String str = "";
                        double d = networkQualityStats.fractionLost;
                        int i = networkQualityStats.rtt;
                        int i2 = networkQualityStats.totalBandwidth;
                        int i3 = networkQualityStats.txQuality;
                        int i4 = networkQualityStats.rxQuality;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("uid", uid);
                        String str2 = c1817880xIV.a;
                        if (str2 != null) {
                            str = str2;
                        }
                        jSONObject.put("room_id", str);
                        jSONObject.put("lost", d);
                        jSONObject.put("rtt", i);
                        jSONObject.put("bandWidth", i2);
                        jSONObject.put("txQuality", i3);
                        jSONObject.put("rxQuality", i4);
                        C1817880xIV.LJII(new DefaultXReadableMapImpl(jSONObject), "im.onKefuCallNetQualityCallback");
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamPublishSuccess(String str, boolean z) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamPublishSuccess,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str);
                sb.append(", isScreen = ");
                sb.append(z);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                Iterator<InterfaceC1823600xRj> it = this.LIZJ.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LJLLILLLL(str);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserLeave(String str, int i) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLeave, curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str);
                sb.append(", reason = ");
                sb.append(i);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                if (str == null) {
                    return;
                }
                XrCallingCoreImpl xrCallingCoreImpl = this.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("msg_info_user_leaved ");
                sb2.append(str);
                XrCallingCoreImpl.LJJIIJZLJL(xrCallingCoreImpl, "XrCallingCoreImpl", "interact", StringBuilderCache.release(sb2), 17);
                C1823860xS9 c1823860xS92 = this.LIZJ.j;
                if (c1823860xS92 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onUserLeave, uid = ");
                    sb3.append(str);
                    xrRtcLogger.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb3));
                    c1823860xS92.i.remove(str);
                    c1823860xS92.j.remove(str);
                }
                C1823960xSJ c1823960xSJ = this.LIZJ.u;
                c1823960xSJ.getClass();
                C1822660xQD c1822660xQD = c1823960xSJ.LIZ.get(str);
                if (c1822660xQD != null) {
                    XrCallingCoreImpl xrCallingCoreImpl2 = this.LIZJ;
                    Iterator<InterfaceC1823600xRj> it = xrCallingCoreImpl2.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LLILLL(str, c1822660xQD);
                    }
                    C1823960xSJ c1823960xSJ2 = xrCallingCoreImpl2.u;
                    c1823960xSJ2.getClass();
                    c1823960xSJ2.LIZ.remove(c1822660xQD.LIZ);
                }
                C1823870xSA c1823870xSA = this.LIZJ.y;
                if (c1823870xSA != null) {
                    synchronized (c1823870xSA) {
                        if (c1823870xSA.LIZJ.containsKey(str)) {
                            C1823880xSB c1823880xSB = c1823870xSA.LIZJ.get(str);
                            if (c1823880xSB != null) {
                                c1823880xSB.LIZ(true);
                            }
                            c1823870xSA.LIZJ.remove(str);
                        }
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamSubscribed(int i, String str, SubscribeConfig subscribeConfig) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamSubscribed,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", userId = ");
                sb.append(str);
                sb.append(", info = ");
                sb.append(subscribeConfig);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserUnpublishStream(String str, MediaStreamType mediaStreamType, StreamRemoveReason streamRemoveReason) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserUnpublishStream,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str);
                sb.append(", type = ");
                sb.append(mediaStreamType);
                sb.append(", reason = ");
                sb.append(streamRemoveReason);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserPublishStreamAudio(String str, String str2, boolean z) {
                C1823820xS5 c1823820xS5;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserPublishStreamAudio, curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str2);
                sb.append(", isPublish = ");
                sb.append(z);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                XrRoomInfo xrRoomInfoLJIJ = this.LIZJ.LJIJ();
                if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUserPublishStreamAudio, uid = ");
                    sb2.append(str2);
                    sb2.append(", isSelf = ");
                    sb2.append(c1823820xS5.LJIJ(str2));
                    xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb2));
                    if (str2 != null && !Intrinsics.areEqual(str2, c1823820xS5.f3769O)) {
                        try {
                            c1823820xS5.c.lock();
                            if (z) {
                                c1823820xS5.G.add(str2);
                                if (c1823820xS5.LJIILL()) {
                                    c1823820xS5.M = true;
                                }
                            } else {
                                c1823820xS5.G.remove(str2);
                            }
                        } finally {
                            c1823820xS5.c.unlock();
                        }
                    }
                }
                if (z) {
                    Iterator<InterfaceC1823600xRj> it = this.LIZJ.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LLII(str2, MuteState.MUTE_STATE_OFF);
                    }
                    Iterator<InterfaceC1823600xRj> it2 = this.LIZJ.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().LLILZ(str2, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                    }
                    return;
                }
                Iterator<InterfaceC1823600xRj> it3 = this.LIZJ.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    it3.next().LLII(str2, MuteState.MUTE_STATE_ON);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserPublishStreamVideo(String str, String str2, boolean z) {
                C1823820xS5 c1823820xS5;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserPublishStreamVideo, curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str2);
                sb.append(", isPublish = ");
                sb.append(z);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                XrRoomInfo xrRoomInfoLJIJ = this.LIZJ.LJIJ();
                if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUserPublishStreamVideo, uid = ");
                    sb2.append(str2);
                    sb2.append(", isSelf = ");
                    sb2.append(c1823820xS5.LJIJ(str2));
                    xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb2));
                    if (str2 != null && !Intrinsics.areEqual(str2, c1823820xS5.f3769O)) {
                        try {
                            c1823820xS5.c.lock();
                            if (z) {
                                c1823820xS5.H.add(str2);
                                if (c1823820xS5.LJIILL()) {
                                    c1823820xS5.N = true;
                                }
                            } else {
                                c1823820xS5.H.remove(str2);
                            }
                        } finally {
                            c1823820xS5.c.unlock();
                        }
                    }
                }
                if (z) {
                    Iterator<InterfaceC1823600xRj> it = this.LIZJ.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LJLLJ(str2, MuteState.MUTE_STATE_OFF);
                    }
                    Iterator<InterfaceC1823600xRj> it2 = this.LIZJ.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().LLILZ(str2, MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO);
                    }
                    return;
                }
                Iterator<InterfaceC1823600xRj> it3 = this.LIZJ.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    it3.next().LJLLJ(str2, MuteState.MUTE_STATE_ON);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamStateChanged(String str, String str2, int i, String str3) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamStateChanged,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str2);
                sb.append(", state = ");
                sb.append(i);
                sb.append(", extraInfo = ");
                sb.append(str3);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onAudioPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
                C1823820xS5 c1823820xS5;
                String string;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioPublishStateChanged, curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str2);
                sb.append(", state = ");
                sb.append(publishState);
                sb.append(", reason = ");
                sb.append(publishStateChangeReason);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                XrRoomInfo xrRoomInfoLJIJ = this.LIZJ.LJIJ();
                if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAudioPublishStateChanged, roomId = ");
                    sb2.append(str);
                    sb2.append(", uid = ");
                    sb2.append(str2);
                    sb2.append(", state = ");
                    sb2.append(publishState);
                    sb2.append(", reason = ");
                    sb2.append(publishStateChangeReason);
                    xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(str2, c1823820xS5.f3769O) && publishState != null) {
                        int i = C1819530xLA.LIZJ[publishState.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                if (publishStateChangeReason == null || (string = publishStateChangeReason.toString()) == null) {
                                    string = "unknown";
                                }
                                c1823820xS5.C1 = string;
                                return;
                            }
                            return;
                        }
                        c1823820xS5.Z = 1;
                        c1823820xS5.C1 = "";
                        if (c1823820xS5.L0 > 0) {
                            return;
                        }
                        c1823820xS5.L0 = SystemClock.elapsedRealtime() - c1823820xS5.b;
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onAudioSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
                Integer numValueOf;
                C1823820xS5 c1823820xS5;
                String string;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioSubscribeStateChanged,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str2);
                sb.append(", state = ");
                sb.append(subscribeState);
                sb.append(", reason = ");
                sb.append(subscribeStateChangeReason);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                XrRoomInfo xrRoomInfoLJIJ = this.LIZJ.LJIJ();
                if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAudioSubscribeStateChanged, uid = ");
                    sb2.append(str2);
                    sb2.append(", isSelf = ");
                    sb2.append(c1823820xS5.LJIJ(str2));
                    xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb2));
                    if (subscribeState == SubscribeState.SUBSCRIBED || (subscribeState == SubscribeState.UNSUBSCRIBED && subscribeStateChangeReason == SubscribeStateChangeReason.REMOTE_UNPUBLISH)) {
                        c1823820xS5.l = true;
                        if (c1823820xS5.v <= 0) {
                            c1823820xS5.v = SystemClock.elapsedRealtime() - c1823820xS5.b;
                        }
                    } else {
                        if (subscribeStateChangeReason == null || (string = subscribeStateChangeReason.toString()) == null) {
                            string = "unknown";
                        }
                        c1823820xS5.n = string;
                    }
                }
                Iterator<InterfaceC1823600xRj> it = this.LIZJ.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC1823600xRj next = it.next();
                    if (subscribeState != null) {
                        numValueOf = Integer.valueOf(subscribeState.ordinal());
                    } else {
                        numValueOf = null;
                    }
                    next.LLIL(Boolean.TRUE, numValueOf, str2);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onVideoPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
                C1823820xS5 c1823820xS5;
                String string;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoPublishStateChanged, curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str2);
                sb.append(", state = ");
                sb.append(publishState);
                sb.append(", reason = ");
                sb.append(publishStateChangeReason);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                XrRoomInfo xrRoomInfoLJIJ = this.LIZJ.LJIJ();
                if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onVideoPublishStateChanged, roomId = ");
                    sb2.append(str);
                    sb2.append(", uid = ");
                    sb2.append(str2);
                    sb2.append(", state = ");
                    sb2.append(publishState);
                    sb2.append(", reason = ");
                    sb2.append(publishStateChangeReason);
                    xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(str2, c1823820xS5.f3769O) && publishState != null) {
                        int i = C1819530xLA.LIZJ[publishState.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                if (publishStateChangeReason == null || (string = publishStateChangeReason.toString()) == null) {
                                    string = "unknown";
                                }
                                c1823820xS5.H1 = string;
                                return;
                            }
                            return;
                        }
                        c1823820xS5.f3771Y = 1;
                        c1823820xS5.H1 = "";
                        if (c1823820xS5.H0 > 0) {
                            return;
                        }
                        c1823820xS5.H0 = SystemClock.elapsedRealtime() - c1823820xS5.b;
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onVideoSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
                Integer numValueOf;
                C1823820xS5 c1823820xS5;
                String string;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoSubscribeStateChanged,curUid->");
                sb.append(this.LIZJ.D);
                sb.append(", uid = ");
                sb.append(str2);
                sb.append(", state = ");
                sb.append(subscribeState);
                sb.append(", reason = ");
                sb.append(subscribeStateChangeReason);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                XrRoomInfo xrRoomInfoLJIJ = this.LIZJ.LJIJ();
                if (xrRoomInfoLJIJ != null && (c1823820xS5 = xrRoomInfoLJIJ.LJJIJ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onVideoSubscribeStateChanged, uid = ");
                    sb2.append(str2);
                    sb2.append(", isSelf = ");
                    sb2.append(c1823820xS5.LJIJ(str2));
                    xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb2));
                    if (subscribeState == SubscribeState.SUBSCRIBED || (subscribeState == SubscribeState.UNSUBSCRIBED && subscribeStateChangeReason == SubscribeStateChangeReason.REMOTE_UNPUBLISH)) {
                        c1823820xS5.f3772m = true;
                        if (c1823820xS5.w <= 0) {
                            c1823820xS5.w = SystemClock.elapsedRealtime() - c1823820xS5.b;
                        }
                    } else {
                        if (subscribeStateChangeReason == null || (string = subscribeStateChangeReason.toString()) == null) {
                            string = "unknown";
                        }
                        c1823820xS5.o = string;
                    }
                }
                Iterator<InterfaceC1823600xRj> it = this.LIZJ.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC1823600xRj next = it.next();
                    if (subscribeState != null) {
                        numValueOf = Integer.valueOf(subscribeState.ordinal());
                    } else {
                        numValueOf = null;
                    }
                    next.LLIL(Boolean.FALSE, numValueOf, str2);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) throws JSONException {
                boolean zLJJIIZ;
                XrRoomInfo xrRoomInfoLIZJ;
                String strName;
                C1823820xS5 c1823820xS5;
                ServerRoom serverRoom;
                boolean z;
                C1823820xS5 c1823820xS52;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomStateChangedWithReason, roomId = ");
                sb.append(str);
                sb.append(", uid = ");
                sb.append(str2);
                sb.append(", state = ");
                sb.append(roomState);
                sb.append(", reason = ");
                sb.append(roomStateChangeReason);
                xrRtcLogger.LJI("core_rtc_handler", StringBuilderCache.release(sb));
                int iValue = 0;
                if (roomState == RoomState.JOIN_SUCCESS) {
                    if (roomStateChangeReason != null) {
                        int i = C643380P5h.LIZ[roomStateChangeReason.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                Iterator<InterfaceC1823600xRj> it = this.LIZJ.f7375t.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    it.next().LL();
                                }
                                return;
                            }
                            return;
                        }
                        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                        Lazy lazy = RoomInfoUtils.LIZ;
                        XrRoomInfo xrRoomInfoLIZIZ = RoomInfoUtils.LIZIZ(str);
                        XRLiveCoreController.a.getClass();
                        XrRtcMonitorHelper.LIZ.LJJIFFI(xrRoomInfoLIZIZ, true, (int) XRLiveCoreController.LIZ(), null, null);
                        XrRoomInfo xrRoomInfoLJIJ = this.LIZJ.LJIJ();
                        C1824030xSQ c1824030xSQ = null;
                        if (xrRoomInfoLJIJ != null && (c1823820xS52 = xrRoomInfoLJIJ.LJJIJ) != null) {
                            c1823820xS52.LJIJI(null, true);
                        }
                        Iterator<InterfaceC1823600xRj> it2 = this.LIZJ.f7375t.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            it2.next().LJLLLL(str, str2);
                        }
                        if (str != null) {
                            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                            XrRoomInfo xrRoomInfoLIZJ2 = C1817110xHG.LIZJ(str);
                            if (xrRoomInfoLIZJ2 != null && (serverRoom = xrRoomInfoLIZJ2.LIZJ) != null) {
                                Integer callType = serverRoom.getCallType();
                                int value = CallType.Call_TYPE_1V1.getValue();
                                if (callType != null && callType.intValue() == value) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                List<ServerRoomParticipant> participantList = serverRoom.getParticipantList();
                                if (participantList != null) {
                                    if (participantList.size() != 2) {
                                        z = false;
                                        if (participantList == null) {
                                            return;
                                        }
                                    }
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(participantList, 10));
                                    Iterator<T> it3 = participantList.iterator();
                                    while (it3.hasNext()) {
                                        arrayList.add(((ServerRoomParticipant) it3.next()).getUserId());
                                    }
                                    Iterator it4 = arrayList.iterator();
                                    while (it4.hasNext()) {
                                        Object next = it4.next();
                                        Long l = (Long) next;
                                        long jLIZJ = XrUserManager.LIZJ();
                                        if (l == null || l.longValue() != jLIZJ) {
                                            if (next != null && z) {
                                                XrCallingCoreImpl xrCallingCoreImpl = this.LIZJ;
                                                if (((Boolean) XrFloatWindowDowngradeExp.LIZ.getValue()).booleanValue()) {
                                                    c1824030xSQ = new C1824030xSQ(this.LIZJ, next.toString(), str);
                                                }
                                                xrCallingCoreImpl.e = c1824030xSQ;
                                                XrCallingCoreImpl xrCallingCoreImpl2 = this.LIZJ;
                                                xrCallingCoreImpl2.f = new C1824000xSN(xrCallingCoreImpl2, next.toString(), str, this.LIZJ.d);
                                                XrCallingCoreImpl xrCallingCoreImpl3 = this.LIZJ;
                                                xrCallingCoreImpl3.g = new C1824040xSR(xrCallingCoreImpl3, next.toString(), str);
                                                XrCallingCoreImpl xrCallingCoreImpl4 = this.LIZJ;
                                                xrCallingCoreImpl4.h = new C1824050xSS(xrCallingCoreImpl4, next.toString(), str);
                                                XrCallingCoreImpl xrCallingCoreImpl5 = this.LIZJ;
                                                xrCallingCoreImpl5.i = new C1824060xST(xrCallingCoreImpl5, next.toString(), str);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (roomState == RoomState.JOIN_FAILED) {
                    int i2 = this.LIZIZ + 1;
                    this.LIZIZ = i2;
                    if (i2 <= ((Number) XrRetryOptExp.LIZ.getValue()).intValue()) {
                        this.LIZJ.LJJIFFI("join-room-retry");
                        int i3 = this.LIZIZ;
                        if (roomStateChangeReason != null) {
                            iValue = roomStateChangeReason.value();
                        }
                        XrRetryOptExp.LIZ(i3, iValue, "join-room-retry");
                        return;
                    }
                    XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
                    Lazy lazy2 = RoomInfoUtils.LIZ;
                    XrRoomInfo xrRoomInfoLIZIZ2 = RoomInfoUtils.LIZIZ(str);
                    XRLiveCoreController.a.getClass();
                    int iLIZ = (int) XRLiveCoreController.LIZ();
                    if (roomStateChangeReason == null || (strName = roomStateChangeReason.name()) == null) {
                        strName = "";
                    }
                    xrRtcMonitorHelper2.LJJIFFI(xrRoomInfoLIZIZ2, false, iLIZ, "rtc_callback_failed", strName);
                    XrRoomInfo xrRoomInfoLJIJ2 = this.LIZJ.LJIJ();
                    if (xrRoomInfoLJIJ2 != null && (c1823820xS5 = xrRoomInfoLJIJ2.LJJIJ) != null) {
                        c1823820xS5.LJIJI(String.valueOf(roomStateChangeReason), false);
                    }
                    Iterator<InterfaceC1823600xRj> it5 = this.LIZJ.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                    while (it5.hasNext()) {
                        InterfaceC1823600xRj next2 = it5.next();
                        if (roomStateChangeReason != null) {
                            next2.LLILL(0, -1, roomStateChangeReason.value(), "", new Object[0]);
                        }
                    }
                    return;
                }
                if (roomState == RoomState.LEFT) {
                    Iterator<InterfaceC1823600xRj> it6 = this.LIZJ.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
                    while (it6.hasNext()) {
                        InterfaceC1823600xRj next3 = it6.next();
                        String str3 = this.LIZJ.B;
                        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
                        if (str3 != null && (xrRoomInfoLIZJ = C1817110xHG.LIZJ(str3)) != null) {
                            zLJJIIZ = xrRoomInfoLIZJ.LJJIIZ();
                        } else {
                            zLJJIIZ = false;
                        }
                        next3.LLFII(str3, zLJJIIZ);
                    }
                    C1818020xIj c1818020xIj = C1818020xIj.LIZIZ;
                    new ALambdaS867S0100000_36(this.LIZJ, 67);
                    c1818020xIj.getClass();
                    c1818020xIj.LIZ.getClass();
                }
            }
        };
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final boolean init(String rtcExtInfoAppId, C1818070xIo xrInteractConfig, boolean z) {
        Intrinsics.checkNotNullParameter(rtcExtInfoAppId, "rtcExtInfoAppId");
        Intrinsics.checkNotNullParameter(xrInteractConfig, "xrInteractConfig");
        if (!XRLiveCoreConfigHelper.LIZ) {
            MediaEngineFactory.setLogLevel(5);
            XRLiveCoreConfigHelper.LIZ = true;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("XRBaseModularizationProcessThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.o = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "XrCallingCoreImpl_init_mProcessThreadHandler");
        this.n = transmitHandler;
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("LiveCoreWorkThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV22);
        this.q = pthreadHandlerThreadV22;
        TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
        QmiHandler.setName2(transmitHandler2, "XrCallingCoreImpl_init_mWorkThreadHandler");
        TransmitHandler transmitHandler3 = transmitHandler2;
        this.p = transmitHandler3;
        if (this.v == null && transmitHandler3 != null) {
            this.v = new C629750OgE(this.a, transmitHandler3);
            C629750OgE c629750OgE = this.v;
            if (c629750OgE != null) {
                C1820520xMl c1820520xMl = this.b;
                c629750OgE.LIZIZ(c1820520xMl.LJFF, c1820520xMl.LJ);
            }
        }
        if (this.y == null) {
            this.y = new C1823870xSA(this.a, this.f7372J);
        }
        this.M = rtcExtInfoAppId;
        this.N = xrInteractConfig;
        return true;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0xSp] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0xSb] */
    public final Integer LJIJJ(String str, C1818070xIo c1818070xIo, String str2) {
        AudioRoute audioRouteLIZIZ;
        Integer num;
        AudioRoute audioRouteLIZIZ2;
        C0P0B c0p0b;
        C0P0B c0p0b2;
        C0P0B c0p0b3;
        C0P0B c0p0b4;
        AudioRoute audioRouteLIZIZ3 = null;
        if (this.f7374m != null) {
            return null;
        }
        this.c.LIZ();
        this.f7374m = new AbstractC1823840xS7(this.a, str, this, c1818070xIo, str2, new Object() { // from class: X.0xSp
        }) { // from class: X.0xSb
        };
        C1824140xSb c1824140xSb = this.f7374m;
        if (c1824140xSb != null && (c0p0b4 = c1824140xSb.LIZ) != null) {
            audioRouteLIZIZ = c0p0b4.LIZIZ();
        } else {
            audioRouteLIZIZ = null;
        }
        LJJ(audioRouteLIZIZ);
        this.c.LIZIZ(this);
        C1824140xSb c1824140xSb2 = this.f7374m;
        if (c1824140xSb2 != null && (c0p0b3 = c1824140xSb2.LIZ) != null) {
            c0p0b3.LIZIZ = this.d;
        }
        C1824140xSb c1824140xSb3 = this.f7374m;
        if (c1824140xSb3 != null) {
            NeptuneCoreSettings neptuneCoreSettings = this.r;
            if (neptuneCoreSettings == null) {
                neptuneCoreSettings = new NeptuneCoreSettings(544, 960, new CommonParams(1000000, 540, 960, 2, "AAC", "AAC-LC", "h264", "high", 15, ""));
            }
            try {
                c1824140xSb3.LIZ.LJIILJJIL(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.bas24", "in", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!((Boolean) XrKefuMediaModeExp.LIZ.getValue()).booleanValue() && !XrAudioOutputSwitch.LIZ()) {
                c1824140xSb3.LIZ.LIZLLL(AudioRoute.AUDIO_ROUTE_SPEAKERPHONE, false);
            }
            List listSingletonList = Collections.singletonList(new VideoStreamDescription(neptuneCoreSettings.getRtcBase().getRtcWidth(), neptuneCoreSettings.getRtcBase().getRtcHeight(), neptuneCoreSettings.getRtcBase().getFps(), neptuneCoreSettings.getRtcBase().getRtcBitrate() / 1000, 0));
            C0P0B c0p0b5 = c1824140xSb3.LIZ;
            StreamIndex streamIndex = StreamIndex.STREAM_INDEX_MAIN;
            c0p0b5.LJIIIZ(true, listSingletonList);
            C0P0B c0p0b6 = c1824140xSb3.LIZ;
            VideoSourceType videoSourceType = VideoSourceType.VIDEO_SOURCE_TYPE_INTERNAL;
            if (c0p0b6.LIZ != null) {
                c0p0b6.LIZ.setVideoSourceType(streamIndex, videoSourceType);
            }
            C0P0B c0p0b7 = c1824140xSb3.LIZ;
            if (c0p0b7.LIZ != null) {
                c0p0b7.LIZ.stopAudioCapture();
            }
            C0P0B c0p0b8 = c1824140xSb3.LIZ;
            AudioSourceType audioSourceType = AudioSourceType.AUDIO_SOURCE_TYPE_INTERNAL;
            if (c0p0b8.LIZ != null) {
                c0p0b8.LIZ.setAudioSourceType(audioSourceType);
            }
            C0P0B c0p0b9 = c1824140xSb3.LIZ;
            AudioRenderType audioRenderType = AudioRenderType.AUDIO_RENDER_TYPE_INTERNAL;
            if (c0p0b9.LIZ != null) {
                c0p0b9.LIZ.setAudioRenderType(audioRenderType);
            }
            c1824140xSb3.LIZ.LJIIJ();
            num = 0;
        } else {
            num = null;
        }
        C1824140xSb c1824140xSb4 = this.f7374m;
        if (c1824140xSb4 != null && (c0p0b2 = c1824140xSb4.LIZ) != null) {
            audioRouteLIZIZ2 = c0p0b2.LIZIZ();
        } else {
            audioRouteLIZIZ2 = null;
        }
        this.F = audioRouteLIZIZ2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAudioRoute, audioRoute = ");
        C1824140xSb c1824140xSb5 = this.f7374m;
        if (c1824140xSb5 != null && (c0p0b = c1824140xSb5.LIZ) != null) {
            audioRouteLIZIZ3 = c0p0b.LIZIZ();
        }
        sb.append(audioRouteLIZIZ3);
        sb.append(", preAudioRoute = ");
        sb.append(this.F);
        xrRtcLogger.LJI("XrCallingCoreImpl", StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f1  */
    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceiveRTMInfo(com.bytedance.android.xr.xrsdk_api.model.XrMsgModel r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl.onReceiveRTMInfo(com.bytedance.android.xr.xrsdk_api.model.XrMsgModel, java.lang.String, boolean):void");
    }

    public static void LJJIII(XrCallingCoreImpl xrCallingCoreImpl, final String tag, final Function0 runnable, int i) {
        if ((i & 1) != 0) {
            tag = "";
        }
        xrCallingCoreImpl.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TransmitHandler transmitHandler = xrCallingCoreImpl.n;
        if (transmitHandler == null) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrCallingCoreImpl", "runOnProcessHandler handler == null", 1);
        } else {
            transmitHandler.post(new Runnable(tag, runnable) { // from class: X.0xS2
                public CallbackRunnable _d_p;
                public final String a;
                public final Function0<Unit> b;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (this.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("runOnProcessHandler, ");
                        sb.append(this.a);
                        sb.append(" start <--");
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrCallingCoreImpl", StringBuilderCache.release(sb), 1);
                    }
                    this.b.invoke();
                    if (this.a.length() > 0) {
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("runOnProcessHandler, ");
                        sb2.append(this.a);
                        sb2.append(" end -->");
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrCallingCoreImpl", StringBuilderCache.release(sb2), 1);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    this.a = tag;
                    this.b = runnable;
                }
            });
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void preInitRtcEngine(String rtcExtInfoAppId, C1818070xIo xrInteractConfig, String callFrom, Function1<? super IXRLiveCore, Unit> function) {
        Intrinsics.checkNotNullParameter(rtcExtInfoAppId, "rtcExtInfoAppId");
        Intrinsics.checkNotNullParameter(xrInteractConfig, "xrInteractConfig");
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        Intrinsics.checkNotNullParameter(function, "function");
        C1818070xIo c1818070xIo = this.N;
        if (c1818070xIo != null) {
            String str = xrInteractConfig.LJII;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1818070xIo.LJII = str;
        }
        if (this.f7374m != null) {
            function.invoke(this);
        } else {
            LJJIII(this, "preInitRtcEngine", new ALambdaS26S2300000_36(this, (XrCallingCoreImpl) function, (Function1<? super IXRLiveCore, Unit>) rtcExtInfoAppId, (String) xrInteractConfig, (C1818070xIo) callFrom, (String) 0), 2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioDeviceStateChanged(String str, AudioDeviceType audioDeviceType, int i, int i2) {
        super.onAudioDeviceStateChanged(str, audioDeviceType, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioDeviceStateChanged, device_type = ");
        sb.append(audioDeviceType);
        sb.append(", device_state=");
        sb.append(i);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "rtcEventCallback", StringBuilderCache.release(sb), 17);
        if (audioDeviceType == AudioDeviceType.AUDIO_DEVICE_TYPE_CAPTURE_DEVICE) {
            this.E = i;
            if (i != 1) {
                if (i == 2) {
                    Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
                    while (it.hasNext()) {
                        it.next().LJLJLLL();
                    }
                }
            } else {
                Iterator<InterfaceC1823600xRj> it2 = this.f7375t.iterator();
                while (it2.hasNext()) {
                    it2.next().LLILIL();
                }
            }
        }
        Iterator<InterfaceC1823600xRj> it3 = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            it3.next().LLD(audioDeviceType, i);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void startInteractOld(C1818070xIo xrInteractConfig, String rtcExtraConfig, NeptuneCoreSettings neptuneCoreSettings, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(xrInteractConfig, "xrInteractConfig");
        Intrinsics.checkNotNullParameter(rtcExtraConfig, "rtcExtraConfig");
        Intrinsics.checkNotNullParameter(neptuneCoreSettings, "neptuneCoreSettings");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("XrCallingCoreImpl", "zhendc joinRoomConfig-> ing...");
        if (!TextUtils.isEmpty(rtcExtraConfig)) {
            JSONObject jSONObjectOptJSONObject = new JSONObject(rtcExtraConfig).optJSONObject("live_rtc_engine_config");
            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
            this.B = jSONObjectOptJSONObject.optString("rtc_channel_id");
        }
        this.s = xrInteractConfig;
        this.r = neptuneCoreSettings;
        xrRtcLogger.LJI("XrCallingCoreImpl", "joinRoomConfig-> ing...");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xrInteractConfig = ");
        sb.append(xrInteractConfig);
        sb.append(", rtcExtraConfig = ");
        sb.append(rtcExtraConfig);
        sb.append(", neptuneCoreSettings = ");
        sb.append(neptuneCoreSettings);
        LJJIIJZLJL(this, "XrCallingCoreImpl", "startInteract", StringBuilderCache.release(sb), 17);
        LJJIII(this, "startInteract", new ALambdaS44S1400000_36(this, (XrCallingCoreImpl) xrInteractConfig, (C1818070xIo) rtcExtraConfig, (String) neptuneCoreSettings, (NeptuneCoreSettings) function0, (Function0<Unit>) 0), 2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoDeviceStateChanged(String str, VideoDeviceType videoDeviceType, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("device_id = ");
        sb.append(str);
        sb.append(", device_type = ");
        sb.append(videoDeviceType);
        sb.append(", device_state = ");
        sb.append(i);
        sb.append(", device_error = ");
        sb.append(i2);
        LJJIIJZLJL(this, "XrCallingCoreImpl_xrcallback", "onVideoDeviceStateChanged", StringBuilderCache.release(sb), 17);
        super.onVideoDeviceStateChanged(str, videoDeviceType, i, i2);
        if (videoDeviceType == VideoDeviceType.VIDEO_DEVICE_TYPE_CAPTURE_DEVICE) {
            if (i != 1) {
                if (i == 2) {
                    Iterator<InterfaceC1823600xRj> it = this.f7375t.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LJLJLJ();
                    }
                }
            } else {
                Iterator<InterfaceC1823600xRj> it2 = this.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    it2.next().LLIIIL();
                }
            }
            if (i2 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("device state error, device_id = ");
                sb2.append(str);
                sb2.append(",  device_error ");
                sb2.append(i2);
                String strRelease = StringBuilderCache.release(sb2);
                Iterator<InterfaceC1823600xRj> it3 = this.f7375t.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    it3.next().LLILL(1, i2, 0L, strRelease, new Exception(strRelease));
                }
            }
        }
        Iterator<InterfaceC1823600xRj> it4 = this.f7375t.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            it4.next().LLFZ(str, videoDeviceType, i, i2);
        }
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJIILJJIL(String str, UpdateAction updateAction, long j, int i, Integer num) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        if (i == VoipStatus.ONTHECALL.getValue()) {
            this.c.LJIIJJI();
        }
    }

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    public final void replaceComposerNodesWithTag(String[] oldPaths, int i, String[] newPaths, int i2, String[] strArr) {
        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceComposerNodesWithTag # newPaths = ");
        sb.append(ArraysKt___ArraysKt.toList(newPaths));
        sb.append(", newNum=");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrCallingCoreImpl", strRelease);
        LJJIII(this, null, new ALambdaS561S0200000_36(this, newPaths, 21), 3);
    }

    public static void LJJIIJZLJL(XrCallingCoreImpl xrCallingCoreImpl, String tag, String subTag, String message, int i) {
        ILiveCoreLogger.Level level;
        if ((i & 1) != 0) {
            level = ILiveCoreLogger.Level.DEBUG;
        } else {
            level = null;
        }
        if ((i & 2) != 0) {
            tag = "XRtcLiveCore";
        }
        if ((i & 4) != 0) {
            subTag = "";
        }
        if ((i & 8) != 0) {
            message = "";
        }
        xrCallingCoreImpl.getClass();
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(message, "message");
        int i2 = C1820350xMU.LIZ[level.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(subTag);
                    sb.append("] ");
                    sb.append(message);
                    xrRtcLogger.LJFF(tag, StringBuilderCache.release(sb), null);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(subTag);
            sb2.append("] ");
            sb2.append(message);
            xrRtcLogger2.LJI(tag, StringBuilderCache.release(sb2));
            return;
        }
        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append('[');
        sb3.append(subTag);
        sb3.append("] ");
        sb3.append(message);
        xrRtcLogger3.LJI(tag, StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore
    public final void switchAllDisplayView(View view, boolean z, boolean z2, String from, DisplayViewSwitchType type) throws JSONException {
        C0P0B c0p0b;
        IVideoSink first;
        String second;
        C0P0B c0p0b2;
        IVideoSink first2;
        String second2;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!XrUseSurfaceViewExp.LIZ()) {
            return;
        }
        List listLJIILL = LJIILL(view);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/switch, switchAllDisplayView displayList size = ");
        ArrayList arrayList = (ArrayList) listLJIILL;
        sb.append(arrayList.size());
        sb.append(", type = ");
        sb.append(type);
        sb.append(", from = ");
        sb.append(from);
        sb.append(",  toUseSurface = ");
        sb.append(z);
        sb.append(",  immediately = ");
        sb.append(z2);
        IMLog.i(StringBuilderCache.release(sb));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1828450xZY c1828450xZY = (C1828450xZY) it.next();
            Integer numValueOf = null;
            if (type == DisplayViewSwitchType.both) {
                if (c1828450xZY.e != null && c1828450xZY.f != null) {
                    kotlin.Pair<IVideoSink, String> pairLIZJ = c1828450xZY.LIZJ(z, z2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("xr/switch, switchAllDisplayView remote, ");
                    if (pairLIZJ != null) {
                        first = pairLIZJ.getFirst();
                    } else {
                        first = null;
                    }
                    sb2.append(first);
                    sb2.append(", ");
                    if (pairLIZJ != null) {
                        second = pairLIZJ.getSecond();
                    } else {
                        second = null;
                    }
                    sb2.append(second);
                    IMLog.i(StringBuilderCache.release(sb2));
                    if (pairLIZJ != null && pairLIZJ.getFirst() != null && pairLIZJ.getSecond() != null) {
                        IMLog.i("xr/display, switchAllDisplayView remote2");
                        C1824140xSb c1824140xSb = this.f7374m;
                        if (c1824140xSb != null) {
                            numValueOf = Integer.valueOf(c1824140xSb.LIZJ(pairLIZJ.getFirst(), pairLIZJ.getSecond()));
                        }
                        String str = C1817500xHt.LIZ;
                        C1817500xHt.LJIJ(from, "both_remote", z, z2, numValueOf);
                    }
                } else {
                    IMLog.i("xr/switch, switchAllDisplayView local");
                    VideoCanvas videoCanvasLIZIZ = c1828450xZY.LIZIZ(z, z2);
                    if (videoCanvasLIZIZ != null) {
                        IMLog.i("xr/display, switchAllDisplayView local real");
                        C1824140xSb c1824140xSb2 = this.f7374m;
                        if (c1824140xSb2 != null && (c0p0b = c1824140xSb2.LIZ) != null) {
                            numValueOf = Integer.valueOf(c0p0b.LJI(StreamIndex.STREAM_INDEX_MAIN, videoCanvasLIZIZ));
                        }
                        String str2 = C1817500xHt.LIZ;
                        C1817500xHt.LJIJ(from, "both_local", z, z2, numValueOf);
                    }
                }
            } else if (type == DisplayViewSwitchType.localOnly) {
                if (c1828450xZY.e == null || c1828450xZY.f == null) {
                    IMLog.i("xr/switch, switchAllDisplayView local2");
                    VideoCanvas videoCanvasLIZIZ2 = c1828450xZY.LIZIZ(z, z2);
                    if (videoCanvasLIZIZ2 != null) {
                        IMLog.i("xr/switch, switchAllDisplayView local2 real");
                        C1824140xSb c1824140xSb3 = this.f7374m;
                        if (c1824140xSb3 != null && (c0p0b2 = c1824140xSb3.LIZ) != null) {
                            numValueOf = Integer.valueOf(c0p0b2.LJI(StreamIndex.STREAM_INDEX_MAIN, videoCanvasLIZIZ2));
                        }
                        String str3 = C1817500xHt.LIZ;
                        C1817500xHt.LJIJ(from, "only_local", z, z2, numValueOf);
                    }
                }
            } else if (type == DisplayViewSwitchType.remoteOnly && c1828450xZY.e != null && c1828450xZY.f != null) {
                kotlin.Pair<IVideoSink, String> pairLIZJ2 = c1828450xZY.LIZJ(z, z2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("xr/switch, switchAllDisplayView remote3, ");
                if (pairLIZJ2 != null) {
                    first2 = pairLIZJ2.getFirst();
                } else {
                    first2 = null;
                }
                sb3.append(first2);
                sb3.append(", ");
                if (pairLIZJ2 != null) {
                    second2 = pairLIZJ2.getSecond();
                } else {
                    second2 = null;
                }
                sb3.append(second2);
                IMLog.i(StringBuilderCache.release(sb3));
                if (pairLIZJ2 != null && pairLIZJ2.getFirst() != null && pairLIZJ2.getSecond() != null) {
                    IMLog.i("xr/switch, switchAllDisplayView remote4");
                    C1824140xSb c1824140xSb4 = this.f7374m;
                    if (c1824140xSb4 != null) {
                        numValueOf = Integer.valueOf(c1824140xSb4.LIZJ(pairLIZJ2.getFirst(), pairLIZJ2.getSecond()));
                    }
                    String str4 = C1817500xHt.LIZ;
                    C1817500xHt.LJIJ(from, "only_remote", z, z2, numValueOf);
                }
            }
        }
    }
}
