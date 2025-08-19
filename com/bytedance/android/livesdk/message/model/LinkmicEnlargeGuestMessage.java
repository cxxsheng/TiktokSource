package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2407209Op;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestChangeUserContent;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOffContent;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicEnlargeGuestMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicEnlargeGuestMessage extends BaseLiveMessage implements ILinkmicEnlargeGuestMessage, FlexModel.Delegated<ILinkmicEnlargeGuestMessage> {
    public static final C2407209Op Companion = new C2407209Op();
    public static final InterfaceC21248117ym<LinkmicEnlargeGuestMessage> META;
    public static final InterfaceC21252217zR meta_change_user_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_play_modes;
    public static final InterfaceC21252217zR meta_turn_off_content;
    public static final InterfaceC21252217zR meta_turn_on_content;

    @SerializedName("change_user_content")
    public LinkmicEnlargeGuestChangeUserContent _change_user_content;

    @SerializedName("msg_type")
    public int _msg_type;

    @SerializedName("play_modes")
    public List<Integer> _play_modes;

    @SerializedName("turn_off_content")
    public LinkmicEnlargeGuestTurnOffContent _turn_off_content;

    @SerializedName("turn_on_content")
    public LinkmicEnlargeGuestTurnOnContent _turn_on_content;
    public final transient FlexModelDelegate<ILinkmicEnlargeGuestMessage> delegate;

    @Override // com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage
    public LinkmicEnlargeGuestChangeUserContent getChange_user_content() {
        return this._change_user_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage
    public int getMsg_type() {
        return this._msg_type;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage
    public List<Integer> getPlay_modes() {
        return this._play_modes;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage
    public LinkmicEnlargeGuestTurnOffContent getTurn_off_content() {
        return this._turn_off_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage
    public LinkmicEnlargeGuestTurnOnContent getTurn_on_content() {
        return this._turn_on_content;
    }

    public final LinkmicEnlargeGuestChangeUserContent get_change_user_content() {
        return this._change_user_content;
    }

    public final int get_msg_type() {
        return this._msg_type;
    }

    public final List<Integer> get_play_modes() {
        return this._play_modes;
    }

    public final LinkmicEnlargeGuestTurnOffContent get_turn_off_content() {
        return this._turn_off_content;
    }

    public final LinkmicEnlargeGuestTurnOnContent get_turn_on_content() {
        return this._turn_on_content;
    }

    public void setChange_user_content(LinkmicEnlargeGuestChangeUserContent linkmicEnlargeGuestChangeUserContent) {
        this._change_user_content = linkmicEnlargeGuestChangeUserContent;
    }

    public void setMsg_type(int i) {
        this._msg_type = i;
    }

    public void setPlay_modes(List<Integer> list) {
        this._play_modes = list;
    }

    public void setTurn_off_content(LinkmicEnlargeGuestTurnOffContent linkmicEnlargeGuestTurnOffContent) {
        this._turn_off_content = linkmicEnlargeGuestTurnOffContent;
    }

    public void setTurn_on_content(LinkmicEnlargeGuestTurnOnContent linkmicEnlargeGuestTurnOnContent) {
        this._turn_on_content = linkmicEnlargeGuestTurnOnContent;
    }

    public final void set_change_user_content(LinkmicEnlargeGuestChangeUserContent linkmicEnlargeGuestChangeUserContent) {
        this._change_user_content = linkmicEnlargeGuestChangeUserContent;
    }

    public final void set_msg_type(int i) {
        this._msg_type = i;
    }

    public final void set_play_modes(List<Integer> list) {
        this._play_modes = list;
    }

    public final void set_turn_off_content(LinkmicEnlargeGuestTurnOffContent linkmicEnlargeGuestTurnOffContent) {
        this._turn_off_content = linkmicEnlargeGuestTurnOffContent;
    }

    public final void set_turn_on_content(LinkmicEnlargeGuestTurnOnContent linkmicEnlargeGuestTurnOnContent) {
        this._turn_on_content = linkmicEnlargeGuestTurnOnContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkmicEnlargeGuestMessage> getDelegate() {
        return this.delegate;
    }

    public LinkmicEnlargeGuestMessage() {
        this.type = MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicEnlargeGuestMessage.class, this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, c260330A2a, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("play_modes", 3, new C1607280rop(c260330A2a), null);
        meta_play_modes = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("turn_on_content", 21, new C21247617yh("webcast.im.LinkmicEnlargeGuestTurnOnContent"), AFLambdaS301S0000000_5.get$arr$(1893));
        meta_turn_on_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("turn_off_content", 22, new C21247617yh("webcast.im.LinkmicEnlargeGuestTurnOffContent"), AFLambdaS301S0000000_5.get$arr$(1892));
        meta_turn_off_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("change_user_content", 23, new C21247617yh("webcast.im.LinkmicEnlargeGuestChangeUserContent"), AFLambdaS301S0000000_5.get$arr$(1890));
        meta_change_user_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1891));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicEnlargeGuestMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicEnlargeGuestMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkmicEnlargeGuestMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicEnlargeGuestMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicEnlargeGuestMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicEnlargeGuestMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicEnlargeGuestMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
        if (this._play_modes == null) {
            this._play_modes = new ArrayList();
        }
    }
}
