package com.bytedance.android.xr.xrsdk_api.model;

import X.InterfaceC1817310xHa;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VoipInfoV2 extends BaseVoipInfo implements InterfaceC1817310xHa, Serializable {
    public Integer action_type;
    public BizInfo biz_info;
    public Call call_info;
    public final String decision_conf;
    public EBizInfo ebiz_info;
    public Individual individual;
    public RingToneInfoData ringtone_info;
    public TraceInfo trace_info;

    public final VoipInfoV2 copy(Call call, Individual individual, BizInfo bizInfo, EBizInfo eBizInfo, Integer num, String str, TraceInfo traceInfo, RingToneInfoData ringToneInfoData) {
        return new VoipInfoV2(call, individual, bizInfo, eBizInfo, num, str, traceInfo, ringToneInfoData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoipInfoV2)) {
            return false;
        }
        VoipInfoV2 voipInfoV2 = (VoipInfoV2) obj;
        return Intrinsics.areEqual(this.call_info, voipInfoV2.call_info) && Intrinsics.areEqual(this.individual, voipInfoV2.individual) && Intrinsics.areEqual(this.biz_info, voipInfoV2.biz_info) && Intrinsics.areEqual(this.ebiz_info, voipInfoV2.ebiz_info) && Intrinsics.areEqual(this.action_type, voipInfoV2.action_type) && Intrinsics.areEqual(this.decision_conf, voipInfoV2.decision_conf) && Intrinsics.areEqual(this.trace_info, voipInfoV2.trace_info) && Intrinsics.areEqual(this.ringtone_info, voipInfoV2.ringtone_info);
    }

    public int hashCode() {
        Call call = this.call_info;
        int iHashCode = (call == null ? 0 : call.hashCode()) * 31;
        Individual individual = this.individual;
        int iHashCode2 = (iHashCode + (individual == null ? 0 : individual.hashCode())) * 31;
        BizInfo bizInfo = this.biz_info;
        int iHashCode3 = (iHashCode2 + (bizInfo == null ? 0 : bizInfo.hashCode())) * 31;
        EBizInfo eBizInfo = this.ebiz_info;
        int iHashCode4 = (iHashCode3 + (eBizInfo == null ? 0 : eBizInfo.hashCode())) * 31;
        Integer num = this.action_type;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.decision_conf;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        TraceInfo traceInfo = this.trace_info;
        int iHashCode7 = (iHashCode6 + (traceInfo == null ? 0 : traceInfo.hashCode())) * 31;
        RingToneInfoData ringToneInfoData = this.ringtone_info;
        return iHashCode7 + (ringToneInfoData != null ? ringToneInfoData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipInfoV2(call_info=");
        sb.append(this.call_info);
        sb.append(", individual=");
        sb.append(this.individual);
        sb.append(", biz_info=");
        sb.append(this.biz_info);
        sb.append(", ebiz_info=");
        sb.append(this.ebiz_info);
        sb.append(", action_type=");
        sb.append(this.action_type);
        sb.append(", decision_conf=");
        sb.append(this.decision_conf);
        sb.append(", trace_info=");
        sb.append(this.trace_info);
        sb.append(", ringtone_info=");
        sb.append(this.ringtone_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAction_type() {
        return this.action_type;
    }

    public final BizInfo getBiz_info() {
        return this.biz_info;
    }

    public final Call getCall_info() {
        return this.call_info;
    }

    public final String getDecision_conf() {
        return this.decision_conf;
    }

    public final EBizInfo getEbiz_info() {
        return this.ebiz_info;
    }

    public final Individual getIndividual() {
        return this.individual;
    }

    public final RingToneInfoData getRingtone_info() {
        return this.ringtone_info;
    }

    public final TraceInfo getTrace_info() {
        return this.trace_info;
    }

    public VoipInfoV2() {
        this(null, null, null, null, null, null, null, null);
    }

    private final String getFromSecondImUid() {
        Individual individual = this.individual;
        if (individual != null) {
            return individual.getFrom_sec_user_id();
        }
        return null;
    }

    public String getBusinessId() {
        Individual individual = this.individual;
        if (individual != null) {
            return individual.getRtc_tag();
        }
        return null;
    }

    public Long getFeature() {
        Call call = this.call_info;
        if (call != null) {
            return call.getFeatures();
        }
        return null;
    }

    @Override // X.InterfaceC1817310xHa
    public Long getFromImUid() {
        Individual individual = this.individual;
        if (individual != null) {
            return Long.valueOf(individual.getFrom_im_user_id());
        }
        return null;
    }

    public String getFromSecUid() {
        Individual individual = this.individual;
        if (individual != null) {
            return individual.getFrom_sec_user_id();
        }
        return null;
    }

    public List<Participant> getParticipants() {
        Call call = this.call_info;
        if (call != null) {
            return call.getParticipants();
        }
        return null;
    }

    @Override // X.InterfaceC1817310xHa
    public String getRoomId() {
        Call call = this.call_info;
        if (call != null) {
            return call.getRoom_id();
        }
        return null;
    }

    public Integer getServerRoomType() {
        Call call = this.call_info;
        if (call != null) {
            return Integer.valueOf(call.getRoom_type());
        }
        return null;
    }

    public Long getServerRoomVersion() {
        return Long.valueOf(getVersion());
    }

    public final int getStatus() {
        Individual individual = this.individual;
        if (individual != null) {
            return individual.getStatus();
        }
        return VoipStatus.VOIP_STATUS_NOT_USED.getValue();
    }

    public String getToken() {
        Individual individual = this.individual;
        if (individual != null) {
            return individual.getToken();
        }
        return null;
    }

    public final long getVersion() {
        Call call = this.call_info;
        if (call != null) {
            return call.getVersion();
        }
        return 0L;
    }

    @Override // X.InterfaceC1817310xHa
    public String liveCoreParam() {
        Individual individual = this.individual;
        if (individual != null) {
            return individual.getLive_core_param();
        }
        return null;
    }

    public String rtcAppID() {
        Individual individual = this.individual;
        if (individual != null) {
            return individual.getRtc_app_id();
        }
        return null;
    }

    @Override // X.InterfaceC1817310xHa
    public String getCallId() {
        String string;
        Call call = this.call_info;
        if (call == null || (string = Long.valueOf(call.getCall_id()).toString()) == null) {
            Call call2 = this.call_info;
            if (call2 != null) {
                return call2.getRoom_id();
            }
            return "";
        }
        return string;
    }

    @Override // X.InterfaceC1817310xHa
    public String getCallerImUid() {
        Long lValueOf;
        Individual individual = this.individual;
        if (individual != null) {
            lValueOf = Long.valueOf(individual.getFrom_im_user_id());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public Long getConversationShortId() {
        long jLongValue;
        Long con_short_id;
        Call call = this.call_info;
        if (call != null && (con_short_id = call.getCon_short_id()) != null) {
            jLongValue = con_short_id.longValue();
        } else {
            jLongValue = -1;
        }
        return Long.valueOf(jLongValue);
    }

    @Override // X.InterfaceC1817310xHa
    public Boolean isGroup() {
        boolean z;
        if (getCallType().intValue() == CallType.Call_TYPE_MULT.getValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final boolean isParticipantsEnough() {
        List<Participant> participants;
        Call call = this.call_info;
        if (call == null || (participants = call.getParticipants()) == null || participants.size() != 6) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1817310xHa
    public boolean isRoomInitCameraOff() {
        Integer cameraOff;
        Call call = this.call_info;
        if (call == null || (cameraOff = call.getCameraOff()) == null || cameraOff.intValue() != 1) {
            return false;
        }
        return true;
    }

    public Boolean isVideoCall() {
        int value;
        boolean z;
        Call call = this.call_info;
        if (call != null) {
            value = call.getVoip_type();
        } else {
            value = VoipType.VOIP_TYPE_VIDEO.getValue();
        }
        if (value == VoipType.VOIP_TYPE_VIDEO.getValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // X.InterfaceC1817310xHa
    public Integer getCallType() {
        int value;
        Call call = this.call_info;
        if (call != null && Integer.valueOf(call.getCall_type()) != null) {
            Call call2 = this.call_info;
            Intrinsics.checkNotNull(call2);
            value = call2.getCall_type();
        } else {
            value = CallType.Call_TYPE_NOT_USED.getValue();
        }
        return Integer.valueOf(value);
    }

    @Override // X.InterfaceC1817310xHa
    public VoipType getVoipType() {
        Call call = this.call_info;
        if (call != null && Integer.valueOf(call.getVoip_type()) != null) {
            Call call2 = this.call_info;
            Intrinsics.checkNotNull(call2);
            VoipType voipTypeFromValue = VoipType.fromValue(call2.getVoip_type());
            Intrinsics.checkNotNullExpressionValue(voipTypeFromValue, "fromValue(...)");
            return voipTypeFromValue;
        }
        return VoipType.VOIP_TYPE_NOT_USED;
    }

    public final boolean isStatusValid() {
        if (getStatus() != VoipStatus.CALLING.getValue() && getStatus() != VoipStatus.ONTHECALL.getValue() && getStatus() != VoipStatus.RINGING.getValue() && getStatus() != VoipStatus.ACCEPTED.getValue()) {
            return false;
        }
        return true;
    }

    private final String getToImSecondUid() {
        List<Participant> participants;
        Call call = this.call_info;
        if (call != null && (participants = call.getParticipants()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : participants) {
                Participant participant = (Participant) obj;
                Individual individual = this.individual;
                if (individual == null || participant.getIm_user_id() != individual.getFrom_im_user_id()) {
                    arrayList.add(obj);
                }
            }
            Participant participant2 = (Participant) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (participant2 != null) {
                return participant2.getSec_user_id();
            }
            return null;
        }
        return null;
    }

    public final Long getToImUid() {
        List<Participant> participants;
        Call call = this.call_info;
        if (call != null && (participants = call.getParticipants()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : participants) {
                Participant participant = (Participant) obj;
                Individual individual = this.individual;
                if (individual == null || participant.getIm_user_id() != individual.getFrom_im_user_id()) {
                    arrayList.add(obj);
                }
            }
            Participant participant2 = (Participant) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (participant2 != null) {
                return Long.valueOf(participant2.getIm_user_id());
            }
            return null;
        }
        return null;
    }

    public final void setAction_type(Integer num) {
        this.action_type = num;
    }

    public final void setBiz_info(BizInfo bizInfo) {
        this.biz_info = bizInfo;
    }

    public final void setCall_info(Call call) {
        this.call_info = call;
    }

    public final void setEbiz_info(EBizInfo eBizInfo) {
        this.ebiz_info = eBizInfo;
    }

    public final void setIndividual(Individual individual) {
        this.individual = individual;
    }

    public final void setRingtone_info(RingToneInfoData ringToneInfoData) {
        this.ringtone_info = ringToneInfoData;
    }

    public final void setTrace_info(TraceInfo traceInfo) {
        this.trace_info = traceInfo;
    }

    public Long getOtherImUid(long j) {
        Long fromImUid = getFromImUid();
        if (fromImUid != null) {
            long jLongValue = fromImUid.longValue();
            if (jLongValue == j) {
                return getToImUid();
            }
            return Long.valueOf(jLongValue);
        }
        return null;
    }

    public final String getOtherSecondImUid(long j) {
        Long fromImUid = getFromImUid();
        if (fromImUid != null) {
            if (fromImUid.longValue() == j) {
                return getToImSecondUid();
            }
            return getFromSecondImUid();
        }
        return null;
    }

    public final void updateMemberInfo(long j, Participant participant) {
        Call call = this.call_info;
        if (call != null) {
            ArrayList arrayList = new ArrayList();
            List<Participant> participants = call.getParticipants();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : participants) {
                if (((Participant) obj).getIm_user_id() != j) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            if (participant != null) {
                arrayList.add(participant);
            }
        }
    }

    public VoipInfoV2(Call call, Individual individual, BizInfo bizInfo, EBizInfo eBizInfo, Integer num, String str, TraceInfo traceInfo, RingToneInfoData ringToneInfoData) {
        this.call_info = call;
        this.individual = individual;
        this.biz_info = bizInfo;
        this.ebiz_info = eBizInfo;
        this.action_type = num;
        this.decision_conf = str;
        this.trace_info = traceInfo;
        this.ringtone_info = ringToneInfoData;
    }
}
