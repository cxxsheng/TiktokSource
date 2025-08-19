package com.bytedance.android.xr.business.manager.ring;

import X.AbstractC1814990xDq;
import X.AbstractC1818560xJb;
import X.C1774790wB0;
import X.C1811240x7n;
import X.C1811500x8D;
import X.C1812830xAM;
import X.C1814380xCr;
import X.C1814420xCv;
import X.C1814700xDN;
import X.C1816900xGv;
import X.C1816960xH1;
import X.C1817060xHB;
import X.C1817110xHG;
import X.C1817510xHu;
import X.C1817910xIY;
import X.C1817930xIa;
import X.C1818090xIq;
import X.C1818670xJm;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.InterfaceC1813980xCD;
import X.InterfaceC1815360xER;
import X.InterfaceC1817160xHL;
import X.InterfaceC1818540xJZ;
import X.InterfaceC1819490xL6;
import X.InterfaceC1819890xLk;
import X.InterfaceC1821030xNa;
import X.InterfaceC438830H2o;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.ab.XrAbnormalTerminalOptExp;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.entrance.XrtcLaunchHelper;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.incoming.RtcRingingStatusManager;
import com.bytedance.android.xr.business.incoming.XrtcRingManagerProxy;
import com.bytedance.android.xr.business.manager.ring.XrBaseRingManager;
import com.bytedance.android.xr.business.manager.xr.JoinRoomStatus;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.pull.ScreenLockUtils;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.common.phone.TelephonyStatusMonitor;
import com.bytedance.android.xr.common.phone.TelephonyStatusMonitor$removeTelephonyStatusListener$1;
import com.bytedance.android.xr.fusion.business.InteractState;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.XrViewUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xr.xrsdk_api.model.StopRingReason;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrPushOnCallEnableExpr;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrPushRingingEnableExpr;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService;
import com.bytedance.android.xrsdk.api.host.IXrtcHostService;
import com.bytedance.android.xrsdk.api.host.XrEnvChangedCallBack;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS101S1300000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS60S0210000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class XrBaseRingManager {
    public volatile boolean LIZIZ;
    public Runnable LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public XrRoomInfo LJFF;
    public boolean LJI;
    public final RtcRingingStatusManager LJIIIIZZ;
    public AbstractC1818560xJb LJIIIZ;
    public InterfaceC438830H2o LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final C1814380xCr LJIILIIL;
    public final C1814700xDN LJIILJJIL;
    public final C1818090xIq LJIILL;
    public final C1817930xIa LJIILLIIL;
    public final C1812830xAM LJIIZILJ;
    public RemindMode LIZ = RemindMode.UNKNOWN;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(92));

    public abstract void LIZ(boolean z, RingEndReason ringEndReason, String str);

    public abstract boolean LJFF();

    public abstract void LJIIIIZZ(Context context, int i, C1811500x8D c1811500x8D, Intent intent, Function0<Unit> function0);

    public abstract boolean LJIILIIL(Context context, C1811500x8D c1811500x8D, Intent intent, XrBaseRingManager$onRinging$shouldContinue$1 xrBaseRingManager$onRinging$shouldContinue$1);

    public abstract void LJIILJJIL(boolean z, boolean z2);

    static {
        new Object() { // from class: X.0xK1
        };
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RemindMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RemindMode[] $VALUES;
        public static final RemindMode FULLSCREEN;
        public static final RemindMode IN_APP_PUSH;
        public static final RemindMode NOTIFICATION;
        public static final RemindMode UNKNOWN;

        public static EnumEntries<RemindMode> getEntries() {
            return $ENTRIES;
        }

        public static RemindMode[] values() {
            return (RemindMode[]) $VALUES.clone();
        }

        static {
            RemindMode remindMode = new RemindMode("IN_APP_PUSH", 0);
            IN_APP_PUSH = remindMode;
            RemindMode remindMode2 = new RemindMode("NOTIFICATION", 1);
            NOTIFICATION = remindMode2;
            RemindMode remindMode3 = new RemindMode("FULLSCREEN", 2);
            FULLSCREEN = remindMode3;
            RemindMode remindMode4 = new RemindMode("UNKNOWN", 3);
            UNKNOWN = remindMode4;
            RemindMode[] remindModeArr = {remindMode, remindMode2, remindMode3, remindMode4};
            $VALUES = remindModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(remindModeArr);
        }

        public static RemindMode valueOf(String str) {
            return (RemindMode) Enum.valueOf(RemindMode.class, str);
        }

        public RemindMode(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RingEndReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RingEndReason[] $VALUES;
        public static final RingEndReason CANCEL;
        public static final RingEndReason OCCUPIED;
        public static final RingEndReason PROCESS_FAILED;
        public static final RingEndReason REFUSE;
        public static final RingEndReason STOPRING;
        public static final RingEndReason TIMEOUT;

        public static EnumEntries<RingEndReason> getEntries() {
            return $ENTRIES;
        }

        public static RingEndReason[] values() {
            return (RingEndReason[]) $VALUES.clone();
        }

        static {
            RingEndReason ringEndReason = new RingEndReason("TIMEOUT", 0);
            TIMEOUT = ringEndReason;
            RingEndReason ringEndReason2 = new RingEndReason("CANCEL", 1);
            CANCEL = ringEndReason2;
            RingEndReason ringEndReason3 = new RingEndReason("STOPRING", 2);
            STOPRING = ringEndReason3;
            RingEndReason ringEndReason4 = new RingEndReason("PROCESS_FAILED", 3);
            PROCESS_FAILED = ringEndReason4;
            RingEndReason ringEndReason5 = new RingEndReason("REFUSE", 4);
            REFUSE = ringEndReason5;
            RingEndReason ringEndReason6 = new RingEndReason("OCCUPIED", 5);
            OCCUPIED = ringEndReason6;
            RingEndReason[] ringEndReasonArr = {ringEndReason, ringEndReason2, ringEndReason3, ringEndReason4, ringEndReason5, ringEndReason6};
            $VALUES = ringEndReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(ringEndReasonArr);
        }

        public static RingEndReason valueOf(String str) {
            return (RingEndReason) Enum.valueOf(RingEndReason.class, str);
        }

        public RingEndReason(String str, int i) {
        }
    }

    public final boolean LIZIZ() {
        EBizInfo eBizInfoLJFF;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        XrRoomInfo xrRoomInfo = this.LJFF;
        String external_h5_url = null;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null) {
            eBizInfoLJFF = roomMetaData.LJFF();
        } else {
            eBizInfoLJFF = null;
        }
        if (eBizInfoLJFF == null || !eBizInfoLJFF.is_external_h5_call()) {
            return false;
        }
        Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
        LIZ(true, RingEndReason.REFUSE, "382");
        if (eBizInfoLJFF != null) {
            external_h5_url = eBizInfoLJFF.getExternal_h5_url();
        }
        C1774790wB0.LIZ(contextSecurity, external_h5_url);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0xCr] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0xDN] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0xIq] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0xIa] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0xAM] */
    public XrBaseRingManager() {
        RtcRingingStatusManager rtcRingingStatusManager = new RtcRingingStatusManager();
        this.LJIIIIZZ = rtcRingingStatusManager;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy((XrBaseRingManager$mTelephonyStatusMonitor$2) new Function0<TelephonyStatusMonitor>() { // from class: com.bytedance.android.xr.business.manager.ring.XrBaseRingManager$mTelephonyStatusMonitor$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TelephonyStatusMonitor invoke() {
                return new TelephonyStatusMonitor(XQContext.INSTANCE.getContextSecurity());
            }
        });
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 56));
        rtcRingingStatusManager.LIZIZ = new InterfaceC1818540xJZ() { // from class: X.0xJH
            @Override // X.InterfaceC1818540xJZ
            public final void LIZ(ServerRoom serverRoom) {
                if (serverRoom != null) {
                    XrBaseRingManager xrBaseRingManager = this.LIZ;
                    xrBaseRingManager.getClass();
                    xrBaseRingManager.LIZ(true, XrBaseRingManager.RingEndReason.TIMEOUT, "100");
                }
            }
        };
        this.LJIILIIL = new InterfaceC1813980xCD() { // from class: X.0xCr
            @Override // X.InterfaceC1813980xCD
            public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                String callId;
                ServerRoom serverRoom;
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrRoomInfo xrRoomInfo = this.a.LJFF;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                    callId = serverRoom.getCallId();
                } else {
                    callId = null;
                }
                String strValueOf = String.valueOf(callId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStateChanged, key = ");
                sb.append(toState);
                sb.append(", extras=");
                sb.append(obj);
                xrRtcLogger.LIZIZ(strValueOf, "XrBaseRingManager", StringBuilderCache.release(sb));
                if (this.a.LIZLLL) {
                    RoomState.Companion.getClass();
                    if (C1814930xDk.LIZ(toState) && !XrHostInquireUtils.LIZJ()) {
                        C1824720xTX<InterfaceC1814370xCq> c1824720xTX = C1814360xCp.LIZ;
                        C1814360xCp.LJFF(this.a.LJFF, toState, obj);
                        this.a.LJIILJJIL(true, true);
                    }
                }
            }

            @Override // X.InterfaceC1813980xCD
            public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
                C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
            }
        };
        this.LJIILJJIL = new InterfaceC1821030xNa() { // from class: X.0xDN
            @Override // X.InterfaceC1821030xNa
            public final void onIdle() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrBaseRingManager", "telephone onIdle.", 1);
            }

            @Override // X.InterfaceC1821030xNa
            public final void LIZIZ() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrBaseRingManager", "telephone onPhoneCall.", 1);
                this.a.LJ();
            }

            @Override // X.InterfaceC1821030xNa
            public final void LIZ() {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("telephone onReceive. ");
                sb.append(XrPushOnCallEnableExpr.LIZ());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBaseRingManager", StringBuilderCache.release(sb), 1);
                if (!XrPushOnCallEnableExpr.LIZ()) {
                    this.a.LJ();
                }
            }
        };
        this.LJIILL = new XrEnvChangedCallBack() { // from class: X.0xIq
            @Override // com.bytedance.android.xrsdk.api.host.XrEnvChangedCallBack
            public final void LIZ(int i, boolean z) {
                XrRoomInfo xrRoomInfo;
                AbstractC1814990xDq abstractC1814990xDq;
                if (i == XrEnvChangedCallBack.XrEnvType.TEEN_MODE.getValue() && z && (xrRoomInfo = this.LIZ.LJFF) != null && xrRoomInfo.LJJI()) {
                    C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "383", "teen_mode", 3);
                    XrRoomInfo xrRoomInfo2 = this.LIZ.LJFF;
                    if (xrRoomInfo2 != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null) {
                        abstractC1814990xDq.LIZIZ(c1814420xCv);
                    }
                }
            }
        };
        this.LJIILLIIL = new InterfaceC1819890xLk() { // from class: X.0xIa
            @Override // X.InterfaceC1819890xLk
            public final void LIZIZ() {
                this.LIZ.LJIIIZ();
            }

            @Override // X.InterfaceC1819890xLk
            public final void LIZLLL() {
                XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
                XrRoomInfo xrRoomInfo = this.LIZ.LJFF;
                if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
                    xrCollectDeviceManagerLJIIIZ.LJIIIZ(1, "onSlideUp", false);
                }
                XrRoomInfo xrRoomInfo2 = this.LIZ.LJFF;
                if (xrRoomInfo2 != null) {
                    XrtcLaunchHelper.LIZJ(xrRoomInfo2, new Intent(), false, false, "onSlideUp");
                }
            }

            @Override // X.InterfaceC1819890xLk
            public final void LIZ(final Object obj, final Intent intent) {
                final String roomId;
                ServerRoom serverRoom;
                if (intent != null) {
                    intent.getBooleanExtra("is_push_on_call", false);
                }
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                XrRoomInfo xrRoomInfo = this.LIZ.LJFF;
                String roomId2 = null;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                if (xrRoomInfoLIZJ != null) {
                    ServerRoom serverRoom2 = xrRoomInfoLIZJ.LIZJ;
                    if (serverRoom2 != null) {
                        roomId2 = serverRoom2.getRoomId();
                    }
                    if (!Intrinsics.areEqual(roomId, roomId2) && xrRoomInfoLIZJ.LJJI()) {
                        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                        final XrBaseRingManager xrBaseRingManager = this.LIZ;
                        InterfaceC1819490xL6 interfaceC1819490xL62 = new InterfaceC1819490xL6() { // from class: com.bytedance.android.xr.business.manager.ring.XrBaseRingManager$incomingWidgetCallback$1$onAccept$1
                            @Override // X.InterfaceC1819490xL6
                            public final void onEnd() {
                                C1822620xQ9.LJFF(100L, new ALambdaS101S1300000_36(roomId, xrBaseRingManager, intent, obj, 0));
                                InterfaceC1819490xL6 interfaceC1819490xL63 = XrHostUtils.LIZ;
                                XrHostUtils.LJI = false;
                                XrHostUtils.LJII = false;
                                XrHostUtils.LIZ = null;
                            }
                        };
                        XrHostUtils.LJI = false;
                        XrHostUtils.LJII = false;
                        XrHostUtils.LIZ = interfaceC1819490xL62;
                        xrRoomInfoLIZJ.LJI.setDelayFinishActivity(false);
                        C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "212", "another_voip_accept", 3);
                        AbstractC1814990xDq abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ;
                        if (abstractC1814990xDq != null) {
                            abstractC1814990xDq.LIZIZ(c1814420xCv);
                            return;
                        }
                        return;
                    }
                }
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                C1817510xHu.LJII(C1817110xHG.LIZJ(roomId));
                this.LIZ.LJI(obj, intent);
            }

            @Override // X.InterfaceC1819890xLk
            public final void LIZJ(final Object obj, final Intent intent) {
                boolean booleanExtra;
                final String roomId;
                ServerRoom serverRoom;
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("is_push_on_call", false);
                } else {
                    booleanExtra = false;
                }
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                XrRoomInfo xrRoomInfo = this.LIZ.LJFF;
                String roomId2 = null;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                if (booleanExtra && xrRoomInfoLIZJ != null) {
                    ServerRoom serverRoom2 = xrRoomInfoLIZJ.LIZJ;
                    if (serverRoom2 != null) {
                        roomId2 = serverRoom2.getRoomId();
                    }
                    if (!Intrinsics.areEqual(roomId, roomId2)) {
                        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                        final XrBaseRingManager xrBaseRingManager = this.LIZ;
                        InterfaceC1819490xL6 interfaceC1819490xL62 = new InterfaceC1819490xL6() { // from class: com.bytedance.android.xr.business.manager.ring.XrBaseRingManager$incomingWidgetCallback$1$onClickPush$1
                            @Override // X.InterfaceC1819490xL6
                            public final void onEnd() {
                                C1817510xHu c1817510xHu2 = C1817510xHu.LIZ;
                                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                                C1817510xHu.LJII(C1817110xHG.LIZJ(roomId));
                                C1822620xQ9.LJFF(100L, new ALambdaS310S0300000_36(xrBaseRingManager, intent, obj, 3));
                                InterfaceC1819490xL6 interfaceC1819490xL63 = XrHostUtils.LIZ;
                                XrHostUtils.LJI = false;
                                XrHostUtils.LJII = false;
                                XrHostUtils.LIZ = null;
                            }
                        };
                        XrHostUtils.LJI = false;
                        XrHostUtils.LJII = false;
                        XrHostUtils.LIZ = interfaceC1819490xL62;
                        XrEvnModel xrEvnModel = xrRoomInfoLIZJ.LJI;
                        if (xrEvnModel != null) {
                            xrEvnModel.setDelayFinishActivity(false);
                        }
                        C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "200", "another_voip_accept_2", 3);
                        AbstractC1814990xDq abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ;
                        if (abstractC1814990xDq != null) {
                            abstractC1814990xDq.LIZIZ(c1814420xCv);
                            return;
                        }
                        return;
                    }
                }
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                C1817510xHu.LJII(C1817110xHG.LIZJ(roomId));
                this.LIZ.LJII(obj, intent);
            }
        };
        this.LJIIZILJ = new InterfaceC1817160xHL() { // from class: X.0xAM
            @Override // X.InterfaceC1817160xHL
            public final void LIZIZ(long j) {
            }

            @Override // X.InterfaceC1817160xHL
            public final void LIZ(long j) {
                ServerRoom serverRoom;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopRing ");
                sb.append(j);
                String strRelease = StringBuilderCache.release(sb);
                String roomId = null;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBaseRingManager", strRelease, 1);
                XrRoomInfo xrRoomInfo = this.LIZ.LJFF;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                    roomId = serverRoom.getRoomId();
                }
                if (Intrinsics.areEqual(roomId, String.valueOf(j))) {
                    XrFeedShareSceneManager.a.getClass();
                    if (!XrFeedShareSceneManager.LJIILLIIL()) {
                        this.LIZ.LIZ(false, XrBaseRingManager.RingEndReason.CANCEL, "201");
                    }
                }
            }

            @Override // X.InterfaceC1817160xHL
            public final void LIZLLL(long j, String text) {
                ServerRoom serverRoom;
                String callId;
                Intrinsics.checkNotNullParameter(text, "text");
                XrRoomInfo xrRoomInfo = this.LIZ.LJFF;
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
                XrRoomInfo xrRoomInfo = this.LIZ.LJFF;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (callId = serverRoom.getCallId()) != null && Long.parseLong(callId) == j) {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stopRing ");
                    sb.append(j);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBaseRingManager", StringBuilderCache.release(sb), 1);
                    if (i == StopRingReason.USER_LEAVE_ROOM.getValue()) {
                        str = "201";
                    } else {
                        str = "202";
                    }
                    this.LIZ.LIZ(false, XrBaseRingManager.RingEndReason.STOPRING, str);
                }
            }
        };
    }

    public final void LJ() {
        RoomRole roomRole;
        RoomState roomState;
        AbstractC1814990xDq abstractC1814990xDq;
        if (XrAbnormalTerminalOptExp.LIZ()) {
            return;
        }
        XrRoomInfo xrRoomInfo = this.LJFF;
        RoomState roomState2 = null;
        if (xrRoomInfo != null) {
            roomRole = xrRoomInfo.LIZ;
        } else {
            roomRole = null;
        }
        if (roomRole == RoomRole.CALLEE) {
            if (xrRoomInfo != null) {
                roomState = xrRoomInfo.LJJIL;
            } else {
                roomState = null;
            }
            if (roomState != RoomState.CALLING) {
                if (xrRoomInfo != null) {
                    roomState2 = xrRoomInfo.LJJIL;
                }
                if (roomState2 != RoomState.RINGING) {
                    return;
                }
            }
            C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "303", "on_phone_call", 3);
            XrRoomInfo xrRoomInfo2 = this.LJFF;
            if (xrRoomInfo2 != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null) {
                abstractC1814990xDq.LIZIZ(c1814420xCv);
            }
        }
    }

    public void LJIIIZ() {
        String roomId;
        Integer callType;
        String source;
        ServerRoom serverRoom;
        RoomState roomState;
        ServerRoom serverRoom2;
        C1816900xGv roomMetaData;
        BizInfo bizInfoLIZJ;
        ItemSharingParam item_sharing;
        Integer version;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom3;
        ServerRoom serverRoom4;
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrRoomInfo xrRoomInfo = this.LJFF;
        String value = null;
        if (xrRoomInfo != null && (serverRoom4 = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom4.getRoomId();
        } else {
            roomId = null;
        }
        XrRoomInfo xrRoomInfo2 = this.LJFF;
        if (xrRoomInfo2 != null && (serverRoom3 = xrRoomInfo2.LIZJ) != null) {
            callType = serverRoom3.getCallType();
        } else {
            callType = null;
        }
        String strLJI = XrRtcMonitorHelper.LJI(callType);
        XrRoomInfo xrRoomInfo3 = this.LJFF;
        if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null) {
            source = xrEvnModel.getSource();
        } else {
            source = null;
        }
        XrRoomInfo xrRoomInfo4 = this.LJFF;
        if (xrRoomInfo4 != null) {
            serverRoom = xrRoomInfo4.LIZJ;
        } else {
            serverRoom = null;
        }
        String strLJII = XrRtcMonitorHelper.LJII(serverRoom);
        XrRoomInfo xrRoomInfo5 = this.LJFF;
        int i = 0;
        if (xrRoomInfo5 != null && (serverRoom2 = xrRoomInfo5.LIZJ) != null && (roomMetaData = serverRoom2.getRoomMetaData()) != null && (bizInfoLIZJ = roomMetaData.LIZJ()) != null && (item_sharing = bizInfoLIZJ.getItem_sharing()) != null && (version = item_sharing.getVersion()) != null && version.intValue() > 0) {
            i = 1;
        }
        Integer numValueOf = Integer.valueOf(i);
        XrRoomInfo xrRoomInfo6 = this.LJFF;
        if (xrRoomInfo6 != null && (roomState = xrRoomInfo6.LJJIL) != null) {
            value = roomState.getValue();
        }
        XrRtcMonitorHelper.LJIJJLI(roomId, strLJI, source, strLJII, numValueOf, value, "app_top_banner", 2);
    }

    public final void LJIILLIIL() {
        IXrAppEnvApi iXrAppEnvApiLIZ;
        XrRoomInfo xrRoomInfo = this.LJFF;
        if (xrRoomInfo == null) {
            return;
        }
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore == null) {
            return;
        }
        JoinRoomStatus joinRoomStatus = XRLiveCoreController.f7367m;
        if ((joinRoomStatus == JoinRoomStatus.JOINING || joinRoomStatus == JoinRoomStatus.JOINED) && (iXrAppEnvApiLIZ = XrAppEnvImpl.LIZ()) != null && iXrAppEnvApiLIZ.LJIILIIL(XQContextImpl.LJIIIIZZ().getCurrentActivity(), RtcConfig.LJI) && xrRoomInfo.LJIIIZ().LJ()) {
            iXRLiveCore.startAudioCapture();
            xrRoomInfo.LJI.setHasEnableLocalAudioOpened(true);
        }
    }

    public void LIZLLL(long j) {
        this.LIZLLL = false;
        this.LJ = false;
    }

    public final void LJIIL(RemindMode remindMode) {
        Intrinsics.checkNotNullParameter(remindMode, "<set-?>");
        this.LIZ = remindMode;
    }

    public final void LIZJ(String str) {
        String callId;
        ServerRoom serverRoom;
        if (str != null) {
            XrRoomInfo xrRoomInfo = this.LJFF;
            if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                callId = serverRoom.getCallId();
            } else {
                callId = null;
            }
            if (Intrinsics.areEqual(str, callId) && this.LIZLLL) {
                LJIILJJIL(false, !XrClearInnerPush.LIZJ);
            }
        }
    }

    public final void LJIIJJI(boolean z) {
        ServerRoom serverRoom;
        String roomId;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrEvnModel xrEvnModel;
        AtomicBoolean atomicBooleanIsNotificationShow;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset, isEnd = ");
        sb.append(z);
        sb.append("，needReleaseEngine=");
        sb.append(this.LJI);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBaseRingManager", StringBuilderCache.release(sb), 1);
        this.LIZLLL = false;
        this.LIZIZ = false;
        this.LJ = false;
        XrRoomInfo xrRoomInfo = this.LJFF;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (atomicBooleanIsNotificationShow = xrEvnModel.isNotificationShow()) != null) {
            atomicBooleanIsNotificationShow.set(false);
        }
        XrRoomInfo xrRoomInfo2 = this.LJFF;
        if (xrRoomInfo2 != null) {
            xrRoomInfo2.LJJJJJ(this.LJIILIIL);
        }
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.LJJIJIL(null);
        XrRoomInfo xrRoomInfo3 = this.LJFF;
        if (xrRoomInfo3 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo3.LJIJJLI()) != null) {
            xrGameSceneManagerLJIJJLI.LJI = null;
        }
        Lazy<XrtcRingManagerProxy> lazy = XrtcRingManagerProxy.LIZJ;
        XrtcRingManagerProxy xrtcRingManagerProxyLIZ = C1811240x7n.LIZ();
        boolean zLJFF = LJFF();
        XrRoomInfo xrRoomInfo4 = this.LJFF;
        if (xrRoomInfo4 != null && (serverRoom = xrRoomInfo4.LIZJ) != null && (roomId = serverRoom.getRoomId()) != null) {
            if (zLJFF) {
                xrtcRingManagerProxyLIZ.LIZ.remove(roomId);
            } else {
                xrtcRingManagerProxyLIZ.LIZIZ.remove(roomId);
            }
        } else {
            xrtcRingManagerProxyLIZ.getClass();
        }
        this.LJFF = null;
        ScreenLockUtils.LIZ.LIZJ();
        C1818670xJm.LIZJ(this.LJIIIZ);
        C1817060xHB c1817060xHB = C1817060xHB.LIZ;
        C1812830xAM listener = this.LJIIZILJ;
        c1817060xHB.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1817060xHB.LIZJ.remove(listener);
        this.LJIIIIZZ.LIZ(RtcRingingStatusManager.Status.IDLE);
        XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
        xRLiveCoreController.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.unregisterLiveCoreListener((C1817910xIY) this.LJIIL.getValue());
        }
        if (z && this.LJI) {
            XrViewUtils.LIZIZ = null;
            xRLiveCoreController.LJIIJ();
            this.LJI = false;
        }
        TelephonyStatusMonitor telephonyStatusMonitor = (TelephonyStatusMonitor) this.LJIIJJI.getValue();
        C1814700xDN listener2 = this.LJIILJJIL;
        telephonyStatusMonitor.getClass();
        Intrinsics.checkNotNullParameter(listener2, "listener");
        C1822620xQ9.LIZLLL(new TelephonyStatusMonitor$removeTelephonyStatusListener$1(telephonyStatusMonitor, listener2));
        if (z) {
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            Object value = XrHostUtils.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((IXrtcHostInquireService) value).LJ(null);
        }
    }

    public void LJII(Object obj, Intent intent) {
        String roomId;
        Integer callType;
        String source;
        ServerRoom serverRoom;
        RoomState roomState;
        ServerRoom serverRoom2;
        C1816900xGv roomMetaData;
        BizInfo bizInfoLIZJ;
        ItemSharingParam item_sharing;
        Integer version;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom3;
        ServerRoom serverRoom4;
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrRoomInfo xrRoomInfo = this.LJFF;
        String value = null;
        if (xrRoomInfo != null && (serverRoom4 = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom4.getRoomId();
        } else {
            roomId = null;
        }
        XrRoomInfo xrRoomInfo2 = this.LJFF;
        if (xrRoomInfo2 != null && (serverRoom3 = xrRoomInfo2.LIZJ) != null) {
            callType = serverRoom3.getCallType();
        } else {
            callType = null;
        }
        String strLJI = XrRtcMonitorHelper.LJI(callType);
        XrRoomInfo xrRoomInfo3 = this.LJFF;
        if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null) {
            source = xrEvnModel.getSource();
        } else {
            source = null;
        }
        XrRoomInfo xrRoomInfo4 = this.LJFF;
        if (xrRoomInfo4 != null) {
            serverRoom = xrRoomInfo4.LIZJ;
        } else {
            serverRoom = null;
        }
        String strLJII = XrRtcMonitorHelper.LJII(serverRoom);
        XrRoomInfo xrRoomInfo5 = this.LJFF;
        int i = 0;
        if (xrRoomInfo5 != null && (serverRoom2 = xrRoomInfo5.LIZJ) != null && (roomMetaData = serverRoom2.getRoomMetaData()) != null && (bizInfoLIZJ = roomMetaData.LIZJ()) != null && (item_sharing = bizInfoLIZJ.getItem_sharing()) != null && (version = item_sharing.getVersion()) != null && version.intValue() > 0) {
            i = 1;
        }
        Integer numValueOf = Integer.valueOf(i);
        XrRoomInfo xrRoomInfo6 = this.LJFF;
        if (xrRoomInfo6 != null && (roomState = xrRoomInfo6.LJJIL) != null) {
            value = roomState.getValue();
        }
        XrRtcMonitorHelper.LJIJJLI(roomId, strLJI, source, strLJII, numValueOf, value, "app_top_banner", 3);
    }

    public void LJI(Object obj, Intent intent) {
        boolean z;
        String roomId;
        Integer callType;
        String source;
        ServerRoom serverRoom;
        RoomState roomState;
        ServerRoom serverRoom2;
        C1816900xGv roomMetaData;
        BizInfo bizInfoLIZJ;
        ItemSharingParam item_sharing;
        Integer version;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom3;
        ServerRoom serverRoom4;
        ServerRoomParticipant serverRoomParticipantLJIIJ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Map<String, String> extras;
        ServerRoomParticipant serverRoomParticipantLJIIJ2;
        XrEvnModel xrEvnModel2;
        XrRoomInfo xrRoomInfo = this.LJFF;
        if (xrRoomInfo != null && (xrEvnModel2 = xrRoomInfo.LJI) != null) {
            xrEvnModel2.setAcceptShowType("app_top_banner");
        }
        XrRoomInfo xrRoomInfo2 = this.LJFF;
        int i = 0;
        if (xrRoomInfo2 != null && (serverRoomParticipantLJIIJ2 = xrRoomInfo2.LJIIJ()) != null && !serverRoomParticipantLJIIJ2.isCameraOff()) {
            z = true;
        } else {
            z = false;
        }
        XrFeedShareSceneManager.a.getClass();
        String value = null;
        if (XrFeedShareSceneManager.LJIILLIIL() && z) {
            XrRoomInfo xrRoomInfo3 = this.LJFF;
            if (xrRoomInfo3 != null) {
                xrRoomInfo3.LJJJJJL(false);
            }
            XrRoomInfo xrRoomInfo4 = this.LJFF;
            if (xrRoomInfo4 != null) {
                serverRoomParticipantLJIIJ = xrRoomInfo4.LJIIJ();
            } else {
                serverRoomParticipantLJIIJ = null;
            }
            if ((serverRoomParticipantLJIIJ instanceof ServerRoomParticipant) && serverRoomParticipantLJIIJ != null && (extras = serverRoomParticipantLJIIJ.getExtras()) != null) {
                extras.put("camera_off", ProfileManager.VERSION);
            }
            XrRoomInfo xrRoomInfo5 = this.LJFF;
            if (xrRoomInfo5 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo5.LJIIIZ()) != null) {
                xrCollectDeviceManagerLJIIIZ.LJIIIZ(0, "", false);
            }
        }
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrRoomInfo xrRoomInfo6 = this.LJFF;
        if (xrRoomInfo6 != null && (serverRoom4 = xrRoomInfo6.LIZJ) != null) {
            roomId = serverRoom4.getRoomId();
        } else {
            roomId = null;
        }
        XrRoomInfo xrRoomInfo7 = this.LJFF;
        if (xrRoomInfo7 != null && (serverRoom3 = xrRoomInfo7.LIZJ) != null) {
            callType = serverRoom3.getCallType();
        } else {
            callType = null;
        }
        String strLJI = XrRtcMonitorHelper.LJI(callType);
        XrRoomInfo xrRoomInfo8 = this.LJFF;
        if (xrRoomInfo8 != null && (xrEvnModel = xrRoomInfo8.LJI) != null) {
            source = xrEvnModel.getSource();
        } else {
            source = null;
        }
        XrRoomInfo xrRoomInfo9 = this.LJFF;
        if (xrRoomInfo9 != null) {
            serverRoom = xrRoomInfo9.LIZJ;
        } else {
            serverRoom = null;
        }
        String strLJII = XrRtcMonitorHelper.LJII(serverRoom);
        XrRoomInfo xrRoomInfo10 = this.LJFF;
        if (xrRoomInfo10 != null && (serverRoom2 = xrRoomInfo10.LIZJ) != null && (roomMetaData = serverRoom2.getRoomMetaData()) != null && (bizInfoLIZJ = roomMetaData.LIZJ()) != null && (item_sharing = bizInfoLIZJ.getItem_sharing()) != null && (version = item_sharing.getVersion()) != null && version.intValue() > 0) {
            i = 1;
        }
        Integer numValueOf = Integer.valueOf(i);
        XrRoomInfo xrRoomInfo11 = this.LJFF;
        if (xrRoomInfo11 != null && (roomState = xrRoomInfo11.LJJIL) != null) {
            value = roomState.getValue();
        }
        XrRtcMonitorHelper.LJIJJLI(roomId, strLJI, source, strLJII, numValueOf, value, "app_top_banner", 1);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0xER, com.bytedance.android.xr.business.manager.ring.XrBaseRingManager$onRinging$interactStateCallback$1] */
    public final void LJIIJ(final Context context, final C1811500x8D rtcEnterData, final Intent intent) {
        Long lValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ServerRoom serverRoom;
        XrRingToneInfo xrRingToneInfo;
        AbstractC1814990xDq abstractC1814990xDq;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        ServerRoom serverRoom2;
        String callId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcEnterData, "rtcEnterData");
        Intrinsics.checkNotNullParameter(intent, "intent");
        IMLog.i("xr/debug, onRinging");
        XrRoomInfo xrRoomInfo = this.LJFF;
        RingToneInfoData ringToneInfoDataLIZIZ = null;
        if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null && (callId = serverRoom2.getCallId()) != null) {
            lValueOf = Long.valueOf(Long.parseLong(callId));
        } else {
            lValueOf = null;
        }
        if (Intrinsics.areEqual(lValueOf, rtcEnterData.LIZ) && this.LIZLLL) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRing, rtcIntentParam=");
            sb.append(rtcEnterData);
            sb.append(", current isRinging");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBaseRingManager", StringBuilderCache.release(sb), 1);
            IMLog.i("xr/debug, onRinging1");
            return;
        }
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        this.LJFF = C1817110xHG.LIZJ(String.valueOf(rtcEnterData.LIZ));
        boolean zLJIILIIL = LJIILIIL(context, rtcEnterData, intent, new XrBaseRingManager$onRinging$shouldContinue$1(this));
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRing start, check should continue = ");
        sb2.append(zLJIILIIL);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrBaseRingManager", StringBuilderCache.release(sb2), 1);
        if (!zLJIILIIL) {
            IMLog.i("xr/debug, onRinging2");
            return;
        }
        this.LJ = true;
        boolean z5 = false;
        this.LJI = false;
        XrRoomInfo xrRoomInfo2 = this.LJFF;
        if (xrRoomInfo2 != null) {
            xrRoomInfo2.LJJJI(this.LJIILIIL);
        }
        ?? r2 = new InterfaceC1815360xER() { // from class: com.bytedance.android.xr.business.manager.ring.XrBaseRingManager$onRinging$interactStateCallback$1
            @Override // X.InterfaceC1815360xER
            public final void LIZ(int i) {
                XrRoomInfo xrRoomInfo3;
                C1816960xH1 c1816960xH1LJIJ;
                if (i == InteractState.OFF.getValue() && (xrRoomInfo3 = this.LIZ.LJFF) != null && (c1816960xH1LJIJ = xrRoomInfo3.LJIJ()) != null) {
                    C1816960xH1.LIZLLL(c1816960xH1LJIJ, AFLambdaS394S0000000_36.get$arr$(5), 1);
                }
                XrBaseRingManager xrBaseRingManager = this.LIZ;
                xrBaseRingManager.LJIIIIZZ(context, i, rtcEnterData, intent, new ALambdaS867S0100000_36(xrBaseRingManager, 55));
            }
        };
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.LJJIJIL(r2);
        XrRoomInfo xrRoomInfo3 = this.LJFF;
        if (xrRoomInfo3 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo3.LJIJJLI()) != null) {
            xrGameSceneManagerLJIJJLI.LJI = r2;
            if (xrGameSceneManagerLJIJJLI.LIZIZ != null) {
                r2.LIZ(InteractState.EFFECT_GAME.getValue());
            }
        }
        XrRoomInfo xrRoomInfo4 = this.LJFF;
        if (xrRoomInfo4 != null && (abstractC1814990xDq = xrRoomInfo4.LJJIIZ) != null) {
            abstractC1814990xDq.LJIILLIIL(true);
        }
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((IXrtcHostService) value).LJIIIIZZ() && XrSuccessSetting.LIZ().LIZLLL() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!intent.getBooleanExtra("is_push_on_call", false) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onRing, XrPushRingingEnableExpr.isEnable()=");
        if (((Number) XrPushRingingEnableExpr.LIZ.getValue()).intValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb3.append(z3);
        sb3.append(",isPushOnCall=");
        sb3.append(z2);
        sb3.append(", isForeGround=");
        sb3.append(XQContextImpl.LJIIIIZZ().isAppForeground());
        xrRtcLogger2.LJI("XrBaseRingManager", StringBuilderCache.release(sb3));
        XrRoomInfo xrRoomInfo5 = this.LJFF;
        if (xrRoomInfo5 != null && xrRoomInfo5.LJJIJ(Boolean.valueOf(LJFF()))) {
            z4 = true;
        } else {
            z4 = false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onRing: rtcEnterData: ");
        sb4.append(rtcEnterData);
        sb4.append(", RtcLifecycle.enablePrejoinRoom()=");
        sb4.append(z4);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrBaseRingManager", StringBuilderCache.release(sb4), 1);
        RtcRingingStatusManager rtcRingingStatusManager = this.LJIIIIZZ;
        XrRoomInfo xrRoomInfo6 = this.LJFF;
        if (xrRoomInfo6 != null) {
            serverRoom = xrRoomInfo6.LIZJ;
        } else {
            serverRoom = null;
        }
        rtcRingingStatusManager.LIZJ = serverRoom;
        rtcRingingStatusManager.LIZ(RtcRingingStatusManager.Status.INCOMING_NOTIFICATION_RINGING);
        C1817060xHB c1817060xHB = C1817060xHB.LIZ;
        C1812830xAM listener = this.LJIIZILJ;
        c1817060xHB.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1817060xHB.LIZJ.add(listener);
        if (!z2) {
            Lazy lazy = RoomInfoUtils.LIZ;
            XrEnvImpl.LIZ.isBroadcastScene(new ALambdaS60S0210000_36(this, z4, rtcEnterData, 3));
            if (XQContextImpl.LJIIIIZZ().isAppForeground()) {
                Lazy lazy2 = RoomInfoUtils.LIZ;
                if (!RoomInfoUtils.LJFF()) {
                    int i = AVNoticeManager.LIZ;
                    XRLiveCoreController.a.getClass();
                    if (XRLiveCoreController.d == null) {
                        z5 = true;
                    }
                    XrRoomInfo xrRoomInfo7 = this.LJFF;
                    if (xrRoomInfo7 != null && (xrRingToneInfo = xrRoomInfo7.LJII) != null) {
                        ringToneInfoDataLIZIZ = xrRingToneInfo.LIZIZ();
                    }
                    AVNoticeManager.LJI("XrBaseRingManager", true, z5, ringToneInfoDataLIZIZ);
                }
            }
        }
        ((TelephonyStatusMonitor) this.LJIIJJI.getValue()).LIZ(this.LJIILJJIL);
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        C1818090xIq c1818090xIq = this.LJIILL;
        Object value2 = XrHostUtils.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((IXrtcHostInquireService) value2).LJ(c1818090xIq);
    }
}
