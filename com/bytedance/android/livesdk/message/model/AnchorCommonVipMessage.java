package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2405209Nv;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.AnchorCommonVip;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.MemberEntranceUpdateMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AnchorCommonVipMessage extends AbstractC2434109Yy implements IAnchorCommonVipMessage, FlexModel.Delegated<IAnchorCommonVipMessage> {
    public static final C2405209Nv Companion = new C2405209Nv();
    public static final InterfaceC21248117ym<AnchorCommonVipMessage> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_member_entrance_info;

    @SerializedName("action_type")
    public int _actionType;

    @SerializedName("member_entrance_info")
    public AnchorCommonVip _anchorCommonVip;
    public final transient FlexModelDelegate<IAnchorCommonVipMessage> delegate;

    public final int getActionType() {
        return this._actionType;
    }

    public final AnchorCommonVip getAnchorCommonVip() {
        return this._anchorCommonVip;
    }

    public final int get_actionType() {
        return this._actionType;
    }

    public final AnchorCommonVip get_anchorCommonVip() {
        return this._anchorCommonVip;
    }

    public final void setActionType(int i) {
        this._actionType = i;
    }

    public final void setAnchorCommonVip(AnchorCommonVip anchorCommonVip) {
        this._anchorCommonVip = anchorCommonVip;
    }

    public final void set_actionType(int i) {
        this._actionType = i;
    }

    public final void set_anchorCommonVip(AnchorCommonVip anchorCommonVip) {
        this._anchorCommonVip = anchorCommonVip;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IAnchorCommonVipMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAnchorCommonVipMessage
    public int actionType() {
        return getActionType();
    }

    @Override // com.bytedance.android.livesdk.message.model.IAnchorCommonVipMessage
    public AnchorCommonVip vipInfo() {
        return getAnchorCommonVip();
    }

    public AnchorCommonVipMessage() {
        this.delegate = new FlexModelDelegate<>(IAnchorCommonVipMessage.class, this);
        this.type = MessageType.ANCHOR_COMMON_VIP_MESSAGE;
        this._actionType = -1;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("action_type", 2, C0A2Z.LIZJ, null);
        meta_action_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("member_entrance_info", 3, new C21247617yh("webcast.data.MemberEntranceInfo"), AFLambdaS301S0000000_5.get$arr$(1283));
        meta_member_entrance_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1282));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorCommonVipMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MemberEntranceUpdateMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AnchorCommonVipMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IAnchorCommonVipMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAnchorCommonVipMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IAnchorCommonVipMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAnchorCommonVipMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorCommonVipMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.delegate = new FlexModelDelegate<>(IAnchorCommonVipMessage.class, this);
        this.type = MessageType.ANCHOR_COMMON_VIP_MESSAGE;
        this._actionType = -1;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
