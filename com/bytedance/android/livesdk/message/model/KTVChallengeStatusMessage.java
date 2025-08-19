package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2568309vC;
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
public final class KTVChallengeStatusMessage extends BaseLiveMessage implements IKTVChallengeStatusMessage, FlexModel.Delegated<IKTVChallengeStatusMessage> {
    public static final C2568309vC Companion = new C2568309vC();
    public static final InterfaceC21248117ym<KTVChallengeStatusMessage> META;
    public static final InterfaceC21252217zR meta_challenge_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_countdown_second;
    public static final InterfaceC21252217zR meta_current_score;
    public static final InterfaceC21252217zR meta_emoji_location;
    public static final InterfaceC21252217zR meta_gift_type;
    public static final InterfaceC21252217zR meta_increment_duration_second;
    public static final InterfaceC21252217zR meta_ktv_challenge_type;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_target_duration_second;
    public static final InterfaceC21252217zR meta_target_score;

    @SerializedName("challenge_id")
    public long _challengeId;

    @SerializedName("countdown_second")
    public long _countdown;

    @SerializedName("current_score")
    public long _currentScore;

    @SerializedName("increment_duration_second")
    public long _durationIncrement;

    @SerializedName("emoji_location")
    public Long _emoji_location;

    @SerializedName("gift_type")
    public Long _gift_type;

    @SerializedName("ktv_challenge_type")
    public Integer _ktvChallengeType;

    @SerializedName("status")
    public long _status;

    @SerializedName("target_duration_second")
    public long _targetDuration;

    @SerializedName("target_score")
    public long _targetScore;
    public final transient FlexModelDelegate<IKTVChallengeStatusMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public long getChallengeId() {
        return this._challengeId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public long getCountdown() {
        return this._countdown;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public long getCurrentScore() {
        return this._currentScore;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public long getDurationIncrement() {
        return this._durationIncrement;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public Long getEmoji_location() {
        return this._emoji_location;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public Long getGift_type() {
        return this._gift_type;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public Integer getKtvChallengeType() {
        return this._ktvChallengeType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public long getStatus() {
        return this._status;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public long getTargetDuration() {
        return this._targetDuration;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage
    public long getTargetScore() {
        return this._targetScore;
    }

    public final long get_challengeId() {
        return this._challengeId;
    }

    public final long get_countdown() {
        return this._countdown;
    }

    public final long get_currentScore() {
        return this._currentScore;
    }

    public final long get_durationIncrement() {
        return this._durationIncrement;
    }

    public final Long get_emoji_location() {
        return this._emoji_location;
    }

    public final Long get_gift_type() {
        return this._gift_type;
    }

    public final Integer get_ktvChallengeType() {
        return this._ktvChallengeType;
    }

    public final long get_status() {
        return this._status;
    }

    public final long get_targetDuration() {
        return this._targetDuration;
    }

    public final long get_targetScore() {
        return this._targetScore;
    }

    public void setChallengeId(long j) {
        this._challengeId = j;
    }

    public void setCountdown(long j) {
        this._countdown = j;
    }

    public void setCurrentScore(long j) {
        this._currentScore = j;
    }

    public void setDurationIncrement(long j) {
        this._durationIncrement = j;
    }

    public void setEmoji_location(Long l) {
        this._emoji_location = l;
    }

    public void setGift_type(Long l) {
        this._gift_type = l;
    }

    public void setKtvChallengeType(Integer num) {
        this._ktvChallengeType = num;
    }

    public void setStatus(long j) {
        this._status = j;
    }

    public void setTargetDuration(long j) {
        this._targetDuration = j;
    }

    public void setTargetScore(long j) {
        this._targetScore = j;
    }

    public final void set_challengeId(long j) {
        this._challengeId = j;
    }

    public final void set_countdown(long j) {
        this._countdown = j;
    }

    public final void set_currentScore(long j) {
        this._currentScore = j;
    }

    public final void set_durationIncrement(long j) {
        this._durationIncrement = j;
    }

    public final void set_emoji_location(Long l) {
        this._emoji_location = l;
    }

    public final void set_gift_type(Long l) {
        this._gift_type = l;
    }

    public final void set_ktvChallengeType(Integer num) {
        this._ktvChallengeType = num;
    }

    public final void set_status(long j) {
        this._status = j;
    }

    public final void set_targetDuration(long j) {
        this._targetDuration = j;
    }

    public final void set_targetScore(long j) {
        this._targetScore = j;
    }

    /* loaded from: classes46.dex */
    public enum EmojiLocation {
        UNKOWN(0),
        Left(1),
        Right(2);

        public long value;

        public final long getValue() {
            return this.value;
        }

        public final void setValue(long j) {
            this.value = j;
        }

        EmojiLocation(long j) {
            this.value = j;
        }
    }

    /* loaded from: classes46.dex */
    public enum GiftType {
        UNKOWN(0),
        INCREASINGSCOREGIFT(1),
        DEDUCTINGSCOREGIFT(2);

        public long value;

        public final long getValue() {
            return this.value;
        }

        public final void setValue(long j) {
            this.value = j;
        }

        GiftType(long j) {
            this.value = j;
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKTVChallengeStatusMessage> getDelegate() {
        return this.delegate;
    }

    public KTVChallengeStatusMessage() {
        this.type = MessageType.KTV_CHALLENGE_STATUS_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKTVChallengeStatusMessage.class, this);
        this._status = -1L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{challengeId=");
        sb.append(getChallengeId());
        sb.append(", status=");
        sb.append(getStatus());
        sb.append(", current_score=");
        sb.append(getCurrentScore());
        sb.append("}, target_score=");
        sb.append(getTargetScore());
        sb.append(", countdown=");
        sb.append(getCountdown());
        sb.append(", target_duration=");
        sb.append(getTargetDuration());
        sb.append(", duration_increment=");
        sb.append(getDurationIncrement());
        sb.append(", emoji:");
        sb.append(getEmoji_location());
        sb.append(",giftType:");
        sb.append(getGift_type());
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("challenge_id", 2, c0a2z, null);
        meta_challenge_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 3, c0a2z, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("current_score", 4, c0a2z, null);
        meta_current_score = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("target_score", 5, c0a2z, null);
        meta_target_score = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("countdown_second", 6, c0a2z, null);
        meta_countdown_second = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("target_duration_second", 7, c0a2z, null);
        meta_target_duration_second = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("increment_duration_second", 8, c0a2z, null);
        meta_increment_duration_second = c21247917yk7;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("gift_type", 9, c260330A2a, null);
        meta_gift_type = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("emoji_location", 10, c260330A2a, null);
        meta_emoji_location = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("ktv_challenge_type", 11, c260330A2a, null);
        meta_ktv_challenge_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1597));
        meta_common = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk11, c21247917yk, c21247917yk10, c21247917yk3, c21247917yk4, c21247917yk6, c21247917yk9, c21247917yk8, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KTVChallengeStatusMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KTVChallengeStatusMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(KTVChallengeStatusMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKTVChallengeStatusMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKTVChallengeStatusMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKTVChallengeStatusMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KTVChallengeStatusMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.KTV_CHALLENGE_STATUS_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKTVChallengeStatusMessage.class, this);
        this._status = -1L;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
