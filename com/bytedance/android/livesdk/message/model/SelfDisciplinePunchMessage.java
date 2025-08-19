package com.bytedance.android.livesdk.message.model;

import X.C09PN;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.SelfDisciplinePunchMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class SelfDisciplinePunchMessage extends BaseLiveMessage implements ISelfDisciplinePunchMessage, FlexModel.Delegated<ISelfDisciplinePunchMessage> {
    public static final C09PN Companion = new C09PN();
    public static final InterfaceC21248117ym<SelfDisciplinePunchMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_punch_duration;
    public static final InterfaceC21252217zR meta_punch_status;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_to_user_id;
    public static final InterfaceC21252217zR meta_toast_text;

    @SerializedName("msg_type")
    public int _msgType;

    @SerializedName("punch_duration")
    public long _punchDuration;

    @SerializedName("start_time")
    public long _punchStartTime;

    @SerializedName("punch_status")
    public int _punchStatus;

    @SerializedName("toast_text")
    public String _toastString;

    @SerializedName("to_user_id")
    public long _userId;
    public final transient FlexModelDelegate<ISelfDisciplinePunchMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage
    public int getMsgType() {
        return this._msgType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage
    public long getPunchDuration() {
        return this._punchDuration;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage
    public long getPunchStartTime() {
        return this._punchStartTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage
    public int getPunchStatus() {
        return this._punchStatus;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage
    public String getToastString() {
        return this._toastString;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage
    public long getUserId() {
        return this._userId;
    }

    public final int get_msgType() {
        return this._msgType;
    }

    public final long get_punchDuration() {
        return this._punchDuration;
    }

    public final long get_punchStartTime() {
        return this._punchStartTime;
    }

    public final int get_punchStatus() {
        return this._punchStatus;
    }

    public final String get_toastString() {
        return this._toastString;
    }

    public final long get_userId() {
        return this._userId;
    }

    public void setMsgType(int i) {
        this._msgType = i;
    }

    public void setPunchDuration(long j) {
        this._punchDuration = j;
    }

    public void setPunchStartTime(long j) {
        this._punchStartTime = j;
    }

    public void setPunchStatus(int i) {
        this._punchStatus = i;
    }

    public void setToastString(String str) {
        this._toastString = str;
    }

    public void setUserId(long j) {
        this._userId = j;
    }

    public final void set_msgType(int i) {
        this._msgType = i;
    }

    public final void set_punchDuration(long j) {
        this._punchDuration = j;
    }

    public final void set_punchStartTime(long j) {
        this._punchStartTime = j;
    }

    public final void set_punchStatus(int i) {
        this._punchStatus = i;
    }

    public final void set_toastString(String str) {
        this._toastString = str;
    }

    public final void set_userId(long j) {
        this._userId = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ISelfDisciplinePunchMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage
    public long messageId() {
        return getMessageId();
    }

    public SelfDisciplinePunchMessage() {
        this.type = MessageType.SELF_DISCIPLINE_PUNCH_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ISelfDisciplinePunchMessage.class, this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, c260330A2a, null);
        meta_msg_type = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("to_user_id", 3, c0a2z, null);
        meta_to_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("start_time", 4, c0a2z, null);
        meta_start_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("punch_duration", 5, c0a2z, null);
        meta_punch_duration = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("toast_text", 6, C260390A2g.LIZJ, null);
        meta_toast_text = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("punch_status", 7, c260330A2a, null);
        meta_punch_status = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2182));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SelfDisciplinePunchMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SelfDisciplinePunchMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(SelfDisciplinePunchMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISelfDisciplinePunchMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISelfDisciplinePunchMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelfDisciplinePunchMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.SELF_DISCIPLINE_PUNCH_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ISelfDisciplinePunchMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
