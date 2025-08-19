package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09PE;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class LiveplaysHonorMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILiveplaysHonorMessage>, ILiveplaysHonorMessage {
    public static final C09PE Companion = new C09PE();
    public static final InterfaceC21248117ym<LiveplaysHonorMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_honor_info_list;

    @SerializedName("honor_info_list")
    public List<? extends ILiveplaysHonorInfo> _honorInfos;
    public final transient FlexModelDelegate<ILiveplaysHonorMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ILiveplaysHonorMessage
    public List<ILiveplaysHonorInfo> getHonorInfos() {
        return this._honorInfos;
    }

    public final List<ILiveplaysHonorInfo> get_honorInfos() {
        return this._honorInfos;
    }

    public final void set_honorInfos(List<? extends ILiveplaysHonorInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._honorInfos = value;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILiveplaysHonorMessage> getDelegate() {
        return this.delegate;
    }

    public LiveplaysHonorMessage() {
        this.type = MessageType.OPEN_PLATFORM_LIVE_PLAY_HONOR_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILiveplaysHonorMessage.class, this);
        this._honorInfos = new ArrayList();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("honor_info_list", 2, new C1607280rop(new C21247617yh("webcast.im.HonorInfo")), AFLambdaS301S0000000_5.get$arr$(1954));
        meta_honor_info_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1953));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveplaysHonorMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LiveplaysHonorMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LiveplaysHonorMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILiveplaysHonorMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILiveplaysHonorMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveplaysHonorMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.OPEN_PLATFORM_LIVE_PLAY_HONOR_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILiveplaysHonorMessage.class, this);
        this._honorInfos = new ArrayList();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
