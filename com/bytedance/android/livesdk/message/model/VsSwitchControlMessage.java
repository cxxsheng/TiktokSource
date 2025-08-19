package com.bytedance.android.livesdk.message.model;

import X.C09PU;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IVSSwitchControlMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.VsSwitchControlMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VsSwitchControlMessage extends BaseLiveMessage implements FlexModel.Delegated<IVSSwitchControlMessage>, IVSSwitchControlMessage {
    public static final C09PU Companion = new C09PU();
    public static final InterfaceC21248117ym<VsSwitchControlMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_on;
    public static final InterfaceC21252217zR meta_switch;

    @SerializedName("display_text")
    public String _displayText;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String _extra;

    @SerializedName("on")
    public boolean _on;

    @SerializedName("switch")
    public int _switch;
    public final transient FlexModelDelegate<IVSSwitchControlMessage> delegate;

    public final String getDisplayText() {
        return this._displayText;
    }

    public final String getExtra() {
        return this._extra;
    }

    public final boolean getOn() {
        return this._on;
    }

    public final int getSwitch() {
        return this._switch;
    }

    public final String get_displayText() {
        return this._displayText;
    }

    public final String get_extra() {
        return this._extra;
    }

    public final boolean get_on() {
        return this._on;
    }

    public final int get_switch() {
        return this._switch;
    }

    public final void setDisplayText(String str) {
        this._displayText = str;
    }

    public final void setExtra(String str) {
        this._extra = str;
    }

    public final void setOn(boolean z) {
        this._on = z;
    }

    public final void setSwitch(int i) {
        this._switch = i;
    }

    public final void set_displayText(String str) {
        this._displayText = str;
    }

    public final void set_extra(String str) {
        this._extra = str;
    }

    public final void set_on(boolean z) {
        this._on = z;
    }

    public final void set_switch(int i) {
        this._switch = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IVSSwitchControlMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IVSSwitchControlMessage
    public String getSwitchDisplayText() {
        return getDisplayText();
    }

    @Override // com.bytedance.android.live.base.model.message.IVSSwitchControlMessage
    public String getSwitchExtra() {
        return getExtra();
    }

    @Override // com.bytedance.android.live.base.model.message.IVSSwitchControlMessage
    public boolean getSwitchOn() {
        return getOn();
    }

    @Override // com.bytedance.android.live.base.model.message.IVSSwitchControlMessage
    public int getSwitchType() {
        return getSwitch();
    }

    public VsSwitchControlMessage() {
        this.type = MessageType.VS_SWITCH_CONTROL_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IVSSwitchControlMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("switch", 2, C260330A2a.LIZJ, null);
        meta_switch = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("on", 3, C260360A2d.LIZJ, null);
        meta_on = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("display_text", 4, c260390A2g, null);
        meta_display_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 20, c260390A2g, null);
        meta_extra = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2301));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VsSwitchControlMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VsSwitchControlMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(VsSwitchControlMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVSSwitchControlMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVSSwitchControlMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VsSwitchControlMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.VS_SWITCH_CONTROL_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IVSSwitchControlMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
