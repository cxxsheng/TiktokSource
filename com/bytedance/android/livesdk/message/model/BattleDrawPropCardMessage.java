package com.bytedance.android.livesdk.message.model;

import X.C09O5;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.BattleDrawPropMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class BattleDrawPropCardMessage extends BaseLiveMessage implements IBattleDrawPropCardMessage, FlexModel.Delegated<IBattleDrawPropCardMessage> {
    public static final C09O5 Companion = new C09O5();
    public static final InterfaceC21248117ym<BattleDrawPropCardMessage> META;
    public static final InterfaceC21252217zR meta_animation;
    public static final InterfaceC21252217zR meta_battle_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_prop_id;
    public static final InterfaceC21252217zR meta_reason;
    public static final InterfaceC21252217zR meta_status;

    @SerializedName("animation")
    public IImageModel _animation;

    @SerializedName("battle_id")
    public long _battleId;

    @SerializedName("prop_id")
    public long _id;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public int _reason;

    @SerializedName("status")
    public int _status;
    public final transient FlexModelDelegate<IBattleDrawPropCardMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public IImageModel getAnimation() {
        return this._animation;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public long getBattleId() {
        return this._battleId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public long getId() {
        return this._id;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public int getReason() {
        return this._reason;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public int getStatus() {
        return this._status;
    }

    public final IImageModel get_animation() {
        return this._animation;
    }

    public final long get_battleId() {
        return this._battleId;
    }

    public final long get_id() {
        return this._id;
    }

    public final int get_reason() {
        return this._reason;
    }

    public final int get_status() {
        return this._status;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public void setAnimation(IImageModel iImageModel) {
        this._animation = iImageModel;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public void setBattleId(long j) {
        this._battleId = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public void setId(long j) {
        this._id = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public void setReason(int i) {
        this._reason = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public void setStatus(int i) {
        this._status = i;
    }

    public final void set_animation(IImageModel iImageModel) {
        this._animation = iImageModel;
    }

    public final void set_battleId(long j) {
        this._battleId = j;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public final void set_reason(int i) {
        this._reason = i;
    }

    public final void set_status(int i) {
        this._status = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IBattleDrawPropCardMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage, X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return getBaseMessage();
    }

    public BattleDrawPropCardMessage() {
        this.type = MessageType.BATTLE_DRAW_PROP_CARD_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IBattleDrawPropCardMessage.class, this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 2, c260330A2a, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushCommandMessage.KEY_REASON, 3, c260330A2a, null);
        meta_reason = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("animation", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1332));
        meta_animation = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("prop_id", 5, c0a2z, null);
        meta_prop_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("battle_id", 6, c0a2z, null);
        meta_battle_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1333));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BattleDrawPropCardMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleDrawPropMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(BattleDrawPropCardMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        setBaseMessage(iCommonMessageData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBattleDrawPropCardMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBattleDrawPropCardMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BattleDrawPropCardMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.BATTLE_DRAW_PROP_CARD_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IBattleDrawPropCardMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
