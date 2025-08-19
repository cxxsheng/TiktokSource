package com.bytedance.android.livesdkapi.depend.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2534709pm;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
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

@ProtoMessage("webcast.im.PaidLiveTypeModifyMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class WebcastPaidLiveTypeModifyMessage extends BaseLiveMessage implements IPaidLiveTypeModifyMessage, FlexModel.Delegated<IPaidLiveTypeModifyMessage> {
    public static final C2534709pm Companion = new C2534709pm();
    public static final InterfaceC21248117ym<WebcastPaidLiveTypeModifyMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_paid_live_type_modify_data;
    public final transient FlexModelDelegate<IPaidLiveTypeModifyMessage> delegate;

    @SerializedName("paid_live_type_modify_data")
    public PaidLiveTypeModifyData paidLiveModifyData;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IPaidLiveTypeModifyMessage> getDelegate() {
        return this.delegate;
    }

    public WebcastPaidLiveTypeModifyMessage() {
        this.delegate = new FlexModelDelegate<>(IPaidLiveTypeModifyMessage.class, this);
        this.type = MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("paid_live_type_modify_data", 2, new C21247617yh("webcast.im.PaidLiveTypeModifyData"), AFLambdaS301S0000000_5.get$arr$(2472));
        meta_paid_live_type_modify_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2471));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WebcastPaidLiveTypeModifyMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PaidLiveTypeModifyMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(WebcastPaidLiveTypeModifyMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPaidLiveTypeModifyMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPaidLiveTypeModifyMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebcastPaidLiveTypeModifyMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.delegate = new FlexModelDelegate<>(IPaidLiveTypeModifyMessage.class, this);
        this.type = MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
