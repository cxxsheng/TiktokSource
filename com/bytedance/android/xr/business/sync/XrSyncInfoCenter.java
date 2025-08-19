package com.bytedance.android.xr.business.sync;

import X.C1815600xEp;
import X.C1817110xHG;
import X.C1817220xHR;
import X.C1820470xMg;
import X.C1822620xQ9;
import X.C500380Jd3;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.model.XrParticipantInfoExt;
import com.bytedance.android.xr.business.sync.model.ActionSyncData;
import com.bytedance.android.xr.business.sync.model.ActionSyncDataCompat;
import com.bytedance.android.xr.business.sync.model.ActionType;
import com.bytedance.android.xr.business.sync.model.BasicInfoSyncData;
import com.bytedance.android.xr.business.sync.model.RequestType;
import com.bytedance.android.xr.business.sync.model.RoomInfoSyncData;
import com.bytedance.android.xr.business.sync.model.RoomInfoSyncType;
import com.bytedance.android.xr.business.sync.model.RoomSyncByVersionData;
import com.bytedance.android.xr.business.sync.model.SyncDataWrapper;
import com.bytedance.android.xr.business.sync.model.SyncInfoContent;
import com.bytedance.android.xr.business.sync.model.SyncType;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgChannel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi;
import com.bytedance.android.xrtc.host.env.XrAppInfoImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrSyncInfoCenter {
    public static final XrSyncInfoCenter LIZ = new XrSyncInfoCenter();

    /* JADX WARN: Type inference failed for: r11v1, types: [X.01MR] */
    public static SyncDataWrapper LIZ(XrRoomInfo xrRoomInfo) {
        final String invokeSource;
        int i;
        IXQAppInfoApi iXQAppInfoApiLJ = XrAppInfoImpl.LJ();
        String updateVersionCode = iXQAppInfoApiLJ.getUpdateVersionCode();
        String strValueOf = String.valueOf(XrUserManager.LIZJ());
        String deviceID = iXQAppInfoApiLJ.getDeviceID();
        String strLIZLLL = iXQAppInfoApiLJ.LIZLLL();
        final String source = xrRoomInfo.LJI.getSource();
        XrEvnModel xrEvnModel = xrRoomInfo.LJI;
        if (xrEvnModel != null) {
            invokeSource = xrEvnModel.getInvokeSource();
        } else {
            invokeSource = null;
        }
        boolean zLIZ = C1820470xMg.LIZ();
        if (!xrRoomInfo.LJJIIZ() && !xrRoomInfo.LJI.isPreJoinRoom()) {
            i = 0;
        } else {
            i = 1;
        }
        final Integer numValueOf = Integer.valueOf(i);
        final Integer numValueOf2 = Integer.valueOf(zLIZ ? 1 : 0);
        BasicInfoSyncData basicInfoSyncData = new BasicInfoSyncData(updateVersionCode, strValueOf, deviceID, strLIZLLL, "Android", new Object(source, invokeSource, numValueOf, numValueOf2) { // from class: X.01MR
            public final String LIZ;
            public final String LIZIZ;
            public final Integer LIZJ;
            public final Integer LIZLLL;
            public final Map<String, Object> LJ = null;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C01MR)) {
                    return false;
                }
                C01MR c01mr = (C01MR) obj;
                return Intrinsics.areEqual(this.LIZ, c01mr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01mr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01mr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01mr.LIZLLL) && Intrinsics.areEqual(this.LJ, c01mr.LJ);
            }

            public final int hashCode() {
                String str = this.LIZ;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.LIZIZ;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Integer num = this.LIZJ;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.LIZLLL;
                int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
                Map<String, Object> map = this.LJ;
                return iHashCode4 + (map != null ? map.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VoipSyncBizData(source=");
                sb.append(this.LIZ);
                sb.append(", invoke_source=");
                sb.append(this.LIZIZ);
                sb.append(", pre_join_room=");
                sb.append(this.LIZJ);
                sb.append(", callee_pre_open_camera=");
                sb.append(this.LIZLLL);
                sb.append(", exps=");
                sb.append(this.LJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = source;
                this.LIZIZ = invokeSource;
                this.LIZJ = numValueOf;
                this.LIZLLL = numValueOf2;
            }
        });
        int value = SyncType.BASIC_INFO.getValue();
        String json = GsonUtil.toJson(basicInfoSyncData);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return new SyncDataWrapper(value, json);
    }

    public final synchronized void LIZIZ(String str, SyncInfoContent syncInfoContent) {
        ServerRoomParticipant serverRoomParticipant;
        ActionSyncData actionSyncData;
        Integer numValueOf;
        Integer numValueOf2;
        HashMap<String, XrParticipantInfoExt> participantExt;
        List<ServerRoomParticipant> participantList;
        Object next;
        String string;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleUpdateMessage roomId = ");
        sb.append(str);
        sb.append(", syncInfo = ");
        sb.append(syncInfoContent);
        sb.append(", sync_enable = true");
        xrRtcLogger.LIZJ("XrSyncInfoCenter", StringBuilderCache.release(sb));
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
        String uid = syncInfoContent.getUid();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJIJIIJIL()) {
            ServerRoom serverRoom = xrRoomInfoLIZJ.LIZJ;
            if (serverRoom != null && (participantList = serverRoom.getParticipantList()) != null) {
                Iterator<T> it = participantList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        Long userId = ((ServerRoomParticipant) next).getUserId();
                        if (userId != null) {
                            string = userId.toString();
                        } else {
                            string = null;
                        }
                        if (Intrinsics.areEqual(string, uid)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                serverRoomParticipant = (ServerRoomParticipant) next;
            } else {
                serverRoomParticipant = null;
            }
            if (syncInfoContent.getRequestData() != null && syncInfoContent.getRequestData().getRequestType() == RequestType.ALL.getValue() && serverRoomParticipant != null && serverRoomParticipant.getStatus() < 100) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(LIZ(xrRoomInfoLIZJ));
                C1815600xEp.LIZLLL(XrMsgChannel.RTM, str, uid, new XrMsgModel(C500380Jd3.LIZ(), Integer.valueOf(XrMsgType.SYNC.getValue()), GsonUtil.toJson(new SyncInfoContent(String.valueOf(XrUserManager.LIZJ()), str, arrayList, null)), null));
            }
            if (syncInfoContent.getSyncDataContainers() != null && (!r0.isEmpty())) {
                for (SyncDataWrapper syncDataWrapper : syncInfoContent.getSyncDataContainers()) {
                    int syncType = syncDataWrapper.getSyncType();
                    if (syncType == SyncType.BASIC_INFO.getValue()) {
                        try {
                            BasicInfoSyncData basicInfoSyncData = (BasicInfoSyncData) GsonUtil.fromJson(syncDataWrapper.getSyncData(), BasicInfoSyncData.class);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handleUpdateMessage basicInfo = ");
                            sb2.append(basicInfoSyncData);
                            xrRtcLogger2.LJI("XrSyncInfoCenter", StringBuilderCache.release(sb2));
                            XrEvnModel xrEvnModel = xrRoomInfoLIZJ.LJI;
                            if (xrEvnModel != null && (participantExt = xrEvnModel.getParticipantExt()) != null && !participantExt.containsKey(uid)) {
                                Intrinsics.checkNotNull(basicInfoSyncData);
                                participantExt.put(uid, new XrParticipantInfoExt(basicInfoSyncData, syncDataWrapper.getSyncData()));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.sy.xrs2", "hume", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else if (syncType == SyncType.ACTION.getValue()) {
                        try {
                            actionSyncData = (ActionSyncData) GsonUtil.fromJson(syncDataWrapper.getSyncData(), ActionSyncData.class);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.sy.xrs2", "hume", "java/lang/Exception", ProfileManager.VERSION);
                            try {
                                actionSyncData = new ActionSyncData(((ActionSyncDataCompat) GsonUtil.fromJson(syncDataWrapper.getSyncData(), ActionSyncDataCompat.class)).getAction().getValue(), null);
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.sy.xrs2", "hume", "java/lang/Exception", ProfileManager.VERSION);
                                actionSyncData = null;
                            }
                        }
                        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("handleUpdateMessage action = ");
                        if (actionSyncData == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(actionSyncData.getAction());
                        }
                        sb3.append(numValueOf);
                        xrRtcLogger3.LJI("XrSyncInfoCenter", sb3.toString());
                        if (actionSyncData == null) {
                            numValueOf2 = null;
                        } else {
                            numValueOf2 = Integer.valueOf(actionSyncData.getAction());
                        }
                        int value = ActionType.ACTION_CALLER_GOT_ACCEPT.getValue();
                        if (numValueOf2 != null && numValueOf2.intValue() == value) {
                            C1817220xHR c1817220xHR = xrRoomInfoLIZJ.LJJIIZI;
                            if (c1817220xHR != null) {
                                C1817220xHR.LJ(c1817220xHR, "got_caller_accept", 0);
                            }
                        } else {
                            int value2 = ActionType.ACTION_SEND_FIRST_AUDIO.getValue();
                            if (numValueOf2 != null && numValueOf2.intValue() == value2) {
                                C1817220xHR c1817220xHR2 = xrRoomInfoLIZJ.LJJIIZI;
                                if (c1817220xHR2 != null) {
                                    C1817220xHR.LJ(c1817220xHR2, "peer_send_audio_first_frame", 0);
                                }
                            } else {
                                int value3 = ActionType.ACTION_SEND_FIRST_VIDEO.getValue();
                                if (numValueOf2 != null && numValueOf2.intValue() == value3) {
                                    C1817220xHR c1817220xHR3 = xrRoomInfoLIZJ.LJJIIZI;
                                    if (c1817220xHR3 != null) {
                                        C1817220xHR.LJ(c1817220xHR3, "peer_send_video_first_frame", 0);
                                    }
                                } else {
                                    int value4 = ActionType.ACTION_CALLEE_ACCEPT.getValue();
                                    if (numValueOf2 == null || numValueOf2.intValue() != value4) {
                                        int value5 = ActionType.COMPENSATE_CALLEE_ACCEPT.getValue();
                                        if (numValueOf2 != null && numValueOf2.intValue() == value5) {
                                            C1822620xQ9.LIZ(new ALambdaS212S1100000_36(xrRoomInfoLIZJ, uid, 5));
                                        } else {
                                            ActionType.TERMINATE.getValue();
                                            if (numValueOf2 != null) {
                                                numValueOf2.intValue();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (syncType == SyncType.ROOM_INFO.getValue()) {
                        try {
                            RoomInfoSyncData roomInfoSyncData = (RoomInfoSyncData) GsonUtil.fromJson(syncDataWrapper.getSyncData(), RoomInfoSyncData.class);
                            int roomSyncType = roomInfoSyncData.getRoomSyncType();
                            if (roomSyncType == RoomInfoSyncType.UPDATE_BY_VERSION.getValue()) {
                                RoomSyncByVersionData roomSyncByVersionData = (RoomSyncByVersionData) GsonUtil.fromJson(roomInfoSyncData.getExt(), RoomSyncByVersionData.class);
                                long version = roomSyncByVersionData.getVersion();
                                if (xrRoomInfoLIZJ.LJJIJIIJIL()) {
                                    xrRoomInfoLIZJ.LJIJ().LIZJ(version, roomSyncByVersionData.getExt());
                                }
                            } else if (roomSyncType == RoomInfoSyncType.UPDATE_BY_ACTION.getValue() && xrRoomInfoLIZJ.LJJIJIIJIL()) {
                                xrRoomInfoLIZJ.LJIJ().LIZIZ(roomInfoSyncData.getExt());
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.x.bu.sy.xrs2", "hume", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("handleUpdateMessage roomId = ");
        sb4.append(str);
        sb4.append(", roomInfo out data");
        xrRtcLogger.LJI("XrSyncInfoCenter", StringBuilderCache.release(sb4));
    }

    public static void LIZJ(String roomId, final ActionType actionType, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendActionInfo roomId = ");
        sb.append(roomId);
        sb.append(", actionType = ");
        sb.append(actionType);
        xrRtcLogger.LJI("XrSyncInfoCenter", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        SyncType syncType = SyncType.ACTION;
        int value = syncType.getValue();
        final String str = null;
        String json = GsonUtil.toJson(new ActionSyncData(actionType.getValue(), null));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        arrayList.add(new SyncDataWrapper(value, json));
        if (z) {
            int value2 = SyncType.ROOM_INFO.getValue();
            String json2 = GsonUtil.toJson(new RoomInfoSyncData(RoomInfoSyncType.UPDATE_BY_ACTION.getValue(), GsonUtil.toJson(new Object(actionType, str) { // from class: X.0Udy
                public final ActionType LIZ;
                public final String LIZIZ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C781230Udy)) {
                        return false;
                    }
                    C781230Udy c781230Udy = (C781230Udy) obj;
                    return this.LIZ == c781230Udy.LIZ && Intrinsics.areEqual(this.LIZIZ, c781230Udy.LIZIZ);
                }

                public final int hashCode() {
                    int iHashCode = this.LIZ.hashCode() * 31;
                    String str2 = this.LIZIZ;
                    return iHashCode + (str2 == null ? 0 : str2.hashCode());
                }

                public final String toString() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("RoomSyncByActionData(actionType=");
                    sb2.append(this.LIZ);
                    sb2.append(", ext=");
                    sb2.append(this.LIZIZ);
                    sb2.append(')');
                    return StringBuilderCache.release(sb2);
                }

                {
                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                    this.LIZ = actionType;
                    this.LIZIZ = str;
                }
            })));
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            arrayList.add(new SyncDataWrapper(value2, json2));
        }
        if (ActionType.ACTION_CALLEE_ACCEPT == actionType) {
            int value3 = syncType.getValue();
            String json3 = GsonUtil.toJson(new ActionSyncData(ActionType.COMPENSATE_CALLEE_ACCEPT.getValue(), null));
            Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
            arrayList.add(new SyncDataWrapper(value3, json3));
        }
        C1815600xEp.LIZLLL(XrMsgChannel.RTM, roomId, null, new XrMsgModel(C500380Jd3.LIZ(), Integer.valueOf(XrMsgType.SYNC.getValue()), GsonUtil.toJson(new SyncInfoContent(String.valueOf(XrUserManager.LIZJ()), roomId, arrayList, null)), null));
    }
}
