package com.bytedance.android.xr.business.manager.xr;

import X.AbstractC1814050xCK;
import X.AbstractC1814990xDq;
import X.AbstractC1817700xID;
import X.C0P0B;
import X.C0PHA;
import X.C1812620xA1;
import X.C1814420xCv;
import X.C1814480xD1;
import X.C1814570xDA;
import X.C1816930xGy;
import X.C1817110xHG;
import X.C1817210xHQ;
import X.C1817220xHR;
import X.C1817510xHu;
import X.C1817860xIT;
import X.C1817950xIc;
import X.C1818070xIo;
import X.C1818280xJ9;
import X.C1818550xJa;
import X.C1820500xMj;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822660xQD;
import X.C1823830xS6;
import X.C958740awn;
import X.InterfaceC1815330xEO;
import X.InterfaceC1817310xHa;
import X.InterfaceC1818870xK6;
import X.InterfaceC1818890xK8;
import X.InterfaceC1819630xLK;
import X.InterfaceC1823600xRj;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.ab.ABHamletBusyOpt;
import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.helper.HamletWorldMonitor;
import com.bytedance.android.xr.business.manager.xr.StateMachine;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.sync.XrSyncInfoCenter;
import com.bytedance.android.xr.business.sync.model.ActionType;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.RoomDataConvertUtils;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.RTCStreamOptOwner;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.Participant;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrsdk.api.host.IXrtcHostService;
import com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.env.XrAppInfoImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.MuteState;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.SubscribeState;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.LocalVideoStats;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RemoteVideoStats;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.VideoDeviceType;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS93S0210000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XRLiveCoreController implements InterfaceC1819630xLK, InterfaceC1823600xRj {
    public static volatile IXRLiveCore d;
    public static XrRoomInfo e;
    public static C1817860xIT j;
    public static final HamletWorldMonitor k;
    public static final C1817950xIc l;

    /* renamed from: m, reason: collision with root package name */
    public static volatile JoinRoomStatus f7367m;
    public static boolean n;
    public static volatile boolean o;
    public static volatile boolean p;
    public static boolean q;
    public static Integer r;
    public static C958740awn s;

    /* renamed from: t, reason: collision with root package name */
    public static C958740awn f7368t;
    public static volatile Pair<Boolean, Boolean> u;
    public static final CopyOnWriteArraySet<Pair<String, InterfaceC1818870xK6>> v;
    public static final Set<String> w;
    public static final XRLiveCoreController a = new XRLiveCoreController();
    public static final String b = "XRLiveCoreController";
    public static final boolean c = XrDebugUtils.LIZ();
    public static final CopyOnWriteArrayList<InterfaceC1823600xRj> f = new CopyOnWriteArrayList<>();
    public static final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(94));
    public static final CopyOnWriteArraySet<InterfaceC1818890xK8> h = new CopyOnWriteArraySet<>();
    public static final C1823830xS6 i = new InterfaceC1823600xRj() { // from class: X.0xS6
        public C1823850xS8 a;
        public volatile Map<String, C1823850xS8> b = new LinkedHashMap();

        @Override // X.InterfaceC1823600xRj
        public final void LJLJL() {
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
        public final void LJLLLLLL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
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
        public final void LLD(AudioDeviceType audioDeviceType, int i2) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLF(boolean z) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLFF(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLFZ(String str, VideoDeviceType videoDeviceType, int i2, int i3) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLI(String str) {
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
        public final void LLIILII(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLIILZL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLIL(Boolean bool, Integer num, String str) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLILIL() {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLILLIZIL(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLILZ(String str, MediaStreamType mediaStreamType) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void onConnectionInterrupted() {
        }

        @Override // X.InterfaceC1823600xRj
        public final void onConnectionLost() {
        }

        @Override // X.InterfaceC1823600xRj
        public final void onConnectionStateChanged(int i2, int i3) {
        }

        @Override // X.InterfaceC1823600xRj
        public final void LJZL(RemoteStreamStats stats) {
            C1823850xS8 c1823850xS8;
            Intrinsics.checkNotNullParameter(stats, "stats");
            RemoteVideoStats remoteVideoStats = stats.videoStats;
            if (remoteVideoStats != null && (c1823850xS8 = this.a) != null) {
                c1823850xS8.LIZJ(remoteVideoStats.width, remoteVideoStats.height, stats.uid);
            }
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLIIJLIL(LocalStreamStats stats) {
            C1823850xS8 c1823850xS8;
            Intrinsics.checkNotNullParameter(stats, "stats");
            LocalVideoStats localVideoStats = stats.videoStats;
            if (localVideoStats != null && (c1823850xS8 = this.a) != null) {
                int i2 = localVideoStats.encodedFrameWidth;
                int i3 = localVideoStats.encodedFrameHeight;
                c1823850xS8.LJI = i2;
                c1823850xS8.LJII = i3;
            }
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLILLL(String str, C1822660xQD c1822660xQD) {
            C1818280xJ9.LJ(str, c1822660xQD);
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLIIIJ(RemoteAudioPropertiesInfo[] speakers, int i2) {
            Intrinsics.checkNotNullParameter(speakers, "speakers");
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLILII(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
            int i2;
            C1823850xS8 c1823850xS8 = this.a;
            if (c1823850xS8 != null) {
                int i3 = 0;
                if (videoFrameInfo != null) {
                    i2 = videoFrameInfo.width;
                    i3 = videoFrameInfo.height;
                } else {
                    i2 = 0;
                }
                c1823850xS8.LJI = i2;
                c1823850xS8.LJII = i3;
            }
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLILLJJLI(String str, boolean z) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSwitchFloatWindow, floatWindow->");
            sb.append(z);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC1823600xRj
        public final void LJLLJ(String str, MuteState muteState) {
            Intrinsics.checkNotNullParameter(muteState, "muteState");
            int i2 = C1823950xSI.LIZ[muteState.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    C1823850xS8 c1823850xS8 = this.a;
                    if (c1823850xS8 != null) {
                        c1823850xS8.LJI(str);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C1823850xS8 c1823850xS82 = this.a;
            if (c1823850xS82 == null) {
                return;
            }
            c1823850xS82.LIZIZ(str);
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLFFF(String str, boolean z) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSwitchStreamSize, isDowngradeStream->");
            sb.append(z);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
            C1823850xS8 c1823850xS8 = (C1823850xS8) ((LinkedHashMap) this.b).get(str);
            if (c1823850xS8 != null) {
                c1823850xS8.LJII(z);
            }
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLII(String str, MuteState muteState) {
            Intrinsics.checkNotNullParameter(muteState, "muteState");
            int i2 = C1823950xSI.LIZ[muteState.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    C1823850xS8 c1823850xS8 = this.a;
                    if (c1823850xS8 != null) {
                        c1823850xS8.LJFF(str);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C1823850xS8 c1823850xS82 = this.a;
            if (c1823850xS82 == null) {
                return;
            }
            c1823850xS82.LIZ(str);
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLIIJI(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
            String str;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAudioFramePlayStateChanged, uid =");
            if (rtcUser != null) {
                str = rtcUser.userId;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", state = ");
            sb.append(firstFramePlayState);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLIIL(String name, C1822660xQD coreUser) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(coreUser, "coreUser");
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFirstAudioFrame, name =");
            sb.append(name);
            sb.append(", coreUser = ");
            sb.append(coreUser);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
            C1818280xJ9.LIZIZ(name, coreUser);
        }

        @Override // X.InterfaceC1823600xRj
        public final void LJLLLL(String str, String str2) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onJoinRoom, roomId =");
            sb.append(str);
            sb.append(", uid = ");
            sb.append(str2);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
            if (str == null) {
                return;
            }
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
            if (xrRoomInfoLIZJ == null) {
                return;
            }
            C1823850xS8 c1823850xS8 = new C1823850xS8(xrRoomInfoLIZJ);
            C1823910xSE c1823910xSE = c1823850xS8.LJIILL;
            c1823910xSE.getClass();
            c1823910xSE.LIZJ(StateMachine.IDLE);
            if (xrRoomInfoLIZJ.LJ()) {
                c1823850xS8.LJII(true);
            }
            this.b.put(str, c1823850xS8);
            this.a = c1823850xS8;
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLFII(String str, boolean z) {
            C1823850xS8 c1823850xS8Remove;
            String str2;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLeaveRoom,roomId->");
            sb.append(str);
            sb.append(",isHost->");
            sb.append(z);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
            if (str == null || (c1823850xS8Remove = this.b.remove(str)) == null) {
                return;
            }
            Iterator it = ((LinkedHashMap) c1823850xS8Remove.LJ).values().iterator();
            while (it.hasNext()) {
                ((AbstractC1824110xSY) it.next()).LIZ();
            }
            ((LinkedHashMap) c1823850xS8Remove.LJ).clear();
            c1823850xS8Remove.LJIILL.LIZ();
            for (C1824120xSZ c1824120xSZ : ((LinkedHashMap) c1823850xS8Remove.LJFF).values()) {
                c1824120xSZ.LIZ();
                c1823850xS8Remove.LIZLLL(c1824120xSZ);
            }
            ((LinkedHashMap) c1823850xS8Remove.LJFF).clear();
            c1823850xS8Remove.LJIILL.LIZIZ();
            C1823910xSE c1823910xSE = c1823850xS8Remove.LJIILL;
            c1823910xSE.getClass();
            c1823910xSE.LIZJ(StateMachine.END);
            if (c1823850xS8Remove.LJIIJJI) {
                c1823850xS8Remove.LJ();
                c1823850xS8Remove.LJIIL = 0L;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("room_id", c1823850xS8Remove.LIZIZ);
            if (c1823850xS8Remove.LIZLLL) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_host", str2);
            eventMapBuilderNewBuilder.appendParam("media_type", c1823850xS8Remove.LIZJ);
            eventMapBuilderNewBuilder.appendParam("idle_duration", c1823850xS8Remove.LJIIIIZZ.LIZ);
            eventMapBuilderNewBuilder.appendParam("audio_only_duration", c1823850xS8Remove.LJIIJ.LIZ);
            eventMapBuilderNewBuilder.appendParam("audio_duration", c1823850xS8Remove.LJIIIZ.LIZ + c1823850xS8Remove.LJIIJ.LIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_call_bill_audio_steam", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.manager.xr.XrReportParams", "com.bytedance.android.xr.business.manager.xr.XrReportParams", "logCallBillAudioStream", "()V", "0");
        }

        @Override // X.InterfaceC1823600xRj
        public final void LJLL(String uid, C1822660xQD coreUser, String str) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(coreUser, "coreUser");
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserJoined, name =");
            sb.append(uid);
            sb.append(", coreUser = ");
            sb.append(coreUser);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC1823600xRj
        public final void LJLZ(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
            String str;
            String str2;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRemoteAudioStateChanged, key=");
            sb.append(remoteStreamKey);
            sb.append(",state =");
            sb.append(remoteAudioState);
            sb.append(", reason = ");
            sb.append(remoteAudioStateChangeReason);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
            C1823850xS8 c1823850xS8 = null;
            if (remoteStreamKey != null) {
                str = remoteStreamKey.roomId;
                str2 = remoteStreamKey.userId;
            } else {
                str = null;
                str2 = null;
            }
            if (str != null) {
                c1823850xS8 = (C1823850xS8) ((LinkedHashMap) this.b).get(str);
            }
            if (remoteAudioStateChangeReason != null) {
                int i2 = C1823950xSI.LIZIZ[remoteAudioStateChangeReason.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if ((i2 != 3 && i2 != 4 && i2 != 5) || c1823850xS8 == null) {
                        return;
                    }
                    c1823850xS8.LIZ(str2);
                    return;
                }
                if (c1823850xS8 == null) {
                    return;
                }
                c1823850xS8.LJFF(str2);
            }
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLIFFJFJJ(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
            String str;
            String str2;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRemoteVideoStateChanged, key=");
            sb.append(remoteStreamKey);
            sb.append(",state =");
            sb.append(remoteVideoState);
            sb.append(", reason = ");
            sb.append(remoteVideoStateChangeReason);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
            C1823850xS8 c1823850xS8 = null;
            if (remoteStreamKey != null) {
                str = remoteStreamKey.roomId;
                str2 = remoteStreamKey.userId;
            } else {
                str = null;
                str2 = null;
            }
            if (str != null) {
                c1823850xS8 = (C1823850xS8) ((LinkedHashMap) this.b).get(str);
            }
            if (remoteVideoStateChangeReason != null) {
                int i2 = C1823950xSI.LIZJ[remoteVideoStateChangeReason.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if ((i2 != 3 && i2 != 4 && i2 != 5) || c1823850xS8 == null) {
                        return;
                    }
                    c1823850xS8.LIZIZ(str2);
                    return;
                }
                if (c1823850xS8 == null) {
                    return;
                }
                c1823850xS8.LJI(str2);
            }
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLIIZ(int i2, int i3, String name, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
        }

        @Override // X.InterfaceC1823600xRj
        public final void LJLLI(String name, C1822660xQD coreUser, RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
            String str;
            C1823850xS8 c1823850xS8;
            int i2;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(coreUser, "coreUser");
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFirstVideoFrame, name =");
            sb.append(name);
            sb.append(", coreUser = ");
            sb.append(coreUser);
            xrRtcLogger.LJI("XrDurationCalculate", StringBuilderCache.release(sb));
            C1818280xJ9.LIZJ(name, coreUser);
            String str2 = null;
            if (remoteStreamKey != null && (str = remoteStreamKey.roomId) != null && (c1823850xS8 = (C1823850xS8) ((LinkedHashMap) this.b).get(str)) != null) {
                if (remoteStreamKey != null) {
                    str2 = remoteStreamKey.userId;
                }
                int i3 = 0;
                if (videoFrameInfo != null) {
                    i2 = videoFrameInfo.width;
                    i3 = videoFrameInfo.height;
                } else {
                    i2 = 0;
                }
                c1823850xS8.LIZJ(i2, i3, str2);
            }
        }

        @Override // X.InterfaceC1823600xRj
        public final void LLILL(int i2, int i3, long j2, String str, Object... objArr) {
            C1818280xJ9.LIZ(str, objArr);
        }
    };

    public static boolean LJII(int i2) {
        if (i2 == -1072 || i2 == -1070 || i2 == -1005 || i2 == -1003 || i2 == -1002) {
            return true;
        }
        switch (i2) {
            case -1082:
            case -1081:
            case -1080:
                return true;
            default:
                return false;
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZI() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFFF(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILIL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLJJLI(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionInterrupted() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionLost() {
    }

    public static boolean LIZLLL() {
        if (f7367m == JoinRoomStatus.JOINED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJLJ() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, b, "onStopVideoCapture", 1);
        q = false;
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJLLL() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, b, "onStopAudioCapture", 1);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIL() {
        C1817220xHR c1817220xHR;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, b, "onStartedVideoCapture", 1);
        XrRoomInfo xrRoomInfo = e;
        if (xrRoomInfo != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "start_video_capture_device", 0);
        }
    }

    public static long LIZ() {
        Long lValueOf;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo = e;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            lValueOf = Long.valueOf(xrEvnModel.getStartJoinRoomTime());
        } else {
            lValueOf = null;
        }
        if (lValueOf == null || lValueOf.longValue() <= 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - lValueOf.longValue();
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJL() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, b, " # onEffectInit", 1);
        Iterator<InterfaceC1823600xRj> it = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJLJL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0xIc] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0xS6] */
    static {
        HamletWorldMonitor hamletWorldMonitor;
        if (((Boolean) ABHamletBusyOpt.LIZ.getValue()).booleanValue()) {
            hamletWorldMonitor = new HamletWorldMonitor();
        } else {
            hamletWorldMonitor = null;
        }
        k = hamletWorldMonitor;
        l = new InterfaceC1823600xRj() { // from class: X.0xIc
            @Override // X.InterfaceC1823600xRj
            public final void LJLJL() {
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
            public final void LJLLLL(String str, String str2) {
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
            public final void LL() {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLD(AudioDeviceType audioDeviceType, int i2) {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLF(boolean z) {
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
            public final void LLFZ(String str, VideoDeviceType videoDeviceType, int i2, int i3) {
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
            public final void LLIILII(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLIILZL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLIL(Boolean bool, Integer num, String str) {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLILII(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLILIL() {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLILLIZIL(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLILZ(String str, MediaStreamType mediaStreamType) {
            }

            @Override // X.InterfaceC1823600xRj
            public final void onConnectionInterrupted() {
            }

            @Override // X.InterfaceC1823600xRj
            public final void onConnectionLost() {
            }

            @Override // X.InterfaceC1823600xRj
            public final void onConnectionStateChanged(int i2, int i3) {
            }

            @Override // X.InterfaceC1823600xRj
            public final void LJZI() {
                C1817870xIU c1817870xIU;
                XRLiveCoreController.a.getClass();
                XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
                if (xrRoomInfo != null && (c1817870xIU = xrRoomInfo.LJIJJ) != null) {
                    c1817870xIU.LJZI();
                }
            }

            @Override // X.InterfaceC1823600xRj
            public final void LJZL(RemoteStreamStats stats) {
                Intrinsics.checkNotNullParameter(stats, "stats");
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLIIJLIL(LocalStreamStats stats) {
                Intrinsics.checkNotNullParameter(stats, "stats");
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLIIL(String str, C1822660xQD c1822660xQD) {
                C1818280xJ9.LIZIZ(str, c1822660xQD);
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLILLL(String str, C1822660xQD c1822660xQD) {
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
            public final void LLIIIJ(RemoteAudioPropertiesInfo[] speakers, int i2) {
                Intrinsics.checkNotNullParameter(speakers, "speakers");
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLILLJJLI(String str, boolean z) {
                C1817870xIU c1817870xIU;
                XRLiveCoreController.a.getClass();
                XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
                if (xrRoomInfo != null && (c1817870xIU = xrRoomInfo.LJIJJ) != null) {
                    c1817870xIU.LLILLJJLI(str, z);
                }
            }

            @Override // X.InterfaceC1823600xRj
            public final void LJLL(String str, C1822660xQD c1822660xQD, String str2) {
                C1818280xJ9.LIZLLL(str, c1822660xQD);
            }

            @Override // X.InterfaceC1823600xRj
            public final void LJLLI(String str, C1822660xQD c1822660xQD, RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
                C1818280xJ9.LIZJ(str, c1822660xQD);
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLIIZ(int i2, int i3, String name, boolean z) {
                Intrinsics.checkNotNullParameter(name, "name");
            }

            @Override // X.InterfaceC1823600xRj
            public final void LLILL(int i2, int i3, long j2, String str, Object... objArr) {
                C1818280xJ9.LIZ(str, objArr);
            }
        };
        f7367m = JoinRoomStatus.INIT;
        v = new CopyOnWriteArraySet<>();
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        w = setSynchronizedSet;
    }

    public static String LIZIZ() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strLJIIJJI;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rtc_app_id", "5c62c4816db84e0036b6a6fb");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("live_rtc_engine_config", jSONObject);
        XrRoomInfo xrRoomInfo = e;
        if (xrRoomInfo == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = xrRoomInfo.LJJJIL()) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() == 0 || (strLJIIJJI = C0P0B.LJIIJJI(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) == null || strLJIIJJI.length() == 0) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" # getRtcExtInfoAppId, rtcExtInfo=");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append('}');
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static C1818070xIo LIZJ() {
        String roomId;
        String voipSessionId;
        String string;
        ServerRoom serverRoom;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom2;
        XrRoomInfo xrRoomInfo = e;
        String businessId = null;
        if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom2.getRoomId();
        } else {
            roomId = null;
        }
        C1818070xIo c1818070xIo = new C1818070xIo(roomId);
        IXQAppInfoApi iXQAppInfoApiLJ = XrAppInfoImpl.LJ();
        XrRoomInfo xrRoomInfo2 = e;
        String str = "";
        if (xrRoomInfo2 == null || (xrEvnModel = xrRoomInfo2.LJI) == null || (voipSessionId = xrEvnModel.getVoipSessionId()) == null) {
            voipSessionId = "";
        }
        c1818070xIo.LJIIIIZZ = voipSessionId;
        String strLIZLLL = iXQAppInfoApiLJ.LIZLLL();
        Intrinsics.checkNotNullParameter(strLIZLLL, "<set-?>");
        c1818070xIo.LIZLLL = strLIZLLL;
        String deviceID = iXQAppInfoApiLJ.getDeviceID();
        Intrinsics.checkNotNullParameter(deviceID, "<set-?>");
        c1818070xIo.LIZIZ = deviceID;
        XrRoomInfo xrRoomInfo3 = e;
        if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
            businessId = serverRoom.getBusinessId();
        }
        c1818070xIo.LJI = businessId;
        String strX3 = iXQAppInfoApiLJ.x3();
        Intrinsics.checkNotNullParameter(strX3, "<set-?>");
        c1818070xIo.LIZJ = strX3;
        String strValueOf = String.valueOf(iXQAppInfoApiLJ.getVersionCode());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c1818070xIo.LJ = strValueOf;
        String updateVersionCode = iXQAppInfoApiLJ.getUpdateVersionCode();
        Intrinsics.checkNotNullParameter(updateVersionCode, "<set-?>");
        c1818070xIo.LJFF = updateVersionCode;
        JsonObject jsonObjectLJII = XrtcHostServiceImpl.LJIJJLI().LJII();
        if (jsonObjectLJII != null && (string = jsonObjectLJII.toString()) != null) {
            str = string;
        }
        c1818070xIo.LJII = str;
        return c1818070xIo;
    }

    public final void LJIIJ() {
        r = null;
        o = false;
        p = false;
        q = false;
        v.clear();
        w.clear();
        IXRLiveCore iXRLiveCore = d;
        if (iXRLiveCore != null) {
            iXRLiveCore.stopVideoCapture("releaseLiveCore");
        }
        C1818550xJa c1818550xJa = C1820500xMj.LJ;
        c1818550xJa.LIZ().LJ();
        f.clear();
        C1820500xMj.LJFF(c1818550xJa.LIZ(), this);
        c1818550xJa.LIZ().LIZ();
        LLFII(null, false);
        synchronized (this) {
            d = null;
        }
        LJIIJJI(JoinRoomStatus.INIT);
        n = false;
        e = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, b, " # releaseLiveCore, end", 1);
    }

    public final synchronized IXRLiveCore LJFF() {
        IXRLiveCore iXRLiveCoreLIZJ;
        boolean z;
        iXRLiveCoreLIZJ = d;
        Object value = g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((IXrtcHostService) value).LJIIIIZZ() || XrSuccessSetting.LIZ().LIZLLL() != 1) {
            z = false;
        } else {
            z = true;
        }
        if (iXRLiveCoreLIZJ == null) {
            C1818550xJa c1818550xJa = C1820500xMj.LJ;
            iXRLiveCoreLIZJ = c1818550xJa.LIZ().LIZJ(LIZIZ(), LIZJ(), z);
            d = iXRLiveCoreLIZJ;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            String str = b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" # getLiveCore, createLiveCore, res=");
            sb.append(iXRLiveCoreLIZJ);
            sb.append(", thread=");
            sb.append(ThreadMethodProxy.currentThread());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
            c1818550xJa.LIZ().LIZLLL(this, true);
            C1823830xS6 c1823830xS6 = i;
            if (c1823830xS6 != null) {
                c1818550xJa.LIZ().LIZLLL(c1823830xS6, false);
            }
            C1817860xIT c1817860xIT = new C1817860xIT();
            c1818550xJa.LIZ().LIZLLL(c1817860xIT, false);
            j = c1817860xIT;
            c1818550xJa.LIZ().LIZLLL(l, false);
        }
        Iterator<InterfaceC1818890xK8> it = h.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ(iXRLiveCoreLIZJ);
        }
        return iXRLiveCoreLIZJ;
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLILLLL(String str) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ())) && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "self_publish", 0);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZ(String str) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (str != null && !Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ())) && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "peer_open_camera", 0);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLF(boolean z) {
        Iterator<InterfaceC1823600xRj> it = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLF(z);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLI(String str) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (str != null && !Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ())) && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "peer_open_camera", 1);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIII(String str) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (str != null && !Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ())) && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "peer_open_mic", 1);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIZ(String str) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (str != null && !Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ())) && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "peer_open_mic", 0);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIILII(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
        Iterator<InterfaceC1823600xRj> it = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIILII(localAudioPropertiesInfoArr);
        }
    }

    public static boolean LJ(String str) {
        if (str != null && str.length() != 0) {
            Iterator<Pair<String, InterfaceC1818870xK6>> it = v.iterator();
            while (it.hasNext()) {
                Pair<String, InterfaceC1818870xK6> next = it.next();
                if (Intrinsics.areEqual(next.getFirst(), str)) {
                    if (next != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final IXRLiveCore LJI(String str) {
        String strLJIIZILJ;
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZIZ = RoomInfoUtils.LIZIZ(str);
        e = xrRoomInfoLIZIZ;
        IXRLiveCore iXRLiveCoreLJFF = LJFF();
        C1817860xIT c1817860xIT = j;
        if (c1817860xIT != null) {
            if (xrRoomInfoLIZIZ != null) {
                xrRoomInfoLIZIZ.LJJJI(c1817860xIT);
            }
            C1814480xD1 c1814480xD1 = C1814480xD1.LIZ;
            if (xrRoomInfoLIZIZ != null && (strLJIIZILJ = xrRoomInfoLIZIZ.LJIIZILJ()) != null) {
                c1814480xD1.LJ(strLJIIZILJ);
            }
        }
        HamletWorldMonitor hamletWorldMonitor = k;
        if (hamletWorldMonitor != null && xrRoomInfoLIZIZ != null) {
            xrRoomInfoLIZIZ.LJJJI(hamletWorldMonitor);
            RoomState roomState = xrRoomInfoLIZIZ.LJJIL;
            if (roomState != null) {
                hamletWorldMonitor.LIZ(roomState);
            }
        }
        return iXRLiveCoreLJFF;
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZL(RemoteStreamStats stats) {
        Float fValueOf;
        C958740awn c958740awn;
        Intrinsics.checkNotNullParameter(stats, "stats");
        float f2 = stats.videoStats.receivedKBitrate;
        C958740awn c958740awn2 = f7368t;
        if (c958740awn2 != null) {
            fValueOf = Float.valueOf(c958740awn2.LIZ);
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(f2, fValueOf) && (c958740awn = f7368t) != null && stats.videoStats.rendererOutputFrameRate == c958740awn.LIZIZ) {
            return;
        }
        RemoteVideoStats remoteVideoStats = stats.videoStats;
        f7368t = new C958740awn(remoteVideoStats.receivedKBitrate, remoteVideoStats.rendererOutputFrameRate);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIJLIL(LocalStreamStats stats) {
        Float fValueOf;
        C958740awn c958740awn;
        Intrinsics.checkNotNullParameter(stats, "stats");
        float f2 = stats.videoStats.sentKBitrate;
        C958740awn c958740awn2 = s;
        if (c958740awn2 != null) {
            fValueOf = Float.valueOf(c958740awn2.LIZ);
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(f2, fValueOf) && (c958740awn = s) != null && stats.videoStats.sentFrameRate == c958740awn.LIZIZ) {
            return;
        }
        LocalVideoStats localVideoStats = stats.videoStats;
        s = new C958740awn(localVideoStats.sentKBitrate, localVideoStats.sentFrameRate);
    }

    public static void LJIIJJI(JoinRoomStatus value) {
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(value, "value");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set joinRoomStatus, toSetValue = ");
        sb.append(value);
        sb.append(", current=");
        sb.append(f7367m);
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        xrRtcLogger.LJI(str, StringBuilderCache.release(sb));
        if (value != JoinRoomStatus.INIT && (xrRoomInfo = e) != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            xrEvnModel.setJoinRoomStatus(value);
        }
        f7367m = value;
    }

    public static void LJIIL(boolean z) throws JSONException {
        String roomId;
        Long fromImUid;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        boolean z2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" # startPushStreamWhenOnTheCall, liveCoreInstance = ");
        sb.append(d);
        sb.append(", isVideo = ");
        sb.append(z);
        sb.append(", joinRoomStatus=");
        sb.append(f7367m);
        String strRelease = StringBuilderCache.release(sb);
        Integer callType = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, strRelease, 1);
        XrRoomInfo xrRoomInfo = e;
        if (xrRoomInfo == null) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, str, " # startPushStreamWhenOnTheCall,roomInfo is null.", 1);
            return;
        }
        String strLJIIZILJ = xrRoomInfo.LJIIZILJ();
        if (f7367m != JoinRoomStatus.JOINING && f7367m != JoinRoomStatus.JOINED) {
            u = new Pair<>(Boolean.TRUE, Boolean.valueOf(z));
        } else {
            IXRLiveCore iXRLiveCore = d;
            if (iXRLiveCore == null) {
                return;
            }
            if (z) {
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                ServerRoom serverRoom = xrRoomInfo.LIZJ;
                if (serverRoom != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
                if (serverRoom2 != null) {
                    fromImUid = serverRoom2.getFromImUid();
                } else {
                    fromImUid = null;
                }
                String strLJIIIIZZ = XrRtcMonitorHelper.LJIIIIZZ(XrUserManager.LIZLLL(fromImUid));
                String strLJII = XrRtcMonitorHelper.LJII(xrRoomInfo.LIZJ);
                ServerRoom serverRoom3 = xrRoomInfo.LIZJ;
                if (serverRoom3 != null) {
                    callType = serverRoom3.getCallType();
                }
                String strLJI = XrRtcMonitorHelper.LJI(callType);
                String source = xrRoomInfo.LJI.getSource();
                if (roomId != null) {
                    try {
                        jSONObject.put("room_id", roomId);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ev.xrr", "lvicaldev1stpusstr1", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                jSONObject.put("rtc_user_role", strLJIIIIZZ);
                jSONObject2.put("rtc_user_role", strLJIIIIZZ);
                if (strLJII != null) {
                    jSONObject.put("rtc_media_type", strLJII);
                    jSONObject2.put("rtc_media_type", strLJII);
                }
                if (source != null) {
                    jSONObject.put("source", source);
                    jSONObject2.put("source", source);
                }
                jSONObject.put("chat_type", strLJI);
                jSONObject2.put("chat_type", strLJI);
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
                    XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                    if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                        numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
                    } else {
                        numValueOf = null;
                    }
                    jSONObject.put("self_up", numValueOf);
                    XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
                    if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                        numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
                    } else {
                        numValueOf2 = null;
                    }
                    jSONObject.put("self_down", numValueOf2);
                    XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
                    if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                        numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
                    } else {
                        numValueOf3 = null;
                    }
                    jSONObject.put("other_up", numValueOf3);
                    XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
                    if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                        numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
                    } else {
                        numValueOf4 = null;
                    }
                    jSONObject.put("other_down", numValueOf4);
                }
                xrRtcMonitorHelper.getClass();
                XrRtcMonitorHelper.LJJJI("video_call_dev_start_push_stream", jSONObject, jSONObject2, null);
            }
            if (xrRoomInfo.LJIIIZ().LJ()) {
                iXRLiveCore.startAudioCapture();
                xrRoomInfo.LJI.setHasEnableLocalAudioOpened(true);
            }
            if (XrAudioOutputSwitch.LIZ()) {
                AbstractC1814050xCK abstractC1814050xCK = xrRoomInfo.LJIIIZ().LIZJ;
                if (abstractC1814050xCK != null) {
                    iXRLiveCore.switchOutputDevice(abstractC1814050xCK);
                }
            } else {
                Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                if (!C1812620xA1.LIZ().LJFF()) {
                    C1812620xA1.LIZ().getClass();
                    if (!SystemInteractManager.LJI()) {
                        iXRLiveCore.setEnableSpeakerphone(xrRoomInfo.LJIIIZ().LJFF());
                    }
                }
            }
        }
        if (xrRoomInfo.LJI.getHasClickAccept()) {
            AbstractC1814990xDq abstractC1814990xDq = xrRoomInfo.LJJIIZ;
            if (abstractC1814990xDq != null) {
                z2 = true;
                if (abstractC1814990xDq.LJI()) {
                    return;
                }
            } else {
                z2 = true;
            }
            AbstractC1814990xDq abstractC1814990xDq2 = xrRoomInfo.LJJIIZ;
            if (abstractC1814990xDq2 != null && abstractC1814990xDq2.LJII() == z2) {
                return;
            }
        }
        AbstractC1814990xDq abstractC1814990xDq3 = xrRoomInfo.LJJIIZ;
        if ((abstractC1814990xDq3 != null && abstractC1814990xDq3.LIZLLL()) || xrRoomInfo.LJJIIZI()) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        C1822360xPj.LJIIIIZZ(new ALambdaS846S0100000_15(jSONObject3, 494), null);
        XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
        XrRtcMonitorHelper.LJIILIIL(strLJIIZILJ, "auto_accept", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), 56);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLIZIL(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        C1817220xHR c1817220xHR;
        XrRoomInfo xrRoomInfo = e;
        if (xrRoomInfo != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "video_first_frame_render", 0);
        }
    }

    public static void LJIIIZ(String callFrom, Function1 function) {
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        Intrinsics.checkNotNullParameter(function, "function");
        C1818070xIo c1818070xIoLIZJ = LIZJ();
        IXRLiveCore iXRLiveCore = d;
        if (iXRLiveCore != null) {
            iXRLiveCore.preInitRtcEngine(LIZIZ(), c1818070xIoLIZJ, callFrom, function);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionStateChanged(int i2, int i3) {
        Iterator<InterfaceC1823600xRj> it = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onConnectionStateChanged(i2, i3);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLL(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        C1817220xHR c1817220xHR2;
        if (localAudioStreamState == LocalAudioStreamState.LOCAL_AUDIO_STREAM_STATE_RECORDING) {
            XrRoomInfo xrRoomInfo2 = e;
            if (xrRoomInfo2 != null && (c1817220xHR2 = xrRoomInfo2.LJJIIZI) != null) {
                C1817220xHR.LJ(c1817220xHR2, "capture_audio_first_frame", 0);
                return;
            }
            return;
        }
        if (localAudioStreamState != LocalAudioStreamState.LOCAL_AUDIO_STREAM_STATE_ENCODING || (xrRoomInfo = e) == null || (c1817220xHR = xrRoomInfo.LJJIIZI) == null) {
            return;
        }
        C1817220xHR.LJ(c1817220xHR, "encode_audio_first_frame", 0);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLLLLL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        String str;
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (rtcUser != null) {
            str = rtcUser.userId;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ()))) {
            if ((firstFrameSendState == FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT || firstFrameSendState == FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENDING) && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
                C1817220xHR.LJ(c1817220xHR, "send_audio_first_frame", 0);
            }
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLD(AudioDeviceType audioDeviceType, int i2) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        C1817220xHR c1817220xHR2;
        if (audioDeviceType == AudioDeviceType.AUDIO_DEVICE_TYPE_RENDER_DEVICE && i2 == 1) {
            XrRoomInfo xrRoomInfo2 = e;
            if (xrRoomInfo2 != null && (c1817220xHR2 = xrRoomInfo2.LJJIIZI) != null) {
                C1817220xHR.LJ(c1817220xHR2, "start_audio_render_device", 0);
                return;
            }
            return;
        }
        if (audioDeviceType != AudioDeviceType.AUDIO_DEVICE_TYPE_CAPTURE_DEVICE || i2 != 1 || (xrRoomInfo = e) == null || (c1817220xHR = xrRoomInfo.LJJIIZI) == null) {
            return;
        }
        C1817220xHR.LJ(c1817220xHR, "start_audio_capture_device", 0);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFF(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (rtcUser != null && rtcUser.userId != null && !Intrinsics.areEqual(rtcUser.userId, String.valueOf(XrUserManager.LIZJ())) && firstFramePlayState == FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYED && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "video_first_frame_render", 0);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLII(String str, MuteState muteState) {
        Intrinsics.checkNotNullParameter(muteState, "muteState");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserMuteAudio, uid = ");
        sb.append(str);
        sb.append(", muted = ");
        sb.append(muteState);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str2, StringBuilderCache.release(sb), 1);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIJ(RemoteAudioPropertiesInfo[] speakers, int i2) {
        Intrinsics.checkNotNullParameter(speakers, "speakers");
        Iterator<InterfaceC1823600xRj> it = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIIIJ(speakers, i2);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIJI(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (rtcUser != null && rtcUser.userId != null && !Intrinsics.areEqual(rtcUser.userId, String.valueOf(XrUserManager.LIZJ())) && firstFramePlayState == FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYED && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "audio_first_frame_play", 0);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIILZL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        String str;
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (rtcUser != null) {
            str = rtcUser.userId;
        } else {
            str = null;
        }
        if (((Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ())) && firstFrameSendState == FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT) || firstFrameSendState == FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENDING) && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "send_video_first_frame", 0);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLJ(String str, MuteState muteState) {
        Intrinsics.checkNotNullParameter(muteState, "muteState");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" # onUserMuteVideo, uid = ");
        sb.append(str);
        sb.append(", muted = ");
        sb.append(muteState);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str2, StringBuilderCache.release(sb), 1);
        Iterator<InterfaceC1823600xRj> it = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJLLJ(str, muteState);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILII(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstLocalVideoFrameCaptured, streamIndex=");
        sb.append(streamIndex);
        sb.append(", frameInfo=");
        sb.append(videoFrameInfo);
        sb.append(", liveCoreListeners.size = ");
        CopyOnWriteArrayList<InterfaceC1823600xRj> copyOnWriteArrayList = f;
        sb.append(copyOnWriteArrayList.size());
        xrRtcLogger.LJI(str, StringBuilderCache.release(sb));
        Iterator<InterfaceC1823600xRj> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1823600xRj next = it.next();
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            String str2 = b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFirstLocalVideoFrameCaptured, item=");
            sb2.append(next);
            xrRtcLogger2.LJI(str2, StringBuilderCache.release(sb2));
            next.LLILII(streamIndex, videoFrameInfo);
        }
        if (!q) {
            q = true;
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILZ(String str, MediaStreamType mediaStreamType) {
        int i2;
        C1817220xHR c1817220xHR;
        C1817220xHR c1817220xHR2;
        C1817220xHR c1817220xHR3;
        C1817220xHR c1817220xHR4;
        if (str != null && !Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ()))) {
            if (mediaStreamType == null) {
                i2 = -1;
            } else {
                i2 = C0PHA.LIZ[mediaStreamType.ordinal()];
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        XrRoomInfo xrRoomInfo = e;
                        if (xrRoomInfo != null && (c1817220xHR4 = xrRoomInfo.LJJIIZI) != null) {
                            C1817220xHR.LJ(c1817220xHR4, "peer_publish_audio", 0);
                        }
                        XrRoomInfo xrRoomInfo2 = e;
                        if (xrRoomInfo2 != null && (c1817220xHR3 = xrRoomInfo2.LJJIIZI) != null) {
                            C1817220xHR.LJ(c1817220xHR3, "peer_publish_video", 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                XrRoomInfo xrRoomInfo3 = e;
                if (xrRoomInfo3 == null || (c1817220xHR2 = xrRoomInfo3.LJJIIZI) == null) {
                    return;
                }
                C1817220xHR.LJ(c1817220xHR2, "peer_publish_video", 0);
                return;
            }
            XrRoomInfo xrRoomInfo4 = e;
            if (xrRoomInfo4 == null || (c1817220xHR = xrRoomInfo4.LJJIIZI) == null) {
                return;
            }
            C1817220xHR.LJ(c1817220xHR, "peer_publish_audio", 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    @Override // X.InterfaceC1823600xRj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFII(java.lang.String r8, boolean r9) {
        /*
            r7 = this;
            com.bytedance.android.xr.log.XrRtcLogger r4 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.String r2 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " # onEndInteractSuccess, livecore = "
            r1.append(r0)
            com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.d
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3 = 0
            r6 = 1
            X.C1822560xQ3.LIZLLL(r4, r3, r2, r0, r6)
            com.bytedance.android.xr.business.manager.xr.JoinRoomStatus r0 = com.bytedance.android.xr.business.manager.xr.JoinRoomStatus.INIT
            LJIIJJI(r0)
            java.util.concurrent.CopyOnWriteArrayList<X.0xRj> r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.f
            java.util.Iterator r4 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
        L2b:
            boolean r0 = r4.hasNext()
            r5 = 0
            if (r0 == 0) goto L52
            java.lang.Object r2 = r4.next()
            X.0xRj r2 = (X.InterfaceC1823600xRj) r2
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.e
            if (r0 == 0) goto L50
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L50
            java.lang.String r1 = r0.getRoomId()
        L44:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.e
            if (r0 == 0) goto L4c
            boolean r5 = r0.LJJIIZ()
        L4c:
            r2.LLFII(r1, r5)
            goto L2b
        L50:
            r1 = r3
            goto L44
        L52:
            kotlin.Lazy r0 = com.bytedance.android.xr.business.ab.XrKefuMediaModeExp.LIZ
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.e
            boolean r0 = com.bytedance.android.xr.business.ab.XrKefuMediaModeExp.LIZ(r0)
            if (r0 != 0) goto Lc0
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.String r1 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.b
            java.lang.String r0 = " # playTerminalRinging"
            X.C1822560xQ3.LIZLLL(r2, r3, r1, r0, r6)
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.e
            if (r0 == 0) goto Lc4
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto Lc4
            java.lang.Long r0 = r0.getFromImUid()
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto Lc4
            long r1 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto Lc4
            r1 = 1
        L80:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.e
            if (r0 == 0) goto Lc1
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r0.LJI
            if (r0 == 0) goto Lc1
            boolean r0 = r0.getHasClickAccept()
            if (r0 != r6) goto Lc1
        L8e:
            int r0 = com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager.LIZ
            java.lang.String r0 = "AVNoticeManager"
            java.lang.String r1 = "terminalRing"
            X.C1814570xDA.LIZJ(r0, r1)
            X.0xLe r0 = com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager.LIZLLL()
            r0.getClass()
            X.C1819830xLe.LIZIZ(r1)
            com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager.LJFF = r5
            java.lang.String r0 = com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager.LIZIZ
            com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager.LIZLLL = r0
            com.bytedance.android.xr.business.rtcmanager.systemservice.RingMode r3 = com.bytedance.android.xr.business.rtcmanager.systemservice.RingMode.HANG_UP
            com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager.LJI = r3
            com.bytedance.android.xr.business.rtcmanager.systemservice.RingPlayer r2 = com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager.LIZJ()
            com.bytedance.android.xferrari.context.XQContext r0 = com.bytedance.android.xferrari.context.XQContext.INSTANCE
            android.content.Context r1 = r0.getContextSecurity()
            r2.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZIZ(r1, r3)
        Lc0:
            return
        Lc1:
            if (r1 == 0) goto Lc0
            goto L8e
        Lc4:
            r1 = 0
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.LLFII(java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLL(String name, C1822660xQD coreUser) {
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coreUser, "coreUser");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" # onUserLeave, name = ");
        sb.append(name);
        sb.append(", texture = ");
        sb.append(coreUser.LIZIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo = e;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            xrEvnModel.setMemberCount(xrEvnModel.getMemberCount() - 1);
        }
        Iterator<Pair<String, InterfaceC1818870xK6>> it = v.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair<String, InterfaceC1818870xK6> next = it.next();
            if (Intrinsics.areEqual(next.getFirst(), name)) {
                v.remove(next);
                break;
            }
        }
        w.remove(name);
        Iterator<InterfaceC1823600xRj> it2 = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            it2.next().LLILLL(name, coreUser);
        }
    }

    public final synchronized void LJIIIIZZ(String callId, final boolean z) {
        final ServerRoom serverRoom;
        Long lValueOf;
        String source;
        Intrinsics.checkNotNullParameter(callId, "callId");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRLiveCoreController # start joinRoom, isPreJoin=");
        sb.append(z);
        sb.append(", joinRoomStatus=");
        sb.append(f7367m);
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        xrRtcLogger.LJI("XRLiveCoreController", StringBuilderCache.release(sb));
        Lazy lazy = RoomInfoUtils.LIZ;
        final XrRoomInfo xrRoomInfoLIZIZ = RoomInfoUtils.LIZIZ(callId);
        if (xrRoomInfoLIZIZ != null) {
            serverRoom = xrRoomInfoLIZIZ.LIZJ;
        } else {
            serverRoom = null;
        }
        if (serverRoom == null) {
            LJIIJJI(JoinRoomStatus.INIT);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, b, "joinRoom, voipInfo is null, return", 1);
            return;
        }
        if (f7367m != JoinRoomStatus.INIT && f7367m != JoinRoomStatus.ERROR) {
            String str = b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" # try to joinRoom, joinRoomStatus = ");
            sb2.append(f7367m);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb2), 1);
            return;
        }
        if (serverRoom.getVoipType() == VoipType.VOIP_TYPE_AUDIO && z) {
            String str2 = b;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("joinRoom, audio call, isPreJoin=");
            sb3.append(z);
            sb3.append(", return");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, str2, StringBuilderCache.release(sb3), 1);
            return;
        }
        if (d == null) {
            d = LJI(serverRoom.getRoomId());
        }
        if (d == null) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, b, "joinRoom, liveCoreInstance is null, return", 1);
            return;
        }
        LJIIJJI(JoinRoomStatus.TRYING);
        final ALambdaS93S0210000_36 aLambdaS93S0210000_36 = new ALambdaS93S0210000_36(xrRoomInfoLIZIZ, z, serverRoom, 4);
        String strLJJJIL = xrRoomInfoLIZIZ.LJJJIL();
        if (strLJJJIL != null && strLJJJIL.length() != 0) {
            aLambdaS93S0210000_36.invoke();
        } else {
            C1817210xHQ c1817210xHQ = xrRoomInfoLIZIZ.LJIIJJI;
            if (c1817210xHQ != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_pre_join_room", z);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.man.x.xrl1", "joro", "org/json/JSONException", ProfileManager.VERSION);
                }
                C1817210xHQ.LIZ(c1817210xHQ, "join_room_start_pull", null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 2);
            }
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            String roomId = serverRoom.getRoomId();
            if (roomId != null) {
                lValueOf = Long.valueOf(Long.parseLong(roomId));
            } else {
                lValueOf = null;
            }
            XrEvnModel xrEvnModel = xrRoomInfoLIZIZ.LJI;
            if (xrEvnModel != null) {
                source = xrEvnModel.getSource();
            } else {
                source = null;
            }
            C1817110xHG.LIZIZ.LJIIL(lValueOf, null, source, new Function3<List<? extends VoipInfoV2>, Boolean, Integer, Unit>() { // from class: com.bytedance.android.xr.business.manager.xr.XRLiveCoreController$joinRoom$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends VoipInfoV2> list, Boolean bool, Integer num) throws JSONException {
                    C1817210xHQ c1817210xHQ2;
                    Participant memberInfo;
                    String rtc_ext_info;
                    Integer numValueOf;
                    Long lValueOf2;
                    Long lValueOf3;
                    C1817210xHQ c1817210xHQ3;
                    C1817210xHQ c1817210xHQ4;
                    Call call_info;
                    List<? extends VoipInfoV2> list2 = list;
                    Integer num2 = num;
                    if (bool.booleanValue() && list2 != null && !list2.isEmpty()) {
                        VoipInfoV2 voipInfoV2 = (VoipInfoV2) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                        if (voipInfoV2 != null) {
                            InterfaceC1817310xHa interfaceC1817310xHa = serverRoom;
                            XrRoomInfo xrRoomInfo = xrRoomInfoLIZIZ;
                            Function0<Unit> function0 = aLambdaS93S0210000_36;
                            boolean z2 = z;
                            Call call_info2 = voipInfoV2.getCall_info();
                            if (call_info2 != null) {
                                memberInfo = call_info2.getMemberInfo(XrUserManager.LIZJ());
                            } else {
                                memberInfo = null;
                            }
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            String str3 = XRLiveCoreController.b;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("try to joinRoom, RoomType=VoipRoom, pullRoomInfo onResult, rtcExtraInfo=");
                            Individual individual = voipInfoV2.getIndividual();
                            if (individual != null) {
                                rtc_ext_info = individual.getRtc_ext_info();
                            } else {
                                rtc_ext_info = null;
                            }
                            sb4.append(rtc_ext_info);
                            sb4.append(", , joinRoomStatus=");
                            XRLiveCoreController.a.getClass();
                            sb4.append(XRLiveCoreController.f7367m);
                            sb4.append(", curPaticipant.status=");
                            if (memberInfo != null) {
                                numValueOf = Integer.valueOf(memberInfo.getStatus());
                            } else {
                                numValueOf = null;
                            }
                            sb4.append(numValueOf);
                            sb4.append(", thread=");
                            sb4.append(ThreadMethodProxy.currentThread().getName());
                            xrRtcLogger2.LJI(str3, StringBuilderCache.release(sb4));
                            VoipInfoV2 voipInfoV22 = (VoipInfoV2) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                            if (voipInfoV22 != null && (call_info = voipInfoV22.getCall_info()) != null) {
                                lValueOf2 = Long.valueOf(call_info.getCall_id());
                            } else {
                                lValueOf2 = null;
                            }
                            String roomId2 = interfaceC1817310xHa.getRoomId();
                            if (roomId2 != null) {
                                lValueOf3 = Long.valueOf(Long.parseLong(roomId2));
                            } else {
                                lValueOf3 = null;
                            }
                            if (Intrinsics.areEqual(lValueOf2, lValueOf3) && XRLiveCoreController.f7367m == JoinRoomStatus.TRYING) {
                                Lazy lazy2 = RoomDataConvertUtils.LIZ;
                                ServerRoom serverRoomLIZJ = RoomDataConvertUtils.LIZJ(voipInfoV2.getCall_info(), voipInfoV2.getIndividual(), voipInfoV2.getBiz_info(), voipInfoV2.getEbiz_info(), voipInfoV2.getAction_type());
                                C1816930xGy c1816930xGyLIZIZ = RoomDataConvertUtils.LIZIZ(voipInfoV2.getIndividual());
                                if (xrRoomInfo != null) {
                                    xrRoomInfo.LJJJJLI(serverRoomLIZJ, RoomUpdateReason.PULL, c1816930xGyLIZIZ);
                                }
                                if (c1816930xGyLIZIZ != null && c1816930xGyLIZIZ.LIZJ()) {
                                    if (xrRoomInfo != null && (c1817210xHQ4 = xrRoomInfo.LJIIJJI) != null) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        try {
                                            jSONObject2.put("is_pre_join_room", z2);
                                            jSONObject2.put("is_success", ProfileManager.VERSION);
                                        } catch (JSONException e3) {
                                            CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.man.x.XRLiveCoreController$joinRoom$2", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                                        }
                                        C1817210xHQ.LIZ(c1817210xHQ4, "join_room_pull_result", null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), 2);
                                    }
                                    if (voipInfoV2.isStatusValid() && memberInfo != null && memberInfo.getStatus() < VoipStatus.TERMINATED.getValue()) {
                                        function0.invoke();
                                    }
                                } else {
                                    XRLiveCoreController.LJIIJJI(JoinRoomStatus.ERROR);
                                    if (xrRoomInfo != null && (c1817210xHQ3 = xrRoomInfo.LJIIJJI) != null) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        try {
                                            jSONObject3.put("is_pre_join_room", z2);
                                            jSONObject3.put("is_success", "0");
                                            jSONObject3.put(MiPushCommandMessage.KEY_REASON, "pulled rtc_ext_info is invalid");
                                        } catch (JSONException e4) {
                                            CatcherTrace.reportThrowable(e4, "c.b.a.x.bu.man.x.XRLiveCoreController$joinRoom$2", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                                        }
                                        C1817210xHQ.LIZ(c1817210xHQ3, "join_room_pull_result", null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), 2);
                                    }
                                    if (!z2) {
                                        C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "310", "ext_info_empty", 3);
                                        AbstractC1814990xDq abstractC1814990xDq = xrRoomInfo.LJJIIZ;
                                        if (abstractC1814990xDq != null) {
                                            abstractC1814990xDq.LIZIZ(c1814420xCv);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
                        JoinRoomStatus joinRoomStatus = JoinRoomStatus.ERROR;
                        xRLiveCoreController.getClass();
                        XRLiveCoreController.LJIIJJI(joinRoomStatus);
                        XrRoomInfo xrRoomInfo2 = xrRoomInfoLIZIZ;
                        if (xrRoomInfo2 != null && (c1817210xHQ2 = xrRoomInfo2.LJIIJJI) != null) {
                            JSONObject jSONObject4 = new JSONObject();
                            try {
                                jSONObject4.put("is_pre_join_room", z);
                                jSONObject4.put("is_success", "0");
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("join room, pull failed, errorCode=");
                                sb5.append(num2);
                                jSONObject4.put(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb5));
                            } catch (JSONException e5) {
                                CatcherTrace.reportThrowable(e5, "c.b.a.x.bu.man.x.XRLiveCoreController$joinRoom$2", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            C1817210xHQ.LIZ(c1817210xHQ2, "join_room_pull_result", null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4), 2);
                        }
                        if (!z) {
                            XrRtcLogger.LIZ.LJI(XRLiveCoreController.b, "avcall, pull error, switchTerminated.");
                            C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "308", "pull_error", 3);
                            AbstractC1814990xDq abstractC1814990xDq2 = xrRoomInfoLIZIZ.LJJIIZ;
                            if (abstractC1814990xDq2 != null) {
                                abstractC1814990xDq2.LIZIZ(c1814420xCv2);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLLL(String str, String str2) throws JSONException, NumberFormatException {
        boolean z;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Boolean boolValueOf;
        boolean z2;
        ServerRoom serverRoom;
        String str3;
        AbstractC1817700xID abstractC1817700xIDLIZIZ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        VoipType voipType;
        boolean z3;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ3;
        AbstractC1814050xCK abstractC1814050xCK;
        IXRLiveCore iXRLiveCore;
        RTCStreamOptOwner rTCStreamOptOwner;
        boolean z4;
        XrEvnModel xrEvnModel;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str4 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" # onStartInteractSuccess, livecore = ");
        sb.append(d);
        sb.append(" isPreJoin ");
        sb.append(n);
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str4, StringBuilderCache.release(sb), 1);
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
        if (xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null) {
            xrEvnModel.setMemberCount(xrEvnModel.getMemberCount() + 1);
            xrEvnModel.setHasJoinRtcRoom(true);
        }
        if (xrRoomInfoLIZJ != null && (rTCStreamOptOwner = xrRoomInfoLIZJ.LJJI) != null) {
            if (!rTCStreamOptOwner.a.LJJ() && !rTCStreamOptOwner.a.LJJIIZI()) {
                z4 = false;
            } else {
                z4 = true;
            }
            a.getClass();
            IXRLiveCore iXRLiveCore2 = d;
            if (iXRLiveCore2 != null) {
                iXRLiveCore2.enableAudioRender(z4);
            }
            if (z4) {
                rTCStreamOptOwner.LIZ(iXRLiveCore2, "join_rtc_room");
                rTCStreamOptOwner.LIZIZ(iXRLiveCore2, "join_rtc_room");
            }
        }
        LJIIJJI(JoinRoomStatus.JOINED);
        xrRtcLogger.LJI("XRLiveCoreController", "joinRoomConfig-> done.");
        if (XrAudioOutputSwitch.LIZ()) {
            if (xrRoomInfoLIZJ != null && (xrCollectDeviceManagerLJIIIZ3 = xrRoomInfoLIZJ.LJIIIZ()) != null && (abstractC1814050xCK = xrCollectDeviceManagerLJIIIZ3.LIZJ) != null && (iXRLiveCore = d) != null) {
                iXRLiveCore.switchOutputDevice(abstractC1814050xCK);
            }
        } else {
            IXRLiveCore iXRLiveCore3 = d;
            if (iXRLiveCore3 != null) {
                if (xrRoomInfoLIZJ != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfoLIZJ.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ.LJFF()) {
                    z = true;
                } else {
                    z = false;
                }
                iXRLiveCore3.setEnableSpeakerphone(z);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("XRLiveCoreController # onStartInteractSuccess, isMayaAudioCall=");
        if (xrRoomInfoLIZJ != null) {
            ServerRoom serverRoom2 = xrRoomInfoLIZJ.LIZJ;
            if (serverRoom2 != null) {
                voipType = serverRoom2.getVoipType();
            } else {
                voipType = null;
            }
            if (voipType == VoipType.VOIP_TYPE_AUDIO) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolValueOf = Boolean.valueOf(z3);
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        sb2.append(",xrEvnModel?.callMediaStatus?.isSpeakerEnable=");
        if (xrRoomInfoLIZJ != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfoLIZJ.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ2.LJFF()) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        C1814570xDA.LIZJ("XRLiveCoreController", StringBuilderCache.release(sb2));
        if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null) {
            Long fromImUid = serverRoom.getFromImUid();
            long jLIZJ = XrUserManager.LIZJ();
            if (fromImUid != null && fromImUid.longValue() == jLIZJ) {
                str3 = null;
            } else if (n) {
                str3 = "rtc_stage_ringing";
            } else {
                str3 = "rtc_stage_accept";
            }
            C1817210xHQ c1817210xHQ = xrRoomInfoLIZJ.LJIIJJI;
            if (c1817210xHQ != null) {
                C1817210xHQ.LIZ(c1817210xHQ, "end_join_room", null, null, 6);
            }
            C1817220xHR c1817220xHR = xrRoomInfoLIZJ.LJJIIZI;
            if (c1817220xHR != null) {
                C1817220xHR.LJ(c1817220xHR, "self_join_room", 0);
            }
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            a.getClass();
            XrRtcMonitorHelper.LJJI(xrRoomInfoLIZJ, (int) LIZ(), ProfileManager.VERSION, str3, null, null, null, 1008);
            InterfaceC1815330xEO interfaceC1815330xEO = xrRoomInfoLIZJ.LJJIJL;
            if (interfaceC1815330xEO != null && (abstractC1817700xIDLIZIZ = interfaceC1815330xEO.LIZIZ("join_rtc")) != null) {
                abstractC1817700xIDLIZIZ.LIZ(0, null);
            }
        }
        Iterator<InterfaceC1823600xRj> it = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJLLLL(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0167  */
    @Override // X.InterfaceC1823600xRj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIL(java.lang.String r27, X.C1822660xQD r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.LLIIL(java.lang.String, X.0xQD):void");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIFFJFJJ(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        if (remoteVideoState != null && C0PHA.LIZJ[remoteVideoState.ordinal()] == 1 && (xrRoomInfo = e) != null && (c1817220xHR = xrRoomInfo.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR, "receive_video_first_packet", 0);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLZ(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
        C1817220xHR c1817220xHR;
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR2;
        if (remoteAudioState != null) {
            int i2 = C0PHA.LIZIZ[remoteAudioState.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 && (xrRoomInfo = e) != null && (c1817220xHR2 = xrRoomInfo.LJJIIZI) != null) {
                    C1817220xHR.LJ(c1817220xHR2, "audio_first_frame_decoded", 0);
                    return;
                }
                return;
            }
            XrRoomInfo xrRoomInfo2 = e;
            if (xrRoomInfo2 == null || (c1817220xHR = xrRoomInfo2.LJJIIZI) == null) {
                return;
            }
            C1817220xHR.LJ(c1817220xHR, "receive_audio_first_packet", 0);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIILZ(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
        XrRoomInfo xrRoomInfo;
        C1817220xHR c1817220xHR;
        C1817220xHR c1817220xHR2;
        if (localVideoStreamState == LocalVideoStreamState.LOCAL_VIDEO_STREAM_STATE_RECORDING) {
            XrRoomInfo xrRoomInfo2 = e;
            if (xrRoomInfo2 != null && (c1817220xHR2 = xrRoomInfo2.LJJIIZI) != null) {
                C1817220xHR.LJ(c1817220xHR2, "capture_video_first_frame", 0);
                return;
            }
            return;
        }
        if (localVideoStreamState != LocalVideoStreamState.LOCAL_VIDEO_STREAM_STATE_ENCODING || (xrRoomInfo = e) == null || (c1817220xHR = xrRoomInfo.LJJIIZI) == null) {
            return;
        }
        C1817220xHR.LJ(c1817220xHR, "encode_video_first_frame", 0);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIL(Boolean bool, Integer num, String str) {
        C1817220xHR c1817220xHR;
        C1817220xHR c1817220xHR2;
        if (str != null && !Intrinsics.areEqual(str, String.valueOf(XrUserManager.LIZJ()))) {
            int iValue = SubscribeState.SUBSCRIBED.value();
            if (num != null && num.intValue() == iValue) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    XrRoomInfo xrRoomInfo = e;
                    if (xrRoomInfo != null && (c1817220xHR2 = xrRoomInfo.LJJIIZI) != null) {
                        C1817220xHR.LJ(c1817220xHR2, "subscribe_audio", 0);
                        return;
                    }
                    return;
                }
                XrRoomInfo xrRoomInfo2 = e;
                if (xrRoomInfo2 == null || (c1817220xHR = xrRoomInfo2.LJJIIZI) == null) {
                    return;
                }
                C1817220xHR.LJ(c1817220xHR, "subscribe_video", 0);
            }
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLL(String uid, C1822660xQD coreUser, String str) {
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo;
        XrRoomInfo xrRoomInfo2;
        ServerRoom serverRoom;
        String roomId;
        C1817220xHR c1817220xHR;
        XrEvnModel xrEvnModel2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(coreUser, "coreUser");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" # onUserJoined, name = ");
        sb.append(uid);
        sb.append(", texture = ");
        sb.append(coreUser.LIZIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str2, StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo3 = e;
        if (xrRoomInfo3 != null && (xrEvnModel2 = xrRoomInfo3.LJI) != null) {
            xrEvnModel2.setMemberCount(xrEvnModel2.getMemberCount() + 1);
        }
        if (!Intrinsics.areEqual(uid, String.valueOf(XrUserManager.LIZJ()))) {
            w.add(uid);
            XrRoomInfo xrRoomInfo4 = e;
            if (xrRoomInfo4 != null && (c1817220xHR = xrRoomInfo4.LJJIIZI) != null) {
                C1817220xHR.LJ(c1817220xHR, "peer_join_room", 0);
            }
            XrRoomInfo xrRoomInfo5 = e;
            if (xrRoomInfo5 != null && (xrEvnModel = xrRoomInfo5.LJI) != null && xrEvnModel.getHasClickAccept() && (xrRoomInfo = e) != null && !xrRoomInfo.LJJIIZ() && (xrRoomInfo2 = e) != null && (serverRoom = xrRoomInfo2.LIZJ) != null && (roomId = serverRoom.getRoomId()) != null) {
                XrSyncInfoCenter.LIZJ(roomId, ActionType.ACTION_CALLEE_ACCEPT, true);
            }
        }
        CopyOnWriteArrayList<InterfaceC1823600xRj> copyOnWriteArrayList = f;
        if (copyOnWriteArrayList.isEmpty()) {
            C1818280xJ9.LIZLLL(uid, coreUser);
            return;
        }
        Iterator<InterfaceC1823600xRj> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJLL(uid, coreUser, str);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFZ(String str, VideoDeviceType videoDeviceType, int i2, int i3) {
        C1817220xHR c1817220xHR;
        C1817220xHR c1817220xHR2;
        int i4 = 0;
        if (videoDeviceType == VideoDeviceType.VIDEO_DEVICE_TYPE_RENDER_DEVICE) {
            XrRoomInfo xrRoomInfo = e;
            if (xrRoomInfo != null && (c1817220xHR2 = xrRoomInfo.LJJIIZI) != null) {
                C1817220xHR.LJ(c1817220xHR2, "start_video_render_device", 0);
                return;
            }
            return;
        }
        if (videoDeviceType != VideoDeviceType.VIDEO_DEVICE_TYPE_CAPTURE_DEVICE) {
            return;
        }
        if (i2 != 1 && i2 == 2) {
            i4 = 1;
        }
        XrRoomInfo xrRoomInfo2 = e;
        if (xrRoomInfo2 == null || (c1817220xHR = xrRoomInfo2.LJJIIZI) == null) {
            return;
        }
        C1817220xHR.LJ(c1817220xHR, "start_video_capture_device", i4);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIZ(int i2, int i3, String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<InterfaceC1823600xRj> it = f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LLIIZ(i2, i3, name, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    @Override // X.InterfaceC1823600xRj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLI(java.lang.String r26, X.C1822660xQD r27, com.ss.bytertc.engine.data.RemoteStreamKey r28, com.ss.bytertc.engine.data.VideoFrameInfo r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.LJLLI(java.lang.String, X.0xQD, com.ss.bytertc.engine.data.RemoteStreamKey, com.ss.bytertc.engine.data.VideoFrameInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0259 A[LOOP:0: B:115:0x0253->B:117:0x0259, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b A[Catch: JSONException -> 0x0178, TryCatch #0 {JSONException -> 0x0178, blocks: (B:63:0x013f, B:65:0x014b, B:67:0x0152, B:68:0x0157, B:70:0x0167, B:71:0x016c, B:73:0x0172, B:62:0x013a), top: B:119:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0152 A[Catch: JSONException -> 0x0178, TryCatch #0 {JSONException -> 0x0178, blocks: (B:63:0x013f, B:65:0x014b, B:67:0x0152, B:68:0x0157, B:70:0x0167, B:71:0x016c, B:73:0x0172, B:62:0x013a), top: B:119:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0167 A[Catch: JSONException -> 0x0178, TryCatch #0 {JSONException -> 0x0178, blocks: (B:63:0x013f, B:65:0x014b, B:67:0x0152, B:68:0x0157, B:70:0x0167, B:71:0x016c, B:73:0x0172, B:62:0x013a), top: B:119:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172 A[Catch: JSONException -> 0x0178, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0178, blocks: (B:63:0x013f, B:65:0x014b, B:67:0x0152, B:68:0x0157, B:70:0x0167, B:71:0x016c, B:73:0x0172, B:62:0x013a), top: B:119:0x013a }] */
    @Override // X.InterfaceC1823600xRj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILL(int r20, int r21, long r22, java.lang.String r24, java.lang.Object... r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.LLILL(int, int, long, java.lang.String, java.lang.Object[]):void");
    }
}
