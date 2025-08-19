package com.bytedance.android.livesdk.message.model;

import X.C09P1;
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

@ProtoMessage("webcast.im.LinkmicProfitEggMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicProfitEggMessage extends BaseLiveMessage implements ILinkmicProfitEggMessage, FlexModel.Delegated<ILinkmicProfitEggMessage> {
    public static final C09P1 Companion = new C09P1();
    public static final InterfaceC21248117ym<LinkmicProfitEggMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_contribute_content;
    public static final InterfaceC21252217zR meta_egg_info;
    public static final InterfaceC21252217zR meta_msg_type;

    @SerializedName("contribute_content")
    public ILinkmicProfitEggContributeContent _contributeContent;

    @SerializedName("egg_info")
    public LinkmicProfitRoomEggInfo _eggInfo;

    @SerializedName("msg_type")
    public int _msgType;
    public final transient FlexModelDelegate<ILinkmicProfitEggMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggMessage
    public ILinkmicProfitEggContributeContent getContributeContent() {
        return this._contributeContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggMessage
    public LinkmicProfitRoomEggInfo getEggInfo() {
        return this._eggInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggMessage
    public int getMsgType() {
        return this._msgType;
    }

    public final ILinkmicProfitEggContributeContent get_contributeContent() {
        return this._contributeContent;
    }

    public final LinkmicProfitRoomEggInfo get_eggInfo() {
        return this._eggInfo;
    }

    public final int get_msgType() {
        return this._msgType;
    }

    public void setContributeContent(ILinkmicProfitEggContributeContent iLinkmicProfitEggContributeContent) {
        this._contributeContent = iLinkmicProfitEggContributeContent;
    }

    public void setEggInfo(LinkmicProfitRoomEggInfo linkmicProfitRoomEggInfo) {
        this._eggInfo = linkmicProfitRoomEggInfo;
    }

    public void setMsgType(int i) {
        this._msgType = i;
    }

    public final void set_contributeContent(ILinkmicProfitEggContributeContent iLinkmicProfitEggContributeContent) {
        this._contributeContent = iLinkmicProfitEggContributeContent;
    }

    public final void set_eggInfo(LinkmicProfitRoomEggInfo linkmicProfitRoomEggInfo) {
        this._eggInfo = linkmicProfitRoomEggInfo;
    }

    public final void set_msgType(int i) {
        this._msgType = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkmicProfitEggMessage> getDelegate() {
        return this.delegate;
    }

    public LinkmicProfitEggMessage() {
        this.type = MessageType.LINK_PROFIT_EGG_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicProfitEggMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("egg_info", 3, new C21247617yh("webcast.data.LinkmicProfitRoomEggInfo"), AFLambdaS301S0000000_5.get$arr$(1918));
        meta_egg_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("contribute_content", 4, new C21247617yh("webcast.im.LinkmicProfitEggContributeContent"), AFLambdaS301S0000000_5.get$arr$(1917));
        meta_contribute_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1916));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicProfitEggMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicProfitEggMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkmicProfitEggMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicProfitEggMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicProfitEggMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicProfitEggMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_PROFIT_EGG_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicProfitEggMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
