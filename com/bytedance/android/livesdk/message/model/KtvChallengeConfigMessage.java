package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2484109hc;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KtvChallengeConfigMessage extends BaseLiveMessage implements IKtvChallengeConfigMessage, FlexModel.Delegated<IKtvChallengeConfigMessage> {
    public static final C2484109hc Companion = new C2484109hc();
    public static final InterfaceC21248117ym<KtvChallengeConfigMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_ktv_challenge_type;
    public static final InterfaceC21252217zR meta_switch_status;
    public static final InterfaceC21252217zR meta_target_duration_second;
    public static final InterfaceC21252217zR meta_target_score;

    @SerializedName("ktv_challenge_type")
    public Integer _ktvChallengeType;

    @SerializedName("switch_status")
    public long _switchStatus;

    @SerializedName("target_duration_second")
    public long _targetDurationSecond;

    @SerializedName("target_score")
    public long _targetScore;
    public final transient FlexModelDelegate<IKtvChallengeConfigMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IKtvChallengeConfigMessage
    public Integer getKtvChallengeType() {
        return this._ktvChallengeType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChallengeConfigMessage
    public long getSwitchStatus() {
        return this._switchStatus;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChallengeConfigMessage
    public long getTargetDurationSecond() {
        return this._targetDurationSecond;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChallengeConfigMessage
    public long getTargetScore() {
        return this._targetScore;
    }

    public final Integer get_ktvChallengeType() {
        return this._ktvChallengeType;
    }

    public final long get_switchStatus() {
        return this._switchStatus;
    }

    public final long get_targetDurationSecond() {
        return this._targetDurationSecond;
    }

    public final long get_targetScore() {
        return this._targetScore;
    }

    public void setKtvChallengeType(Integer num) {
        this._ktvChallengeType = num;
    }

    public void setSwitchStatus(long j) {
        this._switchStatus = j;
    }

    public void setTargetDurationSecond(long j) {
        this._targetDurationSecond = j;
    }

    public void setTargetScore(long j) {
        this._targetScore = j;
    }

    public final void set_ktvChallengeType(Integer num) {
        this._ktvChallengeType = num;
    }

    public final void set_switchStatus(long j) {
        this._switchStatus = j;
    }

    public final void set_targetDurationSecond(long j) {
        this._targetDurationSecond = j;
    }

    public final void set_targetScore(long j) {
        this._targetScore = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKtvChallengeConfigMessage> getDelegate() {
        return this.delegate;
    }

    public KtvChallengeConfigMessage() {
        this.type = MessageType.KTV_CHALLENGE_CONFIG_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvChallengeConfigMessage.class, this);
        this._switchStatus = -1L;
        this._targetScore = -1L;
        this._targetDurationSecond = -1L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch_status=");
        sb.append(getSwitchStatus());
        sb.append(", target_score=");
        sb.append(getTargetScore());
        sb.append(", target_duration_second=");
        sb.append(getTargetDurationSecond());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("switch_status", 2, c0a2z, null);
        meta_switch_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("target_score", 3, c0a2z, null);
        meta_target_score = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("target_duration_second", 4, c0a2z, null);
        meta_target_duration_second = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ktv_challenge_type", 5, C260330A2a.LIZJ, null);
        meta_ktv_challenge_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1600));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvChallengeConfigMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvChallengeConfigMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(KtvChallengeConfigMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKtvChallengeConfigMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvChallengeConfigMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKtvChallengeConfigMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvChallengeConfigMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvChallengeConfigMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.KTV_CHALLENGE_CONFIG_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvChallengeConfigMessage.class, this);
        this._switchStatus = -1L;
        this._targetScore = -1L;
        this._targetDurationSecond = -1L;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
