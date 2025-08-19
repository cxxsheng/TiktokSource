package com.bytedance.android.livesdk.message.model;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2405609Nz;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.RealtimeStatusPanelMessage")
/* loaded from: classes51.dex */
public final class AnchorStatusPanelMessage extends BaseLiveMessage implements Serializable, InterfaceC2508409lX {
    public static final C2405609Nz Companion = new C2405609Nz();
    public static final InterfaceC21248117ym<AnchorStatusPanelMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_params;
    public static final InterfaceC21252217zR meta_tab_key;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String _content;

    @SerializedName("params")
    public Map<String, String> _params;

    @SerializedName("tab_key")
    public String _tabKey;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getContent() {
        return this._content;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Map<String, String> getParams() {
        return this._params;
    }

    public final String getTabKey() {
        return this._tabKey;
    }

    public final String get_content() {
        return this._content;
    }

    public final Map<String, String> get_params() {
        return this._params;
    }

    public final String get_tabKey() {
        return this._tabKey;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._content = str;
    }

    public final void setParams(Map<String, String> map) {
        this._params = map;
    }

    public final void setTabKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._tabKey = str;
    }

    public final void set_content(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._content = value;
    }

    public final void set_params(Map<String, String> map) {
        this._params = map;
    }

    public final void set_tabKey(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._tabKey = value;
    }

    public AnchorStatusPanelMessage() {
        this.type = MessageType.ANCHOR_STATUS_PANEL_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._tabKey = "";
        this._content = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("tab_key", 2, c260390A2g, null);
        meta_tab_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("params", 4, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_params = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1297));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorStatusPanelMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RealtimeStatusPanelMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(AnchorStatusPanelMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorStatusPanelMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ANCHOR_STATUS_PANEL_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._tabKey = "";
        this._content = "";
        getDataNode().initWith(reader, META);
        if (this._params == null) {
            this._params = new LinkedHashMap();
        }
    }
}
