package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.wrds.interact.InteractControlSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.InteractControlMessage")
/* loaded from: classes51.dex */
public final class InteractControlMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("room_id")
    public String a;

    @SerializedName("time_stamp")
    public String b;

    @SerializedName("anchor_operation")
    public List<InteractControlSyncData.ClientOperation> c;

    @SerializedName("audience_operation")
    public List<InteractControlSyncData.ClientOperation> d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public InteractControlMessage() {
        this.type = MessageType.INTERACT_OPEN_PLATFORM_CONTROL_MESSAGE;
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 2, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("time_stamp", 3, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("anchor_operation", 4, new C1607280rop(new C21247617yh("webcast.im.ClientOperation")), AFLambdaS301S0000000_5.get$arr$(1578));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1580)), new C21247917yk("audience_operation", 5, new C1607280rop(new C21247617yh("webcast.im.ClientOperation")), AFLambdaS301S0000000_5.get$arr$(1579)), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractControlMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractControlMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        f = new C21247717yi(InteractControlMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractControlMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.INTERACT_OPEN_PLATFORM_CONTROL_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }
}
