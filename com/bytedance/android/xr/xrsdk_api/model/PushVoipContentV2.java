package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PushVoipContentV2 implements Serializable {

    @SerializedName("biz_info")
    public BizInfo biz_info;

    @SerializedName("call_info")
    public Call call_info;

    @SerializedName("context")
    public Context context;

    @SerializedName("ebiz_info")
    public EBizInfo ebiz_info;

    @SerializedName("individual")
    public Individual individual;

    @SerializedName("log_id")
    public String log_id;

    @SerializedName("sequence_id")
    public long sequence_id;
    public transient TraceInfo trace_info;

    public final PushVoipContentV2 copy(Call call, Individual individual, Context context, long j, BizInfo bizInfo, EBizInfo eBizInfo, String log_id, TraceInfo traceInfo) {
        Intrinsics.checkNotNullParameter(log_id, "log_id");
        return new PushVoipContentV2(call, individual, context, j, bizInfo, eBizInfo, log_id, traceInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushVoipContentV2)) {
            return false;
        }
        PushVoipContentV2 pushVoipContentV2 = (PushVoipContentV2) obj;
        return Intrinsics.areEqual(this.call_info, pushVoipContentV2.call_info) && Intrinsics.areEqual(this.individual, pushVoipContentV2.individual) && Intrinsics.areEqual(this.context, pushVoipContentV2.context) && this.sequence_id == pushVoipContentV2.sequence_id && Intrinsics.areEqual(this.biz_info, pushVoipContentV2.biz_info) && Intrinsics.areEqual(this.ebiz_info, pushVoipContentV2.ebiz_info) && Intrinsics.areEqual(this.log_id, pushVoipContentV2.log_id) && Intrinsics.areEqual(this.trace_info, pushVoipContentV2.trace_info);
    }

    public int hashCode() {
        Call call = this.call_info;
        int iHashCode = (call == null ? 0 : call.hashCode()) * 31;
        Individual individual = this.individual;
        int iHashCode2 = (iHashCode + (individual == null ? 0 : individual.hashCode())) * 31;
        Context context = this.context;
        int iHashCode3 = context == null ? 0 : context.hashCode();
        long j = this.sequence_id;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        BizInfo bizInfo = this.biz_info;
        int iHashCode4 = (i + (bizInfo == null ? 0 : bizInfo.hashCode())) * 31;
        EBizInfo eBizInfo = this.ebiz_info;
        int iHashCode5 = (((iHashCode4 + (eBizInfo == null ? 0 : eBizInfo.hashCode())) * 31) + this.log_id.hashCode()) * 31;
        TraceInfo traceInfo = this.trace_info;
        return iHashCode5 + (traceInfo != null ? traceInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushVoipContentV2(call_info=");
        sb.append(this.call_info);
        sb.append(", individual=");
        sb.append(this.individual);
        sb.append(", context=");
        sb.append(this.context);
        sb.append(", sequence_id=");
        sb.append(this.sequence_id);
        sb.append(", biz_info=");
        sb.append(this.biz_info);
        sb.append(", ebiz_info=");
        sb.append(this.ebiz_info);
        sb.append(", log_id=");
        sb.append(this.log_id);
        sb.append(", trace_info=");
        sb.append(this.trace_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BizInfo getBiz_info() {
        return this.biz_info;
    }

    public final Call getCall_info() {
        return this.call_info;
    }

    public final Context getContext() {
        return this.context;
    }

    public final EBizInfo getEbiz_info() {
        return this.ebiz_info;
    }

    public final Individual getIndividual() {
        return this.individual;
    }

    public final String getLog_id() {
        return this.log_id;
    }

    public final long getSequence_id() {
        return this.sequence_id;
    }

    public final TraceInfo getTrace_info() {
        return this.trace_info;
    }

    public final Long getSequenceId() {
        return Long.valueOf(this.sequence_id);
    }

    public PushVoipContentV2() {
        this(null, null, null, 0L, null, null, "", null);
    }

    public final Long getCallId() {
        Call call = this.call_info;
        if (call != null) {
            return Long.valueOf(call.getCall_id());
        }
        return null;
    }

    public final long getFromImUid() {
        Individual individual = this.individual;
        if (individual != null) {
            return individual.getFrom_im_user_id();
        }
        return 0L;
    }

    public final String getRoomId() {
        Call call = this.call_info;
        if (call != null) {
            return call.getRoom_id();
        }
        return null;
    }

    public final String getCallIdStr() {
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

    public final int getStatus() {
        Individual individual = this.individual;
        if (individual != null && Integer.valueOf(individual.getStatus()) != null) {
            Individual individual2 = this.individual;
            Intrinsics.checkNotNull(individual2);
            return individual2.getStatus();
        }
        return VoipStatus.VOIP_STATUS_NOT_USED.getValue();
    }

    public final int getType() {
        Call call = this.call_info;
        if (call != null && Integer.valueOf(call.getVoip_type()) != null) {
            Call call2 = this.call_info;
            Intrinsics.checkNotNull(call2);
            return call2.getVoip_type();
        }
        return VoipType.VOIP_TYPE_NOT_USED.getValue();
    }

    public final long getToImUid() {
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
                return participant2.getIm_user_id();
            }
            return 0L;
        }
        return 0L;
    }

    public final void setBiz_info(BizInfo bizInfo) {
        this.biz_info = bizInfo;
    }

    public final void setCall_info(Call call) {
        this.call_info = call;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setEbiz_info(EBizInfo eBizInfo) {
        this.ebiz_info = eBizInfo;
    }

    public final void setIndividual(Individual individual) {
        this.individual = individual;
    }

    public final void setSequence_id(long j) {
        this.sequence_id = j;
    }

    public final void setTrace_info(TraceInfo traceInfo) {
        this.trace_info = traceInfo;
    }

    public final void setLog_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.log_id = str;
    }

    public PushVoipContentV2(Call call, Individual individual, Context context, long j, BizInfo bizInfo, EBizInfo eBizInfo, String log_id, TraceInfo traceInfo) {
        Intrinsics.checkNotNullParameter(log_id, "log_id");
        this.call_info = call;
        this.individual = individual;
        this.context = context;
        this.sequence_id = j;
        this.biz_info = bizInfo;
        this.ebiz_info = eBizInfo;
        this.log_id = log_id;
        this.trace_info = traceInfo;
    }
}
