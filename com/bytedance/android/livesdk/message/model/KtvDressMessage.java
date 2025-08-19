package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2578609wr;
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
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KtvDressMessage extends BaseLiveMessage implements IKtvDressMessage, FlexModel.Delegated<IKtvDressMessage> {
    public static final C2578609wr Companion = new C2578609wr();
    public static final InterfaceC21248117ym<KtvDressMessage> META;
    public static final InterfaceC21252217zR meta_add_dress_content;
    public static final InterfaceC21252217zR meta_change_dress_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_message_type;

    @SerializedName("add_dress_content")
    public AddKTVDressContent _addDressContent;

    @SerializedName("change_dress_content")
    public ChangeKTVDressContent _changeDressContent;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int _messageType;
    public final transient FlexModelDelegate<IKtvDressMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IKtvDressMessage
    public AddKTVDressContent getAddDressContent() {
        return this._addDressContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvDressMessage
    public ChangeKTVDressContent getChangeDressContent() {
        return this._changeDressContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvDressMessage
    public int getMessageType() {
        return this._messageType;
    }

    public final AddKTVDressContent get_addDressContent() {
        return this._addDressContent;
    }

    public final ChangeKTVDressContent get_changeDressContent() {
        return this._changeDressContent;
    }

    public final int get_messageType() {
        return this._messageType;
    }

    public void setAddDressContent(AddKTVDressContent addKTVDressContent) {
        this._addDressContent = addKTVDressContent;
    }

    public void setChangeDressContent(ChangeKTVDressContent changeKTVDressContent) {
        this._changeDressContent = changeKTVDressContent;
    }

    public void setMessageType(int i) {
        this._messageType = i;
    }

    public final void set_addDressContent(AddKTVDressContent addKTVDressContent) {
        this._addDressContent = addKTVDressContent;
    }

    public final void set_changeDressContent(ChangeKTVDressContent changeKTVDressContent) {
        this._changeDressContent = changeKTVDressContent;
    }

    public final void set_messageType(int i) {
        this._messageType = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKtvDressMessage> getDelegate() {
        return this.delegate;
    }

    public KtvDressMessage() {
        this.type = MessageType.KTV_DRESS_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvDressMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C260330A2a.LIZJ, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("add_dress_content", 3, new C21247617yh("webcast.im.AddKTVDressContent"), AFLambdaS301S0000000_5.get$arr$(1623));
        meta_add_dress_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("change_dress_content", 4, new C21247617yh("webcast.im.ChangeKTVDressContent"), AFLambdaS301S0000000_5.get$arr$(1624));
        meta_change_dress_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1625));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvDressMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvDressMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(KtvDressMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKtvDressMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvDressMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKtvDressMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvDressMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvDressMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.KTV_DRESS_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvDressMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
