package com.bytedance.android.livesdk.message.model;

import X.AbstractC2572609vt;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.ClientFallbackDynamicMessage")
/* loaded from: classes51.dex */
public final class LynxDynamicMessage extends AbstractC2572609vt implements InterfaceC2508409lX {
    public static final C21247717yi b;
    public final transient ReflectiveFlexDataNode a = new ReflectiveFlexDataNode(this);

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @Override // X.AbstractC2572609vt, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isTooMuchMsg() {
        return false;
    }

    @Override // X.AbstractC2572609vt, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final void setLocalInsertMsg(boolean z) {
    }

    @Override // X.AbstractC2572609vt, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final void setTooMuchMsg(boolean z) {
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public final ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.LYNX_DYNAMIC_MESSAGE;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return ExternalMessageType.LYNX_DYNAMIC_MESSAGE.getMin();
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1963))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LynxDynamicMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ClientFallbackDynamicMessage");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        b = new C21247717yi(LynxDynamicMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
