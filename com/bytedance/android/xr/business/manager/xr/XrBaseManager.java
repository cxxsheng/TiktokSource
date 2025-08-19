package com.bytedance.android.xr.business.manager.xr;

import X.AbstractC1814990xDq;
import X.AbstractC1818560xJb;
import X.C0PL3;
import X.C1812820xAL;
import X.C1813070xAk;
import X.C1813120xAp;
import X.C1813640xBf;
import X.C1814420xCv;
import X.C1814430xCw;
import X.C1814480xD1;
import X.C1814570xDA;
import X.C1814690xDM;
import X.C1814780xDV;
import X.C1814820xDZ;
import X.C1815140xE5;
import X.C1817060xHB;
import X.C1817220xHR;
import X.C1817880xIV;
import X.C1817940xIb;
import X.C1817960xId;
import X.C1817980xIf;
import X.C1818020xIj;
import X.C1818040xIl;
import X.C1818050xIm;
import X.C1818080xIp;
import X.C1818280xJ9;
import X.C1818490xJU;
import X.C1818670xJm;
import X.C1819920xLn;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1822660xQD;
import X.InterfaceC1813050xAi;
import X.InterfaceC1814810xDY;
import X.InterfaceC1814830xDa;
import X.InterfaceC1816770xGi;
import X.InterfaceC1817160xHL;
import X.InterfaceC1818240xJ5;
import X.InterfaceC1818880xK7;
import X.InterfaceC1819490xL6;
import X.InterfaceC1821030xNa;
import X.InterfaceC1822700xQH;
import X.InterfaceC1823580xRh;
import X.InterfaceC1823600xRj;
import X.InterfaceC1824560xTH;
import X.InterfaceC438830H2o;
import X.RunnableC1811180x7h;
import X.RunnableC1812570x9w;
import X.RunnableC1818290xJA;
import android.app.Activity;
import android.app.Application;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.ab.XrAbnormalTerminalOptExp;
import com.bytedance.android.xr.business.manager.xr.XrBaseManager;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.pull.ScreenLockUtils;
import com.bytedance.android.xr.business.rtcmanager.XrNoNetworkTimeoutMonitor;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AudioVolumeManager;
import com.bytedance.android.xr.business.rtcmanager.systemservice.RingMode;
import com.bytedance.android.xr.business.rtcmanager.systemservice.RingPlayer;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.common.phone.TelephonyStatusMonitor;
import com.bytedance.android.xr.common.phone.TelephonyStatusMonitor$removeTelephonyStatusListener$1;
import com.bytedance.android.xr.event.AvStateEventHelper;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController$onParticipantAudioVolumeChanged$1;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.interaction.chain.OperationManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.StopRingReason;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrPushOnCallEnableExpr;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService;
import com.bytedance.android.xrsdk.api.host.XrEnvChangedCallBack;
import com.bytedance.android.xrsdk.api.host.bus.IXQBus;
import com.bytedance.android.xrtc.host.bus.XQBusImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.IAudioFrameObserver;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.MuteState;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.VideoDeviceType;
import com.ss.bytertc.engine.utils.IAudioFrame;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public abstract class XrBaseManager implements InterfaceC1818880xK7, InterfaceC1823600xRj, InterfaceC1814830xDa {
    public static final C0PL3 I = new Object() { // from class: X.0PL3
    };

    /* renamed from: J, reason: collision with root package name */
    public static final String f7369J = "XrBaseManager";
    public final C1815140xE5 A;
    public final C1814690xDM B;
    public final C1813070xAk C;
    public final C1817980xIf D;
    public final C1818050xIm E;
    public final C1817960xId F;
    public final C1812820xAL G;
    public final RunnableC1811180x7h H;
    public volatile boolean a;
    public int b;
    public volatile XrRoomInfo c;
    public final CopyOnWriteArrayList<InterfaceC1818240xJ5> d = new CopyOnWriteArrayList<>();
    public IXRLiveCore e;
    public C1817940xIb f;
    public Runnable g;
    public C1814820xDZ h;
    public final IXQBus i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public XrFusionTextureViewController f7370m;
    public final Lazy n;
    public final Lazy o;
    public C1818490xJU p;
    public boolean q;
    public boolean r;
    public final C1818080xIp s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7371t;
    public Runnable u;
    public final Lazy v;
    public final Lazy w;
    public Runnable x;
    public final RunnableC1812570x9w y;
    public final C1813120xAp z;

    public abstract C1814780xDV LJIILIIL();

    public abstract XrFusionTextureViewController LJIILL();

    public abstract void LJIIZILJ();

    public abstract void LJIJ(String str);

    public abstract void LJIJI();

    public abstract void LJJI(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Function0 function0, Function0 function02);

    @Override // X.InterfaceC1823600xRj
    public void LJLJL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJLJ() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJLLL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLILLLL(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLL(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
    }

    @Override // X.InterfaceC1823600xRj
    public void LJLLLL(String str, String str2) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLLLLL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLZ(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZ(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZI() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLD(AudioDeviceType audioDeviceType, int i) {
    }

    @Override // X.InterfaceC1823600xRj
    public void LLF(boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFF(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFFF(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFII(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFZ(String str, VideoDeviceType videoDeviceType, int i, int i2) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLI(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIFFJFJJ(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIII(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIILZ(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIZ(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIJI(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
    }

    @Override // X.InterfaceC1823600xRj
    public void LLIILII(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIILZL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIL(Boolean bool, Integer num, String str) {
    }

    public void LLILII(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILIL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLIZIL(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLJJLI(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILZ(String str, MediaStreamType mediaStreamType) {
    }

    @Override // X.InterfaceC1823600xRj
    public void onConnectionInterrupted() {
    }

    @Override // X.InterfaceC1823600xRj
    public void onConnectionLost() {
    }

    @Override // X.InterfaceC1823600xRj
    public void onConnectionStateChanged(int i, int i2) {
    }

    public final IXrAppEnvApi LJIIJ() {
        return (IXrAppEnvApi) this.l.getValue();
    }

    public final Runnable LJIIJJI() {
        return (Runnable) this.w.getValue();
    }

    public final Runnable LJIIL() {
        return (Runnable) this.v.getValue();
    }

    public final void LJIL() {
        boolean z;
        Boolean boolValueOf;
        boolean z2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        ServerRoom serverRoom;
        XrRoomInfo xrRoomInfo = this.c;
        boolean z3 = true;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && serverRoom.isVideoCall().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null) {
            boolValueOf = Boolean.valueOf(xrCollectDeviceManagerLJIIIZ.LIZLLL());
        } else {
            boolValueOf = null;
        }
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null && !xrRoomInfo3.LJIIIZ().LIZLLL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPushStream ");
        sb.append(z);
        sb.append(',');
        sb.append(boolValueOf);
        sb.append(',');
        sb.append(z2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb), 3);
        if (!z || (boolValueOf == null ? z2 : !boolValueOf.booleanValue())) {
            z3 = false;
        }
        XRLiveCoreController.a.getClass();
        XRLiveCoreController.LJIIL(z3);
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0xIp] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0x9w] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0xAp] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0xE5] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0xDM] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0xAk] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0xIf] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0xIm] */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.0xId] */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0xAL] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0x7h] */
    public XrBaseManager() {
        IXQBus iXQBusLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQBus.class, false);
        if (serviceFromMap != null) {
            iXQBusLIZIZ = (IXQBus) serviceFromMap;
        } else {
            iXQBusLIZIZ = XQBusImpl.LIZIZ();
        }
        this.i = iXQBusLIZIZ;
        this.j = LazyKt__LazyJVMKt.lazy((XrBaseManager$mTelephonyStatusMonitor$2) new Function0<TelephonyStatusMonitor>() { // from class: com.bytedance.android.xr.business.manager.xr.XrBaseManager$mTelephonyStatusMonitor$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TelephonyStatusMonitor invoke() {
                return new TelephonyStatusMonitor(XQContext.INSTANCE.getContextSecurity());
            }
        });
        this.k = LazyKt__LazyJVMKt.lazy((XrBaseManager$xrNoNetworkTimeoutMonitor$2) new Function0<XrNoNetworkTimeoutMonitor>() { // from class: com.bytedance.android.xr.business.manager.xr.XrBaseManager$xrNoNetworkTimeoutMonitor$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ XrNoNetworkTimeoutMonitor invoke() {
                return new XrNoNetworkTimeoutMonitor();
            }
        });
        this.l = LazyKt__LazyJVMKt.lazy((XrBaseManager$appEvnImpl$2) new Function0<IXrAppEnvApi>() { // from class: com.bytedance.android.xr.business.manager.xr.XrBaseManager$appEvnImpl$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IXrAppEnvApi invoke() {
                return XrAppEnvImpl.LIZ();
            }
        });
        this.n = LazyKt__LazyJVMKt.lazy((XrBaseManager$xrConfigFetch$2) new Function0<IXrConfigFetchApi>() { // from class: com.bytedance.android.xr.business.manager.xr.XrBaseManager$xrConfigFetch$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IXrConfigFetchApi invoke() {
                return XrConfigFetchImpl.LJJJJI();
            }
        });
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(96));
        new IAudioFrameObserver() { // from class: X.0P8Z
            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onCaptureMixedAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onMixedAudioFrame(IAudioFrame iAudioFrame) {
                byte[] bArrArray;
                Integer numValueOf;
                AudioSampleRate audioSampleRateSample_rate;
                ByteBuffer dataBuffer;
                Integer numValueOf2 = null;
                if (iAudioFrame != null && (dataBuffer = iAudioFrame.getDataBuffer()) != null) {
                    bArrArray = dataBuffer.array();
                } else {
                    bArrArray = null;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrArray);
                if (iAudioFrame != null) {
                    iAudioFrame.data_size();
                    AudioSampleRate audioSampleRateSample_rate2 = iAudioFrame.sample_rate();
                    if (audioSampleRateSample_rate2 != null) {
                        audioSampleRateSample_rate2.value();
                    }
                    AudioChannel audioChannelChannel = iAudioFrame.channel();
                    if (audioChannelChannel != null) {
                        audioChannelChannel.value();
                    }
                }
                if (iAudioFrame != null && (audioSampleRateSample_rate = iAudioFrame.sample_rate()) != null) {
                    numValueOf = Integer.valueOf(audioSampleRateSample_rate.value());
                } else {
                    numValueOf = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                XrBaseManager.I.getClass();
                sb.append(XrBaseManager.f7369J);
                sb.append("_audio");
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRecordAudioFrame, onMixedAudioFrame size = ");
                if (byteBufferWrap != null) {
                    numValueOf2 = Integer.valueOf(byteBufferWrap.capacity());
                }
                sb2.append(numValueOf2);
                StringBuilderCache.release(sb2);
                if (numValueOf != null) {
                    C1813600xBb c1813600xBb = C1813600xBb.LIZ;
                    numValueOf.intValue();
                    c1813600xBb.getClass();
                }
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onPlaybackAudioFrame(IAudioFrame iAudioFrame) {
                byte[] bArrArray;
                ByteBuffer dataBuffer;
                Integer numValueOf = null;
                if (iAudioFrame != null && (dataBuffer = iAudioFrame.getDataBuffer()) != null) {
                    bArrArray = dataBuffer.array();
                } else {
                    bArrArray = null;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrArray);
                StringBuilder sb = StringBuilderCache.get();
                XrBaseManager.I.getClass();
                sb.append(XrBaseManager.f7369J);
                sb.append("_audio");
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPlaybackAudioFrame, ByteAudioFrame size = ");
                if (byteBufferWrap != null) {
                    numValueOf = Integer.valueOf(byteBufferWrap.capacity());
                }
                sb2.append(numValueOf);
                StringBuilderCache.release(sb2);
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRecordAudioFrame(IAudioFrame iAudioFrame) {
                byte[] bArrArray;
                ByteBuffer dataBuffer;
                Integer numValueOf = null;
                if (iAudioFrame != null && (dataBuffer = iAudioFrame.getDataBuffer()) != null) {
                    bArrArray = dataBuffer.array();
                } else {
                    bArrArray = null;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrArray);
                StringBuilder sb = StringBuilderCache.get();
                XrBaseManager.I.getClass();
                sb.append(XrBaseManager.f7369J);
                sb.append("_audio");
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRecordAudioFrame, ByteAudioFrame size = ");
                if (byteBufferWrap != null) {
                    numValueOf = Integer.valueOf(byteBufferWrap.capacity());
                }
                sb2.append(numValueOf);
                StringBuilderCache.release(sb2);
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRemoteUserAudioFrame(RemoteStreamKey remoteStreamKey, IAudioFrame iAudioFrame) {
                byte[] bArrArray;
                ByteBuffer dataBuffer;
                Integer numValueOf = null;
                if (iAudioFrame != null && (dataBuffer = iAudioFrame.getDataBuffer()) != null) {
                    bArrArray = dataBuffer.array();
                } else {
                    bArrArray = null;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrArray);
                StringBuilder sb = StringBuilderCache.get();
                XrBaseManager.I.getClass();
                sb.append(XrBaseManager.f7369J);
                sb.append("_audio");
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRemoteUserAudioFrame, ByteAudioFrame size = ");
                if (byteBufferWrap != null) {
                    numValueOf = Integer.valueOf(byteBufferWrap.capacity());
                }
                sb2.append(numValueOf);
                StringBuilderCache.release(sb2);
            }
        };
        this.s = new XrEnvChangedCallBack() { // from class: X.0xIp
            @Override // com.bytedance.android.xrsdk.api.host.XrEnvChangedCallBack
            public final void LIZ(int i, boolean z) {
                XrRoomInfo xrRoomInfo;
                AbstractC1814990xDq abstractC1814990xDq;
                if (i == XrEnvChangedCallBack.XrEnvType.TEEN_MODE.getValue() && z && (xrRoomInfo = this.LIZ.c) != null && xrRoomInfo.LJJI()) {
                    C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "383", "teen_mode_2", 3);
                    XrRoomInfo xrRoomInfo2 = this.LIZ.c;
                    if (xrRoomInfo2 != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null) {
                        abstractC1814990xDq.LIZIZ(c1814420xCv);
                    }
                }
            }
        };
        this.f7371t = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC1814810xDY>() { // from class: com.bytedance.android.xr.business.manager.xr.XrBaseManager$expressionListener$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ InterfaceC1814810xDY invoke() {
                return this.this$0.LJIILIIL();
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Runnable>() { // from class: com.bytedance.android.xr.business.manager.xr.XrBaseManager$callingTimeoutJob$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Runnable invoke() {
                final XrBaseManager xrBaseManager = this.this$0;
                return new Runnable() { // from class: X.0x9x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1814990xDq abstractC1814990xDq;
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        XrBaseManager.I.getClass();
                        String str = XrBaseManager.f7369J;
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, "callingTimeoutJob start", 1);
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, "endRoomCheck.", 1);
                        XrFeedShareSceneManager.a.getClass();
                        if (!XrFeedShareSceneManager.LJIILLIIL()) {
                            C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.UNAVAILABLE.getValue()), "100", "calling_timeout", 3);
                            XrRoomInfo xrRoomInfo = xrBaseManager.c;
                            if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null) {
                                abstractC1814990xDq.LIZIZ(c1814420xCv);
                            }
                        }
                    }
                };
            }
        });
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Runnable>() { // from class: com.bytedance.android.xr.business.manager.xr.XrBaseManager$callingPhoneNotNear$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Runnable invoke() {
                final XrBaseManager xrBaseManager = this.this$0;
                return new Runnable() { // from class: X.0xCl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String roomId;
                        ServerRoom serverRoom;
                        XrRoomInfo xrRoomInfo = xrBaseManager.c;
                        if (xrRoomInfo != null && !xrRoomInfo.LJJ() && !xrRoomInfo.LJJIIZI() && xrRoomInfo.LJJIIZ() && xrRoomInfo.LJIILJJIL() > 1) {
                            C1824720xTX<InterfaceC1814370xCq> c1824720xTX = C1814360xCp.LIZ;
                            XrRoomInfo xrRoomInfo2 = xrBaseManager.c;
                            if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                                roomId = serverRoom.getRoomId();
                            } else {
                                roomId = null;
                            }
                            XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb9c, ToastType.TYPE_NORMAL, null, 8);
                        }
                    }
                };
            }
        });
        this.y = new Runnable() { // from class: X.0x9w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                AbstractC1814990xDq abstractC1814990xDq;
                XrEvnModel xrEvnModel;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("通话页面销毁，延迟挂断通话， isFloatWindow = ");
                XrRoomInfo xrRoomInfo = this.a.c;
                if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
                    boolValueOf = Boolean.valueOf(xrEvnModel.isFloatWindow());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "371", "other_push_click", 7);
                XrRoomInfo xrRoomInfo2 = this.a.c;
                if (xrRoomInfo2 != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null) {
                    abstractC1814990xDq.LIZIZ(c1814420xCv);
                }
            }
        };
        this.z = new Application.ActivityLifecycleCallbacks() { // from class: X.0xAp
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityStarted ");
                sb.append(p0);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityStopped ");
                sb.append(p0);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity p0) {
                InterfaceC1813140xAr mainProxy;
                InterfaceC1813140xAr mainProxy2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityPaused ");
                sb.append(p0);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                XQContext xQContext = XQContext.INSTANCE;
                InterfaceC1813140xAr mainProxy3 = xQContext.getMainProxy();
                if (((mainProxy3 != null && mainProxy3.isMainActivity(p0)) || ((mainProxy = xQContext.getMainProxy()) != null && mainProxy.LIZ(p0))) && (mainProxy2 = xQContext.getMainProxy()) != null) {
                    mainProxy2.LJFF(p0, false);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity p0) {
                XrRoomInfo xrRoomInfo;
                XrRoomInfo xrRoomInfo2;
                XrEvnModel xrEvnModel;
                InterfaceC1813140xAr mainProxy;
                InterfaceC1813140xAr mainProxy2;
                XrEvnModel xrEvnModel2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityResumed ");
                sb.append(p0);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                XrBaseManager xrBaseManager = this.a;
                if (!xrBaseManager.LJIIJ().LIZJ(p0) && (xrRoomInfo = xrBaseManager.c) != null && xrRoomInfo.LJJI()) {
                    XrRoomInfo xrRoomInfo3 = xrBaseManager.c;
                    if ((xrRoomInfo3 != null && (xrEvnModel2 = xrRoomInfo3.LJI) != null && xrEvnModel2.isFloatWindow()) || ((xrRoomInfo2 = xrBaseManager.c) != null && (xrEvnModel = xrRoomInfo2.LJI) != null && xrEvnModel.isChangeUiModeNight())) {
                        XQContext xQContext = XQContext.INSTANCE;
                        InterfaceC1813140xAr mainProxy3 = xQContext.getMainProxy();
                        if (((mainProxy3 != null && mainProxy3.isMainActivity(p0)) || ((mainProxy = xQContext.getMainProxy()) != null && mainProxy.LIZ(p0))) && (mainProxy2 = xQContext.getMainProxy()) != null) {
                            mainProxy2.LJFF(p0, true);
                        }
                        Runnable runnable = xrBaseManager.x;
                        if (runnable != null) {
                            QmiHandler.removeCallbacks2(xQContext.getMainHandler(), runnable);
                        }
                        xrBaseManager.x = new Runnable() { // from class: X.0xAq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                XrCallingFloatWindowController.g.invoke(null, "activity_resume");
                            }
                        };
                        Handler mainHandler = xQContext.getMainHandler();
                        Runnable runnable2 = xrBaseManager.x;
                        Intrinsics.checkNotNull(runnable2);
                        mainHandler.postDelayed(runnable2, 800L);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity p0) {
                boolean z;
                boolean z2;
                boolean z3;
                Boolean boolValueOf;
                Boolean boolValueOf2;
                XrEvnModel xrEvnModel;
                XrEvnModel xrEvnModel2;
                XrRoomInfo xrRoomInfo;
                XrEvnModel xrEvnModel3;
                AtomicBoolean useStatus;
                Intrinsics.checkNotNullParameter(p0, "p0");
                boolean zLIZJ = this.a.LJIIJ().LIZJ(p0);
                XrRoomInfo xrRoomInfo2 = this.a.c;
                if (xrRoomInfo2 != null && xrRoomInfo2.LJJI() && (xrRoomInfo = this.a.c) != null && (xrEvnModel3 = xrRoomInfo.LJI) != null && (useStatus = xrEvnModel3.getUseStatus()) != null && useStatus.get()) {
                    z = true;
                } else {
                    z = false;
                }
                XrRoomInfo xrRoomInfo3 = this.a.c;
                if (xrRoomInfo3 != null && (xrEvnModel2 = xrRoomInfo3.LJI) != null && xrEvnModel2.isFloatWindow()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z4 = !z2;
                XrFeedShareSceneManager.a.getClass();
                boolean zLJIILLIIL = XrFeedShareSceneManager.LJIILLIIL();
                Activity[] activityStack = ActivityStack.getActivityStack();
                if (activityStack != null) {
                    XrBaseManager xrBaseManager = this.a;
                    int length = activityStack.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Activity activity = activityStack[i];
                        if (xrBaseManager.LJIIJ().LIZJ(activity)) {
                            if (activity != null) {
                                z3 = true;
                            }
                        } else {
                            i++;
                        }
                    }
                    z3 = false;
                } else {
                    z3 = false;
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityDestroyed=");
                sb.append(p0);
                sb.append(", 1. isAvCallActivity（）=");
                sb.append(zLIZJ);
                sb.append(", 2. currentRoomInfo?.isAlive()=");
                sb.append(z);
                sb.append(",3. activityStackHasAVCallPage=");
                sb.append(z3);
                sb.append(", 4. currentRoomInfo?.xrEvnModel?.isFloatWindow=");
                XrRoomInfo xrRoomInfo4 = this.a.c;
                if (xrRoomInfo4 != null && (xrEvnModel = xrRoomInfo4.LJI) != null) {
                    boolValueOf = Boolean.valueOf(xrEvnModel.isFloatWindow());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", 5. activityStack=");
                Activity[] activityStack2 = ActivityStack.getActivityStack();
                Intrinsics.checkNotNullExpressionValue(activityStack2, "getActivityStack(...)");
                sb.append(ArraysKt___ArraysKt.toList(activityStack2));
                sb.append(",6. isFeedLiveShareFragmentExists=");
                XrFeedShareSceneManager.a.getClass();
                sb.append(XrFeedShareSceneManager.LJIILLIIL());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                if (zLIZJ && z && z4 && !zLJIILLIIL && !z3) {
                    IMLog.i("xr/background, onActivityDestroyed1");
                    XQContext.INSTANCE.getMainHandler().postDelayed(this.a.y, 500L);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, str, "onAvCallPageDestroyed, post delay end_call_job", 1);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityDestroyed isMainActivity=");
                XQContext xQContext = XQContext.INSTANCE;
                InterfaceC1813140xAr mainProxy = xQContext.getMainProxy();
                if (mainProxy != null) {
                    boolValueOf2 = Boolean.valueOf(mainProxy.isMainActivity(p0));
                } else {
                    boolValueOf2 = null;
                }
                sb2.append(boolValueOf2);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb2), 1);
                InterfaceC1813140xAr mainProxy2 = xQContext.getMainProxy();
                if (mainProxy2 != null && mainProxy2.isMainActivity(p0)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("xr/background, onActivityDestroyed2。。。");
                    sb3.append(XQContextImpl.LJIIIIZZ().getCurrentActivity());
                    IMLog.i(StringBuilderCache.release(sb3));
                    final XrBaseManager xrBaseManager2 = this.a;
                    xQContext.getMainHandler().postDelayed(new Runnable() { // from class: X.0xAo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z5;
                            boolean z6;
                            AbstractC1814990xDq abstractC1814990xDq;
                            XrEvnModel xrEvnModel4;
                            XrRoomInfo xrRoomInfo5;
                            XrEvnModel xrEvnModel5;
                            AtomicBoolean useStatus2;
                            AbstractC1814990xDq abstractC1814990xDq2;
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            XrBaseManager.I.getClass();
                            String str2 = XrBaseManager.f7369J;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onActivityDestroyed, delay check currentActivity=");
                            sb4.append(XQContextImpl.LJIIIIZZ().getCurrentActivity());
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, str2, StringBuilderCache.release(sb4), 1);
                            if (XQContextImpl.LJIIIIZZ().getCurrentActivity() == null) {
                                IMLog.i("xr/background, onActivityDestroyed3");
                                C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "375", "app_fake", 7);
                                XrRoomInfo xrRoomInfo6 = xrBaseManager2.c;
                                if (xrRoomInfo6 != null && (abstractC1814990xDq2 = xrRoomInfo6.LJJIIZ) != null) {
                                    abstractC1814990xDq2.LIZIZ(c1814420xCv);
                                }
                            }
                            if (!((Boolean) xrBaseManager2.o.getValue()).booleanValue()) {
                                IMLog.i("xr/background, onActivityDestroyed4");
                                XrRoomInfo xrRoomInfo7 = xrBaseManager2.c;
                                boolean z7 = false;
                                if (xrRoomInfo7 != null && xrRoomInfo7.LJJI() && (xrRoomInfo5 = xrBaseManager2.c) != null && (xrEvnModel5 = xrRoomInfo5.LJI) != null && (useStatus2 = xrEvnModel5.getUseStatus()) != null && useStatus2.get()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                XrRoomInfo xrRoomInfo8 = xrBaseManager2.c;
                                if (xrRoomInfo8 != null && (xrEvnModel4 = xrRoomInfo8.LJI) != null && xrEvnModel4.isFloatWindow()) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                boolean z8 = !z6;
                                List<Activity> activityStack3 = XQContextImpl.LJIIIIZZ().getActivityStack();
                                XrBaseManager xrBaseManager3 = xrBaseManager2;
                                Iterator<T> it = activityStack3.iterator();
                                while (it.hasNext()) {
                                    if (xrBaseManager3.LJIIJ().LIZJ((Activity) it.next())) {
                                        z7 = true;
                                    }
                                }
                                XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                                XrBaseManager.I.getClass();
                                String str3 = XrBaseManager.f7369J;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("onMainActivityDestroyed,isAvCallActivityValid=");
                                sb5.append(z7);
                                sb5.append(",isVoipRoomAlive=");
                                sb5.append(z5);
                                sb5.append(", isNotFloatWindow=");
                                sb5.append(z8);
                                C1822560xQ3.LIZLLL(xrRtcLogger3, null, str3, StringBuilderCache.release(sb5), 1);
                                if (z7 && z5 && z8) {
                                    IMLog.i("xr/background, onActivityDestroyed5");
                                    C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, null, "385", "main_page_finish", 7);
                                    XrRoomInfo xrRoomInfo9 = xrBaseManager2.c;
                                    if (xrRoomInfo9 != null && (abstractC1814990xDq = xrRoomInfo9.LJJIIZ) != null) {
                                        abstractC1814990xDq.LIZIZ(c1814420xCv2);
                                    }
                                }
                            }
                        }
                    }, 500L);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity p0, Bundle bundle) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityCreated ");
                sb.append(p0);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                if (this.a.LJIIJ().LIZJ(p0)) {
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, str, "avcall page recreate, remove pending end_call_job", 1);
                    QmiHandler.removeCallbacks2(XQContext.INSTANCE.getMainHandler(), this.a.y);
                }
            }
        };
        this.A = new InterfaceC1823580xRh() { // from class: X.0xE5
            @Override // X.InterfaceC1823580xRh
            @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
            public final void LJIIIIZZ(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
                C1822620xQ9.LJ(new ALambdaS147S0110000_36(this.a, z, 1));
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIL(int i, Boolean bool, String source, boolean z) {
                XrFusionTextureViewController xrFusionTextureViewController;
                Intrinsics.checkNotNullParameter(source, "source");
                if (!z && (xrFusionTextureViewController = this.a.f7370m) != null) {
                    C1822620xQ9.LJ(new XrFusionTextureViewController$onParticipantAudioVolumeChanged$1(xrFusionTextureViewController, XrUserManager.LIZJ(), 0));
                }
            }
        };
        this.B = new InterfaceC1821030xNa() { // from class: X.0xDM
            @Override // X.InterfaceC1821030xNa
            public final void LIZIZ() {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                C1822560xQ3.LIZLLL(xrRtcLogger, null, XrBaseManager.f7369J, "telephone onPhoneCall.", 1);
                this.a.LJIILLIIL();
            }

            @Override // X.InterfaceC1821030xNa
            public final void LIZ() {
                XrGameSceneManager xrGameSceneManagerLJIJJLI;
                XrGameSceneManager xrGameSceneManagerLJIJJLI2;
                IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility;
                IXrAudioPlayerAbility gameEffectAudioPlayer;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("telephone onReceive. ");
                sb.append(XrPushOnCallEnableExpr.LIZ());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                if (!XrPushOnCallEnableExpr.LIZ()) {
                    this.a.LJIILLIIL();
                    return;
                }
                XrFeedShareSceneManager.a.getClass();
                if (XrFeedShareSceneManager.LJJI()) {
                    XrFeedShareSceneManager.LJJJJZ(0, false);
                    this.a.q = true;
                }
                XrRoomInfo xrRoomInfo = this.a.c;
                if (xrRoomInfo == null || (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI.LJIIJ()) {
                    return;
                }
                XrRoomInfo xrRoomInfo2 = this.a.c;
                if (xrRoomInfo2 != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo2.LJIJJLI()) != null && (iXrEffectGameRequiredAbility = xrGameSceneManagerLJIJJLI2.LJ) != null && (gameEffectAudioPlayer = iXrEffectGameRequiredAbility.getGameEffectAudioPlayer()) != null) {
                    gameEffectAudioPlayer.setEffectVolume(0);
                }
                this.a.r = true;
            }

            @Override // X.InterfaceC1821030xNa
            public final void onIdle() {
                XrRoomInfo xrRoomInfo;
                XrGameSceneManager xrGameSceneManagerLJIJJLI;
                XrRoomInfo xrRoomInfo2;
                XrGameSceneManager xrGameSceneManagerLJIJJLI2;
                IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility;
                IXrAudioPlayerAbility gameEffectAudioPlayer;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                Integer numValueOf = null;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, XrBaseManager.f7369J, "telephone onIdle.", 1);
                if (this.a.q) {
                    XrFeedShareSceneManager.a.getClass();
                    if (XrFeedShareSceneManager.LJJI()) {
                        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                        if (xrFeedShareLocalInfo != null) {
                            numValueOf = Integer.valueOf(xrFeedShareLocalInfo.LJIIL);
                        }
                        XrFeedShareSceneManager.LJJJJZ(numValueOf, false);
                    }
                }
                XrBaseManager xrBaseManager = this.a;
                if (xrBaseManager.r && (xrRoomInfo = xrBaseManager.c) != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJIIJ() && (xrRoomInfo2 = this.a.c) != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo2.LJIJJLI()) != null && (iXrEffectGameRequiredAbility = xrGameSceneManagerLJIJJLI2.LJ) != null && (gameEffectAudioPlayer = iXrEffectGameRequiredAbility.getGameEffectAudioPlayer()) != null) {
                    gameEffectAudioPlayer.setEffectVolume(xrGameSceneManagerLJIJJLI2.LJIIL);
                }
            }
        };
        this.C = new InterfaceC1813050xAi() { // from class: X.0xAk
            @Override // X.InterfaceC1813050xAi
            public final void LIZ() {
                AbstractC1814990xDq abstractC1814990xDq;
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "onNoNetworkTimeout", null, null, 6);
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "304", "no_net_timeout", 3);
                XrRoomInfo xrRoomInfo = this.LIZ.c;
                if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null) {
                    abstractC1814990xDq.LIZIZ(c1814420xCv);
                }
            }
        };
        this.D = new InterfaceC1824560xTH() { // from class: X.0xIf
            @Override // X.InterfaceC1824560xTH
            public final void LIZ(boolean z, boolean z2, HashMap map) {
                XrEvnModel xrEvnModel;
                XrEvnModel xrEvnModel2;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAntiAddictionStateChanged. eventType=");
                sb.append(map);
                sb.append(", isBlock = ");
                sb.append(z);
                sb.append(", isShow = ");
                sb.append(z2);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                if (map != null) {
                    if (!Intrinsics.areEqual(map.get("homepage_hot"), Boolean.TRUE) && (map == null || !Intrinsics.areEqual(map.get("live_room"), Boolean.TRUE))) {
                        return;
                    }
                    if (z && z2) {
                        XrRoomInfo xrRoomInfo = this.LIZ.c;
                        if (xrRoomInfo != null && (xrEvnModel2 = xrRoomInfo.LJI) != null && xrEvnModel2.isFloatWindow()) {
                            XrCallingFloatWindowController.LJ(true);
                            return;
                        }
                        return;
                    }
                    XrRoomInfo xrRoomInfo2 = this.LIZ.c;
                    if (xrRoomInfo2 == null || (xrEvnModel = xrRoomInfo2.LJI) == null || !xrEvnModel.isFloatWindow()) {
                        return;
                    }
                    XrCallingFloatWindowController.LJ(false);
                }
            }
        };
        this.E = new AbstractC1818560xJb() { // from class: X.0xIm
            @Override // X.AbstractC1818560xJb
            public final void LIZ() {
                String localClassName;
                this.LIZ.LJIIZILJ();
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAppBackground ac:");
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    localClassName = topActivity.getLocalClassName();
                } else {
                    localClassName = null;
                }
                sb.append(localClassName);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
            }

            @Override // X.AbstractC1818560xJb
            public final void LIZIZ() {
                String localClassName;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                String str = XrBaseManager.f7369J;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAppForeground ac:");
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    localClassName = topActivity.getLocalClassName();
                } else {
                    localClassName = null;
                }
                sb.append(localClassName);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                this.LIZ.LJIJI();
            }
        };
        this.F = new InterfaceC438830H2o() { // from class: X.0xId
            @Override // X.InterfaceC438830H2o
            public final void onScreenOn() {
                IXRLiveCore iXRLiveCore = this.LIZ.e;
                if (iXRLiveCore != null) {
                    iXRLiveCore.onScreenOn();
                }
            }

            @Override // X.InterfaceC438830H2o
            public final void onScreenOff() {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                C1822560xQ3.LIZLLL(xrRtcLogger, null, XrBaseManager.f7369J, "onScreenOff", 1);
                IXRLiveCore iXRLiveCore = this.LIZ.e;
                if (iXRLiveCore != null) {
                    iXRLiveCore.onScreenOff();
                }
                IXRLiveCore iXRLiveCore2 = this.LIZ.e;
                if (iXRLiveCore2 != null) {
                    iXRLiveCore2.changeLiveCorePreview(true);
                }
            }

            @Override // X.InterfaceC438830H2o
            public final void LIZ() {
                IXRLiveCore iXRLiveCore;
                XrRoomInfo xrRoomInfo;
                XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrBaseManager.I.getClass();
                boolean z = true;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, XrBaseManager.f7369J, "onUserPresent", 1);
                if (!C1818860xK5.LIZJ.LIZ.LIZ() || (xrRoomInfo = this.LIZ.c) == null || (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ.LIZLLL()) {
                    z = false;
                }
                if ((XQContextImpl.LJIIIIZZ().isAppForeground() || z) && (iXRLiveCore = this.LIZ.e) != null) {
                    iXRLiveCore.changeLiveCorePreview(false);
                }
            }
        };
        this.G = new InterfaceC1817160xHL() { // from class: X.0xAL
            @Override // X.InterfaceC1817160xHL
            public final void LIZIZ(long j) {
            }

            @Override // X.InterfaceC1817160xHL
            public final void LIZ(long j) {
                ServerRoom serverRoom;
                String callId;
                XrRoomInfo xrRoomInfo = this.LIZ.c;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (callId = serverRoom.getCallId()) != null && Long.parseLong(callId) == j) {
                    XrFeedShareSceneManager.a.getClass();
                    if (!XrFeedShareSceneManager.LJIILLIIL()) {
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        XrBaseManager.I.getClass();
                        String str = XrBaseManager.f7369J;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cancelCall ");
                        sb.append(j);
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
                        ((XrAvCallManager) this.LIZ).LJJIIJZLJL("201", "by_cmd_cancel", false);
                    }
                }
            }

            @Override // X.InterfaceC1817160xHL
            public final void LIZLLL(long j, String text) {
                ServerRoom serverRoom;
                String callId;
                Intrinsics.checkNotNullParameter(text, "text");
                XrRoomInfo xrRoomInfo = this.LIZ.c;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (callId = serverRoom.getCallId()) != null && Long.parseLong(callId) == j) {
                    XrToast xrToast = XrToast.a;
                    String strValueOf = String.valueOf(j);
                    ToastType toastType = ToastType.TYPE_NORMAL;
                    xrToast.getClass();
                    XrToast.LIZJ(strValueOf, text, toastType, null);
                }
            }

            @Override // X.InterfaceC1817160xHL
            public final void LIZJ(int i, long j) {
                ServerRoom serverRoom;
                String callId;
                String str;
                AbstractC1814990xDq abstractC1814990xDq;
                XrRoomInfo xrRoomInfo = this.LIZ.c;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (callId = serverRoom.getCallId()) != null && Long.parseLong(callId) == j) {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    XrBaseManager.I.getClass();
                    String str2 = XrBaseManager.f7369J;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stopRing ");
                    sb.append(j);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, str2, StringBuilderCache.release(sb), 1);
                    if (i == StopRingReason.USER_LEAVE_ROOM.getValue()) {
                        str = "201";
                    } else {
                        str = "202";
                    }
                    C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), str, "by_cmd", 2);
                    XrRoomInfo xrRoomInfo2 = this.LIZ.c;
                    if (xrRoomInfo2 != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null) {
                        abstractC1814990xDq.LIZIZ(c1814420xCv);
                    }
                }
            }
        };
        this.H = new Runnable() { // from class: X.0x7h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IXRLiveCore iXRLiveCore = this.a.e;
                if (iXRLiveCore != null) {
                    iXRLiveCore.changeLiveCorePreview(false);
                }
            }
        };
    }

    public final void LJIILLIIL() {
        RoomRole roomRole;
        RoomState roomState;
        RoomRole roomRole2;
        AbstractC1814990xDq abstractC1814990xDq;
        RoomState roomState2;
        int i;
        AbstractC1814990xDq abstractC1814990xDq2;
        AbstractC1814990xDq abstractC1814990xDq3;
        RoomState roomState3;
        int i2;
        AbstractC1814990xDq abstractC1814990xDq4;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = f7369J;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStateOnPhone role = ");
        XrRoomInfo xrRoomInfo = this.c;
        RoomRole roomRole3 = null;
        if (xrRoomInfo != null) {
            roomRole = xrRoomInfo.LIZ;
        } else {
            roomRole = null;
        }
        sb.append(roomRole);
        sb.append("state = ");
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null) {
            roomState = xrRoomInfo2.LJJIL;
        } else {
            roomState = null;
        }
        sb.append(roomState);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
        if (XrAbnormalTerminalOptExp.LIZ()) {
            return;
        }
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null) {
            roomRole2 = xrRoomInfo3.LIZ;
        } else {
            roomRole2 = null;
        }
        if (roomRole2 == RoomRole.CALLER) {
            XrRoomInfo xrRoomInfo4 = this.c;
            if (xrRoomInfo4 == null || (roomState3 = xrRoomInfo4.LJJIL) == null || ((i2 = C1813640xBf.LIZ[roomState3.ordinal()]) != 1 && i2 != 2)) {
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "303", "on_phone_state_2", 3);
                XrRoomInfo xrRoomInfo5 = this.c;
                if (xrRoomInfo5 != null && (abstractC1814990xDq3 = xrRoomInfo5.LJJIIZ) != null) {
                    abstractC1814990xDq3.LIZIZ(c1814420xCv);
                    return;
                }
                return;
            }
            C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.CANCELLED.getValue()), "303", "on_phone_state_2", 3);
            XrRoomInfo xrRoomInfo6 = this.c;
            if (xrRoomInfo6 == null || (abstractC1814990xDq4 = xrRoomInfo6.LJJIIZ) == null) {
                return;
            }
            abstractC1814990xDq4.LIZIZ(c1814420xCv2);
            return;
        }
        XrRoomInfo xrRoomInfo7 = this.c;
        if (xrRoomInfo7 != null) {
            roomRole3 = xrRoomInfo7.LIZ;
        }
        if (roomRole3 != RoomRole.CALLEE) {
            return;
        }
        XrRoomInfo xrRoomInfo8 = this.c;
        if (xrRoomInfo8 == null || (roomState2 = xrRoomInfo8.LJJIL) == null || ((i = C1813640xBf.LIZ[roomState2.ordinal()]) != 1 && i != 2)) {
            C1814420xCv c1814420xCv3 = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "303", "on_phone_state_2", 3);
            XrRoomInfo xrRoomInfo9 = this.c;
            if (xrRoomInfo9 == null || (abstractC1814990xDq = xrRoomInfo9.LJJIIZ) == null) {
                return;
            }
            abstractC1814990xDq.LIZIZ(c1814420xCv3);
            return;
        }
        C1814420xCv c1814420xCv4 = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "303", "on_phone_state_2", 3);
        XrRoomInfo xrRoomInfo10 = this.c;
        if (xrRoomInfo10 == null || (abstractC1814990xDq2 = xrRoomInfo10.LJJIIZ) == null) {
            return;
        }
        abstractC1814990xDq2.LIZIZ(c1814420xCv4);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZL(RemoteStreamStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIJLIL(LocalStreamStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
    }

    public final void LJIJJ(InterfaceC1818240xJ5 xrPresenter) {
        Intrinsics.checkNotNullParameter(xrPresenter, "xrPresenter");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = f7369J;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerXrPresenter. xrPresenterListener.size=");
        sb.append(this.d.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
        this.d.add(xrPresenter);
    }

    public final void LJJ(boolean z) throws JSONException {
        C1817880xIV c1817880xIV;
        String strLJIIZILJ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LJIIIIZZ("", z);
        }
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null && (c1817880xIV = xrRoomInfo2.LJIIJ) != null) {
            XrRoomInfo xrRoomInfo3 = this.c;
            if (xrRoomInfo3 == null || (strLJIIZILJ = xrRoomInfo3.LJIIZILJ()) == null) {
                strLJIIZILJ = "";
            }
            c1817880xIV.LIZLLL(strLJIIZILJ);
        }
        AVNoticeManager.LIZIZ(z);
    }

    @Override // X.InterfaceC1814830xDa
    public final void LIZIZ(int i) {
        Integer numValueOf;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(f7369J);
        sb.append("_camera");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("facing = ");
        sb2.append(i);
        sb2.append(", current facing = ");
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (xrEvnModel2 = xrRoomInfo.LJI) != null) {
            numValueOf = Integer.valueOf(xrEvnModel2.getCameraFacing());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, strRelease, StringBuilderCache.release(sb2), 1);
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null) {
            xrEvnModel.setCameraFacing(i);
        }
    }

    public final void LJIIIIZZ(String from) {
        RoomRole roomRole;
        Boolean boolValueOf;
        String strLIZ;
        XrRoomInfo xrRoomInfo;
        boolean z;
        AbstractC1814990xDq abstractC1814990xDq;
        String strLJIIZILJ;
        XrEvnModel xrEvnModel;
        AbstractC1814990xDq abstractC1814990xDq2;
        C1817220xHR c1817220xHR;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        AbstractC1814990xDq abstractC1814990xDq3;
        XrEvnModel xrEvnModel4;
        AbstractC1814990xDq abstractC1814990xDq4;
        XrEvnModel xrEvnModel5;
        XrEvnModel xrEvnModel6;
        XrRoomInfo xrRoomInfo2;
        XrRoomInfo xrRoomInfo3;
        AbstractC1814990xDq abstractC1814990xDq5;
        AbstractC1814990xDq abstractC1814990xDq6;
        AbstractC1814990xDq abstractC1814990xDq7;
        XrEvnModel xrEvnModel7;
        AbstractC1814990xDq abstractC1814990xDq8;
        AbstractC1814990xDq abstractC1814990xDq9;
        Intrinsics.checkNotNullParameter(from, "from");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("acceptCalling role = ");
        XrRoomInfo xrRoomInfo4 = this.c;
        if (xrRoomInfo4 != null) {
            roomRole = xrRoomInfo4.LIZ;
        } else {
            roomRole = null;
        }
        sb.append(roomRole);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb), 3);
        XQContext xQContext = XQContext.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(xQContext.getContextSecurity())) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11ba2c, ToastType.TYPE_NORMAL, null, 9);
            XrRoomInfo xrRoomInfo5 = this.c;
            if (xrRoomInfo5 != null && (abstractC1814990xDq8 = xrRoomInfo5.LJJIIZ) != null && abstractC1814990xDq8.LIZLLL()) {
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.UNAVAILABLE.getValue()), "304", "network_disconnected", 3);
                XrRoomInfo xrRoomInfo6 = this.c;
                if (xrRoomInfo6 != null && (abstractC1814990xDq9 = xrRoomInfo6.LJJIIZ) != null) {
                    abstractC1814990xDq9.LIZIZ(c1814420xCv);
                    return;
                }
                return;
            }
            return;
        }
        XrRoomInfo xrRoomInfo7 = this.c;
        if (xrRoomInfo7 != null && xrRoomInfo7.LIZJ != null) {
            C1818020xIj.LIZIZ.LIZIZ(this.c);
        } else {
            final XrAvCallManager xrAvCallManager = (XrAvCallManager) this;
            this.g = new Runnable() { // from class: X.0xJB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1818020xIj.LIZIZ.LIZIZ(xrAvCallManager.c);
                    xrAvCallManager.g = null;
                }
            };
        }
        QmiHandler.removeCallbacks2(xQContext.getMainHandler(), LJIIL());
        AVNoticeManager.LJIIIIZZ("acceptCalling");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("acceptCalling. hasClickAccept = ");
        XrRoomInfo xrRoomInfo8 = this.c;
        if (xrRoomInfo8 != null && (xrEvnModel7 = xrRoomInfo8.LJI) != null) {
            boolValueOf = Boolean.valueOf(xrEvnModel7.getHasClickAccept());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        sb2.append(", currentState = ");
        XrRoomInfo xrRoomInfo9 = this.c;
        if (xrRoomInfo9 != null && (abstractC1814990xDq7 = xrRoomInfo9.LJJIIZ) != null) {
            strLIZ = abstractC1814990xDq7.LIZ();
        } else {
            strLIZ = null;
        }
        sb2.append(strLIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb2), 3);
        XrRoomInfo xrRoomInfo10 = this.c;
        if ((xrRoomInfo10 != null && (xrEvnModel6 = xrRoomInfo10.LJI) != null && xrEvnModel6.getHasClickAccept() && (((xrRoomInfo2 = this.c) != null && (abstractC1814990xDq6 = xrRoomInfo2.LJJIIZ) != null && abstractC1814990xDq6.LJI()) || ((xrRoomInfo3 = this.c) != null && (abstractC1814990xDq5 = xrRoomInfo3.LJJIIZ) != null && abstractC1814990xDq5.LJII()))) || ((xrRoomInfo = this.c) != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq.LIZLLL())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            XrRoomInfo xrRoomInfo11 = this.c;
            if (xrRoomInfo11 != null && (xrEvnModel5 = xrRoomInfo11.LJI) != null) {
                xrEvnModel5.setAcceptClickFrom("app_top_banner");
            }
            LJIJ(from);
        } else {
            XrRoomInfo xrRoomInfo12 = this.c;
            if (xrRoomInfo12 != null && (abstractC1814990xDq3 = xrRoomInfo12.LJJIIZ) != null && abstractC1814990xDq3.LJFF()) {
                XrRoomInfo xrRoomInfo13 = this.c;
                if (xrRoomInfo13 != null && (xrEvnModel4 = xrRoomInfo13.LJI) != null) {
                    xrEvnModel4.setAcceptClickFrom("app_top_banner");
                }
                LJIL();
            } else {
                XrRoomInfo xrRoomInfo14 = this.c;
                if (xrRoomInfo14 != null && (xrEvnModel3 = xrRoomInfo14.LJI) != null) {
                    xrEvnModel3.setAcceptClickFrom("fullscreen");
                }
                XrRoomInfo xrRoomInfo15 = this.c;
                if (xrRoomInfo15 != null && (xrEvnModel2 = xrRoomInfo15.LJI) != null) {
                    xrEvnModel2.setHasClickAccept(true);
                }
                LJIL();
                C1814480xD1 c1814480xD1 = C1814480xD1.LIZ;
                XrRoomInfo xrRoomInfo16 = this.c;
                if (xrRoomInfo16 != null) {
                    strLJIIZILJ = xrRoomInfo16.LJIIZILJ();
                } else {
                    strLJIIZILJ = null;
                }
                c1814480xD1.LIZIZ(strLJIIZILJ, "acceptCalling-old");
                XrRoomInfo xrRoomInfo17 = this.c;
                if (xrRoomInfo17 != null && (c1817220xHR = xrRoomInfo17.LJJIIZI) != null) {
                    C1817220xHR.LJ(c1817220xHR, "click_accept", 0);
                }
                XrRoomInfo xrRoomInfo18 = this.c;
                if (xrRoomInfo18 != null && (abstractC1814990xDq2 = xrRoomInfo18.LJJIIZ) != null) {
                    abstractC1814990xDq2.LJIILIIL(null, true, true, null);
                }
                XrRoomInfo xrRoomInfo19 = this.c;
                if (xrRoomInfo19 != null && (xrEvnModel = xrRoomInfo19.LJI) != null) {
                    xrEvnModel.setClickAcceptTime(SystemClock.elapsedRealtime());
                }
            }
        }
        XrRoomInfo xrRoomInfo20 = this.c;
        if (xrRoomInfo20 != null && (abstractC1814990xDq4 = xrRoomInfo20.LJJIIZ) != null) {
            abstractC1814990xDq4.LJIILL();
        }
    }

    public void LJIJJLI(Object obj) {
        String roomId;
        boolean z;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        String roomId2;
        boolean z2;
        XrEvnModel xrEvnModel2;
        ServerRoom serverRoom2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        InterfaceC1816770xGi interfaceC1816770xGi;
        XrRoomInfo xrRoomInfo;
        IXRLiveCore iXRLiveCore;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        if (XrSuccessSetting.LIZIZ()) {
            OperationManager operationManager = OperationManager.LIZ;
            InterfaceC1822700xQH interfaceC1822700xQHLIZJ = OperationManager.LIZJ(1);
            if (interfaceC1822700xQHLIZJ != null) {
                interfaceC1822700xQHLIZJ.LJFF();
            }
            OperationManager.LIZLLL.remove(1);
        }
        LJIIJ().LJIIIZ();
        XQContextImpl.LJIIIIZZ().LIZIZ(this.z);
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo2.LJIJJLI()) != null) {
            xrGameSceneManagerLJIJJLI.LJIIIZ(null);
        }
        if (this.f7371t.getValue() != null && (iXRLiveCore = this.e) != null) {
            iXRLiveCore.setExpressionDetectListener(null);
        }
        XrCallingFloatWindowController.a.LIZLLL();
        XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
        xRLiveCoreController.getClass();
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, XRLiveCoreController.b, " # unRegisterLiveCoreListener", 1);
        XRLiveCoreController.f.remove(this);
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.LJJJJZ(0, false);
        XrFeedShareSceneManager.LJJJJLL(0, false);
        XrFeedShareSceneManager.o = null;
        xRLiveCoreController.LJIIJ();
        IXRLiveCore iXRLiveCore2 = this.e;
        if ((iXRLiveCore2 instanceof InterfaceC1816770xGi) && (interfaceC1816770xGi = (InterfaceC1816770xGi) iXRLiveCore2) != null && (xrRoomInfo = this.c) != null) {
            xrRoomInfo.LJJJJIZL(interfaceC1816770xGi);
        }
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo3.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LJI(this.A);
        }
        xRLiveCoreController.LJIIJ();
        this.e = null;
        AvStateEventHelper.LIZ.getClass();
        XQContext xQContext = XQContext.INSTANCE;
        xQContext.getMainHandler().postDelayed(RunnableC1818290xJA.a, 1000L);
        C1817060xHB c1817060xHB = C1817060xHB.LIZ;
        C1812820xAL listener = this.G;
        c1817060xHB.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1817060xHB.LIZJ.remove(listener);
        Handler mainHandler = xQContext.getMainHandler();
        QmiHandler.removeCallbacks2(mainHandler, LJIIL());
        QmiHandler.removeCallbacks2(mainHandler, LJIIJJI());
        Runnable runnable = this.u;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(mainHandler, runnable);
        }
        AudioVolumeManager.LIZ.getClass();
        AudioManager audioManager = (AudioManager) AudioVolumeManager.LIZIZ.getValue();
        if (audioManager != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.rtc1.sys7.aud35", "res7vo", "java/lang/Exception", ProfileManager.VERSION);
            }
            AudioVolumeManager audioVolumeManager = AudioVolumeManager.LIZ;
        }
        int i = AVNoticeManager.LIZ;
        C1814570xDA.LIZJ("AVNoticeManager", "AVNoticeManager release");
        C1819920xLn c1819920xLn = C1819920xLn.LIZ;
        C1818040xIl c1818040xIl = AVNoticeManager.LJIIL;
        c1819920xLn.getClass();
        C1819920xLn.LIZ(c1818040xIl);
        RingPlayer ringPlayerLIZJ = AVNoticeManager.LIZJ();
        ringPlayerLIZJ.getClass();
        XQContext xQContext2 = XQContext.INSTANCE;
        xQContext2.getMainHandler().postDelayed(ringPlayerLIZJ.LIZJ, PageSessionHandleDelay.DEFAULT);
        AVNoticeManager.LJFF = false;
        AVNoticeManager.LJIIIZ = false;
        AVNoticeManager.LJII = false;
        AVNoticeManager.LIZLLL = AVNoticeManager.LIZIZ;
        AVNoticeManager.LJI = RingMode.IDLE;
        C1817940xIb c1817940xIb = this.f;
        if (c1817940xIb != null) {
            c1817940xIb.LIZ();
        }
        C1817940xIb c1817940xIb2 = this.f;
        if (c1817940xIb2 != null) {
            c1817940xIb2.LIZ();
            if (c1817940xIb2.LIZJ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(xQContext2.getContextSecurity(), c1817940xIb2.LIZLLL);
                c1817940xIb2.LIZJ = false;
            }
            c1817940xIb2.LIZIZ = true;
        }
        this.f = null;
        this.p = null;
        boolean z3 = obj instanceof C1814430xCw;
        if (XrUseSurfaceViewExp.LIZ()) {
            XrFusionTextureViewController xrFusionTextureViewControllerLJIILL = LJIILL();
            Iterator<InterfaceC1818240xJ5> it = this.d.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC1818240xJ5 next = it.next();
                XrRoomInfo xrRoomInfo4 = this.c;
                if (xrRoomInfo4 != null && (serverRoom2 = xrRoomInfo4.LIZJ) != null) {
                    roomId2 = serverRoom2.getRoomId();
                } else {
                    roomId2 = null;
                }
                XrRoomInfo xrRoomInfo5 = this.c;
                if (xrRoomInfo5 != null && (xrEvnModel2 = xrRoomInfo5.LJI) != null && xrEvnModel2.getDelayFinishActivity()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                next.LJJIIJ(new ALambdaS212S1100000_36(xrFusionTextureViewControllerLJIILL, roomId2, 0), z3, z2);
            }
        } else {
            Iterator<InterfaceC1818240xJ5> it2 = this.d.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                InterfaceC1818240xJ5 next2 = it2.next();
                XrRoomInfo xrRoomInfo6 = this.c;
                if (xrRoomInfo6 != null && (serverRoom = xrRoomInfo6.LIZJ) != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                XrRoomInfo xrRoomInfo7 = this.c;
                if (xrRoomInfo7 != null && (xrEvnModel = xrRoomInfo7.LJI) != null && xrEvnModel.getDelayFinishActivity()) {
                    z = true;
                } else {
                    z = false;
                }
                next2.LJJIIJ(new ALambdaS212S1100000_36(this, roomId, 1), z3, z);
            }
        }
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        Object value = XrHostUtils.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IXrtcHostInquireService) value).LJ(null);
        TelephonyStatusMonitor telephonyStatusMonitor = (TelephonyStatusMonitor) this.j.getValue();
        C1814690xDM listener2 = this.B;
        telephonyStatusMonitor.getClass();
        Intrinsics.checkNotNullParameter(listener2, "listener");
        C1822620xQ9.LIZLLL(new TelephonyStatusMonitor$removeTelephonyStatusListener$1(telephonyStatusMonitor, listener2));
        ScreenLockUtils.LIZ.LIZJ();
        C1818670xJm.LIZJ(this.E);
        XrHostInquireUtils.LIZ().LJIL(null);
        this.d.clear();
        this.b = 0;
        this.q = false;
        this.r = false;
    }

    @Override // X.InterfaceC1823600xRj
    public void LLIIL(String str, C1822660xQD c1822660xQD) {
        C1818280xJ9.LIZIZ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public void LLILLL(String str, C1822660xQD c1822660xQD) {
        C1818280xJ9.LJ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLJ(String str, MuteState muteState) {
        Intrinsics.checkNotNullParameter(muteState, "muteState");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLII(String str, MuteState muteState) {
        Intrinsics.checkNotNullParameter(muteState, "muteState");
    }

    @Override // X.InterfaceC1823600xRj
    public void LLIIIJ(RemoteAudioPropertiesInfo[] speakers, int i) {
        Intrinsics.checkNotNullParameter(speakers, "speakers");
    }

    @Override // X.InterfaceC1823600xRj
    public void LJLL(String str, C1822660xQD c1822660xQD, String str2) {
        C1818280xJ9.LIZLLL(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public void LJLLI(String str, C1822660xQD c1822660xQD, RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        C1818280xJ9.LIZJ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public void LLIIZ(int i, int i2, String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.InterfaceC1823600xRj
    public void LLILL(int i, int i2, long j, String str, Object... objArr) {
        C1818280xJ9.LIZ(str, objArr);
    }
}
