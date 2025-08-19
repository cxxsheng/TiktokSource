package com.bytedance.android.xr.chatroom.data.server;

import X.C1816900xGv;
import X.InterfaceC1817310xHa;
import com.bytedance.android.xferrari.network.BaseInfo;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class ServerRoom extends BaseInfo implements InterfaceC1817310xHa {
    public Long fromUserId;

    @SerializedName("participants")
    public List<ServerRoomParticipant> participantList;

    @SerializedName("room_meta")
    public C1816900xGv roomMetaData;

    public final Long getFromUserId() {
        return this.fromUserId;
    }

    public final List<ServerRoomParticipant> getParticipantList() {
        return this.participantList;
    }

    public List<ServerRoomParticipant> getParticipants() {
        return this.participantList;
    }

    public final C1816900xGv getRoomMetaData() {
        return this.roomMetaData;
    }

    public String getBusinessId() {
        Individual individual = getIndividual();
        if (individual != null) {
            return individual.getRtc_tag();
        }
        return null;
    }

    public String getFromSecUid() {
        Individual individual = getIndividual();
        if (individual != null) {
            return individual.getFrom_sec_user_id();
        }
        return null;
    }

    public final Long getHostUid() {
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null) {
            return c1816900xGv.LJIIIIZZ();
        }
        return null;
    }

    public final Individual getIndividual() {
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null) {
            return c1816900xGv.LJIIIZ();
        }
        return null;
    }

    public Integer getServerRoomType() {
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null) {
            return Integer.valueOf(c1816900xGv.LJIILIIL());
        }
        return null;
    }

    public Long getServerRoomVersion() {
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null) {
            return c1816900xGv.LJIILL();
        }
        return null;
    }

    public String getToken() {
        Individual individual = getIndividual();
        if (individual != null) {
            return individual.getToken();
        }
        return null;
    }

    @Override // X.InterfaceC1817310xHa
    public boolean isRoomInitCameraOff() {
        Integer roomInitCameraOff = getRoomInitCameraOff();
        if (roomInitCameraOff != null && roomInitCameraOff.intValue() == 1) {
            return true;
        }
        return false;
    }

    public Boolean isVideoCall() {
        boolean z;
        if (getVoipType() == VoipType.VOIP_TYPE_VIDEO) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // X.InterfaceC1817310xHa
    public String liveCoreParam() {
        Individual individual = getIndividual();
        if (individual != null) {
            return individual.getLive_core_param();
        }
        return null;
    }

    public String rtcAppID() {
        Individual individual = getIndividual();
        if (individual != null) {
            return individual.getRtc_app_id();
        }
        return null;
    }

    @Override // X.InterfaceC1817310xHa
    public Integer getCallType() {
        Map<String, String> mapLJI;
        String str;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (mapLJI = c1816900xGv.LJI()) != null && (str = mapLJI.get("voip:call_type")) != null) {
            return Integer.valueOf(Integer.parseInt(str));
        }
        return null;
    }

    @Override // X.InterfaceC1817310xHa
    public String getCallerImUid() {
        Long lValueOf;
        Individual individual = getIndividual();
        if (individual != null) {
            lValueOf = Long.valueOf(individual.getFrom_im_user_id());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public Long getConversationShortId() {
        Map<String, String> mapLJI;
        String str;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (mapLJI = c1816900xGv.LJI()) != null && (str = mapLJI.get("voip:con_short_id")) != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public final long getCreateTime() {
        Map<String, String> mapLJI;
        String str;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (mapLJI = c1816900xGv.LJI()) != null && (str = mapLJI.get("voip:create_at")) != null) {
            return Long.parseLong(str);
        }
        return -1L;
    }

    public Long getFeature() {
        Map<String, String> mapLJI;
        String str;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (mapLJI = c1816900xGv.LJI()) != null && (str = mapLJI.get("voip:feature")) != null) {
            return StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        }
        return null;
    }

    @Override // X.InterfaceC1817310xHa
    public String getRoomId() {
        Long lLJIIL;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (lLJIIL = c1816900xGv.LJIIL()) != null) {
            return lLJIIL.toString();
        }
        return null;
    }

    public final long getVersion() {
        Long lLJIILL;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (lLJIILL = c1816900xGv.LJIILL()) != null) {
            return lLJIILL.longValue();
        }
        return 0L;
    }

    public final boolean isCoPlayGame() {
        BizInfo bizInfoLIZJ;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (bizInfoLIZJ = c1816900xGv.LIZJ()) != null && bizInfoLIZJ.getGame_info() != null) {
            return true;
        }
        return false;
    }

    public final boolean isCoPlayWatch() {
        BizInfo bizInfoLIZJ;
        ItemSharingParam item_sharing;
        Integer version;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv == null || (bizInfoLIZJ = c1816900xGv.LIZJ()) == null || (item_sharing = bizInfoLIZJ.getItem_sharing()) == null || (version = item_sharing.getVersion()) == null || version.intValue() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1817310xHa
    public Boolean isGroup() {
        boolean z;
        Integer callType = getCallType();
        int value = CallType.Call_TYPE_MULT.getValue();
        if (callType != null && callType.intValue() == value) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // X.InterfaceC1817310xHa
    public String getCallId() {
        Long lLJIIL;
        Map<String, String> mapLJI;
        String str;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv == null || (mapLJI = c1816900xGv.LJI()) == null || (str = mapLJI.get("voip:call_id")) == null) {
            C1816900xGv c1816900xGv2 = this.roomMetaData;
            if (c1816900xGv2 != null && (lLJIIL = c1816900xGv2.LJIIL()) != null) {
                return lLJIIL.toString();
            }
            return null;
        }
        return str;
    }

    @Override // X.InterfaceC1817310xHa
    public Long getFromImUid() {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getIndividual()");
        sb.append(getIndividual());
        sb.append(", from_im_user_id = ");
        Individual individual = getIndividual();
        if (individual != null) {
            lValueOf = Long.valueOf(individual.getFrom_im_user_id());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        Individual individual2 = getIndividual();
        if (individual2 == null) {
            return null;
        }
        return Long.valueOf(individual2.getFrom_im_user_id());
    }

    public final InitState getInitState() {
        String str;
        Map<String, String> mapLJI;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv == null || (mapLJI = c1816900xGv.LJI()) == null || (str = mapLJI.get("voip:call_init_state")) == null) {
            str = "";
        }
        return (InitState) GsonProtectorUtils.fromJson(RoomDataConvertUtils.LIZ(), str, InitState.class);
    }

    public final String getToImSecUid() {
        Object next;
        List<ServerRoomParticipant> list = this.participantList;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!Intrinsics.areEqual(((ServerRoomParticipant) next).getUserId(), getFromImUid())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) next;
        if (serverRoomParticipant == null) {
            return null;
        }
        return serverRoomParticipant.getSecUid();
    }

    public final Long getToImUid() {
        Object next;
        List<ServerRoomParticipant> list = this.participantList;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!Intrinsics.areEqual(((ServerRoomParticipant) next).getUserId(), getFromImUid())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) next;
        if (serverRoomParticipant == null) {
            return null;
        }
        return serverRoomParticipant.getUserId();
    }

    @Override // X.InterfaceC1817310xHa
    public VoipType getVoipType() throws NumberFormatException {
        int value;
        Map<String, String> mapLJI;
        String str;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (mapLJI = c1816900xGv.LJI()) != null && (str = mapLJI.get("voip:voip_type")) != null) {
            value = Integer.parseInt(str);
        } else {
            value = VoipType.VOIP_TYPE_VIDEO.getValue();
        }
        VoipType voipTypeFromValue = VoipType.fromValue(value);
        Intrinsics.checkNotNullExpressionValue(voipTypeFromValue, "fromValue(...)");
        return voipTypeFromValue;
    }

    public final boolean isParticipantsEnough() {
        Integer numValueOf;
        int iLIZLLL;
        List<ServerRoomParticipant> list = this.participantList;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv == null || (iLIZLLL = c1816900xGv.LIZLLL()) == null) {
            iLIZLLL = 6;
        }
        return Intrinsics.areEqual(numValueOf, iLIZLLL);
    }

    public final boolean isStatusValid() {
        int value;
        Individual individualLJIIIZ;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (individualLJIIIZ = c1816900xGv.LJIIIZ()) != null) {
            value = individualLJIIIZ.getStatus();
        } else {
            value = VoipStatus.VOIP_STATUS_NOT_USED.getValue();
        }
        if (value != VoipStatus.CALLING.getValue() && value != VoipStatus.ONTHECALL.getValue() && value != VoipStatus.RINGING.getValue() && value != VoipStatus.ACCEPTED.getValue()) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServerRoom={ServerRoomMeta=");
        sb.append(this.roomMetaData);
        sb.append(", participantList=");
        sb.append(this.participantList);
        sb.append(", fromUserId=");
        sb.append(this.fromUserId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0077 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Integer getRoomInitCameraOff() {
        /*
            r5 = this;
            X.0xGv r0 = r5.roomMetaData
            r4 = 0
            if (r0 == 0) goto L72
            java.util.Map r1 = r0.LJI()
            if (r1 == 0) goto L72
            java.lang.String r0 = "camera_off"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L72
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L1d:
            X.0xGv r0 = r5.roomMetaData
            if (r0 == 0) goto L70
            java.util.Map r1 = r0.LJI()
            if (r1 == 0) goto L70
            java.lang.String r0 = "camera_off_new"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L70
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L39:
            X.0xGv r0 = r5.roomMetaData
            if (r0 == 0) goto L55
            java.util.Map r1 = r0.LJI()
            if (r1 == 0) goto L55
            java.lang.String r0 = "voip:call_type"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L55
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L55:
            if (r3 == 0) goto L74
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L74
            if (r2 == 0) goto L76
            int r0 = r2.intValue()
            if (r0 != 0) goto L77
            if (r4 == 0) goto L77
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto L77
            return r3
        L70:
            r2 = r4
            goto L39
        L72:
            r3 = r4
            goto L1d
        L74:
            if (r2 != 0) goto L77
        L76:
            return r3
        L77:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.chatroom.data.server.ServerRoom.getRoomInitCameraOff():java.lang.Integer");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final XrMediaType getStartMediaType() {
        String strLJIILLIIL;
        C1816900xGv c1816900xGv = this.roomMetaData;
        if (c1816900xGv != null && (strLJIILLIIL = c1816900xGv.LJIILLIIL()) != null) {
            switch (strLJIILLIIL.hashCode()) {
                case 48:
                    if (strLJIILLIIL.equals("0")) {
                        if (isRoomInitCameraOff()) {
                            return XrMediaType.AUDIO;
                        }
                        return XrMediaType.VIDEO;
                    }
                    break;
                case 49:
                    if (strLJIILLIIL.equals(ProfileManager.VERSION)) {
                        return XrMediaType.CO_PLAY_WATCH;
                    }
                    break;
                case 50:
                    if (strLJIILLIIL.equals("2")) {
                        return XrMediaType.CO_PLAY_GAME;
                    }
                    break;
            }
            return XrMediaType.INVALID;
        }
        return XrMediaType.INVALID;
    }

    public final void setFromUserId(Long l) {
        this.fromUserId = l;
    }

    public final void setParticipantList(List<ServerRoomParticipant> list) {
        this.participantList = list;
    }

    public final void setRoomMetaData(C1816900xGv c1816900xGv) {
        this.roomMetaData = c1816900xGv;
    }

    public final String getOtherSecImUid(long j) {
        Long fromImUid = getFromImUid();
        if (fromImUid != null) {
            if (fromImUid.longValue() == j) {
                return getToImSecUid();
            }
            return getFromSecUid();
        }
        return null;
    }

    public final ServerRoomParticipant getParticipantInfo(Long l) {
        Object obj = null;
        if (l == null) {
            return null;
        }
        l.longValue();
        List<ServerRoomParticipant> list = this.participantList;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((ServerRoomParticipant) next).getUserId(), l)) {
                obj = next;
                break;
            }
        }
        return (ServerRoomParticipant) obj;
    }

    public final Integer getStatusByImUid(long j) {
        Object next;
        List<ServerRoomParticipant> list = this.participantList;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (j == ((ServerRoomParticipant) next).getUserImUid()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) next;
        if (serverRoomParticipant == null) {
            return null;
        }
        return Integer.valueOf(serverRoomParticipant.getStatus());
    }

    public Long getOtherImUid(long j) {
        Object next;
        Integer callType = getCallType();
        int value = CallType.Call_TYPE_1V1.getValue();
        if (callType != null && callType.intValue() == value) {
            Long fromImUid = getFromImUid();
            if (fromImUid == null) {
                return null;
            }
            long jLongValue = fromImUid.longValue();
            if (jLongValue == j) {
                return getToImUid();
            }
            return Long.valueOf(jLongValue);
        }
        List<ServerRoomParticipant> list = this.participantList;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Long userId = ((ServerRoomParticipant) next).getUserId();
                if (userId == null || userId.longValue() != j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) next;
        if (serverRoomParticipant == null) {
            return null;
        }
        return serverRoomParticipant.getUserId();
    }

    public final void updateMemberInfo(long j, ServerRoomParticipant serverRoomParticipant) {
        ArrayList arrayList;
        if (serverRoomParticipant == null) {
            return;
        }
        List<ServerRoomParticipant> list = this.participantList;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ServerRoomParticipant serverRoomParticipant2 : list) {
                if (serverRoomParticipant2.getUserImUid() == j) {
                    serverRoomParticipant2 = serverRoomParticipant;
                }
                arrayList.add(serverRoomParticipant2);
            }
        } else {
            arrayList = null;
        }
        this.participantList = arrayList;
    }
}
