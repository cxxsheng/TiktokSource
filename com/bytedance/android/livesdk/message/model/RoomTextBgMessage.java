package com.bytedance.android.livesdk.message.model;

import X.C09PM;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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

@ProtoMessage("webcast.im.RoomTextBgMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomTextBgMessage extends BaseLiveMessage implements IRoomTextBgMessage, FlexModel.Delegated<IRoomTextBgMessage> {
    public static final C09PM Companion = new C09PM();
    public static final InterfaceC21248117ym<RoomTextBgMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_placeholder;
    public static final InterfaceC21252217zR meta_text_bg;

    @SerializedName("placeholder")
    public long _placeholder;

    @SerializedName("text_bg")
    public RoomTextBg _textBg;
    public final transient FlexModelDelegate<IRoomTextBgMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IRoomTextBgMessage
    public long getPlaceholder() {
        return this._placeholder;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRoomTextBgMessage
    public RoomTextBg getTextBg() {
        return this._textBg;
    }

    public final long get_placeholder() {
        return this._placeholder;
    }

    public final RoomTextBg get_textBg() {
        return this._textBg;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRoomTextBgMessage
    public void setPlaceholder(long j) {
        this._placeholder = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRoomTextBgMessage
    public void setTextBg(RoomTextBg roomTextBg) {
        this._textBg = roomTextBg;
    }

    public final void set_placeholder(long j) {
        this._placeholder = j;
    }

    public final void set_textBg(RoomTextBg roomTextBg) {
        this._textBg = roomTextBg;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IRoomTextBgMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRoomTextBgMessage
    public long getMessageIdFlex() {
        return getMessageId();
    }

    @Override // com.bytedance.android.livesdk.message.model.IRoomTextBgMessage
    public String getWrdsSubKeyFlex() {
        return getWRDSSubKey();
    }

    public RoomTextBgMessage() {
        this.type = MessageType.ROOM_TEXT_BG_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IRoomTextBgMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("text_bg", 2, new C21247617yh("webcast.im.RoomTextBg"), AFLambdaS301S0000000_5.get$arr$(2153));
        meta_text_bg = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("placeholder", 3, C0A2Z.LIZJ, null);
        meta_placeholder = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2152));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomTextBgMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomTextBgMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(RoomTextBgMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IRoomTextBgMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IRoomTextBgMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IRoomTextBgMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IRoomTextBgMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomTextBgMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ROOM_TEXT_BG_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IRoomTextBgMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
