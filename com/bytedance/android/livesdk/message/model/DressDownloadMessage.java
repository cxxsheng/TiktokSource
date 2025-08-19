package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09OF;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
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
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.DressAssetMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class DressDownloadMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IDressDownloadMessage>, IDressDownloadMessage {
    public static final C09OF Companion = new C09OF();
    public static final InterfaceC21248117ym<DressDownloadMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_dress_id;

    @SerializedName("dress_id")
    public List<String> _dressIds;
    public final transient FlexModelDelegate<IDressDownloadMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IDressDownloadMessage
    public List<String> getDressIds() {
        return this._dressIds;
    }

    public final List<String> get_dressIds() {
        return this._dressIds;
    }

    public void setDressIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._dressIds = list;
    }

    public final void set_dressIds(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._dressIds = value;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IDressDownloadMessage> getDelegate() {
        return this.delegate;
    }

    public DressDownloadMessage() {
        this.type = MessageType.DRESS_DOWNLOAD_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IDressDownloadMessage.class, this);
        this._dressIds = CollectionsKt__CollectionsKt.emptyList();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("dress_id", 2, new C1607280rop(C260390A2g.LIZJ), null);
        meta_dress_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1445));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DressDownloadMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DressAssetMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(DressDownloadMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IDressDownloadMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IDressDownloadMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DressDownloadMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.DRESS_DOWNLOAD_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IDressDownloadMessage.class, this);
        this._dressIds = CollectionsKt__CollectionsKt.emptyList();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
