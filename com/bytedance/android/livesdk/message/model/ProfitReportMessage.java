package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09PI;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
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

@ProtoMessage("webcast.im.ProfitReportMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ProfitReportMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IProfitReportMessage>, IProfitReportMessage {
    public static final C09PI Companion = new C09PI();
    public static final InterfaceC21248117ym<ProfitReportMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_profit_check_config;

    @SerializedName("profit_check_config")
    public ProfitCheckConfig _profitCheckConfig;
    public final transient FlexModelDelegate<IProfitReportMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IProfitReportMessage
    public ProfitCheckConfig getProfitCheckConfig() {
        return this._profitCheckConfig;
    }

    public final ProfitCheckConfig get_profitCheckConfig() {
        return this._profitCheckConfig;
    }

    @Override // com.bytedance.android.livesdk.message.model.IProfitReportMessage
    public void setProfitCheckConfig(ProfitCheckConfig profitCheckConfig) {
        this._profitCheckConfig = profitCheckConfig;
    }

    public final void set_profitCheckConfig(ProfitCheckConfig profitCheckConfig) {
        this._profitCheckConfig = profitCheckConfig;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IProfitReportMessage> getDelegate() {
        return this.delegate;
    }

    public ProfitReportMessage() {
        this.type = MessageType.PROFIT_REPORT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IProfitReportMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("profit_check_config", 2, new C21247617yh("webcast.data.ProfitCheckConfig"), AFLambdaS301S0000000_5.get$arr$(2051));
        meta_profit_check_config = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2050));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProfitReportMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ProfitReportMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ProfitReportMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IProfitReportMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IProfitReportMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfitReportMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.PROFIT_REPORT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IProfitReportMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
