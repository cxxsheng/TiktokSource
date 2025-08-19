package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2484609hh;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.DrumMessage")
/* loaded from: classes51.dex */
public final class DrumMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("drum_result")
    public int a;

    @SerializedName("dump_msg_type")
    public int b;

    @SerializedName("drum_count")
    public long c;

    @SerializedName("report_time_gap")
    public long d;

    @SerializedName("push_id")
    public long e;

    @SerializedName("users")
    public List<C2484609hh> f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public DrumMessage() {
        this.type = MessageType.DRUM_MESSAGE;
        this.f = CollectionsKt__CollectionsKt.emptyList();
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("drum_result", 2, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("dump_msg_type", 3, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("drum_count", 4, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("report_time_gap", 5, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2408)), new C21247917yk("push_id", 6, c0a2z, null), c21247917yk, c21247917yk3, c21247917yk4, new C21247917yk("users", 8, new C1607280rop(new C21247617yh("webcast.im.DrumMessage.User")), AFLambdaS301S0000000_5.get$arr$(2409))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DrumMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DrumMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        h = new C21247717yi(DrumMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrumMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.DRUM_MESSAGE;
        this.f = CollectionsKt__CollectionsKt.emptyList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
