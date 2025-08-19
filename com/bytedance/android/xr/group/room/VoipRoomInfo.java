package com.bytedance.android.xr.group.room;

import X.AbstractC1814990xDq;
import X.AbstractC1816710xGc;
import X.C1814420xCv;
import X.C1814930xDk;
import X.C1816600xGR;
import X.C1816900xGv;
import X.C1816930xGy;
import X.C1817260xHV;
import X.C1822560xQ3;
import X.C810710VkQ;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.RoomDataConvertUtils;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.api.model.SimpleRoomInfo;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.VoipRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantExtInfoRequest;
import com.bytedance.android.xr.xrsdk_api.model.SwitchCameraOnStatusRequest;
import com.bytedance.android.xr.xrsdk_api.model.TraceInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.im.infra.utils.IMExtKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class VoipRoomInfo extends XrRoomInfo {
    public SimpleRoomInfo LJJJJLI;

    public VoipRoomInfo() {
        this(null, null, null, null, 15);
    }

    static {
        new Object() { // from class: X.0xFN
        };
    }

    @Override // com.bytedance.android.xr.group.room.XrRoomInfo
    public final boolean LJ() {
        Integer numValueOf;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        BizInfo bizInfoLIZJ;
        C1816900xGv roomMetaData2;
        ServerRoom serverRoom2 = this.LIZJ;
        if (serverRoom2 != null && (roomMetaData2 = serverRoom2.getRoomMetaData()) != null && roomMetaData2.LJIJ()) {
            return true;
        }
        synchronized (new Object() { // from class: X.0xHj
        }) {
            try {
                numValueOf = Integer.valueOf(ConfigCenter.getInstance().getIntValue("xrtc_feed_share_callee_auto_floatwindow", 1, true));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.xrf4", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                numValueOf = 0;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 1 && LJJIFFI() && (serverRoom = this.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (bizInfoLIZJ = roomMetaData.LIZJ()) != null && bizInfoLIZJ.getItem_sharing() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0237 A[Catch: Exception -> 0x0246, TryCatch #2 {Exception -> 0x0246, blocks: (B:98:0x0204, B:100:0x0208, B:101:0x020b, B:104:0x021f, B:106:0x0223, B:109:0x0229, B:110:0x022b, B:112:0x0231, B:114:0x023e, B:113:0x0237), top: B:132:0x0204 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    @Override // com.bytedance.android.xr.group.room.XrRoomInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomInfo.LIZJ():void");
    }

    @Override // com.bytedance.android.xr.group.room.XrRoomInfo
    public final void LJJJJL(boolean z) throws JSONException {
        String roomId;
        String str;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        AbstractC1816710xGc<ResultData<VoipInfoV2>> abstractC1816710xGc = new AbstractC1816710xGc<ResultData<VoipInfoV2>>() { // from class: X.0xEu
            /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
            @Override // X.AbstractC1816710xGc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1816720xGd LIZ() {
                /*
                    r17 = this;
                    X.0xGd r6 = new X.0xGd
                    java.lang.String r7 = "ext_info_mic"
                    kotlin.Lazy r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ()
                    r5 = 0
                    if (r0 == 0) goto L63
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L63
                    java.lang.String r0 = r0.getCallId()
                    if (r0 == 0) goto L63
                    long r0 = java.lang.Long.parseLong(r0)
                    java.lang.Long r8 = java.lang.Long.valueOf(r0)
                L1f:
                    r0 = r17
                    long r9 = r3
                    com.bytedance.android.xr.business.event.XrRtcMonitorHelper r0 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ()
                    if (r0 == 0) goto L61
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L61
                    java.lang.Long r0 = r0.getFromImUid()
                    long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
                    if (r0 == 0) goto L61
                    long r1 = r0.longValue()
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 != 0) goto L61
                    r0 = 1
                L42:
                    java.lang.String r11 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIIIZZ(r0)
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ()
                    if (r0 == 0) goto L54
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L54
                    java.lang.Integer r5 = r0.getCallType()
                L54:
                    java.lang.String r13 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r5)
                    r12 = 0
                    r16 = 208(0xd0, float:2.91E-43)
                    r14 = r12
                    r15 = r12
                    r6.<init>(r7, r8, r9, r11, r12, r13, r14, r15, r16)
                    return r6
                L61:
                    r0 = 0
                    goto L42
                L63:
                    r8 = r5
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1815650xEu.LIZ():X.0xGd");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                boolean z2 = false;
                super(z2, z2, 6);
            }

            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateLocalMicState reportParticipantExtInfo, onError, ");
                sb.append(errorData);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb), 3);
            }

            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj, List list) throws JSONException {
                VoipInfoV2 voipInfoV2;
                Call call_info;
                Individual individual;
                BizInfo bizInfoLIZJ;
                C1816900xGv roomMetaData;
                ResultData resultData = (ResultData) obj;
                super.onSuccess(resultData, list);
                if (!XrClearInnerPush.LIZJ) {
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, null, "updateLocalMicState onSuccess", 3);
                    if (resultData != null && (voipInfoV2 = (VoipInfoV2) resultData.getData()) != null && (call_info = voipInfoV2.getCall_info()) != null) {
                        VoipRoomInfo voipRoomInfo = this;
                        ServerRoom serverRoom = voipRoomInfo.LIZJ;
                        if (serverRoom != null) {
                            individual = serverRoom.getIndividual();
                        } else {
                            individual = null;
                        }
                        ServerRoom serverRoom2 = voipRoomInfo.LIZJ;
                        if (serverRoom2 != null && (roomMetaData = serverRoom2.getRoomMetaData()) != null) {
                            bizInfoLIZJ = roomMetaData.LIZJ();
                        } else {
                            bizInfoLIZJ = null;
                        }
                        voipRoomInfo.LJJJJLI(RoomDataConvertUtils.LIZLLL(new VoipInfoV2(call_info, individual, bizInfoLIZJ, null, null, null, null, null)), RoomUpdateReason.HTTP, null);
                    }
                }
            }
        };
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null && (roomId = serverRoom.getRoomId()) != null) {
            long jLIZ = C810710VkQ.LIZ(roomId);
            JSONObject jSONObject = new JSONObject();
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("p:mic_status", str);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C1816600xGR.LIZLLL(new ParticipantExtInfoRequest(jLIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), abstractC1816710xGc);
        }
    }

    @Override // com.bytedance.android.xr.group.room.XrRoomInfo
    public final void LJJJJJL(boolean z) throws NumberFormatException {
        long j;
        String callId;
        super.LJJJJJL(z);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1816710xGc<ResultData<VoipInfoV2>> abstractC1816710xGc = new AbstractC1816710xGc<ResultData<VoipInfoV2>>() { // from class: X.0xEw
            /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
            @Override // X.AbstractC1816710xGc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1816720xGd LIZ() {
                /*
                    r15 = this;
                    com.bytedance.android.xr.group.room.VoipRoomInfo r0 = r5
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    r5 = 0
                    if (r0 == 0) goto L5a
                    java.lang.String r0 = r0.getCallId()
                    if (r0 == 0) goto L5a
                    long r0 = java.lang.Long.parseLong(r0)
                    java.lang.Long r6 = java.lang.Long.valueOf(r0)
                L15:
                    com.bytedance.android.xr.group.room.VoipRoomInfo r0 = r5
                    com.bytedance.android.xr.business.model.XrEvnModel r0 = r0.LJI
                    java.lang.String r12 = r0.getSource()
                    com.bytedance.android.xr.business.event.XrRtcMonitorHelper r0 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
                    com.bytedance.android.xr.group.room.VoipRoomInfo r0 = r5
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L58
                    java.lang.Long r0 = r0.getFromImUid()
                    long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
                    if (r0 == 0) goto L58
                    long r1 = r0.longValue()
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 != 0) goto L58
                    r0 = 1
                L38:
                    java.lang.String r9 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIIIZZ(r0)
                    com.bytedance.android.xr.group.room.VoipRoomInfo r0 = r5
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L46
                    java.lang.Integer r5 = r0.getCallType()
                L46:
                    java.lang.String r11 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r5)
                    X.0xGd r4 = new X.0xGd
                    java.lang.String r5 = "camera"
                    long r7 = r3
                    r10 = 0
                    r14 = 144(0x90, float:2.02E-43)
                    r13 = r10
                    r4.<init>(r5, r6, r7, r9, r10, r11, r12, r13, r14)
                    return r4
                L58:
                    r0 = 0
                    goto L38
                L5a:
                    r6 = r5
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1815670xEw.LIZ():X.0xGd");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                boolean z2 = false;
                super(z2, z2, 6);
            }

            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportVideoCallCameraStatusChange, onError, ");
                sb.append(errorData);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb), 3);
            }

            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj, List list) throws JSONException {
                VoipInfoV2 voipInfoV2;
                Call call_info;
                Individual individual;
                BizInfo bizInfoLIZJ;
                C1816900xGv roomMetaData;
                ResultData resultData = (ResultData) obj;
                super.onSuccess(resultData, list);
                if (!XrClearInnerPush.LIZJ) {
                    this.getClass();
                    if (resultData != null && (voipInfoV2 = (VoipInfoV2) resultData.getData()) != null && (call_info = voipInfoV2.getCall_info()) != null) {
                        VoipRoomInfo voipRoomInfo = this;
                        ServerRoom serverRoom = voipRoomInfo.LIZJ;
                        if (serverRoom != null) {
                            individual = serverRoom.getIndividual();
                        } else {
                            individual = null;
                        }
                        ServerRoom serverRoom2 = voipRoomInfo.LIZJ;
                        if (serverRoom2 != null && (roomMetaData = serverRoom2.getRoomMetaData()) != null) {
                            bizInfoLIZJ = roomMetaData.LIZJ();
                        } else {
                            bizInfoLIZJ = null;
                        }
                        voipRoomInfo.LJJJJLI(RoomDataConvertUtils.LIZLLL(new VoipInfoV2(call_info, individual, bizInfoLIZJ, null, null, null, null, null)), RoomUpdateReason.HTTP, null);
                    }
                }
            }
        };
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null && (callId = serverRoom.getCallId()) != null) {
            j = Long.parseLong(callId);
        } else {
            j = -1;
        }
        SwitchCameraOnStatusRequest switchCameraOnStatusRequest = new SwitchCameraOnStatusRequest(j, !z ? 1 : 0);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCameraOnStatus ");
        sb.append(switchCameraOnStatusRequest);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb), null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/camera/v1/", new ArrayList(), switchCameraOnStatusRequest, abstractC1816710xGc, new TypeToken<ResultData<VoipInfoV2>>() { // from class: X.0xHc
        }.getType(), false, 192);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0242  */
    @Override // com.bytedance.android.xr.group.room.XrRoomInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(final long r13) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomInfo.LJIL(long):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x05ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:380:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v190, types: [X.0xHZ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(X.C1814430xCw r77) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomInfo.LJJJJZI(X.0xCw):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:130:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x034a A[PHI: r3
      0x034a: PHI (r3v4 long) = (r3v3 long), (r3v9 long) binds: [B:154:0x0347, B:140:0x02d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x071a  */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.os.CountDownTimer, com.bytedance.android.xr.business.model.FlowerTaskModel$initCountDownTimer$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.0xDq, X.0xEO, X.0xHR, com.bytedance.android.xr.business.model.FlowerTaskModel$initCountDownTimer$1] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // com.bytedance.android.xr.group.room.XrRoomInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.xr.statemachine.RoomState r36, java.lang.Object r37) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomInfo.LIZIZ(com.bytedance.android.xr.statemachine.RoomState, java.lang.Object):void");
    }

    @Override // com.bytedance.android.xr.group.room.XrRoomInfo
    public final void LJJJJLI(ServerRoom newRoom, RoomUpdateReason reason, C1816930xGy c1816930xGy) throws JSONException {
        int iIntValue;
        String str;
        Map<String, String> mapLJI;
        Map<String, String> mapLJI2;
        AbstractC1814990xDq abstractC1814990xDq;
        Intrinsics.checkNotNullParameter(newRoom, "newRoom");
        Intrinsics.checkNotNullParameter(reason, "reason");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRoomInfo, newRoom = ");
        sb.append(newRoom);
        sb.append(", reason = ");
        sb.append(reason);
        sb.append(", rtcExtraInfo = ");
        sb.append(c1816930xGy);
        Integer numValueOf = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfo", StringBuilderCache.release(sb), 1);
        ServerRoom serverRoom = this.LIZJ;
        if (!this.LJJIJIIJI.isEmpty()) {
            Set<String> setKeySet = this.LJJIJIIJI.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (String str2 : setKeySet) {
                Intrinsics.checkNotNull(str2);
                ServerRoomParticipant participantInfo = newRoom.getParticipantInfo(IMExtKt.safeToLong(str2));
                VoipStatus voipStatus = this.LJJIJIIJI.get(str2);
                if (voipStatus != null && participantInfo != null && participantInfo.getStatus() < voipStatus.getValue()) {
                    participantInfo.setStatus(voipStatus.getValue());
                }
            }
        }
        int i = C1817260xHV.LIZ[reason.ordinal()];
        String str3 = "300";
        String str4 = "201";
        int status = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4 && i != 5) {
                    return;
                }
                Individual individual = newRoom.getIndividual();
                if (individual != null && (numValueOf = Integer.valueOf(individual.getStatus())) != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue >= VoipStatus.TERMINATED.getValue()) {
                    C1814930xDk c1814930xDk = RoomState.Companion;
                    RoomState roomState = this.LJJIL;
                    c1814930xDk.getClass();
                    if (!C1814930xDk.LIZ(roomState)) {
                        ServerRoomParticipant serverRoomParticipantLJIIJ = LJIIJ();
                        XrFeedShareSceneManager.a.getClass();
                        if (!XrFeedShareSceneManager.LJIILLIIL() || serverRoomParticipantLJIIJ == null || (!serverRoomParticipantLJIIJ.isAccepted() && !serverRoomParticipantLJIIJ.isOnTheCall())) {
                            if (this.LJI.isToolPanelOpen() && (abstractC1814990xDq = this.LJJIIZ) != null && abstractC1814990xDq.LJ() && this.LIZ == RoomRole.CALLER) {
                                AbstractC1814990xDq abstractC1814990xDq2 = this.LJJIIZ;
                                if (abstractC1814990xDq2 != null) {
                                    abstractC1814990xDq2.LJIIZILJ(false, null);
                                }
                            } else {
                                int value = VoipStatus.OCCUPIED.getValue();
                                if (numValueOf != null && numValueOf.intValue() == value) {
                                    str4 = "300";
                                }
                                C1814420xCv c1814420xCv = new C1814420xCv(false, null, numValueOf, str4, "room_destroy", 2);
                                AbstractC1814990xDq abstractC1814990xDq3 = this.LJJIIZ;
                                if (abstractC1814990xDq3 != null) {
                                    abstractC1814990xDq3.LIZIZ(c1814420xCv);
                                }
                            }
                        }
                    }
                }
                ServerRoom serverRoom2 = this.LIZJ;
                if (serverRoom2 == null || serverRoom2.getVersion() >= newRoom.getVersion()) {
                    return;
                }
                if (numValueOf != null && numValueOf.intValue() < VoipStatus.ACCEPTED.getValue()) {
                    C1816900xGv roomMetaData = serverRoom2.getRoomMetaData();
                    if (roomMetaData == null || (mapLJI2 = roomMetaData.LJI()) == null || (str = mapLJI2.get("voip:feature")) == null) {
                        str = "";
                    }
                    this.LIZJ = newRoom;
                    C1816900xGv roomMetaData2 = newRoom.getRoomMetaData();
                    if (roomMetaData2 != null && (mapLJI = roomMetaData2.LJI()) != null) {
                        mapLJI.put("voip:feature", str);
                    }
                } else {
                    this.LIZJ = newRoom;
                }
                LIZLLL(serverRoom2, newRoom, reason);
                return;
            }
            ServerRoomParticipant participantInfo2 = newRoom.getParticipantInfo(Long.valueOf(XrUserManager.LIZJ()));
            if (serverRoom == null) {
                return;
            }
            serverRoom.updateMemberInfo(XrUserManager.LIZJ(), participantInfo2);
            return;
        }
        ServerRoomParticipant participantInfo3 = newRoom.getParticipantInfo(Long.valueOf(XrUserManager.LIZJ()));
        if (serverRoom != null && serverRoom.getVersion() < newRoom.getVersion()) {
            this.LIZJ = newRoom;
            LIZLLL(serverRoom, newRoom, reason);
        } else {
            ServerRoom serverRoom3 = this.LIZJ;
            if (serverRoom3 != null) {
                serverRoom3.updateMemberInfo(XrUserManager.LIZJ(), participantInfo3);
            }
        }
        if (c1816930xGy != null && c1816930xGy.LIZJ() && !Intrinsics.areEqual(c1816930xGy, this.LIZIZ)) {
            this.LIZIZ = c1816930xGy;
        }
        if (participantInfo3 != null) {
            int status2 = participantInfo3.getStatus();
            VoipStatus voipStatus2 = VoipStatus.TERMINATED;
            if (status2 < voipStatus2.getValue()) {
                Individual individual2 = newRoom.getIndividual();
                if (individual2 != null) {
                    status = individual2.getStatus();
                }
                if (status < voipStatus2.getValue()) {
                    return;
                }
            }
        }
        C1814930xDk c1814930xDk2 = RoomState.Companion;
        RoomState roomState2 = this.LJJIL;
        c1814930xDk2.getClass();
        if (C1814930xDk.LIZ(roomState2)) {
            return;
        }
        if (participantInfo3 != null) {
            if (participantInfo3.getStatus() >= VoipStatus.TERMINATED.getValue()) {
                numValueOf = Integer.valueOf(participantInfo3.getStatus());
            } else {
                if (participantInfo3.getStatus() != VoipStatus.OCCUPIED.getValue()) {
                    str3 = "201";
                }
                numValueOf = Integer.valueOf(participantInfo3.getStatus());
                str4 = str3;
            }
        }
        C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, numValueOf, str4, "room_unavailable", 2);
        AbstractC1814990xDq abstractC1814990xDq4 = this.LJJIIZ;
        if (abstractC1814990xDq4 == null) {
            return;
        }
        abstractC1814990xDq4.LIZIZ(c1814420xCv2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VoipRoomInfo(ServerRoom serverRoom, SimpleRoomInfo simpleRoomInfo, TraceInfo traceInfo, C1816930xGy c1816930xGy, int i) {
        serverRoom = (i & 1) != 0 ? null : serverRoom;
        simpleRoomInfo = (i & 2) != 0 ? null : simpleRoomInfo;
        super(RoomRole.VIEWER, (i & 8) != 0 ? null : c1816930xGy, serverRoom, (i & 4) != 0 ? null : traceInfo);
        this.LJJJJLI = simpleRoomInfo;
    }
}
