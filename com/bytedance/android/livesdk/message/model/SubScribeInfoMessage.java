package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09PO;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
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

@ProtoMessage("webcast.im.SubscribeInfoMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class SubScribeInfoMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ISubscribeInfoMessage>, ISubscribeInfoMessage {
    public static final C09PO Companion = new C09PO();
    public static final InterfaceC21248117ym<SubScribeInfoMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_is_member;

    @SerializedName("is_member")
    public boolean _isMember;
    public final transient FlexModelDelegate<ISubscribeInfoMessage> delegate;

    public final boolean get_isMember() {
        return this._isMember;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISubscribeInfoMessage
    public boolean isMember() {
        return this._isMember;
    }

    public void setMember(boolean z) {
        this._isMember = z;
    }

    public final void set_isMember(boolean z) {
        this._isMember = z;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ISubscribeInfoMessage> getDelegate() {
        return this.delegate;
    }

    public SubScribeInfoMessage() {
        setType(MessageType.SUBSCRIBE_INFO);
        this.delegate = new FlexModelDelegate<>(ISubscribeInfoMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("is_member", 2, C260360A2d.LIZJ, null);
        meta_is_member = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2202));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SubScribeInfoMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SubscribeInfoMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(SubScribeInfoMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISubscribeInfoMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISubscribeInfoMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SubScribeInfoMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        setType(MessageType.SUBSCRIBE_INFO);
        this.delegate = new FlexModelDelegate<>(ISubscribeInfoMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
