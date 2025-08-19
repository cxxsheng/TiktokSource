package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09OK;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GiftPlayEventMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IGiftPlayEventMessage>, IGiftPlayEventMessage {
    public static final C09OK Companion = new C09OK();
    public static final InterfaceC21248117ym<GiftPlayEventMessage> META;
    public static final InterfaceC21252217zR meta_biz_type;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_pet_effect_info;

    @SerializedName("biz_type")
    public int _bizType;

    @SerializedName("pet_effect_info")
    public List<? extends IPetEffectInfo> _petEffectInfo;
    public final transient FlexModelDelegate<IGiftPlayEventMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IGiftPlayEventMessage
    public int getBizType() {
        return this._bizType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftPlayEventMessage
    public List<IPetEffectInfo> getPetEffectInfo() {
        return this._petEffectInfo;
    }

    public final int get_bizType() {
        return this._bizType;
    }

    public final List<IPetEffectInfo> get_petEffectInfo() {
        return this._petEffectInfo;
    }

    public final void set_bizType(int i) {
        this._bizType = i;
    }

    public final void set_petEffectInfo(List<? extends IPetEffectInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._petEffectInfo = value;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGiftPlayEventMessage> getDelegate() {
        return this.delegate;
    }

    public GiftPlayEventMessage() {
        this.type = MessageType.GIFT_PLAY_EVENT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGiftPlayEventMessage.class, this);
        this._petEffectInfo = new ArrayList();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("biz_type", 2, C260330A2a.LIZJ, null);
        meta_biz_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pet_effect_info", 3, new C1607280rop(new C21247617yh("webcast.data.PetEffectInfo")), AFLambdaS301S0000000_5.get$arr$(1519));
        meta_pet_effect_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1518));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftPlayEventMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftPlayEventMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(GiftPlayEventMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftPlayEventMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftPlayEventMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftPlayEventMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GIFT_PLAY_EVENT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGiftPlayEventMessage.class, this);
        this._petEffectInfo = new ArrayList();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
